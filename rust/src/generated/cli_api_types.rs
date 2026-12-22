//! Auto-generated from api.schema.json — do not edit manually.

#![allow(clippy::large_enum_variant)]
#![allow(deprecated)]
#![allow(dead_code)]
#![allow(rustdoc::invalid_html_tags)]

use std::collections::HashMap;

use serde::{Deserialize, Serialize};

pub use super::session_events::{
    McpOauthHttpResponse, McpOauthWWWAuthenticateParams, PermissionDecisionSource,
};
use crate::types::SessionId;

/// JSON-RPC method name constants.
pub mod rpc_methods {
    /// `providers.resolveContext`
    pub const PROVIDERS_RESOLVECONTEXT: &str = "providers.resolveContext";
    /// `logging.runtime.forward`
    pub const LOGGING_RUNTIME_FORWARD: &str = "logging.runtime.forward";
    /// `ahp.connections.createSession`
    pub const AHP_CONNECTIONS_CREATESESSION: &str = "ahp.connections.createSession";
    /// `ahp.connections.selectSession`
    pub const AHP_CONNECTIONS_SELECTSESSION: &str = "ahp.connections.selectSession";
    /// `ahp.connections.disposeSession`
    pub const AHP_CONNECTIONS_DISPOSESESSION: &str = "ahp.connections.disposeSession";
    /// `ahp.connections.create`
    pub const AHP_CONNECTIONS_CREATE: &str = "ahp.connections.create";
    /// `ahp.connections.attachSession`
    pub const AHP_CONNECTIONS_ATTACHSESSION: &str = "ahp.connections.attachSession";
    /// `ahp.connections.detachSession`
    pub const AHP_CONNECTIONS_DETACHSESSION: &str = "ahp.connections.detachSession";
    /// `ahp.connections.connect`
    pub const AHP_CONNECTIONS_CONNECT: &str = "ahp.connections.connect";
    /// `ahp.connections.reconnect`
    pub const AHP_CONNECTIONS_RECONNECT: &str = "ahp.connections.reconnect";
    /// `ahp.connections.refresh`
    pub const AHP_CONNECTIONS_REFRESH: &str = "ahp.connections.refresh";
    /// `ahp.connections.authenticate`
    pub const AHP_CONNECTIONS_AUTHENTICATE: &str = "ahp.connections.authenticate";
    /// `ahp.connections.readEvents`
    pub const AHP_CONNECTIONS_READEVENTS: &str = "ahp.connections.readEvents";
    /// `ahp.connections.dispose`
    pub const AHP_CONNECTIONS_DISPOSE: &str = "ahp.connections.dispose";
    /// `ahp.connectionLogs.open`
    pub const AHP_CONNECTIONLOGS_OPEN: &str = "ahp.connectionLogs.open";
    /// `ahp.connectionLogs.write`
    pub const AHP_CONNECTIONLOGS_WRITE: &str = "ahp.connectionLogs.write";
    /// `ahp.connectionLogs.flush`
    pub const AHP_CONNECTIONLOGS_FLUSH: &str = "ahp.connectionLogs.flush";
    /// `ahp.connectionLogs.close`
    pub const AHP_CONNECTIONLOGS_CLOSE: &str = "ahp.connectionLogs.close";
    /// `models.resolveSelection`
    pub const MODELS_RESOLVESELECTION: &str = "models.resolveSelection";
    /// `models.resolveHeadlessConfiguration`
    pub const MODELS_RESOLVEHEADLESSCONFIGURATION: &str = "models.resolveHeadlessConfiguration";
    /// `models.resolveDefault`
    pub const MODELS_RESOLVEDEFAULT: &str = "models.resolveDefault";
    /// `models.hostAutoAvailability`
    pub const MODELS_HOSTAUTOAVAILABILITY: &str = "models.hostAutoAvailability";
    /// `remote.getRegisteredFrontendUrl`
    pub const REMOTE_GETREGISTEREDFRONTENDURL: &str = "remote.getRegisteredFrontendUrl";
    /// `providersSource.addModel`
    pub const PROVIDERSSOURCE_ADDMODEL: &str = "providersSource.addModel";
    /// `catalog.releaseHandles`
    pub const CATALOG_RELEASEHANDLES: &str = "catalog.releaseHandles";
    /// `agents.getBuiltins`
    pub const AGENTS_GETBUILTINS: &str = "agents.getBuiltins";
    /// `agents.getAvailableBuiltins`
    pub const AGENTS_GETAVAILABLEBUILTINS: &str = "agents.getAvailableBuiltins";
    /// `agents.getBuiltinDefinition`
    pub const AGENTS_GETBUILTINDEFINITION: &str = "agents.getBuiltinDefinition";
    /// `agents.customAgentInitialModelDecision`
    pub const AGENTS_CUSTOMAGENTINITIALMODELDECISION: &str =
        "agents.customAgentInitialModelDecision";
    /// `cafeMetrics.start`
    pub const CAFEMETRICS_START: &str = "cafeMetrics.start";
    /// `cafeMetrics.resolveAdmission`
    pub const CAFEMETRICS_RESOLVEADMISSION: &str = "cafeMetrics.resolveAdmission";
    /// `cafeMetrics.recordCliReady`
    pub const CAFEMETRICS_RECORDCLIREADY: &str = "cafeMetrics.recordCliReady";
    /// `cafeMetrics.recordResumeResult`
    pub const CAFEMETRICS_RECORDRESUMERESULT: &str = "cafeMetrics.recordResumeResult";
    /// `cafeMetrics.shutdown`
    pub const CAFEMETRICS_SHUTDOWN: &str = "cafeMetrics.shutdown";
    /// `acp.serve`
    pub const ACP_SERVE: &str = "acp.serve";
    /// `acp.shutdown`
    pub const ACP_SHUTDOWN: &str = "acp.shutdown";
    /// `acp.requestShutdown`
    pub const ACP_REQUESTSHUTDOWN: &str = "acp.requestShutdown";
    /// `mcpSource.prepareGitHubAuth`
    pub const MCPSOURCE_PREPAREGITHUBAUTH: &str = "mcpSource.prepareGitHubAuth";
    /// `session.mcp.externalClient.exchange`
    pub const SESSION_MCP_EXTERNALCLIENT_EXCHANGE: &str = "session.mcp.externalClient.exchange";
    /// `session.mcp.configureGitHub`
    pub const SESSION_MCP_CONFIGUREGITHUB: &str = "session.mcp.configureGitHub";
    /// `session.mcp.oauth.prepareFlow`
    pub const SESSION_MCP_OAUTH_PREPAREFLOW: &str = "session.mcp.oauth.prepareFlow";
    /// `session.mcp.oauth.cancelFlow`
    pub const SESSION_MCP_OAUTH_CANCELFLOW: &str = "session.mcp.oauth.cancelFlow";
    /// `session.mcp.oauth.authenticate`
    pub const SESSION_MCP_OAUTH_AUTHENTICATE: &str = "session.mcp.oauth.authenticate";
    /// `session.mcp.oauth.hasValidTokens`
    pub const SESSION_MCP_OAUTH_HASVALIDTOKENS: &str = "session.mcp.oauth.hasValidTokens";
    /// `session.mcp.oauth.tryRefreshTokens`
    pub const SESSION_MCP_OAUTH_TRYREFRESHTOKENS: &str = "session.mcp.oauth.tryRefreshTokens";
    /// `session.mcp.oauth.saveStaticClientSecret`
    pub const SESSION_MCP_OAUTH_SAVESTATICCLIENTSECRET: &str =
        "session.mcp.oauth.saveStaticClientSecret";
    /// `session.mcp.oauth.disposeStore`
    pub const SESSION_MCP_OAUTH_DISPOSESTORE: &str = "session.mcp.oauth.disposeStore";
    /// `session.mcp.oauth.testConnection`
    pub const SESSION_MCP_OAUTH_TESTCONNECTION: &str = "session.mcp.oauth.testConnection";
    /// `session.mcp.oauth.storeKey`
    pub const SESSION_MCP_OAUTH_STOREKEY: &str = "session.mcp.oauth.storeKey";
    /// `session.eventLog.publish`
    pub const SESSION_EVENTLOG_PUBLISH: &str = "session.eventLog.publish";
    /// `session.eventLog.resolveBinaryReferences`
    pub const SESSION_EVENTLOG_RESOLVEBINARYREFERENCES: &str =
        "session.eventLog.resolveBinaryReferences";
    /// `session.remote.reattach`
    pub const SESSION_REMOTE_REATTACH: &str = "session.remote.reattach";
    /// `session.remote.readProjection`
    pub const SESSION_REMOTE_READPROJECTION: &str = "session.remote.readProjection";
    /// `session.remote.sendWithAdmission`
    pub const SESSION_REMOTE_SENDWITHADMISSION: &str = "session.remote.sendWithAdmission";
    /// `session.remote.publishState`
    pub const SESSION_REMOTE_PUBLISHSTATE: &str = "session.remote.publishState";
    /// `session.sandbox.invokeOwned`
    pub const SESSION_SANDBOX_INVOKEOWNED: &str = "session.sandbox.invokeOwned";
    /// `session.canvasSource.close`
    pub const SESSION_CANVASSOURCE_CLOSE: &str = "session.canvasSource.close";
    /// `session.skillsSource.getDiagnostics`
    pub const SESSION_SKILLSSOURCE_GETDIAGNOSTICS: &str = "session.skillsSource.getDiagnostics";
    /// `session.taskAnalytics.flushBeforeExit`
    pub const SESSION_TASKANALYTICS_FLUSHBEFOREEXIT: &str = "session.taskAnalytics.flushBeforeExit";
    /// `session.memoryPressure.respond`
    pub const SESSION_MEMORYPRESSURE_RESPOND: &str = "session.memoryPressure.respond";
    /// `session.memoryPressure.finishCompaction`
    pub const SESSION_MEMORYPRESSURE_FINISHCOMPACTION: &str =
        "session.memoryPressure.finishCompaction";
    /// `session.memoryPressure.reportRelief`
    pub const SESSION_MEMORYPRESSURE_REPORTRELIEF: &str = "session.memoryPressure.reportRelief";
    /// `session.cafeMetrics.attach`
    pub const SESSION_CAFEMETRICS_ATTACH: &str = "session.cafeMetrics.attach";
    /// `session.cafeMetrics.detach`
    pub const SESSION_CAFEMETRICS_DETACH: &str = "session.cafeMetrics.detach";
    /// `session.mcpSource.ideClient`
    pub const SESSION_MCPSOURCE_IDECLIENT: &str = "session.mcpSource.ideClient";
}

wire_struct! {
    /// ACP transport configuration for an existing in-process SDK engine.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AcpServeRequest {
        /// The host application version.
        "agentVersion" => pub agent_version: String,
        /// The session options resolved by the embedding host.
        "bootOptions" if is_none => pub boot_options: Option<serde_json::Value>,
        /// The TCP interface, or absent for loopback.
        "host" if is_none => pub host: Option<String>,
        /// The authentication command arguments.
        "loginArgs" => pub login_args: Vec<String>,
        /// The executable an editor can use to authenticate.
        "loginCommand" => pub login_command: String,
        /// The TCP port, required unless stdio is selected.
        "port" if is_none => pub port: Option<i64>,
        /// The SDK engine that owns the calling connection.
        "serverId" => pub server_id: i64,
        /// Whether to serve the process's standard input and output.
        "stdio" => pub stdio: bool,
        /// Whether the SDK client supplies the ACP telemetry callback.
        "telemetry" => pub telemetry: bool,
        /// An absolute attachment directory, or absent for the platform default.
        "tempDir" if is_none => pub temp_dir: Option<String>,
    }
}

wire_struct! {
    /// The models a custom agent asks for, and the models actually available.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AgentsCustomAgentInitialModelDecisionParams {
        /// The agent's declared `model:` entry, serialized. A single name or an ordered list of acceptable names.
        "agentModelsJson" => pub agent_models_json: String,
        /// The models available to this session, serialized in the shape the model list carries.
        "availableModelsJson" => pub available_models_json: String,
    }
}

wire_struct! {
    /// The model to switch to, and the warning to show when the agent's preference could not be met.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AgentsCustomAgentInitialModelDecisionResult {
        /// The reasoning effort attached to the selected model preference. Absent when that preference does not specify an effort.
        "reasoningEffort" if is_none => pub reasoning_effort: Option<String>,
        /// The first available model that matches the agent's preferences. Absent when none of the requested models is available.
        "targetModel" if is_none => pub target_model: Option<String>,
        /// What to tell the user about an unmet preference. Absent when the preference was met. A warning with no `targetModel` means the agent's models are all unavailable.
        "warning" if is_none => pub warning: Option<String>,
    }
}

wire_struct! {
    /// The feature flags to evaluate shipped agents against.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AgentsGetAvailableBuiltinsRequest {
        /// The surface asking, which gates agents that only apply to one client. Omit or pass null to apply no client filter.
        "context" if is_none => pub context: Option<String>,
        /// Feature flag values keyed by name, evaluated with the runtime's truthiness rules. Omit or pass null for no flags.
        "featureFlags" if is_none => pub feature_flags: Option<HashMap<String, serde_json::Value>>,
        /// Flag overrides keyed by name. A null entry uses the corresponding base flag; false explicitly disables it. Omit or pass null for no overrides.
        "overrides" if is_none => pub overrides: Option<HashMap<String, serde_json::Value>>,
    }
}

