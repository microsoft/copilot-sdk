// Copyright (c) Microsoft Corporation. All rights reserved.

#![cfg(test)]

use std::future::{pending, poll_fn};
use std::task::Poll;

use futures_util::FutureExt;
use serde_json::json;

use super::*;

#[tokio::test]
async fn completion_cannot_skip_admission_delivered_during_its_poll() {
    let (sender, receiver) = oneshot::channel();
    let mut sender = Some(sender);
    let completion = poll_fn(move |_| {
        sender.take().unwrap().send(()).unwrap();
        Poll::Ready(Ok(json!({"messageId": "admitted-message"})))
    });
    let mut admitted = false;

    let result = wait_for_send_admission(receiver, completion, pending(), || async {
        admitted = true;
        Ok(())
    })
    .await
    .unwrap();

    assert!(
        admitted,
        "completion skipped the delivered admission receipt"
    );
    assert_eq!(result, json!({"messageId": "admitted-message"}));
}

#[tokio::test]
async fn rejection_before_admission_does_not_wait_or_call_callback() {
    let (_sender, receiver) = oneshot::channel();
    let mut admitted = false;
    let result = wait_for_send_admission(
        receiver,
        std::future::ready(Err(Error::with_message(
            crate::ErrorKind::Rpc { code: -32602 },
            "Rejected before admission",
        ))),
        pending(),
        || async {
            admitted = true;
            Ok(())
        },
    )
    .now_or_never()
    .expect("rejection must not wait for an admission receipt")
    .unwrap_err();

    assert!(!admitted);
    assert!(matches!(
        result.kind(),
        crate::ErrorKind::Rpc { code: -32602 }
    ));
}

#[tokio::test]
async fn handoff_installs_callbacks_before_the_single_open_and_retains_its_result() {
    use crate::jsonrpc::JsonRpcClient;
    use crate::rpc::{SessionManagementCreateHostRequest, SessionManagementCreateResult};
    use crate::{SessionCreationHandler, SessionId};
    use async_trait::async_trait;
    use tokio::sync::mpsc;

    struct Creator;
    #[async_trait]
    impl SessionCreationHandler for Creator {
        async fn create_session(
            &self,
            request: SessionManagementCreateHostRequest,
        ) -> Result<SessionManagementCreateResult, Error> {
            Ok(SessionManagementCreateResult {
                session_id: SessionId::new(request.new_session_id),
            })
        }
    }

    tokio::time::timeout(std::time::Duration::from_secs(5), async {
        let (transport, peer) = tokio::io::duplex(8192);
        let (read, write) = tokio::io::split(transport);
        let client = Client::from_streams(
            crate::ClientMode::CodingAgent,
            read,
            write,
            std::path::PathBuf::from("."),
        )
        .unwrap();
        let (read, write) = tokio::io::split(peer);
        let (notifications, _notifications) = mpsc::unbounded_channel();
        let (requests, mut received) = mpsc::unbounded_channel();
        let peer = JsonRpcClient::new(write, read, notifications, requests);
        let prepared = prepare_handoff_open(
            &client,
            json!({
                "kind": "handoff", "callbackId": "terminal-request",
                "metadata": {
                    "sessionId": "remote-task", "startTime": "2026-01-01T00:00:00Z",
                    "modifiedTime": "2026-01-01T00:00:00Z", "isRemote": true,
                    "repository": {"owner": "owner", "name": "repo", "branch": ""},
                    "remoteSessionIds": [],
                },
                "options": {"workingDirectory": "/workspace"},
            }),
            CreateSessionOptions::default(),
            Some(Arc::new(Creator)),
        )
        .unwrap();
        let mut events = prepared.subscribe();
        let start = tokio::spawn(prepared.start());
        let request = received.recv().await.unwrap();
        assert_eq!(request.method, "sessions.open");
        let params = request.params.as_ref().unwrap();
        let session_id = params["options"]["sessionId"].as_str().unwrap();
        assert_eq!(params["callbackId"], "terminal-request");
        assert_eq!(params["options"]["workingDirectory"], "/workspace");
        peer.write(&json!({
            "jsonrpc": "2.0", "method": "session.event",
            "params": {"sessionId": session_id, "event": {
                "id": "early-handoff-event", "timestamp": "2026-01-01T00:00:00Z",
                "type": "session.idle", "data": {}, "ephemeral": true,
            }},
        }))
        .await
        .unwrap();
        assert_eq!(events.recv().await.unwrap().id, "early-handoff-event");
        let callback = peer
            .send_request(
                "sessionManagement.create",
                Some(json!({
                    "sessionId": session_id, "parentSessionId": session_id,
                    "newSessionId": "startup-child", "cwd": "/workspace", "configDir": "/profile",
                    "permissionMode": "manual",
                })),
            )
            .await
            .unwrap();
        assert_eq!(callback.result, Some(json!({"sessionId": "startup-child"})));
        let result = json!({
            "status": "handed_off", "sessionId": session_id,
            "progress": [{"step": "save-session", "status": "complete"}],
            "startupPrompts": ["Retain the canonical startup prompt"],
        });
        peer.write(&json!({"jsonrpc": "2.0", "id": request.id, "result": result}))
            .await
            .unwrap();
        let (session, opened) = start.await.unwrap().unwrap();
        assert_eq!(session.id().as_str(), session_id);
        assert_eq!(serde_json::to_value(opened).unwrap(), result);
        client.force_stop();
        peer.force_close();
    })
    .await
    .expect("prepared handoff must dispatch callbacks before its open response");
}

