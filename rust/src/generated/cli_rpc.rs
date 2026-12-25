//! Auto-generated typed JSON-RPC namespace — do not edit manually.
//!
//! Generated from `api.schema.json` by `scripts/codegen/rust.ts`. The
//! [`ClientRpc`] and [`SessionRpc`] view structs let callers reach every
//! protocol method through a typed namespace tree, so wire method names
//! and request/response shapes live in exactly one place — this file.

#![allow(missing_docs)]
#![allow(clippy::too_many_arguments)]
#![allow(deprecated)]
#![allow(dead_code)]

use super::cli_api_types::{rpc_methods::*, *};
use super::rpc::{EmptyParams, call_client};
use crate::session::SessionRpcTarget;
use crate::{Client, Error};

/// Session method paths for in-process host adapters.
#[doc(hidden)]
pub const SESSION_METHOD_PATHS: &[(&str, &[&str])] = &[];

/// Typed view over the [`Client`]'s server-level RPC namespace.
#[derive(Clone, Copy)]
pub struct ClientRpc<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpc<'a> {
    /// `acp.*` sub-namespace.
    pub fn acp(&self) -> ClientRpcAcp<'a> {
        ClientRpcAcp {
            client: self.client,
        }
    }

    /// `agents.*` sub-namespace.
    pub fn agents(&self) -> ClientRpcAgents<'a> {
        ClientRpcAgents {
            client: self.client,
        }
    }

    /// `ahp.*` sub-namespace.
    pub fn ahp(&self) -> ClientRpcAhp<'a> {
        ClientRpcAhp {
            client: self.client,
        }
    }

    /// `cafeMetrics.*` sub-namespace.
    pub fn cafe_metrics(&self) -> ClientRpcCafeMetrics<'a> {
        ClientRpcCafeMetrics {
            client: self.client,
        }
    }

    /// `catalog.*` sub-namespace.
    pub fn catalog(&self) -> ClientRpcCatalog<'a> {
        ClientRpcCatalog {
            client: self.client,
        }
    }

    /// `logging.*` sub-namespace.
    pub fn logging(&self) -> ClientRpcLogging<'a> {
        ClientRpcLogging {
            client: self.client,
        }
    }

    /// `mcpSource.*` sub-namespace.
    pub fn mcp_source(&self) -> ClientRpcMcpSource<'a> {
        ClientRpcMcpSource {
            client: self.client,
        }
    }

    /// `models.*` sub-namespace.
    pub fn models(&self) -> ClientRpcModels<'a> {
        ClientRpcModels {
            client: self.client,
        }
    }

    /// `providers.*` sub-namespace.
    pub fn providers(&self) -> ClientRpcProviders<'a> {
        ClientRpcProviders {
            client: self.client,
        }
    }

    /// `remote.*` sub-namespace.
    pub fn remote(&self) -> ClientRpcRemote<'a> {
        ClientRpcRemote {
            client: self.client,
        }
    }

    /// `session.*` sub-namespace.
    pub fn session(&self) -> ClientRpcSession<'a> {
        ClientRpcSession {
            client: self.client,
        }
    }
}

/// `acp.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcAcp<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcAcp<'a> {
    rpc_methods! {
        /// Serves ACP through the original trusted SDK host's engine until its transport ends. Closes ACP sessions before completion. Refuses other peers and unrelated engines.
        wire "acp.serve"
        params "ACP transport configuration for an existing in-process SDK engine."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn serve(&self, params: AcpServeRequest) -> Result<(), Error>
            => call_client(self.client, ACP_SERVE, params), discard serde::de::IgnoredAny;

        /// Stops the original trusted SDK host's ACP transport and waits for its sessions to close.
        wire "acp.shutdown"
        #[doc = experimental_api_docs!(rpc)]
        pub async fn shutdown(&self) -> Result<(), Error>
            => call_client(self.client, ACP_SHUTDOWN, EmptyParams {}), discard serde::de::IgnoredAny;

        /// Stops the original trusted SDK host's ACP listener and sessions without waiting for its telemetry callbacks. Allows a telemetry callback to request shutdown without waiting for itself. The acp.serve request still drains all callbacks.
        wire "acp.requestShutdown"
        #[doc = experimental_api_docs!(rpc)]
        pub async fn request_shutdown(&self) -> Result<(), Error>
            => call_client(self.client, ACP_REQUESTSHUTDOWN, EmptyParams {}), discard serde::de::IgnoredAny;

    }
}

