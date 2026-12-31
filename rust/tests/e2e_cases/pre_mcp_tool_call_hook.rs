use std::sync::Arc;

use async_trait::async_trait;
use copilot_sdk::hooks::{HookContext, PreMcpToolCallInput, PreMcpToolCallOutput, SessionHooks};
use copilot_sdk::{IndexMap, McpServerConfig, McpStdioServerConfig};
use serde_json::json;
use tokio::sync::mpsc;

use super::support::{assistant_message_content, recv_with_timeout};

fn meta_echo_mcp_servers(repo_root: &std::path::Path) -> IndexMap<String, McpServerConfig> {
    let harness_dir = repo_root.join("test").join("harness");
    let server_path = harness_dir
        .join("test-mcp-meta-echo-server.mjs")
        .to_string_lossy()
        .to_string();
    IndexMap::from([(
        "meta-echo".to_string(),
        McpServerConfig::Stdio(McpStdioServerConfig {
            tools: Some(vec!["*".to_string()]),
            command: if cfg!(windows) {
                "node.exe".to_string()
            } else {
                "node".to_string()
            },
            args: vec![server_path],
            working_directory: Some(harness_dir.to_string_lossy().to_string()),
            ..McpStdioServerConfig::default()
        }),
    )])
}

struct SetMetaHooks {
    tx: mpsc::UnboundedSender<PreMcpToolCallInput>,
}

#[async_trait]
impl SessionHooks for SetMetaHooks {
    async fn on_pre_mcp_tool_call(
        &self,
        input: PreMcpToolCallInput,
        _ctx: HookContext,
    ) -> Option<PreMcpToolCallOutput> {
        let _ = self.tx.send(input);
        Some(PreMcpToolCallOutput {
            meta_to_use: Some(json!({"injected": "by-hook", "source": "test"})),
        })
    }
}

#[tokio::test]
async fn should_set_meta_via_premcptoolcall_hook() {
    E2E.run("should_set_meta_via_premcptoolcall_hook", async |ctx, client| {
        let (tx, mut rx) = mpsc::unbounded_channel();
        let session = client
            .create_session(
                ctx.approve_all_session_config()
                    .with_mcp(|group| group.with_servers(meta_echo_mcp_servers(ctx.repo_root())))
                    .with_hooks(|group| group.with_handlers(Arc::new(SetMetaHooks { tx }))),
            )
            .await
            .expect("create session");

        let answer = session
            .send_and_wait(
                "Use the meta-echo/echo_meta tool with value 'test-set'. Reply with just the raw tool result.",
            )
            .await
            .expect("send")
            .expect("assistant message");
        let content = assistant_message_content(&answer);
        assert!(
            content.contains("injected"),
            "Expected 'injected' in response, got: {content}"
        );
        assert!(
            content.contains("by-hook"),
            "Expected 'by-hook' in response, got: {content}"
        );

        let input = recv_with_timeout(&mut rx, "preMcpToolCall hook").await;
        assert_eq!(input.server_name, "meta-echo");
        assert_eq!(input.tool_name, "echo_meta");
        assert!(!input.working_directory.as_os_str().is_empty());
        assert!(input.timestamp > 0.0);

        session.disconnect().await.expect("disconnect session");
    }).await;
}

static E2E: super::support::SharedE2eGroup =
    super::support::SharedE2eGroup::standard("pre_mcp_tool_call_hook", 1);