wire_struct! {
    /// A shipped agent, named and described.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct BuiltinAgentSummary {
        /// One-line description of what the agent does.
        "description" => pub description: String,
        /// The agent name, as it appears in `getBuiltins`.
        "name" => pub name: String,
    }
}

wire_struct! {
    /// The shipped agents available under the requested flags.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AgentsGetAvailableBuiltinsResult {
        /// Available shipped agents, in the runtime's own order.
        "agents" => pub agents: Vec<BuiltinAgentSummary>,
    }
}

wire_struct! {
    /// The shipped agent whose definition to load.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AgentsGetBuiltinDefinitionRequest {
        /// The agent name, which must be one of `getBuiltins`'s `yamlBasedNames`. A name outside that list is special-cased in code and has no definition, and is reported as an error rather than as an empty definition.
        "name" => pub name: String,
    }
}

wire_struct! {
    /// One shipped agent's definition.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AgentsGetBuiltinDefinitionResult {
        /// The agent's definition, serialized as JSON. It carries the authored keys plus the runtime's projected `__nativeCustomAgent` view of the same agent. It is a string rather than an object because the runtime parses it with the agent schema's tolerant shape, which accepts keys this contract does not name.
        "definitionJson" => pub definition_json: String,
    }
}

wire_struct! {
    /// The agents this runtime ships, named so a consumer can tell them apart from authored ones.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AgentsGetBuiltinsResult {
        /// The subset of `names` a user is allowed to turn off. A shipped agent outside this list is always active and a client should not offer a toggle for it.
        "disableableNames" => pub disableable_names: Vec<String>,
        /// Every agent name this runtime ships.
        "names" => pub names: Vec<String>,
        /// The subset of `names` defined by a shipped YAML definition. The remainder are special-cased in code and have no definition to load.
        "yamlBasedNames" => pub yaml_based_names: Vec<String>,
    }
}

wire_struct! {
    /// Authenticates pending protected resources with the connection's renewable credential source.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionAuthenticateRequest {
        /// Opaque connection identifier.
        "connectionId" => pub connection_id: String,
        /// Additional resources to authenticate. An omitted list is empty.
        "extraResources" if is_none => pub extra_resources: Option<Vec<String>>,
    }
}

wire_struct! {
    /// Connect directly to an AHP WebSocket endpoint.
    pub struct AhpConnectionTransportDirect {
        /// Permit this endpoint to receive the original owner's GitHub credential. Defaults to false.
        "authenticateWithGitHub" if is_none => pub authenticate_with_git_hub: Option<bool>,
        /// Outgoing AHP transport discriminator.
        "kind" => pub kind: AhpConnectionTransportDirectKind,
        /// WebSocket URL of the AHP endpoint.
        "url" => pub url: String,
    }
}

wire_struct! {
    /// Ask Mission Control to allocate the connection.
    pub struct AhpConnectionTransportMissionControl {
        /// Mission Control service URL. Defaults to the original owner's COPILOT_MC_BASE_URL or GitHub API URL.
        "baseUrl" if is_none => pub base_url: Option<String>,
        /// Target environment identifier.
        "environmentId" => pub environment_id: String,
        /// Saved GitHub.com account to use for this connection's reauthorization retry.
        "gitHubAccountId" if is_none => pub git_hub_account_id: Option<String>,
        /// Outgoing AHP transport discriminator.
        "kind" => pub kind: AhpConnectionTransportMissionControlKind,
        /// Mission Control reported this as a multiplayer participant lane.
        "multiplayer" if is_none => pub multiplayer: Option<bool>,
        /// Mission Control session a participant is joining.
        "sessionId" if is_none => pub session_id: Option<SessionId>,
    }
}

/// Creates an inert outgoing connection under the named owned session's account, else the caller's original auth owner or server auth context.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct AhpConnectionCreateRequest {
    /// Optional stable client identity. Omission uses Mission Control's assigned identity or the engine default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_id: Option<String>,
    /// Optional connection-owned diagnostic log created before authentication.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub log_id: Option<String>,
    /// The one transport this connection uses.
    pub transport: AhpConnectionTransport,
}

/// Extensible [`AhpConnectionCreateRequest`], including inputs added after it was published.
///
/// Required inputs are [`AhpConnectionCreateOptions::new`] arguments; optional inputs have fluent setters.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct AhpConnectionCreateOptions {
    #[serde(flatten)]
    legacy: AhpConnectionCreateRequest,
    #[serde(skip_serializing_if = "Option::is_none")]
    session_id: Option<SessionId>,
}

impl AhpConnectionCreateOptions {
    /// Creates options with the required inputs.
    pub fn new(transport: AhpConnectionTransport) -> Self {
        Self {
            legacy: AhpConnectionCreateRequest {
                transport,
                client_id: None,
                log_id: None,
            },
            session_id: None,
        }
    }

    /// Optional stable client identity. Omission uses Mission Control's assigned identity or the engine default.
    pub fn client_id(mut self, value: impl Into<String>) -> Self {
        self.legacy.client_id = Some(value.into());
        self
    }

    /// Optional connection-owned diagnostic log created before authentication.
    pub fn log_id(mut self, value: impl Into<String>) -> Self {
        self.legacy.log_id = Some(value.into());
        self
    }

    /// A session this SDK connection owns. Its account supplies the GitHub credential. Omission selects the original owner or server auth context.
    pub fn session_id(mut self, value: SessionId) -> Self {
        self.session_id = Some(value);
        self
    }
}

wire_struct! {
    /// Seeds a model selection on a newly created AHP session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionModelSelection {
        /// Provider-defined model configuration.
        "config" if is_none => pub config: Option<HashMap<String, serde_json::Value>>,
        /// Host-advertised model identifier.
        "id" => pub id: String,
    }
}

wire_struct! {
    /// Seeds project provisioning on a newly created AHP session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionProjectOptions {
        /// Optional branch for the session worktree.
        "baseBranch" if is_none => pub base_branch: Option<String>,
        /// Credential-free HTTPS clone URL.
        "cloneUrl" => pub clone_url: String,
    }
}

wire_struct! {
    /// Options understood by the remote AHP session source.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionSessionOptions {
        /// Agent-specific initial configuration.
        "config" if is_none => pub config: Option<HashMap<String, serde_json::Value>>,
        /// Initial model selection.
        "model" if is_none => pub model: Option<AhpConnectionModelSelection>,
        /// Optional project to provision before session creation.
        "project" if is_none => pub project: Option<AhpConnectionProjectOptions>,
        /// Host-advertised agent provider.
        "provider" if is_none => pub provider: Option<String>,
        /// UUID for the created session. Omission picks a fresh one. A Mission Control multiplayer
        /// task passes its allocated root session ID, which other participants' clients bind to.
        "sessionId" if is_none => pub session_id: Option<SessionId>,
        /// Directory on the remote host. Omission uses its default.
        "workingDirectory" if is_none => pub working_directory: Option<String>,
    }
}

wire_struct! {
    /// Creates a session at the remote source, not a local SDK attachment.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionCreateSessionRequest {
        /// Owned outgoing connection identifier.
        "connectionId" => pub connection_id: String,
        /// Source-side creation options.
        "options" if is_none => pub options: Option<AhpConnectionSessionOptions>,
        /// Optional initial turn text.
        "text" if is_none => pub text: Option<String>,
    }
}

wire_struct! {
    /// A session created at the remote source and its refreshed connection snapshot.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionCreateSessionResult {
        /// Connection state after the source refreshed its catalog.
        "stateJson" => pub state_json: String,
        /// Remote AHP session URI.
        "uri" => pub uri: String,
    }
}

wire_struct! {
    /// Disposes a remote source session for every attached client.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionDisposeSessionRequest {
        /// Owned outgoing connection identifier.
        "connectionId" => pub connection_id: String,
        /// Remote AHP session URI.
        "sessionUri" => pub session_uri: String,
    }
}

wire_struct! {
    /// A complete connection snapshot.
    pub struct AhpConnectionEventState {
        /// Outgoing AHP event discriminator.
        "kind" => pub kind: AhpConnectionEventStateKind,
        /// Serialized relay state, ordered by its revision field.
        "stateJson" => pub state_json: String,
    }
}

wire_struct! {
    /// A projected action from an acquired session subscription.
    pub struct AhpConnectionEventProjected {
        /// Serialized projected action.
        "dispatchJson" => pub dispatch_json: String,
        /// Outgoing AHP event discriminator.
        "kind" => pub kind: AhpConnectionEventProjectedKind,
        /// Original AHP session URI.
        "sessionUri" => pub session_uri: String,
    }
}

wire_struct! {
    /// Opens a diagnostic log before outgoing authentication starts.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionLogOpenRequest {
        /// Serialized environment metadata for the log header.
        "environmentJson" => pub environment_json: String,
        /// Absolute destination for the connection log.
        "path" => pub path: String,
        /// Initial values to redact, in addition to the runtime's live secret filter.
        "secretValues" => pub secret_values: Vec<String>,
    }
}

wire_struct! {
    /// Identifies a diagnostic log owned by the originating SDK connection.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionLogRequest {
        /// Opaque identifier returned by ahp.connectionLogs.open.
        "logId" => pub log_id: String,
    }
}

wire_struct! {
    /// Appends a redacted diagnostic message to a connection log.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionLogWriteRequest {
        /// Opaque connection-owned log identifier.
        "logId" => pub log_id: String,
        /// Diagnostic text to redact and append.
        "message" => pub message: String,
    }
}

wire_struct! {
    /// Events admitted for this connection, in protocol order.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionReadEventsResult {
        /// The next queued events. Empty only after disposal.
        "events" => pub events: Vec<AhpConnectionEvent>,
    }
}

wire_struct! {
    /// Selects an outgoing connection owned by this SDK connection.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionRequest {
        /// Opaque identifier returned by ahp.connections.create.
        "connectionId" => pub connection_id: String,
    }
}

wire_struct! {
    /// The outcome for one protected resource.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionResourceAuthResult {
        /// Failure detail when the host rejected the credential.
        "error" if is_none => pub error: Option<String>,
        /// Whether the host accepted the credential.
        "ok" => pub ok: bool,
        /// Protected resource URI.
        "resource" => pub resource: String,
    }
}

wire_struct! {
    /// Selects a remote source session without opening a session subscription.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionSelectSessionRequest {
        /// Owned outgoing connection identifier.
        "connectionId" => pub connection_id: String,
        /// Optional session identifier. Omission selects the host's default session.
        "sessionId" if is_none => pub session_id: Option<SessionId>,
    }
}

wire_struct! {
    /// The selected source catalog row.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionSelectSessionResult {
        /// Serialized AHP session summary, or null when no row matches.
        "summaryJson" => pub summary_json: Option<String>,
    }
}

wire_struct! {
    /// The connection's current protocol snapshot and negotiated client identity.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionStateResult {
        /// Effective client identity, including any Mission Control assignment.
        "clientId" => pub client_id: String,
        /// Opaque connection identifier scoped to the originating SDK connection.
        "connectionId" => pub connection_id: String,
        /// Serialized AHP relay state, including its monotonic revision.
        "stateJson" => pub state_json: String,
    }
}

wire_struct! {
    /// Attaches a runtime session facade to an existing AHP session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpSessionAttachRequest {
        /// Connection returned by ahp.connections.create, owned by this caller.
        "connectionId" => pub connection_id: String,
        /// Controller feature service configuration, without live native handles.
        "featureFlagServiceJson" => pub feature_flag_service_json: String,
        /// Serialized session options. The runtime retains its existing auth owner.
        "optionsJson" => pub options_json: String,
        /// Controller working directory used only by local UI services.
        "processWorkingDirectory" => pub process_working_directory: String,
        /// Session URI advertised by that connection's host.
        "sessionUri" => pub session_uri: String,
    }
}

wire_struct! {
    /// Host timestamps and title for the attached session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpSessionMetadata {
        /// Host modification time in ISO 8601 format.
        "modifiedTime" => pub modified_time: String,
        /// Runtime identity used by all standard session methods.
        "sessionId" => pub session_id: SessionId,
        /// Host creation time in ISO 8601 format.
        "startTime" => pub start_time: String,
        /// Host session title.
        "summary" if is_none => pub summary: Option<String>,
    }
}

wire_struct! {
    /// A registered runtime session and its independent attachment lease.
    /// Read session.remote.readProjection before using host state.
    /// The first read waits for subscription readiness and reports initialization errors.
    /// Release the lease if initialization fails.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpSessionAttachResult {
        /// Lease for independent facade teardown on this SDK connection.
        "attachmentId" => pub attachment_id: String,
        /// Host metadata used for the SDK attachment.
        "metadata" => pub metadata: AhpSessionMetadata,
        /// Runtime identity, distinct from the host's AHP URI.
        "sessionId" => pub session_id: SessionId,
    }
}

wire_struct! {
    /// Releases this caller's runtime facade without disposing the host's session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpSessionDetachRequest {
        /// Lease returned to this facade by attachSession.
        "attachmentId" => pub attachment_id: String,
        /// Runtime session identity returned by ahp.connections.attachSession.
        "sessionId" => pub session_id: SessionId,
    }
}

wire_struct! {
    /// Runtime generation that fences the two subscription replacement phases.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpSessionLeaseResult {
        /// Generation released or restored by this operation.
        "generation" => pub generation: i64,
    }
}