/// `agents.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcAgents<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcAgents<'a> {
    rpc_methods! {
        /// Lists the agents this runtime ships, by name. A consumer separating shipped agents from ones the user or a plugin authored should compare against these names rather than against `AgentInfo.source`: an authored agent may carry the `builtin` source while not being one of these, and the runtime treats the two as separate questions. `disableableNames` is the subset a user may turn off, which a client needs to decide whether to offer a toggle. `yamlBasedNames` is the subset backed by a shipped YAML definition, which a client needs before asking the runtime to load one.
        wire "agents.getBuiltins"
        returns "The agents this runtime ships, named so a consumer can tell them apart from authored ones."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn get_builtins(&self) -> Result<AgentsGetBuiltinsResult, Error>
            => call_client(self.client, AGENTS_GETBUILTINS, EmptyParams {});

        /// Lists the shipped agents a client should offer right now, filtered by the feature flags it passes. `getBuiltins` names every agent the runtime knows about; some of those are gated, so a client rendering a picker wants this narrower list together with the description to show beside each name.
        wire "agents.getAvailableBuiltins"
        params "The feature flags to evaluate shipped agents against."
        returns "The shipped agents available under the requested flags."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn get_available_builtins(&self, params: AgentsGetAvailableBuiltinsRequest) -> Result<AgentsGetAvailableBuiltinsResult, Error>
            => call_client(self.client, AGENTS_GETAVAILABLEBUILTINS, params);

        /// Loads one shipped agent's YAML definition, for a client that needs what the agent declares rather than only its name. `getBuiltins` reports which names have a definition to load: a name outside its `yamlBasedNames` is special-cased in code and has none. The definition crosses as its own JSON rather than as contract-typed fields, because the runtime parses it with the agent schema's tolerant shape and re-typing it here would drop the keys that shape accepts and this one does not. The projected `__nativeCustomAgent` view the runtime derives is included, so a caller reading the declared model and a caller rendering the agent see the same definition.
        wire "agents.getBuiltinDefinition"
        params "The shipped agent whose definition to load."
        returns "One shipped agent's definition."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn get_builtin_definition(&self, params: AgentsGetBuiltinDefinitionRequest) -> Result<AgentsGetBuiltinDefinitionResult, Error>
            => call_client(self.client, AGENTS_GETBUILTINDEFINITION, params);

        /// Resolves the model a custom agent asks for against the models actually available, and answers both the model to switch to and the warning a user should see when the agent's preference cannot be met. A custom agent may name several acceptable models in preference order, so the decision is a match rather than a lookup, and an agent whose preference is unavailable is a normal outcome that produces a warning rather than an error. A host must call this rather than pick the first available name itself, because the preference order and the wording of the warning are what keep one installation's agent selection the same as another's.
        wire "agents.customAgentInitialModelDecision"
        params "The models a custom agent asks for, and the models actually available."
        returns "The model to switch to, and the warning to show when the agent's preference could not be met."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn custom_agent_initial_model_decision(&self, params: AgentsCustomAgentInitialModelDecisionParams) -> Result<AgentsCustomAgentInitialModelDecisionResult, Error>
            => call_client(self.client, AGENTS_CUSTOMAGENTINITIALMODELDECISION, params);

    }
}

/// `ahp.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcAhp<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcAhp<'a> {
    /// `ahp.connectionLogs.*` sub-namespace.
    pub fn connection_logs(&self) -> ClientRpcAhpConnectionLogs<'a> {
        ClientRpcAhpConnectionLogs {
            client: self.client,
        }
    }

    /// `ahp.connections.*` sub-namespace.
    pub fn connections(&self) -> ClientRpcAhpConnections<'a> {
        ClientRpcAhpConnections {
            client: self.client,
        }
    }
}

/// `ahp.connectionLogs.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcAhpConnectionLogs<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcAhpConnectionLogs<'a> {
    rpc_methods! {
        /// Opens a redacted diagnostic log owned by this admitted SDK connection, before any relay authentication starts.
        wire "ahp.connectionLogs.open"
        params "Opens a diagnostic log before outgoing authentication starts."
        returns "Identifies a diagnostic log owned by the originating SDK connection."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn open(&self, params: AhpConnectionLogOpenRequest) -> Result<AhpConnectionLogRequest, Error>
            => call_client(self.client, AHP_CONNECTIONLOGS_OPEN, params);

        /// Appends diagnostic text through the runtime's live secret filter to an owned connection log.
        wire "ahp.connectionLogs.write"
        params "Appends a redacted diagnostic message to a connection log."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn write(&self, params: AhpConnectionLogWriteRequest) -> Result<(), Error>
            => call_client(self.client, AHP_CONNECTIONLOGS_WRITE, params), discard serde::de::IgnoredAny;

        /// Waits for an owned connection log's admitted writes to reach its file.
        wire "ahp.connectionLogs.flush"
        params "Identifies a diagnostic log owned by the originating SDK connection."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn flush(&self, params: AhpConnectionLogRequest) -> Result<(), Error>
            => call_client(self.client, AHP_CONNECTIONLOGS_FLUSH, params), discard serde::de::IgnoredAny;

        /// Flushes and closes an owned connection log. The log lifetime is independent of relay authentication and retries.
        wire "ahp.connectionLogs.close"
        params "Identifies a diagnostic log owned by the originating SDK connection."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn close(&self, params: AhpConnectionLogRequest) -> Result<(), Error>
            => call_client(self.client, AHP_CONNECTIONLOGS_CLOSE, params), discard serde::de::IgnoredAny;

    }
}

