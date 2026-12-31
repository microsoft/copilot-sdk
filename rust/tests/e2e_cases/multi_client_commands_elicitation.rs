use std::sync::Arc;

use async_trait::async_trait;
use copilot_sdk::handler::{
    ApproveAllHandler, ElicitationHandler, PermissionHandler, PermissionResult,
};
use copilot_sdk::session_events::{CapabilitiesChangedData, CommandsChangedData, SessionEventType};
use copilot_sdk::{
    CommandContext, CommandDefinition, CommandHandler, ElicitationRequest, ElicitationResult,
    RequestId, ResumeSessionOptions, SessionId,
};

use super::support::{
    DEFAULT_TEST_TOKEN, free_tcp_port, wait_for_event, with_dedicated_e2e_context,
};

const SHARED_TOKEN: &str = "rust-multi-client-cmd-shared-token";

#[tokio::test]
async fn client_receives_commands_changed_when_another_client_joins_with_commands() {
    with_dedicated_e2e_context(
        "multi_client_commands_elicitation",
        "client_receives_commands_changed_when_another_client_joins_with_commands",
        async |ctx| {
            let port = free_tcp_port();
            let server = ctx.start_tcp_server(port, SHARED_TOKEN).await;
            let session1 = server
                .create_session(ctx.approve_all_session_config())
                .await
                .expect("create session");
            let client2 = ctx.start_external_client(port, SHARED_TOKEN).await;

            let commands_changed =
                wait_for_event(session1.subscribe(), "commands changed", |event| {
                    if event.parsed_type() != SessionEventType::CommandsChanged {
                        return false;
                    }
                    let data = event
                        .typed_data::<CommandsChangedData>()
                        .expect("commands changed data");
                    data.commands.iter().any(|command| {
                        command.name == "deploy"
                            && command.description.as_deref() == Some("Deploy the app")
                    })
                });
            let session2 = client2
                .resume_session(
                    resume_config(session1.id().clone()).with_interaction(|group| {
                        group.with_commands(vec![
                            CommandDefinition::new("deploy", Arc::new(NoopCommandHandler))
                                .with_description("Deploy the app"),
                        ])
                    }),
                )
                .await
                .expect("resume session from second client");
            commands_changed.await;

            session2
                .disconnect()
                .await
                .expect("disconnect second session");
            client2.force_stop();
            session1
                .disconnect()
                .await
                .expect("disconnect first session");
            server.stop().await.expect("stop server client");
        },
    )
    .await;
}

#[tokio::test]
async fn capabilities_changed_fires_when_elicitation_provider_disconnects() {
    with_dedicated_e2e_context(
        "multi_client_commands_elicitation",
        "capabilities_changed_fires_when_elicitation_provider_disconnects",
        async |ctx| {
            let port = free_tcp_port();
            let server = ctx.start_tcp_server(port, SHARED_TOKEN).await;
            let session1 = server
                .create_session(ctx.approve_all_session_config())
                .await
                .expect("create session");
            assert_ne!(
                session1.capabilities().ui.and_then(|ui| ui.elicitation),
                Some(true)
            );
            let client2 = ctx.start_external_client(port, SHARED_TOKEN).await;
            let enabled = wait_for_event(session1.subscribe(), "elicitation enabled", |event| {
                if event.parsed_type() != SessionEventType::CapabilitiesChanged {
                    return false;
                }
                event
                    .typed_data::<CapabilitiesChangedData>()
                    .and_then(|data| data.ui.and_then(|ui| ui.elicitation))
                    == Some(true)
            });
            let _session2 = client2
                .resume_session(
                    resume_config(session1.id().clone())
                        .with_permissions(|group| {
                            group.with_on_request(Arc::new(ElicitationApproveHandler))
                        })
                        .with_interaction(|group| {
                            group.with_on_elicitation_request(Arc::new(ElicitationApproveHandler))
                        }),
                )
                .await
                .expect("resume session with elicitation handler");
            enabled.await;
            assert_eq!(
                session1.capabilities().ui.and_then(|ui| ui.elicitation),
                Some(true)
            );

            let disabled = wait_for_event(session1.subscribe(), "elicitation disabled", |event| {
                if event.parsed_type() != SessionEventType::CapabilitiesChanged {
                    return false;
                }
                event
                    .typed_data::<CapabilitiesChangedData>()
                    .and_then(|data| data.ui.and_then(|ui| ui.elicitation))
                    == Some(false)
            });
            client2.force_stop();
            disabled.await;
            assert_ne!(
                session1.capabilities().ui.and_then(|ui| ui.elicitation),
                Some(true)
            );

            session1
                .disconnect()
                .await
                .expect("disconnect first session");
            server.stop().await.expect("stop server client");
        },
    )
    .await;
}

fn resume_config(session_id: SessionId) -> ResumeSessionOptions {
    ResumeSessionOptions::new(session_id)
        .with_github(|group| group.with_token(DEFAULT_TEST_TOKEN))
        .with_permissions(|group| group.with_on_request(Arc::new(ApproveAllHandler)))
        .with_suppress_resume_event(true)
}

struct NoopCommandHandler;

#[async_trait]
impl CommandHandler for NoopCommandHandler {
    async fn on_command(&self, _ctx: CommandContext) -> Result<(), copilot_sdk::Error> {
        Ok(())
    }
}

struct ElicitationApproveHandler;

#[async_trait]
impl PermissionHandler for ElicitationApproveHandler {
    async fn handle(
        &self,
        _session_id: SessionId,
        _request_id: RequestId,
        _data: copilot_sdk::PermissionRequestData,
    ) -> PermissionResult {
        PermissionResult::approve_once()
    }
}

#[async_trait]
impl ElicitationHandler for ElicitationApproveHandler {
    async fn handle(
        &self,
        _session_id: SessionId,
        _request_id: RequestId,
        _request: ElicitationRequest,
    ) -> ElicitationResult {
        ElicitationResult {
            action: "accept".to_string(),
            content: Some(serde_json::json!({})),
        }
    }
}