wire_struct! {
    /// A read-only host projection for clients with synchronous render paths.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpSessionProjectionResult {
        /// Whether this attachment has closed.
        "closed" => pub closed: bool,
        /// Monotonic revision within this attachment.
        "revision" => pub revision: i64,
        /// Serialized collaboration, approval, and pending-request snapshot.
        "snapshotJson" => pub snapshot_json: String,
    }
}

wire_struct! {
    /// Vision-specific limits
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelCapabilitiesOverrideLimitsVision {
        /// Maximum image size in bytes
        "max_prompt_image_size" if is_none => pub max_prompt_image_size: Option<i64>,
        /// Maximum number of images per prompt
        "max_prompt_images" if is_none => pub max_prompt_images: Option<i64>,
        /// MIME types the model accepts
        "supported_media_types" if is_none => pub supported_media_types: Option<Vec<String>>,
    }
}

wire_struct! {
    /// Token limits for prompts, outputs, and context window
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelCapabilitiesOverrideLimits {
        /// Maximum total context window size in tokens
        "max_context_window_tokens" if is_none => pub max_context_window_tokens: Option<i64>,
        /// Maximum number of output/completion tokens
        "max_output_tokens" if is_none => pub max_output_tokens: Option<i64>,
        /// Maximum number of prompt/input tokens
        "max_prompt_tokens" if is_none => pub max_prompt_tokens: Option<i64>,
        /// Vision-specific limits
        "vision" if is_none => pub vision: Option<ModelCapabilitiesOverrideLimitsVision>,
    }
}

wire_struct! {
    /// Feature flags indicating what the model supports
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelCapabilitiesOverrideSupports {
        /// Resolved Anthropic adaptive-thinking capability — unsupported / optional / required / adaptive_only. 'required' models reject thinking.type='enabled' with HTTP 400 but still accept 'disabled' (e.g. opus-4.7/4.8/5, sonnet-5); 'adaptive_only' models accept nothing but 'adaptive' (e.g. fable, mythos).
        "adaptive_thinking" if is_none => pub adaptive_thinking: Option<AdaptiveThinkingSupport>,
        /// Whether this model supports reasoning effort configuration
        "reasoningEffort" if is_none => pub reasoning_effort: Option<bool>,
        /// Whether this model supports canonical tool calling
        "toolCalls" if is_none => pub tool_calls: Option<bool>,
        /// Whether this model supports vision/image input
        "vision" if is_none => pub vision: Option<bool>,
    }
}

wire_struct! {
    /// Optional capability overrides (vision, tool_calls, reasoning, etc.).
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelCapabilitiesOverride {
        /// Token limits for prompts, outputs, and context window
        "limits" if is_none => pub limits: Option<ModelCapabilitiesOverrideLimits>,
        /// Feature flags indicating what the model supports
        "supports" if is_none => pub supports: Option<ModelCapabilitiesOverrideSupports>,
    }
}

/// A BYOK model definition referencing a named provider.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Default, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct ProviderModelConfig {
    /// Forward-compatible persisted on-device Auto annotation. The live counterpart is metadata.autoLocal.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub auto_local: Option<serde_json::Value>,
    /// Optional capability overrides (vision, tool_calls, reasoning, etc.).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub capabilities: Option<ModelCapabilitiesOverride>,
    /// Provider-local model id, unique within its provider. The session-wide selection id (shown in the model list and passed to switchTo) is the provider-qualified `provider/id`.
    pub id: String,
    /// Maximum context window tokens for the model.
    #[serde(skip_serializing_if = "Option::is_none")]
    #[serde(
        default,
        deserialize_with = "ProviderModelConfig::deserialize_token_limit"
    )]
    pub max_context_window_tokens: Option<i64>,
    /// Maximum output tokens for the model.
    #[serde(skip_serializing_if = "Option::is_none")]
    #[serde(
        default,
        deserialize_with = "ProviderModelConfig::deserialize_token_limit"
    )]
    pub max_output_tokens: Option<i64>,
    /// Maximum prompt/input tokens for the model.
    #[serde(skip_serializing_if = "Option::is_none")]
    #[serde(
        default,
        deserialize_with = "ProviderModelConfig::deserialize_token_limit"
    )]
    pub max_prompt_tokens: Option<i64>,
    /// Provider-published model metadata, preserved verbatim as the public Model.metadata object.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub metadata: Option<HashMap<String, serde_json::Value>>,
    /// Well-known base model id used for behavior/capability/config lookup. Defaults to `id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model_id: Option<String>,
    /// Display name for model pickers. Defaults to the provider-qualified selection id (`provider/id`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// Name of the configured provider that serves this model.
    pub provider: String,
    /// System-message configuration used when the runtime builds the standard prompt for this provider-qualified model, including general-purpose subagents. It uses the same object hierarchy as session-level systemMessage configuration, except transform actions are rejected because the current callback protocol is not model-scoped. When present, it overrides the session-wide configuration on those prompt paths. Selected custom-agent and specialized-subagent prompts remain authoritative.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub system_message: Option<serde_json::Value>,
    /// The model name sent to the provider API for inference. Defaults to `id`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub wire_model: Option<String>,
}

impl ProviderModelConfig {
    fn deserialize_token_limit<'de, D>(deserializer: D) -> Result<Option<i64>, D::Error>
    where
        D: serde::Deserializer<'de>,
    {
        let Some(number) = Option::<serde_json::Number>::deserialize(deserializer)? else {
            return Ok(None);
        };
        if let Some(value) = number.as_i64() {
            return Ok(Some(value));
        }
        if let Some(value) = number.as_f64()
            && value.fract() == 0.0
            // i64::MAX rounds up to 2^63 as f64, so the upper bound is exclusive.
            && ((i64::MIN as f64)..-(i64::MIN as f64)).contains(&value)
        {
            return Ok(Some(value as i64));
        }
        Err(serde::de::Error::custom(
            "expected an integer token limit in the i64 range",
        ))
    }
}

wire_struct! {
    /// Azure-specific provider options.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ProviderConfigAzure {
        /// API version. When set, uses the versioned deployment route. When omitted, uses the GA versionless v1 route.
        "apiVersion" if is_none => pub api_version: Option<String>,
    }
}

wire_struct! {
    /// Editable provider settings, without credential values or custom headers.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SavedProviderConfigurationProviderInput {
        /// Safe Azure connection settings, including API version.
        "azure" if is_none => pub azure: Option<ProviderConfigAzure>,
        /// Provider endpoint.
        "baseUrl" => pub base_url: String,
        /// Non-secret local model runtime options, such as the WinML device.
        "localModel" if is_none => pub local_model: Option<serde_json::Value>,
        /// Serving product used for attribution.
        "modelProvider" if is_none => pub model_provider: Option<ProviderConfigModelProvider>,
        /// Provider name used to qualify model selection ids.
        "name" => pub name: String,
        /// HTTP or WebSocket transport.
        "transport" if is_none => pub transport: Option<ProviderConfigTransport>,
        /// Provider protocol family.
        "type" if is_none => pub r#type: Option<SavedProviderConfigurationType>,
        /// OpenAI-compatible wire API.
        "wireApi" if is_none => pub wire_api: Option<ProviderConfigWireApi>,
    }
}

wire_struct! {
    /// Request to add a model to the server-owned saved provider configuration.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SavedProviderConfigurationAddModelRequest {
        /// Optional replacement API key. Stored in the OS keychain and never returned.
        "credential" if is_none => pub credential: Option<String>,
        /// Model to add to the provider.
        "model" => pub model: ProviderModelConfig,
        /// Provider settings to create when this provider is not already saved.
        "provider" => pub provider: SavedProviderConfigurationProviderInput,
    }
}

wire_struct! {
    /// Saves through the exact authenticated local attachment that discovered a model.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AttachedProviderConfigurationAddModelRequest {
        /// Original authenticated local attachment, not a replacement with the same session id.
        "attachId" => pub attach_id: i64,
        /// The ordinary server-owned save request, without a caller-selected destination.
        "configuration" => pub configuration: SavedProviderConfigurationAddModelRequest,
        /// Session whose owning server receives the save.
        "sessionId" => pub session_id: SessionId,
    }
}

wire_struct! {
    /// Existing initial interactive CLI readiness observation.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct CafeMetricsRecordCliReadyRequest {
        /// Existing startup_duration_ms, without rounding or a new clock. Absent when unavailable.
        "durationMs" if is_none => pub duration_ms: Option<f64>,
        /// Intent captured before the first interactive mount.
        "launchScenario" => pub launch_scenario: CafeMetricsLaunchScenario,
    }
}

wire_struct! {
    /// Terminal result of one resume attempt.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct CafeMetricsRecordResumeResultRequest {
        /// Terminal outcome.
        "outcome" => pub outcome: CafeMetricsResumeOutcome,
        /// Bounded result classification.
        "reason" => pub reason: CafeMetricsResumeReason,
        /// Whether an event-log recovery projection was used.
        "recovered" => pub recovered: bool,
        /// Last phase reached.
        "stage" => pub stage: CafeMetricsResumeStage,
    }
}

wire_struct! {
    /// Release metadata without credentials or links.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct CafeMetricsRelease {
        /// Whether this is a draft.
        "draft" if is_none => pub draft: Option<bool>,
        /// Whether this is a prerelease.
        "prerelease" => pub prerelease: bool,
        /// Raw release tag.
        "tagName" => pub tag_name: String,
    }
}

wire_struct! {
    pub struct CafeMetricsResolveAdmissionRequestSuccess {
        "kind" => pub kind: CafeMetricsResolveAdmissionRequestSuccessKind,
        /// Finite non-negative lookup duration in milliseconds.
        "lookupDurationMs" => pub lookup_duration_ms: f64,
        /// Release metadata from the lookup shared with auto-update.
        "releases" => pub releases: Vec<CafeMetricsRelease>,
    }
}

wire_struct! {
    pub struct CafeMetricsResolveAdmissionRequestFailed {
        "kind" => pub kind: CafeMetricsResolveAdmissionRequestFailedKind,
        /// Finite non-negative lookup duration in milliseconds.
        "lookupDurationMs" => pub lookup_duration_ms: f64,
    }
}

wire_struct! {
    pub struct CafeMetricsResolveAdmissionResultApplied {
        "kind" => pub kind: CafeMetricsResolveAdmissionResultAppliedKind,
    }
}

wire_struct! {
    pub struct CafeMetricsResolveAdmissionResultNotStarted {
        "kind" => pub kind: CafeMetricsResolveAdmissionResultNotStartedKind,
    }
}

wire_struct! {
    pub struct CafeMetricsResolveAdmissionResultAlreadyResolved {
        "kind" => pub kind: CafeMetricsResolveAdmissionResultAlreadyResolvedKind,
    }
}

wire_struct! {
    pub struct CafeMetricsResolveAdmissionResultShutdown {
        "kind" => pub kind: CafeMetricsResolveAdmissionResultShutdownKind,
    }
}

wire_struct! {
    /// Versions and provider configuration for CAFE.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct CafeMetricsStartRequest {
        /// Effective comparison version and appVersion tag.
        "appVersion" => pub app_version: String,
        /// Raw package build version.
        "buildVersion" => pub build_version: String,
        /// Whether the host uses a custom model provider.
        "customProviderConfigured" => pub custom_provider_configured: bool,
        /// Embedded package identity. Omission enables the unbundled development fallback.
        "embeddedPackageIdentity" if is_none => pub embedded_package_identity: Option<CafeMetricsEmbeddedPackageIdentity>,
    }
}

wire_struct! {
    /// CAFE startup result.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct CafeMetricsStartResult {
        /// Refusal reason, absent on success.
        "reason" if is_none => pub reason: Option<CafeMetricsStartRefusal>,
        /// Whether this call started CAFE.
        "started" => pub started: bool,
    }
}

/// One unconsumed search candidate or installation plan to discard.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Clone, Default, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct CatalogReleasableHandle {
    /// Opaque handle returned by a catalog search or installation plan. Never log this value.
    pub handle: String,
    /// Kind of disposable handle. Selection references require catalog.select instead.
    pub kind: CatalogReleasableHandleKind,
}

impl std::fmt::Debug for CatalogReleasableHandle {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        f.debug_struct("CatalogReleasableHandle")
            .field("handle", &"<redacted>")
            .field("kind", &self.kind)
            .finish()
    }
}

wire_struct! {
    /// Discards unconsumed catalog handles in one collection without installing anything.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct CatalogReleaseHandlesRequest {
        /// Handles to discard. Results retain this order, including repeated handles.
        "handles" => pub handles: Vec<CatalogReleasableHandle>,
    }
}

wire_struct! {
    /// Event payload with its binary-asset references resolved to inline data.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct EventLogResolveBinaryReferencesResult {
        /// Resolved event `data` payload. Omitted when the event carries no binary-asset reference, so the original payload is already external.
        "data" if is_none => pub data: Option<serde_json::Value>,
    }
}

wire_struct! {
    /// Result of configuring GitHub MCP.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpConfigureGitHubResult {
        /// Whether GitHub MCP configuration changed.
        "changed" => pub changed: bool,
    }
}