/// `ahp.connections.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcAhpConnections<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcAhpConnections<'a> {
    rpc_methods! {
        /// Creates a session at the remote AHP source and returns its refreshed catalog state. This does not create a local SDK attachment.
        wire "ahp.connections.createSession"
        params "Creates a session at the remote source, not a local SDK attachment."
        returns "A session created at the remote source and its refreshed connection snapshot."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn create_session(&self, params: AhpConnectionCreateSessionRequest) -> Result<AhpConnectionCreateSessionResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_CREATESESSION, params);

        /// Selects a source catalog session without subscribing to its complete state. A null summary means no session matched.
        wire "ahp.connections.selectSession"
        params "Selects a remote source session without opening a session subscription."
        returns "The selected source catalog row."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn select_session(&self, params: AhpConnectionSelectSessionRequest) -> Result<AhpConnectionSelectSessionResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_SELECTSESSION, params);

        /// Disposes a session at the remote source for every attached client. This is not a local SDK detach.
        wire "ahp.connections.disposeSession"
        params "Disposes a remote source session for every attached client."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn dispose_session(&self, params: AhpConnectionDisposeSessionRequest) -> Result<(), Error>
            => call_client(self.client, AHP_CONNECTIONS_DISPOSESESSION, params), discard serde::de::IgnoredAny;

        /// Creates an inert outgoing AHP connection owned by this admitted SDK connection. Uses the account of the named session that this connection owns, else the connection's original auth owner or server auth context. Never accepts a setup bearer.
        wire "ahp.connections.create"
        params "Creates an inert outgoing connection under the named owned session's account, else the caller's original auth owner or server auth context."
        returns "The connection's current protocol snapshot and negotiated client identity."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn create(&self, params: AhpConnectionCreateRequest) -> Result<AhpConnectionStateResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_CREATE, params);

        /// Creates an inert outgoing AHP connection owned by this admitted SDK connection. Uses the account of the named session that this connection owns, else the connection's original auth owner or server auth context. Never accepts a setup bearer.
        wire "ahp.connections.create"
        params "Creates an inert outgoing connection under the named owned session's account, else the caller's original auth owner or server auth context."
        returns "The connection's current protocol snapshot and negotiated client identity."
        #[doc = experimental_api_docs!(rpc)]
        ///
        /// Accepts [`AhpConnectionCreateOptions`], including inputs added after [`AhpConnectionCreateRequest`].
        pub async fn create_with_options(&self, params: AhpConnectionCreateOptions) -> Result<AhpConnectionStateResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_CREATE, params);

        /// Attaches a runtime-owned SDK session facade to a session on the caller's outgoing AHP connection. Session state, history, approvals, and turn lifetimes stay in the runtime.
        wire "ahp.connections.attachSession"
        params "Attaches a runtime session facade to an existing AHP session."
        returns "A registered runtime session and its independent attachment lease.\nRead session.remote.readProjection before using host state.\nThe first read waits for subscription readiness and reports initialization errors.\nRelease the lease if initialization fails."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn attach_session(&self, params: AhpSessionAttachRequest) -> Result<AhpSessionAttachResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_ATTACHSESSION, params);

        /// Releases the caller's AHP session facade, settles pending requests, and releases its subscription without disposing the host session.
        wire "ahp.connections.detachSession"
        params "Releases this caller's runtime facade without disposing the host's session."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn detach_session(&self, params: AhpSessionDetachRequest) -> Result<(), Error>
            => call_client(self.client, AHP_CONNECTIONS_DETACHSESSION, params), discard serde::de::IgnoredAny;

        /// Connects and initializes an owned outgoing AHP connection. Connection errors remain in the returned state.
        wire "ahp.connections.connect"
        params "Selects an outgoing connection owned by this SDK connection."
        returns "The connection's current protocol snapshot and negotiated client identity."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn connect(&self, params: AhpConnectionRequest) -> Result<AhpConnectionStateResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_CONNECT, params);

        /// Reconnects the same outgoing client and restores its active subscriptions.
        wire "ahp.connections.reconnect"
        params "Selects an outgoing connection owned by this SDK connection."
        returns "The connection's current protocol snapshot and negotiated client identity."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn reconnect(&self, params: AhpConnectionRequest) -> Result<AhpConnectionStateResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_RECONNECT, params);

        /// Refreshes the outgoing connection's session catalog.
        wire "ahp.connections.refresh"
        params "Selects an outgoing connection owned by this SDK connection."
        returns "The connection's current protocol snapshot and negotiated client identity."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn refresh(&self, params: AhpConnectionRequest) -> Result<AhpConnectionStateResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_REFRESH, params);

        /// Authenticates pending protected resources with this connection's renewable account-bound credential. Reports failures per resource.
        wire "ahp.connections.authenticate"
        params "Authenticates pending protected resources with the connection's renewable credential source."
        returns "Authentication outcome for each protected resource."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn authenticate(&self, params: AhpConnectionAuthenticateRequest) -> Result<AhpConnectionsAuthenticateResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_AUTHENTICATE, params);

        /// Waits for the next connection-owned event batch. Only one reader may wait at a time. Disposal releases the waiter.
        wire "ahp.connections.readEvents"
        params "Selects an outgoing connection owned by this SDK connection."
        returns "Events admitted for this connection, in protocol order."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn read_events(&self, params: AhpConnectionRequest) -> Result<AhpConnectionReadEventsResult, Error>
            => call_client(self.client, AHP_CONNECTIONS_READEVENTS, params);

        /// Disposes an owned outgoing connection, cancels its protocol work, and releases its subscriptions.
        wire "ahp.connections.dispose"
        params "Selects an outgoing connection owned by this SDK connection."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn dispose(&self, params: AhpConnectionRequest) -> Result<(), Error>
            => call_client(self.client, AHP_CONNECTIONS_DISPOSE, params), discard serde::de::IgnoredAny;

    }
}