async fn assert_terminal_resume_drop_restores_resident(attachment_ids: &[&str]) {
    use crate::handler::{PermissionHandler, PermissionResult};
    use crate::jsonrpc::JsonRpcClient;
    use crate::types::{PermissionRequestData, RequestId, SessionId};
    use async_trait::async_trait;
    use tokio::sync::{Notify, mpsc};

    struct ResidentPermission(Arc<Notify>);

    #[async_trait]
    impl PermissionHandler for ResidentPermission {
        async fn handle(
            &self,
            _session_id: SessionId,
            _request_id: RequestId,
            _request: PermissionRequestData,
        ) -> PermissionResult {
            self.0.notify_one();
            PermissionResult::no_result()
        }
    }

    let (transport, peer) = tokio::io::duplex(8192);
    let (read, write) = tokio::io::split(transport);
    let client = Client::from_streams(
        crate::ClientMode::CodingAgent,
        read,
        write,
        std::path::PathBuf::from("."),
    )
    .unwrap();
    let (read, write) = tokio::io::split(peer);
    let (notifications, _notifications) = mpsc::unbounded_channel();
    let (requests, _requests) = mpsc::unbounded_channel();
    let peer = JsonRpcClient::new(write, read, notifications, requests);
    peer.register_request_handler(
        "session.resume",
        Arc::new(|params| Box::pin(async move { Ok(json!({"sessionId": params["sessionId"]})) })),
    )
    .unwrap();
    peer.register_request_handler(
        "session.skills.reload",
        Arc::new(|_| Box::pin(async { Ok(json!({})) })),
    )
    .unwrap();

    let session_id = SessionId::new("terminal-resume-rollback");
    let called = Arc::new(Notify::new());
    tokio::time::timeout(std::time::Duration::from_secs(5), async {
        let _resident = client
            .resume_session(
                ResumeSessionOptions::new(session_id.clone()).with_permissions(|group| {
                    group.with_on_request(Arc::new(ResidentPermission(called.clone())))
                }),
            )
            .await
            .unwrap();
        let mut attempts = Vec::new();
        for attachment_id in attachment_ids {
            let attempt = prepare_resume_open(
                &client,
                json!({"__cliAttachmentId": attachment_id}),
                ResumeSessionOptions::new(session_id.clone()),
                true,
                false,
            )
            .unwrap()
            .start()
            .await
            .unwrap();
            attempts.push(attempt);
        }
        for attempt in attempts {
            drop(attempt);
        }

        peer.write(&json!({
            "jsonrpc": "2.0",
            "method": "session.event",
            "params": {"sessionId": session_id, "event": {
                "id": "after-terminal-drop", "timestamp": "2026-01-01T00:00:00Z",
                "type": "permission.requested",
                "data": {"requestId": "after-terminal-drop", "kind": "read"},
            }},
        }))
        .await
        .unwrap();
        called.notified().await;
    })
    .await
    .expect("resident permission callback must run after dropping speculative attachments");
}

#[tokio::test(start_paused = true)]
async fn terminal_resume_drop_single_restores_resident() {
    assert_terminal_resume_drop_restores_resident(&["first"]).await;
}

#[tokio::test(start_paused = true)]
async fn terminal_resume_drop_overlap_restores_resident() {
    assert_terminal_resume_drop_restores_resident(&["first", "second"]).await;
}