wire_struct! {
    /// Operation-specific reply or a complete live-client callback frame.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpExternalClientResult {
        /// Operation-specific reply or callback frame. A null next value closes the channel.
        /// Memory opens return bridgeId, completion returns registered, and next returns
        /// {"kind":"memory","frameJson":"..."} for each complete client-to-server packet.
        "value" => pub value: serde_json::Value,
    }
}

wire_struct! {
    /// A caller-owned client's serializable MCP advertisement.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpExternalClientSnapshot {
        /// Original server configuration for policy and tool selection.
        "config" if is_none => pub config: Option<serde_json::Value>,
        /// Initialize instructions from the caller-owned MCP server.
        "instructions" if is_none => pub instructions: Option<String>,
        /// Backing server capabilities, not client capabilities.
        "serverCapabilities" if is_none => pub server_capabilities: Option<serde_json::Value>,
        /// MCP server name.
        "serverName" => pub server_name: String,
        /// MCP server version.
        "serverVersion" => pub server_version: String,
        /// Complete MCP tool descriptors, without executable JavaScript.
        "tools" => pub tools: Vec<serde_json::Value>,
    }
}

wire_struct! {
    /// Result of an original-host IDE operation.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpIdeClientResult {
        /// Whether this operation changed or addressed the current registration.
        "applied" => pub applied: bool,
        /// Opaque token returned only after successful registration.
        "token" if is_none => pub token: Option<String>,
    }
}

wire_struct! {
    /// Serializable snapshot of a host-owned IDE client.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpIdeClientSnapshot {
        /// Actual backing-server capabilities as JSON.
        "capabilitiesJson" => pub capabilities_json: String,
        /// Serializable configuration, without live client or transport objects.
        "configJson" if is_none => pub config_json: Option<String>,
        /// Logical server name.
        "serverName" => pub server_name: String,
        /// Backing server version.
        "serverVersion" => pub server_version: String,
        /// Complete MCP tool descriptors as JSON.
        "toolsJson" => pub tools_json: String,
    }
}

wire_struct! {
    /// Token projection for the existing host-delegated provider.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpOauthAuthenticateResult {
        /// Access token from the runtime-owned store.
        "accessToken" => pub access_token: String,
        /// Remaining lifetime in seconds when the issuer supplied an expiry.
        "expiresIn" if is_none => pub expires_in: Option<i64>,
        /// Token scheme. Defaults to Bearer.
        "tokenType" => pub token_type: String,
    }
}

wire_struct! {
    /// A pre-registered OAuth client for this attempt.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpOauthFlowStaticClientConfig {
        /// Pre-registered client identifier.
        "clientId" => pub client_id: String,
        /// Ephemeral secret that the runtime never persists.
        "clientSecret" if is_none => pub client_secret: Option<String>,
        /// OAuth grant override.
        "grantType" if is_none => pub grant_type: Option<McpOauthLoginGrantType>,
        /// Whether this client has no secret. Defaults to true.
        "publicClient" if is_none => pub public_client: Option<bool>,
        /// Scope used when the server omits its challenge scope.
        "scope" if is_none => pub scope: Option<String>,
    }
}

wire_struct! {
    /// Use the current session authorizer's store.
    pub struct McpOauthFlowStoreSession {
        "kind" => pub kind: McpOauthFlowStoreSessionKind,
    }
}

wire_struct! {
    /// Retain an isolated in-memory store until disposal or requester detachment.
    pub struct McpOauthFlowStoreMemory {
        "kind" => pub kind: McpOauthFlowStoreMemoryKind,
        /// Identity chosen by the host, scoped to this session requester.
        "storeId" => pub store_id: String,
    }
}

wire_struct! {
    /// Use the host's configured profile directory.
    pub struct McpOauthFlowStorePersistent {
        /// Profile directory containing the OAuth credential store.
        "configDir" => pub config_dir: String,
        "kind" => pub kind: McpOauthFlowStorePersistentKind,
        /// Identity chosen by the host, scoped to this session requester.
        "storeId" => pub store_id: String,
        /// Original store's effective token session. An empty value selects unscoped storage.
        "tokenSessionId" => pub token_session_id: String,
    }
}

wire_struct! {
    /// Call the original requester's OAuth store host effects.
    pub struct McpOauthFlowStoreCallback {
        "kind" => pub kind: McpOauthFlowStoreCallbackKind,
        /// Host-owned callback store identity.
        "storeId" => pub store_id: String,
    }
}

wire_struct! {
    /// The server accepted an unauthenticated initialize request.
    pub struct McpOauthTestConnectionResultConnected {
        "status" => pub status: McpOauthTestConnectionResultConnectedStatus,
    }
}

wire_struct! {
    /// The server refused the initialize request with an authentication challenge.
    pub struct McpOauthTestConnectionResultNeedsAuth {
        /// The transport's authentication error message.
        "error" => pub error: String,
        /// Exact refusing HTTP response, when the transport captured it.
        "httpResponse" if is_none => pub http_response: Option<McpOauthHttpResponse>,
        "status" => pub status: McpOauthTestConnectionResultNeedsAuthStatus,
        /// Raw WWW-Authenticate header, when the refusing response supplies one.
        "wwwAuthenticateHeader" if is_none => pub www_authenticate_header: Option<String>,
        /// Parsed challenge parameters from the refusing HTTP response.
        "wwwAuthenticateParams" if is_none => pub www_authenticate_params: Option<McpOauthWWWAuthenticateParams>,
    }
}

wire_struct! {
    /// The handshake failed for a reason other than authentication.
    pub struct McpOauthTestConnectionResultFailed {
        /// Transport or session policy failure detail.
        "error" => pub error: String,
        "status" => pub status: McpOauthTestConnectionResultFailedStatus,
    }
}

wire_struct! {
    /// Result of finishing an emergency compaction attempt.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct MemoryPressureFinishCompactionResult {
        /// Outcome the session's governor recorded.
        "recordedOutcome" => pub recorded_outcome: MemoryPressureRecordedOutcome,
    }
}

wire_struct! {
    /// The runtime's decision for a memory-pressure response.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct MemoryPressureRespondResult {
        /// Emergency compaction attempt the host must run and then finish with `memoryPressure.finishCompaction`. Absent when the runtime started no compaction.
        "attempt" if is_none => pub attempt: Option<i64>,
    }
}

wire_struct! {
    /// Default resolution only needs the catalog billing multiplier.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelDefaultResolutionBilling {
        /// Cost multiplier used by the default ordering.
        "multiplier" if is_none => pub multiplier: Option<f64>,
    }
}

/// A custom-model presence marker; descriptor values do not affect resolution.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Default, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct ModelDefaultResolutionCustomModel {}

wire_struct! {
    /// A captured catalog advisory. Unknown fields do not affect model resolution.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelDefaultResolutionIssue {
        /// Advisory code. Missing or non-string input reads as an empty string.
        "code" if is_none => pub code: Option<String>,
        /// Advisory text. Missing or non-string input reads as an empty string.
        "message" if is_none => pub message: Option<String>,
    }
}

wire_struct! {
    /// Policy state from the caller's catalog.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelDefaultResolutionPolicy {
        /// Model policy state, when supplied.
        "state" if is_none => pub state: Option<String>,
    }
}

/// Catalog facts used by default resolution, with the original catalog field names.
/// Other catalog fields do not affect resolution and are ignored on input.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Default, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct ModelDefaultResolutionCatalogEntry {
    /// Billing facts used to select an eligible default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub billing: Option<ModelDefaultResolutionBilling>,
    /// Presence allows warn-only issues on a custom model.
    #[serde(rename = "custom_model", skip_serializing_if = "Option::is_none")]
    pub custom_model: Option<ModelDefaultResolutionCustomModel>,
    /// Model identifier.
    pub id: String,
    /// Issues used for availability, family aliases, and limitation warnings.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub issues: Option<Vec<ModelDefaultResolutionIssue>>,
    /// False excludes a provider model from default fallback.
    #[serde(
        rename = "model_picker_enabled",
        skip_serializing_if = "Option::is_none"
    )]
    pub model_picker_enabled: Option<bool>,
    /// Provider identity used to validate saved provider/model pairs.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model_provider_id: Option<String>,
    /// Display name used in limitation warnings.
    pub name: String,
    /// Catalog policy state.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub policy: Option<ModelDefaultResolutionPolicy>,
    /// Preview models cannot satisfy a saved family alias.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub preview: Option<bool>,
}

wire_struct! {
    /// Selects the controller's local session projection for an Auto picker read.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelHostAutoAvailabilityRequest {
        /// Session identifier in the controller's runtime.
        "sessionId" => pub session_id: SessionId,
    }
}

wire_struct! {
    /// Filesystem and environment context used to resolve model-picker settings.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelPickerSettingsContext {
        /// Optional Copilot configuration directory containing persisted settings.
        "configDir" if is_none => pub config_dir: Option<String>,
        /// Environment variables consulted while resolving model-picker settings.
        "environment" => pub environment: serde_json::Value,
        /// User home directory used when resolving persisted settings.
        "homeDirectory" => pub home_directory: String,
    }
}

wire_struct! {
    /// Host inputs for resolving the default model without retaining an agent's selection.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelResolveDefaultRequest {
        /// Original local attachment, supplied only by the trusted CLI bridge.
        "attachId" if is_none => pub attach_id: Option<i64>,
        /// Whether the session currently permits Auto as a fallback.
        "autoAvailable" => pub auto_available: bool,
        /// Explicit command-line selection, when present.
        "cliModel" if is_none => pub cli_model: Option<String>,
        /// The host's current GPT-default experiment evaluation.
        "gptDefaultEnabled" => pub gpt_default_enabled: bool,
        /// Staff status captured by the host. Missing status means false.
        "isStaff" if is_none => pub is_staff: Option<bool>,
        /// The caller's exact catalog snapshot, in its original order.
        /// An unavailable catalog must be an empty array, not a cached session catalog.
        "models" => pub models: Vec<ModelDefaultResolutionCatalogEntry>,
        /// Settings paths and host environment, read afresh for this request.
        "settingsContext" => pub settings_context: ModelPickerSettingsContext,
    }
}

wire_struct! {
    /// Default selection facts. Resolution does not change the session or persisted settings.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelResolveDefaultResult {
        /// Resolved model, omitted when no supported default exists.
        "modelId" if is_none => pub model_id: Option<String>,
        /// Provider identity attached to the resolved saved selection.
        "providerId" if is_none => pub provider_id: Option<String>,
        /// Reasoning effort to restore. Null explicitly clears an agent override.
        "reasoningEffort" => pub reasoning_effort: Option<String>,
        /// Resolver source annotation, distinct from a later model-switch source.
        "source" => pub source: String,
        /// Nonfatal selection warning. The runtime also logs resolver diagnostics.
        "warning" if is_none => pub warning: Option<String>,
    }
}

/// Catalog facts used to resolve the selected model.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Default, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct ModelResolveSelectionCatalogEntry {
    /// Billing facts used for default selection.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub billing: Option<ModelDefaultResolutionBilling>,
    /// Presence identifies a custom model.
    #[serde(rename = "custom_model", skip_serializing_if = "Option::is_none")]
    pub custom_model: Option<ModelDefaultResolutionCustomModel>,
    /// Model identifier.
    pub id: String,
    /// Availability and limitation advisories.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub issues: Option<Vec<ModelDefaultResolutionIssue>>,
    /// Whether this model is eligible for picker fallback.
    #[serde(
        rename = "model_picker_enabled",
        skip_serializing_if = "Option::is_none"
    )]
    pub model_picker_enabled: Option<bool>,
    /// Provider identity attached to this model.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub model_provider_id: Option<String>,
    /// Display name for diagnostic messages.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// Catalog policy state.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub policy: Option<ModelDefaultResolutionPolicy>,
    /// Preview state used for family aliases.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub preview: Option<bool>,
    /// Provider metadata, including a fallback provider identity.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub provider: Option<serde_json::Value>,
}

wire_struct! {
    /// Selected model facts captured before resolution.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelResolveSelectionCurrent {
        /// Selected model ID.
        "modelId" if is_none => pub model_id: Option<String>,
        /// Selected provider ID.
        "providerId" if is_none => pub provider_id: Option<String>,
        /// Selected reasoning effort.
        "reasoningEffort" if is_none => pub reasoning_effort: Option<String>,
    }
}

wire_struct! {
    /// Host environment fields that affect model selection.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelResolveSelectionEnvironment {
        /// Agent model from the environment.
        "agentModel" if is_none => pub agent_model: Option<String>,
        /// Whether alternate providers are enabled.
        "altProvidersEnabled" => pub alt_providers_enabled: bool,
        /// Model from the environment.
        "model" if is_none => pub model: Option<String>,
    }
}

wire_struct! {
    /// User settings that affect model selection.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelResolveSelectionSettings {
        /// Saved reasoning effort.
        "effortLevel" if is_none => pub effort_level: Option<String>,
        /// Saved model ID.
        "model" if is_none => pub model: Option<String>,
        /// Saved provider ID.
        "modelProviderId" if is_none => pub model_provider_id: Option<String>,
    }
}