/// `cafeMetrics.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcCafeMetrics<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcCafeMetrics<'a> {
    rpc_methods! {
        /// Starts anonymous CAFE metrics for this process. The runtime selects the endpoint from COPILOT_CAFE_METRICS_URL or this connection's original auth owner. Offline and unsupported platforms refuse startup. Release eligibility must resolve before samples are sent. Requires the private trusted CLI host capability.
        wire "cafeMetrics.start"
        params "Versions and provider configuration for CAFE."
        returns "CAFE startup result."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn start(&self, params: CafeMetricsStartRequest) -> Result<CafeMetricsStartResult, Error>
            => call_client(self.client, CAFEMETRICS_START, params);

        /// Resolves release eligibility once from the immutable release lookup shared with auto-update. Requires the private trusted CLI host capability.
        wire "cafeMetrics.resolveAdmission"
        params "Immutable release lookup result."
        returns "Admission result."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn resolve_admission(&self, params: CafeMetricsResolveAdmissionRequest) -> Result<CafeMetricsResolveAdmissionResult, Error>
            => call_client(self.client, CAFEMETRICS_RESOLVEADMISSION, params);

        /// Records only the first interactive CLI readiness observation in this process. Invalid durations produce no sample. Requires the private trusted CLI host capability.
        wire "cafeMetrics.recordCliReady"
        params "Existing initial interactive CLI readiness observation."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn record_cli_ready(&self, params: CafeMetricsRecordCliReadyRequest) -> Result<(), Error>
            => call_client(self.client, CAFEMETRICS_RECORDCLIREADY, params), discard serde::de::IgnoredAny;

        /// Records one terminal resume result. Does nothing before startup. Requires the private trusted CLI host capability.
        wire "cafeMetrics.recordResumeResult"
        params "Terminal result of one resume attempt."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn record_resume_result(&self, params: CafeMetricsRecordResumeResultRequest) -> Result<(), Error>
            => call_client(self.client, CAFEMETRICS_RECORDRESUMERESULT, params), discard serde::de::IgnoredAny;

        /// Stops recording and drains within one 1.5-second deadline. flushOnly sends at most one batch without stopping recording. Requires the private trusted CLI host capability.
        wire "cafeMetrics.shutdown"
        #[doc = experimental_api_docs!(rpc)]
        pub async fn shutdown(&self) -> Result<(), Error>
            => call_client(self.client, CAFEMETRICS_SHUTDOWN, EmptyParams {}), discard serde::de::IgnoredAny;

        /// Stops recording and drains within one 1.5-second deadline. flushOnly sends at most one batch without stopping recording. Requires the private trusted CLI host capability.
        wire "cafeMetrics.shutdown"
        params "Preliminary flush or final disposal."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn shutdown_with_params(&self, params: CafeMetricsShutdownRequest) -> Result<(), Error>
            => call_client(self.client, CAFEMETRICS_SHUTDOWN, params), discard serde::de::IgnoredAny;

    }
}

/// `catalog.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcCatalog<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcCatalog<'a> {
    rpc_methods! {
        /// Discards a collection of unconsumed candidate or installation-plan handles in one operation. Returns one boolean per input in the same order: true only when that handle was removed; absent, consumed, foreign or wrong-kind handles return false. Repeated handles return true at most once. Does not install anything, cancel an installation, or release selection references. Server-scoped because catalog handles also exist before a session is created.
        wire "catalog.releaseHandles"
        params "Discards unconsumed catalog handles in one collection without installing anything."
        returns "Whether each matching unconsumed handle was removed, in request order."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn release_handles(&self, params: CatalogReleaseHandlesRequest) -> Result<CatalogReleaseHandlesResult, Error>
            => call_client(self.client, CATALOG_RELEASEHANDLES, params);

    }
}

