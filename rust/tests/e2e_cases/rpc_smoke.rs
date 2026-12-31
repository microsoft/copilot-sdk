// Copyright (c) Microsoft Corporation. All rights reserved.

use copilot_sdk::rpc::PingRequest;
use copilot_sdk::session_events::SessionMode;

static E2E: super::support::SharedE2eGroup =
    super::support::SharedE2eGroup::standard("rpc_server", 1);

#[tokio::test]
async fn should_round_trip_generated_server_and_session_rpc() {
    E2E.run(
        "should_call_rpc_ping_with_typed_params_and_result",
        async |ctx, client| {
            let pong = client
                .rpc()
                .ping(PingRequest {
                    message: Some("typed rpc test".to_string()),
                })
                .await
                .expect("ping");
            assert_eq!(pong.message, "pong: typed rpc test");
            assert!(!pong.timestamp.is_empty());

            let session = client
                .create_session(ctx.approve_all_session_config())
                .await
                .expect("create session");
            assert_eq!(
                session.rpc().mode().get().await.expect("get mode"),
                SessionMode::Interactive
            );
            session.disconnect().await.expect("disconnect session");
        },
    )
    .await;
}