wire_struct! {
    /// Captured host inputs for resolving a session's selected model.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelResolveSelectionRequest {
        /// Whether Auto is available.
        "autoAvailable" => pub auto_available: bool,
        /// Explicit command-line selection.
        "cliModel" if is_none => pub cli_model: Option<String>,
        /// The model selection captured before resolution.
        "current" => pub current: ModelResolveSelectionCurrent,
        /// The calling host's model environment snapshot.
        "environment" => pub environment: ModelResolveSelectionEnvironment,
        /// Whether the GPT default experiment is enabled.
        "gptDefaultEnabled" => pub gpt_default_enabled: bool,
        /// The calling host's staff status.
        "isStaff" if is_none => pub is_staff: Option<bool>,
        /// Composed startup mode for a fresh session with a managed model.
        "managedModelDefaultMode" if is_none => pub managed_model_default_mode: Option<String>,
        /// The captured catalog, or absent when no catalog was loaded.
        "models" if is_none => pub models: Option<Vec<ModelResolveSelectionCatalogEntry>>,
        /// The calling host's provider context identity.
        "providerContextId" if is_none => pub provider_context_id: Option<String>,
        /// Provider model IDs in discovery order.
        "providerDiscoveredModelIds" if is_none => pub provider_discovered_model_ids: Option<Vec<String>>,
        /// The session model experiment assignment.
        "sessionModelOverride" if is_none => pub session_model_override: Option<String>,
        /// The effective user settings snapshot.
        "settings" => pub settings: ModelResolveSelectionSettings,
    }
}

wire_struct! {
    /// Selection facts without mutating the session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelResolveSelectionResult {
        /// Resolved model ID, if available.
        "modelId" if is_none => pub model_id: Option<String>,
        /// Resolved provider ID, if available.
        "providerId" if is_none => pub provider_id: Option<String>,
        /// Source of the selected model.
        "source" => pub source: String,
    }
}

wire_struct! {
    /// A message the host shows before its first turn.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelsHeadlessConfigurationMessage {
        /// Message level: `info` or `warning`.
        "level" => pub level: String,
        /// Message text.
        "text" => pub text: String,
    }
}

wire_struct! {
    /// The model selection a non-interactive host validates before its first turn.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelsResolveHeadlessConfigurationRequest {
        /// Model the host pins for its agent, which owns reasoning-effort semantics when set.
        "agentModel" if is_none => pub agent_model: Option<String>,
        /// Whether alternative model providers are enabled.
        "altProvidersEnabled" => pub alt_providers_enabled: bool,
        /// Model named on the command line.
        "cliModel" if is_none => pub cli_model: Option<String>,
        /// Reasoning effort named on the command line.
        "cliReasoningEffort" if is_none => pub cli_reasoning_effort: Option<String>,
        /// Reasoning effort named in the merged settings.
        "configReasoningEffort" if is_none => pub config_reasoning_effort: Option<String>,
        /// Agent mode the session starts in.
        "initialAgentMode" if is_none => pub initial_agent_mode: Option<String>,
        /// Model the session had before the host selected one.
        "initialModel" if is_none => pub initial_model: Option<String>,
        /// Model family the merged settings select.
        "modelFamily" if is_none => pub model_family: Option<String>,
        /// Model entries from a successful `session.model.list`. Omitted when the host has no catalog.
        "models" if is_none => pub models: Option<Vec<serde_json::Value>>,
        /// Context tier named in the merged settings for plan mode.
        "planContextTier" if is_none => pub plan_context_tier: Option<String>,
        /// Model named in the merged settings for plan mode.
        "planModel" if is_none => pub plan_model: Option<String>,
        /// Reasoning effort named in the merged settings for plan mode.
        "planReasoningEffort" if is_none => pub plan_reasoning_effort: Option<String>,
        /// Whether the host configured a custom model provider.
        "providerConfigured" => pub provider_configured: bool,
        /// Model the host selected for the session.
        "selectedModel" => pub selected_model: String,
        /// Session the host runs the turn in.
        "sessionId" => pub session_id: SessionId,
        /// Reasoning effort the session currently holds.
        "sessionReasoningEffort" if is_none => pub session_reasoning_effort: Option<String>,
        /// Whether the user has token-based billing.
        "tokenBasedBilling" => pub token_based_billing: bool,
    }
}

wire_struct! {
    /// The validated model, reasoning effort, and plan-mode selection for a non-interactive first turn.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelsResolveHeadlessConfigurationResult {
        /// Model the turn runs on.
        "effectiveModel" => pub effective_model: String,
        /// Error that stops the run, when the selection is not valid.
        "fatalError" if is_none => pub fatal_error: Option<String>,
        /// Messages to show before the turn.
        "messages" => pub messages: Vec<ModelsHeadlessConfigurationMessage>,
        /// Plan-mode context tier.
        "planContextTier" if is_none => pub plan_context_tier: Option<String>,
        /// Validated plan-mode model.
        "planModel" if is_none => pub plan_model: Option<String>,
        /// Validated plan-mode reasoning effort.
        "planReasoningEffort" if is_none => pub plan_reasoning_effort: Option<String>,
        /// Reasoning effort the turn runs with.
        "reasoningEffort" if is_none => pub reasoning_effort: Option<String>,
        /// Model the host must switch the session to, when it differs from the selection.
        "switchModel" if is_none => pub switch_model: Option<String>,
    }
}

wire_struct! {
    /// Who answered a prompt and how. A label saying a person answered (`source` `human_response`) gives the answer human authority for Assisted Permissions: for permission prompts it becomes `permission.completed.decisionSource`, and with `responseCapability` `interactive` it also covers `ask_user`, user-input and plan-review answers. The runtime accepts that claim only from the session's authenticated owning, non-extension connection, the in-process host, or a Mission Control answer the session owner wrote; any other answer settles without it. Other fields attribute the decision in telemetry.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct PermissionDecisionContext {
        /// Disposition of the permission request as observed by the responding client.
        "outcome" => pub outcome: PermissionDecisionOutcome,
        /// Whether the responding client could ask a user interactively, was running headlessly, or had no response path. Omit when the client cannot determine this authoritatively.
        "responseCapability" if is_none => pub response_capability: Option<PermissionResponseCapability>,
        /// Controlled reason or actor responsible for the response.
        "source" => pub source: PermissionDecisionSource,
        /// Client surface that submitted the response.
        "surface" => pub surface: PermissionDecisionSurface,
        /// Optional user-authored explanation of this decision, independent of approval scope. Collected for accepted human responses to Assisted Permissions prompts: in restricted telemetry, or, when the prompt's `assistedApproval.userFeedbackUpload` is true, uploaded to GitHub with the redacted session event log after the user consents. Never persisted in session history, sent to the agent or judge, or used to create approval rules. Existing rejection feedback is separate.
        "userFeedback" if is_none => pub user_feedback: Option<String>,
    }
}

wire_struct! {
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ProtocolStaticSectionOverride {
        /// Declarative operation applied to the section.
        "action" => pub action: ProtocolStaticSectionAction,
        /// Optional content used by replace, append, and prepend operations.
        "content" if is_none => pub content: Option<String>,
    }
}

wire_struct! {
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ProtocolSystemMessageAppendConfig {
        /// Text appended to the standard system prompt.
        "content" if is_none => pub content: Option<String>,
        /// Append-mode discriminator. Omission also selects append mode.
        "mode" if is_none => pub mode: Option<ProtocolAppendMode>,
    }
}

wire_struct! {
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ProtocolSystemMessageCustomizeConfig {
        /// Text appended after the customized sections.
        "content" if is_none => pub content: Option<String>,
        /// Customize-mode discriminator.
        "mode" => pub mode: ProtocolCustomizeMode,
        /// Named standard-prompt section overrides.
        "sections" if is_none => pub sections: Option<HashMap<String, serde_json::Value>>,
    }
}

wire_struct! {
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SystemMessageBlock {
        /// Whether providers with explicit prompt caching should place a cache breakpoint after this block.
        "cacheBreakpoint" if is_none => pub cache_breakpoint: Option<bool>,
        /// Text content for this system-message block.
        "content" => pub content: String,
        /// Whether the block is static and may be cached independently of dynamic prompt content.
        "isStatic" if is_none => pub is_static: Option<bool>,
    }
}

wire_struct! {
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ProtocolSystemMessageReplaceConfig {
        /// Complete replacement system-message text.
        "content" => pub content: String,
        /// Optional structured blocks corresponding to the replacement content.
        "contentBlocks" if is_none => pub content_blocks: Option<Vec<SystemMessageBlock>>,
        /// Replace-mode discriminator.
        "mode" => pub mode: ProtocolReplaceMode,
    }
}

wire_struct! {
    /// Inputs for resolving a host provider context.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ProviderContextResolveRequest {
        /// Model selected by the host, when present.
        "cliModel" if is_none => pub cli_model: Option<String>,
        /// Whether the host selected the path explicitly.
        "isExplicitSource" => pub is_explicit_source: bool,
        /// Path to the host's provider configuration file. Native wire requests can omit this path for environment-only resolution.
        "path" => pub path: String,
    }
}

wire_struct! {
    /// Provider context and diagnostics for the host.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ProviderContextResolveResult {
        /// Whether a provider context was configured.
        "configured" => pub configured: bool,
        /// Opaque identifier of the configured provider context.
        "contextId" if is_none => pub context_id: Option<String>,
        /// Provider configuration errors.
        "errors" => pub errors: Vec<String>,
        /// Whether GHES credentials were ignored because offline mode is disabled.
        "ghesCredentialsIgnoredOfflineOff" => pub ghes_credentials_ignored_offline_off: bool,
        /// Whether the provider is a GHES provider.
        "isGhes" => pub is_ghes: bool,
        /// Selected model identifier, when present.
        "modelId" if is_none => pub model_id: Option<String>,
        /// Nonfatal diagnostics.
        "warnings" => pub warnings: Vec<String>,
    }
}

wire_struct! {
    /// The runtime-registered task link for this session. The URL is null when no Mission Control attachment exists.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct RemoteGetFrontendUrlResult {
        /// Registered task URL, including its configured frontend origin, or null without an attachment.
        "frontendUrl" => pub frontend_url: Option<String>,
    }
}

wire_struct! {
    /// Reads the task link this host registered for a session it does not own.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct RemoteGetRegisteredFrontendUrlRequest {
        /// Public identity of the session that the task link was registered for.
        "publicSessionId" => pub public_session_id: String,
    }
}

wire_struct! {
    /// Forwards the runtime's own `tracing` records to the calling host.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct RuntimeLogForwardRequest {
        /// The most verbose record level to forward when forwarding starts.
        "maxLevel" => pub max_level: FileLogLevel,
    }
}

wire_struct! {
    /// Existing result of the sandbox operation on its original transport owner.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SandboxInvokeOwnedResult {
        /// Operation-specific result, including null for operations without a value.
        "value" => pub value: serde_json::Value,
    }
}

wire_struct! {
    /// One local RPC attachment, not the current route for a session ID.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SandboxTransportOwnerLocalRpc {
        /// Identity of the original authenticated attachment.
        "attachId" => pub attach_id: i64,
        /// Original sandbox transport owner discriminator.
        "kind" => pub kind: SandboxTransportOwnerLocalRpcKind,
    }
}

wire_struct! {
    /// One AHP connection and its runtime-bound session channel.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SandboxTransportOwnerAhp {
        /// Original sandbox transport owner discriminator.
        "kind" => pub kind: SandboxTransportOwnerAhpKind,
        /// Identity of the original relay connection.
        "relayId" => pub relay_id: i64,
        /// Owner-side session channel bound to the local presentation session.
        "sessionUri" => pub session_uri: String,
    }
}

wire_struct! {
    /// Result of adding a model to the saved provider configuration.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SavedProviderConfigurationAddModelResult {
        /// True when this operation created the provider row.
        "providerAdded" => pub provider_added: bool,
    }
}

wire_struct! {
    /// Result of sending a user message
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SendResult {
        /// Unique identifier assigned to the message
        "messageId" => pub message_id: String,
    }
}

wire_struct! {
    /// Runtime acceptance of a controller event.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionEventPublishResult {
        /// The accepted event's identity.
        "eventId" => pub event_id: String,
    }
}

wire_struct! {
    /// Diagnostics from reloading skill definitions, with warnings and errors as separate lists.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SkillsLoadDiagnostics {
        /// Errors emitted while loading skills (e.g. skills that failed to load entirely)
        "errors" => pub errors: Vec<String>,
        /// Warnings emitted while loading skills (e.g. skills that loaded but had issues)
        "warnings" => pub warnings: Vec<String>,
    }
}

wire_struct! {
    /// Explicit host approval for account-authenticated MCP endpoints.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpGitHubAuthPrepareRequest {
        /// Additional MCP configuration before approved servers leave ordinary configuration.
        "additionalConfigJson" => pub additional_config_json: String,
        /// Explicit server-name and exact-origin approvals from the host command line.
        "specifications" => pub specifications: Vec<String>,
    }
}

wire_struct! {
    /// Configuration after the original engine retains approved account-authenticated servers.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpGitHubAuthPrepareResult {
        /// Remaining ordinary MCP configuration. Approval grants never leave the engine.
        "additionalConfigJson" => pub additional_config_json: String,
    }
}

wire_struct! {
    /// Provider context and diagnostics for the host.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ProvidersResolveContextResult {
        /// Whether a provider context was configured.
        "configured" => pub configured: bool,
        /// Opaque identifier of the configured provider context.
        "contextId" if is_none => pub context_id: Option<String>,
        /// Provider configuration errors.
        "errors" => pub errors: Vec<String>,
        /// Whether GHES credentials were ignored because offline mode is disabled.
        "ghesCredentialsIgnoredOfflineOff" => pub ghes_credentials_ignored_offline_off: bool,
        /// Whether the provider is a GHES provider.
        "isGhes" => pub is_ghes: bool,
        /// Selected model identifier, when present.
        "modelId" if is_none => pub model_id: Option<String>,
        /// Nonfatal diagnostics.
        "warnings" => pub warnings: Vec<String>,
    }
}