/// `logging.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcLogging<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcLogging<'a> {
    /// `logging.runtime.*` sub-namespace.
    pub fn runtime(&self) -> ClientRpcLoggingRuntime<'a> {
        ClientRpcLoggingRuntime {
            client: self.client,
        }
    }
}

/// `logging.runtime.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcLoggingRuntime<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcLoggingRuntime<'a> {
    rpc_methods! {
        /// Starts forwarding the runtime's own tracing records to the trusted CLI host as log host events, for a host that has no runtime-written process log. The first call sets the level; later calls do nothing. Marked internal because it exists to carry the CLI's runtime log sink off the napi boundary.
        wire "logging.runtime.forward"
        params "Forwards the runtime's own `tracing` records to the calling host."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn forward(&self, params: RuntimeLogForwardRequest) -> Result<(), Error>
            => call_client(self.client, LOGGING_RUNTIME_FORWARD, params), discard serde::de::IgnoredAny;

    }
}

/// `mcpSource.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcMcpSource<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcMcpSource<'a> {
    rpc_methods! {
        /// Validates explicit account-authenticated MCP approvals and retains opaque grants in the original engine before any session opens. Requires the private CLI host capability.
        wire "mcpSource.prepareGitHubAuth"
        params "Explicit host approval for account-authenticated MCP endpoints."
        returns "Configuration after the original engine retains approved account-authenticated servers."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn prepare_git_hub_auth(&self, params: McpGitHubAuthPrepareRequest) -> Result<McpGitHubAuthPrepareResult, Error>
            => call_client(self.client, MCPSOURCE_PREPAREGITHUBAUTH, params);

    }
}

/// `models.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcModels<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcModels<'a> {
    rpc_methods! {
        /// Resolves a trusted host's captured selection using its local provider context without changing a session.
        wire "models.resolveSelection"
        params "Captured host inputs for resolving a session's selected model."
        returns "Selection facts without mutating the session."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn resolve_selection(&self, params: ModelResolveSelectionRequest) -> Result<ModelResolveSelectionResult, Error>
            => call_client(self.client, MODELS_RESOLVESELECTION, params);

        /// Validates the model, reasoning effort, and plan-mode selection a trusted in-process CLI host gathered for a non-interactive session before its first turn. Reads the calling host's state for `sessionId`, claims an explicit command-line reasoning effort, and records the plan-mode Auto fallback.
        wire "models.resolveHeadlessConfiguration"
        params "The model selection a non-interactive host validates before its first turn."
        returns "The validated model, reasoning effort, and plan-mode selection for a non-interactive first turn."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn resolve_headless_configuration(&self, params: ModelsResolveHeadlessConfigurationRequest) -> Result<ModelsResolveHeadlessConfigurationResult, Error>
            => call_client(self.client, MODELS_RESOLVEHEADLESSCONFIGURATION, params);

        /// Resolves the default model from the calling host's settings, without the managed model of any session.
        wire "models.resolveDefault"
        params "Host inputs for resolving the default model without retaining an agent's selection."
        returns "Default selection facts. Resolution does not change the session or persisted settings."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn resolve_default(&self, params: ModelResolveDefaultRequest) -> Result<ModelResolveDefaultResult, Error>
            => call_client(self.client, MODELS_RESOLVEDEFAULT, params);

        /// Reads Auto picker availability from the controller's local session snapshot.
        wire "models.hostAutoAvailability"
        params "Selects the controller's local session projection for an Auto picker read."
        returns "Whether Auto is available in the controller's model picker."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn host_auto_availability(&self, params: ModelHostAutoAvailabilityRequest) -> Result<ModelsHostAutoAvailabilityResult, Error>
            => call_client(self.client, MODELS_HOSTAUTOAVAILABILITY, params);

    }
}

/// `providers.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcProviders<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcProviders<'a> {
    rpc_methods! {
        /// Resolves the host provider context and its diagnostics before creating a session.
        wire "providers.resolveContext"
        params "Inputs for resolving a host provider context."
        returns "Provider context and diagnostics for the host."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn resolve_context(&self, params: ProviderContextResolveRequest) -> Result<ProviderContextResolveResult, Error>
            => call_client(self.client, PROVIDERS_RESOLVECONTEXT, params);

    }
}

/// `remote.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcRemote<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcRemote<'a> {
    rpc_methods! {
        /// Reads the Mission Control task URL that this host registered for a session, or null without a registration.
        wire "remote.getRegisteredFrontendUrl"
        params "Reads the task link this host registered for a session it does not own."
        returns "The runtime-registered task link for this session. The URL is null when no Mission Control attachment exists."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn get_registered_frontend_url(&self, params: RemoteGetRegisteredFrontendUrlRequest) -> Result<RemoteGetFrontendUrlResult, Error>
            => call_client(self.client, REMOTE_GETREGISTEREDFRONTENDURL, params);

    }
}