wire_struct! {
    /// A session created at the remote source and its refreshed connection snapshot.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionsCreateSessionResult {
        /// Connection state after the source refreshed its catalog.
        "stateJson" => pub state_json: String,
        /// Remote AHP session URI.
        "uri" => pub uri: String,
    }
}

wire_struct! {
    /// The selected source catalog row.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionsSelectSessionResult {
        /// Serialized AHP session summary, or null when no row matches.
        "summaryJson" => pub summary_json: Option<String>,
    }
}

wire_struct! {
    /// The connection's current protocol snapshot and negotiated client identity.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionsCreateResult {
        /// Effective client identity, including any Mission Control assignment.
        "clientId" => pub client_id: String,
        /// Opaque connection identifier scoped to the originating SDK connection.
        "connectionId" => pub connection_id: String,
        /// Serialized AHP relay state, including its monotonic revision.
        "stateJson" => pub state_json: String,
    }
}

wire_struct! {
    /// A registered runtime session and its independent attachment lease.
    /// Read session.remote.readProjection before using host state.
    /// The first read waits for subscription readiness and reports initialization errors.
    /// Release the lease if initialization fails.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionsAttachSessionResult {
        /// Lease for independent facade teardown on this SDK connection.
        "attachmentId" => pub attachment_id: String,
        /// Host metadata used for the SDK attachment.
        "metadata" => pub metadata: AhpSessionMetadata,
        /// Runtime identity, distinct from the host's AHP URI.
        "sessionId" => pub session_id: SessionId,
    }
}

wire_struct! {
    /// The connection's current protocol snapshot and negotiated client identity.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionsConnectResult {
        /// Effective client identity, including any Mission Control assignment.
        "clientId" => pub client_id: String,
        /// Opaque connection identifier scoped to the originating SDK connection.
        "connectionId" => pub connection_id: String,
        /// Serialized AHP relay state, including its monotonic revision.
        "stateJson" => pub state_json: String,
    }
}

wire_struct! {
    /// The connection's current protocol snapshot and negotiated client identity.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionsReconnectResult {
        /// Effective client identity, including any Mission Control assignment.
        "clientId" => pub client_id: String,
        /// Opaque connection identifier scoped to the originating SDK connection.
        "connectionId" => pub connection_id: String,
        /// Serialized AHP relay state, including its monotonic revision.
        "stateJson" => pub state_json: String,
    }
}

wire_struct! {
    /// The connection's current protocol snapshot and negotiated client identity.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionsRefreshResult {
        /// Effective client identity, including any Mission Control assignment.
        "clientId" => pub client_id: String,
        /// Opaque connection identifier scoped to the originating SDK connection.
        "connectionId" => pub connection_id: String,
        /// Serialized AHP relay state, including its monotonic revision.
        "stateJson" => pub state_json: String,
    }
}

wire_struct! {
    /// Events admitted for this connection, in protocol order.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionsReadEventsResult {
        /// The next queued events. Empty only after disposal.
        "events" => pub events: Vec<AhpConnectionEvent>,
    }
}

wire_struct! {
    /// Identifies a diagnostic log owned by the originating SDK connection.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct AhpConnectionLogsOpenResult {
        /// Opaque identifier returned by ahp.connectionLogs.open.
        "logId" => pub log_id: String,
    }
}

wire_struct! {
    /// Selection facts without mutating the session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelsResolveSelectionResult {
        /// Resolved model ID, if available.
        "modelId" if is_none => pub model_id: Option<String>,
        /// Resolved provider ID, if available.
        "providerId" if is_none => pub provider_id: Option<String>,
        /// Source of the selected model.
        "source" => pub source: String,
    }
}

wire_struct! {
    /// Default selection facts. Resolution does not change the session or persisted settings.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ModelsResolveDefaultResult {
        /// Resolved model, omitted when no supported default exists.
        "modelId" if is_none => pub model_id: Option<String>,
        /// Provider identity attached to the resolved saved selection.
        "providerId" if is_none => pub provider_id: Option<String>,
        /// Reasoning effort to restore. Null explicitly clears an agent override.
        "reasoningEffort" => pub reasoning_effort: Option<String>,
        /// Resolver source annotation, distinct from a later model-switch source.
        "source" => pub source: String,
        /// Nonfatal selection warning. The runtime also logs resolver diagnostics.
        "warning" if is_none => pub warning: Option<String>,
    }
}

wire_struct! {
    /// The runtime-registered task link for this session. The URL is null when no Mission Control attachment exists.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct RemoteGetRegisteredFrontendUrlResult {
        /// Registered task URL, including its configured frontend origin, or null without an attachment.
        "frontendUrl" => pub frontend_url: Option<String>,
    }
}

wire_struct! {
    /// Result of adding a model to the saved provider configuration.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct ProvidersSourceAddModelResult {
        /// True when this operation created the provider row.
        "providerAdded" => pub provider_added: bool,
    }
}

wire_struct! {
    /// Preliminary flush or final disposal.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct CafeMetricsShutdownRequest {
        /// Send at most one batch without stopping recording. Omission means disposal.
        "flushOnly" if is_none => pub flush_only: Option<bool>,
    }
}

wire_struct! {
    /// Configuration after the original engine retains approved account-authenticated servers.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpSourcePrepareGitHubAuthResult {
        /// Remaining ordinary MCP configuration. Approval grants never leave the engine.
        "additionalConfigJson" => pub additional_config_json: String,
    }
}

wire_struct! {
    /// Object envelope for one trusted live-client transport operation.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpExternalClientExchangeParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// The operation and its serializable arguments.
        "request" => pub request: serde_json::Value,
    }
}

wire_struct! {
    /// Operation-specific reply or a complete live-client callback frame.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpExternalClientExchangeResult {
        /// Operation-specific reply or callback frame. A null next value closes the channel.
        /// Memory opens return bridgeId, completion returns registered, and next returns
        /// {"kind":"memory","frameJson":"..."} for each complete client-to-server packet.
        "value" => pub value: serde_json::Value,
    }
}

wire_struct! {
    /// Credential-free authentication identity used to configure GitHub MCP.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct McpConfigureGitHubRequest {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Credential-free authentication identity for GitHub MCP configuration. The field retains its legacy opaque schema for compatibility.
        "authInfo" => pub auth_info: serde_json::Value,
    }
}

wire_struct! {
    /// Result of configuring GitHub MCP.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpConfigureGitHubResult {
        /// Whether GitHub MCP configuration changed.
        "changed" => pub changed: bool,
    }
}

wire_struct! {
    /// Correlation identity reserved before an effectful authentication request.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpOauthPrepareFlowParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Host-chosen identity, unique within this session requester.
        "flowId" => pub flow_id: String,
    }
}

wire_struct! {
    /// Correlation identity reserved before an effectful authentication request.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpOauthCancelFlowParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Host-chosen identity, unique within this session requester.
        "flowId" => pub flow_id: String,
    }
}

/// Full host-driven authentication for an arbitrary, possibly unsaved, MCP URL.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Default, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct SessionMcpOauthAuthenticateParams {
    /// Target session identifier
    pub session_id: SessionId,
    /// Correlation identity reserved through prepareFlow.
    pub flow_id: String,
    /// MCP endpoint, without a requirement for saved configuration.
    pub server_url: String,
    /// Use environment session claims for a hostless compatibility call, while retaining this requester's egress authority.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sessionless: Option<bool>,
    /// Credential owner. Omission uses the authoritative session store.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub store: Option<McpOauthFlowStore>,
    /// Proxy fallback when the session has not published an egress entry.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sandbox_proxy: Option<String>,
    /// Static OAuth client settings for this attempt.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub static_client_config: Option<McpOauthFlowStaticClientConfig>,
    /// Space-delimited OAuth scopes configured for the server, used when the server challenge omits scope.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub configured_scope: Option<String>,
    /// Bypass cached grants for explicit account selection.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub force_reauth: Option<bool>,
    /// Fail with browser_required when silent authentication cannot complete.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub browserless: Option<bool>,
    /// Start device authorization instead of a browser flow.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub force_device_code: Option<bool>,
    /// Let the host present the authorization URL without a runtime browser launch.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub skip_browser_open: Option<bool>,
    /// Authorization timeout in milliseconds. Defaults to five minutes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub authorization_timeout_ms: Option<i64>,
    /// Override the device authorization poll interval in milliseconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub device_code_poll_interval_ms: Option<i64>,
    /// Delay before the runtime offers device authorization.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub device_code_offer_timeout_ms: Option<i64>,
    /// Display name for new dynamic client registrations.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_name: Option<String>,
    /// Client metadata document URL. Omission uses the session identity.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_id_metadata_url: Option<String>,
    /// Text displayed after a successful loopback callback.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub callback_success_message: Option<String>,
    /// Fixed callback port. A busy port fails without fallback.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub redirect_port: Option<i64>,
    /// Custom callback path for the OAuth loopback redirect URI.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub redirect_path: Option<String>,
    /// Reject the cached access token but permit a refresh grant.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub skip_cached_access_token: Option<bool>,
    /// Preserve previously granted scopes during additional consent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub include_existing_token_scopes: Option<bool>,
    /// Preserve replacement policy when another pending flow owns consent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub preserve_pending_flow_replacement_flags: Option<bool>,
    /// Challenge captured by the host, including an empty challenge.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub www_authenticate_params: Option<McpOauthWWWAuthenticateParams>,
    /// Raw protected-resource metadata already fetched by the host.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resource_metadata: Option<String>,
    /// Configured MCP server name, shown in the account broker's sign-in window title.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub server_name: Option<String>,
}

wire_struct! {
    /// Token projection for the existing host-delegated provider.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpOauthAuthenticateResult {
        /// Access token from the runtime-owned store.
        "accessToken" => pub access_token: String,
        /// Remaining lifetime in seconds when the issuer supplied an expiry.
        "expiresIn" if is_none => pub expires_in: Option<i64>,
        /// Token scheme. Defaults to Bearer.
        "tokenType" => pub token_type: String,
    }
}

wire_struct! {
    /// A narrow token-validity query against the chosen credential owner.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpOauthHasValidTokensParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Runtime OAuth credential key.
        "storeKey" => pub store_key: String,
        /// Preserve hostless credential and account selection.
        "sessionless" if is_none => pub sessionless: Option<bool>,
        /// Credential owner. Omission uses the authoritative session store.
        "store" if is_none => pub store: Option<McpOauthFlowStore>,
        /// Static client identity required for refresh, when configured.
        "staticClientConfig" if is_none => pub static_client_config: Option<McpOauthFlowStaticClientConfig>,
    }
}

wire_struct! {
    /// A narrow token-validity query against the chosen credential owner.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpOauthTryRefreshTokensParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Runtime OAuth credential key.
        "storeKey" => pub store_key: String,
        /// Preserve hostless credential and account selection.
        "sessionless" if is_none => pub sessionless: Option<bool>,
        /// Credential owner. Omission uses the authoritative session store.
        "store" if is_none => pub store: Option<McpOauthFlowStore>,
        /// Static client identity required for refresh, when configured.
        "staticClientConfig" if is_none => pub static_client_config: Option<McpOauthFlowStaticClientConfig>,
    }
}

wire_struct! {
    /// Persist a confidential client's static secret without exposing token-store CRUD.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpOauthSaveStaticClientSecretParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Runtime OAuth credential key.
        "storeKey" => pub store_key: String,
        /// Preserve hostless credential and account selection.
        "sessionless" if is_none => pub sessionless: Option<bool>,
        /// Secret to persist in the selected credential owner.
        "secret" => pub secret: String,
        /// Credential owner. Omission uses the authoritative session store.
        "store" if is_none => pub store: Option<McpOauthFlowStore>,
    }
}

wire_struct! {
    /// Dispose an explicit host store without altering the session authorizer's owner.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpOauthDisposeStoreParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Host-selected identity of the explicit store.
        "storeId" => pub store_id: String,
    }
}

wire_struct! {
    /// Tokenless initialize handshake for a possibly unsaved remote MCP server.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpOauthTestConnectionParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Remote endpoint to initialize without an OAuth token.
        "url" => pub url: String,
        /// Transport. Omission selects Streamable HTTP.
        "type" if is_none => pub r#type: Option<McpOauthTestConnectionTransport>,
        /// Headers sent during the handshake.
        "headers" if is_none => pub headers: Option<HashMap<String, String>>,
        /// Proxy fallback when no session egress entry exists.
        "sandboxProxy" if is_none => pub sandbox_proxy: Option<String>,
    }
}

wire_struct! {
    /// Derive a credential key through the selected account and store owner.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpOauthStoreKeyParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// MCP endpoint whose credentials the key identifies.
        "serverUrl" => pub server_url: String,
        /// Static OAuth client identity, when configured.
        "clientId" if is_none => pub client_id: Option<String>,
        /// Metadata document identity when no static client is configured.
        "clientIdMetadataUrl" if is_none => pub client_id_metadata_url: Option<String>,
        /// Credential owner. Omission uses the authoritative session store.
        "store" if is_none => pub store: Option<McpOauthFlowStore>,
        /// Preserve hostless credential and account selection.
        "sessionless" if is_none => pub sessionless: Option<bool>,
    }
}