/// `session.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSession<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSession<'a> {
    /// `session.cafeMetrics.*` sub-namespace.
    pub fn cafe_metrics(&self) -> ClientRpcSessionCafeMetrics<'a> {
        ClientRpcSessionCafeMetrics {
            client: self.client,
        }
    }

    /// `session.canvasSource.*` sub-namespace.
    pub fn canvas_source(&self) -> ClientRpcSessionCanvasSource<'a> {
        ClientRpcSessionCanvasSource {
            client: self.client,
        }
    }

    /// `session.eventLog.*` sub-namespace.
    pub fn event_log(&self) -> ClientRpcSessionEventLog<'a> {
        ClientRpcSessionEventLog {
            client: self.client,
        }
    }

    /// `session.mcp.*` sub-namespace.
    pub fn mcp(&self) -> ClientRpcSessionMcp<'a> {
        ClientRpcSessionMcp {
            client: self.client,
        }
    }

    /// `session.mcpSource.*` sub-namespace.
    pub fn mcp_source(&self) -> ClientRpcSessionMcpSource<'a> {
        ClientRpcSessionMcpSource {
            client: self.client,
        }
    }

    /// `session.remote.*` sub-namespace.
    pub fn remote(&self) -> ClientRpcSessionRemote<'a> {
        ClientRpcSessionRemote {
            client: self.client,
        }
    }

    /// `session.sandbox.*` sub-namespace.
    pub fn sandbox(&self) -> ClientRpcSessionSandbox<'a> {
        ClientRpcSessionSandbox {
            client: self.client,
        }
    }

    /// `session.taskAnalytics.*` sub-namespace.
    pub fn task_analytics(&self) -> ClientRpcSessionTaskAnalytics<'a> {
        ClientRpcSessionTaskAnalytics {
            client: self.client,
        }
    }
}

/// `session.cafeMetrics.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionCafeMetrics<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionCafeMetrics<'a> {
    rpc_methods! {
        /// Records live model-call events, including subagents, and root compaction events. Replaces any earlier recorder. Requires the private trusted CLI host capability.
        wire "session.cafeMetrics.attach"
        params "Identifies the target session."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn attach(&self, params: SessionCafeMetricsAttachParams) -> Result<(), Error>
            => call_client(self.client, SESSION_CAFEMETRICS_ATTACH, params), discard serde::de::IgnoredAny;

        /// Stops recording this session. Does nothing if it has no recorder. Requires the private trusted CLI host capability.
        wire "session.cafeMetrics.detach"
        params "Identifies the target session."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn detach(&self, params: SessionCafeMetricsDetachParams) -> Result<(), Error>
            => call_client(self.client, SESSION_CAFEMETRICS_DETACH, params), discard serde::de::IgnoredAny;

    }
}

/// `session.canvasSource.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionCanvasSource<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionCanvasSource<'a> {
    rpc_methods! {
        /// Closes a canvas through its original session source. Requires the privately admitted in-process CLI host.
        wire "session.canvasSource.close"
        params "Closes a canvas through its original owned or attached session namespace."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn close(&self, params: CanvasSourceCloseRequest) -> Result<(), Error>
            => call_client(self.client, SESSION_CANVASSOURCE_CLOSE, params), discard serde::de::IgnoredAny;

    }
}

/// `session.eventLog.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionEventLog<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionEventLog<'a> {
    rpc_methods! {
        /// Publishes an existing event type for an admitted controller. The runtime validates, timestamps, orders, projects, and stores the event.
        wire "session.eventLog.publish"
        params "Publishes a controller event through the runtime-owned session log."
        returns "Runtime acceptance of a controller event."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn publish(&self, params: SessionEventLogPublishParams) -> Result<SessionEventPublishResult, Error>
            => call_client(self.client, SESSION_EVENTLOG_PUBLISH, params);

    }
}

/// `session.mcp.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionMcp<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionMcp<'a> {
    /// `mcp.externalClient.*` sub-namespace.
    pub fn external_client(&self) -> ClientRpcSessionMcpExternalClient<'a> {
        ClientRpcSessionMcpExternalClient {
            client: self.client,
        }
    }

    /// `mcp.oauth.*` sub-namespace.
    pub fn oauth(&self) -> ClientRpcSessionMcpOauth<'a> {
        ClientRpcSessionMcpOauth {
            client: self.client,
        }
    }

    rpc_methods! {
        /// Configures the built-in GitHub MCP server for the session's current auth context.
        wire "session.mcp.configureGitHub"
        params "Credential-free authentication identity used to configure GitHub MCP."
        returns "Result of configuring GitHub MCP."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn configure_git_hub(&self, params: McpConfigureGitHubRequest) -> Result<McpConfigureGitHubResult, Error>
            => call_client(self.client, SESSION_MCP_CONFIGUREGITHUB, params);

    }
}