wire_struct! {
    /// Publishes a controller event through the runtime-owned session log.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionEventLogPublishParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Controller-assigned UUID returned to its synchronous UI caller.
        "eventId" => pub event_id: String,
        /// Existing session event type.
        "eventType" => pub event_type: String,
        /// Serialized event payload.
        "dataJson" => pub data_json: String,
        /// Whether this event belongs only to the live event stream.
        "ephemeral" => pub ephemeral: bool,
        /// Optional agent attribution.
        "agentId" if is_none => pub agent_id: Option<String>,
    }
}

wire_struct! {
    /// Runtime acceptance of a controller event.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionEventLogPublishResult {
        /// The accepted event's identity.
        "eventId" => pub event_id: String,
    }
}

wire_struct! {
    /// Type and payload of a session event whose binary-asset references to resolve.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct EventLogResolveBinaryReferencesRequest {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Session event type, for example `tool.execution_complete`.
        "eventType" => pub event_type: String,
        /// Session event `data` payload, as the session recorded it.
        "data" => pub data: serde_json::Value,
    }
}

wire_struct! {
    /// Event payload with its binary-asset references resolved to inline data.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionEventLogResolveBinaryReferencesResult {
        /// Resolved event `data` payload. Omitted when the event carries no binary-asset reference, so the original payload is already external.
        "data" if is_none => pub data: Option<serde_json::Value>,
    }
}

wire_struct! {
    /// Request for one phase of replacing an attached session's transport subscription.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionRemoteReattachParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Release or restore operation for the caller's attachment lease.
        "phase" => pub phase: serde_json::Value,
    }
}

wire_struct! {
    /// Runtime generation that fences the two subscription replacement phases.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionRemoteReattachResult {
        /// Generation released or restored by this operation.
        "generation" => pub generation: i64,
    }
}

wire_struct! {
    /// Reads the host-owned collaboration and pending-request projection.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionRemoteReadProjectionParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Last observed revision. An unchanged projection waits for an update.
        "afterRevision" if is_none => pub after_revision: Option<i64>,
    }
}

wire_struct! {
    /// A read-only host projection for clients with synchronous render paths.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionRemoteReadProjectionResult {
        /// Whether this attachment has closed.
        "closed" => pub closed: bool,
        /// Monotonic revision within this attachment.
        "revision" => pub revision: i64,
        /// Serialized collaboration, approval, and pending-request snapshot.
        "snapshotJson" => pub snapshot_json: String,
    }
}

wire_struct! {
    /// One trusted CLI host's message and its invocation-local admission identity.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionRemoteSendWithAdmissionParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Opaque identity registered by the originating client before this request.
        "admissionId" => pub admission_id: String,
        /// Serialized canonical SendRequest, including clientTurnId and all supplied message options.
        /// The runtime validates these options and owns their preparation and routing.
        "requestJson" => pub request_json: String,
    }
}

wire_struct! {
    /// Result of sending a user message
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionRemoteSendWithAdmissionResult {
        /// Unique identifier assigned to the message
        "messageId" => pub message_id: String,
    }
}

wire_struct! {
    /// Publishes this client's collaboration state through the AHP host.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionRemotePublishStateParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Latest composer text, when the composer changes.
        "draftText" if is_none => pub draft_text: Option<String>,
        /// Serialized peer view, when the visible surfaces change.
        "viewJson" if is_none => pub view_json: Option<String>,
    }
}

/// Request for an admitted host to use its original remote sandbox owner.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct SessionSandboxInvokeOwnedParams {
    /// Target session identifier
    pub session_id: SessionId,
    /// Transport selector; runtime authority and bindings still govern access.
    pub owner: SandboxTransportOwner,
    /// Typed operation and its existing request parameters.
    pub operation: serde_json::Value,
}

wire_struct! {
    /// Existing result of the sandbox operation on its original transport owner.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionSandboxInvokeOwnedResult {
        /// Operation-specific result, including null for operations without a value.
        "value" => pub value: serde_json::Value,
    }
}

wire_struct! {
    /// Closes a canvas through its original owned or attached session namespace.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct CanvasSourceCloseRequest {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Open canvas instance identifier
        "instanceId" => pub instance_id: String,
        /// Exact authenticated local attachment identifier. Omit for the SDK connection's owned session.
        "attachId" if is_none => pub attach_id: Option<i64>,
    }
}

wire_struct! {
    /// Reads skill diagnostics through the original authenticated local attachment.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionSkillsSourceGetDiagnosticsParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Identity of the active local attachment to the owning session.
        "attachId" => pub attach_id: i64,
    }
}

wire_struct! {
    /// Diagnostics from reloading skill definitions, with warnings and errors as separate lists.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionSkillsSourceGetDiagnosticsResult {
        /// Errors emitted while loading skills (e.g. skills that failed to load entirely)
        "errors" => pub errors: Vec<String>,
        /// Warnings emitted while loading skills (e.g. skills that loaded but had issues)
        "warnings" => pub warnings: Vec<String>,
    }
}

wire_struct! {
    /// Identifies the target session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionTaskAnalyticsFlushBeforeExitParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
    }
}

wire_struct! {
    /// Host heap reading for a memory-pressure response that host relief did not clear.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMemoryPressureRespondParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Whether the host heap is at or above its critical threshold. Critical pressure skips the wait for retired agents to finish tearing down and the session's compaction cooldown.
        "criticalPressure" => pub critical_pressure: bool,
    }
}

wire_struct! {
    /// The runtime's decision for a memory-pressure response.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMemoryPressureRespondResult {
        /// Emergency compaction attempt the host must run and then finish with `memoryPressure.finishCompaction`. Absent when the runtime started no compaction.
        "attempt" if is_none => pub attempt: Option<i64>,
    }
}

wire_struct! {
    /// Outcome of an emergency compaction attempt that `memoryPressure.respond` started.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMemoryPressureFinishCompactionParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// Attempt that `memoryPressure.respond` returned.
        "attempt" => pub attempt: i64,
        /// How the attempt ended.
        "outcome" => pub outcome: MemoryPressureCompactionOutcome,
        /// Why the attempt failed. Allowed only with a `failure` outcome.
        "failureKind" if is_none => pub failure_kind: Option<MemoryPressureFailureKind>,
    }
}

wire_struct! {
    /// Result of finishing an emergency compaction attempt.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMemoryPressureFinishCompactionResult {
        /// Outcome the session's governor recorded.
        "recordedOutcome" => pub recorded_outcome: MemoryPressureRecordedOutcome,
    }
}

wire_struct! {
    /// A memory-pressure response that the host ended before it asked for a runtime decision.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMemoryPressureReportReliefParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
        /// How the host ended the response.
        "outcome" => pub outcome: MemoryPressureReliefOutcome,
        /// Number of host cache items released, for a `relieved_by_host` outcome.
        "releasedCount" if is_none => pub released_count: Option<i64>,
    }
}

wire_struct! {
    /// Identifies the target session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionCafeMetricsAttachParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
    }
}

wire_struct! {
    /// Identifies the target session.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionCafeMetricsDetachParams {
        /// Target session identifier
        "sessionId" => pub session_id: SessionId,
    }
}

wire_struct! {
    /// Installs a callback identity before the graph starts the server.
    pub struct McpIdeClientOperationRegister {
        /// Operation on the original host's IDE client.
        "action" => pub action: McpIdeClientOperationRegisterAction,
        /// Unique callback identity retained by the original SDK host.
        "callbackId" => pub callback_id: String,
        /// The current backing-client snapshot.
        "snapshot" => pub snapshot: McpIdeClientSnapshot,
    }
}

wire_struct! {
    /// Replaces descriptors only while the registration token matches.
    pub struct McpIdeClientOperationRefresh {
        /// Operation on the original host's IDE client.
        "action" => pub action: McpIdeClientOperationRefreshAction,
        /// Unique callback identity of the installed registration.
        "callbackId" => pub callback_id: String,
        /// The current backing-client snapshot.
        "snapshot" => pub snapshot: McpIdeClientSnapshot,
        /// Opaque graph ownership token.
        "token" => pub token: String,
    }
}

wire_struct! {
    /// Stops the graph before the host drops its callback identity.
    pub struct McpIdeClientOperationRemove {
        /// Operation on the original host's IDE client.
        "action" => pub action: McpIdeClientOperationRemoveAction,
        /// Logical server name.
        "serverName" => pub server_name: String,
        /// Opaque graph ownership token.
        "token" => pub token: String,
    }
}

wire_struct! {
    /// Invalidates the matching registration's resource or prompt projection.
    pub struct McpIdeClientOperationListChanged {
        /// Operation on the original host's IDE client.
        "action" => pub action: McpIdeClientOperationListChangedAction,
        /// Resources or prompts.
        "kind" => pub kind: String,
        /// Logical server name.
        "serverName" => pub server_name: String,
        /// Opaque graph ownership token.
        "token" => pub token: String,
    }
}

wire_struct! {
    /// Routes a backing client's notification under its registration token.
    pub struct McpIdeClientOperationNotification {
        /// Operation on the original host's IDE client.
        "action" => pub action: McpIdeClientOperationNotificationAction,
        /// Notification method.
        "method" => pub method: String,
        /// Notification parameters as JSON.
        "paramsJson" => pub params_json: String,
        /// Logical server name.
        "serverName" => pub server_name: String,
        /// Opaque graph ownership token.
        "token" => pub token: String,
    }
}

wire_struct! {
    /// Sends progress only for this callback identity's active call.
    pub struct McpIdeClientOperationProgress {
        /// Operation on the original host's IDE client.
        "action" => pub action: McpIdeClientOperationProgressAction,
        /// Callback identity that owns the active call.
        "callbackId" => pub callback_id: String,
        /// Complete MCP progress notification as JSON.
        "notificationJson" => pub notification_json: String,
        /// Active tool-call correlation token.
        "token" => pub token: i64,
    }
}

/// Original-host request for a session-owned IDE bridge.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct SessionMcpSourceIdeClientParams {
    /// Target session identifier
    pub session_id: SessionId,
    /// The operation to apply to the original host's IDE bridge.
    pub operation: McpIdeClientOperation,
}

wire_struct! {
    /// Result of an original-host IDE operation.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub struct SessionMcpSourceIdeClientResult {
        /// Whether this operation changed or addressed the current registration.
        "applied" => pub applied: bool,
        /// Opaque token returned only after successful registration.
        "token" if is_none => pub token: Option<String>,
    }
}

/// Authentication outcome for each protected resource.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
pub type AhpConnectionsAuthenticateResult = Vec<AhpConnectionResourceAuthResult>;

/// Whether Auto is available in the controller's model picker.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
pub type ModelsHostAutoAvailabilityResult = bool;

/// Whether each matching unconsumed handle was removed, in request order.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
pub type CatalogReleaseHandlesResult = Vec<bool>;

/// Whether the credential operation succeeded.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
pub type SessionMcpOauthHasValidTokensResult = bool;

/// Whether the credential operation succeeded.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
pub type SessionMcpOauthTryRefreshTokensResult = bool;

/// The selected owner's OAuth credential key.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
pub type SessionMcpOauthStoreKeyResult = String;

closed_enum! {
    /// Resolved Anthropic adaptive-thinking capability for a model.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum AdaptiveThinkingSupport {
        /// The model does not accept thinking.type='adaptive'
        Unsupported => "unsupported",
        /// The model accepts adaptive thinking but also accepts thinking.type='enabled'
        Optional => "optional",
        /// The model defaults to adaptive thinking and rejects thinking.type='enabled' with HTTP 400, but still accepts thinking.type='disabled' (e.g. opus-4.7/4.8/5, sonnet-5)
        Required => "required",
        /// The model accepts only thinking.type='adaptive'; 'enabled', 'disabled', and an omitted thinking block all fail with HTTP 400 (e.g. fable, mythos)
        AdaptiveOnly => "adaptive_only",
    }
}

constant_enum! {
    /// Outgoing AHP transport discriminator.
    pub enum AhpConnectionTransportDirectKind { Direct => "direct" }
}

constant_enum! {
    /// Outgoing AHP transport discriminator.
    pub enum AhpConnectionTransportMissionControlKind { MissionControl => "missionControl" }
}

/// Transport selected for an outgoing connection.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(untagged)]
pub enum AhpConnectionTransport {
    Direct(AhpConnectionTransportDirect),
    MissionControl(AhpConnectionTransportMissionControl),
}

constant_enum! {
    /// Outgoing AHP event discriminator.
    pub enum AhpConnectionEventStateKind { State => "state" }
}

constant_enum! {
    /// Outgoing AHP event discriminator.
    pub enum AhpConnectionEventProjectedKind { Projected => "projected" }
}

/// An event from the runtime-owned protocol engine.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(untagged)]
pub enum AhpConnectionEvent {
    State(AhpConnectionEventState),
    Projected(AhpConnectionEventProjected),
}