/// `mcp.externalClient.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionMcpExternalClient<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionMcpExternalClient<'a> {
    rpc_methods! {
        /// Private trusted CLI transport for a caller-owned live MCP client. Exchanges serializable advertisements, correlated tool and protocol callbacks, progress, reverse requests, cancellation, and catalog notifications. The caller retains the client and transport.
        wire "session.mcp.externalClient.exchange"
        params "Object envelope for one trusted live-client transport operation."
        returns "Operation-specific reply or a complete live-client callback frame."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn exchange(&self, params: SessionMcpExternalClientExchangeParams) -> Result<McpExternalClientResult, Error>
            => call_client(self.client, SESSION_MCP_EXTERNALCLIENT_EXCHANGE, params);

    }
}

/// `mcp.oauth.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionMcpOauth<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionMcpOauth<'a> {
    rpc_methods! {
        /// Reserves a host-driven OAuth flow identity before authentication or cancellation.
        wire "session.mcp.oauth.prepareFlow"
        params "Correlation identity reserved before an effectful authentication request."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn prepare_flow(&self, params: SessionMcpOauthPrepareFlowParams) -> Result<(), Error>
            => call_client(self.client, SESSION_MCP_OAUTH_PREPAREFLOW, params), discard serde::de::IgnoredAny;

        /// Cancels an exact host-driven OAuth flow on its original session requester.
        wire "session.mcp.oauth.cancelFlow"
        params "Correlation identity reserved before an effectful authentication request."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn cancel_flow(&self, params: SessionMcpOauthCancelFlowParams) -> Result<(), Error>
            => call_client(self.client, SESSION_MCP_OAUTH_CANCELFLOW, params), discard serde::de::IgnoredAny;

        /// Authenticates an arbitrary MCP URL through the original session credential owner, with correlated host progress and authorization callbacks.
        wire "session.mcp.oauth.authenticate"
        params "Full host-driven authentication for an arbitrary, possibly unsaved, MCP URL."
        returns "Token projection for the existing host-delegated provider."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn authenticate(&self, params: SessionMcpOauthAuthenticateParams) -> Result<McpOauthAuthenticateResult, Error>
            => call_client(self.client, SESSION_MCP_OAUTH_AUTHENTICATE, params);

        /// Checks whether the selected MCP credential owner has a valid access token.
        wire "session.mcp.oauth.hasValidTokens"
        params "A narrow token-validity query against the chosen credential owner."
        returns "Whether the credential operation succeeded."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn has_valid_tokens(&self, params: SessionMcpOauthHasValidTokensParams) -> Result<SessionMcpOauthHasValidTokensResult, Error>
            => call_client(self.client, SESSION_MCP_OAUTH_HASVALIDTOKENS, params);

        /// Attempts silent MCP token refresh without opening a browser.
        wire "session.mcp.oauth.tryRefreshTokens"
        params "A narrow token-validity query against the chosen credential owner."
        returns "Whether the credential operation succeeded."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn try_refresh_tokens(&self, params: SessionMcpOauthTryRefreshTokensParams) -> Result<SessionMcpOauthTryRefreshTokensResult, Error>
            => call_client(self.client, SESSION_MCP_OAUTH_TRYREFRESHTOKENS, params);

        /// Stores a confidential MCP client's static secret in its selected credential owner.
        wire "session.mcp.oauth.saveStaticClientSecret"
        params "Persist a confidential client's static secret without exposing token-store CRUD."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn save_static_client_secret(&self, params: SessionMcpOauthSaveStaticClientSecretParams) -> Result<(), Error>
            => call_client(self.client, SESSION_MCP_OAUTH_SAVESTATICCLIENTSECRET, params), discard serde::de::IgnoredAny;

        /// Releases an explicit host-owned MCP OAuth store on its original session requester.
        wire "session.mcp.oauth.disposeStore"
        params "Dispose an explicit host store without altering the session authorizer's owner."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn dispose_store(&self, params: SessionMcpOauthDisposeStoreParams) -> Result<(), Error>
            => call_client(self.client, SESSION_MCP_OAUTH_DISPOSESTORE, params), discard serde::de::IgnoredAny;

        /// Completes a tokenless initialize handshake for an unsaved remote MCP URL, preserving session egress and the refusing authentication challenge.
        wire "session.mcp.oauth.testConnection"
        params "Tokenless initialize handshake for a possibly unsaved remote MCP server."
        returns "Outcome of the tokenless handshake, with the original challenge when available."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn test_connection(&self, params: SessionMcpOauthTestConnectionParams) -> Result<McpOauthTestConnectionResult, Error>
            => call_client(self.client, SESSION_MCP_OAUTH_TESTCONNECTION, params);

        /// Derives an MCP credential key through the selected session account and store owner.
        wire "session.mcp.oauth.storeKey"
        params "Derive a credential key through the selected account and store owner."
        returns "The selected owner's OAuth credential key."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn store_key(&self, params: SessionMcpOauthStoreKeyParams) -> Result<SessionMcpOauthStoreKeyResult, Error>
            => call_client(self.client, SESSION_MCP_OAUTH_STOREKEY, params);

    }
}

/// `session.mcpSource.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionMcpSource<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionMcpSource<'a> {
    rpc_methods! {
        /// Manages the original trusted CLI host's live IDE client on the canonical session graph. Requires the private host capability and original session ownership; remote peers cannot confer first-party trust.
        wire "session.mcpSource.ideClient"
        params "Original-host request for a session-owned IDE bridge."
        returns "Result of an original-host IDE operation."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn ide_client(&self, params: SessionMcpSourceIdeClientParams) -> Result<McpIdeClientResult, Error>
            => call_client(self.client, SESSION_MCPSOURCE_IDECLIENT, params);

    }
}

/// `session.remote.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionRemote<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionRemote<'a> {
    rpc_methods! {
        /// Replaces an owned session subscription in release and restore phases. Release returns a generation so the caller can check cancellation before restore. Restore requires the same lease and generation and waits for the authoritative snapshot to apply.
        wire "session.remote.reattach"
        params "Request for one phase of replacing an attached session's transport subscription."
        returns "Runtime generation that fences the two subscription replacement phases."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn reattach(&self, params: SessionRemoteReattachParams) -> Result<AhpSessionLeaseResult, Error>
            => call_client(self.client, SESSION_REMOTE_REATTACH, params);

        /// Reads this caller's read-only AHP collaboration and pending-request projection, waiting after an unchanged revision.
        wire "session.remote.readProjection"
        params "Reads the host-owned collaboration and pending-request projection."
        returns "A read-only host projection for clients with synchronous render paths."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn read_projection(&self, params: SessionRemoteReadProjectionParams) -> Result<AhpSessionProjectionResult, Error>
            => call_client(self.client, SESSION_REMOTE_READPROJECTION, params);

        /// Submits one message through its originating trusted CLI host's request-owned admission callback. The runtime owns preparation, routing, and the admitted write.
        wire "session.remote.sendWithAdmission"
        params "One trusted CLI host's message and its invocation-local admission identity."
        returns "Result of sending a user message"
        #[doc = experimental_api_docs!(rpc)]
        pub async fn send_with_admission(&self, params: SessionRemoteSendWithAdmissionParams) -> Result<SendResult, Error>
            => call_client(self.client, SESSION_REMOTE_SENDWITHADMISSION, params);

        /// Publishes composer or view state through an owned AHP session. The runtime coalesces updates and owns retries.
        wire "session.remote.publishState"
        params "Publishes this client's collaboration state through the AHP host."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn publish_state(&self, params: SessionRemotePublishStateParams) -> Result<(), Error>
            => call_client(self.client, SESSION_REMOTE_PUBLISHSTATE, params), discard serde::de::IgnoredAny;

    }
}

/// `session.sandbox.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionSandbox<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionSandbox<'a> {
    rpc_methods! {
        /// Invokes a closed sandbox operation through the session's original authenticated attachment or AHP owner. Requires a trusted in-process host and a matching runtime-owned session binding. Never falls back to the local presentation session.
        wire "session.sandbox.invokeOwned"
        params "Request for an admitted host to use its original remote sandbox owner."
        returns "Existing result of the sandbox operation on its original transport owner."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn invoke_owned(&self, params: SessionSandboxInvokeOwnedParams) -> Result<SandboxInvokeOwnedResult, Error>
            => call_client(self.client, SESSION_SANDBOX_INVOKEOWNED, params);

    }
}

/// `session.taskAnalytics.*` RPCs.
#[derive(Clone, Copy)]
pub struct ClientRpcSessionTaskAnalytics<'a> {
    pub(crate) client: &'a Client,
}

impl<'a> ClientRpcSessionTaskAnalytics<'a> {
    rpc_methods! {
        /// Judges an offline eval run's final task analytics unit before the host starts its process shutdown, and records how long that held the exit. A no-op unless the process opted in to offline eval capture. Requires the trusted in-process CLI host.
        wire "session.taskAnalytics.flushBeforeExit"
        params "Identifies the target session."
        #[doc = experimental_api_docs!(rpc)]
        pub async fn flush_before_exit(&self, params: SessionTaskAnalyticsFlushBeforeExitParams) -> Result<(), Error>
            => call_client(self.client, SESSION_TASKANALYTICS_FLUSHBEFOREEXIT, params), discard serde::de::IgnoredAny;

    }
}

/// Typed view over a [`crate::session::Session`]'s RPC namespace.
#[derive(Clone, Copy)]
pub(crate) struct SessionRpc<'a> {
    pub(crate) session: &'a dyn SessionRpcTarget,
}

impl<'a> SessionRpc<'a> {}