closed_enum! {
    /// The product serving the model, reported in telemetry as `model_provider`.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum ProviderConfigModelProvider {
        /// OpenAI API.
        Openai => "openai",
        /// Anthropic API.
        Anthropic => "anthropic",
        /// Azure OpenAI Service.
        AzureOpenai => "azure_openai",
        /// Ollama.
        Ollama => "ollama",
        /// LM Studio.
        LmStudio => "lm_studio",
        /// Foundry Local.
        FoundryLocal => "foundry_local",
        /// llama.cpp server.
        LlamaCpp => "llama_cpp",
    }
}

closed_enum! {
    /// Provider transport. Defaults to "http".
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum ProviderConfigTransport {
        /// HTTP request/streaming transport.
        Http => "http",
        /// WebSocket transport.
        Websockets => "websockets",
    }
}

closed_enum! {
    /// Provider families supported by saved configuration, including managed local models.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum SavedProviderConfigurationType {
        /// Generic OpenAI-compatible API.
        Openai => "openai",
        /// Azure OpenAI Service endpoint.
        Azure => "azure",
        /// Anthropic API endpoint.
        Anthropic => "anthropic",
        /// Experimental: Google Gemini API endpoint, served over the native Gemini Interactions API.
        Google => "google",
        /// Runtime-managed local model server.
        LocalModel => "local_model",
        /// Windows ML local model provider.
        Winml => "winml",
    }
}

closed_enum! {
    /// Wire API format (openai/azure only). Defaults to "completions".
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum ProviderConfigWireApi {
        /// OpenAI Chat Completions wire format.
        Completions => "completions",
        /// OpenAI Responses API wire format.
        Responses => "responses",
    }
}

closed_enum! {
    /// Embedded package identity.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum CafeMetricsEmbeddedPackageIdentity {
        /// Development package.
        Dev => "dev",
        /// Release package.
        Release => "release",
    }
}

closed_enum! {
    /// Initial requested CLI launch intent, not the eventual selection.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum CafeMetricsLaunchScenario {
        /// Intentional new session.
        Fresh => "fresh",
        /// Explicit resume or continue.
        Resume => "resume",
        /// Undecided startup selection.
        Picker => "picker",
        /// Explicit remote entry.
        Remote => "remote",
        /// Restart manifest.
        Restart => "restart",
        /// Intent unavailable.
        UnknownValue => "unknown",
    }
}

closed_enum! {
    /// Terminal resume outcome.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum CafeMetricsResumeOutcome {
        /// Resumed.
        Success => "success",
        /// Recovered and resumed.
        Recovered => "recovered",
        /// Resume failed.
        Failed => "failed",
        /// No session found.
        NotFound => "not_found",
    }
}

closed_enum! {
    /// Bounded resume reason, without error text.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum CafeMetricsResumeReason {
        /// No detail.
        None => "none",
        /// Recovered event log.
        LogRecovered => "log_recovered",
        /// Corrupt event log.
        LogCorrupt => "log_corrupt",
        /// Legacy format.
        LegacyFormat => "legacy_format",
        /// Recovery I/O failed.
        RecoveryIo => "recovery_io",
        /// Hydration failed.
        Hydration => "hydration",
        /// Construction failed.
        Construction => "construction",
        /// Queue restore failed.
        Queue => "queue",
        /// Session not found.
        NotFound => "not_found",
    }
}

closed_enum! {
    /// Last resume phase.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum CafeMetricsResumeStage {
        /// Read the event log.
        EventLog => "event_log",
        /// Construct the session.
        Construction => "construction",
        /// Restore the queue.
        QueueRestore => "queue_restore",
        /// Resume complete.
        Complete => "complete",
    }
}

constant_enum! {
    pub enum CafeMetricsResolveAdmissionRequestSuccessKind { Success => "success" }
}

constant_enum! {
    pub enum CafeMetricsResolveAdmissionRequestFailedKind { Failed => "failed" }
}

/// Immutable release lookup result.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(untagged)]
pub enum CafeMetricsResolveAdmissionRequest {
    Success(CafeMetricsResolveAdmissionRequestSuccess),
    Failed(CafeMetricsResolveAdmissionRequestFailed),
}

constant_enum! {
    pub enum CafeMetricsResolveAdmissionResultAppliedKind { Applied => "applied" }
}

constant_enum! {
    pub enum CafeMetricsResolveAdmissionResultNotStartedKind { NotStarted => "not-started" }
}

constant_enum! {
    pub enum CafeMetricsResolveAdmissionResultAlreadyResolvedKind { AlreadyResolved => "already-resolved" }
}

constant_enum! {
    pub enum CafeMetricsResolveAdmissionResultShutdownKind { Shutdown => "shutdown" }
}

/// Admission result.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(untagged)]
pub enum CafeMetricsResolveAdmissionResult {
    Applied(CafeMetricsResolveAdmissionResultApplied),
    NotStarted(CafeMetricsResolveAdmissionResultNotStarted),
    AlreadyResolved(CafeMetricsResolveAdmissionResultAlreadyResolved),
    Shutdown(CafeMetricsResolveAdmissionResultShutdown),
}

closed_enum! {
    /// Reason startup was refused.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum CafeMetricsStartRefusal {
        /// The process is offline.
        Offline => "offline",
        /// Unsupported platform.
        UnsupportedPlatform => "unsupportedPlatform",
        /// The process already started CAFE.
        AlreadyStarted => "alreadyStarted",
    }
}

closed_enum! {
    /// Kind of unconsumed catalog handle to discard.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum CatalogReleasableHandleKind {
        /// A search candidate handle.
        Candidate => "candidate",
        /// An installation plan handle.
        Plan => "plan",
    }
}

closed_enum! {
    /// Verbosity for a runtime-owned file logger.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum FileLogLevel {
        /// Disables level-filtered records. Unconditional log operations still write.
        None => "none",
        /// Includes error records.
        Error => "error",
        /// Includes error, warning, and notice records.
        Warning => "warning",
        /// Includes informational records and higher severities.
        Info => "info",
        /// Includes debug records and higher severities.
        Debug => "debug",
    }
}

closed_enum! {
    /// OAuth grant type override for this login.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum McpOauthLoginGrantType {
        /// Interactive browser-based OAuth flow using an authorization code, typically with PKCE.
        AuthorizationCode => "authorization_code",
        /// Headless OAuth flow where a confidential client authenticates directly with a client secret.
        ClientCredentials => "client_credentials",
    }
}

constant_enum! {
    pub enum McpOauthFlowStoreSessionKind { Session => "session" }
}

constant_enum! {
    pub enum McpOauthFlowStoreMemoryKind { Memory => "memory" }
}

constant_enum! {
    pub enum McpOauthFlowStorePersistentKind { Persistent => "persistent" }
}

constant_enum! {
    pub enum McpOauthFlowStoreCallbackKind { Callback => "callback" }
}

/// Credential owner for a host-driven OAuth flow.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(untagged)]
pub enum McpOauthFlowStore {
    Session(McpOauthFlowStoreSession),
    Memory(McpOauthFlowStoreMemory),
    Persistent(McpOauthFlowStorePersistent),
    Callback(McpOauthFlowStoreCallback),
}

constant_enum! {
    pub enum McpOauthTestConnectionResultConnectedStatus { Connected => "connected" }
}

constant_enum! {
    pub enum McpOauthTestConnectionResultNeedsAuthStatus { NeedsAuth => "needs-auth" }
}

constant_enum! {
    pub enum McpOauthTestConnectionResultFailedStatus { Failed => "failed" }
}

/// Outcome of the tokenless handshake, with the original challenge when available.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(untagged)]
pub enum McpOauthTestConnectionResult {
    Connected(McpOauthTestConnectionResultConnected),
    NeedsAuth(McpOauthTestConnectionResultNeedsAuth),
    Failed(McpOauthTestConnectionResultFailed),
}

closed_enum! {
    /// Remote protocol selected for the tokenless handshake.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum McpOauthTestConnectionTransport {
        /// Streamable HTTP.
        Http => "http",
        /// Legacy HTTP with server-sent events.
        Sse => "sse",
    }
}

closed_enum! {
    /// How the host's emergency compaction attempt ended.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum MemoryPressureCompactionOutcome {
        /// The compaction completed and relieved the heap.
        Success => "success",
        /// The compaction was cancelled.
        Cancelled => "cancelled",
        /// The compaction failed or left the heap under pressure.
        Failure => "failure",
    }
}

closed_enum! {
    /// Why the host reports an emergency compaction attempt as failed.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum MemoryPressureFailureKind {
        /// The compaction completed but the heap stayed under pressure.
        HeapStillUnderPressure => "heap_still_under_pressure",
        /// The compaction threw an error.
        CompactionError => "compaction_error",
    }
}

closed_enum! {
    /// Outcome the session's memory-pressure governor recorded for an attempt.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum MemoryPressureRecordedOutcome {
        /// The governor recorded a success.
        Success => "success",
        /// The governor recorded a cancellation.
        Cancelled => "cancelled",
        /// The governor recorded a failure and applied its backoff.
        Failure => "failure",
        /// A newer attempt replaced this one, so the governor ignored the report.
        Superseded => "superseded",
    }
}

closed_enum! {
    /// How the host ended a memory-pressure response before it asked for a runtime decision.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum MemoryPressureReliefOutcome {
        /// A recent forced garbage collection throttled this response.
        GcThrottled => "gc_throttled",
        /// A forced garbage collection cleared the pressure.
        RelievedByGc => "relieved_by_gc",
        /// Releasing host caches cleared the pressure.
        RelievedByHost => "relieved_by_host",
    }
}

closed_enum! {
    /// Disposition of a permission request as observed by the responding client.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum PermissionDecisionOutcome {
        /// The request was approved automatically without a new human decision.
        AutoApproved => "auto_approved",
        /// The request was denied without an interactive user decision; source records why.
        AutopilotDenied => "autopilot_denied",
        /// The response came from an interactive user prompt.
        PromptedUser => "prompted_user",
    }
}

closed_enum! {
    /// Response capability available to the client when it settled a permission request.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum PermissionResponseCapability {
        /// The client could ask a user for this decision.
        Interactive => "interactive",
        /// The client could return an automated response but could not ask a user.
        Headless => "headless",
        /// The client had no response path available.
        None => "none",
    }
}

closed_enum! {
    /// Client surface that submitted a permission response.
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum PermissionDecisionSurface {
        /// The interactive Copilot CLI terminal UI.
        Tui => "tui",
        /// The non-interactive Copilot CLI prompt mode.
        PromptMode => "prompt_mode",
        /// The Copilot App client.
        CopilotApp => "copilot_app",
        /// An Agent Client Protocol host.
        Acp => "acp",
        /// A generic Copilot SDK client.
        Sdk => "sdk",
    }
}

closed_enum! {
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum ProtocolAppendMode {
        Append => "append",
    }
}

closed_enum! {
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum ProtocolCustomizeMode {
        Customize => "customize",
    }
}

closed_enum! {
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum ProtocolReplaceMode {
        Replace => "replace",
    }
}

closed_enum! {
    ///
    /// <div class="warning">
    ///
    /// **Experimental.** This type is part of an experimental wire-protocol surface
    /// and may change or be removed in future SDK or CLI releases.
    ///
    /// </div>
    pub enum ProtocolStaticSectionAction {
        /// Replace the section content.
        Replace => "replace",
        /// Remove the section content.
        Remove => "remove",
        /// Append content to the section.
        Append => "append",
        /// Prepend content to the section.
        Prepend => "prepend",
    }
}

constant_enum! {
    /// Original sandbox transport owner discriminator.
    pub enum SandboxTransportOwnerLocalRpcKind { LocalRpc => "localRpc" }
}

constant_enum! {
    /// Original sandbox transport owner discriminator.
    pub enum SandboxTransportOwnerAhpKind { Ahp => "ahp" }
}

/// Original authenticated transport for an owner-side sandbox operation.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(untagged)]
pub enum SandboxTransportOwner {
    LocalRpc(SandboxTransportOwnerLocalRpc),
    Ahp(SandboxTransportOwnerAhp),
}

constant_enum! {
    /// Operation on the original host's IDE client.
    pub enum McpIdeClientOperationRegisterAction { Register => "register" }
}

constant_enum! {
    /// Operation on the original host's IDE client.
    pub enum McpIdeClientOperationRefreshAction { Refresh => "refresh" }
}

constant_enum! {
    /// Operation on the original host's IDE client.
    pub enum McpIdeClientOperationRemoveAction { Remove => "remove" }
}

constant_enum! {
    /// Operation on the original host's IDE client.
    pub enum McpIdeClientOperationListChangedAction { ListChanged => "listChanged" }
}

constant_enum! {
    /// Operation on the original host's IDE client.
    pub enum McpIdeClientOperationNotificationAction { Notification => "notification" }
}

constant_enum! {
    /// Operation on the original host's IDE client.
    pub enum McpIdeClientOperationProgressAction { Progress => "progress" }
}

/// Original-host operations for a session-owned IDE bridge.
///
/// <div class="warning">
///
/// **Experimental.** This type is part of an experimental wire-protocol surface
/// and may change or be removed in future SDK or CLI releases.
///
/// </div>
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(untagged)]
pub enum McpIdeClientOperation {
    Register(McpIdeClientOperationRegister),
    Refresh(McpIdeClientOperationRefresh),
    Remove(McpIdeClientOperationRemove),
    ListChanged(McpIdeClientOperationListChanged),
    Notification(McpIdeClientOperationNotification),
    Progress(McpIdeClientOperationProgress),
}
