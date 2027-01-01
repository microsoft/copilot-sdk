//! Auto-generated typed JSON-RPC namespace — do not edit manually.
//!
//! Generated from `api.schema.json` by `scripts/codegen/rust.ts`. The
//! [`ClientRpc`] and [`SessionRpc`] view structs let callers reach each supported
//! protocol method through a typed namespace tree, so wire method names
//! and request/response shapes live in exactly one place — this file.

#![allow(missing_docs)]
#![allow(clippy::too_many_arguments)]
#![allow(deprecated)]
#![allow(dead_code)]

use super::api_types::*;
use super::session_events::{Quota, SessionMode, UsageGetMetricsResult};
use crate::session::SessionRpcTarget;
use crate::{Client, Error};

// Parameterless calls still send an object, never null or absent params.
#[derive(serde::Serialize)]
pub(super) struct EmptyParams {}

// Serialize before building either future so large requests do not occupy a second async frame.
pub(super) fn call_client<T: serde::de::DeserializeOwned>(
    client: &Client,
    method: &str,
    params: impl serde::Serialize,
) -> impl Future<Output = Result<T, Error>> {
    let wire_params = serde_json::to_value(params);
    async move { client.call_typed(method, Some(wire_params?)).await }
}

fn call_session<T: serde::de::DeserializeOwned>(
    session: &dyn SessionRpcTarget,
    method: &str,
    params: impl serde::Serialize,
) -> impl Future<Output = Result<T, Error>> {
    let wire_params = serde_json::to_value(params);
    async move {
        let mut wire_params = wire_params?;
        wire_params["sessionId"] = serde_json::Value::String(session.id().to_string());
        session.client().call_typed(method, Some(wire_params)).await
    }
}

/// Session method paths for in-process host adapters.
#[doc(hidden)]
pub const SESSION_METHOD_PATHS: &[(&str, &[&str])] = &[
    session_path!("persistence", "flush"),
    session_path!("extensions", "setManagementToolsEnabled"),
    session_path!("extensions", "configureHost"),
    session_path!("extensions", "inspectService"),
    session_path!("extensions", "configure"),
    session_path!("extensions", "getHostState"),
    session_path!("extensions", "setManagementTools"),
    session_path!("extensions", "shutdown"),
    session_path!("extensions", "getPolicy"),
    session_path!("extensions", "list"),
    session_path!("extensions", "enable"),
    session_path!("extensions", "disable"),
    session_path!("extensions", "setDisabled"),
    session_path!("extensions", "reload"),
    session_path!("extensions", "reconcile"),
    session_path!("extensions", "sendAttachmentsToMessage"),
    session_path!("plugins", "inspectExtensionContributions"),
    session_path!("plugins", "list"),
    session_path!("plugins", "install"),
    session_path!("plugins", "uninstall"),
    session_path!("plugins", "update"),
    session_path!("plugins", "enable"),
    session_path!("plugins", "disable"),
    session_path!("plugins", "marketplaces", "list"),
    session_path!("plugins", "marketplaces", "add"),
    session_path!("plugins", "marketplaces", "remove"),
    session_path!("plugins", "marketplaces", "browse"),
    session_path!("plugins", "marketplaces", "refresh"),
    session_path!("plugins", "marketplaces", "search"),
    session_path!("plugins", "marketplaces", "checkUpdate"),
    session_path!("plugins", "getDefaults"),
    session_path!("plugins", "checkUpdate"),
    session_path!("plugins", "reload"),
    session_path!("plugins", "resolveActivation"),
    session_path!("plugins", "retryManaged"),
    session_path!("plugins", "inspectInventory"),
    session_path!("name", "generate"),
    session_path!("name", "get"),
    session_path!("name", "set"),
    session_path!("name", "setAuto"),
    session_path!("model", "refinePrompt"),
    session_path!("model", "generateBranchSlug"),
    session_path!("model", "getCurrent"),
    session_path!("model", "resolveDefault"),
    session_path!("model", "resolveSelection"),
    session_path!("model", "startupAdmission"),
    session_path!("model", "isAutoAvailableForPicker"),
    session_path!("model", "describeLoadError"),
    session_path!("model", "switchTo"),
    session_path!("model", "switchAutoTier"),
    session_path!("model", "switchFusionTier"),
    session_path!("model", "applyStartupOverlay"),
    session_path!("model", "clearStartupSeed"),
    session_path!("model", "applyRequestedSessionLimits"),
    session_path!("model", "setAllowedModels"),
    session_path!("model", "setReasoningEffort"),
    session_path!("model", "getSelectionPolicy"),
    session_path!("model", "getSelectionCatalog"),
    session_path!("model", "getStatus"),
    session_path!("model", "initializeSelection"),
    session_path!("model", "setServiceTier"),
    session_path!("model", "getRepositoryPolicy"),
    session_path!("model", "getProviderReasoningDefault"),
    session_path!("model", "getReasoningSummaries"),
    session_path!("model", "initializeReasoningSummaries"),
    session_path!("model", "claimStartupDeprecationWarnings"),
    session_path!("model", "getComplementaryCritic"),
    session_path!("model", "describeClientCatalog"),
    session_path!("model", "listWatch", "open"),
    session_path!("model", "listWatch", "updateContext"),
    session_path!("model", "listWatch", "refresh"),
    session_path!("model", "listWatch", "nextOutcome"),
    session_path!("model", "listWatch", "startCopilotFreeActivation"),
    session_path!("model", "listWatch", "nextActivationStatus"),
    session_path!("model", "listWatch", "close"),
    session_path!("model", "enablePolicy"),
    session_path!("model", "list"),
    session_path!("mcp", "externalClient", "exchange"),
    session_path!("mcp", "ide", "state"),
    session_path!("mcp", "callTool"),
    session_path!("mcp", "setConnectedIdeInfo"),
    session_path!("mcp", "list"),
    session_path!("mcp", "listConfigured"),
    session_path!("mcp", "listTools"),
    session_path!("mcp", "enable"),
    session_path!("mcp", "disable"),
    session_path!("mcp", "releaseSessionDisable"),
    session_path!("mcp", "reload"),
    session_path!("mcp", "moveLoadingToBackground"),
    session_path!("mcp", "reloadWithConfig"),
    session_path!("mcp", "getConfigState"),
    session_path!("mcp", "executeSampling"),
    session_path!("mcp", "cancelSamplingExecution"),
    session_path!("mcp", "setEnvValueMode"),
    session_path!("mcp", "removeGitHub"),
    session_path!("mcp", "configureGitHub"),
    session_path!("mcp", "startServer"),
    session_path!("mcp", "restartServer"),
    session_path!("mcp", "stopServer"),
    session_path!("mcp", "stopPluginServers"),
    session_path!("mcp", "registerExternalClient"),
    session_path!("mcp", "unregisterExternalClient"),
    session_path!("mcp", "isServerRunning"),
    session_path!("mcp", "getToolTokenBreakdown"),
    session_path!("mcp", "oauth", "handlePendingRequest"),
    session_path!("mcp", "oauth", "authenticationStateChanged"),
    session_path!("mcp", "oauth", "prepareLogin"),
    session_path!("mcp", "oauth", "prepareFlow"),
    session_path!("mcp", "oauth", "cancelFlow"),
    session_path!("mcp", "oauth", "authenticate"),
    session_path!("mcp", "oauth", "hasValidTokens"),
    session_path!("mcp", "oauth", "tryRefreshTokens"),
    session_path!("mcp", "oauth", "saveStaticClientSecret"),
    session_path!("mcp", "oauth", "disposeStore"),
    session_path!("mcp", "oauth", "testConnection"),
    session_path!("mcp", "oauth", "storeKey"),
    session_path!("mcp", "oauth", "login"),
    session_path!("mcp", "oauth", "complete"),
    session_path!("mcp", "oauth", "probe"),
    session_path!("mcp", "oauth", "cancelLogin"),
    session_path!("mcp", "oauth", "respond"),
    session_path!("mcp", "headers", "handlePendingHeadersRefreshRequest"),
    session_path!("mcp", "apps", "readResource"),
    session_path!("mcp", "apps", "listTools"),
    session_path!("mcp", "apps", "callTool"),
    session_path!("mcp", "apps", "setHostContext"),
    session_path!("mcp", "apps", "getHostContext"),
    session_path!("mcp", "apps", "diagnose"),
    session_path!("mcp", "resources", "read"),
    session_path!("mcp", "resources", "list"),
    session_path!("mcp", "resources", "listTemplates"),
    session_path!("mcp", "prompts", "list"),
    session_path!("mcp", "prompts", "get"),
    session_path!("mcp", "inspectConfiguration"),
    session_path!("mcp", "getThirdPartyPolicy"),
    session_path!("eventLog", "publish"),
    session_path!("eventLog", "read"),
    session_path!("eventLog", "tail"),
    session_path!("eventLog", "evict"),
    session_path!("eventLog", "registerInterest"),
    session_path!("eventLog", "releaseInterest"),
    session_path!("remote", "reattach"),
    session_path!("remote", "readProjection"),
    session_path!("remote", "sendWithAdmission"),
    session_path!("remote", "publishState"),
    session_path!("remote", "attachMissionControl"),
    session_path!("remote", "waitForStart"),
    session_path!("remote", "getFrontendUrl"),
    session_path!("remote", "enable"),
    session_path!("remote", "disable"),
    session_path!("remote", "notifySteerableChanged"),
    session_path!("management", "configure"),
    session_path!("management", "list"),
    session_path!("management", "message"),
    session_path!("management", "create"),
    session_path!("management", "close"),
    session_path!("providers", "getCatalog"),
    session_path!("providers", "discover"),
    session_path!("providers", "getStatus"),
    session_path!("providers", "models", "list"),
    session_path!("providers", "models", "listDiscovered"),
    session_path!("providers", "models", "prepareConfiguration"),
    session_path!("providers", "models", "diagnose"),
    session_path!("suspend"),
    session_path!("retainView"),
    session_path!("releaseView"),
    session_path!("send"),
    session_path!("sendAndWait"),
    session_path!("sendMessages"),
    session_path!("sandbox", "getEnforcementStatus"),
    session_path!("sandbox", "getCachedEnforcementStatus"),
    session_path!("sandbox", "getState"),
    session_path!("sandbox", "registerProxySecrets"),
    session_path!("sandbox", "resetSessionChoices"),
    session_path!("sandbox", "invokeOwned"),
    session_path!("sandbox", "getCredentialSuggestions"),
    session_path!("sandbox", "disableForSession"),
    session_path!("sandbox", "grantPathForRequest"),
    session_path!("sandbox", "grantPathWithoutRerunForRequest"),
    session_path!("sandbox", "ensureEnforcementAvailable"),
    session_path!("sandbox", "getRemoteMcpEgress"),
    session_path!("sendSystemNotification"),
    session_path!("abort"),
    session_path!("escalate"),
    session_path!("interruptMainTurn"),
    session_path!("cancelAllBackgroundAgents"),
    session_path!("shutdown"),
    session_path!("gitHubAuth", "getStatus"),
    session_path!("gitHubAuth", "setCredentials"),
    session_path!("gitHubAuth", "getCurrentAuthInfo"),
    session_path!("gitHubAuth", "resolveCurrentAuthInfo"),
    session_path!("gitHubAuth", "resolveCurrentState"),
    session_path!("gitHubAuth", "applyCurrentState"),
    session_path!("gitHubAuth", "applySelection"),
    session_path!("gitHubAuth", "clearCredentials"),
    session_path!("gitHubAuth", "getAllAuthAvailable"),
    session_path!("gitHubAuth", "refreshCopilotUser"),
    session_path!("gitHubAuth", "login"),
    session_path!("gitHubAuth", "switchToAuth"),
    session_path!("gitHubAuth", "logoutUser"),
    session_path!("gitHubAuth", "waitForStaffModeActivation"),
    session_path!("account", "getActive"),
    session_path!("account", "lastErrors"),
    session_path!("account", "setActive"),
    session_path!("account", "logout"),
    session_path!("account", "getQuota"),
    session_path!("debug", "collectLogs"),
    session_path!("canvas", "list"),
    session_path!("canvas", "listOpen"),
    session_path!("canvas", "open"),
    session_path!("canvas", "close"),
    session_path!("canvas", "action", "invoke"),
    session_path!("canvas", "provider", "register"),
    session_path!("canvas", "provider", "unregister"),
    session_path!("canvasSource", "close"),
    session_path!("workflow", "run"),
    session_path!("workflow", "resume"),
    session_path!("workflow", "runFromTool"),
    session_path!("workflow", "resumeFromTool"),
    session_path!("workflow", "getRun"),
    session_path!("workflow", "listRuns"),
    session_path!("workflow", "getRunDetail"),
    session_path!("workflow", "getRunProgress"),
    session_path!("workflow", "cancel"),
    session_path!("workflow", "pause"),
    session_path!("workflow", "pauseAtCheckpoint"),
    session_path!("workflow", "log"),
    session_path!("workflow", "agent"),
    session_path!("workflow", "journal", "get"),
    session_path!("workflow", "journal", "put"),
    session_path!("featureFlags", "configure"),
    session_path!("featureFlags", "read"),
    session_path!("featureFlags", "update"),
    session_path!("dynamicContext", "getConfig"),
    session_path!("dynamicContext", "setConfig"),
    session_path!("mode", "get"),
    session_path!("mode", "set"),
    session_path!("plan", "read"),
    session_path!("plan", "update"),
    session_path!("plan", "delete"),
    session_path!("plan", "readSqlTodos"),
    session_path!("plan", "readSqlTodosWithDependencies"),
    session_path!("workspaces", "getWorkspace"),
    session_path!("workspaces", "updateMetadata"),
    session_path!("workspaces", "ensure"),
    session_path!("workspaces", "listFiles"),
    session_path!("workspaces", "readFile"),
    session_path!("workspaces", "createFile"),
    session_path!("workspaces", "statFile"),
    session_path!("workspaces", "createDirectory"),
    session_path!("workspaces", "removePath"),
    session_path!("workspaces", "renamePath"),
    session_path!("workspaces", "listCheckpoints"),
    session_path!("workspaces", "readCheckpoint"),
    session_path!("workspaces", "addSummary"),
    session_path!("workspaces", "truncateSummaries"),
    session_path!("workspaces", "readAutopilotObjective"),
    session_path!("workspaces", "writeAutopilotObjective"),
    session_path!("workspaces", "deleteAutopilotObjective"),
    session_path!("workspaces", "autopilotObjectiveExists"),
    session_path!("workspaces", "saveLargePaste"),
    session_path!("workspaces", "diff"),
    session_path!("autopilotObjective", "getState"),
    session_path!("autopilotObjective", "setStayInAutopilot"),
    session_path!("autopilot", "evaluateIdleContinuation"),
    session_path!("completions", "getTriggerCharacters"),
    session_path!("completions", "request"),
    session_path!("instructions", "getSources"),
    session_path!("instructions", "reload"),
    session_path!("customizations", "getPolicy"),
    session_path!("customizations", "reload"),
    session_path!("fleet", "start"),
    session_path!("agent", "list"),
    session_path!("agent", "getAvailableSnapshot"),
    session_path!("agent", "setPrompt"),
    session_path!("agent", "fetchRemotePrompt"),
    session_path!("agent", "getCurrent"),
    session_path!("agent", "select"),
    session_path!("agent", "deselect"),
    session_path!("agent", "reload"),
    session_path!("agent", "startMetadataGeneration"),
    session_path!("agent", "getMetadataGenerationResult"),
    session_path!("agent", "cancelMetadataGeneration"),
    session_path!("tasks", "startAgent"),
    session_path!("tasks", "list"),
    session_path!("tasks", "register"),
    session_path!("tasks", "update"),
    session_path!("tasks", "refresh"),
    session_path!("tasks", "waitForPending"),
    session_path!("tasks", "getProgress"),
    session_path!("tasks", "readOutput"),
    session_path!("tasks", "getCurrentPromotable"),
    session_path!("tasks", "promoteToBackground"),
    session_path!("tasks", "promoteCurrentToBackground"),
    session_path!("tasks", "cancel"),
    session_path!("tasks", "remove"),
    session_path!("tasks", "sendMessage"),
    session_path!("skills", "list"),
    session_path!("skills", "getDefinitions"),
    session_path!("skills", "getInvoked"),
    session_path!("skills", "enable"),
    session_path!("skills", "disable"),
    session_path!("skills", "reload"),
    session_path!("skills", "getDiagnostics"),
    session_path!("skills", "ensureLoaded"),
    session_path!("skills", "getLoadedSnapshot"),
    session_path!("skills", "inspectInventory"),
    session_path!("skills", "resources", "install"),
    session_path!("skills", "resources", "remove"),
    session_path!("diagnostics", "configure"),
    session_path!("diagnostics", "read"),
    session_path!("diagnostics", "lifecycle", "read"),
    session_path!("connectors", "getCapabilities"),
    session_path!("connectors", "getAccount"),
    session_path!("connectors", "getStatus"),
    session_path!("connectors", "list"),
    session_path!("connectors", "refresh"),
    session_path!("connectors", "connect"),
    session_path!("connectors", "reconnect"),
    session_path!("connectors", "continueConnection"),
    session_path!("connectors", "disconnect"),
    session_path!("connectors", "reconcile"),
    session_path!("connectors", "reconcileForStartup"),
    session_path!("connectors", "withdrawProjection"),
    session_path!("connectors", "gitHubCliAuthorization", "begin"),
    session_path!("connectors", "gitHubCliAuthorization", "readOutput"),
    session_path!("connectors", "gitHubCliAuthorization", "complete"),
    session_path!("connectors", "gitHubCliAuthorization", "apply"),
    session_path!("connectors", "gitHubCliAuthorization", "cancel"),
    session_path!("connectors", "gitHubCliAuthorization", "abandon"),
    session_path!("managedSettings", "getCurrentSnapshot"),
    session_path!("managedSettings", "emitResolvedSnapshot"),
    session_path!("managedSettings", "awaitApplied"),
    session_path!("managedSettings", "awaitPublished"),
    session_path!("managedSettings", "get"),
    session_path!("managedSettings", "refresh"),
    session_path!("managedSettings", "recheckPolicyHelper"),
    session_path!("provider", "getEndpoint"),
    session_path!("provider", "add"),
    session_path!("provider", "updateProvider"),
    session_path!("provider", "updateModel"),
    session_path!("provider", "sync"),
    session_path!("provider", "getStatus"),
    session_path!("provider", "getSelectedModelUsageStatus"),
    session_path!("provider", "withdraw"),
    session_path!("options", "update"),
    session_path!("host", "updateControls"),
    session_path!("host", "getCallbackFileSinks"),
    session_path!("host", "watchClose"),
    session_path!("lsp", "initialize"),
    session_path!("lsp", "list"),
    session_path!("lsp", "start"),
    session_path!("lsp", "stop"),
    session_path!("lsp", "diagnose"),
    session_path!("lsp", "set"),
    session_path!("tools", "execute"),
    session_path!("tools", "getBuiltinDescriptors"),
    session_path!("tools", "taskCompleteEventData"),
    session_path!("tools", "handlePendingToolCall"),
    session_path!("tools", "reportProgress"),
    session_path!("tools", "listPendingRequests"),
    session_path!("tools", "initializeAndValidate"),
    session_path!("tools", "getCurrentMetadata"),
    session_path!("tools", "set"),
    session_path!("tools", "getSubagentSettings"),
    session_path!("tools", "updateSubagentSettings"),
    session_path!("memory", "importRecord"),
    session_path!("index", "request"),
    session_path!("commands", "list"),
    session_path!("commands", "invoke"),
    session_path!("commands", "finalizeInvocationEffect"),
    session_path!("commands", "handlePendingCommand"),
    session_path!("commands", "execute"),
    session_path!("commands", "enqueue"),
    session_path!("commands", "respondToQueuedCommand"),
    session_path!("commands", "reportQueuedCommandWait"),
    session_path!("taskAnalytics", "flushBeforeExit"),
    session_path!("telemetry", "getEngagementId"),
    session_path!("telemetry", "reload"),
    session_path!("telemetry", "setFeatureOverrides"),
    session_path!("capabilities", "getLocal"),
    session_path!("ui", "snapshot"),
    session_path!("ui", "ephemeralQuery"),
    session_path!("ui", "elicitation"),
    session_path!("ui", "handlePendingElicitation"),
    session_path!("ui", "handlePendingFusionFeedback"),
    session_path!("ui", "submitFusionFeedbackDetail"),
    session_path!("ui", "handleHumanAskUser"),
    session_path!("ui", "handlePendingUserInput"),
    session_path!("ui", "handleHumanUserInput"),
    session_path!("ui", "handlePendingSampling"),
    session_path!("ui", "handlePendingAutoModeSwitch"),
    session_path!("ui", "handlePendingSessionLimitsExhausted"),
    session_path!("ui", "handlePendingExitPlanMode"),
    session_path!("ui", "handleHumanExitPlanMode"),
    session_path!("ui", "registerDirectAutoModeSwitchHandler"),
    session_path!("ui", "unregisterDirectAutoModeSwitchHandler"),
    session_path!("permissions", "configure"),
    session_path!("permissions", "handlePendingPermissionRequest"),
    session_path!("permissions", "pendingRequests"),
    session_path!("permissions", "setApproveAll"),
    session_path!("permissions", "setMode"),
    session_path!("permissions", "getMode"),
    session_path!("permissions", "getCapabilities"),
    session_path!("permissions", "modifyRules"),
    session_path!("permissions", "getAllowAll"),
    session_path!("permissions", "checkSamplingApproval"),
    session_path!("permissions", "managedReviewRequired"),
    session_path!("permissions", "evaluateManagedDenial"),
    session_path!("permissions", "recordPreServiceDecision"),
    session_path!("permissions", "setRuntimeOwnedCustomTools"),
    session_path!("permissions", "getRequired"),
    session_path!("permissions", "setRequired"),
    session_path!("permissions", "resetSessionApprovals"),
    session_path!("permissions", "clearResumeEscalation"),
    session_path!("permissions", "notifyPromptShown"),
    session_path!("permissions", "notifyPendingPromptShown"),
    session_path!("permissions", "additionalDirectories", "list"),
    session_path!("permissions", "paths", "list"),
    session_path!("permissions", "paths", "add"),
    session_path!("permissions", "paths", "updatePrimary"),
    session_path!("permissions", "paths", "isPathWithinAllowedDirectories"),
    session_path!("permissions", "paths", "isPathWithinWorkspace"),
    session_path!("permissions", "locations", "resolve"),
    session_path!("permissions", "locations", "apply"),
    session_path!("permissions", "locations", "checkSamplingApproval"),
    session_path!("permissions", "locations", "addToolApproval"),
    session_path!("permissions", "folderTrust", "isTrusted"),
    session_path!("permissions", "folderTrust", "addSessionTrusted"),
    session_path!("permissions", "folderTrust", "addTrusted"),
    session_path!("permissions", "urls", "setUnrestrictedMode"),
    session_path!("permissions", "repositoryDisabledNames"),
    session_path!("metadata", "getWorkingDirectoryContext"),
    session_path!("metadata", "snapshot"),
    session_path!("metadata", "getClientMetadata"),
    session_path!("metadata", "updateClientMetadata"),
    session_path!("metadata", "isProcessing"),
    session_path!("metadata", "getLiveMetadata"),
    session_path!("metadata", "activity"),
    session_path!("metadata", "contextInfo"),
    session_path!("metadata", "getContextAttribution"),
    session_path!("metadata", "getContextHeaviestMessages"),
    session_path!("metadata", "recordContextChange"),
    session_path!("metadata", "setWorkingDirectory"),
    session_path!("metadata", "recomputeContextTokens"),
    session_path!("log"),
    session_path!("settings", "snapshot"),
    session_path!("settings", "evaluatePredicate"),
    session_path!("contentExclusion", "checkPaths"),
    session_path!("shell", "exec"),
    session_path!("shell", "kill"),
    session_path!("shell", "executeUserRequested"),
    session_path!("shell", "cancelUserRequested"),
    session_path!("history", "importConversation"),
    session_path!("history", "compact"),
    session_path!("history", "truncate"),
    session_path!("history", "listRewindPoints"),
    session_path!("history", "wasFileChangeTrackingActive"),
    session_path!("history", "enableFileChangeTracking"),
    session_path!("history", "disableFileChangeTracking"),
    session_path!("history", "getChatMessages"),
    session_path!("history", "previewRewind"),
    session_path!("history", "rewind"),
    session_path!("history", "cancelBackgroundCompaction"),
    session_path!("history", "setCompactionConfig"),
    session_path!("history", "abortManualCompaction"),
    session_path!("history", "summarizeForHandoff"),
    session_path!("history", "clearContext"),
    session_path!("queue", "pendingItems"),
    session_path!("queue", "snapshot"),
    session_path!("queue", "moveItem"),
    session_path!("queue", "insertAt"),
    session_path!("queue", "removeAt"),
    session_path!("queue", "updateText"),
    session_path!("queue", "withdrawMessage"),
    session_path!("queue", "appendSteering"),
    session_path!("queue", "duplicateAt"),
    session_path!("queue", "setDrainPaused"),
    session_path!("queue", "sendNow"),
    session_path!("queue", "hasPending"),
    session_path!("queue", "beginDeferredIdleDrain"),
    session_path!("queue", "finishDeferredIdleDrain"),
    session_path!("queue", "deferSessionIdle"),
    session_path!("queue", "removeMostRecent"),
    session_path!("queue", "clear"),
    session_path!("queue", "consumeSystemNotifications"),
    session_path!("queue", "enqueueResumePending"),
    session_path!("queue", "process"),
    session_path!("usage", "getMetrics"),
    session_path!("usage", "setCodeChanges"),
    session_path!("limitPrediction", "predict"),
    session_path!("nextActionPrediction", "reportInteraction"),
    session_path!("nextActionPrediction", "updateInput"),
    session_path!("nextActionPrediction", "suggest"),
    session_path!("nextActionPrediction", "reportSessions"),
    session_path!("visibility", "get"),
    session_path!("visibility", "set"),
    session_path!("schedule", "list"),
    session_path!("schedule", "hydrate"),
    session_path!("schedule", "hasSelfPaced"),
    session_path!("schedule", "add"),
    session_path!("schedule", "addCron"),
    session_path!("schedule", "addAt"),
    session_path!("schedule", "addSelfPaced"),
    session_path!("schedule", "rearmSelfPaced"),
    session_path!("schedule", "stop"),
    session_path!("prAuto", "start"),
    session_path!("prAuto", "status"),
    session_path!("prAuto", "stop"),
    session_path!("cafeMetrics", "attach"),
    session_path!("cafeMetrics", "detach"),
    session_path!("mcpSource", "ideClient"),
    session_path!("research", "listReports"),
    session_path!("github", "createSecretGist"),
];

/// Typed view over the [`Client`]'s server-level RPC namespace.
#[derive(Clone, Copy)]
pub struct ClientRpc<'a> {
    pub(crate) client: &'a Client,
}

rpc_children! { ClientRpc<'a>, client: Client;
    pub fn account(&self) -> ClientRpcAccount<'a> = "account.*";
    pub fn agent_registry(&self) -> ClientRpcAgentRegistry<'a> = "agentRegistry.*";
    pub fn agents(&self) -> ClientRpcAgents<'a> = "agents.*";
    pub fn azure_ml(&self) -> ClientRpcAzureMl<'a> = "azureMl.*";
    pub(crate) fn cafe_metrics(&self) -> ClientRpcCafeMetrics<'a> = "cafeMetrics.*";
    pub fn catalog(&self) -> ClientRpcCatalog<'a> = "catalog.*";
    pub fn commands(&self) -> ClientRpcCommands<'a> = "commands.*";
    pub fn connectors(&self) -> ClientRpcConnectors<'a> = "connectors.*";
    pub fn content_exclusion(&self) -> ClientRpcContentExclusion<'a> = "contentExclusion.*";
    pub fn context_board(&self) -> ClientRpcContextBoard<'a> = "contextBoard.*";
    pub(crate) fn debug(&self) -> ClientRpcDebug<'a> = "debug.*";
    pub fn decisions(&self) -> ClientRpcDecisions<'a> = "decisions.*";
    pub fn environments(&self) -> ClientRpcEnvironments<'a> = "environments.*";
    pub fn extensions(&self) -> ClientRpcExtensions<'a> = "extensions.*";
    pub fn fetch(&self) -> ClientRpcFetch<'a> = "fetch.*";
    pub fn hooks(&self) -> ClientRpcHooks<'a> = "hooks.*";
    pub fn host(&self) -> ClientRpcHost<'a> = "host.*";
    pub fn instructions(&self) -> ClientRpcInstructions<'a> = "instructions.*";
    pub fn llm_inference(&self) -> ClientRpcLlmInference<'a> = "llmInference.*";
    pub fn local_models(&self) -> ClientRpcLocalModels<'a> = "localModels.*";
    pub fn logging(&self) -> ClientRpcLogging<'a> = "logging.*";
    pub fn lsp(&self) -> ClientRpcLsp<'a> = "lsp.*";
    pub fn managed_settings(&self) -> ClientRpcManagedSettings<'a> = "managedSettings.*";
    pub fn mcp(&self) -> ClientRpcMcp<'a> = "mcp.*";
    pub fn memories(&self) -> ClientRpcMemories<'a> = "memories.*";
    pub fn models(&self) -> ClientRpcModels<'a> = "models.*";
    pub fn network(&self) -> ClientRpcNetwork<'a> = "network.*";
    pub fn permissions(&self) -> ClientRpcPermissions<'a> = "permissions.*";
    pub fn plugins(&self) -> ClientRpcPlugins<'a> = "plugins.*";
    pub fn providers(&self) -> ClientRpcProviders<'a> = "providers.*";
    pub fn runtime(&self) -> ClientRpcRuntime<'a> = "runtime.*";
    pub fn sandbox(&self) -> ClientRpcSandbox<'a> = "sandbox.*";
    pub fn secrets(&self) -> ClientRpcSecrets<'a> = "secrets.*";
    pub fn session_fs(&self) -> ClientRpcSessionFs<'a> = "sessionFs.*";
    pub fn sessions(&self) -> ClientRpcSessions<'a> = "sessions.*";
    pub fn shell(&self) -> ClientRpcShell<'a> = "shell.*";
    pub fn skills(&self) -> ClientRpcSkills<'a> = "skills.*";
    pub fn task_analytics(&self) -> ClientRpcTaskAnalytics<'a> = "taskAnalytics.*";
    pub fn tools(&self) -> ClientRpcTools<'a> = "tools.*";
    pub fn user(&self) -> ClientRpcUser<'a> = "user.*";
}

rpc_children! { ClientRpcAccount<'a>, client: Client;
    pub fn auth_provider(&self) -> ClientRpcAccountAuthProvider<'a> = "account.authProvider.*";
    pub fn authenticate(&self) -> ClientRpcAccountAuthenticate<'a> = "account.authenticate.*";
}

rpc_children! { ClientRpcHost<'a>, client: Client;
    pub fn callbacks(&self) -> ClientRpcHostCallbacks<'a> = "host.callbacks.*";
    pub fn transports(&self) -> ClientRpcHostTransports<'a> = "host.transports.*";
}

rpc_children! { ClientRpcLogging<'a>, client: Client;
    pub fn file(&self) -> ClientRpcLoggingFile<'a> = "logging.file.*";
}

rpc_children! { ClientRpcManagedSettings<'a>, client: Client;
    pub fn permissions(&self) -> ClientRpcManagedSettingsPermissions<'a> = "managedSettings.permissions.*";
}

rpc_children! { ClientRpcMcp<'a>, client: Client;
    pub fn config(&self) -> ClientRpcMcpConfig<'a> = "mcp.config.*";
    pub fn installations(&self) -> ClientRpcMcpInstallations<'a> = "mcp.installations.*";
    pub fn secrets(&self) -> ClientRpcMcpSecrets<'a> = "mcp.secrets.*";
}

rpc_children! { ClientRpcPermissions<'a>, client: Client;
    pub fn extension_approvals(&self) -> ClientRpcPermissionsExtensionApprovals<'a> = "permissions.extensionApprovals.*";
    pub fn folder_trust(&self) -> ClientRpcPermissionsFolderTrust<'a> = "permissions.folderTrust.*";
}

rpc_children! { ClientRpcPlugins<'a>, client: Client;
    pub fn builtin(&self) -> ClientRpcPluginsBuiltin<'a> = "plugins.builtin.*";
    pub fn marketplaces(&self) -> ClientRpcPluginsMarketplaces<'a> = "plugins.marketplaces.*";
}

rpc_children! { ClientRpcProviders<'a>, client: Client;
    pub fn config(&self) -> ClientRpcProvidersConfig<'a> = "providers.config.*";
}

rpc_children! { ClientRpcSandbox<'a>, client: Client;
    pub fn proxy_ca(&self) -> ClientRpcSandboxProxyCa<'a> = "sandbox.proxyCa.*";
}

rpc_children! { ClientRpcSkills<'a>, client: Client;
    pub fn config(&self) -> ClientRpcSkillsConfig<'a> = "skills.config.*";
    pub fn installations(&self) -> ClientRpcSkillsInstallations<'a> = "skills.installations.*";
}

rpc_children! { ClientRpcUser<'a>, client: Client;
    pub fn settings(&self) -> ClientRpcUserSettings<'a> = "user.settings.*";
}

rpc_methods! { call_client(client);
    ClientRpc {
        /// Checks server responsiveness and returns protocol information.
        params "Optional message to echo back to the caller."
        returns "Server liveness response, including the echoed message, current server timestamp, and protocol version."
        experimental(rpc) pub async fn ping(&self, params: PingRequest) -> Result<PingResult, Error> => "ping";

        /// Registers the calling SDK client as the per-entrypoint extension launch provider. Call before creating any sessions. When omitted, the runtime uses its built-in extension launcher.
        experimental(rpc) pub async fn register_extension_launch_provider(&self) -> Result<(), Error> => "registerExtensionLaunchProvider", discard serde::de::IgnoredAny;

    }

    ClientRpcAccount {
        /// Gets quota for the connection's default account, a saved account, or an explicit GitHub token.
        returns "Quota for the current or selected account."
        experimental(rpc) pub async fn get_quota(&self) -> Result<AccountGetQuotaResult, Error> => "account.getQuota";

        /// Gets quota for the connection's default account, a saved account, or an explicit GitHub token.
        params "Select a saved account or supply a GitHub token. Omit both for the connection's default account."
        returns "Quota for the current or selected account."
        experimental(rpc) pub async fn get_quota_with_params(&self, params: AccountGetQuotaRequest) -> Result<AccountGetQuotaResult, Error> => "account.getQuota";

        /// Gets quota for the connection's default account, a saved account, or an explicit GitHub token.
        params "Select a saved account or supply a GitHub token. Omit both for the connection's default account."
        returns "Quota for the current or selected account."
        notes {
            ///
            /// Accepts [`AccountGetQuotaOptions`], including inputs added after [`AccountGetQuotaRequest`].
        }
        experimental(rpc) pub async fn get_quota_with_options(&self, params: AccountGetQuotaOptions) -> Result<AccountGetQuotaResult, Error> => "account.getQuota";

        /// Gets the currently active authentication credentials from the global auth manager.
        returns "Current authentication state"
        experimental(rpc) pub async fn get_current_auth(&self) -> Result<AccountGetCurrentAuthResult, Error> => "account.getCurrentAuth";

        /// Gets all authenticated users available for account switching.
        returns "List of all authenticated users"
        experimental(rpc) pub async fn get_all_users(&self) -> Result<AccountGetAllUsersResult, Error> => "account.getAllUsers";

        /// Lists the calling connection's saved accounts, including identities with unavailable credentials. Does not include external credentials or session-specific state.
        returns "Known shared accounts, one entry per canonical account identifier."
        experimental(rpc) pub async fn list(&self) -> Result<AccountList, Error> => "account.list";

        /// Validates and stores authentication credentials. When login is omitted, resolves the authenticated user from the token before persistence.
        params "Credentials to validate and store. Omit login to resolve the authenticated user from the token."
        returns "Result of a successful login; throws on failure"
        experimental(rpc) pub async fn login(&self, params: AccountLoginRequest) -> Result<AccountLoginResult, Error> => "account.login";

        /// Removes user authentication from keychain and persisted state.
        params "User to log out. Do not combine accountId with selectionId or authInfo. When both legacy fields are present, selectionId takes precedence."
        experimental(rpc) pub async fn logout(&self, params: AccountLogoutRequest) -> Result<(), Error> => "account.logout", discard serde::de::IgnoredAny;

        /// Removes user authentication from keychain and persisted state.
        params "User to log out. Do not combine accountId with selectionId or authInfo. When both legacy fields are present, selectionId takes precedence."
        notes {
            ///
            /// Accepts [`AccountLogoutOptions`], including inputs added after [`AccountLogoutRequest`].
        }
        experimental(rpc) pub async fn logout_with_options(&self, params: AccountLogoutOptions) -> Result<(), Error> => "account.logout", discard serde::de::IgnoredAny;

        /// Signs out the original connection's active Copilot-managed GitHub identity and clears its active authentication publication. Returns false when no identity exists. Refuses credentials owned by an environment variable, GitHub CLI, or an external host before changing authentication. Unlike account.logout, this does not immediately select a different saved account.
        returns "Whether an active Copilot-managed identity was signed out."
        experimental(rpc) pub async fn logout_current(&self) -> Result<AccountLogoutCurrentResult, Error> => "account.logoutCurrent";

    }

    ClientRpcAccountAuthProvider {
        /// Lists authentication providers and whether the calling connection supports signing in with each. Unavailable providers remain in the list.
        returns "Authentication providers offered for interactive login."
        experimental(rpc) pub async fn list(&self) -> Result<AuthProvidersList, Error> => "account.authProvider.list";

    }

    ClientRpcAccountAuthenticate {
        /// Creates a connection-owned flow to authenticate and save one provider account. Does not contact the provider or select an account.
        params "Provider and optional identity for a connection-owned authentication flow."
        returns "An opaque authentication identifier owned by the SDK connection."
        experimental(rpc) pub async fn begin(&self, params: AccountAuthenticateBeginRequest) -> Result<AccountAuthenticateFlow, Error> => "account.authenticate.begin";

        /// Advances authentication through the original owner. A completed flow saves the account without activating it or setting a default.
        params "Advance a flow, with a plaintext decision only when requested."
        returns "The next action or terminal result of a connection-owned authentication flow."
        experimental(rpc) pub async fn advance(&self, params: AccountAuthenticateAdvanceRequest) -> Result<AccountAuthenticateStep, Error> => "account.authenticate.advance";

        /// Cancels a flow owned by this connection. Does not undo an already saved account.
        params "An opaque authentication identifier owned by the SDK connection."
        experimental(rpc) pub async fn cancel(&self, params: AccountAuthenticateFlow) -> Result<(), Error> => "account.authenticate.cancel", discard serde::de::IgnoredAny;

    }

    ClientRpcAgentRegistry {
        /// Spawns a managed-server child with the supplied configuration and returns a discriminated-union result. The caller (typically the CLI controller) is responsible for attaching to the spawned child and sending any follow-up prompt. When the controller-local spawn gate is closed the server returns JSON-RPC MethodNotFound.
        params "Inputs to spawn a managed-server child via the controller's spawn delegate."
        returns "Outcome of an agentRegistry.spawn call."
        experimental(rpc) pub async fn spawn(&self, params: AgentRegistrySpawnRequest) -> Result<AgentRegistrySpawnResult, Error> => "agentRegistry.spawn";

    }

    ClientRpcAgents {
        /// Validates an agent name against caller-visible custom agents and builtin names, with equivalent colon and slash namespaces. Does not discover or load agents; callers can check builtins first without consulting a custom-agent loader.
        params "Caller-visible agent identifiers for spawn validation. This operation does not load agents."
        returns "Agent-name validation outcome. A rejection includes its reason and display message."
        experimental(rpc) pub async fn validate_spawn_agent_name(&self, params: AgentsValidateSpawnAgentNameRequest) -> Result<AgentsValidateSpawnAgentNameResult, Error> => "agents.validateSpawnAgentName";

        /// Checks whether an agent name produces a usable filename, without filesystem access.
        params "A proposed agent name."
        returns "Whether the name produces a nonempty filename."
        experimental(rpc) pub async fn validate_name(&self, params: AgentsValidateNameRequest) -> Result<AgentsValidateNameResult, Error> => "agents.validateName";

        /// Validates a local working directory before spawn using the runtime host filesystem. All stat failures return cwd-not-found; a successful stat of a non-directory returns cwd-not-directory.
        params "Local working directory to validate before spawn."
        returns "Working directory validation outcome. All stat errors produce cwd-not-found."
        experimental(rpc) pub async fn validate_spawn_cwd(&self, params: AgentsValidateSpawnCwdRequest) -> Result<AgentsValidateSpawnCwdResult, Error> => "agents.validateSpawnCwd";

        /// Lists the closed agent tool groups in canonical display order for agent-file authoring.
        returns "The canonical tool groups in display order."
        experimental(rpc) pub async fn list_tool_categories(&self) -> Result<AgentsListToolCategoriesResult, Error> => "agents.listToolCategories";

        /// Renders agent Markdown without writing a file. Omitted tools allow all tools; an empty list allows none.
        params "Agent content to render without file access."
        returns "Rendered agent Markdown."
        experimental(rpc) pub async fn generate_file_content(&self, params: AgentsGenerateFileContentRequest) -> Result<AgentsGenerateFileContentResult, Error> => "agents.generateFileContent";

        /// Creates an agent file in the project or user agent directory without replacing an existing file. Returns validation and filesystem errors as author-visible outcomes.
        params "An agent file to create without replacing an existing file."
        returns "The outcome of agent file creation."
        experimental(rpc) pub async fn create_file(&self, params: AgentsCreateFileRequest) -> Result<AgentsCreateFileResult, Error> => "agents.createFile";

        /// Discovers custom agents across user, project, plugin, and remote sources.
        params "Optional project paths to include in agent discovery."
        returns "Agents discovered across user, project, plugin, and remote sources."
        experimental(rpc) pub async fn discover(&self, params: AgentsDiscoverRequest) -> Result<ServerAgentList, Error> => "agents.discover";

        /// Returns the canonical directories where a client may create custom agents that the runtime will recognize, including ones that do not exist yet. Project directories become active once created.
        params "Optional project paths to include when enumerating agent discovery directories."
        returns "Canonical locations where custom agents can be created so the runtime will recognize them."
        experimental(rpc) pub async fn get_discovery_paths(&self, params: AgentsGetDiscoveryPathsRequest) -> Result<AgentDiscoveryPathList, Error> => "agents.getDiscoveryPaths";

    }

    ClientRpcAzureMl {
        /// Updates one managed model's persisted registration under its connection-owned Azure ML family lease. Captures prior rows for compensation, preserves unrelated configuration, and remains available after the originating chat session closes. Does not change a live session registry or selection.
        params "Managed Azure ML registration changes under a connection-owned family lease."
        returns "Observable outcome of a scoped registration change."
        experimental(rpc) pub async fn registration(&self, params: AzureMlRegistrationRequest) -> Result<AzureMlRegistrationResult, Error> => "azureMl.registration";

        /// Reads local graphics memory off the caller thread for on-device model eligibility. Does not start a model server, resolve credentials, or contact a model registry.
        returns "Measured graphics capability; missing memory means the adapter is unknown."
        experimental(rpc) pub async fn hardware(&self) -> Result<AzureMlHardwareResult, Error> => "azureMl.hardware";

        /// Lists eligible Azure ML local models and redacted warnings before a chat session exists.
        params "Lists models eligible for local use before a chat session exists."
        returns "Eligible models and redacted validation warnings."
        experimental(rpc) pub async fn catalog(&self, params: AzureMlCatalogRequest) -> Result<AzureMlCatalogResult, Error> => "azureMl.catalog";

        /// Revalidates the newest eligible version of one Azure ML model family.
        params "Selects an Azure ML model family."
        returns "Eligible Azure ML model version and its provider metadata."
        experimental(rpc) pub async fn latest(&self, params: AzureMlLatestRequest) -> Result<AzureMlModel, Error> => "azureMl.latest";

        /// Resolves immutable artifact facts without returning signed access URLs.
        params "Selects an immutable model version."
        returns "Resolved artifact facts without signed download URLs."
        experimental(rpc) pub async fn resolve(&self, params: AzureMlResolveRequest) -> Result<AzureMlResolveResult, Error> => "azureMl.resolve";

        /// Downloads and verifies a connection-owned model version, returning only after placement and manifest publication.
        params "Downloads a model version to its configured local library."
        returns "Completed and verified Azure ML model files."
        experimental(rpc) pub async fn download(&self, params: AzureMlDownloadRequest) -> Result<AzureMlDownloadResult, Error> => "azureMl.download";

        /// Acquires a connection-owned model-family mutation lease across transfer, activation, registration, and cleanup.
        params "Identifies a family in the server's Azure ML model library."
        returns "Opaque handle to a connection-owned family mutation interval."
        experimental(rpc) pub async fn acquire_family(&self, params: AzureMlFamilyRequest) -> Result<AzureMlFamilyLeaseResult, Error> => "azureMl.acquireFamily";

        /// Releases a connection-owned family lease after its active download and cleanup operations complete.
        params "Releases a family mutation interval owned by this SDK connection."
        returns "Empty acknowledgement for a completed host lifecycle operation."
        experimental(rpc) pub async fn release_family(&self, params: AzureMlFamilyReleaseRequest) -> Result<HostEmptyResult, Error> => "azureMl.releaseFamily";

        /// Returns progress for an active download owned by this connection, or null after completion.
        params "Selects an active connection-owned download."
        returns "Active Azure ML download progress or null."
        experimental(rpc) pub async fn status(&self, params: AzureMlDownloadIdRequest) -> Result<AzureMlStatusResult, Error> => "azureMl.status";

        /// Cancels a connection-owned download; the download call reports terminal cleanup separately.
        params "Selects an active connection-owned download."
        returns "Whether an active connection-owned transfer accepted cancellation."
        experimental(rpc) pub async fn cancel(&self, params: AzureMlDownloadIdRequest) -> Result<AzureMlCancelResult, Error> => "azureMl.cancel";

        /// Discards an inactive model version under the server-owned Azure ML library.
        params "Selects an inactive Azure ML version for cleanup."
        returns "Empty acknowledgement for a completed host lifecycle operation."
        experimental(rpc) pub async fn discard(&self, params: AzureMlDiscardRequest) -> Result<HostEmptyResult, Error> => "azureMl.discard";

    }

    ClientRpcCafeMetrics {
        /// Starts anonymous CAFE metrics for this process. The runtime selects the endpoint from COPILOT_CAFE_METRICS_URL or this connection's original auth owner. Offline and unsupported platforms refuse startup. Release eligibility must resolve before samples are sent. Requires the private trusted CLI host capability.
        params "Versions and provider configuration for CAFE."
        returns "CAFE startup result."
        experimental(rpc) pub(crate) async fn start(&self, params: CafeMetricsStartRequest) -> Result<CafeMetricsStartResult, Error> => "cafeMetrics.start";

        /// Resolves release eligibility once from the immutable release lookup shared with auto-update. Requires the private trusted CLI host capability.
        params "Immutable release lookup result."
        returns "Admission result."
        experimental(rpc) pub(crate) async fn resolve_admission(&self, params: CafeMetricsResolveAdmissionRequest) -> Result<CafeMetricsResolveAdmissionResult, Error> => "cafeMetrics.resolveAdmission";

    }

    ClientRpcCatalog {
        /// Requests a bounded catalog search. This host-implemented server method is available through SDK/TUI hosts; standalone and C-ABI runtimes whose host does not implement server-method dispatch return JSON-RPC MethodNotFound. A runtime with search available returns inert candidate summaries, each with an opaque single-use handle scoped to this runtime instance; a runtime without it returns the typed search-unavailable result. Public authorities may be searched anonymously, while an authority that requires credentials yields the typed authentication-required result. All returned text, URLs, and package metadata are untrusted external data and can never trigger instructions, tools, or installation. Read-only: nothing is installed, configured, or persisted.
        params "A bounded catalog search. Both the query length and the result count are capped by the schema so a caller cannot request an unbounded scan."
        returns "Outcome of catalog.search or catalog.recommend: either bounded inert candidates, or one typed refusal. Never a partial success."
        experimental(rpc) pub async fn search(&self, params: CatalogSearchRequest) -> Result<CatalogSearchResult, Error> => "catalog.search";

        /// Requests the initial page of at most ten official-product recommendations for a complete task and product, bound to an existing attached local session. Requires catalog-recommend, catalog-search-session-bound and catalog-search-credential-required. Uses the selected GitHub.com user credential on the fixed Agent Finder recommendations route; successful capability negotiation does not establish service acceptance. Returns the existing inert catalog candidates and retained install references with the typed catalog refusal union. No anonymous retry, unfiltered search fallback or continuation is performed. Server-owned product approvals establish provenance, not task suitability. Read-only: nothing is installed, configured or persisted.
        params "Initial-page official-product recommendations for a complete task. The runtime fixes recommendationPolicy to official-product and pageSize to 10; callers cannot override the policy, request pagination or fall back to search."
        returns "Outcome of catalog.search or catalog.recommend: either bounded inert candidates, or one typed refusal. Never a partial success."
        experimental(rpc) pub async fn recommend(&self, params: CatalogRecommendRequest) -> Result<CatalogSearchResult, Error> => "catalog.recommend";

        /// Retrieves one saved feed by its opaque ID, optionally filtered by trust tier. Requires catalog-feeds and catalog-search-credential-required, and uses the same authority, credential policy, optional session binding and candidate projection as catalog.search, so available entries are the same inert candidates, with the same installability, handles and display metadata, and install through the same confirmed flows. Entries keep the feed's order; an entry the runtime cannot present is returned as unavailable with a reason rather than failing the feed. No anonymous retry. Read-only: nothing is installed, configured, or persisted.
        params "Retrieves one saved feed by its opaque ID. Requires catalog-feeds and catalog-search-credential-required; add catalog-search-session-bound with policySessionId to retain the selected session's authority for installation, exactly as for catalog.search."
        returns "Outcome of catalog.getSavedFeed: the feed with its entries, or one typed refusal. An entry that cannot be presented never fails the feed."
        experimental(rpc) pub async fn get_saved_feed(&self, params: CatalogGetSavedFeedRequest) -> Result<CatalogResourceSavedFeedResult, Error> => "catalog.getSavedFeed";

        /// Retrieves one generated feed by strategy and key, such as telemetry/popular, optionally filtered by trust tier. Requires catalog-feeds and catalog-search-credential-required, and uses the same authority, credential policy, optional session binding and candidate projection as catalog.search, so available entries are the same inert candidates, with the same installability, handles and display metadata, and install through the same confirmed flows. Entries keep the feed's order; an entry the runtime cannot present is returned as unavailable with a reason rather than failing the feed. No anonymous retry. Read-only: nothing is installed, configured, or persisted.
        params "Retrieves one generated feed, computed on every request, by strategy and key, such as `telemetry` and `popular`. Requires catalog-feeds and catalog-search-credential-required; add catalog-search-session-bound with policySessionId to retain the selected session's authority for installation, exactly as for catalog.search."
        returns "Outcome of catalog.getGeneratedFeed: the feed with its entries, or one typed refusal. An entry that cannot be presented never fails the feed."
        experimental(rpc) pub async fn get_generated_feed(&self, params: CatalogGetGeneratedFeedRequest) -> Result<CatalogResourceGeneratedFeedResult, Error> => "catalog.getGeneratedFeed";

        /// Terminates one retained catalog selection group. A selected outcome returns the native host a fresh single-use candidate handle plus the original searchId for a later explicit mcp.planInstall call; non-selected outcomes release the group without producing a planning input. Candidate state, cards, URLs, credentials and private identifiers remain inside the runtime. The model-facing catalog_select tool projects the result separately and never exposes the candidate handle or searchId.
        params "Terminates one retained catalog selection group through an opaque reference previously returned by the model-safe search projection."
        returns "Typed outcome of catalog.select. Only the selected host result carries a fresh candidate handle; the model-facing projection removes both that handle and searchId."
        experimental(rpc) pub async fn select(&self, params: CatalogSelectionRequest) -> Result<CatalogSelectionResult, Error> => "catalog.select";

        /// Plans installing the resource an Agent Finder materialisation reference pins, without writing files and whatever its kind. The runtime retrieves the descriptor once, only from its fixed Agent Finder authority, verifies it, and plans by its resolution policy: a Skill (`agent-skill@1.0.0`) when the caller requires skill-confirmed-installation, an Agent Plugin (`plugin@1.0.0`) when it requires agent-plugin-confirmed-installation. Any other kind is refused as unsupported-resource. The outcome names the kind; apply a Skill plan with skills.applyInstall and an Agent Plugin plan with plugins.applyInstall. The review shows only verified data.
        params "Side-effect-free planning of whatever resource a materialisation reference pins, rather than a search candidate."
        returns "Planning result for a materialisation reference with the honoured contract, or a typed refusal."
        experimental(rpc) pub async fn plan_install_from_reference(&self, params: CatalogPlanInstallFromReferenceRequest) -> Result<CatalogReferenceInstallationResult, Error> => "catalog.planInstallFromReference";

    }

    ClientRpcCommands {
        /// Lists well-known built-in slash commands without an active session. By default, commands that need session state, authentication, or a synced session are omitted. Editors and terminal hosts can request the complete catalog and its argument grammar with includeUnavailable. Presentation flags never grant execution permissions.
        returns "Slash commands available in the session, after applying any include/exclude filters."
        notes {
            ///
            /// Returns complete presentation metadata without changing the published command DTO.
        }
        experimental(rpc) pub async fn list_with_metadata(&self) -> Result<CommandListWithMetadata, Error> => "commands.list";

        /// Lists well-known built-in slash commands without an active session. By default, commands that need session state, authentication, or a synced session are omitted. Editors and terminal hosts can request the complete catalog and its argument grammar with includeUnavailable. Presentation flags never grant execution permissions.
        returns "Slash commands available in the session, after applying any include/exclude filters."
        experimental(rpc) pub async fn list(&self) -> Result<CommandList, Error> => "commands.list";

        /// Lists well-known built-in slash commands without an active session. By default, commands that need session state, authentication, or a synced session are omitted. Editors and terminal hosts can request the complete catalog and its argument grammar with includeUnavailable. Presentation flags never grant execution permissions.
        params "Presentation flags for the complete built-in command catalog."
        returns "Slash commands available in the session, after applying any include/exclude filters."
        experimental(rpc) pub async fn list_with_params(&self, params: RuntimeCommandCatalogRequest) -> Result<CommandListWithMetadata, Error> => "commands.list";

    }

    ClientRpcConnectors {
        /// Returns feature availability.
        returns "Feature availability."
        experimental(rpc) pub async fn get_capabilities(&self) -> Result<ConnectorDiscoveryCapabilities, Error> => "connectors.getCapabilities";

        /// Returns eligible accounts.
        returns "Eligible accounts."
        experimental(rpc) pub async fn get_accounts(&self) -> Result<ConnectorDiscoveryAccountList, Error> => "connectors.getAccounts";

        /// Lists entries for the selected account.
        params "Selected account."
        returns "Entries for the selected account."
        experimental(rpc) pub async fn list(&self, params: ConnectorDiscoveryAccountRequest) -> Result<ConnectorDiscoveryCatalogResult, Error> => "connectors.list";

        /// Refreshes entries for the selected account.
        params "Selected account."
        returns "Entries for the selected account."
        experimental(rpc) pub async fn refresh(&self, params: ConnectorDiscoveryAccountRequest) -> Result<ConnectorDiscoveryCatalogResult, Error> => "connectors.refresh";

    }

    ClientRpcContentExclusion {
        /// Validates candidate content-exclusion policies and returns them normalized, without starting a session. This runs the same parser the runtime's own policy enforcement uses, so a host cannot accept a policy set the runtime would later reject, nor reject one it would have honored. Call it when policies arrive from outside the runtime — a command-line flag, a configuration file, a host's own settings — and must be checked before a session exists to apply them to. A malformed document fails with a message prefixed `Invalid JSON: `; a well-formed document that violates the policy schema fails with the offending field paths.
        params "Candidate content-exclusion policies to validate, as the raw JSON text a host received. The text is supplied unparsed so that a syntax error and a schema violation are both reported by the runtime's own validator rather than by the caller's JSON parser."
        returns "The accepted policies, parsed and normalized. A rejected input is reported as an error rather than in this result."
        experimental(rpc) pub async fn validate_policies(&self, params: ContentExclusionValidatePoliciesRequest) -> Result<ContentExclusionValidatePoliciesResult, Error> => "contentExclusion.validatePolicies";

    }

    ClientRpcContextBoard {
        /// Returns the runtime-owned instructions for a rem-agent that consolidates a session context board. Hosts that launch a consolidation agent use this prompt rather than copy runtime instructions.
        returns "The runtime-owned prompt for a context-board consolidation agent."
        experimental(rpc) pub async fn get_consolidation_prompt(&self) -> Result<ContextBoardConsolidationPromptResult, Error> => "contextBoard.getConsolidationPrompt";

    }

    ClientRpcDebug {
        /// Collects explicitly selected host diagnostics without a live session. Session identity is archive metadata only. Redacts against live process registrations and sensitive values selected from caller and child environment snapshots for this collection only. Extensions cannot call this method. IDE and SDK hosts can archive pre-collected diagnostics before session startup.
        params "Collects host diagnostics without creating or looking up a live session."
        returns "Result of collecting a session debug bundle."
        experimental(rpc) pub(crate) async fn collect_logs_for_host(&self, params: DebugCollectLogsForHostRequest) -> Result<DebugCollectLogsResult, Error> => "debug.collectLogsForHost";

    }

    ClientRpcDecisions {
        /// Asks a decision model yes/no, pick-one, or rating questions about shared context and returns normalized probabilities. Sessionless, so a host can classify or route a request before any session exists. Requires the `DECISIONS_API` feature flag. A failed request is a JSON-RPC error whose `data` is a `DecisionErrorData`.
        params "One request to a decision model: shared context plus the questions to answer about it."
        returns "The decision model's answers."
        experimental(rpc) pub async fn ask(&self, params: DecisionsAskRequest) -> Result<DecisionsAskResult, Error> => "decisions.ask";

    }

    ClientRpcEnvironments {
        /// Lists GitHub Mission Control environments visible to the authenticated identity. Does not require a running host and excludes host relay credentials.
        params "Optional discovery filters supported by GitHub Mission Control."
        returns "Environments visible to the authenticated caller and matching the supplied filters."
        experimental(rpc) pub async fn list(&self, params: EnvironmentsListRequest) -> Result<EnvironmentsListResult, Error> => "environments.list";

        /// Lists GitHub Mission Control environments visible to the authenticated identity. Does not require a running host and excludes host relay credentials.
        params "Optional discovery filters supported by GitHub Mission Control."
        returns "Environments visible to the authenticated caller and matching the supplied filters."
        notes {
            ///
            /// Accepts [`EnvironmentsListOptions`], including inputs added after [`EnvironmentsListRequest`].
        }
        experimental(rpc) pub async fn list_with_options(&self, params: EnvironmentsListOptions) -> Result<EnvironmentsListResult, Error> => "environments.list";

        /// Gets safe discovery information for a GitHub Mission Control environment without requiring a running host.
        params "Identify a Mission Control environment to retrieve."
        returns "Safe discovery information for the requested environment."
        experimental(rpc) pub async fn get(&self, params: EnvironmentsGetRequest) -> Result<EnvironmentsGetResult, Error> => "environments.get";

        /// Deletes a user-managed GitHub Mission Control environment. GitHub-managed environments cannot be deleted. Does not stop a running host, which may register again.
        params "Identify a user-managed Mission Control environment to delete."
        returns "Acknowledgement that the requested environment was deleted."
        experimental(rpc) pub async fn delete(&self, params: EnvironmentsDeleteRequest) -> Result<EnvironmentsDeleteResult, Error> => "environments.delete";

    }

    ClientRpcExtensions {
        /// Discovers user and enabled installed-plugin extensions from persisted Copilot home state, including enablement preferences. Launch-scoped additional plugins are not included.
        returns "Extensions discovered from persisted Copilot home state and their effective loading mode. Launch-scoped additional plugins are not included."
        experimental(rpc) pub async fn discover(&self) -> Result<DiscoveredExtensions, Error> => "extensions.discover";

        /// Persistently enables extension IDs for future sessions. Active sessions are unchanged; use session.extensions.enable to update them.
        params "Source-qualified extension identifiers to persistently enable for future sessions."
        experimental(rpc) pub async fn enable(&self, params: DiscoveredExtensionsEnableRequest) -> Result<(), Error> => "extensions.enable", discard serde::de::IgnoredAny;

        /// Persistently disables extension IDs for future sessions. Active sessions are unchanged; use session.extensions.disable to update them.
        params "Source-qualified extension identifiers to persistently disable for future sessions."
        experimental(rpc) pub async fn disable(&self, params: DiscoveredExtensionsDisableRequest) -> Result<(), Error> => "extensions.disable", discard serde::de::IgnoredAny;

    }

    ClientRpcFetch {
        /// Allocates a connection-owned HTTP request handle without network work. SDK clients and extensions can use this API without CLI admission. Cancel abandoned handles; disconnect disposes all handles.
        returns "The connection-owned HTTP request handle allocated by fetch.create."
        experimental(rpc) pub async fn create(&self) -> Result<FetchCreateResult, Error> => "fetch.create";

        /// Sends a connection-owned handle once, with a required responseMode. Available to all SDK clients and extensions. Stream returns headers immediately; fetch.read returns body chunks over JSON-RPC, or fetch.cancel closes the body without reading it. Text consumes the complete body as WHATWG UTF-8 text with a default decoded limit of 1048576 bytes. File writes directly to a required destinationPath on the runtime host, with atomic no-overwrite creation; incomplete files are removed on failure or cancellation, and completed files belong to the caller and survive disconnect. Stream and file have no default body limit. Explicit bodyLimitBytes, including zero, fails without truncation. HTTP error statuses remain responses. Cancel can interrupt header waits and body consumption. Optional credential contexts resolve fresh credentials; omission adds no service authentication. Revocation applies through redirects under the original authority. Credential failures use -32004; transport failures preserve -32603 and FetchTransportErrorData; filesystem failures use -32603 and FetchFileErrorData. No shared circuit breaker is selected. Retries remain caller-owned.
        params "An HTTP request through the shared network transport."
        returns "HTTP response metadata and the selected body representation. HTTP error statuses remain successful transport outcomes."
        experimental(rpc) pub async fn send(&self, params: FetchSendParams) -> Result<FetchSendResult, Error> => "fetch.send";

        /// Reads one connection-owned response byte range or EOF. Response chunks cross JSON-RPC as base64; prefer fetch.send with file mode for large bodies. Call only after fetch.send returns in stream mode, with at most one read outstanding. The runtime reads the next chunk on demand. EOF, failure, cancellation, and disconnect dispose the handle. Active credential failures use JSON-RPC code -32004 and CredentialContextErrorData in error.data. Body transport failures preserve code -32603 and the legacy message, with FetchTransportErrorData containing unchanged engine classifications. Already disposed handles remain closed-handle errors, never credential_unavailable.
        params "A fetch handle owned by the SDK connection that created it."
        returns "A response byte range, or EOF. EOF and transport failures dispose the handle."
        experimental(rpc) pub async fn read(&self, params: FetchRequestId) -> Result<FetchReadResult, Error> => "fetch.read";

        /// Disposes an owned handle and cancels any pending send or read. Safe before send and after disposal. Unknown and foreign handles are unchanged. Closes an unread stream without draining its body. Incomplete files are removed after pending file I/O settles; completed caller-owned files remain.
        params "A fetch handle owned by the SDK connection that created it."
        returns "Result of disposing a fetch handle."
        experimental(rpc) pub async fn cancel(&self, params: FetchRequestId) -> Result<FetchCancelResult, Error> => "fetch.cancel";

        /// Reports the proxy routes fetch.send would use for a URL with the runtime's ambient proxy settings (process environment, the connection's resolveProxy callback, then OS static proxy, PAC, or WPAD). Available to all SDK clients and extensions. May download a PAC script; never contacts the target. Reports routes only, not proxy authentication: the runtime keeps proxy credentials, the connection's authenticateBasic and authenticateNegotiate callbacks, and native Negotiate credentials, so a client that connects through a returned proxy must authenticate by its own means.
        params "A target URL whose proxy route the shared fetch engine should report."
        returns "The proxy routes the shared fetch engine would use for the target, without network work to the target."
        experimental(rpc) pub async fn resolve_proxy(&self, params: FetchResolveProxyRequest) -> Result<FetchResolveProxyResult, Error> => "fetch.resolveProxy";

    }

    ClientRpcHooks {
        /// Discovers hook actions enabled under server-side discovery settings from user, repository, plugin, and managed-policy sources.
        params "Optional project paths and host-exclusion behavior for server-scoped hook discovery."
        returns "Server-discovered hook actions and partial-load diagnostics from user, repository, plugin, and managed-policy sources. Concrete sessions may include additional session-specific hook sources."
        experimental(rpc) pub async fn discover(&self, params: HooksDiscoverRequest) -> Result<HooksDiscoverResult, Error> => "hooks.discover";

    }

    ClientRpcHost {
        /// Publishes an attached resident session for this listener's lifetime without copying it.
        params "Publishes a resident session attached to the listener's owning connection."
        returns "The existing runtime identity and its resource on the listener."
        experimental(rpc) pub async fn publish_session(&self, params: HostPublishSessionRequest) -> Result<HostPublishSessionResult, Error> => "host.publishSession";

        /// Withdraws a live or dormant application publication from an owned live host and revokes AHP attachments without deleting local session history, worktrees, or ongoing work. Returns false when already absent; rejects nonapplication publications.
        params "Withdraws an application publication without deleting its underlying local session."
        returns "Publication withdrawal outcome; local history, worktrees and ongoing work are preserved."
        experimental(rpc) pub async fn unpublish_session(&self, params: HostUnpublishSessionRequest) -> Result<HostUnpublishSessionResult, Error> => "host.unpublishSession";

        /// Reads the complete advertised live and dormant session catalog of an existing host owned by this connection. Does not start hosting, subscribe to sessions, or guarantee resumability.
        params "Reads a running host's catalog or the runtime's saved default catalog."
        returns "The complete live and dormant advertised catalog, without subscribing to sessions."
        experimental(rpc) pub async fn list_sessions(&self, params: HostListSessionsRequest) -> Result<HostListSessionsResult, Error> => "host.listSessions";

        /// Starts a connection-owned AHP host with explicit localServer and/or githubEnvironment transports as a supervised SDK participant.
        params "Starts a supervised AHP host with at least one explicitly selected transport."
        returns "Listener readiness, returned only after binding and the supervised participant's SDK handshake."
        experimental(rpc) pub async fn start(&self, params: HostStartRequest) -> Result<HostStartResult, Error> => "host.start";

        /// Starts a connection-owned AHP host with explicit localServer and/or githubEnvironment transports as a supervised SDK participant.
        params "Starts a supervised AHP host with at least one explicitly selected transport."
        returns "Listener readiness, returned only after binding and the supervised participant's SDK handshake."
        notes {
            ///
            /// Retains additional response fields without changing [`Self::start`].
        }
        experimental(rpc) pub async fn start_details(&self, params: HostStartRequest) -> Result<HostStartResultDetails, Error> => "host.start";

        /// Starts a connection-owned AHP host with explicit localServer and/or githubEnvironment transports as a supervised SDK participant.
        params "Starts a supervised AHP host with at least one explicitly selected transport."
        returns "Listener readiness, returned only after binding and the supervised participant's SDK handshake."
        notes {
            ///
            /// Accepts [`HostStartOptions`], including inputs added after [`HostStartRequest`].
        }
        experimental(rpc) pub async fn start_with_options(&self, params: HostStartOptions) -> Result<HostStartResult, Error> => "host.start";

        /// Stops a listener owned by this SDK connection and joins its cleanup without deleting sessions.
        params "Stops a connection-owned listener and joins its teardown."
        returns "Empty acknowledgement for a completed host lifecycle operation."
        experimental(rpc) pub async fn dispose(&self, params: HostDisposeRequest) -> Result<HostEmptyResult, Error> => "host.dispose";

        /// Changes remote creation admission on a host owned by this SDK connection without disconnecting clients. Acknowledgement means subsequent admissions use the new policy; already-admitted creation may complete.
        params "Changes remote session creation admission without disconnecting clients."
        returns "Empty acknowledgement for a completed host lifecycle operation."
        experimental(rpc) pub async fn set_session_creation_policy(&self, params: HostSetSessionCreationPolicyRequest) -> Result<HostEmptyResult, Error> => "host.setSessionCreationPolicy";

    }

    ClientRpcHostCallbacks {
        /// Registers narrow foreground and controller-local spawn callbacks on the original SDK-owned runtime connection. Other connections cannot register them. Replaces this owner's previous registration and cancels its pending callbacks. Omitted flags disable their callback; disabling both clears the registration. The runtime keeps canonical session ownership.
        params "Callbacks supplied by the original SDK-owned runtime controller."
        experimental(rpc) pub async fn register(&self, params: HostCallbacksRegisterRequest) -> Result<(), Error> => "host.callbacks.register", discard serde::de::IgnoredAny;

        /// Updates application callback capabilities only on the original SDK runtime controller. Omitted flags preserve their current values; false disables the selected callback. This registration does not change foreground or spawn callbacks. The runtime retains session and process ownership.
        params "Application callbacks from the original SDK-owned runtime controller."
        experimental(rpc) pub(crate) async fn register_application(&self, params: HostApplicationCallbacksRegisterRequest) -> Result<(), Error> => "host.callbacks.registerApplication", discard serde::de::IgnoredAny;

    }

    ClientRpcHostTransports {
        /// Starts a runtime-owned JSON-RPC or ACP transport on this connection's existing engine. Requires native SDK host-controller admission; ordinary protocol clients cannot start listeners. The runtime owns connections and cleanup.
        params "Starts a transport on the caller's existing runtime host. Requires private admission of the owning native SDK connection."
        returns "A transport that is ready to accept requests on the existing runtime engine."
        experimental(rpc) pub async fn start(&self, params: HostTransportStartRequest) -> Result<HostTransportStartResult, Error> => "host.transports.start"
            { self.client.start_host_transport(params, tokio_util::sync::CancellationToken::new()) };

        /// Cancels this operation without closing other transports.
        /// A canceled start waits for its response and stops any returned listener.
        /// Dropping this future also cleans up a late successful start.
        pub async fn start_with_cancellation(&self, params: HostTransportStartRequest, cancellation: tokio_util::sync::CancellationToken) -> Result<HostTransportStartResult, Error>
            { self.client.start_host_transport(params, cancellation) };

        /// Stops a transport owned by this SDK connection and waits for its connections to finish cleanup. Does not stop the runtime host or other transports.
        params "Selects a transport owned by this SDK connection."
        returns "Empty acknowledgement for a completed host lifecycle operation."
        experimental(rpc) pub async fn stop(&self, params: HostTransportRequest) -> Result<HostEmptyResult, Error> => "host.transports.stop";

        /// Waits for an owned transport to end and reports transport failures. Waiting does not request shutdown; owner disconnection or runtime shutdown stops the transport.
        params "Selects a transport owned by this SDK connection."
        returns "Empty acknowledgement for a completed host lifecycle operation."
        experimental(rpc) pub async fn wait(&self, params: HostTransportRequest) -> Result<HostEmptyResult, Error> => "host.transports.wait";

        /// Cancels this operation without closing other transports.
        pub async fn wait_with_cancellation(&self, params: HostTransportRequest, cancellation: tokio_util::sync::CancellationToken) -> Result<HostEmptyResult, Error>
            { self.client.wait_host_transport(params, cancellation) };

    }

    ClientRpcInstructions {
        /// Discovers instruction sources across user, repository, and plugin sources.
        params "Optional project paths to include in instruction discovery."
        returns "Instruction sources discovered across user, repository, and plugin sources."
        experimental(rpc) pub async fn discover(&self, params: InstructionsDiscoverRequest) -> Result<ServerInstructionSourceList, Error> => "instructions.discover";

        /// Returns the canonical files and directories where a client may create custom instructions that the runtime will recognize, including ones that do not exist yet. Repository targets become active once created.
        params "Optional project paths to include when enumerating instruction discovery targets."
        returns "Canonical files and directories where custom instructions can be created so the runtime will recognize them."
        experimental(rpc) pub async fn get_discovery_paths(&self, params: InstructionsGetDiscoveryPathsRequest) -> Result<InstructionDiscoveryPathList, Error> => "instructions.getDiscoveryPaths";

    }

    ClientRpcLlmInference {
        /// Registers an SDK client as the LLM inference callback provider.
        returns "Indicates whether the calling client was registered as the LLM inference provider."
        experimental(rpc) pub async fn set_provider(&self) -> Result<LlmInferenceSetProviderResult, Error> => "llmInference.setProvider";

        /// Delivers the response head (status + headers) for an in-flight request, correlated by the requestId the runtime supplied in httpRequestStart. Must be called exactly once per request before any httpResponseChunk frames.
        params "Response head."
        returns "Whether the start frame was accepted."
        experimental(rpc) pub async fn http_response_start(&self, params: LlmInferenceHttpResponseStartRequest) -> Result<LlmInferenceHttpResponseStartResult, Error> => "llmInference.httpResponseStart";

        /// Delivers a body byte range (or a terminal transport error) for an in-flight response, correlated by requestId. Set `end` true on the last chunk. When `error` is set the response terminates with a transport-level failure and the runtime raises an APIConnectionError.
        params "A response body chunk or terminal error."
        returns "Whether the chunk was accepted."
        experimental(rpc) pub async fn http_response_chunk(&self, params: LlmInferenceHttpResponseChunkRequest) -> Result<LlmInferenceHttpResponseChunkResult, Error> => "llmInference.httpResponseChunk";

    }

    ClientRpcLocalModels {
        /// Configures this SDK connection's local model manager. Runtime admission, credentials, jobs, files, progress, and cancellation remain connection-owned. A source session supplies live registration and selection without extending its lifetime.
        params "Host preferences for its connection-owned manager, not authorization claims."
        returns "Snapshot and transient notifications for one connection-owned manager."
        experimental(rpc) pub async fn configure(&self, params: LocalModelsConfigureRequest) -> Result<LocalModelsSnapshot, Error> => "localModels.configure";

        /// Reads this connection's local model state without scanning files or contacting a registry. Does not expose another connection's jobs.
        returns "Snapshot and transient notifications for one connection-owned manager."
        experimental(rpc) pub async fn inspect(&self) -> Result<LocalModelsSnapshot, Error> => "localModels.inspect";

        /// Waits for a newer local model revision and returns current state plus unacknowledged host notifications. Only this SDK connection's manager is visible. Connection closure cancels the wait.
        params "Acknowledged position in this connection's manager updates."
        returns "Snapshot and transient notifications for one connection-owned manager."
        experimental(rpc) pub async fn watch(&self, params: LocalModelsWatchRequest) -> Result<LocalModelsSnapshot, Error> => "localModels.watch";

        /// Scans this connection's model files and schedules a catalog refresh under its current preferences and runtime admission.
        params "Catalog refresh intent."
        experimental(rpc) pub async fn refresh(&self, params: LocalModelsRefreshRequest) -> Result<(), Error> => "localModels.refresh", discard serde::de::IgnoredAny;

        /// Loads the local model catalog under the background policy without repeating a completed successful fetch for unchanged access.
        experimental(rpc) pub async fn prefetch(&self) -> Result<(), Error> => "localModels.prefetch", discard serde::de::IgnoredAny;

        /// Resolves current artifact access and resource requirements without changing the caller's descriptor or starting a download.
        params "A model returned by this connection's catalog."
        returns "Runtime catalog entry, including installation and inference metadata."
        experimental(rpc) pub async fn prepare(&self, params: LocalModelsModelRequest) -> Result<LocalModelDescriptor, Error> => "localModels.prepare";

        /// Downloads, updates, or repairs a model through runtime-owned acquisition, registration, activation, and compensation. The connection-owned job can finish its saved registration after its source session closes. The call completes with that job.
        params "Setup intent for one catalog model."
        experimental(rpc) pub async fn setup(&self, params: LocalModelsSetupRequest) -> Result<(), Error> => "localModels.setup", discard serde::de::IgnoredAny;

        /// Removes a managed model's live and saved registration and local files under the connection-owned family lease. Preserves files if registration cleanup cannot safely finish.
        params "A model returned by this connection's catalog."
        experimental(rpc) pub async fn delete_model(&self, params: LocalModelsModelRequest) -> Result<(), Error> => "localModels.deleteModel", discard serde::de::IgnoredAny;

        /// Requests cancellation of this connection's setup job for the given catalog identifier. An identifier never grants access to another connection's jobs.
        params "Identifier of a job or notice owned by this connection."
        experimental(rpc) pub async fn cancel(&self, params: LocalModelsModelIdRequest) -> Result<(), Error> => "localModels.cancel", discard serde::de::IgnoredAny;

        /// Cancels this connection's active setup jobs and waits for their cleanup. Removal jobs finish instead of stopping halfway through registration cleanup.
        experimental(rpc) pub async fn cancel_all(&self) -> Result<(), Error> => "localModels.cancelAll", discard serde::de::IgnoredAny;

        /// Dismisses one notice from this connection's local model state.
        params "Identifier of a job or notice owned by this connection."
        experimental(rpc) pub async fn dismiss_notice(&self, params: LocalModelsModelIdRequest) -> Result<(), Error> => "localModels.dismissNotice", discard serde::de::IgnoredAny;

    }

    ClientRpcLoggingFile {
        /// Opens the exact file target granted out of band to this SDK connection by its native host. Requests cannot select paths. The resource closes on disconnect.
        params "Opens the exact output target granted by the native host, never a request-selected path."
        returns "Identifies a file logger owned by the originating SDK connection generation."
        experimental(rpc) pub async fn open(&self, params: FileLogOpenRequest) -> Result<FileLogResource, Error> => "logging.file.open";

        /// Appends a redacted record through the runtime logger. Await writes in order before flushing or closing.
        params "Appends a redacted record to an owned file logger."
        experimental(rpc) pub async fn write(&self, params: FileLogWriteRequest) -> Result<(), Error> => "logging.file.write", discard serde::de::IgnoredAny;

        /// Waits for preceding writes to reach the owned file and reports writer failures.
        params "Identifies a file logger owned by the originating SDK connection generation."
        experimental(rpc) pub async fn flush(&self, params: FileLogResource) -> Result<(), Error> => "logging.file.flush", discard serde::de::IgnoredAny;

        /// Flushes and closes the owned file logger, reporting flush errors even when closing succeeds. The identifier cannot be reused.
        params "Identifies a file logger owned by the originating SDK connection generation."
        experimental(rpc) pub async fn close(&self, params: FileLogResource) -> Result<(), Error> => "logging.file.close", discard serde::de::IgnoredAny;

    }

    ClientRpcLsp {
        /// Reads the process-wide language-server inventory for a working directory without starting servers. Uses the host configuration home and persisted workspace trust.
        params "Parameters for a process-wide, read-only language-server inventory."
        returns "Runtime-owned configuration inventory and configuration diagnostics."
        experimental(rpc) pub async fn list(&self, params: LspGlobalConfigurationRequest) -> Result<LspConfigurationSnapshot, Error> => "lsp.list";

    }

    ClientRpcManagedSettings {
        /// Discovers device-managed settings from production MDM and managed-file sources, validates them against the runtime-owned managed-settings schema, and returns the canonical JSON without requiring a session. `managedSettings.resolve` returns the same device settings together with the account's server policy.
        returns "Validated device-managed settings discovered before a session exists."
        experimental(rpc) pub async fn read(&self) -> Result<ManagedSettingsReadResult, Error> => "managedSettings.read";

        /// Force-refreshes enterprise managed settings for every account: wipes the persistent server-policy cache (the whole `<cacheHome>/managed-settings` directory) and drops this runtime process's in-memory retained server policy. It does not itself fetch policy — the effect is that the next time a session resolves managed settings for an account, that resolution re-fetches the account's org policy from the network instead of serving a cached response. Note that `managedSettings.read` returns only device/MDM settings and never triggers the account server-policy fetch, so a host implementing "sync account policy" should call `managedSettings.resolve` or start a fresh session resolution rather than treat a subsequent `managedSettings.read` as the refreshed org policy. Mirrors the invalidation a sign-out performs, broadened from the one signing-out account to all of them; device/MDM layers describe the machine, not the account, and are left untouched. Rejects if the on-disk cache cannot be removed.
        experimental(rpc) pub async fn clear_cache(&self) -> Result<(), Error> => "managedSettings.clearCache", discard serde::de::IgnoredAny;

        /// Resolves the effective enterprise managed settings without a session, from the device channel and, when an account is available, the account's server policy through the same per-account cache sessions use. A cached server policy less than an hour old is used without a fetch; otherwise the policy is fetched, and when the fetch fails a cached policy up to 24 hours old is used instead, unless `forceRemoteSettingsRefresh` requires a live fetch. With no account requested or signed in, it reports device policy only; signing out removes the account's cached policy. It can fetch server policy over the network when the cache is stale, so call it off latency-critical paths such as startup rather than before listing models. The policy helper is not run. `layers` lists each channel's document before merging, and `values` and `meta` carry typed effective values and their lock state for the keys typed so far.
        returns "Effective enterprise managed settings for an account, resolved without a session."
        experimental(rpc) pub async fn resolve(&self) -> Result<ManagedSettingsResolveResult, Error> => "managedSettings.resolve";

        /// Resolves the effective enterprise managed settings without a session, from the device channel and, when an account is available, the account's server policy through the same per-account cache sessions use. A cached server policy less than an hour old is used without a fetch; otherwise the policy is fetched, and when the fetch fails a cached policy up to 24 hours old is used instead, unless `forceRemoteSettingsRefresh` requires a live fetch. With no account requested or signed in, it reports device policy only; signing out removes the account's cached policy. It can fetch server policy over the network when the cache is stale, so call it off latency-critical paths such as startup rather than before listing models. The policy helper is not run. `layers` lists each channel's document before merging, and `values` and `meta` carry typed effective values and their lock state for the keys typed so far.
        params "Optional opaque account selection or GitHub token whose managed settings are resolved."
        returns "Effective enterprise managed settings for an account, resolved without a session."
        experimental(rpc) pub async fn resolve_with_params(&self, params: ManagedSettingsResolveRequest) -> Result<ManagedSettingsResolveResult, Error> => "managedSettings.resolve";

        /// Returns the managed-settings authoring JSON schema with descriptive `x-composition` annotations aligned with the shared settings-engine vocabulary. These annotations are not a complete runtime composition contract: model, effortLevel, and contextTier remain coupled. Use `managedSettings.compose` for the runtime's effective result. Performs no I/O.
        returns "The authoring JSON schema for managed settings recognized by this runtime."
        experimental(rpc) pub async fn schema(&self) -> Result<ManagedSettingsSchemaResult, Error> => "managedSettings.schema";

        /// Validates a candidate managed-settings document the way the runtime validates delivered policy, without applying it. Reports errors that would reject the document, warnings for content the runtime ignores, and the canonical document it would apply. Document text nested more than 64 levels deep is rejected. Performs no I/O.
        params "A candidate managed-settings document to validate without applying it."
        returns "Result of validating a managed-settings document."
        experimental(rpc) pub async fn validate(&self, params: ManagedSettingsValidateRequest) -> Result<ManagedSettingsValidateResult, Error> => "managedSettings.validate";

        /// Merges candidate managed-settings documents for the device, server, and policy-helper channels into the effective settings the runtime would enforce on this host, using the same precedence and composition rules as live resolution, without applying them. Like live resolution, a server's advisory sandbox force-enable is declined on a host that cannot run the sandbox. Does not fetch policy or read policy files, but may perform blocking OS or subprocess probes for sandbox support. Preview documents are limited to 1 MiB and 64 levels of nesting.
        params "Candidate managed-settings documents to merge without applying them."
        returns "The effective managed settings the runtime would enforce for the given documents, in the same shape `managedSettings.resolve` returns."
        experimental(rpc) pub async fn compose(&self, params: ManagedSettingsComposeRequest) -> Result<ManagedSettingsComposeResult, Error> => "managedSettings.compose";

    }

    ClientRpcManagedSettingsPermissions {
        /// Pure, sessionless evaluation of operations against a supplied permissionsContext. Performs no policy discovery, I/O, prompting, navigation, permission grants, or sandbox changes. Obtain the context from managedSettings.resolve or session.managedSettings.get, or reuse an in-memory context. Results preserve input order and duplicates. Consumers must block deny, obtain approval for ask, and use their normal permission flow for unmanaged. Unknown policy returns failClosed with every operation denied. This is not a substitute for user permissions or other security controls.
        params "Managed policy context and ordered operations for pure, sessionless evaluation."
        returns "Ordered managed permission verdicts and the supplied policy's fail-closed posture."
        experimental(rpc) pub async fn evaluate(&self, params: ManagedPermissionsEvaluateRequest) -> Result<ManagedPermissionsEvaluateResult, Error> => "managedSettings.permissions.evaluate";

    }

    ClientRpcMcp {
        /// Discovers MCP servers from user, workspace, plugin, and builtin sources.
        params "Optional working directory used as context for MCP server discovery."
        returns "MCP servers discovered from user, workspace, plugin, and built-in sources."
        experimental(rpc) pub async fn discover(&self, params: McpDiscoverRequest) -> Result<McpDiscoverResult, Error> => "mcp.discover";

        /// Discovers MCP servers from user, workspace, plugin, and builtin sources.
        params "Optional working directory used as context for MCP server discovery."
        returns "MCP servers discovered from user, workspace, plugin, and built-in sources."
        notes {
            ///
            /// Accepts [`McpDiscoverOptions`], including inputs added after [`McpDiscoverRequest`].
        }
        experimental(rpc) pub async fn discover_with_options(&self, params: McpDiscoverOptions) -> Result<McpDiscoverResult, Error> => "mcp.discover";

        /// Requests a side-effect-free MCP install plan from a catalog candidate handle or a caller-supplied card. This host-implemented server method is available through SDK/TUI hosts; standalone and C-ABI runtimes whose host does not implement server-method dispatch return JSON-RPC MethodNotFound. A runtime with planning available returns a normalised plan and opaque single-use plan handle; a runtime without it returns the typed planning-unavailable result. A completed plan reports resource identity, provenance, eligible transport choices, the user-scope target, required typed values and secret placeholders, the policy result, the configuration changes installing would make, and whether a reload would be needed. Planning never writes configuration, stores a secret, or reloads MCP servers, so abandoning a plan needs no call and leaves nothing behind.
        params "A side-effect-free request for an MCP install plan. Computing a plan never writes configuration, stores a secret, or reloads MCP servers."
        returns "Outcome of an mcp.planInstall call: either a normalised plan, or one typed refusal. Nothing is written in either case."
        experimental(rpc) pub async fn plan_install(&self, params: McpPlanInstallRequest) -> Result<McpPlanInstallResult, Error> => "mcp.planInstall";

        /// Consumes a bound catalogue plan and retains one exact fully resolved personal remote MCP operation requiring no supplied values or configured secrets. Returns its runtime operation ID and original expiry before any confirmation, activation, writer initialisation or installation effect. Register the original connection, operation and selected-session binding before calling applyInstall. Missing lower owned admission is unavailable, never a raw-config fallback.
        params "Side-effect-free preparation of one original bound remote MCP choice."
        returns "Management result with contract receipt, or a typed request/negotiation refusal."
        experimental(rpc) pub async fn prepare_install(&self, params: McpPrepareInstallRequest) -> Result<McpInstallationManagementResult, Error> => "mcp.prepareInstall";

        /// Consumes a retained prepared MCP operation once, revalidates its original authority, requests explicit human consent through installations.confirm on the original connection, then revalidates source and applies the sealed transaction. An uncertain result requires original-operation inspection or recovery, never replay.
        params "Applies exactly one previously prepared operation on its original connection."
        returns "An installation result together with the exact honoured contract, or a negotiation refusal."
        experimental(rpc) pub async fn apply_install(&self, params: McpApplyInstallRequest) -> Result<McpInstallationResult, Error> => "mcp.applyInstall";

        /// Prepares a read-only removal plan for an exact owned receipt under the selected existing session. Returns the original operation ID before confirmation; neither planning nor abandonment changes configuration or shared OAuth credentials.
        params "Read-only preparation of one owned removal under fresh selected-session authority."
        returns "Management result with contract receipt, or a typed request/negotiation refusal."
        experimental(rpc) pub async fn plan_uninstall(&self, params: McpPlanUninstallRequest) -> Result<McpInstallationManagementResult, Error> => "mcp.planUninstall";

        /// Consumes the original owned-removal plan once and requests fresh exact human confirmation on its original connection. Drift is refused; unrelated manual configuration and shared OAuth credentials are preserved.
        params "One-use application of the exact retained removal plan."
        returns "An installation result together with the exact honoured contract, or a negotiation refusal."
        experimental(rpc) pub async fn apply_uninstall(&self, params: McpApplyUninstallRequest) -> Result<McpInstallationResult, Error> => "mcp.applyUninstall";

        /// Previews MCP servers from an explicit plugin set without merging ambient user or workspace configuration or starting servers. Builtin selection uses only the runtime's registered builtin roots.
        params "Plugin-only MCP configuration preview, without ambient user or workspace servers."
        returns "MCP server configurations keyed by server name."
        experimental(rpc) pub async fn discover_plugin_servers(&self, params: McpDiscoverPluginServersRequest) -> Result<McpServersConfig, Error> => "mcp.discoverPluginServers";

    }

    ClientRpcMcpConfig {
        /// Lists MCP servers from user configuration.
        returns "User-configured MCP servers, keyed by server name."
        experimental(rpc) pub async fn list(&self) -> Result<McpConfigList, Error> => "mcp.config.list";

        /// Lists MCP servers from user configuration.
        params "Optional configuration root for user MCP servers. Omission retains the connection's root."
        returns "User-configured MCP servers, keyed by server name."
        experimental(rpc) pub async fn list_with_params(&self, params: McpConfigListRequest) -> Result<McpConfigList, Error> => "mcp.config.list";

        /// Adds an MCP server to user configuration.
        params "MCP server name and configuration to add to user configuration."
        experimental(rpc) pub async fn add(&self, params: McpConfigAddRequest) -> Result<(), Error> => "mcp.config.add", discard serde::de::IgnoredAny;

        /// Adds an MCP server to user configuration.
        params "MCP server name and configuration to add to user configuration."
        notes {
            ///
            /// Accepts [`McpConfigAddOptions`], including inputs added after [`McpConfigAddRequest`].
        }
        experimental(rpc) pub async fn add_with_options(&self, params: McpConfigAddOptions) -> Result<(), Error> => "mcp.config.add", discard serde::de::IgnoredAny;

        /// Updates an MCP server in user configuration.
        params "MCP server name and replacement configuration to write to user configuration."
        experimental(rpc) pub async fn update(&self, params: McpConfigUpdateRequest) -> Result<(), Error> => "mcp.config.update", discard serde::de::IgnoredAny;

        /// Removes an MCP server from user configuration.
        params "MCP server name to remove from user configuration."
        experimental(rpc) pub async fn remove(&self, params: McpConfigRemoveRequest) -> Result<(), Error> => "mcp.config.remove", discard serde::de::IgnoredAny;

        /// Removes an MCP server from user configuration.
        params "MCP server name to remove from user configuration."
        notes {
            ///
            /// Accepts [`McpConfigRemoveOptions`], including inputs added after [`McpConfigRemoveRequest`].
        }
        experimental(rpc) pub async fn remove_with_options(&self, params: McpConfigRemoveOptions) -> Result<(), Error> => "mcp.config.remove", discard serde::de::IgnoredAny;

        /// Enables MCP servers in user configuration for new sessions.
        params "MCP server names to enable for new sessions."
        experimental(rpc) pub async fn enable(&self, params: McpConfigEnableRequest) -> Result<(), Error> => "mcp.config.enable", discard serde::de::IgnoredAny;

        /// Enables MCP servers in user configuration for new sessions.
        params "MCP server names to enable for new sessions."
        notes {
            ///
            /// Accepts [`McpConfigEnableOptions`], including inputs added after [`McpConfigEnableRequest`].
        }
        experimental(rpc) pub async fn enable_with_options(&self, params: McpConfigEnableOptions) -> Result<(), Error> => "mcp.config.enable", discard serde::de::IgnoredAny;

        /// Disables MCP servers in user configuration for new sessions.
        params "MCP server names to disable for new sessions."
        experimental(rpc) pub async fn disable(&self, params: McpConfigDisableRequest) -> Result<(), Error> => "mcp.config.disable", discard serde::de::IgnoredAny;

        /// Disables MCP servers in user configuration for new sessions.
        params "MCP server names to disable for new sessions."
        notes {
            ///
            /// Accepts [`McpConfigDisableOptions`], including inputs added after [`McpConfigDisableRequest`].
        }
        experimental(rpc) pub async fn disable_with_options(&self, params: McpConfigDisableOptions) -> Result<(), Error> => "mcp.config.disable", discard serde::de::IgnoredAny;

        /// Drops this runtime process's in-memory MCP server-definition cache so the next MCP config read observes disk.
        experimental(rpc) pub async fn reload(&self) -> Result<(), Error> => "mcp.config.reload", discard serde::de::IgnoredAny;

    }

    ClientRpcMcpInstallations {
        /// Reads receipt-owned MCP inventory for the selected account and host without activating servers or reconstructing missing ownership. Configuration ownership does not prove session-specific usability.
        params "New-work inventory or recovery request under an explicitly selected existing session."
        returns "Management result with contract receipt, or a typed request/negotiation refusal."
        experimental(rpc) pub async fn list(&self, params: McpInstallationsRequest) -> Result<McpInstallationManagementResult, Error> => "mcp.installations.list";

        /// Reconciles already-confirmed durable MCP transactions, then inspects owned inventory. Does not replay apply or reconstruct deleted ownership metadata; unresolved or unsafe evidence remains an explicit refusal.
        params "New-work inventory or recovery request under an explicitly selected existing session."
        returns "Management result with contract receipt, or a typed request/negotiation refusal."
        experimental(rpc) pub async fn recover(&self, params: McpInstallationsRequest) -> Result<McpInstallationManagementResult, Error> => "mcp.installations.recover";

        /// Inspects a known operation only on its original connection. Remains available after account or selected-session loss; does not acquire new authority or rebind an operation.
        params "Existing-operation control. A new session selector is deliberately not accepted."
        returns "Management result with contract receipt, or a typed request/negotiation refusal."
        experimental(rpc) pub async fn status(&self, params: McpInstallationOperationRequest) -> Result<McpInstallationManagementResult, Error> => "mcp.installations.status";

        /// Requests cancellation of a known operation on its original connection, including before apply or confirmation. Already-started effects retain their transaction lease and report an honest terminal or recovery outcome.
        params "Existing-operation control. A new session selector is deliberately not accepted."
        returns "Management result with contract receipt, or a typed request/negotiation refusal."
        experimental(rpc) pub async fn cancel(&self, params: McpInstallationOperationRequest) -> Result<McpInstallationManagementResult, Error> => "mcp.installations.cancel";

    }

    ClientRpcMcpSecrets {
        /// Persists a legacy MCP configuration credential in the runtime-owned store. Returns the selected backend; storage and installation-ownership errors propagate. Installation-owned credentials require the installation APIs.
        params "A legacy MCP configuration credential to persist in the host's secret store."
        returns "Whether the OS keychain accepted the saved MCP credential."
        experimental(rpc) pub async fn save(&self, params: McpSecretSaveRequest) -> Result<McpSecretSaveResult, Error> => "mcp.secrets.save";

        /// Deletes a legacy MCP configuration credential from the runtime-owned store. Installation-owned credentials require the installation APIs.
        params "An MCP configuration credential to remove from the host's secret store."
        experimental(rpc) pub async fn delete(&self, params: McpSecretDeleteRequest) -> Result<(), Error> => "mcp.secrets.delete", discard serde::de::IgnoredAny;

        /// Deletes legacy credentials indexed for an MCP server. Slash-named servers require MCP configuration removal to preserve shared credential ownership.
        params "A legacy MCP server whose configuration credentials must be removed."
        experimental(rpc) pub async fn delete_server(&self, params: McpSecretDeleteServerRequest) -> Result<(), Error> => "mcp.secrets.deleteServer", discard serde::de::IgnoredAny;

    }

    ClientRpcMemories {
        /// Validates semantic memory JSONL and stores records under the server's account and repository policy. Dry runs submit no records.
        params "Input for a semantic memory import."
        returns "Result of a semantic memory import."
        experimental(rpc) pub async fn import(&self, params: MemoryImportRequest) -> Result<MemoryImportResult, Error> => "memories.import";

    }

    ClientRpcModels {
        /// Lists Copilot models available to the authenticated user.
        returns "List of Copilot models available to the resolved user, including capabilities and billing metadata."
        experimental(rpc) pub async fn list(&self) -> Result<ModelList, Error> => "models.list";

        /// Lists Copilot models available to the authenticated user.
        params "Optional opaque account selection, compatibility GitHub token, streamer-mode masking, or utility-model listing used to list models."
        returns "List of Copilot models available to the resolved user, including capabilities and billing metadata."
        experimental(rpc) pub async fn list_with_params(&self, params: ModelsListRequest) -> Result<ModelList, Error> => "models.list";

        /// Returns the running runtime's complete catalog of well-known built-in model IDs without authentication or network access.
        returns "The running runtime's complete catalog of well-known built-in model IDs, including supported models and additional IDs with built-in metadata."
        experimental(rpc) pub async fn get_built_in_catalog(&self) -> Result<BuiltInModelCatalog, Error> => "models.getBuiltInCatalog";

        /// Reports the unit of each model's published token prices: AI Credits or nano-AIU. Pair these units with models.list prices by model ID and use identical account-selection options for both calls. When options are omitted, the current account and its model providers are used.
        returns "Price units for every catalog model that publishes token prices."
        experimental(rpc) pub async fn list_token_price_units(&self) -> Result<ModelTokenPriceUnitList, Error> => "models.listTokenPriceUnits";

        /// Reports the unit of each model's published token prices: AI Credits or nano-AIU. Pair these units with models.list prices by model ID and use identical account-selection options for both calls. When options are omitted, the current account and its model providers are used.
        params "Optional opaque account selection, compatibility GitHub token, streamer-mode masking, or utility-model listing used to list models."
        returns "Price units for every catalog model that publishes token prices."
        experimental(rpc) pub async fn list_token_price_units_with_params(&self, params: ModelsListRequest) -> Result<ModelTokenPriceUnitList, Error> => "models.listTokenPriceUnits";

    }

    ClientRpcNetwork {
        /// Registers the calling SDK client's network callbacks, replacing any previous registration. With `resolveProxy`, the client decides the proxies for every request the runtime would otherwise route by ambient proxy settings (proxy environment variables, `NO_PROXY` and operating-system settings), or leaves a request to that routing; requests with an explicitly configured proxy and loopback targets never consult it. With `authenticateNegotiate`, the client supplies the Kerberos tokens for Negotiate proxy challenges instead of native credential lookup. With `authenticateBasic`, the client supplies the credentials for Basic proxy challenges; the runtime prefers Negotiate when a proxy offers both. The callbacks serve requests made for the client's sessions and, with `runtime` scope, the runtime's shared traffic, which includes background requests and remote MCP server connections; only one connection may hold `runtime` scope. The registration ends when the connection closes.
        params "Registers the calling SDK connection's network callbacks, replacing any previous registration."
        experimental(rpc) pub async fn set_provider(&self, params: NetworkSetProviderRequest) -> Result<(), Error> => "network.setProvider", discard serde::de::IgnoredAny;

    }

    ClientRpcPermissionsExtensionApprovals {
        /// Persists an eligible live plugin extension permission request for the user before the host answers that request normally.
        params "Identifies a live extension permission request to persist before the host answers it normally."
        returns "Whether the pending request was eligible and persisted."
        experimental(rpc) pub async fn grant(&self, params: PermissionsExtensionApprovalsGrantRequest) -> Result<PermissionsExtensionApprovalsGrantResult, Error> => "permissions.extensionApprovals.grant";

        /// Lists user-scoped plugin extension approvals across sessions.
        params "Lists user-scoped plugin extension approvals for the server profile or an attached session profile."
        returns "All user-scoped plugin extension approvals."
        experimental(rpc) pub async fn list(&self, params: PermissionsExtensionApprovalsListRequest) -> Result<PermissionsExtensionApprovalsListResult, Error> => "permissions.extensionApprovals.list";

        /// Revokes one user-scoped plugin extension approval by extension and installation identity.
        params "Identifies one plugin extension installation approval to revoke."
        returns "Whether a matching approval was revoked."
        experimental(rpc) pub async fn revoke(&self, params: PermissionsExtensionApprovalsRevokeRequest) -> Result<PermissionsExtensionApprovalsRevokeResult, Error> => "permissions.extensionApprovals.revoke";

    }

    ClientRpcPermissionsFolderTrust {
        /// Remembers a local folder in the caller's persisted trusted-folders list without creating or changing a session. CLI-backed desktop hosts can use this before session creation through their existing CLI-owned SDK connection. The runtime canonicalizes the path and applies its existing Git-root and atomic persistence rules. An explicit configDir selects the caller's configuration root; otherwise COPILOT_HOME and the OS home apply, not the server or session root. Rejects persistence failures with the existing Failed to add trusted folder prefix. Requires a live, privately admitted CLI host connection or direct internal runtime dispatch. Ordinary SDK clients and AHP peers cannot grant this local trust.
        params "Local folder and configuration root for persistent trust."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn add_trusted(&self, params: FolderTrustAddTrustedParams) -> Result<PermissionsFolderTrustAddTrustedResult, Error> => "permissions.folderTrust.addTrusted";

    }

    ClientRpcPlugins {
        /// Plans installation of an Agent Plugin search candidate from its verified Agent Finder materialisation without writing files. Only candidates that carry a handle can be planned. The review shows only verified data, and installing leaves the plugin disabled until it is enabled through plugins.enable.
        params "Side-effect-free planning of one Agent Plugin search candidate through its Agent Finder materialisation."
        returns "Agent Plugin installation planning result with the honoured contract, or a typed refusal."
        experimental(rpc) pub async fn plan_install(&self, params: PluginPlanInstallRequest) -> Result<PluginInstallationManagementResult, Error> => "plugins.planInstall";

        /// Consumes one verified Agent Plugin installation plan, requests explicit human consent through installations.confirm on the original connection, then reacquires and verifies every file and registers the plugin, disabled, exactly as a direct plugin install. The installed plugin is listed, enabled and uninstalled through the existing plugins methods.
        params "Applies exactly one retained verified Agent Plugin installation plan."
        returns "Agent Plugin installation result with the honoured contract, or a typed request/negotiation refusal."
        experimental(rpc) pub async fn apply_install(&self, params: PluginApplyInstallRequest) -> Result<PluginInstallationResult, Error> => "plugins.applyInstall";

        /// Lists plugins installed in user/global state.
        returns "Plugins installed in user/global state."
        experimental(rpc) pub async fn list(&self) -> Result<PluginListResult, Error> => "plugins.list";

        /// Lists plugins installed in user/global state.
        params "Optional read-only plugin discovery context. The runtime resolves account, policy, and workspace trust. This query does not change settings."
        returns "Plugins installed in user/global state."
        experimental(rpc) pub async fn list_with_params(&self, params: PluginsListRequest) -> Result<PluginListResult, Error> => "plugins.list";

        /// Installs a plugin from a marketplace, GitHub repo, URL, or local path.
        params "Plugin source and optional working directory for relative-path resolution."
        returns "Result of installing a plugin."
        experimental(rpc) pub async fn install(&self, params: PluginsInstallRequest) -> Result<PluginInstallResult, Error> => "plugins.install";

        /// Uninstalls an installed plugin.
        params "Name (or spec) of the plugin to uninstall."
        experimental(rpc) pub async fn uninstall(&self, params: PluginsUninstallRequest) -> Result<(), Error> => "plugins.uninstall", discard serde::de::IgnoredAny;

        /// Updates an installed plugin to its latest published version.
        params "Name (or spec) of the plugin to update."
        returns "Result of updating a single plugin."
        experimental(rpc) pub async fn update(&self, params: PluginsUpdateRequest) -> Result<PluginUpdateResult, Error> => "plugins.update";

        /// Updates every installed plugin to its latest published version.
        returns "Result of updating all installed plugins."
        experimental(rpc) pub async fn update_all(&self) -> Result<PluginUpdateAllResult, Error> => "plugins.updateAll";

        /// Updates every installed plugin to its latest published version.
        params "Optional workspace settings for a plugin catalog or bulk update through the original caller's runtime. Omission retains the server's configuration."
        returns "Result of updating all installed plugins."
        experimental(rpc) pub async fn update_all_with_params(&self, params: PluginsInvocationRequest) -> Result<PluginUpdateAllResult, Error> => "plugins.updateAll";

        /// Enables installed plugins for new sessions.
        params "Plugin names (or specs) to enable, plus the optional working directory the repository-controlled guard is evaluated against."
        experimental(rpc) pub async fn enable(&self, params: PluginsEnableRequest) -> Result<(), Error> => "plugins.enable", discard serde::de::IgnoredAny;

        /// Disables installed plugins for new sessions.
        params "Plugin names (or specs) to disable, plus the optional working directory the repository-controlled guard is evaluated against."
        experimental(rpc) pub async fn disable(&self, params: PluginsDisableRequest) -> Result<(), Error> => "plugins.disable", discard serde::de::IgnoredAny;

        /// Runs the sessionStart hooks of one built-in plugin without a session, so that the plugin can do its host setup before the first turn. Settings and managed policy that turn off the plugin or its hooks apply. The hooks run on the host, not in a session sandbox, so managed policy that turns on the sandbox prevents activation. The call fails when managed policy cannot be determined. Extension callers cannot use this method.
        params "Built-in plugin to activate."
        returns "The result of a built-in plugin activation."
        experimental(rpc) pub async fn activate(&self, params: PluginsActivateRequest) -> Result<PluginsActivateResult, Error> => "plugins.activate";

        /// Inspects explicit plugin directories without installation or activation. Configuration editors can preview recognized mounts and manifest diagnostics in caller precedence order.
        params "Explicit directories to inspect without installing or activating their contents."
        returns "Recognized directory mounts and their manifest diagnostics."
        experimental(rpc) pub async fn scan_directories(&self, params: PluginsScanDirectoriesRequest) -> Result<PluginsScanDirectoriesResult, Error> => "plugins.scanDirectories";

    }

    ClientRpcPluginsBuiltin {
        /// Replaces this server's trusted built-in plugin directories while no sessions are active.
        params "Trusted built-in plugin directories to use for this runtime process."
        experimental(rpc) pub async fn set(&self, params: PluginsBuiltinSetRequest) -> Result<(), Error> => "plugins.builtin.set", discard serde::de::IgnoredAny;

        /// Replaces this server's trusted built-in plugin directories while no sessions are active.
        params "Trusted built-in plugin directories to use for this runtime process."
        notes {
            ///
            /// Accepts [`PluginsBuiltinSetOptions`], including inputs added after [`PluginsBuiltinSetRequest`].
        }
        experimental(rpc) pub async fn set_with_options(&self, params: PluginsBuiltinSetOptions) -> Result<(), Error> => "plugins.builtin.set", discard serde::de::IgnoredAny;

    }

    ClientRpcPluginsMarketplaces {
        /// Lists all registered marketplaces (defaults + user-added).
        returns "All registered marketplaces, including built-in defaults."
        experimental(rpc) pub async fn list(&self) -> Result<MarketplaceListResult, Error> => "plugins.marketplaces.list";

        /// Lists all registered marketplaces (defaults + user-added).
        params "Optional workspace settings for a plugin catalog or bulk update through the original caller's runtime. Omission retains the server's configuration."
        returns "All registered marketplaces, including built-in defaults."
        experimental(rpc) pub async fn list_with_params(&self, params: PluginsInvocationRequest) -> Result<MarketplaceListResult, Error> => "plugins.marketplaces.list";

        /// Restores a retired default marketplace in the runtime's configured profile when a retained plugin install still needs it. Uses retained managed policy without fetching catalogs or policy. Returns the persisted result so a launcher can report the settings change before opening a session or running a plugin command. Repeated calls are guarded per profile; malformed settings and write failures reject the call.
        returns "The retired marketplace migration result for the runtime's configured profile."
        experimental(rpc) pub async fn migrate_retired_default(&self) -> Result<MarketplaceMigrationResult, Error> => "plugins.marketplaces.migrateRetiredDefault";

        /// Registers a new marketplace from a source (owner/repo, URL, or local path).
        params "Marketplace source and optional working directory for relative-path resolution."
        returns "Result of registering a new marketplace."
        experimental(rpc) pub async fn add(&self, params: PluginsMarketplacesAddRequest) -> Result<MarketplaceAddResult, Error> => "plugins.marketplaces.add";

        /// Removes a previously-registered marketplace. When the marketplace has dependent plugins and `force` is not set, the marketplace is left intact and the result lists the dependents so the caller can decide whether to retry with `force=true`.
        params "Name of the marketplace to remove and an optional force flag."
        returns "Outcome of the remove attempt, including dependent-plugin info when applicable."
        experimental(rpc) pub async fn remove(&self, params: PluginsMarketplacesRemoveRequest) -> Result<MarketplaceRemoveResult, Error> => "plugins.marketplaces.remove";

        /// Lists plugins advertised by a registered marketplace.
        params "Name of the marketplace whose plugin catalog to fetch."
        returns "Plugins advertised by the marketplace."
        experimental(rpc) pub async fn browse(&self, params: PluginsMarketplacesBrowseRequest) -> Result<MarketplaceBrowseResult, Error> => "plugins.marketplaces.browse";

        /// Re-fetches one or all registered marketplace catalogs.
        returns "Result of refreshing one or more marketplace catalogs."
        experimental(rpc) pub async fn refresh(&self) -> Result<MarketplaceRefreshResult, Error> => "plugins.marketplaces.refresh";

        /// Re-fetches one or all registered marketplace catalogs.
        params "Optional marketplace name; omit to refresh all."
        returns "Result of refreshing one or more marketplace catalogs."
        experimental(rpc) pub async fn refresh_with_params(&self, params: PluginsMarketplacesRefreshRequest) -> Result<MarketplaceRefreshResult, Error> => "plugins.marketplaces.refresh";

    }

    ClientRpcProvidersConfig {
        /// Reads the server's saved provider settings and credential availability without returning secrets or activating models.
        returns "Saved configuration. Reading does not activate, select, or load a model."
        experimental(rpc) pub async fn read(&self) -> Result<SavedProviderConfigurationReadResult, Error> => "providers.config.read";

        /// Updates shared connection settings for a saved provider while preserving its credentials and other sensitive fields. This durable operation does not change any live session.
        params "Request to replace shared settings for one saved provider."
        returns "Result of updating shared saved provider settings."
        experimental(rpc) pub async fn update_provider(&self, params: SavedProviderConfigurationUpdateProviderRequest) -> Result<SavedProviderConfigurationUpdateProviderResult, Error> => "providers.config.updateProvider";

        /// Updates one saved provider model without changing its sibling models. This durable operation does not change any live session.
        params "Request to replace one saved provider-local model definition."
        returns "Result of updating one saved provider model."
        experimental(rpc) pub async fn update_model(&self, params: SavedProviderConfigurationUpdateModelRequest) -> Result<SavedProviderConfigurationUpdateModelResult, Error> => "providers.config.updateModel";

        /// Removes one model from the server's saved provider configuration and removes its provider only when no saved models remain. This durable operation does not change any live session.
        params "Request to remove one saved provider-local model definition."
        returns "Result of removing one saved provider model."
        experimental(rpc) pub async fn remove_model(&self, params: SavedProviderConfigurationRemoveModelRequest) -> Result<SavedProviderConfigurationRemoveModelResult, Error> => "providers.config.removeModel";

        /// Adds a model to the server's saved provider configuration. This durable operation does not change any live session.
        params "Request to add a model to the server-owned saved provider configuration."
        returns "Result of adding a model to the saved provider configuration."
        experimental(rpc) pub async fn add_model(&self, params: SavedProviderConfigurationAddModelRequest) -> Result<SavedProviderConfigurationAddModelResult, Error> => "providers.config.addModel";

    }

    ClientRpcRuntime {
        /// Gracefully shuts down an SDK-owned runtime. The response is sent only after cleanup completes; callers may then terminate the owned runtime process.
        experimental(rpc) pub async fn shutdown(&self) -> Result<(), Error> => "runtime.shutdown", discard serde::de::IgnoredAny;

    }

    ClientRpcSandbox {
        /// Reports whether the host running this runtime can run the command sandbox, without starting a session or spawning a sandboxed command.
        returns "Whether the host running this runtime can run the command sandbox. The runtime checks `supported` once per process. A capability answer can change while the process runs, for example after the user installs a missing package."
        experimental(rpc) pub async fn get_host_support(&self) -> Result<SandboxHostSupport, Error> => "sandbox.getHostSupport";

        /// Lists every host dependency the command sandbox needs for both filesystem and network isolation, with whether each is met, and the fixed command that installs the missing ones. Each requirement is checked directly rather than through the sandbox backend's own probe, which stops at the first missing piece. Changes nothing on the host. Only Linux has installable dependencies.
        returns "Every host dependency of the command sandbox and how to install the missing ones. Only Linux has installable dependencies; other platforms report no requirements."
        experimental(rpc) pub async fn check_requirements(&self) -> Result<SandboxRequirementsReport, Error> => "sandbox.checkRequirements";

        /// Checks that the command sandbox works by running it: an explicit Bubblewrap launch, a sandbox that must enforce read/write, read-only and denied paths, and a request from inside the sandbox. Use it after installing the missing requirements to decide whether the repair worked and whether the runtime process must restart before sessions can use the sandbox. Can take tens of seconds on a slow network.
        returns "Result of running the sandbox for real to check that its host dependencies work."
        experimental(rpc) pub async fn verify_requirements(&self) -> Result<SandboxRequirementsVerification, Error> => "sandbox.verifyRequirements";

    }

    ClientRpcSandboxProxyCa {
        /// Atomically replaces a stale stored certificate authority only if OS trust does not include it. Never trusts the replacement. Returns false when no certificate authority exists, it is current, or another process already trusted it. A host can use this after a user declines an update without granting consent to trust a replacement.
        params "Selects a Copilot profile and the credential hosts that its sandbox credential-proxy certificate authority must cover. The runtime always adds the hosts from that profile's saved user settings."
        returns "True when the untrusted stale certificate authority was replaced."
        experimental(rpc) pub async fn rotate_if_untrusted(&self, params: SandboxProxyCaProfileRequest) -> Result<SandboxProxyCaRotateIfUntrustedResult, Error> => "sandbox.proxyCa.rotateIfUntrusted";

        /// Removes the stored certificate authority for the selected Copilot configuration directory from OS trust. Keeps the stored certificate authority. Can show an OS authentication prompt. The sandboxConfig field does not affect removal.
        params "Selects a Copilot profile and the credential hosts that its sandbox credential-proxy certificate authority must cover. The runtime always adds the hosts from that profile's saved user settings."
        returns "Status of the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn remove_for_config_dir(&self, params: SandboxProxyCaProfileRequest) -> Result<SandboxProxyCaStatus, Error> => "sandbox.proxyCa.removeForConfigDir";

        /// Reports whether the user declined the ordinary certificate-authority installation offer in this explicit host context. A stale certificate authority still needs a new consent decision.
        params "The filesystem and environment facts a user-settings file is resolved from. Passed explicitly rather than read from the runtime's own process, so a host whose configuration directory differs from its process environment resolves the file it means."
        returns "True when the ordinary installation offer was declined."
        experimental(rpc) pub async fn get_declined(&self, params: UserSettingsHostContext) -> Result<SandboxProxyCaGetDeclinedResult, Error> => "sandbox.proxyCa.getDeclined";

        /// Remembers a user's decline of the ordinary certificate-authority installation offer in this explicit host context. Changes no certificate or OS trust. Hosts must not call this when an offer was never shown or when the user declines an update to a stale certificate authority.
        params "The filesystem and environment facts a user-settings file is resolved from. Passed explicitly rather than read from the runtime's own process, so a host whose configuration directory differs from its process environment resolves the file it means."
        experimental(rpc) pub async fn decline(&self, params: UserSettingsHostContext) -> Result<(), Error> => "sandbox.proxyCa.decline", discard serde::de::IgnoredAny;

        /// Reports whether this runtime process can offer installing the sandbox credential-proxy certificate authority into OS trust.
        returns "True when this process can offer installing the sandbox credential-proxy certificate authority into OS trust."
        experimental(rpc) pub async fn check_installation_support(&self) -> Result<SandboxProxyCaCheckInstallationSupportResult, Error> => "sandbox.proxyCa.checkInstallationSupport";

        /// Reports whether this sandbox configuration uses the credential proxy and can need certificate-authority setup.
        params "Identifies the credential hosts that the persistent certificate authority of the sandbox credential proxy must cover. The runtime always adds the hosts from the saved user settings."
        returns "True when the sandbox configuration uses the credential proxy and can need certificate-authority setup."
        experimental(rpc) pub async fn check_relevance(&self, params: SandboxProxyCaRequest) -> Result<SandboxProxyCaCheckRelevanceResult, Error> => "sandbox.proxyCa.checkRelevance";

        /// Reports whether the persistent certificate authority of the sandbox credential proxy exists, whether OS trust includes it, and whether it must be rotated. Changes nothing.
        params "Identifies the credential hosts that the persistent certificate authority of the sandbox credential proxy must cover. The runtime always adds the hosts from the saved user settings."
        returns "Status of the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn get_status(&self, params: SandboxProxyCaRequest) -> Result<SandboxProxyCaStatus, Error> => "sandbox.proxyCa.getStatus";

        /// Creates the persistent certificate authority of the sandbox credential proxy if none is stored, without changing OS trust, and returns the path of its public certificate. Keeps an existing certificate authority, even one that must be rotated. Fails where OS trust is unsupported. Trust it with sandbox.proxyCa.trust: the CLI trusts only the hosts in the saved user settings, so it refuses a certificate authority that also covers hosts from sandboxConfig.
        params "Identifies the credential hosts that the persistent certificate authority of the sandbox credential proxy must cover. The runtime always adds the hosts from the saved user settings."
        returns "Result of creating the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn create(&self, params: SandboxProxyCaRequest) -> Result<SandboxProxyCaCreateResult, Error> => "sandbox.proxyCa.create";

        /// Replaces the persistent certificate authority of the sandbox credential proxy with a new one for the current credential hosts. If OS trust included the old one, removes it and trusts the new one, which can show an OS authentication prompt. Running sandboxed tools keep the old certificate authority until they restart.
        params "Identifies the credential hosts that the persistent certificate authority of the sandbox credential proxy must cover. The runtime always adds the hosts from the saved user settings."
        returns "Status of the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn rotate(&self, params: SandboxProxyCaRequest) -> Result<SandboxProxyCaStatus, Error> => "sandbox.proxyCa.rotate";

        /// Adds the persistent certificate authority of the sandbox credential proxy to OS trust, so sandboxed clients that read only OS trust accept the proxy. Call create first. Refuses a certificate authority that is not constrained to the current credential hosts. Can show an OS authentication prompt.
        params "Identifies the credential hosts that the persistent certificate authority of the sandbox credential proxy must cover. The runtime always adds the hosts from the saved user settings."
        returns "Status of the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn trust(&self, params: SandboxProxyCaRequest) -> Result<SandboxProxyCaStatus, Error> => "sandbox.proxyCa.trust";

        /// Reports whether the selected Copilot profile's sandbox credential-proxy certificate authority exists, whether OS trust includes it, and whether it needs rotation. Changes nothing.
        params "Selects a Copilot profile and the credential hosts that its sandbox credential-proxy certificate authority must cover. The runtime always adds the hosts from that profile's saved user settings."
        returns "Status of the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn get_status_for_config_dir(&self, params: SandboxProxyCaProfileRequest) -> Result<SandboxProxyCaStatus, Error> => "sandbox.proxyCa.getStatusForConfigDir";

        /// Creates the selected Copilot profile's sandbox credential-proxy certificate authority if none exists. Returns its public certificate path without changes to OS trust. Keeps an existing certificate authority, even when it needs rotation. Fails where OS trust is unsupported. Use sandbox.proxyCa.trustForConfigDir to trust it.
        params "Selects a Copilot profile and the credential hosts that its sandbox credential-proxy certificate authority must cover. The runtime always adds the hosts from that profile's saved user settings."
        returns "Result of creating the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn create_for_config_dir(&self, params: SandboxProxyCaProfileRequest) -> Result<SandboxProxyCaCreateResult, Error> => "sandbox.proxyCa.createForConfigDir";

        /// Replaces the selected Copilot profile's sandbox credential-proxy certificate authority for its current credential hosts. If OS trust included the old certificate authority, removes it and trusts the replacement. Can show an OS authentication prompt. Active sandboxed tools keep the old certificate authority until they restart.
        params "Selects a Copilot profile and the credential hosts that its sandbox credential-proxy certificate authority must cover. The runtime always adds the hosts from that profile's saved user settings."
        returns "Status of the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn rotate_for_config_dir(&self, params: SandboxProxyCaProfileRequest) -> Result<SandboxProxyCaStatus, Error> => "sandbox.proxyCa.rotateForConfigDir";

        /// Adds the selected Copilot profile's sandbox credential-proxy certificate authority to OS trust. Call createForConfigDir first. Refuses a certificate authority that is not constrained to the current credential hosts. Can show an OS authentication prompt.
        params "Selects a Copilot profile and the credential hosts that its sandbox credential-proxy certificate authority must cover. The runtime always adds the hosts from that profile's saved user settings."
        returns "Status of the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn trust_for_config_dir(&self, params: SandboxProxyCaProfileRequest) -> Result<SandboxProxyCaStatus, Error> => "sandbox.proxyCa.trustForConfigDir";

        /// Validates and adds a supplied credential-proxy CA certificate to OS trust. Device-management hosts can distribute a certificate file and explicitly permit its credential hosts. Includes the selected profile's saved credential hosts. Refuses unsafe certificate constraints before any OS trust change. Without a file, uses the selected profile's stored CA. Can show an OS authentication prompt.
        params "A certificate file and the credential hosts permitted by the caller for OS trust."
        returns "Status of the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn trust_certificate(&self, params: SandboxProxyCaTrustCertificateRequest) -> Result<SandboxProxyCaStatus, Error> => "sandbox.proxyCa.trustCertificate";

        /// Removes the persistent certificate authority of the sandbox credential proxy from OS trust. Keeps the stored certificate authority. Can show an OS authentication prompt. Sandboxed clients that read only OS trust then reject the proxy; clients that read the per-process certificate bundle continue to work.
        returns "Status of the persistent certificate authority of the sandbox credential proxy."
        experimental(rpc) pub async fn remove(&self) -> Result<SandboxProxyCaStatus, Error> => "sandbox.proxyCa.remove";

    }

    ClientRpcSecrets {
        /// Registers secret values for best-effort redaction in session logs and exports while this client remains connected. Repeated adds are idempotent. Discouraged for runtime code: retain an owned secret registration instead. Remove rotating or unused values with secrets.removeFilterValues; historical output and late echoes may no longer be redacted after removal or disconnect.
        params "Secret values to add to the redaction filter."
        returns "Confirmation that the secret values were registered."
        experimental(rpc) pub async fn add_filter_values(&self, params: SecretsAddFilterValuesRequest) -> Result<SecretsAddFilterValuesResult, Error> => "secrets.addFilterValues";

        /// Releases values previously added by this client. Repeated or unmatched removals are no-ops; other live registrations remain effective. Only remove values once they are reasonably unlikely to be logged again: historical output and late echoes may no longer be redacted.
        params "Secret values this client no longer needs redacted."
        returns "Confirmation that this client's registrations were released."
        experimental(rpc) pub async fn remove_filter_values(&self, params: SecretsRemoveFilterValuesRequest) -> Result<SecretsRemoveFilterValuesResult, Error> => "secrets.removeFilterValues";

        /// Redacts text or JSON with the runtime's process filter, including registered values and live environment sources. Requires COPILOT_ENABLE_SECRET_FILTERING=true in the runtime's environment, as for secrets.addFilterValues.
        params "Content to redact with the runtime's process filter."
        returns "Content after runtime-owned redaction."
        experimental(rpc) pub async fn filter(&self, params: SecretsFilterRequest) -> Result<SecretsFilterResult, Error> => "secrets.filter";

    }

    ClientRpcSessionFs {
        /// Registers an SDK client as the session filesystem provider.
        params "Initial working directory, session-state path layout, and path conventions used to register the calling SDK client as the session filesystem provider. A registered provider is authoritative for path interpretation and filesystem facts used by workspace permission validation. Paths are interpreted lexically; home-relative paths (`~` and `~/...`) and Windows drive-relative paths such as `C:foo` are unsupported. Until provider-side canonicalization is supported, providers must not expose symlinks inside allowed roots that escape those roots."
        returns "Indicates whether the calling client was registered as the session filesystem provider."
        experimental(rpc) pub async fn set_provider(&self, params: SessionFsSetProviderRequest) -> Result<SessionFsSetProviderResult, Error> => "sessionFs.setProvider";

    }

    ClientRpcSessions {
        /// Validates semantic session JSONL and imports a new local session. Dry runs create no session.
        params "Input for a semantic session import."
        returns "Result of a semantic session import."
        experimental(rpc) pub async fn import(&self, params: SessionImportRequest) -> Result<SessionImportResult, Error> => "sessions.import";

        /// Validates semantic session JSONL and imports a new local session. Dry runs create no session.
        params "Input for a semantic session import."
        returns "Result of a semantic session import."
        notes {
            ///
            /// Accepts [`SessionImportOptions`], including inputs added after [`SessionImportRequest`].
        }
        experimental(rpc) pub async fn import_with_options(&self, params: SessionImportOptions) -> Result<SessionImportResult, Error> => "sessions.import";

        /// Creates or resumes a local session and returns the opened session ID.
        params "Open a session by creating, resuming, attaching, connecting to a remote, or handing off."
        returns "Result of opening a session."
        experimental(rpc) pub async fn open(&self, params: SessionOpenParams) -> Result<SessionOpenResult, Error> => "sessions.open";

        /// Creates a new session by forking persisted history from an existing session.
        params "Source session identifier to fork from, optional event-ID boundary, and optional friendly name for the new session."
        returns "Identifier and optional friendly name assigned to the newly forked session."
        experimental(rpc) pub async fn fork(&self, params: SessionsForkRequest) -> Result<SessionsForkResult, Error> => "sessions.fork";

        /// Connects to an existing remote session and exposes it as an SDK session.
        params "Remote session connection parameters."
        returns "Remote session connection result."
        experimental(rpc) pub async fn connect(&self, params: ConnectRemoteSessionParams) -> Result<RemoteSessionConnectionResult, Error> => "sessions.connect";

        /// Lists sessions, optionally filtered by source and working-directory context. Returned entries are discriminated by `isRemote`: local entries carry only the lightweight `LocalSessionMetadataValue` shape; remote entries carry the full `RemoteSessionMetadataValue` shape (repository, PR number, taskType, etc.).
        returns "Sessions matching the filter, ordered most-recently-modified first."
        experimental(rpc) pub async fn list(&self) -> Result<SessionList, Error> => "sessions.list";

        /// Lists sessions, optionally filtered by source and working-directory context. Returned entries are discriminated by `isRemote`: local entries carry only the lightweight `LocalSessionMetadataValue` shape; remote entries carry the full `RemoteSessionMetadataValue` shape (repository, PR number, taskType, etc.).
        params "Optional source filter, metadata-load limit, and context filter applied to the returned sessions."
        returns "Sessions matching the filter, ordered most-recently-modified first."
        experimental(rpc) pub async fn list_with_params(&self, params: SessionsListRequest) -> Result<SessionList, Error> => "sessions.list";

        /// Reads client-owned metadata for multiple persisted local sessions without opening them. Results preserve request order and report missing, corrupt, unsupported, or temporarily unavailable sessions independently.
        params "Bounded batch request for client-owned metadata from persisted local sessions."
        returns "Ordered client metadata outcomes for the requested local sessions."
        experimental(rpc) pub async fn get_client_metadata(&self, params: SessionsGetClientMetadataRequest) -> Result<SessionsGetClientMetadataResult, Error> => "sessions.getClientMetadata";

        /// Reads a page of durable events directly from a local session's persisted journal without creating, resuming, or activating the session. The first read pins the currently opened journal generation and its byte-length boundary; opaque cursor continuations remain on that generation across runtime-owned compaction, truncation, and rewrite operations, which replace the live path atomically, and events appended after the boundary are excluded. For cold hydration, await the first successful page before activation and establish lossless live-event buffering before resume; merge subsequent live events by ID, preserving persisted order and letting live payloads win. Continuations are process-local, single-use capabilities bound to the originating session and storage context and must be paged sequentially; concurrent or repeated use of the same cursor expires that duplicate read rather than reading the generation twice. A complete snapshot has cursorStatus 'ok' and hasMore false. Snapshots expire after five idle minutes, with at most eight retained per process and idle-only eviction under pressure; completion and cancelled-worker exit release their handles. No transcript copy is created, but retained handles may keep replaced files' disk blocks alive until release. A recorded built-in ask_user response, its direct durable session.binary_asset children, and any intervening ancestry-transparent receipts are returned as one chronological reconstruction unit; the children are otherwise private, and binaryReferences 'keep' omits them because the response's images stay referenced by the tool.execution_complete that follows it. When that unit is the page's first item it may exceed the requested event count or soft 1 MiB serialized event-array budget so the response is never exposed without its image records, but a later unit is deferred after the budget is exhausted. One other oversized event is returned alone to guarantee progress. Working memory also includes a record/lookahead and asset resolution; resolving the first binary reference may scan the full pinned generation to build a bounded offset index; binaryReferences 'keep' skips asset resolution. If the snapshot expires, is evicted, is cancelled before a continuation is established, or becomes unreadable after an observable unsupported in-place shortening, the continuation returns cursorStatus 'expired' with an empty terminal page and never falls back to a different generation. A missing or initially unreadable journal is an RPC error. Persisted history excludes ephemeral events and may omit payloads that are reconstructed only for an active session; use the active session event stream for post-resume live events.
        params "Pagination options for reading an inactive or active local session's persisted event journal."
        returns "Batch of session events returned by a read, with cursor and continuation metadata."
        experimental(rpc) pub async fn read_persisted_events(&self, params: SessionsReadPersistedEventsRequest) -> Result<EventsReadResult, Error> => "sessions.readPersistedEvents";

        /// Reads a page of durable events directly from a local session's persisted journal without creating, resuming, or activating the session. The first read pins the currently opened journal generation and its byte-length boundary; opaque cursor continuations remain on that generation across runtime-owned compaction, truncation, and rewrite operations, which replace the live path atomically, and events appended after the boundary are excluded. For cold hydration, await the first successful page before activation and establish lossless live-event buffering before resume; merge subsequent live events by ID, preserving persisted order and letting live payloads win. Continuations are process-local, single-use capabilities bound to the originating session and storage context and must be paged sequentially; concurrent or repeated use of the same cursor expires that duplicate read rather than reading the generation twice. A complete snapshot has cursorStatus 'ok' and hasMore false. Snapshots expire after five idle minutes, with at most eight retained per process and idle-only eviction under pressure; completion and cancelled-worker exit release their handles. No transcript copy is created, but retained handles may keep replaced files' disk blocks alive until release. A recorded built-in ask_user response, its direct durable session.binary_asset children, and any intervening ancestry-transparent receipts are returned as one chronological reconstruction unit; the children are otherwise private, and binaryReferences 'keep' omits them because the response's images stay referenced by the tool.execution_complete that follows it. When that unit is the page's first item it may exceed the requested event count or soft 1 MiB serialized event-array budget so the response is never exposed without its image records, but a later unit is deferred after the budget is exhausted. One other oversized event is returned alone to guarantee progress. Working memory also includes a record/lookahead and asset resolution; resolving the first binary reference may scan the full pinned generation to build a bounded offset index; binaryReferences 'keep' skips asset resolution. If the snapshot expires, is evicted, is cancelled before a continuation is established, or becomes unreadable after an observable unsupported in-place shortening, the continuation returns cursorStatus 'expired' with an empty terminal page and never falls back to a different generation. A missing or initially unreadable journal is an RPC error. Persisted history excludes ephemeral events and may omit payloads that are reconstructed only for an active session; use the active session event stream for post-resume live events.
        params "Pagination options for reading an inactive or active local session's persisted event journal."
        returns "Batch of session events returned by a read, with cursor and continuation metadata."
        notes {
            ///
            /// Accepts [`SessionsReadPersistedEventsOptions`], including inputs added after [`SessionsReadPersistedEventsRequest`].
        }
        experimental(rpc) pub async fn read_persisted_events_with_options(&self, params: SessionsReadPersistedEventsOptions) -> Result<EventsReadResult, Error> => "sessions.readPersistedEvents";

        /// Reads one binary asset that a local session's history references by assetId, such as a reference returned by session.eventLog.read or sessions.readPersistedEvents with binaryReferences 'keep', without creating, resuming, or activating the session. An active session answers from its asset registry and stored history; otherwise, or when the active session cannot answer, the runtime reads the persisted journal, including archived predecessor journals that still exist and checkpoint copies that outlived a deleted predecessor. The result omits the asset when the history holds no usable record with this id. A missing or unreadable journal is an RPC error, like sessions.readPersistedEvents. An inactive read may scan the whole persisted history. It opens the journal from the same limited pool as sessions.readPersistedEvents snapshots, but never evicts an idle snapshot to do so: when the pool is full it fails with the same capacity error, and the caller can retry after an active read finishes or an idle snapshot expires.
        params "Session and content-addressed id of a binary asset to read from its persisted history."
        returns "The requested binary asset, when the session's history holds a usable copy of it."
        experimental(rpc) pub async fn read_binary_asset(&self, params: SessionsReadBinaryAssetRequest) -> Result<SessionsReadBinaryAssetResult, Error> => "sessions.readBinaryAsset";

        /// Finds the local session bound to a GitHub task ID, if any.
        params "GitHub task ID to look up."
        returns "ID of the local session bound to the given GitHub task, or omitted when none."
        experimental(rpc) pub async fn find_by_task_id(&self, params: SessionsFindByTaskIDRequest) -> Result<SessionsFindByTaskIDResult, Error> => "sessions.findByTaskId";

        /// Resolves a UUID prefix to a unique session ID, if exactly one session matches.
        params "UUID prefix to resolve to a unique session ID."
        returns "Session ID matching the prefix, omitted when no unique match exists."
        experimental(rpc) pub async fn find_by_prefix(&self, params: SessionsFindByPrefixRequest) -> Result<SessionsFindByPrefixResult, Error> => "sessions.findByPrefix";

        /// Finds all exact friendly-name candidates in the configured or explicitly selected local session profile without opening sessions or reading history. Matches persisted workspace names, not deprecated summaries. Unreadable or malformed candidate metadata is skipped. A missing store returns no matches; other store enumeration errors fail the request.
        params "Friendly name to find in the configured or explicitly selected session profile."
        returns "All local persisted name candidates, including candidates without resumable history."
        experimental(rpc) pub async fn find_by_name(&self, params: SessionsFindByNameRequest) -> Result<SessionsFindByNameResult, Error> => "sessions.findByName";

        /// Returns the most-relevant prior session for a given working-directory context.
        params "Optional working-directory context used to score session relevance."
        returns "Most-relevant session ID for the supplied context, or omitted when no sessions exist."
        experimental(rpc) pub async fn get_last_for_context(&self, params: SessionsGetLastForContextRequest) -> Result<SessionsGetLastForContextResult, Error> => "sessions.getLastForContext";

        /// Checks whether a local session's persisted event-log path exists, including an empty log, without opening the session or scanning the session catalog. Hosts use this to prefer an exact local session over a remote task or a UUID-prefix lookup. Metadata-only sessions without a log return false.
        params "Local session whose persisted event-log presence to check without opening or scanning it."
        returns "Whether the local session has a persisted event-log path, including an empty log."
        experimental(rpc) pub async fn has_events(&self, params: SessionsHasEventsRequest) -> Result<SessionsHasEventsResult, Error> => "sessions.hasEvents";

        /// Returns the on-disk byte size of each session's workspace directory.
        returns "Map of sessionId -> on-disk size in bytes for each session's workspace directory."
        experimental(rpc) pub async fn get_sizes(&self) -> Result<SessionSizes, Error> => "sessions.getSizes";

        /// Returns the subset of the supplied session IDs that are currently held by another running process.
        params "Session IDs to test for live in-use locks."
        returns "Session IDs from the input set that are currently in use by another process."
        experimental(rpc) pub async fn check_in_use(&self, params: SessionsCheckInUseRequest) -> Result<SessionsCheckInUseResult, Error> => "sessions.checkInUse";

        /// Closes a session: emits shutdown, flushes pending events, releases the in-use lock, and disposes the active session.
        params "Session ID to close."
        returns "Closes a session: emits shutdown, flushes pending events to disk, releases the in-use lock, disposes the active session. Idempotent: succeeds even if the session is not currently active."
        experimental(rpc) pub async fn close(&self, params: SessionsCloseRequest) -> Result<SessionsCloseResult, Error> => "sessions.close";

        /// Closes, deactivates, and deletes a set of sessions, returning the bytes freed per session.
        params "Session IDs to close, deactivate, and delete from disk."
        returns "Map of sessionId -> bytes freed by removing the session's workspace directory."
        experimental(rpc) pub async fn bulk_delete(&self, params: SessionsBulkDeleteRequest) -> Result<SessionBulkDeleteResult, Error> => "sessions.bulkDelete";

        /// Deletes sessions older than the given threshold, with optional dry-run and exclusion list.
        params "Age threshold and optional flags controlling which old sessions are pruned (or simulated when dryRun is true)."
        returns "Outcome of the prune operation: deleted IDs, dry-run candidates, skipped IDs, total bytes freed, and the dry-run flag."
        experimental(rpc) pub async fn prune_old(&self, params: SessionsPruneOldRequest) -> Result<SessionPruneResult, Error> => "sessions.pruneOld";

        /// Flushes a session's pending events to disk.
        params "Session ID whose pending events should be flushed to disk."
        returns "Flush a session's pending events to disk. No-op when no writer exists for the session (e.g., already closed)."
        experimental(rpc) pub async fn save(&self, params: SessionsSaveRequest) -> Result<SessionsSaveResult, Error> => "sessions.save";

        /// Flushes a session's pending events to disk.
        params "Session ID whose pending events should be flushed to disk."
        returns "Flush a session's pending events to disk. No-op when no writer exists for the session (e.g., already closed)."
        notes {
            ///
            /// Accepts [`SessionsSaveOptions`], including inputs added after [`SessionsSaveRequest`].
        }
        experimental(rpc) pub async fn save_with_options(&self, params: SessionsSaveOptions) -> Result<SessionsSaveResult, Error> => "sessions.save";

        /// Releases the in-use lock held by this process for a session.
        params "Session ID whose in-use lock should be released."
        returns "Release the in-use lock held by this process for the given session. No-op when this process does not currently hold a lock for the session."
        experimental(rpc) pub async fn release_lock(&self, params: SessionsReleaseLockRequest) -> Result<SessionsReleaseLockResult, Error> => "sessions.releaseLock";

        /// Backfills missing summary and context fields on the supplied session metadata records.
        params "Session metadata records to enrich with summary and context information."
        returns "The enriched metadata records, with summary and context fields backfilled where available. Sessions confirmed empty and unnamed are omitted."
        experimental(rpc) pub async fn enrich_metadata(&self, params: SessionsEnrichMetadataRequest) -> Result<SessionEnrichMetadataResult, Error> => "sessions.enrichMetadata";

        /// Reloads user, plugin, and (optionally) repo hooks on the active session.
        params "Active session ID and an optional flag for deferring repo-level hooks until folder trust."
        returns "Reload all hooks (user, plugin, optionally repo) and apply them to the active session. Call after installing or removing plugins so their hooks take effect immediately. No-op when no active session matches the given sessionId."
        experimental(rpc) pub async fn reload_plugin_hooks(&self, params: SessionsReloadPluginHooksRequest) -> Result<SessionsReloadPluginHooksResult, Error> => "sessions.reloadPluginHooks";

        /// Reloads user, plugin, and (optionally) repo hooks on the active session.
        params "Active session ID and an optional flag for deferring repo-level hooks until folder trust."
        returns "Reload all hooks (user, plugin, optionally repo) and apply them to the active session. Call after installing or removing plugins so their hooks take effect immediately. No-op when no active session matches the given sessionId."
        notes {
            ///
            /// Accepts [`SessionsReloadPluginHooksOptions`], including inputs added after [`SessionsReloadPluginHooksRequest`].
        }
        experimental(rpc) pub async fn reload_plugin_hooks_with_options(&self, params: SessionsReloadPluginHooksOptions) -> Result<SessionsReloadPluginHooksResult, Error> => "sessions.reloadPluginHooks";

        /// Loads previously-deferred repo-level hooks on the active session, returning queued startup prompts.
        params "Active session ID whose deferred repo-level hooks should be loaded."
        returns "Queued repo-level startup prompts and the total hook command count after loading."
        experimental(rpc) pub async fn load_deferred_repo_hooks(&self, params: SessionsLoadDeferredRepoHooksRequest) -> Result<SessionLoadDeferredRepoHooksResult, Error> => "sessions.loadDeferredRepoHooks";

        /// Replaces the manager-wide additional plugins registered with the session manager.
        params "Manager-wide additional plugins to register; replaces any previously-configured set."
        returns "Replace the manager-wide additional plugins. New session creations and subsequent hook reloads see the new set; already-running sessions keep their existing hook installation until the next reload."
        experimental(rpc) pub async fn set_additional_plugins(&self, params: SessionsSetAdditionalPluginsRequest) -> Result<SessionsSetAdditionalPluginsResult, Error> => "sessions.setAdditionalPlugins";

        /// Attaches the runtime-managed remote-control singleton to a session, awaiting initial setup. If remote control is already attached to a different session, the singleton is transferred (preserving the underlying Mission Control connection). Returns the final status.
        params "Parameters for attaching the remote-control singleton to a session."
        returns "Wrapper for the singleton's current status."
        experimental(rpc) pub async fn start_remote_control(&self, params: SessionsStartRemoteControlRequest) -> Result<RemoteControlStatusResult, Error> => "sessions.startRemoteControl";

        /// Atomically rebinds the remote-control singleton to a different session, preserving the underlying Mission Control connection. When `expectedFromSessionId` is provided and does not match the singleton's current `attachedSessionId`, the transfer is rejected with `transferred: false` and the current status is returned unchanged.
        params "Parameters for atomically rebinding the remote-control singleton."
        returns "Outcome of a transferRemoteControl call."
        experimental(rpc) pub async fn transfer_remote_control(&self, params: SessionsTransferRemoteControlRequest) -> Result<RemoteControlTransferResult, Error> => "sessions.transferRemoteControl";

        /// Patches the steering state of the active remote-control singleton. When remote control is off, this is a no-op and the off status is returned. Today only `enabled: true` is actionable on the underlying exporter; passing `false` is reserved for future use.
        params "Patch for the singleton's steering state."
        returns "Wrapper for the singleton's current status."
        experimental(rpc) pub async fn set_remote_control_steering(&self, params: SessionsSetRemoteControlSteeringRequest) -> Result<RemoteControlStatusResult, Error> => "sessions.setRemoteControlSteering";

        /// Stops the remote-control singleton. When `expectedSessionId` is provided and does not match the singleton's current `attachedSessionId`, the stop is rejected with `stopped: false` and the current status is returned unchanged (unless `force` is set, in which case the singleton is unconditionally torn down).
        returns "Outcome of a stopRemoteControl call."
        experimental(rpc) pub async fn stop_remote_control(&self) -> Result<RemoteControlStopResult, Error> => "sessions.stopRemoteControl";

        /// Stops the remote-control singleton. When `expectedSessionId` is provided and does not match the singleton's current `attachedSessionId`, the stop is rejected with `stopped: false` and the current status is returned unchanged (unless `force` is set, in which case the singleton is unconditionally torn down).
        params "Parameters for stopping the remote-control singleton."
        returns "Outcome of a stopRemoteControl call."
        experimental(rpc) pub async fn stop_remote_control_with_params(&self, params: SessionsStopRemoteControlRequest) -> Result<RemoteControlStopResult, Error> => "sessions.stopRemoteControl";

        /// Returns the current state of the remote-control singleton, including the attached session id and frontend URL when active.
        returns "Wrapper for the singleton's current status."
        experimental(rpc) pub async fn get_remote_control_status(&self) -> Result<RemoteControlStatusResult, Error> => "sessions.getRemoteControlStatus";

    }

    ClientRpcShell {
        /// Filters the supplied host environment with the runtime's mandatory interactive-shell credential and telemetry exclusions, adds Git hardening, and removes any extra names the host supplies. An IDE terminal host or an in-process CLI uses this before launching an inherited terminal. The result derives only from the caller's supplied environment, never the runtime process environment.
        params "Caller-owned environment to filter under the runtime's interactive-shell credential policy."
        returns "Filtered caller environment with the runtime's Git hardening applied; never includes the runtime process environment."
        experimental(rpc) pub async fn build_interactive_environment(&self, params: ShellBuildInteractiveEnvironmentRequest) -> Result<ShellBuildInteractiveEnvironmentResult, Error> => "shell.buildInteractiveEnvironment";

    }

    ClientRpcSkills {
        /// Plans installation of a verified Agent Finder Skill candidate without writing files. The returned review is safe to present to a user and installing always leaves the Skill disabled until separately enabled.
        params "Side-effect-free planning of one verified Agent Finder Skill candidate."
        returns "Skill installation management result with the honoured contract, or a typed refusal."
        experimental(rpc) pub async fn plan_install(&self, params: SkillPlanInstallRequest) -> Result<SkillInstallationManagementResult, Error> => "skills.planInstall";

        /// Consumes one verified Skill installation plan, requests explicit human consent through installations.confirm on the original connection, then revalidates and installs the Skill disabled.
        params "Applies exactly one retained verified Skill installation plan."
        returns "Skill installation result with the honoured contract, or a typed request/negotiation refusal."
        experimental(rpc) pub async fn apply_install(&self, params: SkillApplyInstallRequest) -> Result<SkillInstallationResult, Error> => "skills.applyInstall";

        /// Prepares a read-only removal plan for an owned verified Agent Finder Skill installation. Uninstall planning is never gated by the Skill-install feature flag.
        params "Read-only preparation of one owned Skill removal under fresh selected-session authority."
        returns "Skill installation management result with the honoured contract, or a typed refusal."
        experimental(rpc) pub async fn plan_uninstall(&self, params: SkillPlanUninstallRequest) -> Result<SkillInstallationManagementResult, Error> => "skills.planUninstall";

        /// Consumes an owned Skill removal plan, requests explicit human consent through installations.confirm, refuses drift, and removes the exact owned files through quarantine.
        params "One-use application of the exact retained Skill removal plan."
        returns "Skill installation result with the honoured contract, or a typed request/negotiation refusal."
        experimental(rpc) pub async fn apply_uninstall(&self, params: SkillApplyUninstallRequest) -> Result<SkillInstallationResult, Error> => "skills.applyUninstall";

        /// Loads complete local skill definitions for editor previews and inline expansion. The runtime resolves configured sources, plugin activation, trust, and cache invalidation. Explicit source inputs support clients with their own discovery scope.
        params "Local discovery options. The runtime owns configuration, parsing, and caches."
        returns "Parsed definitions and source diagnostics from one canonical runtime load."
        experimental(rpc) pub async fn load(&self, params: SkillsLoadRequest) -> Result<SkillsLoadResult, Error> => "skills.load";

        /// Invalidates the runtime's parsed skill cache and returns its new generation. The next load reads source definitions again.
        returns "Current runtime skill cache generation."
        experimental(rpc) pub async fn invalidate(&self) -> Result<SkillsCacheGeneration, Error> => "skills.invalidate";

        /// Reads the runtime's skill cache generation without scanning source directories.
        returns "Current runtime skill cache generation."
        experimental(rpc) pub async fn get_cache_generation(&self) -> Result<SkillsCacheGeneration, Error> => "skills.getCacheGeneration";

        /// Discovers skills across global and project sources.
        params "Optional project paths and additional skill directories to include in discovery."
        returns "Skills discovered across global and project sources."
        experimental(rpc) pub async fn discover(&self, params: SkillsDiscoverRequest) -> Result<ServerSkillList, Error> => "skills.discover";

        /// Discovers skills across global and project sources.
        params "Optional project paths and additional skill directories to include in discovery."
        returns "Skills discovered across global and project sources."
        notes {
            ///
            /// Accepts [`SkillsDiscoverOptions`], including inputs added after [`SkillsDiscoverRequest`].
        }
        experimental(rpc) pub async fn discover_with_options(&self, params: SkillsDiscoverOptions) -> Result<ServerSkillList, Error> => "skills.discover";

        /// Returns the canonical directories where a client may create skills that the runtime will recognize, including ones that do not exist yet. Project directories become active once created.
        params "Optional project paths to enumerate."
        returns "Canonical locations where skills can be created so the runtime will recognize them."
        experimental(rpc) pub async fn get_discovery_paths(&self, params: SkillsGetDiscoveryPathsRequest) -> Result<SkillDiscoveryPathList, Error> => "skills.getDiscoveryPaths";

        /// Returns the canonical directories where a client may create skills that the runtime will recognize, including ones that do not exist yet. Project directories become active once created.
        params "Optional project paths to enumerate."
        returns "Canonical locations where skills can be created so the runtime will recognize them."
        notes {
            ///
            /// Accepts [`SkillsGetDiscoveryPathsOptions`], including inputs added after [`SkillsGetDiscoveryPathsRequest`].
        }
        experimental(rpc) pub async fn get_discovery_paths_with_options(&self, params: SkillsGetDiscoveryPathsOptions) -> Result<SkillDiscoveryPathList, Error> => "skills.getDiscoveryPaths";

        /// Installs a user-selected HTTPS or local skill file into personal or project storage, or registers a local discovery directory. This direct-source operation preserves source installation behavior; it does not accept or replace verified catalog plans, request catalog confirmation, or change skill enablement. The caller persists the returned discovery directories.
        params "Installs a user-selected skill source without catalog plan semantics."
        returns "Result of direct source installation. Catalog consent and defaults remain separate."
        experimental(rpc) pub async fn install_source(&self, params: SkillsInstallSourceRequest) -> Result<SkillsInstallSourceResult, Error> => "skills.installSource";

        /// Removes a directly installed local skill or unregisters a discovery directory without deleting its contents. Directory removal needs no skill inventory. Other targets return needs-inventory without mutation when inventory is absent. This operation preserves direct-source ownership rules and does not replace receipt-backed verified uninstall plans or their consent. The caller persists returned discovery directories and manages disabled settings.
        params "Removes a user-selected source without changing verified catalog removal."
        returns "Direct removal or a request for the inventory needed to resolve a file."
        experimental(rpc) pub async fn remove_source(&self, params: SkillsRemoveSourceRequest) -> Result<SkillsRemoveSourceOutcome, Error> => "skills.removeSource";

    }

    ClientRpcSkillsConfig {
        /// Replaces the global list of disabled skills.
        params "Skill names to mark as disabled in global configuration, replacing any previous list."
        experimental(rpc) pub async fn set_disabled_skills(&self, params: SkillsConfigSetDisabledSkillsRequest) -> Result<(), Error> => "skills.config.setDisabledSkills", discard serde::de::IgnoredAny;

        /// Atomically adds or removes one skill from the disabled list.
        params "Adds or removes a single skill from the global disabled list, leaving every other entry untouched."
        experimental(rpc) pub async fn set_skill_disabled(&self, params: SkillsConfigSetSkillDisabledRequest) -> Result<(), Error> => "skills.config.setSkillDisabled", discard serde::de::IgnoredAny;

        /// Atomically adds or removes one skill from the disabled list.
        params "Adds or removes a single skill from the global disabled list, leaving every other entry untouched."
        notes {
            ///
            /// Accepts [`SkillsConfigSetSkillDisabledOptions`], including inputs added after [`SkillsConfigSetSkillDisabledRequest`].
        }
        experimental(rpc) pub async fn set_skill_disabled_with_options(&self, params: SkillsConfigSetSkillDisabledOptions) -> Result<(), Error> => "skills.config.setSkillDisabled", discard serde::de::IgnoredAny;

    }

    ClientRpcSkillsInstallations {
        /// Lists owned verified Agent Finder Skill installations for the selected existing session. Listing is never gated by the Skill-install feature flag.
        params "Inventory request under an explicitly selected existing session."
        returns "Skill installation management result with the honoured contract, or a typed refusal."
        experimental(rpc) pub async fn list(&self, params: SkillInstallationsRequest) -> Result<SkillInstallationManagementResult, Error> => "skills.installations.list";

        /// Reconciles interrupted owned Skill installation work for the selected existing session, then inspects owned inventory. Recovery is never gated by the Skill-install feature flag.
        params "Inventory request under an explicitly selected existing session."
        returns "Skill installation management result with the honoured contract, or a typed refusal."
        experimental(rpc) pub async fn recover(&self, params: SkillInstallationsRequest) -> Result<SkillInstallationManagementResult, Error> => "skills.installations.recover";

        /// Inspects a known Skill installation operation on its original runtime connection. Status is never gated by the Skill-install feature flag.
        params "Existing-operation control. A new session selector is deliberately not accepted."
        returns "Skill installation management result with the honoured contract, or a typed refusal."
        experimental(rpc) pub async fn status(&self, params: SkillInstallationOperationRequest) -> Result<SkillInstallationManagementResult, Error> => "skills.installations.status";

        /// Requests cancellation of a known Skill installation operation before commit. Already-started durable work requires recovery instead of silent replay.
        params "Existing-operation control. A new session selector is deliberately not accepted."
        returns "Skill installation management result with the honoured contract, or a typed refusal."
        experimental(rpc) pub async fn cancel(&self, params: SkillInstallationOperationRequest) -> Result<SkillInstallationManagementResult, Error> => "skills.installations.cancel";

        /// Atomically persists enablement for one owned Agent Finder Skill and reconciles the selected bound session. Enablement is installation-scoped by receipt identity and is never gated by the Skill-install feature flag.
        params "Persisted enablement update for one owned Skill installation."
        returns "Skill installation management result with the honoured contract, or a typed refusal."
        experimental(rpc) pub async fn set_enabled(&self, params: SkillSetEnabledRequest) -> Result<SkillInstallationManagementResult, Error> => "skills.installations.setEnabled";

    }

    ClientRpcTaskAnalytics {
        /// Classifies a recorded Copilot or ATIF trajectory using the runtime's production analytics pipeline. No conversation session is required or created, archived tools are never executed, and classification telemetry is not emitted. Calling this method explicitly requests model processing of retained trajectory content through the connection's GitHub CAPI credentials, independently of background telemetry consent; BYOK endpoints are not used. Callers must authorize that processing and validate archive provenance. Content is not automatically redacted or sanitized for prompt injection. Model-derived results can be manipulated by trajectory content and must not be used as authorization or security decisions.
        params "Retrospectively classify a recorded Copilot or ATIF trajectory without a conversation session. Explicitly requests model processing through the connection's GitHub CAPI credentials, independently of background telemetry consent, not through BYOK endpoints. Callers must be authorized to send the supplied content for analysis. Does not execute archived tools, append conversation history, or emit classification telemetry."
        returns "Categorical retrospective measurements of the supplied trajectory, not verification that its claims are true. Model-derived classifications can be inaccurate or manipulated by adversarial content. Treat them as untrusted measurements; independently validate results used for consequential decisions and never use them as authorization or security decisions."
        experimental(rpc) pub async fn classify_trajectory(&self, params: TaskAnalyticsClassifyTrajectoryRequest) -> Result<TaskAnalyticsClassifyTrajectoryResult, Error> => "taskAnalytics.classifyTrajectory";

    }

    ClientRpcTools {
        /// Lists built-in tools available for a model.
        params "Optional model identifier whose tool overrides should be applied to the listing."
        returns "Built-in tools available for the requested model, with their parameters and instructions."
        experimental(rpc) pub async fn list(&self, params: ToolsListRequest) -> Result<ToolList, Error> => "tools.list";

    }

    ClientRpcUserSettings {
        /// Lists every known user setting from settings.json, each with its effective value, its default, and whether it is at the default — so settings the user has never set still appear with their default value. Does not include repository- or enterprise-managed overrides that the runtime layers on top at session time.
        returns "Per-key metadata for every known user setting in settings.json, including settings left at their default. Excludes repository- and enterprise-managed overrides."
        experimental(rpc) pub async fn get(&self) -> Result<UserSettingsGetResult, Error> => "user.settings.get";

        /// Writes one or more user settings to settings.json, replacing each provided top-level key. A key whose value is null is removed.
        params "Partial user settings to write to settings.json. Each top-level key is written individually, replacing the existing value; a key whose value is null is removed."
        experimental(rpc) pub async fn set(&self, params: UserSettingsSetRequest) -> Result<(), Error> => "user.settings.set", discard serde::de::IgnoredAny;

        /// Validates one top-level setting subtree and writes just that key to settings.json as a single step. Doing both here closes the race a caller cannot close itself: between a separate preflight read and the write, the file may change. Rewriting only the touched key keeps legacy siblings out of settings.json. Answers a status rather than failing, so a validation problem and a write problem stay distinguishable.
        params "A single top-level setting subtree to validate and write."
        returns "Outcome of validating and writing one top-level setting subtree."
        experimental(rpc) pub(crate) async fn apply_top_key(&self, params: UserSettingsApplyTopKeyRequest) -> Result<UserSettingsApplyTopKeyResult, Error> => "user.settings.applyTopKey";

    }

}

/// Typed view over a [`crate::session::Session`]'s RPC namespace.
#[derive(Clone, Copy)]
pub struct SessionRpc<'a> {
    pub(crate) session: &'a dyn SessionRpcTarget,
}

rpc_children! { SessionRpc<'a>, session: dyn SessionRpcTarget;
    pub fn account(&self) -> SessionRpcAccount<'a> = "session.account.*";
    pub fn agent(&self) -> SessionRpcAgent<'a> = "session.agent.*";
    pub fn autopilot_objective(&self) -> SessionRpcAutopilotObjective<'a> = "session.autopilotObjective.*";
    pub fn canvas(&self) -> SessionRpcCanvas<'a> = "session.canvas.*";
    pub fn commands(&self) -> SessionRpcCommands<'a> = "session.commands.*";
    pub fn completions(&self) -> SessionRpcCompletions<'a> = "session.completions.*";
    pub fn connectors(&self) -> SessionRpcConnectors<'a> = "session.connectors.*";
    pub fn content_exclusion(&self) -> SessionRpcContentExclusion<'a> = "session.contentExclusion.*";
    pub fn customizations(&self) -> SessionRpcCustomizations<'a> = "session.customizations.*";
    pub fn debug(&self) -> SessionRpcDebug<'a> = "session.debug.*";
    pub fn diagnostics(&self) -> SessionRpcDiagnostics<'a> = "session.diagnostics.*";
    pub fn dynamic_context(&self) -> SessionRpcDynamicContext<'a> = "session.dynamicContext.*";
    pub fn event_log(&self) -> SessionRpcEventLog<'a> = "session.eventLog.*";
    pub fn extensions(&self) -> SessionRpcExtensions<'a> = "session.extensions.*";
    pub fn feature_flags(&self) -> SessionRpcFeatureFlags<'a> = "session.featureFlags.*";
    pub fn fleet(&self) -> SessionRpcFleet<'a> = "session.fleet.*";
    pub fn git_hub_auth(&self) -> SessionRpcGitHubAuth<'a> = "session.gitHubAuth.*";
    pub fn history(&self) -> SessionRpcHistory<'a> = "session.history.*";
    pub fn index(&self) -> SessionRpcIndex<'a> = "session.index.*";
    pub fn instructions(&self) -> SessionRpcInstructions<'a> = "session.instructions.*";
    pub fn limit_prediction(&self) -> SessionRpcLimitPrediction<'a> = "session.limitPrediction.*";
    pub fn lsp(&self) -> SessionRpcLsp<'a> = "session.lsp.*";
    pub fn managed_settings(&self) -> SessionRpcManagedSettings<'a> = "session.managedSettings.*";
    pub fn management(&self) -> SessionRpcManagement<'a> = "session.management.*";
    pub fn mcp(&self) -> SessionRpcMcp<'a> = "session.mcp.*";
    pub fn memory(&self) -> SessionRpcMemory<'a> = "session.memory.*";
    pub fn metadata(&self) -> SessionRpcMetadata<'a> = "session.metadata.*";
    pub fn mode(&self) -> SessionRpcMode<'a> = "session.mode.*";
    pub fn model(&self) -> SessionRpcModel<'a> = "session.model.*";
    pub fn name(&self) -> SessionRpcName<'a> = "session.name.*";
    pub fn next_action_prediction(&self) -> SessionRpcNextActionPrediction<'a> = "session.nextActionPrediction.*";
    pub fn options(&self) -> SessionRpcOptions<'a> = "session.options.*";
    pub fn permissions(&self) -> SessionRpcPermissions<'a> = "session.permissions.*";
    pub fn plan(&self) -> SessionRpcPlan<'a> = "session.plan.*";
    pub fn plugins(&self) -> SessionRpcPlugins<'a> = "session.plugins.*";
    pub fn provider(&self) -> SessionRpcProvider<'a> = "session.provider.*";
    pub fn providers(&self) -> SessionRpcProviders<'a> = "session.providers.*";
    pub fn queue(&self) -> SessionRpcQueue<'a> = "session.queue.*";
    pub fn remote(&self) -> SessionRpcRemote<'a> = "session.remote.*";
    pub fn sandbox(&self) -> SessionRpcSandbox<'a> = "session.sandbox.*";
    pub fn schedule(&self) -> SessionRpcSchedule<'a> = "session.schedule.*";
    pub fn shell(&self) -> SessionRpcShell<'a> = "session.shell.*";
    pub fn skills(&self) -> SessionRpcSkills<'a> = "session.skills.*";
    pub fn tasks(&self) -> SessionRpcTasks<'a> = "session.tasks.*";
    pub fn telemetry(&self) -> SessionRpcTelemetry<'a> = "session.telemetry.*";
    pub fn tools(&self) -> SessionRpcTools<'a> = "session.tools.*";
    pub fn ui(&self) -> SessionRpcUi<'a> = "session.ui.*";
    pub fn usage(&self) -> SessionRpcUsage<'a> = "session.usage.*";
    pub fn visibility(&self) -> SessionRpcVisibility<'a> = "session.visibility.*";
    pub fn workflow(&self) -> SessionRpcWorkflow<'a> = "session.workflow.*";
    pub fn workspaces(&self) -> SessionRpcWorkspaces<'a> = "session.workspaces.*";
}

rpc_children! { SessionRpcCanvas<'a>, session: dyn SessionRpcTarget;
    pub fn action(&self) -> SessionRpcCanvasAction<'a> = "session.canvas.action.*";
}

rpc_children! { SessionRpcMcp<'a>, session: dyn SessionRpcTarget;
    pub fn apps(&self) -> SessionRpcMcpApps<'a> = "session.mcp.apps.*";
    pub fn headers(&self) -> SessionRpcMcpHeaders<'a> = "session.mcp.headers.*";
    pub fn ide(&self) -> SessionRpcMcpIde<'a> = "session.mcp.ide.*";
    pub fn oauth(&self) -> SessionRpcMcpOauth<'a> = "session.mcp.oauth.*";
    pub fn prompts(&self) -> SessionRpcMcpPrompts<'a> = "session.mcp.prompts.*";
    pub fn resources(&self) -> SessionRpcMcpResources<'a> = "session.mcp.resources.*";
}

rpc_children! { SessionRpcPermissions<'a>, session: dyn SessionRpcTarget;
    pub fn additional_directories(&self) -> SessionRpcPermissionsAdditionalDirectories<'a> = "session.permissions.additionalDirectories.*";
    pub fn folder_trust(&self) -> SessionRpcPermissionsFolderTrust<'a> = "session.permissions.folderTrust.*";
    pub fn locations(&self) -> SessionRpcPermissionsLocations<'a> = "session.permissions.locations.*";
    pub fn paths(&self) -> SessionRpcPermissionsPaths<'a> = "session.permissions.paths.*";
    pub fn urls(&self) -> SessionRpcPermissionsUrls<'a> = "session.permissions.urls.*";
}

rpc_children! { SessionRpcPlugins<'a>, session: dyn SessionRpcTarget;
    pub fn marketplaces(&self) -> SessionRpcPluginsMarketplaces<'a> = "session.plugins.marketplaces.*";
}

rpc_children! { SessionRpcProviders<'a>, session: dyn SessionRpcTarget;
    pub fn models(&self) -> SessionRpcProvidersModels<'a> = "session.providers.models.*";
}

rpc_children! { SessionRpcWorkflow<'a>, session: dyn SessionRpcTarget;
    pub fn journal(&self) -> SessionRpcWorkflowJournal<'a> = "session.workflow.journal.*";
}

rpc_methods! { call_session(session);
    SessionRpc {
        /// Suspends the session while preserving persisted state for later resume.
        experimental(rpc) pub async fn suspend(&self) -> Result<(), Error> => "session.suspend", discard serde::de::IgnoredAny;

        /// Suspends the session while preserving persisted state for later resume.
        params "Options for suspending a session."
        experimental(rpc) pub async fn suspend_with_params(&self, params: SessionSuspendRequest) -> Result<(), Error> => "session.suspend", discard serde::de::IgnoredAny;

        /// Sends a user message to the session and returns its message ID.
        params "Parameters for sending a user message to the session"
        returns "Result of sending a user message"
        experimental(rpc) pub async fn send(&self, params: SendRequest) -> Result<SendResult, Error> => "session.send";

        /// Sends a user message to the session and returns its message ID.
        params "Parameters for sending a user message to the session"
        returns "Result of sending a user message"
        notes {
            ///
            /// Accepts [`SendOptions`], including inputs added after [`SendRequest`].
        }
        experimental(rpc) pub async fn send_with_options(&self, params: SendOptions) -> Result<SendResult, Error> => "session.send";

        /// Appends messages in order and runs one agent turn over the resulting history. An empty batch runs over existing history. The owning in-process SDK host may mix user prompts with system and developer instructions on supported BYOK routes: OpenAI Chat Completions and Responses, Anthropic Messages, and Gemini Interactions. Instructions are stored in history unless their `lifetime` is `turn`, which limits them to the turn the batch starts. Mixed batches require at least one user prompt and cannot steer an in-flight turn. Remote-backed (Mission Control) sessions do not support this method.
        params "Parameters for submitting an ordered batch of messages in a single turn. Remote-backed (Mission Control) sessions do not support this method and will return an error."
        returns "Result of sending an ordered batch of messages"
        experimental(rpc) pub async fn send_messages(&self, params: SendMessagesRequest) -> Result<SendMessagesResult, Error> => "session.sendMessages";

        /// Appends messages in order and runs one agent turn over the resulting history. An empty batch runs over existing history. The owning in-process SDK host may mix user prompts with system and developer instructions on supported BYOK routes: OpenAI Chat Completions and Responses, Anthropic Messages, and Gemini Interactions. Instructions are stored in history unless their `lifetime` is `turn`, which limits them to the turn the batch starts. Mixed batches require at least one user prompt and cannot steer an in-flight turn. Remote-backed (Mission Control) sessions do not support this method.
        params "Parameters for submitting an ordered batch of messages in a single turn. Remote-backed (Mission Control) sessions do not support this method and will return an error."
        returns "Result of sending an ordered batch of messages"
        notes {
            ///
            /// Accepts [`SendMessagesOptions`], including inputs added after [`SendMessagesRequest`].
        }
        experimental(rpc) pub async fn send_messages_with_options(&self, params: SendMessagesOptions) -> Result<SendMessagesResult, Error> => "session.sendMessages";

        /// Aborts the current agent turn.
        params "Parameters for aborting the current turn"
        returns "Result of aborting the current turn"
        experimental(rpc) pub async fn abort(&self, params: AbortRequest) -> Result<AbortResult, Error> => "session.abort";

        /// Escalates the current or most recent Auto/Fusion turn to a stronger pre-minted model or plan, aborting it if running, and dispatches a continuation handoff turn.
        params "Parameters for escalating the current or most recent Auto/Fusion turn to a stronger pre-minted model or plan (Escalate & Fix)."
        returns "Result of escalating a session turn to a stronger model or Fusion plan (Escalate & Fix)."
        experimental(rpc) pub async fn escalate(&self, params: EscalateRequest) -> Result<EscalateResult, Error> => "session.escalate";

        /// Interrupts the current main agent turn while leaving running background work (subagents, sidekicks, and promoted attached shells) alive. No-op when the main loop is not processing.
        params "Parameters for interrupting the main agent turn."
        returns "Result of interrupting the main agent turn."
        experimental(rpc) pub async fn interrupt_main_turn(&self, params: InterruptMainTurnRequest) -> Result<InterruptMainTurnResult, Error> => "session.interruptMainTurn";

        /// Cancels every running background agent (task-registry subagents plus sidekick agents) without interrupting the main agent loop. Stops attached background shells, including promoted shells, started by cancelled task-registry agents or their descendants. Detached shells and shells belonging to unrelated agents are left running.
        returns "The number of running background agents (task-registry agents) that were cancelled."
        experimental(rpc) pub async fn cancel_all_background_agents(&self) -> Result<SessionCancelAllBackgroundAgentsResult, Error> => "session.cancelAllBackgroundAgents";

        /// Shuts down the session and persists its final state. Awaits any deferred sessionEnd hooks before resolving so user-supplied hook scripts complete before the runtime tears down.
        params "Parameters for shutting down the session"
        experimental(rpc) pub async fn shutdown(&self, params: ShutdownRequest) -> Result<(), Error> => "session.shutdown", discard serde::de::IgnoredAny;

        /// Emits a user-visible session log event.
        params "Message text, optional severity level, persistence flag, optional follow-up URL, and optional tip."
        returns "Identifier of the session event that was emitted for the log message."
        experimental(rpc) pub async fn log(&self, params: LogRequest) -> Result<LogResult, Error> => "session.log";

    }

    SessionRpcAccount {
        /// Reads the session's already-selected account, or null when none is resolved. Does not discover or apply credentials.
        returns "The selected account, or null when none is active."
        experimental(rpc) pub async fn get_active(&self) -> Result<AccountGetActiveResult, Error> => "session.account.getActive";

        /// Gets validation errors from the most recent authentication attempt, not errors for a specific account.
        returns "Validation errors from the most recent authentication attempt."
        experimental(rpc) pub async fn last_errors(&self) -> Result<AuthValidationErrors, Error> => "session.account.lastErrors";

        /// Switches to an available saved account by accountId using its saved credentials. Does not select external credentials.
        params "Select a signed-in account for this session."
        experimental(rpc) pub async fn set_active(&self, params: AccountSetActiveRequest) -> Result<(), Error> => "session.account.setActive", discard serde::de::IgnoredAny;

        /// Logs out the session's active account without selecting a fallback. Removes runtime-owned credentials without deleting externally owned credentials. To remove another saved account, use account.logout.
        experimental(rpc) pub async fn logout(&self) -> Result<(), Error> => "session.account.logout", discard serde::de::IgnoredAny;

        /// Gets quota for the session's current inference account, including credentials owned by the session.
        returns "Current account quota, including the latest available readings from the provider."
        experimental(rpc) pub async fn get_quota(&self) -> Result<Quota, Error> => "session.account.getQuota";

        /// Gets quota for the session's current inference account, including credentials owned by the session.
        params "Read quota using the session's current account."
        returns "Current account quota, including the latest available readings from the provider."
        experimental(rpc) pub async fn get_quota_with_params(&self, params: SessionAccountGetQuotaRequest) -> Result<Quota, Error> => "session.account.getQuota";

    }

    SessionRpcAgent {
        /// Lists agents available to the session. Defaults to custom agents only; pass includeBuiltInAgents to include the effective built-in agents.
        returns "Agents available to the session."
        experimental(rpc) pub async fn list(&self) -> Result<AgentList, Error> => "session.agent.list";

        /// Lists agents available to the session. Defaults to custom agents only; pass includeBuiltInAgents to include the effective built-in agents.
        params "Controls whether built-in agents and authored prompt text are included."
        returns "Agents available to the session."
        experimental(rpc) pub async fn list_with_params(&self, params: AgentListRequest) -> Result<AgentList, Error> => "session.agent.list";

        /// Sets an in-memory authored prompt override for an available agent. For built-in agents, this replaces only the static base prompt while preserving runtime-owned dynamic prompt composition and behavior. The special `general-purpose` agent is not overrideable. Overrides are not persisted; resumed and forked sessions start without them, so the host must re-apply them.
        params "An in-memory authored prompt override for an available agent."
        experimental(rpc) pub async fn set_prompt(&self, params: AgentSetPromptRequest) -> Result<(), Error> => "session.agent.setPrompt", discard serde::de::IgnoredAny;

        /// Gets the currently selected custom agent for the session.
        returns "The currently selected custom agent, or null when using the default agent."
        experimental(rpc) pub async fn get_current(&self) -> Result<AgentGetCurrentResult, Error> => "session.agent.getCurrent";

        /// Selects a custom agent for subsequent turns in the session.
        params "Name of the custom agent to select for subsequent turns."
        returns "The newly selected custom agent."
        experimental(rpc) pub async fn select(&self, params: AgentSelectRequest) -> Result<AgentSelectResult, Error> => "session.agent.select";

        /// Clears the selected custom agent and returns the session to the default agent.
        experimental(rpc) pub async fn deselect(&self) -> Result<(), Error> => "session.agent.deselect", discard serde::de::IgnoredAny;

        /// Reloads custom agent definitions and returns the refreshed list.
        returns "Custom agents available to the session after reloading definitions from disk."
        experimental(rpc) pub async fn reload(&self) -> Result<AgentReloadResult, Error> => "session.agent.reload";

    }

    SessionRpcAutopilotObjective {
        /// Reads the current canonical autopilot objective state for this session.
        returns "Canonical runtime state for the session's current autopilot objective."
        experimental(rpc) pub async fn get_state(&self) -> Result<AutopilotObjectiveGetStateResult, Error> => "session.autopilotObjective.getState";

        /// Reads the current canonical autopilot objective state for this session.
        returns "Canonical runtime state for the session's current autopilot objective."
        notes {
            ///
            /// Retains additional response fields without changing [`Self::get_state`].
        }
        experimental(rpc) pub async fn get_state_details(&self) -> Result<crate::types::AutopilotObjectiveGetStateDetails, Error> => "session.autopilotObjective.getState";

        /// Sets whether completing or pausing this session's objective preserves autopilot mode. This in-memory preference defaults to true and must be reapplied when attaching a client.
        params "Client-resolved preference for retaining autopilot mode after objective completion or pause."
        experimental(rpc) pub async fn set_stay_in_autopilot(&self, params: AutopilotObjectiveSetStayInAutopilotRequest) -> Result<(), Error> => "session.autopilotObjective.setStayInAutopilot", discard serde::de::IgnoredAny;

    }

    SessionRpcCanvas {
        /// Lists canvases declared for the session.
        returns "Declared canvases available in this session."
        experimental(rpc) pub async fn list(&self) -> Result<CanvasList, Error> => "session.canvas.list";

        /// Lists currently open canvas instances for the live session.
        returns "Live open-canvas snapshot."
        experimental(rpc) pub async fn list_open(&self) -> Result<CanvasListOpenResult, Error> => "session.canvas.listOpen";

        /// Opens or focuses a canvas instance.
        params "Canvas open parameters."
        returns "Open canvas instance snapshot."
        experimental(rpc) pub async fn open(&self, params: CanvasOpenRequest) -> Result<OpenCanvasInstance, Error> => "session.canvas.open";

        /// Closes an open canvas instance.
        params "Canvas close parameters."
        experimental(rpc) pub async fn close(&self, params: CanvasCloseRequest) -> Result<(), Error> => "session.canvas.close", discard serde::de::IgnoredAny;

    }

    SessionRpcCanvasAction {
        /// Invokes an action on an open canvas instance.
        params "Canvas action invocation parameters."
        returns "Canvas action invocation result."
        experimental(rpc) pub async fn invoke(&self, params: CanvasActionInvokeRequest) -> Result<CanvasActionInvokeResult, Error> => "session.canvas.action.invoke";

    }

    SessionRpcCommands {
        /// Lists slash commands available in the session.
        returns "Slash commands available in the session, after applying any include/exclude filters."
        notes {
            ///
            /// Returns complete presentation metadata without changing the published command DTO.
        }
        experimental(rpc) pub async fn list_with_metadata(&self) -> Result<CommandListWithMetadata, Error> => "session.commands.list";

        /// Lists slash commands available in the session.
        params "Optional filters controlling which command sources to include in the listing."
        returns "Slash commands available in the session, after applying any include/exclude filters."
        notes {
            ///
            /// Applies source filters and returns complete presentation metadata.
        }
        experimental(rpc) pub async fn list_with_metadata_with_params(&self, params: CommandsListRequest) -> Result<CommandListWithMetadata, Error> => "session.commands.list";

        /// Lists slash commands available in the session.
        returns "Slash commands available in the session, after applying any include/exclude filters."
        experimental(rpc) pub async fn list(&self) -> Result<CommandList, Error> => "session.commands.list";

        /// Lists slash commands available in the session.
        params "Optional filters controlling which command sources to include in the listing."
        returns "Slash commands available in the session, after applying any include/exclude filters."
        experimental(rpc) pub async fn list_with_params(&self, params: CommandsListRequest) -> Result<CommandList, Error> => "session.commands.list";

        /// Invokes a slash command in the session.
        params "Slash command name and optional raw input string to invoke."
        returns "Result of invoking the slash command (text output, prompt to send to the agent, completion, or subcommand selection)."
        experimental(rpc) pub async fn invoke(&self, params: CommandsInvokeRequest) -> Result<SlashCommandInvocationResult, Error> => "session.commands.invoke";

        /// Reports completion of a pending client-handled slash command.
        params "Pending command request ID and an optional error if the client handler failed."
        returns "Indicates whether the pending client-handled command was completed successfully."
        experimental(rpc) pub async fn handle_pending_command(&self, params: CommandsHandlePendingCommandRequest) -> Result<CommandsHandlePendingCommandResult, Error> => "session.commands.handlePendingCommand";

        /// Executes a slash command synchronously and returns any error.
        params "Slash command name and argument string to execute synchronously."
        returns "Error message produced while executing the command, if any."
        experimental(rpc) pub async fn execute(&self, params: ExecuteCommandParams) -> Result<ExecuteCommandResult, Error> => "session.commands.execute";

        /// Enqueues a slash command for FIFO processing on the local session.
        params "Slash-prefixed command string to enqueue for FIFO processing."
        returns "Indicates whether the command was accepted into the local execution queue."
        experimental(rpc) pub async fn enqueue(&self, params: EnqueueCommandParams) -> Result<EnqueueCommandResult, Error> => "session.commands.enqueue";

        /// Reports whether the host actually executed a queued command and whether to continue processing.
        params "Queued-command request ID and the result indicating whether the host executed it (and whether to stop processing further queued commands)."
        returns "Indicates whether the queued-command response was matched to a pending request."
        experimental(rpc) pub async fn respond_to_queued_command(&self, params: CommandsRespondToQueuedCommandRequest) -> Result<CommandsRespondToQueuedCommandResult, Error> => "session.commands.respondToQueuedCommand";

    }

    SessionRpcCompletions {
        /// Gets the characters that should trigger host-driven completions for the session. Empty disables host-driven completions (e.g. local sessions, or a relay host that does not advertise them).
        returns "Characters that, when typed in the composer, should trigger a `completions.request`. Empty when the session has no host-driven completions (e.g. local sessions, or a relay host that does not advertise `completionTriggerCharacters`)."
        experimental(rpc) pub async fn get_trigger_characters(&self) -> Result<CompletionsGetTriggerCharactersResult, Error> => "session.completions.getTriggerCharacters";

        /// Requests host-driven completion items for the current composer input. Returns an empty list when the host has no items or does not support completions.
        params "Request host-driven completions for the current composer input."
        returns "Host-driven completion items for the current composer input. Empty when the host returns no items or does not support completions."
        experimental(rpc) pub async fn request(&self, params: CompletionsRequestRequest) -> Result<CompletionsRequestResult, Error> => "session.completions.request";

    }

    SessionRpcConnectors {
        /// Returns feature availability and bounded polling limits for the EXPERIMENTAL session connector API. This method never performs a Connector service request.
        returns "Feature detection and hard polling limits for the EXPERIMENTAL session connector API."
        experimental(rpc) pub async fn get_capabilities(&self) -> Result<ConnectorCapabilities, Error> => "session.connectors.getCapabilities";

        /// Returns the session account selection, or null.
        returns "Session account selection, or null."
        experimental(rpc) pub async fn get_account(&self) -> Result<ConnectorSessionAccountResult, Error> => "session.connectors.getAccount";

        /// Returns authoritative session Connector state from current availability, pinned account selection, cached catalog, and live MCP projection without performing a Connector service request.
        returns "Authoritative session connector state. Account IDs are opaque routing identifiers and credentials are never included."
        experimental(rpc) pub async fn get_status(&self) -> Result<ConnectorStatus, Error> => "session.connectors.getStatus";

        /// Returns the cached Connector catalog for the pinned opaque account selection, fetching it only when this session has no cached catalog.
        params "Pins a Connector operation to one host-owned GitHub account through its opaque selection ID. Provider tokens are never accepted."
        returns "Validated Connector catalog snapshot cached by the session."
        experimental(rpc) pub async fn list(&self, params: ConnectorAccountRequest) -> Result<ConnectorCatalogResult, Error> => "session.connectors.list";

        /// Refreshes and validates the Connector catalog for the pinned opaque account selection.
        params "Pins a Connector operation to one host-owned GitHub account through its opaque selection ID. Provider tokens are never accepted."
        returns "Validated Connector catalog snapshot cached by the session."
        experimental(rpc) pub async fn refresh(&self, params: ConnectorAccountRequest) -> Result<ConnectorCatalogResult, Error> => "session.connectors.refresh";

        /// Initiates an idempotent Connector connection request without opening a browser. Returns connected when the service is immediately authoritative, consent_required with a validated URL, or pending with an opaque continuation ID.
        params "Selects one Connector and the pinned host-owned account used for its service and MCP authorization."
        returns "Typed result of initiating or continuing a Connector connection."
        experimental(rpc) pub async fn connect(&self, params: ConnectorConnectRequest) -> Result<ConnectorConnectResult, Error> => "session.connectors.connect";

        /// Re-initiates an idempotent Connector connection request without browser or UI effects, with the same typed outcomes as connect.
        params "Selects one Connector and the pinned host-owned account used for its service and MCP authorization."
        returns "Typed result of initiating or continuing a Connector connection."
        experimental(rpc) pub async fn reconnect(&self, params: ConnectorConnectRequest) -> Result<ConnectorConnectResult, Error> => "session.connectors.reconnect";

        /// Continues a pending Connector connection with caller-supplied attempt, interval, and deadline bounds. The runtime never opens the returned consent URL.
        params "Explicitly bounded continuation of a pending Connector connection."
        returns "Typed result of initiating or continuing a Connector connection."
        experimental(rpc) pub async fn continue_connection(&self, params: ConnectorContinueRequest) -> Result<ConnectorConnectResult, Error> => "session.connectors.continueConnection";

        /// Disconnects one Connector for the pinned opaque account selection, refreshes the authoritative catalog, and removes its session-owned MCP projection.
        params "Selects one Connector and the pinned host-owned account used for its service and MCP authorization."
        returns "Authoritative result after disconnect and MCP reconciliation."
        experimental(rpc) pub async fn disconnect(&self, params: ConnectorConnectRequest) -> Result<ConnectorDisconnectResult, Error> => "session.connectors.disconnect";

        /// Reconciles the authoritative cached or freshly requested Connector catalog into the session Connector MCP projection and returns live status.
        params "Requests authoritative Connector-to-MCP reconciliation for the pinned account."
        returns "Authoritative session connector state. Account IDs are opaque routing identifiers and credentials are never included."
        experimental(rpc) pub async fn reconcile(&self, params: ConnectorReconcileRequest) -> Result<ConnectorStatus, Error> => "session.connectors.reconcile";

    }

    SessionRpcContentExclusion {
        /// Checks local file system absolute paths within the session working directory against its content-exclusion policy. Results preserve input order. Unsupported paths/filesystems and unavailable policy evaluation return available false, and callers must treat every requested path as excluded.
        params "Local file system absolute paths within the session working directory to check against its content-exclusion policy."
        returns "Batch content-exclusion result. Callers must fail closed when policy evaluation is unavailable."
        experimental(rpc) pub async fn check_paths(&self, params: ContentExclusionCheckPathsRequest) -> Result<ContentExclusionCheckPathsResult, Error> => "session.contentExclusion.checkPaths";

    }

    SessionRpcCustomizations {
        /// For local sessions, reconciles repository context and discovered instructions, plugins, skills, agents, hooks, MCP servers, and extensions after files appear or change under the working directory. Independent component failures are returned in outcomes and errors; a rejected call can have partially applied earlier steps. Remote sessions must reload on their agent host instead. The model-facing context is rebuilt on the next turn.
        returns "Results of reloading discovered session customizations. Inspect outcomes for reloaded, skipped, or failed subsystems; a rejection may follow partial mutation. Changes to the model-facing prompt and tools apply on the next turn."
        experimental(rpc) pub async fn reload(&self) -> Result<CustomizationsReloadResult, Error> => "session.customizations.reload";

    }

    SessionRpcDebug {
        /// Collects a session debug log bundle into a local archive or staging directory. Logs are redacted by default; redaction can be configured per caller-provided diagnostic entry. The runtime includes session-owned logs by default and accepts caller-provided diagnostic entries so host applications can add their own files without changing this API shape.
        params "Options for collecting a session debug bundle with configurable redaction."
        returns "Result of collecting a session debug bundle."
        experimental(rpc) pub async fn collect_logs(&self, params: DebugCollectLogsRequest) -> Result<DebugCollectLogsResult, Error> => "session.debug.collectLogs";

    }

    SessionRpcDiagnostics {
        /// Patches configured session diagnostic sources without restarting their producers. Setting a source level to off clears its retained diagnostics and invalidates cursors selecting that source.
        params "Patch session diagnostic thresholds for explicitly supplied sources."
        returns "Per-source session diagnostics configuration."
        experimental(rpc) pub async fn configure(&self, params: DiagnosticsConfigureRequest) -> Result<DiagnosticsConfiguration, Error> => "session.diagnostics.configure";

        /// Reads a bounded batch of retained session diagnostics for the selected sources. Records are never consumed and each reader advances independently through its opaque cursor.
        params "Cursor-based request for session diagnostics. The default limit is 100 (maximum 500); the default waitMs is zero (maximum 30000)."
        returns "One cursor-addressed page of retained session diagnostics."
        experimental(rpc) pub async fn read(&self, params: DiagnosticsReadRequest) -> Result<DiagnosticsReadResult, Error> => "session.diagnostics.read";

    }

    SessionRpcDynamicContext {
        /// Reads this session's context-board metadata, or null when absent or incomplete. Metadata is not a store capability.
        returns "Current context-board metadata, with an explicit null when absent or incomplete."
        experimental(rpc) pub async fn get_config(&self) -> Result<SessionDynamicContextGetConfigResponse, Error> => "session.dynamicContext.getConfig";

        /// Sets this session's context-board metadata and its internal default-agent tool exclusion. Empty fields retain their existing semantics. This operation does not open the store.
        params "Context-board configuration for the bound session. This operation does not open the store."
        experimental(rpc) pub async fn set_config(&self, params: SessionDynamicContextSetConfigRequest) -> Result<(), Error> => "session.dynamicContext.setConfig", discard serde::de::IgnoredAny;

    }

    SessionRpcEventLog {
        /// Reads a batch of session events from a cursor, optionally waiting for new events. Supports tail-first reads via `direction: backward`.
        params "Cursor, batch size, and optional long-poll/filter parameters for reading session events."
        returns "Batch of session events returned by a read, with cursor and continuation metadata."
        experimental(rpc) pub async fn read(&self, params: EventLogReadRequest) -> Result<crate::types::EventsReadResultWithMetadata, Error> => "session.eventLog.read";

        /// Reads a batch of session events from a cursor, optionally waiting for new events. Supports tail-first reads via `direction: backward`.
        params "Cursor, batch size, and optional long-poll/filter parameters for reading session events."
        returns "Batch of session events returned by a read, with cursor and continuation metadata."
        notes {
            ///
            /// Accepts [`EventLogReadOptions`], including inputs added after [`EventLogReadRequest`].
        }
        experimental(rpc) pub async fn read_with_options(&self, params: EventLogReadOptions) -> Result<crate::types::EventsReadResultWithMetadata, Error> => "session.eventLog.read";

        /// Returns a snapshot of the current tail cursor without consuming events.
        returns "Snapshot of the current tail cursor without returning any events. Use this when a consumer wants to subscribe to live events going forward without first paginating through the entire persisted history (which would happen if `read` were called without a cursor on a long-lived session)."
        experimental(rpc) pub async fn tail(&self) -> Result<EventLogTailResult, Error> => "session.eventLog.tail";

        /// Attempts to release in-memory copies of persisted events without removing history or changing the model context. Subsequent history reads can return the same reduced payloads as a resumed session.
        experimental(rpc) pub async fn evict(&self) -> Result<(), Error> => "session.eventLog.evict", discard serde::de::IgnoredAny;

        /// Registers consumer interest in an event type for runtime gating purposes.
        params "Event type to register consumer interest for, used by runtime gating logic."
        returns "Opaque handle representing an event-type interest registration."
        experimental(rpc) pub async fn register_interest(&self, params: RegisterEventInterestParams) -> Result<RegisterEventInterestResult, Error> => "session.eventLog.registerInterest";

        /// Releases a consumer's previously-registered interest in an event type.
        params "Opaque handle previously returned by `registerInterest` to release."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn release_interest(&self, params: ReleaseEventInterestParams) -> Result<EventLogReleaseInterestResult, Error> => "session.eventLog.releaseInterest";

    }

    SessionRpcExtensions {
        /// Returns the runtime-derived extension policy for the session's actual project and managed-settings context. managedAllowedSources reports only the effective managed policy; it does not include user enablement, session source selection, plugin activation, discovered entries, or launch approval. A null managedAllowedSources value means policy is unresolved, while omission means the runtime does not support this report. enforcementVersion 1 means this runtime enforces strictPluginOnlyCustomization for executable extensions. Hosts executing independent extension targets must deny standalone targets unless standalone is allowed; plugin_only requires runtime-verified eligible plugin provenance, not a caller-supplied source label or transport bridge. pending is not confirmed absence. Older runtimes return method-not-found and must not be represented as enforcing this restriction. Re-read on managed-settings changes; a snapshot is not a launch authorization token.
        returns "Runtime support and session-context standalone executable extension policy."
        experimental(rpc) pub async fn get_policy(&self) -> Result<ExtensionManagedPolicy, Error> => "session.extensions.getPolicy";

        /// Lists extensions discovered for the session and their current status.
        returns "Extensions discovered for the session, with their current status."
        experimental(rpc) pub async fn list(&self) -> Result<ExtensionList, Error> => "session.extensions.list";

        /// Enables an extension for the session and persists the preference when the session has a settings store. Hosts synchronizing effective membership should use extensions.reconcile instead.
        params "Source-qualified extension identifier to enable for the session."
        experimental(rpc) pub async fn enable(&self, params: ExtensionsEnableRequest) -> Result<(), Error> => "session.extensions.enable", discard serde::de::IgnoredAny;

        /// Disables an extension for the session and persists the preference when the session has a settings store. Hosts synchronizing effective membership should use extensions.reconcile instead.
        params "Source-qualified extension identifier to disable for the session."
        experimental(rpc) pub async fn disable(&self, params: ExtensionsDisableRequest) -> Result<(), Error> => "session.extensions.disable", discard serde::de::IgnoredAny;

        /// Replaces the session-scoped list of disabled extension IDs without modifying persisted user settings or saved launch approvals. Composes restrictively (union) with persisted global disables and managed policy: global disables and managed denials always win. Stops newly disabled extensions and hides their tools, canvases, and commands, and re-admits newly re-enabled extensions without restarting unrelated running extensions. Callable only by the session owner.
        params "Session-scoped extension identifiers to disable without modifying persisted user settings."
        returns "Extensions discovered for the session, with their current status."
        experimental(rpc) pub async fn set_disabled(&self, params: ExtensionsSetDisabledRequest) -> Result<crate::types::ExtensionListDetails, Error> => "session.extensions.setDisabled";

        /// Reloads extension definitions and processes for the session.
        experimental(rpc) pub async fn reload(&self) -> Result<(), Error> => "session.extensions.reload", discard serde::de::IgnoredAny;

        /// Host-only reconciliation of authoritative session-effective extension membership and enablement. Refreshes runtime-owned discovery and preferences without persisting settings, installing plugins, or restarting unchanged activations. Returns ExtensionList only after required starts and process/contribution cleanup settle. Success means every stop, cleanup, contribution refresh and revalidation completed; an enabled extension that fails to start does not fail reconciliation and is reported with status failed, so read statuses rather than assuming every enabled extension is running. Takes no caller inventory or overrides. Missing controllers, unready/incomplete discovery, unavailable workspaces, superseded inputs, and other lifecycle failures (including managed-policy launch denials and failed stops or cleanup) are errors, not empty membership. Independently proven revocations may be applied before an error; retry converges without restarting healthy activations. Error data contains lifecycleChangesApplied and code: extension_reconciliation_host_required, extension_reconciliation_unavailable, extension_reconciliation_not_ready, extension_reconciliation_discovery_failed, extension_reconciliation_workspace_unavailable, extension_reconciliation_superseded, or extension_reconciliation_lifecycle_failed. Mark host reconciliation state applied only on success. On older runtimes, method-not-found must not fall back to global discovery and persistent extension disables.
        returns "Extensions discovered for the session, with their current status."
        experimental(rpc) pub async fn reconcile(&self) -> Result<ExtensionList, Error> => "session.extensions.reconcile";

        /// Push attachments into the next user-message turn from an extension. The host should surface them as composer pills and forward them via the next session.send call. Callable only by extension-owned connections.
        params "Parameters for session.extensions.sendAttachmentsToMessage."
        experimental(rpc) pub async fn send_attachments_to_message(&self, params: SendAttachmentsToMessageParams) -> Result<(), Error> => "session.extensions.sendAttachmentsToMessage", discard serde::de::IgnoredAny;

    }

    SessionRpcFeatureFlags {
        /// Configures the bound session's original feature service without changing its owner or assignment account. Explicit assignments disable online fetching. Configuration does not write user settings. Extensions and unrelated external peers cannot access this service.
        params "Evaluation inputs for the bound session's feature service, not authentication claims."
        returns "Current service state, without configuration documents or credentials."
        experimental(rpc) pub async fn configure(&self, params: SessionFeatureFlagsConfigureParams) -> Result<SessionFeatureFlagsConfigureResult, Error> => "session.featureFlags.configure";

        /// Reads the bound session's feature service and requested runtime evaluations. Omission of readiness options returns the current snapshot without waiting for online assignments. A revision barrier uses the original service notification and ends when this attachment closes. The opt-in displayOnly mode returns a redacted UI projection without assignment data or requested evaluations. Only the trusted runtime host can read that generation-bound projection.
        params "Optional evaluations and readiness barriers for one feature snapshot."
        returns "One authoritative snapshot and the requested evaluations."
        experimental(rpc) pub async fn read(&self, params: SessionFeatureFlagsReadParams) -> Result<SessionFeatureFlagsReadResult, Error> => "session.featureFlags.read";

        /// Updates the original session feature service through its existing config merge, explicit unset, assignment replacement, and context operations. Changes apply in request field order and do not write settings to disk.
        params "Changes apply in field order: config, preference, assignments, secondary context."
        returns "Current service state, without configuration documents or credentials."
        experimental(rpc) pub async fn update(&self, params: SessionFeatureFlagsUpdateParams) -> Result<SessionFeatureFlagsUpdateResult, Error> => "session.featureFlags.update";

    }

    SessionRpcFleet {
        /// Starts fleet mode by submitting the fleet orchestration prompt to the session.
        params "Parameters for starting fleet orchestration: an optional user prompt combined with the fleet instructions, plus the send options forwarded to the resulting turn."
        returns "Indicates whether fleet mode was successfully activated."
        experimental(rpc) pub async fn start(&self, params: FleetStartRequest) -> Result<FleetStartResult, Error> => "session.fleet.start";

    }

    SessionRpcGitHubAuth {
        /// Gets authentication status and account metadata for the session.
        returns "Authentication status and account metadata for the session."
        experimental(rpc) pub async fn get_status(&self) -> Result<SessionAuthStatus, Error> => "session.gitHubAuth.getStatus";

        /// Gets authentication status and account metadata for the session.
        returns "Authentication status and account metadata for the session."
        notes {
            ///
            /// Retains additional response fields without changing [`Self::get_status`].
        }
        experimental(rpc) pub async fn get_status_details(&self) -> Result<SessionAuthStatusDetails, Error> => "session.gitHubAuth.getStatus";

        /// Updates the session's auth credentials used for outbound model and API requests.
        params "New auth credentials to install on the session. Omit to leave credentials unchanged."
        returns "Indicates whether the credential update succeeded."
        experimental(rpc) pub async fn set_credentials(&self, params: SessionSetCredentialsParams) -> Result<SessionSetCredentialsResult, Error> => "session.gitHubAuth.setCredentials";

    }

    SessionRpcHistory {
        /// Appends imported user messages, assistant messages, tool invocations, and tool results without running a model or executing tools. Validates the batch before appending, generates native event IDs and timestamps, and flushes the configured event writer before returning. Call before sending new prompts.
        params "Conversation history to append through the session's canonical event writer."
        experimental(rpc) pub async fn import_conversation(&self, params: SessionHistoryImportConversationParams) -> Result<(), Error> => "session.history.importConversation", discard serde::de::IgnoredAny;

        /// Compacts the session history to reduce context usage.
        returns "Compaction outcome with the number of tokens and messages removed, summary text, and the resulting context window breakdown."
        experimental(rpc) pub async fn compact(&self) -> Result<HistoryCompactResult, Error> => "session.history.compact";

        /// Compacts the session history to reduce context usage.
        params "Optional compaction parameters."
        returns "Compaction outcome with the number of tokens and messages removed, summary text, and the resulting context window breakdown."
        experimental(rpc) pub async fn compact_with_params(&self, params: HistoryCompactRequest) -> Result<HistoryCompactResult, Error> => "session.history.compact";

        /// Truncates persisted session history to a specific event.
        params "Identifier of the event to truncate to; this event and all later events are removed."
        returns "Number of events that were removed by the truncation."
        experimental(rpc) pub async fn truncate(&self, params: HistoryTruncateRequest) -> Result<HistoryTruncateResult, Error> => "session.history.truncate";

        /// Lists the user turns that the session can rewind to. Never rejects for a busy session: rewind reads need the session's file-change captures to be settled, so a session that still holds active work answers with `unavailableReason: "session-busy"` and no points, which the caller can retry.
        returns "Rewind points and file-change-tracking availability for the session."
        experimental(rpc) pub async fn list_rewind_points(&self) -> Result<HistoryListRewindPointsResult, Error> => "session.history.listRewindPoints";

        /// Previews the files that a conversation-and-files rewind would restore.
        params "Event boundary to preview for conversation-and-files rewind."
        returns "Files and aggregate changes for a prospective rewind."
        experimental(rpc) pub async fn preview_rewind(&self, params: HistoryPreviewRewindRequest) -> Result<HistoryPreviewRewindResult, Error> => "session.history.previewRewind";

        /// Rewinds the session conversation, optionally restoring files changed by the discarded turns. Not crash-atomic: file restore and conversation truncation are separate stores, applied in that order, so a process crash between them can leave the workspace rewound while the conversation still contains the discarded turns. There is no recovery journal; re-running the same rewind is the recovery path for a crash before truncation lands, since file restore is idempotent (already-restored files are reported as skipped) and truncation is re-derived from the still-retained boundary event. After truncation lands that boundary no longer exists, so the same request is rejected; the only stage that can still be outstanding is snapshot pruning, whose failure leaves orphan snapshots the capture store tolerates. The reverse inconsistency cannot occur, because truncation is never applied before file restore succeeds.
        params "Boundary and mode for rewinding session history."
        returns "Structured outcome of a rewind request."
        experimental(rpc) pub async fn rewind(&self, params: HistoryRewindRequest) -> Result<HistoryRewindResult, Error> => "session.history.rewind";

        /// Cancels any in-progress background compaction on a local session.
        returns "Indicates whether an in-progress background compaction was cancelled."
        experimental(rpc) pub async fn cancel_background_compaction(&self) -> Result<HistoryCancelBackgroundCompactionResult, Error> => "session.history.cancelBackgroundCompaction";

        /// Replaces this local session's compaction settings: the model, prompt and reasoning effort its automatic and manual compactions use. Each call replaces all three: an omitted field returns to its default. Settings are held in memory only, so re-apply them after resuming the session in a new process. A change applies to compactions that start afterwards, except that automatic compactions keep the model the running turn already chose for them until that turn ends; a compaction already in progress may still pick up a new reasoning effort. Rejects on a remote session.
        params "Compaction settings for this session. Each call replaces the previous settings: an omitted field returns to its default. Settings live in memory until the session ends; re-apply them after resuming a session in a new process."
        experimental(rpc) pub async fn set_compaction_config(&self, params: HistorySetCompactionConfigRequest) -> Result<(), Error> => "session.history.setCompactionConfig", discard serde::de::IgnoredAny;

        /// Aborts any in-progress manual compaction on a local session.
        returns "Indicates whether an in-progress manual compaction was aborted."
        experimental(rpc) pub async fn abort_manual_compaction(&self) -> Result<HistoryAbortManualCompactionResult, Error> => "session.history.abortManualCompaction";

        /// Produces a markdown summary of the session's conversation context for hand-off scenarios.
        returns "Markdown summary of the conversation context (empty when not available)."
        experimental(rpc) pub async fn summarize_for_handoff(&self) -> Result<HistorySummarizeForHandoffResult, Error> => "session.history.summarizeForHandoff";

        /// Clears the session's conversation history, keeping only system and developer messages, and seeds the fresh context window with a first user message. Must be called from inside a tool handler: the clear has to drop the results of the tool calls its wipe orphans, and it rejects when no tool call is in flight.
        params "Parameters for clearing the conversation and seeding the window that replaces it."
        returns "What a successful clear removed. A clear that could not be applied rejects instead of reporting a count."
        experimental(rpc) pub async fn clear_context(&self, params: HistoryClearContextRequest) -> Result<HistoryClearContextResult, Error> => "session.history.clearContext";

    }

    SessionRpcIndex {
        /// Requests an index of the session's repository, as an explicit user request. For the remote index, asks the forge that hosts the repository to index it for code search: checks the index status first and requests nothing when the repository is already indexed or being indexed. Independent of automatic remote indexing, which only a code search miss triggers.
        params "Which of the session's repository indexes to request."
        returns "Result of asking for the session's repository to be indexed. Describes the\nrepository as a whole."
        experimental(rpc) pub async fn request(&self, params: SessionIndexRequestParams) -> Result<IndexRequestResult, Error> => "session.index.request";

    }

    SessionRpcInstructions {
        /// Gets instruction sources loaded for the session.
        returns "Instruction sources loaded for the session, in merge order."
        experimental(rpc) pub async fn get_sources(&self) -> Result<InstructionsGetSourcesResult, Error> => "session.instructions.getSources";

        /// For local sessions, invalidates instruction discovery and the model-facing prompt, then returns freshly discovered sources. The updated prompt takes effect on the next turn. Remote sessions must reload on their agent host instead.
        returns "Instruction sources loaded for the session, in merge order."
        experimental(rpc) pub async fn reload(&self) -> Result<InstructionsGetSourcesResult, Error> => "session.instructions.reload";

    }

    SessionRpcLimitPrediction {
        /// Predicts an AI-credit session limit for the session's resolved model. Returns an unavailable result instead of falling back when the current model is unresolved auto.
        returns "Prediction result. Available results include prediction details; unavailable results include an explicit reason."
        experimental(rpc) pub async fn predict(&self) -> Result<SessionLimitPredictionResult, Error> => "session.limitPrediction.predict";

        /// Predicts an AI-credit session limit for the session's resolved model. Returns an unavailable result instead of falling back when the current model is unresolved auto.
        params "Parameters for predicting an AI-credit session limit. Omitting `modelId` uses the session's currently selected model."
        returns "Prediction result. Available results include prediction details; unavailable results include an explicit reason."
        experimental(rpc) pub async fn predict_with_params(&self, params: SessionLimitPredictionRequest) -> Result<SessionLimitPredictionResult, Error> => "session.limitPrediction.predict";

    }

    SessionRpcLsp {
        /// Loads the merged LSP configuration set for the session's working directory.
        params "Parameters for (re)loading the merged LSP configuration set."
        experimental(rpc) pub async fn initialize(&self, params: LspInitializeRequest) -> Result<(), Error> => "session.lsp.initialize", discard serde::de::IgnoredAny;

        /// Reads language-server configuration and diagnostics using the session's settings and active plugins. Explicit force reloads the files from disk.
        params "Parameters for (re)loading the merged LSP configuration set."
        returns "Runtime-owned configuration inventory and configuration diagnostics."
        experimental(rpc) pub async fn list(&self, params: LspInitializeRequest) -> Result<LspConfigurationSnapshot, Error> => "session.lsp.list";

        /// Initializes and retains configured language servers under the session's effective LSP sandbox policy. The runtime owns client leases, callbacks, and process lifetime.
        params "Parameters for (re)loading the merged LSP configuration set."
        returns "The servers retained by the session after warmup."
        experimental(rpc) pub async fn start(&self, params: LspInitializeRequest) -> Result<LspWarmupResult, Error> => "session.lsp.start";

        /// Stops the session's language-server clients without changing another session or the process-wide inventory.
        experimental(rpc) pub async fn stop(&self) -> Result<(), Error> => "session.lsp.stop", discard serde::de::IgnoredAny;

        /// Probes one configured language-server process under the session's effective LSP sandbox policy, then terminates the probe process.
        params "A server selected for a startup probe."
        returns "Result of a language-server startup probe."
        experimental(rpc) pub async fn diagnose(&self, params: SessionLspDiagnoseParams) -> Result<LspProbeResult, Error> => "session.lsp.diagnose";

        /// Persists a user-level language-server enable override in the session's configuration home. Reload configuration to apply it.
        params "A persistent user-level server toggle."
        experimental(rpc) pub async fn set(&self, params: SessionLspSetParams) -> Result<(), Error> => "session.lsp.set", discard serde::de::IgnoredAny;

    }

    SessionRpcManagedSettings {
        /// Reads the current retained managed-settings event payload without waiting for application or publication. Returns null when no snapshot exists. It does not fetch policy or alter startup ordering.
        returns "Current retained policy event payload, or null before policy resolution."
        experimental(rpc) pub async fn get_current_snapshot(&self) -> Result<ManagedSettingsCurrentSnapshotResult, Error> => "session.managedSettings.getCurrentSnapshot";

        /// Waits for the session's existing policy ingest and tracked applications. Preserves enforcement failures, detached event delivery, and resource replacement checks without starting a new fetch.
        experimental(rpc) pub async fn await_applied(&self) -> Result<(), Error> => "session.managedSettings.awaitApplied", discard serde::de::IgnoredAny;

        /// Waits only for the existing policy commit, not enforcement or MCP startup. This barrier permits extension admission without a policy enforcement cycle. Preserves errors and generation checks without starting a new fetch.
        experimental(rpc) pub async fn await_published(&self) -> Result<(), Error> => "session.managedSettings.awaitPublished", discard serde::de::IgnoredAny;

        /// Waits for the live session's in-flight managed-settings application, then returns the retained effective snapshot used by runtime enforcement and by `session.managed_settings_resolved`. It does not perform another account, device, or server resolution, and rejects when resolution has not produced a snapshot.
        returns "Effective enterprise managed settings and contributing channels. Session events report applied policy; sessionless resolve reports an account/device snapshot, and compose reports a non-applying preview of candidate documents. Device values take precedence over server values, then the policy helper, per ordinary key, while permissions compose restrictively. Session-local SDK-client policy is included only in session results. Marked experimental while the managed-settings surface stabilizes."
        experimental(rpc) pub async fn get(&self) -> Result<ManagedSettingsResolvedData, Error> => "session.managedSettings.get";

        /// Re-reads device policy and fetches fresh managed settings for a live session. Waits for tracked policy application, including MCP, and returns the same snapshot type as session.managedSettings.get. On failure, rejects rather than returning retained policy as fresh. Requires opting in to managed-settings fetching in the SDK's GitHub session options.
        returns "Effective enterprise managed settings and contributing channels. Session events report applied policy; sessionless resolve reports an account/device snapshot, and compose reports a non-applying preview of candidate documents. Device values take precedence over server values, then the policy helper, per ordinary key, while permissions compose restrictively. Session-local SDK-client policy is included only in session results. Marked experimental while the managed-settings surface stabilizes."
        experimental(rpc) pub async fn refresh(&self) -> Result<ManagedSettingsResolvedData, Error> => "session.managedSettings.refresh";

        /// Runs a fresh Policy Helper evaluation for the live session's current account, registration, working directory, repository and client context, bypassing only a completed cached helper result for that exact context while coalescing an equivalent execution already in flight. The previous failure and safeguards remain active until fresh success is applied. Returns the same retained snapshot as session.managedSettings.get after the recheck settles.
        returns "Effective enterprise managed settings and contributing channels. Session events report applied policy; sessionless resolve reports an account/device snapshot, and compose reports a non-applying preview of candidate documents. Device values take precedence over server values, then the policy helper, per ordinary key, while permissions compose restrictively. Session-local SDK-client policy is included only in session results. Marked experimental while the managed-settings surface stabilizes."
        experimental(rpc) pub async fn recheck_policy_helper(&self) -> Result<ManagedSettingsResolvedData, Error> => "session.managedSettings.recheckPolicyHelper";

    }

    SessionRpcManagement {
        /// Updates opt-in session management policy live. Enabling the master enables all tools before applying individual overrides. Opt-in is scoped to the session's configuration directory.
        params "Updates the session's live policy without changing persistent host settings."
        returns "Opt-in policy for local session management."
        experimental(rpc) pub async fn configure(&self, params: SessionManagementConfigureRequest) -> Result<SessionManagementPolicy, Error> => "session.management.configure";

        /// Lists other live, opted-in sessions in the same configuration directory. Requires the list tool to be enabled.
        params "Lists opted-in local peers. The caller is omitted."
        returns "Eligible live peers reported by their owning runtimes."
        experimental(rpc) pub async fn list(&self, params: SessionManagementListRequest) -> Result<SessionManagementListResult, Error> => "session.management.list";

        /// Injects peer text into an opted-in session. Wakes an idle agent and safely queues delivery to a busy agent. Acceptance does not imply an answer or completed task.
        params "Sends peer text, never human approval, to another opted-in session."
        returns "Acceptance is not a completed turn or a reply."
        experimental(rpc) pub async fn message(&self, params: SessionManagementMessageRequest) -> Result<SessionManagementMessageResult, Error> => "session.management.message";

        /// Asks the owning host to create and supervise a separate session, preserving permissions and model restrictions. Omitted model, reasoning effort, context tier and cwd inherit the caller's current values; explicit overrides use normal model validation and workspace trust. Records durable creation lineage before delivering the initial task as peer text. Returns the new session ID, not task completion. Requires the create tool and a host creation handler.
        params "Requests a separate session. Omitted launch options inherit the caller's current configuration."
        returns "Identifies a session owned and supervised by the creating host."
        experimental(rpc) pub async fn create(&self, params: SessionManagementCreateRequest) -> Result<SessionManagementCreateResult, Error> => "session.management.create";

        /// Closes a live opted-in session created by the caller or one of its descendants, preserving saved history and leaving descendants open. Requires the close capability to be enabled. Self, ancestors, siblings and unrelated sessions cannot be closed.
        params "Closes one live opted-in descendant without deleting its saved history or closing its children."
        returns "Completion of the existing non-deleting close lifecycle."
        experimental(rpc) pub async fn close(&self, params: SessionManagementCloseRequest) -> Result<SessionManagementCloseResult, Error> => "session.management.close";

    }

    SessionRpcMcp {
        /// Calls a session MCP tool with the existing server admission and tool permission checks. IDE calls require local host authority, including programmatic tools not exposed to the model. Returns null only when the IDE is disconnected. IDE open_diff waits for user action; other IDE calls use a 60-second timeout.
        params "Invokes a tool on a session MCP server through the server's permission policy."
        returns "A standard MCP tool result, or null when the IDE is disconnected."
        experimental(rpc) pub async fn call_tool(&self, params: SessionMcpCallToolParams) -> Result<McpCallToolResult, Error> => "session.mcp.callTool";

        /// Lists materialized MCP servers and their connection status. Cache misses may start and wait for MCP servers.
        returns "MCP servers configured for the session, with their connection status and host-level state."
        experimental(rpc) pub async fn list(&self) -> Result<McpServerList, Error> => "session.mcp.list";

        /// Lists effective MCP configuration without starting, restarting, authenticating, or waiting for servers. An optional live observation is from an already materialized matching server; this is not a readiness guarantee.
        returns "Effective MCP configuration with optional live observations from matching already materialized servers."
        experimental(rpc) pub async fn list_configured(&self) -> Result<McpConfiguredServerList, Error> => "session.mcp.listConfigured";

        /// Lists the tools exposed by a connected MCP server on this session's host. This performs a live `tools/list` request. Tool UI metadata is returned independently of whether MCP Apps rendering is enabled for the session.
        params "Server name whose tool list should be returned."
        returns "Tools exposed by the connected MCP server. Throws when the server is not connected."
        experimental(rpc) pub async fn list_tools(&self, params: McpListToolsRequest) -> Result<McpListToolsResult, Error> => "session.mcp.listTools";

        /// Enables an MCP server for the session.
        params "Name of the MCP server to enable for the session."
        experimental(rpc) pub async fn enable(&self, params: McpEnableRequest) -> Result<(), Error> => "session.mcp.enable", discard serde::de::IgnoredAny;

        /// Disables an MCP server for the session.
        params "Name of the MCP server to disable for the session."
        experimental(rpc) pub async fn disable(&self, params: McpDisableRequest) -> Result<(), Error> => "session.mcp.disable", discard serde::de::IgnoredAny;

        /// Reloads MCP server connections for the session.
        experimental(rpc) pub async fn reload(&self) -> Result<(), Error> => "session.mcp.reload", discard serde::de::IgnoredAny;

        /// Releases any turns waiting on an in-flight MCP load without cancelling the load, letting the agent proceed while MCP servers finish connecting in the background. No-op when no MCP load is in flight or waiting turns were already released.
        returns "Result of moving in-flight MCP loading to the background."
        experimental(rpc) pub async fn move_loading_to_background(&self) -> Result<MoveMcpLoadingToBackgroundResult, Error> => "session.mcp.moveLoadingToBackground";

        /// Runs an MCP sampling inference on behalf of an MCP server.
        params "Identifiers and raw MCP CreateMessageRequest params used to run a sampling inference."
        returns "Outcome of an MCP sampling execution: success result, failure error, or cancellation."
        experimental(rpc) pub async fn execute_sampling(&self, params: McpExecuteSamplingParams) -> Result<McpSamplingExecutionResult, Error> => "session.mcp.executeSampling";

        /// Cancels an in-flight MCP sampling execution by request ID.
        params "The requestId previously passed to executeSampling that should be cancelled."
        returns "Indicates whether an in-flight sampling execution with the given requestId was found and cancelled."
        experimental(rpc) pub async fn cancel_sampling_execution(&self, params: McpCancelSamplingExecutionParams) -> Result<McpCancelSamplingExecutionResult, Error> => "session.mcp.cancelSamplingExecution";

        /// Sets how environment-variable values supplied to MCP servers are resolved (direct or indirect).
        params "Mode controlling how MCP server env values are resolved (`direct` or `indirect`)."
        returns "Env-value mode recorded on the session after the update."
        experimental(rpc) pub async fn set_env_value_mode(&self, params: McpSetEnvValueModeParams) -> Result<McpSetEnvValueModeResult, Error> => "session.mcp.setEnvValueMode";

        /// Removes the auto-managed `github` MCP server when present.
        returns "Indicates whether the auto-managed `github` MCP server was removed (false when nothing to remove)."
        experimental(rpc) pub async fn remove_git_hub(&self) -> Result<McpRemoveGitHubResult, Error> => "session.mcp.removeGitHub";

        /// Starts an individual MCP server on the live session. Omit `config` for a config-free start-by-name of an already-configured server (reuses the server's already-registered configuration); supply `config` to start from a caller-supplied configuration. Session-scoped and ephemeral: the server is added to this session's running set only and is reaped when the session ends. Does NOT modify persistent user configuration (`mcp.config.*`), so it does not affect future sessions. The server surfaces through `session.mcp.list` and the `session.mcp_servers_loaded` / `session.mcp_server_status_changed` events like any other server. A local configuration connects the existing IDE endpoint under serverName `ide`. Runtime host admission controls the CLI policy exemption; request fields cannot grant it.
        params "Server name and optional configuration for an individual MCP server start. Omit `config` for a config-free start-by-name of an already-configured server."
        experimental(rpc) pub async fn start_server(&self, params: McpStartServerRequest) -> Result<(), Error> => "session.mcp.startServer", discard serde::de::IgnoredAny;

        /// Restarts an individual MCP server on the live session (stops then starts). Omit `config` for a config-free restart-by-name of an already-configured server; supply `config` to restart with a replacement configuration. Session-scoped and ephemeral: does NOT modify persistent user configuration (`mcp.config.*`).
        params "Server name and optional replacement configuration for an individual MCP server restart. Omit `config` for a config-free restart-by-name of an already-configured server."
        experimental(rpc) pub async fn restart_server(&self, params: McpRestartServerRequest) -> Result<(), Error> => "session.mcp.restartServer", discard serde::de::IgnoredAny;

        /// Stops one MCP server on the session's host. Omit transport for a generic stop by name. Set transport to local-http with serverName ide for endpoint-only cleanup. This cancels pending IDE initialization and removes the local IDE session, retained tools, identity, and selection. It preserves any ordinary server named ide.
        params "Server name and optional transport selector for an individual MCP server stop. Omit transport to stop the server by name."
        experimental(rpc) pub async fn stop_server(&self, params: McpStopServerRequest) -> Result<(), Error> => "session.mcp.stopServer", discard serde::de::IgnoredAny;

        /// Checks whether a named MCP server is currently running on the session's host.
        params "Server name to check running status for."
        returns "Whether the named MCP server is running."
        experimental(rpc) pub async fn is_server_running(&self, params: McpIsServerRunningRequest) -> Result<McpIsServerRunningResult, Error> => "session.mcp.isServerRunning";

        /// Reports how many context tokens each MCP server's tool definitions cost, per server and per tool, for the session's current tool set. Costs are counted with the session's selected model, or with the runtime's default context model when no model has been selected.
        returns "Per-server MCP tool definition token costs."
        experimental(rpc) pub async fn get_tool_token_breakdown(&self) -> Result<McpToolTokenBreakdownResult, Error> => "session.mcp.getToolTokenBreakdown";

        /// Reads whether the session's current account policy permits third-party MCP servers without starting servers.
        returns "Whether the session permits third-party MCP servers."
        experimental(rpc) pub async fn get_third_party_policy(&self) -> Result<SessionMcpGetThirdPartyPolicyResult, Error> => "session.mcp.getThirdPartyPolicy";

    }

    SessionRpcMcpApps {
        /// Fetch an MCP resource (typically a `ui://` MCP App bundle, per SEP-1865) from a connected server. Requires the `mcp-apps` session capability.
        params "MCP server and resource URI to fetch."
        returns "Resource contents returned by the MCP server."
        experimental(rpc) pub async fn read_resource(&self, params: McpAppsReadResourceRequest) -> Result<McpAppsReadResourceResult, Error> => "session.mcp.apps.readResource";

        /// List tools that an MCP App view is allowed to call (SEP-1865 visibility filter). Returns tools whose `_meta.ui.visibility` is unset (default `["model","app"]`) or includes `"app"`.
        params "MCP server to list app-callable tools for."
        returns "App-callable tools from the named MCP server."
        experimental(rpc) pub async fn list_tools(&self, params: McpAppsListToolsRequest) -> Result<McpAppsListToolsResult, Error> => "session.mcp.apps.listTools";

        /// Call an MCP tool from an MCP App view (SEP-1865). Enforces the visibility check that prevents an app iframe from invoking model-only tools. Returns the standard MCP `CallToolResult`.
        params "MCP server, tool name, and arguments to invoke from an MCP App view."
        returns "Standard MCP CallToolResult"
        experimental(rpc) pub async fn call_tool(&self, params: McpAppsCallToolRequest) -> Result<SessionMcpAppsCallToolResult, Error> => "session.mcp.apps.callTool";

        /// Replace the host context returned to MCP App guests on `ui/initialize`. Hosts use this to advertise theme, locale, or other metadata to the guest UI.
        params "Host context to advertise to MCP App guests."
        experimental(rpc) pub async fn set_host_context(&self, params: McpAppsSetHostContextRequest) -> Result<(), Error> => "session.mcp.apps.setHostContext", discard serde::de::IgnoredAny;

        /// Read the current host context advertised to MCP App guests.
        returns "Current host context advertised to MCP App guests."
        experimental(rpc) pub async fn get_host_context(&self) -> Result<McpAppsHostContext, Error> => "session.mcp.apps.getHostContext";

        /// Diagnose MCP Apps wiring for a specific MCP server. Reports the session capability, feature-flag state, advertised extension, and how many tools have `_meta.ui` populated.
        params "MCP server to diagnose MCP Apps wiring for."
        returns "Diagnostic snapshot of MCP Apps wiring for the named server."
        experimental(rpc) pub async fn diagnose(&self, params: McpAppsDiagnoseRequest) -> Result<McpAppsDiagnoseResult, Error> => "session.mcp.apps.diagnose";

    }

    SessionRpcMcpHeaders {
        /// Responds to a pending MCP dynamic headers refresh request. Hosts that subscribe to `mcp.headers_refresh_required` use this to provide short-lived per-server headers or to indicate that no dynamic headers are available for this refresh.
        params "MCP headers refresh request id and the host response."
        returns "Indicates whether the pending MCP headers refresh response was accepted."
        experimental(rpc) pub async fn handle_pending_headers_refresh_request(&self, params: McpHeadersHandlePendingHeadersRefreshRequestRequest) -> Result<McpHeadersHandlePendingHeadersRefreshRequestResult, Error> => "session.mcp.headers.handlePendingHeadersRefreshRequest";

    }

    SessionRpcMcpIde {
        /// Returns the session-owned live IDE state, retained identity, and latest observed selection. It does not scan for IDEs or start a connection.
        returns "Live IDE state. This state never restores a connection from session history."
        experimental(rpc) pub async fn state(&self) -> Result<IdeConnectionState, Error> => "session.mcp.ide.state";

    }

    SessionRpcMcpOauth {
        /// Resolves a pending MCP OAuth request with a host-provided token, cancellation, or a noninteractive runtime refresh handoff when the request advertises runtimeRefreshSupported. Acceptance resolves the host response, not credential installation, reconnect, or the original tool invocation.
        params "Pending MCP OAuth request ID and host token, cancellation, or advertised runtime refresh response."
        returns "Indicates whether the pending MCP OAuth response was accepted."
        experimental(rpc) pub async fn handle_pending_request(&self, params: McpOauthHandlePendingRequest) -> Result<McpOauthHandlePendingResult, Error> => "session.mcp.oauth.handlePendingRequest";

        /// Notifies the session that MCP OAuth authentication succeeded and updated credentials were persisted, so cached tool definitions can be refreshed.
        params "Identifies the MCP server whose persisted OAuth credentials were updated."
        experimental(rpc) pub async fn authentication_state_changed(&self, params: McpOauthAuthenticationStateChangedRequest) -> Result<(), Error> => "session.mcp.oauth.authenticationStateChanged", discard serde::de::IgnoredAny;

        /// Prepares an inert, expiring owned OAuth login bound to the original session requester and exact installation. Does not activate, connect, read credentials or open a browser.
        params "Effect-free preparation bound to the existing local session, requester and installation, with frozen options."
        returns "An inert runtime-issued login handle. Preparation alone performs no activation or OAuth work."
        experimental(rpc) pub async fn prepare_login(&self, params: SessionMcpOauthPrepareLoginParams) -> Result<McpOauthPrepareLoginResult, Error> => "session.mcp.oauth.prepareLogin";

        /// Starts OAuth authentication for a remote MCP server. Owned servers require the original one-use prepareLogin handle and exact installation ID; manual servers retain the existing direct login behaviour.
        params "Remote MCP server name and optional overrides controlling reauthentication, OAuth client display name, callback handling, and static OAuth client selection."
        returns "OAuth authorization URL the caller should open, or empty when cached tokens already authenticated the server."
        experimental(rpc) pub async fn login(&self, params: McpOauthLoginRequest) -> Result<McpOauthLoginResult, Error> => "session.mcp.oauth.login";

        /// Completes a runtime-managed MCP OAuth login after the authorization server redirects to a host-managed callback URL.
        params "Host-delivered callback for a runtime-managed MCP OAuth login."
        experimental(rpc) pub async fn complete(&self, params: McpOauthCompleteRequest) -> Result<(), Error> => "session.mcp.oauth.complete", discard serde::de::IgnoredAny;

        /// Passively probes a configured remote MCP server to classify whether OAuth is required or a cached/override token is accepted. Does not start OAuth, emit pending OAuth requests, or mutate MCP connection state.
        params "Remote MCP server name for a passive OAuth status probe."
        returns "Passive MCP OAuth probe result. `authenticated` means the server accepted the probe request while an OAuth-origin access token was attached; it does not prove the server required or independently validated that token. The probe does not make a second unauthenticated request. Failed is an expected probe-domain outcome; JSON-RPC errors are reserved for API-call failures."
        experimental(rpc) pub async fn probe(&self, params: McpOauthProbeRequest) -> Result<McpOauthProbeResult, Error> => "session.mcp.oauth.probe";

        /// Cancels the exact owned OAuth login issued to this original session requester, without clearing shared credentials.
        params "Targets only the original prepared/applying owned login on this exact session requester."
        returns "Honest terminal cancellation result; persistence or recovery failures remain RPC errors."
        experimental(rpc) pub async fn cancel_login(&self, params: SessionMcpOauthCancelLoginParams) -> Result<McpOauthCancelLoginResult, Error> => "session.mcp.oauth.cancelLogin";

        /// Responds to a pending MCP OAuth authorization request by its request id.
        params "Pending MCP OAuth request id to respond to."
        returns "Indicates whether the pending MCP OAuth response was accepted."
        experimental(rpc) pub async fn respond(&self, params: McpOauthRespondRequest) -> Result<McpOauthRespondResult, Error> => "session.mcp.oauth.respond";

    }

    SessionRpcMcpPrompts {
        /// Enumerate one page of prompts a connected MCP server exposes (proxies MCP `prompts/list`). Pass `cursor` to continue from a prior result's `nextCursor`.
        params "MCP server whose prompts to enumerate."
        returns "One page of prompts advertised by the named MCP server."
        experimental(rpc) pub async fn list(&self, params: McpPromptsListRequest) -> Result<McpPromptsListResult, Error> => "session.mcp.prompts.list";

        /// Get a prompt's messages from a connected MCP server (proxies MCP `prompts/get`). Content is preserved as opaque JSON. Does not send messages to the model, execute tools, or fetch referenced resources.
        params "MCP server, prompt name, and optional string-valued arguments."
        returns "Prompt messages returned by the MCP server without sending them to the model."
        experimental(rpc) pub async fn get(&self, params: McpPromptsGetRequest) -> Result<McpPromptsGetResult, Error> => "session.mcp.prompts.get";

    }

    SessionRpcMcpResources {
        /// Fetch an MCP resource from a connected server by URI (proxies MCP `resources/read`).
        params "MCP server and resource URI to fetch."
        returns "Resource contents returned by the MCP server."
        experimental(rpc) pub async fn read(&self, params: McpResourcesReadRequest) -> Result<McpResourcesReadResult, Error> => "session.mcp.resources.read";

        /// Enumerate one page of resources a connected MCP server exposes (proxies MCP `resources/list`). Pass `cursor` to continue from a prior result's `nextCursor`.
        params "MCP server whose resources to enumerate."
        returns "One page of resources advertised by the named MCP server."
        experimental(rpc) pub async fn list(&self, params: McpResourcesListRequest) -> Result<McpResourcesListResult, Error> => "session.mcp.resources.list";

        /// Enumerate one page of resource templates a connected MCP server exposes (proxies MCP `resources/templates/list`). Pass `cursor` to continue from a prior result's `nextCursor`.
        params "MCP server whose resource templates to enumerate."
        returns "One page of resource templates advertised by the named MCP server."
        experimental(rpc) pub async fn list_templates(&self, params: McpResourcesListTemplatesRequest) -> Result<McpResourcesListTemplatesResult, Error> => "session.mcp.resources.listTemplates";

    }

    SessionRpcMemory {
        /// Imports one user-requested memory through the session's cloud memory service. Uses the session's credentials, repository, memory policy, permission checks, secret filtering, and telemetry. Returns conflicts and service failures without a local or host-store fallback.
        params "One memory to import through the session's cloud memory service."
        returns "Result from the session's cloud memory service, without a local fallback."
        experimental(rpc) pub async fn import_record(&self, params: SessionMemoryImportRecordParams) -> Result<MemoryImportRecordResult, Error> => "session.memory.importRecord";

    }

    SessionRpcMetadata {
        /// Reads repository context only when the session host permits local Git operations.
        params "Working directory context options. Git access follows the original session host's authority."
        returns "Session host's working directory and optional repository context."
        experimental(rpc) pub async fn get_working_directory_context(&self, params: SessionMetadataGetWorkingDirectoryContextParams) -> Result<SessionMetadataGetWorkingDirectoryContextResult, Error> => "session.metadata.getWorkingDirectoryContext";

        /// Returns a snapshot of the session's identifying metadata, mode, agent, and remote info.
        returns "Point-in-time snapshot of slow-changing session identifier and state fields"
        experimental(rpc) pub async fn snapshot(&self) -> Result<SessionMetadataSnapshot, Error> => "session.metadata.snapshot";

        /// Returns a snapshot of the session's identifying metadata, mode, agent, and remote info.
        returns "Point-in-time snapshot of slow-changing session identifier and state fields"
        notes {
            ///
            /// Retains additional response fields without changing [`Self::snapshot`].
        }
        experimental(rpc) pub async fn snapshot_details(&self) -> Result<SessionMetadataSnapshotDetails, Error> => "session.metadata.snapshot";

        /// Returns the client-owned string metadata persisted with this local session. The metadata is not included in model context, events, telemetry, snapshots, or remote exports.
        returns "Client-owned, case-sensitive string metadata persisted with a local session. Clients should namespace keys by owner. Keys must be non-empty and at most 256 UTF-8 bytes; keys under `copilot/` and `github/` are reserved. Values may contain at most 16 KiB of UTF-8 data. A bag may contain at most 128 entries and its serialized sidecar may contain at most 64 KiB. The runtime stores but never interprets these values."
        experimental(rpc) pub async fn get_client_metadata(&self) -> Result<ClientMetadata, Error> => "session.metadata.getClientMetadata";

        /// Atomically patches the client-owned string metadata persisted with this local session and returns the committed bag.
        params "Atomic patch for client-owned session metadata. Operations apply in clear, remove, then set order. The resulting bag must satisfy the ClientMetadata entry and serialized-size limits. Local storage coordinates concurrent runtime processes; custom SessionFs providers must serialize writers that access the same session from multiple processes."
        returns "Client-owned, case-sensitive string metadata persisted with a local session. Clients should namespace keys by owner. Keys must be non-empty and at most 256 UTF-8 bytes; keys under `copilot/` and `github/` are reserved. Values may contain at most 16 KiB of UTF-8 data. A bag may contain at most 128 entries and its serialized sidecar may contain at most 64 KiB. The runtime stores but never interprets these values."
        experimental(rpc) pub async fn update_client_metadata(&self, params: MetadataUpdateClientMetadataRequest) -> Result<ClientMetadata, Error> => "session.metadata.updateClientMetadata";

        /// Reports whether the local session is currently processing user/agent messages.
        returns "Indicates whether the local session is currently processing a turn or background continuation."
        experimental(rpc) pub async fn is_processing(&self) -> Result<MetadataIsProcessingResult, Error> => "session.metadata.isProcessing";

        /// Returns a snapshot of activity flags for the session.
        returns "Current activity flags for the session."
        experimental(rpc) pub async fn activity(&self) -> Result<SessionActivity, Error> => "session.metadata.activity";

        /// Returns the token breakdown for the session's current context window for a given model.
        params "Model identifier and token limits used to compute the context-info breakdown."
        returns "Token breakdown for the session's current context window, or null if uninitialized."
        experimental(rpc) pub async fn context_info(&self, params: MetadataContextInfoRequest) -> Result<MetadataContextInfoResult, Error> => "session.metadata.contextInfo";

        /// Returns the experimental per-source attribution breakdown of the session's current context window as a flat list of entries (skills, subagents, MCP servers, built-in tools, plugin rollups, system/tool-definition costs, with nesting via parentId), plus the successful compaction count. The heaviest individual messages are available separately via `metadata.getContextHeaviestMessages`. Returns null until the session has initialized its system prompt and tool metadata.
        returns "Per-source attribution breakdown for the session's current context window, or null if uninitialized."
        experimental(rpc) pub async fn get_context_attribution(&self) -> Result<MetadataContextAttributionResult, Error> => "session.metadata.getContextAttribution";

        /// Returns the largest individual messages currently in the session's context window, most-expensive first. Companion to `metadata.getContextAttribution`. Returns an empty list until the session has initialized.
        params "Parameters for the heaviest-messages query."
        returns "The heaviest individual messages in the session's context window, most-expensive first."
        experimental(rpc) pub async fn get_context_heaviest_messages(&self, params: MetadataContextHeaviestMessagesRequest) -> Result<MetadataContextHeaviestMessagesResult, Error> => "session.metadata.getContextHeaviestMessages";

        /// Records a working-directory/git context change and emits a `session.context_changed` event. For a local session, a report whose `cwd` diverges from the session's current working directory is ignored (the call still succeeds but records nothing and emits no event): a local session's working directory is authoritative and is moved via `metadata.setWorkingDirectory` (or an SDK `session.resume` that supplies a `workingDirectory`), not by this method.
        params "Updated working-directory/git context to record on the session."
        returns "Notify the session that its working directory context has changed. Emits a `session.context_changed` event so consumers (telemetry, OTel tracker, ACP, the timeline UI) can react. Use this when the host has detected a cwd/branch/repo change outside the session's normal lifecycle (e.g., after a shell command in interactive mode). For a local session, a report whose `cwd` diverges from the session's current working directory is ignored (the call still succeeds but records nothing and emits no event); move a local session's working directory via `metadata.setWorkingDirectory` instead."
        experimental(rpc) pub async fn record_context_change(&self, params: MetadataRecordContextChangeRequest) -> Result<MetadataRecordContextChangeResult, Error> => "session.metadata.recordContextChange";

        /// Updates the session's working directory. For local sessions the target is validated first (an absolute path that exists on disk) and the permission primary directory is re-based; a rejected validation fails the call before any session state changes.
        params "Absolute path to set as the session's new working directory. For local sessions the path must be absolute and exist on disk: it is validated before any session state changes, and a failing validation rejects the call with nothing mutated, persisted, or emitted. Remote sessions record the path as-is."
        returns "Update the session's working directory. Used by the host when the user explicitly changes cwd (e.g., the `/cd` slash command). The host is responsible for any related side-effects (file index, etc.); it does NOT change the process working directory (a session's cwd is per-session, not process-global). For local sessions the runtime validates the target first (an absolute path that exists on disk) and re-bases the permission primary directory; a rejected validation fails the call before anything is mutated, persisted, or emitted. Location-scoped permission rules are then re-keyed to the new directory (best-effort). Remote sessions only record the path."
        experimental(rpc) pub async fn set_working_directory(&self, params: MetadataSetWorkingDirectoryRequest) -> Result<MetadataSetWorkingDirectoryResult, Error> => "session.metadata.setWorkingDirectory";

        /// Re-tokenizes the session's existing messages against a model and returns aggregate token totals.
        params "Model identifier to use when re-tokenizing the session's existing messages."
        returns "Re-tokenize the session's existing messages against `modelId` and return the token totals. Useful for hosts that want an initial estimate of context usage on session resume, before the next agent turn fires `session.usage_info` events. Returns zeros for an empty session."
        experimental(rpc) pub async fn recompute_context_tokens(&self, params: MetadataRecomputeContextTokensRequest) -> Result<MetadataRecomputeContextTokensResult, Error> => "session.metadata.recomputeContextTokens";

    }

    SessionRpcMode {
        /// Gets the current agent interaction mode.
        returns "The session mode the agent is operating in"
        experimental(rpc) pub async fn get(&self) -> Result<SessionMode, Error> => "session.mode.get";

        /// Sets the current agent interaction mode.
        params "Agent interaction mode to apply to the session."
        returns "Outcome of a session mode change, including any model switch it triggered and follow-up the host must perform."
        experimental(rpc) pub async fn set(&self, params: ModeSetRequest) -> Result<ModeSetResult, Error> => "session.mode.set";

    }

    SessionRpcModel {
        /// Gets the session's authoritative model snapshot, including the committed Auto preference and any newer unclaimed Auto preference waiting for a future user turn.
        returns "The session's authoritative model snapshot. Auto preference fields are configuration for the virtual `auto` model and do not change the selected model identifier. The context tier is restored from the session journal on resume."
        experimental(rpc) pub async fn get_current(&self) -> Result<CurrentModel, Error> => "session.model.getCurrent";

        /// Gets the session's authoritative model snapshot, including the committed Auto preference and any newer unclaimed Auto preference waiting for a future user turn.
        params "Optional caller inputs for the current model snapshot."
        returns "The session's authoritative model snapshot. Auto preference fields are configuration for the virtual `auto` model and do not change the selected model identifier. The context tier is restored from the session journal on resume."
        experimental(rpc) pub(crate) async fn get_current_with_params(&self, params: ModelGetCurrentRequest) -> Result<CurrentModel, Error> => "session.model.getCurrent";

        /// Reads the session's cached startup model state without fetching a catalog or resolving credentials. An interactive host can claim the one-time enablement prompt after applying its startup configuration. Claims remain shared with the owning host and are scoped to this session's lifetime.
        params "Options for a host's startup model admission check."
        returns "A cached startup model snapshot and an optional one-time enablement prompt. This check never resolves credentials or fetches a catalog."
        experimental(rpc) pub async fn startup_admission(&self, params: ModelStartupAdmissionRequest) -> Result<ModelStartupAdmissionResult, Error> => "session.model.startupAdmission";

        /// Switches the session to a model and optional reasoning configuration.
        params "Target model identifier and optional reasoning effort, summary, capability overrides, and context tier."
        returns "The model identifier active on the session after the switch."
        experimental(rpc) pub async fn switch_to(&self, params: ModelSwitchToRequest) -> Result<ModelSwitchToResult, Error> => "session.model.switchTo";

        /// Requests an Auto preference change without changing the session's selected model. The latest unclaimed request wins; the runtime commits it only after a later prompt using the `auto` model mints a usable model and token pair. A `pending` response confirms that the request was accepted, not that it committed. Observe eventual success through `session.model_change`, failure through the ephemeral `session.auto_tier_switch_failed` event, or current unclaimed state through `session.model.getCurrent`.
        params "An Auto preference request for the session. This updates Auto configuration only; it does not change the selected model to `auto`."
        returns "Immediate acknowledgement and Auto preference snapshot after a switch request. This result never implies that a pending preference committed."
        experimental(rpc) pub async fn switch_auto_tier(&self, params: ModelSwitchAutoTierRequest) -> Result<ModelSwitchAutoTierResult, Error> => "session.model.switchAutoTier";

        /// Requests a Copilot Fusion tier without changing the session's selected model, naming the tier as the CLI's `--fusion-tier` does. The runtime resolves the tier to the Auto routing preference it stands for and then behaves exactly like `switchAutoTier`: the latest unclaimed request wins, and the runtime commits it only after a later prompt using the `auto` model mints a usable model and token pair.
        params "A Copilot Fusion tier request for the session, named as the CLI's `--fusion-tier` names it. The runtime resolves the tier to the Auto routing preference it stands for and requests that preference exactly as `switchAutoTier` does. This updates Auto configuration only; it does not change the selected model to `auto`."
        returns "Immediate acknowledgement and Auto preference snapshot after a switch request. This result never implies that a pending preference committed."
        experimental(rpc) pub async fn switch_fusion_tier(&self, params: ModelSwitchFusionTierRequest) -> Result<ModelSwitchAutoTierResult, Error> => "session.model.switchFusionTier";

        /// Replaces or clears the host-supplied model allowlist for a running session.
        params "Host-supplied exact model selection IDs to allow for this running session. CAPI IDs are intersected with repository `.github/allowed_models.txt` policy; provider-qualified IDs remain exempt from repository-only policy but are restricted by this host list. Omit or pass null to clear the host restriction; an explicit empty or disjoint list is rejected. Validation and pre-selection fallback failures preserve the previous restriction. Failures after a fallback selection commits retain the new restriction and selected model; callers should inspect current session state after such an error."
        returns "The applied host allowlist and effective session model policy after intersection."
        experimental(rpc) pub async fn set_allowed_models(&self, params: ModelSetAllowedModelsRequest) -> Result<ModelSetAllowedModelsResult, Error> => "session.model.setAllowedModels";

        /// Updates the session's reasoning effort without changing the selected model.
        params "Reasoning effort level to apply to the currently selected model."
        returns "Update the session's reasoning effort without changing the selected model. Use `switchTo` instead when you also need to change the model. The runtime applies the effort to the next new model request, including tool continuations, without changing retries of an already-started request."
        experimental(rpc) pub async fn set_reasoning_effort(&self, params: ModelSetReasoningEffortRequest) -> Result<ModelSetReasoningEffortResult, Error> => "session.model.setReasoningEffort";

        /// Reads pricing, enablement, entitled reasoning policy, and selectable context tiers from the session's cached and registered model catalog. IDE and protocol hosts use this to render model selectors without duplicating runtime policy. This read never resolves credentials or fetches a catalog. Call session.model.list first; ready remains false until a cached or registered model catalog is available.
        returns "Policy from cached and registered models without a network request."
        experimental(rpc) pub async fn get_selection_policy(&self) -> Result<ModelSelectionPolicy, Error> => "session.model.getSelectionPolicy";

        /// Reads pricing, enablement, entitled reasoning policy, and selectable context tiers from the session's cached and registered model catalog. IDE and protocol hosts use this to render model selectors without duplicating runtime policy. This read never resolves credentials or fetches a catalog. Call session.model.list first; ready remains false until a cached or registered model catalog is available.
        params "Optional caller inputs for model selection policy."
        returns "Policy from cached and registered models without a network request."
        experimental(rpc) pub(crate) async fn get_selection_policy_with_params(&self, params: ModelGetSelectionPolicyRequest) -> Result<ModelSelectionPolicy, Error> => "session.model.getSelectionPolicy";

        /// Updates the session's service tier preference without changing the selected model or its other settings.
        params "Service tier preference to apply to the session's model requests."
        returns "The service tier preference recorded on the session. The runtime applies it from the next model request, including tool continuations and retries in the current turn."
        experimental(rpc) pub async fn set_service_tier(&self, params: ModelSetServiceTierRequest) -> Result<ModelSetServiceTierResult, Error> => "session.model.setServiceTier";

        /// Computes whether the session's current model shows reasoning summaries and how a host should present them: the default Ctrl+T visibility, reasoning headers, the hidden-summaries hint, and whether a persisted `showReasoning` setting is redundant. The runtime folds in the session's model catalog, selection and reasoning-summaries experiment assignment; the host supplies only its own persisted setting and current visibility. This method reads the session's resolved model catalog rather than resolving it, so call `session.model.list` first on a session that has not listed models or run a turn; until then the result is `ready: false`. A session that resolves models without a Copilot catalog, that is a BYOK registry or an alternate provider, never caches one and stays `ready: false`.
        params "Host presentation state the reasoning-summaries policy depends on."
        returns "Reasoning-summaries presentation policy for the session's current model."
        experimental(rpc) pub async fn get_reasoning_summaries(&self, params: ModelGetReasoningSummariesRequest) -> Result<ModelGetReasoningSummariesResult, Error> => "session.model.getReasoningSummaries";

        /// Lists models available to this session using its own auth and integration context. Connected hosts (CLI TUI, GitHub App) should call this through the session client so remote sessions return the remote CLI's available models rather than the caller's.
        returns "The list of models available to this session."
        experimental(rpc) pub async fn list(&self) -> Result<SessionModelList, Error> => "session.model.list";

        /// Lists models available to this session using its own auth and integration context. Connected hosts (CLI TUI, GitHub App) should call this through the session client so remote sessions return the remote CLI's available models rather than the caller's.
        params "Optional listing options."
        returns "The list of models available to this session."
        experimental(rpc) pub async fn list_with_params(&self, params: ModelListRequest) -> Result<SessionModelList, Error> => "session.model.list";

    }

    SessionRpcName {
        /// Gets the session's friendly name.
        returns "The session's friendly name, or null when not yet set."
        experimental(rpc) pub async fn get(&self) -> Result<NameGetResult, Error> => "session.name.get";

        /// Sets the session's friendly name.
        params "New friendly name to apply to the session."
        experimental(rpc) pub async fn set(&self, params: NameSetRequest) -> Result<(), Error> => "session.name.set", discard serde::de::IgnoredAny;

        /// Persists an auto-generated session summary as the session's name when no user-set name exists.
        params "Auto-generated session summary to apply as the session's name when no user-set name exists."
        returns "Indicates whether the auto-generated summary was applied as the session's name."
        experimental(rpc) pub async fn set_auto(&self, params: NameSetAutoRequest) -> Result<NameSetAutoResult, Error> => "session.name.setAuto";

    }

    SessionRpcNextActionPrediction {
        /// Reports what the user did with a Next Action Prediction suggestion.
        params "What the user did with a Next Action Prediction suggestion."
        experimental(rpc) pub async fn report_interaction(&self, params: NextActionPredictionReportInteractionRequest) -> Result<(), Error> => "session.nextActionPrediction.reportInteraction", discard serde::de::IgnoredAny;

        /// Reports the state of this connection's chat composer or a question's answer box, so the runtime doesn't steer over a user who is typing.
        params "The state of one of the client's inputs, keyed by connection and `inputId`; debounce updates to about 0.4 s."
        experimental(rpc) pub async fn update_input(&self, params: NextActionPredictionUpdateInputRequest) -> Result<(), Error> => "session.nextActionPrediction.updateInput", discard serde::de::IgnoredAny;

        /// Asks for a Next Action Prediction suggestion now: a reply while the agent waits, a steer while it works, or the rest of what the user is typing. Report the input with `updateInput` first. Waits for the prediction, whose suggestion is also published in `next_action_prediction.changed`.
        returns "What came of a `suggest` request: a suggestion's `id`, or why there is none. The suggestion is also in `next_action_prediction.changed`."
        experimental(rpc) pub async fn suggest(&self) -> Result<NextActionPredictionSuggestResult, Error> => "session.nextActionPrediction.suggest";

        /// Replaces the host client's typed external-session context for this session's Next Action Prediction. The data stays in memory until replaced or the session ends.
        params "The user's sessions the client lists that the runtime doesn't run. This session keeps them in memory only."
        experimental(rpc) pub async fn report_sessions(&self, params: NextActionPredictionReportSessionsRequest) -> Result<(), Error> => "session.nextActionPrediction.reportSessions", discard serde::de::IgnoredAny;

    }

    SessionRpcOptions {
        /// Patches the genuinely-mutable subset of session options.
        params "Patch of mutable session options to apply to the running session."
        returns "Indicates whether the session options patch was applied successfully."
        experimental(rpc) pub async fn update(&self, params: SessionUpdateOptionsParams) -> Result<SessionUpdateOptionsResult, Error> => "session.options.update";

    }

    SessionRpcPermissions {
        /// Replaces selected session permission fields, including rules, paths, URLs, exclusions, allow-all flags, user-authored judge instructions, bounded host-supplied advisory judge context, owner-authenticated session authority, host-bound targets, delegated user messages, typed ephemeral authority grants, and the owner's host-policy declaration for its own tools.
        params "Patch of permission policy fields to apply (omit a field to leave it unchanged)."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn configure(&self, params: PermissionsConfigureParams) -> Result<PermissionsConfigureResult, Error> => "session.permissions.configure";

        /// Provides a decision for a pending tool permission request.
        params "Pending permission request ID and the decision to apply (approve/reject and scope)."
        returns "Indicates whether the permission decision was applied; false when the request was already resolved."
        experimental(rpc) pub async fn handle_pending_permission_request(&self, params: PermissionDecisionRequest) -> Result<PermissionRequestResult, Error> => "session.permissions.handlePendingPermissionRequest";

        /// Reconstructs the set of pending tool permission requests from the session's event history.
        returns "List of pending permission requests reconstructed from event history."
        experimental(rpc) pub async fn pending_requests(&self) -> Result<PendingPermissionRequestList, Error> => "session.permissions.pendingRequests";

        /// Enables or disables automatic approval of tool permission requests for the session.
        params "Allow-all toggle for tool permission requests, with an optional telemetry source."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn set_approve_all(&self, params: PermissionsSetApproveAllRequest) -> Result<PermissionsSetApproveAllResult, Error> => "session.permissions.setApproveAll";

        /// Sets the permission mode for the session. `manual` follows the normal approval flow, `assisted` attaches LLM safety recommendations, and `allow-all` automatically approves permission requests. The result returns the authoritative post-mutation mode so callers can update local state without racing the `session.permissions_changed` notification.
        params "Permission mode to apply for the session."
        returns "Indicates whether the requested permission mode was applied and reports the authoritative post-mutation mode."
        experimental(rpc) pub async fn set_mode(&self, params: PermissionsSetModeRequest) -> Result<PermissionsSetModeResult, Error> => "session.permissions.setMode";

        /// Returns the current permission mode for the session.
        returns "Current permission mode."
        experimental(rpc) pub async fn get_mode(&self) -> Result<PermissionsGetModeResult, Error> => "session.permissions.getMode";

        /// Returns the approval modes currently available under the session's feature and managed permission policy. This read does not change permissions; mutations must still check their authoritative result because policy may change.
        returns "Available permission modes, derived from current session policy."
        experimental(rpc) pub async fn get_capabilities(&self) -> Result<PermissionsCapabilities, Error> => "session.permissions.getCapabilities";

        /// Adds or removes session-scoped or location-scoped permission rules.
        params "Scope and add/remove instructions for modifying session- or location-scoped permission rules."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn modify_rules(&self, params: PermissionsModifyRulesParams) -> Result<PermissionsModifyRulesResult, Error> => "session.permissions.modifyRules";

        /// Reads effective escalation and the original launch baseline from the session permission owner.
        returns "Effective permission escalation and the original launch baseline."
        experimental(rpc) pub async fn get_allow_all(&self) -> Result<SessionPermissionsGetAllowAllResult, Error> => "session.permissions.getAllowAll";

        /// Checks standing MCP sampling approval against the session's live permission policy. Conditional sandbox-only blanket approval does not preapprove sampling; explicit server and wildcard sampling grants remain effective.
        params "MCP server whose standing sampling approval should be checked."
        returns "Standing sampling approval under the session's current permission policy."
        experimental(rpc) pub async fn check_sampling_approval(&self, params: SessionPermissionsCheckSamplingApprovalParams) -> Result<PermissionsCheckSamplingApprovalResult, Error> => "session.permissions.checkSamplingApproval";

        /// Checks whether the session's current managed policy requires review of a permission request.
        params "Permission request to evaluate against the session's current managed policy."
        returns "True when the session's current managed policy requires review."
        experimental(rpc) pub async fn managed_review_required(&self, params: SessionPermissionsManagedReviewRequiredParams) -> Result<SessionPermissionsManagedReviewRequiredResult, Error> => "session.permissions.managedReviewRequired";

        /// Reads whether permission prompts must produce session events after pending original-host permission updates settle. Hosts use this authoritative state before a temporary permission provider takes ownership.
        returns "Whether permission prompts must produce session events."
        experimental(rpc) pub async fn get_required(&self) -> Result<SessionPermissionsGetRequiredResult, Error> => "session.permissions.getRequired";

        /// Sets a direct host requirement for permission events, or registers and releases a connection-scoped provider without overriding later host controls.
        params "Toggles whether permission prompts should be bridged into session events for this client."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn set_required(&self, params: PermissionsSetRequiredRequest) -> Result<PermissionsSetRequiredResult, Error> => "session.permissions.setRequired";

        /// Clears session-scoped tool approvals and, for full resets, exact session-approved paths.
        params "Clears session-scoped tool approvals and optionally clears location-scoped approvals and exact session-approved paths."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn reset_session_approvals(&self, params: PermissionsResetSessionApprovalsRequest) -> Result<PermissionsResetSessionApprovalsResult, Error> => "session.permissions.resetSessionApprovals";

        /// Clears, in memory only, the allow-all and assisted-approval posture that resuming the session restored from its history. No permission event is recorded, so a later resume restores the user's choice again. A headless caller, which has no one to approve requests, calls it before configuring permissions from its own flags.
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn clear_resume_escalation(&self) -> Result<PermissionsClearResumeEscalationResult, Error> => "session.permissions.clearResumeEscalation";

        /// Notifies the runtime that a permission prompt UI has been shown to the user.
        params "Notification payload describing the permission prompt that the client just rendered."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn notify_prompt_shown(&self, params: PermissionPromptShownNotification) -> Result<PermissionsNotifyPromptShownResult, Error> => "session.permissions.notifyPromptShown";

        /// Reports that a client rendered a pending permission prompt. Fires the notification hook with the runtime-captured message and original owner. Returns false if the request no longer exists.
        params "A rendered prompt for one runtime-owned permission request."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn notify_pending_prompt_shown(&self, params: SessionPermissionsNotifyPendingPromptShownParams) -> Result<PermissionsNotifyPromptShownResult, Error> => "session.permissions.notifyPendingPromptShown";

    }

    SessionRpcPermissionsAdditionalDirectories {
        /// Returns the session's model-facing additional directory ledger, separate from its tool-access grants.
        returns "The session's model-facing additional directory ledger, separate from its tool-access grants."
        experimental(rpc) pub async fn list(&self) -> Result<PermissionsAdditionalDirectoriesListResult, Error> => "session.permissions.additionalDirectories.list";

    }

    SessionRpcPermissionsFolderTrust {
        /// Reports whether a folder is trusted according to the user's folder trust state.
        params "Folder path to check for trust."
        returns "Folder trust check result."
        experimental(rpc) pub async fn is_trusted(&self, params: FolderTrustCheckParams) -> Result<FolderTrustCheckResult, Error> => "session.permissions.folderTrust.isTrusted";

        /// Trusts the session's current working directory without changing the saved trusted-folders list. The path must match the current directory, so a stale confirmation cannot trust a different workspace. Retained host policy still applies.
        params "Folder path to add to trusted folders."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn add_session_trusted(&self, params: FolderTrustAddParams) -> Result<PermissionsFolderTrustAddTrustedResult, Error> => "session.permissions.folderTrust.addSessionTrusted";

        /// Adds a folder to the user's trusted folders list.
        params "Folder path to add to trusted folders."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn add_trusted(&self, params: FolderTrustAddParams) -> Result<PermissionsFolderTrustAddTrustedResult, Error> => "session.permissions.folderTrust.addTrusted";

    }

    SessionRpcPermissionsLocations {
        /// Resolves the permission location key and type for a working directory. Sessions sharing another session's permission service use that owner's working directory.
        params "Working directory to resolve into a location-permissions key."
        returns "Resolved location-permissions key and type."
        experimental(rpc) pub async fn resolve(&self, params: PermissionLocationResolveParams) -> Result<PermissionLocationResolveResult, Error> => "session.permissions.locations.resolve";

        /// Applies persisted location-scoped tool approvals and allowed directories for a working directory to this session's permission service. Sessions sharing another session's permission service use that owner's working directory.
        params "Working directory to load persisted location permissions for."
        returns "Summary of persisted location permissions applied to the session."
        experimental(rpc) pub async fn apply(&self, params: PermissionLocationApplyParams) -> Result<PermissionLocationApplyResult, Error> => "session.permissions.locations.apply";

        /// Persists a tool approval for a permission location and applies its rules to this session's live permission service.
        params "Location-scoped tool approval to persist."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn add_tool_approval(&self, params: PermissionLocationAddToolApprovalParams) -> Result<PermissionsLocationsAddToolApprovalResult, Error> => "session.permissions.locations.addToolApproval";

    }

    SessionRpcPermissionsPaths {
        /// Returns the session's recursive directory grants, exact session-approved paths, and primary working directory.
        returns "Snapshot of the session's recursive directory grants, exact session-approved paths, and primary working directory."
        experimental(rpc) pub async fn list(&self) -> Result<PermissionPathsList, Error> => "session.permissions.paths.list";

        /// Adds a directory to the session's allow-list and activates conventional skill and agent definitions under it.
        params "Directory path to add to the session's allowed directories."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn add(&self, params: PermissionPathsAddParams) -> Result<PermissionsPathsAddResult, Error> => "session.permissions.paths.add";

        /// Updates the session's primary working directory used by the permission policy.
        params "Directory path to set as the session's new primary working directory."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn update_primary(&self, params: PermissionPathsUpdatePrimaryParams) -> Result<PermissionsPathsUpdatePrimaryResult, Error> => "session.permissions.paths.updatePrimary";

        /// Reports whether a path falls within any of the session's allowed directories.
        params "Path to evaluate against the session's allowed directories."
        returns "Indicates whether the supplied path is within the session's allowed directories."
        experimental(rpc) pub async fn is_path_within_allowed_directories(&self, params: PermissionPathsAllowedCheckParams) -> Result<PermissionPathsAllowedCheckResult, Error> => "session.permissions.paths.isPathWithinAllowedDirectories";

        /// Reports whether a path falls within the session's workspace (primary) directory.
        params "Path to evaluate against the session's workspace (primary) directory."
        returns "Indicates whether the supplied path is within the session's workspace directory."
        experimental(rpc) pub async fn is_path_within_workspace(&self, params: PermissionPathsWorkspaceCheckParams) -> Result<PermissionPathsWorkspaceCheckResult, Error> => "session.permissions.paths.isPathWithinWorkspace";

    }

    SessionRpcPermissionsUrls {
        /// Toggles the runtime's URL-permission policy between unrestricted and restricted modes.
        params "Whether the URL-permission policy should run in unrestricted mode."
        returns "Indicates whether the operation succeeded."
        experimental(rpc) pub async fn set_unrestricted_mode(&self, params: PermissionUrlsSetUnrestrictedModeParams) -> Result<PermissionsUrlsSetUnrestrictedModeResult, Error> => "session.permissions.urls.setUnrestrictedMode";

    }

    SessionRpcPlan {
        /// Reads the session plan file from the workspace.
        returns "Existence, contents, and resolved path of the session plan file."
        experimental(rpc) pub async fn read(&self) -> Result<PlanReadResult, Error> => "session.plan.read";

        /// Writes new content to the session plan file.
        params "Replacement contents to write to the session plan file."
        experimental(rpc) pub async fn update(&self, params: PlanUpdateRequest) -> Result<(), Error> => "session.plan.update", discard serde::de::IgnoredAny;

        /// Deletes the session plan file from the workspace.
        experimental(rpc) pub async fn delete(&self) -> Result<(), Error> => "session.plan.delete", discard serde::de::IgnoredAny;

        /// Reads todo rows from the session SQL database for plan rendering.
        returns "Todo rows read from the session SQL database. Empty when no session database is available."
        experimental(rpc) pub async fn read_sql_todos(&self) -> Result<PlanReadSqlTodosResult, Error> => "session.plan.readSqlTodos";

        /// Reads todo rows AND dependency edges from the session SQL database for structured progress UI. Same defensive behavior as readSqlTodos — returns empty arrays when the database, tables, or columns aren't available. Clients should call this on session start and after every `session.todos_changed` event to refresh structured-UI rendering.
        returns "Todo rows + dependency edges read from the session SQL database."
        experimental(rpc) pub async fn read_sql_todos_with_dependencies(&self) -> Result<PlanReadSqlTodosWithDependenciesResult, Error> => "session.plan.readSqlTodosWithDependencies";

    }

    SessionRpcPlugins {
        /// Lists globally installed, live, built-in, and enterprise-managed desired plugins using the live session's authoritative account, working directory, and retained managed policy.
        returns "Plugins installed for the session, with their enabled state and version metadata."
        experimental(rpc) pub async fn list(&self) -> Result<PluginList, Error> => "session.plugins.list";

        /// Installs a plugin using the live session's authoritative account, working directory, and retained managed policy.
        params "Plugin source resolved relative to the session's authoritative working directory."
        returns "Result of installing a plugin."
        experimental(rpc) pub async fn install(&self, params: SessionPluginsInstallRequest) -> Result<PluginInstallResult, Error> => "session.plugins.install";

        /// Uninstalls a plugin when permitted by the live session's retained managed policy.
        params "Name (or spec) of the plugin to uninstall."
        experimental(rpc) pub async fn uninstall(&self, params: PluginsUninstallRequest) -> Result<(), Error> => "session.plugins.uninstall", discard serde::de::IgnoredAny;

        /// Updates an installed plugin using the live session's authoritative account, working directory, and retained managed policy.
        params "Name (or spec) of the plugin to update."
        returns "Result of updating a single plugin."
        experimental(rpc) pub async fn update(&self, params: PluginsUpdateRequest) -> Result<PluginUpdateResult, Error> => "session.plugins.update";

        /// Enables installed plugins when permitted by the live session's retained managed policy.
        params "Plugin names (or specs) to enable in the session's authoritative working directory."
        experimental(rpc) pub async fn enable(&self, params: SessionPluginsEnableRequest) -> Result<(), Error> => "session.plugins.enable", discard serde::de::IgnoredAny;

        /// Disables installed plugins when permitted by the live session's retained managed policy.
        params "Plugin names (or specs) to disable in the session's authoritative working directory."
        experimental(rpc) pub async fn disable(&self, params: SessionPluginsDisableRequest) -> Result<(), Error> => "session.plugins.disable", discard serde::de::IgnoredAny;

        /// Reads Team and managed soft plugin defaults for the live session. Does not install plugins or persist user preferences.
        returns "Soft plugin defaults for this session, without persistent user preferences or hard policy."
        experimental(rpc) pub async fn get_defaults(&self) -> Result<SessionPluginDefaults, Error> => "session.plugins.getDefaults";

        /// Compares an installed plugin version with its cached marketplace catalog. Never fetches or refreshes the checkout.
        params "Identifies a plugin and its configured marketplace without accepting configuration or policy overrides."
        returns "Update availability without installation or checkout mutation. An error means availability is unknown."
        experimental(rpc) pub async fn check_update(&self, params: PluginCheckUpdateRequest) -> Result<PluginUpdateCheckResult, Error> => "session.plugins.checkUpdate";

        /// Reloads the session's plugin set, refreshing MCP servers, custom agents, hooks, and skills cache so SDK-driven changes via `server.plugins.*` take effect immediately.
        experimental(rpc) pub async fn reload(&self) -> Result<(), Error> => "session.plugins.reload", discard serde::de::IgnoredAny;

        /// Reloads the session's plugin set, refreshing MCP servers, custom agents, hooks, and skills cache so SDK-driven changes via `server.plugins.*` take effect immediately.
        params "Optional flags controlling which side effects the reload performs."
        experimental(rpc) pub async fn reload_with_params(&self, params: PluginsReloadRequest) -> Result<(), Error> => "session.plugins.reload", discard serde::de::IgnoredAny;

        /// Installs or updates the plugins the session's managed settings require now, without waiting for the next automatic attempt after a failure, then reloads plugins. Reports progress and failures with the same `session.info` and `session.warning` events as automatic preparation. Fails when the runtime does not prepare managed plugins for the session.
        returns "Per-plugin outcomes of retrying the plugins required by the session's managed settings."
        experimental(rpc) pub async fn retry_managed(&self) -> Result<SessionPluginsRetryManagedResult, Error> => "session.plugins.retryManaged";

        /// Installs or updates the plugins the session's managed settings require now, without waiting for the next automatic attempt after a failure, then reloads plugins. Reports progress and failures with the same `session.info` and `session.warning` events as automatic preparation. Fails when the runtime does not prepare managed plugins for the session.
        params "Plugins required by the session's managed settings to install or update again."
        returns "Per-plugin outcomes of retrying the plugins required by the session's managed settings."
        experimental(rpc) pub async fn retry_managed_with_params(&self, params: SessionPluginsRetryManagedRequest) -> Result<SessionPluginsRetryManagedResult, Error> => "session.plugins.retryManaged";

    }

    SessionRpcPluginsMarketplaces {
        /// Lists registered and enterprise-managed desired marketplaces using the live session's retained policy.
        returns "All registered marketplaces, including built-in defaults."
        experimental(rpc) pub async fn list(&self) -> Result<MarketplaceListResult, Error> => "session.plugins.marketplaces.list";

        /// Adds a marketplace when permitted by the live session's retained managed policy.
        params "Marketplace source and optional working directory for relative-path resolution."
        returns "Result of registering a new marketplace."
        experimental(rpc) pub async fn add(&self, params: PluginsMarketplacesAddRequest) -> Result<MarketplaceAddResult, Error> => "session.plugins.marketplaces.add";

        /// Removes a marketplace when permitted by the live session's retained managed policy.
        params "Name of the marketplace to remove and an optional force flag."
        returns "Outcome of the remove attempt, including dependent-plugin info when applicable."
        experimental(rpc) pub async fn remove(&self, params: PluginsMarketplacesRemoveRequest) -> Result<MarketplaceRemoveResult, Error> => "session.plugins.marketplaces.remove";

        /// Browses a marketplace resolved through the live session's working directory and retained managed policy.
        params "Name of the marketplace whose plugin catalog to fetch."
        returns "Plugins advertised by the marketplace."
        experimental(rpc) pub async fn browse(&self, params: PluginsMarketplacesBrowseRequest) -> Result<MarketplaceBrowseResult, Error> => "session.plugins.marketplaces.browse";

        /// Refreshes marketplaces resolved through the live session's working directory and retained managed policy.
        returns "Result of refreshing one or more marketplace catalogs."
        experimental(rpc) pub async fn refresh(&self) -> Result<MarketplaceRefreshResult, Error> => "session.plugins.marketplaces.refresh";

        /// Refreshes marketplaces resolved through the live session's working directory and retained managed policy.
        params "Optional marketplace name; omit to refresh all."
        returns "Result of refreshing one or more marketplace catalogs."
        experimental(rpc) pub async fn refresh_with_params(&self, params: PluginsMarketplacesRefreshRequest) -> Result<MarketplaceRefreshResult, Error> => "session.plugins.marketplaces.refresh";

        /// Searches all configured plugin marketplaces using the session's authoritative configuration, credentials, working directory, and managed policy. Returns installation state and partial errors. This is not Agent Finder search.
        params "Searches all configured plugin marketplaces, not the Agent Finder catalog."
        returns "Matching plugins across configured marketplaces, with partial failures."
        experimental(rpc) pub async fn search(&self, params: PluginMarketplaceSearchRequest) -> Result<PluginMarketplaceSearchResult, Error> => "session.plugins.marketplaces.search";

        /// Probes a configured marketplace's revision without refreshing or creating its cached checkout.
        params "Identifies a marketplace to probe without refreshing its checkout."
        returns "Update availability without installation or checkout mutation. An error means availability is unknown."
        experimental(rpc) pub async fn check_update(&self, params: PluginMarketplaceCheckUpdateRequest) -> Result<PluginUpdateCheckResult, Error> => "session.plugins.marketplaces.checkUpdate";

    }

    SessionRpcProvider {
        /// Returns the provider endpoint and credentials the session is currently configured to talk to, so the caller can make inference calls directly against the same backend the session uses.
        returns "A snapshot of the provider endpoint the session is currently configured to talk to."
        experimental(rpc) pub async fn get_endpoint(&self) -> Result<ProviderEndpoint, Error> => "session.provider.getEndpoint";

        /// Returns the provider endpoint and credentials the session is currently configured to talk to, so the caller can make inference calls directly against the same backend the session uses.
        params "Optional model identifier to scope the endpoint snapshot to."
        returns "A snapshot of the provider endpoint the session is currently configured to talk to."
        experimental(rpc) pub async fn get_endpoint_with_params(&self, params: ProviderGetEndpointRequest) -> Result<ProviderEndpoint, Error> => "session.provider.getEndpoint";

        /// Adds BYOK providers and/or models to the session's registry at runtime, extending the additive registry built from the session's `providers`/`models` options. Both fields are optional, so a call may add providers only, models only, or both. Within a single call providers are registered before models, so a model may reference a provider added in the same call; across calls a model may reference any provider already registered (from session creation or a prior add). An existing provider can be included with new models when its connection settings match; conflicting settings and repeated models are rejected. A matching saved provider can supply current authentication, and omitted authentication is otherwise preserved from the live provider. A model whose referenced provider is not registered by the end of the call is rejected. Newly added models become selectable via `model.list` / `model.switchTo` and are inherited by sub-agents spawned afterwards.
        params "BYOK providers and/or models to add to the session's registry at runtime. Both fields are optional; provide providers, models, or both."
        returns "The selectable model entries synthesized for the models added by this call."
        experimental(rpc) pub async fn add(&self, params: ProviderAddRequest) -> Result<ProviderAddResult, Error> => "session.provider.add";

        /// Updates one provider's connection settings in this session's BYOK registry while preserving its saved credential and sibling models.
        params "Request to update one provider's connection settings in a single session."
        experimental(rpc) pub async fn update_provider(&self, params: SessionProviderUpdateProviderParams) -> Result<(), Error> => "session.provider.updateProvider", discard serde::de::IgnoredAny;

        /// Updates one model in this session's BYOK registry without replacing sibling models or unrelated provider registrations.
        params "Request to update one provider-local model in a single session."
        experimental(rpc) pub async fn update_model(&self, params: SessionProviderUpdateModelParams) -> Result<(), Error> => "session.provider.updateModel", discard serde::de::IgnoredAny;

        /// Atomically updates the session's BYOK provider and model registry by applying the supplied snapshot, replacing existing entries, updating models, or removing entries absent from the snapshot.
        params "Authoritative BYOK provider and model registry snapshot to apply atomically to the session."
        returns "The selectable model entries and selection ids synthesized for the synchronized BYOK models."
        experimental(rpc) pub async fn sync(&self, params: ProviderSyncRequest) -> Result<ProviderSyncResult, Error> => "session.provider.sync";

        /// Returns credential-free provider configuration status for the selected model. This does not validate provider credentials or contact the provider.
        returns "Credential-free provider configuration status for the selected model."
        experimental(rpc) pub async fn get_status(&self) -> Result<ProviderStatus, Error> => "session.provider.getStatus";

        /// Withdraws named host-managed models from the session's BYOK registry, leaving every other entry untouched. The scoped counterpart to `provider.sync`: a snapshot can only describe entries the caller knows about, so using it to remove one model silently withdraws rows registered by another source, such as a plugin calling `provider.add` at runtime. Naming what to remove leaves unrelated entries alone. Selection ids that are not registered are ignored, so withdrawal is idempotent. A provider is removed only when one of the withdrawn models was the last entry referencing it; a provider that simply has no models, which is the normal state while its rows are supplied by catalog discovery, is left in place.
        params "Host-managed model selection ids to withdraw from the session's BYOK registry."
        returns "What the withdrawal actually removed from the registry."
        experimental(rpc) pub async fn withdraw(&self, params: ProviderWithdrawRequest) -> Result<ProviderWithdrawResult, Error> => "session.provider.withdraw";

    }

    SessionRpcProviders {
        /// Returns adapter definitions and supported operations in this session's effective provider catalog, without running discovery. Does not list provider instances or select inference models.
        returns "Normalized model-provider adapter definitions available to the session, not discovered instances."
        experimental(rpc) pub async fn get_catalog(&self) -> Result<ModelProviderAdapterCatalog, Error> => "session.providers.getCatalog";

        /// Discovers reachable instances using an adapter from this session's effective provider catalog and provider-specific discovery input.
        params "Provider discovery parameters."
        returns "Provider instances found by a discovery operation."
        experimental(rpc) pub async fn discover(&self, params: ModelProviderDiscoverRequest) -> Result<ModelProviderDiscoverResult, Error> => "session.providers.discover";

        /// Gets current health and version information for a discovered model-provider instance.
        params "Provider status request parameters."
        returns "Current health information for a provider instance."
        experimental(rpc) pub async fn get_status(&self, params: ModelProviderGetStatusRequest) -> Result<ModelProviderStatus, Error> => "session.providers.getStatus";

    }

    SessionRpcProvidersModels {
        /// Lists models installed or otherwise available from a discovered model-provider instance.
        params "Provider model inventory request parameters."
        returns "Models offered for agent conversations by one provider instance. Adapters exclude known-incompatible models, but retain candidates with unknown capabilities. Listing does not guarantee compatibility."
        experimental(rpc) pub async fn list(&self, params: ModelProviderModelsListRequest) -> Result<DiscoveredModelList, Error> => "session.providers.models.list";

        /// Lists provider selection IDs already registered by catalog discovery in this session, in registry insertion order. Excludes explicitly configured model rows. Does not fetch catalogs, run discovery, or change model selection.
        returns "Selection IDs from the session's completed provider catalog discovery."
        experimental(rpc) pub async fn list_discovered(&self) -> Result<ModelProviderDiscoveredModelsResult, Error> => "session.providers.models.listDiscovered";

        /// Translates a discovered model into the provider and model configuration needed to use it, and reports whether each is already registered in this session. Prepares only: it registers nothing, writes nothing, and performs no provider requests.
        params "A discovered instance and one of its models to translate into provider configuration. Pass back the instance and model as returned by `session.providers.discover` and `session.providers.models.list`."
        returns "Provider configuration prepared from a discovered model. Preparing a plan changes nothing: it neither registers the model with the session nor writes durable configuration. To apply it, pass `provider` and `model` to `session.provider.add`, omitting whichever the dispositions report as already configured."
        experimental(rpc) pub async fn prepare_configuration(&self, params: ModelProviderPrepareConfigurationRequest) -> Result<ModelProviderConfigurationPlan, Error> => "session.providers.models.prepareConfiguration";

        /// Reads current cached provider-model availability under the session's allowed-model policy. Does not fetch a catalog or change registration, selection, or configuration.
        params "Reads current cached availability without fetching a remote model catalog."
        returns "Action-boundary availability of a registered provider model."
        experimental(rpc) pub async fn diagnose(&self, params: SessionProvidersModelsDiagnoseParams) -> Result<ModelProviderAvailabilityResult, Error> => "session.providers.models.diagnose";

    }

    SessionRpcQueue {
        /// Returns the local session's pending user-facing queued items and steering messages.
        returns "Snapshot of the session's pending queued items and immediate-steering messages."
        experimental(rpc) pub async fn pending_items(&self) -> Result<QueuePendingItemsResult, Error> => "session.queue.pendingItems";

        /// Moves an addressable queued item to a public visible position.
        params "Parameters for moving a queued item by stable id."
        returns "Result of moving a queued item."
        experimental(rpc) pub async fn move_item(&self, params: QueueMoveItemRequest) -> Result<QueueMoveItemResult, Error> => "session.queue.moveItem";

        /// Inserts a new queued message at a public visible position.
        params "Parameters for inserting a queued message at a public visible position."
        returns "Result of inserting a queued message."
        experimental(rpc) pub async fn insert_at(&self, params: QueueInsertAtRequest) -> Result<QueueInsertAtResult, Error> => "session.queue.insertAt";

        /// Removes an addressable queued item by its stable id.
        params "Parameters for removing a queued item by stable id."
        returns "Result of removing a queued item."
        experimental(rpc) pub async fn remove_at(&self, params: QueueRemoveAtRequest) -> Result<QueueRemoveAtResult, Error> => "session.queue.removeAt";

        /// Updates the text of an addressable single-message queue item.
        params "Parameters for editing a single queued message."
        returns "Result of editing a queued message."
        experimental(rpc) pub async fn update_text(&self, params: QueueUpdateTextRequest) -> Result<QueueUpdateTextResult, Error> => "session.queue.updateText";

        /// Atomically withdraws an unchanged user message of a local session: from the queued or steering lane while unconsumed, or from the running turn it started while the model has not answered it and nothing the user sent after it is pending. Withdrawing from the running turn interrupts that turn and removes its events from history. A client retaining the original draft may restore it only when removed is true.
        params "Conditional withdrawal of a single user message, from its queue or from the running turn it started."
        returns "Result of withdrawing a user message."
        experimental(rpc) pub async fn withdraw_message(&self, params: QueueWithdrawMessageRequest) -> Result<QueueWithdrawMessageResult, Error> => "session.queue.withdrawMessage";

        /// Atomically appends text and attachments to an unchanged, unconsumed local steering message. Returns updated=false if delivery or withdrawal already claimed the message.
        params "Append to one pending steering message without changing its identity or delivery position."
        returns "Result of editing a queued message."
        experimental(rpc) pub async fn append_steering(&self, params: QueueAppendSteeringRequest) -> Result<QueueUpdateTextResult, Error> => "session.queue.appendSteering";

        /// Duplicates an addressable queued item immediately after its source.
        params "Parameters for duplicating a queued item."
        returns "Result of duplicating a queued item."
        experimental(rpc) pub async fn duplicate_at(&self, params: QueueDuplicateAtRequest) -> Result<QueueDuplicateAtResult, Error> => "session.queue.duplicateAt";

        /// Acquires or releases the queued-lane drain pause.
        params "Parameters for acquiring or releasing the queued-lane drain pause. Acquisition is exclusive and non-idempotent: `paused: true` against an already-paused session fails with `queue_already_paused`. The pause is never released automatically — it is not tied to the caller's lifetime, so a client that exits without sending `paused: false` leaves the lane frozen. Release is unowned: `paused: false` clears the pause for any caller, including one that never acquired it."
        experimental(rpc) pub async fn set_drain_paused(&self, params: QueueSetDrainPausedRequest) -> Result<(), Error> => "session.queue.setDrainPaused", discard serde::de::IgnoredAny;

        /// Moves an addressable queued message into the live turn's steering lane.
        params "Parameters for steering a queued message into a live turn."
        returns "Result of trying to steer a queued message into a live turn."
        experimental(rpc) pub async fn send_now(&self, params: QueueSendNowRequest) -> Result<QueueSendNowResult, Error> => "session.queue.sendNow";

        /// Removes the most recently queued user-facing item (LIFO).
        returns "Indicates whether a user-facing pending item was removed."
        experimental(rpc) pub async fn remove_most_recent(&self) -> Result<QueueRemoveMostRecentResult, Error> => "session.queue.removeMostRecent";

        /// Clears all pending queued items on the local session.
        experimental(rpc) pub async fn clear(&self) -> Result<(), Error> => "session.queue.clear", discard serde::de::IgnoredAny;

    }

    SessionRpcRemote {
        /// Gets this session's runtime-registered Mission Control task URL, or null without an attachment. SDK clients can display task links without reconstructing service-specific URLs.
        returns "The runtime-registered task link for this session. The URL is null when no Mission Control attachment exists."
        experimental(rpc) pub async fn get_frontend_url(&self) -> Result<RemoteGetFrontendUrlResult, Error> => "session.remote.getFrontendUrl";

        /// Gets this session's runtime-registered Mission Control task URL, or null without an attachment. SDK clients can display task links without reconstructing service-specific URLs.
        params "Reads a registered task link. A trusted in-process CLI host can select its live local attachment."
        returns "The runtime-registered task link for this session. The URL is null when no Mission Control attachment exists."
        experimental(rpc) pub async fn get_frontend_url_with_params(&self, params: RemoteGetFrontendUrlRequest) -> Result<RemoteGetFrontendUrlResult, Error> => "session.remote.getFrontendUrl";

        /// Enables remote session export or steering.
        params "Optional remote session mode (\"off\", \"export\", or \"on\"); defaults to enabling both export and remote steering."
        returns "GitHub URL and remote export and steering state, with an optional warning when cloud session storage policy refuses export."
        experimental(rpc) pub async fn enable(&self, params: RemoteEnableRequest) -> Result<RemoteEnableResult, Error> => "session.remote.enable";

        /// Disables remote session export and steering.
        experimental(rpc) pub async fn disable(&self) -> Result<(), Error> => "session.remote.disable", discard serde::de::IgnoredAny;

        /// Persists a remote-steerability change emitted by the host as a session event.
        params "New remote-steerability state to persist as a `session.remote_steerable_changed` event."
        returns "Persist a steerability change as a `session.remote_steerable_changed` event. Used by the host (CLI / SDK consumer) when it has just finished enabling or disabling steering on a remote exporter that the runtime does not directly own."
        experimental(rpc) pub async fn notify_steerable_changed(&self, params: RemoteNotifySteerableChangedRequest) -> Result<RemoteNotifySteerableChangedResult, Error> => "session.remote.notifySteerableChanged";

    }

    SessionRpcSandbox {
        /// Returns whether managed policy requires sandbox enforcement and whether an enforcement failure has permanently blocked the session.
        returns "Managed sandbox enforcement state for a session."
        experimental(rpc) pub async fn get_enforcement_status(&self) -> Result<SandboxEnforcementStatus, Error> => "session.sandbox.getEnforcementStatus";

        /// Reads authoritative effective sandbox policy, source attribution and temporary choices for one live session.
        returns "Effective session policy and runtime-owned session choices."
        experimental(rpc) pub async fn get_state(&self) -> Result<SandboxSessionState, Error> => "session.sandbox.getState";

        /// Reads authoritative effective sandbox policy, source attribution and temporary choices for one live session.
        returns "Effective session policy and runtime-owned session choices."
        notes {
            ///
            /// Retains additional response fields without changing [`Self::get_state`].
        }
        experimental(rpc) pub async fn get_state_details(&self) -> Result<SandboxSessionStateDetails, Error> => "session.sandbox.getState";

        /// Clears temporary sandbox choices for one session and adopts the supplied preference under the current managed policy.
        params "Saved preference to adopt after clearing this session's temporary choices."
        returns "Effective session policy and runtime-owned session choices."
        experimental(rpc) pub async fn reset_session_choices(&self, params: SessionSandboxResetSessionChoicesParams) -> Result<SandboxSessionState, Error> => "session.sandbox.resetSessionChoices";

        /// Clears temporary sandbox choices for one session and adopts the supplied preference under the current managed policy.
        params "Saved preference to adopt after clearing this session's temporary choices."
        returns "Effective session policy and runtime-owned session choices."
        notes {
            ///
            /// Retains additional response fields without changing [`Self::reset_session_choices`].
        }
        experimental(rpc) pub async fn reset_session_choices_details(&self, params: SessionSandboxResetSessionChoicesParams) -> Result<SandboxSessionStateDetails, Error> => "session.sandbox.resetSessionChoices";

        /// Clears temporary sandbox choices for one session and adopts the supplied preference under the current managed policy.
        params "Saved preference to adopt after clearing this session's temporary choices."
        returns "Effective session policy and runtime-owned session choices."
        notes {
            ///
            /// Accepts [`SessionSandboxResetSessionChoicesOptions`], including inputs added after [`SessionSandboxResetSessionChoicesParams`].
            /// Returns the expanded response, including fields added after the original result.
        }
        experimental(rpc) pub async fn reset_session_choices_with_options(&self, params: SessionSandboxResetSessionChoicesOptions) -> Result<SandboxSessionStateDetails, Error> => "session.sandbox.resetSessionChoices";

        /// Lists possible secret-bearing environment variables available to new sandboxed shells that are not already covered by credential masking. Uses local name rules and known-provider host suggestions, never returns secret values, and changes no settings or network permissions. Returns no suggestions while the session is not sandboxed.
        returns "Possible unconfigured secrets in the sandbox shell environment, sorted by variable name, with no secret values."
        experimental(rpc) pub async fn get_credential_suggestions(&self) -> Result<SandboxCredentialSuggestionsResult, Error> => "session.sandbox.getCredentialSuggestions";

        /// Disables sandboxing for the remainder of the current session and approves the referenced pending sandbox-bypass permission request. The request is rejected unless the exact request is still pending and the effective sandbox policy permits bypass.
        params "Request to disable sandboxing for the current session while resolving an active sandbox-bypass permission prompt."
        returns "Result of attempting to disable sandboxing for the current session."
        experimental(rpc) pub async fn disable_for_session(&self, params: SandboxDisableForSessionRequest) -> Result<SandboxDisableForSessionResult, Error> => "session.sandbox.disableForSession";

        /// Adds the path offered by a pending sandbox escalation permission request's sandboxPathGrant to the session's sandbox policy and approves the request, so the blocked operation re-runs inside the sandbox rather than outside it. The request is rejected unless the exact request is still pending, carries a sandboxPathGrant, and the grant still takes effect under the current managed policy. Does not persist the path; hosts that store sandbox settings save it themselves. To accept the grant without re-running a blocked shell command, use session.sandbox.grantPathWithoutRerunForRequest.
        params "Request to accept the sandbox path grant offered on an active sandbox escalation permission prompt."
        returns "Result of accepting a sandbox path grant."
        experimental(rpc) pub async fn grant_path_for_request(&self, params: SandboxGrantPathForRequestRequest) -> Result<SandboxGrantPathForRequestResult, Error> => "session.sandbox.grantPathForRequest";

        /// Like session.sandbox.grantPathForRequest, adds the path offered by a pending sandbox escalation permission request's sandboxPathGrant to the session's sandbox policy and approves the request, but does not re-run the blocked shell command: the tool returns the blocked run's result to the agent with a note saying what was granted, so steps that run already completed are not repeated. Offer it when the request's sandboxPathGrant has rerunMayRepeatSideEffects. Only shell command requests are accepted. Runtimes that predate this method reject it as method-not-found and leave the request pending, so a host never gets a re-run it did not ask for. The request is rejected unless the exact request is still pending, carries a sandboxPathGrant, and the grant still takes effect under the current managed policy. Does not persist the path; hosts that store sandbox settings save it themselves.
        params "Request to accept the sandbox path grant offered on an active sandbox escalation permission prompt."
        returns "Result of accepting a sandbox path grant."
        experimental(rpc) pub async fn grant_path_without_rerun_for_request(&self, params: SandboxGrantPathForRequestRequest) -> Result<SandboxGrantPathForRequestResult, Error> => "session.sandbox.grantPathWithoutRerunForRequest";

        /// Checks fresh sandbox admission against the session's existing enforcement owner.
        experimental(rpc) pub async fn ensure_enforcement_available(&self) -> Result<(), Error> => "session.sandbox.ensureEnforcementAvailable", discard serde::de::IgnoredAny;

        /// Resolves endpoint-specific egress under the session sandbox and retains the original proxy lease.
        params "Remote MCP endpoint and the host's existing proxy secret directory."
        returns "Session-owned remote MCP egress decision. A denial forbids connection."
        experimental(rpc) pub async fn get_remote_mcp_egress(&self, params: SessionSandboxGetRemoteMcpEgressParams) -> Result<SessionSandboxGetRemoteMcpEgressResult, Error> => "session.sandbox.getRemoteMcpEgress";

    }

    SessionRpcSchedule {
        /// Lists the session's currently active scheduled prompts.
        returns "Snapshot of the currently active recurring prompts for this session."
        experimental(rpc) pub async fn list(&self) -> Result<ScheduleList, Error> => "session.schedule.list";

        /// Removes a scheduled prompt by id.
        params "Identifier of the scheduled prompt to remove."
        returns "Remove a scheduled prompt by id. The result entry is omitted if the id was unknown."
        experimental(rpc) pub async fn stop(&self, params: ScheduleStopRequest) -> Result<ScheduleStopResult, Error> => "session.schedule.stop";

    }

    SessionRpcShell {
        /// Starts a shell command, returning an RPC error if it cannot be spawned. The command runs as the leader of its own process group (POSIX) or in a dedicated job object (Windows), so a forced termination — via "shell.kill", the request timeout, or session disposal — signals that whole group/job rather than only the direct child. Two gaps are worth planning for: a command that exits on its own does not trigger that teardown, and on POSIX a descendant that moves itself into a new session or process group (for example via "setsid") leaves the signalled group, so either can leave a background process running.
        params "Shell command to run, with optional working directory and timeout in milliseconds. Spawn failures return an RPC error."
        returns "Identifier of the spawned shell process, usable with shell.kill while the process is running."
        experimental(rpc) pub async fn exec(&self, params: ShellExecRequest) -> Result<ShellExecResult, Error> => "session.shell.exec";

        /// Sends a signal to a shell process previously started via "shell.exec". The signal targets the command's whole process group (POSIX) or job object (Windows), so descendants still in that group are signalled too, not just the direct child. On POSIX a descendant that moved itself into a new session or process group (for example via "setsid") is no longer in the signalled group and survives.
        params "Identifier of a process previously returned by \"shell.exec\" and the signal to send."
        returns "Indicates whether the signal was delivered; false if the process was unknown or already exited."
        experimental(rpc) pub async fn kill(&self, params: ShellKillRequest) -> Result<ShellKillResult, Error> => "session.shell.kill";

        /// Executes a user-requested shell command through the session runtime.
        params "User-requested shell command and cancellation handle."
        returns "Result of a user-requested shell command."
        experimental(rpc) pub async fn execute_user_requested(&self, params: ShellExecuteUserRequestedRequest) -> Result<UserRequestedShellCommandResult, Error> => "session.shell.executeUserRequested";

        /// Cancels a user-requested shell command by request ID.
        params "User-requested shell execution cancellation handle."
        returns "Cancellation result for a user-requested shell command."
        experimental(rpc) pub async fn cancel_user_requested(&self, params: ShellCancelUserRequestedRequest) -> Result<CancelUserRequestedShellCommandResult, Error> => "session.shell.cancelUserRequested";

    }

    SessionRpcSkills {
        /// Lists skills available to the session.
        returns "Skills available to the session, with their enabled state."
        experimental(rpc) pub async fn list(&self) -> Result<SkillList, Error> => "session.skills.list";

        /// Returns complete local skill definitions and load diagnostics from the session's canonical inventory. Ensures the inventory is loaded without a separate discovery or managed-policy ingestion. Provider-backed skills are not local definitions.
        returns "Local definitions and diagnostics from an admitted runtime session."
        experimental(rpc) pub async fn get_definitions(&self) -> Result<LocalSkillDefinitionList, Error> => "session.skills.getDefinitions";

        /// Returns the skills that have been invoked during this session.
        returns "Skills invoked during this session, ordered by invocation time (most recent last)."
        experimental(rpc) pub async fn get_invoked(&self) -> Result<SkillsGetInvokedResult, Error> => "session.skills.getInvoked";

        /// Enables a skill for the session.
        params "Name of the skill to enable for the session."
        experimental(rpc) pub async fn enable(&self, params: SkillsEnableRequest) -> Result<(), Error> => "session.skills.enable", discard serde::de::IgnoredAny;

        /// Disables a skill for the session.
        params "Name of the skill to disable for the session."
        experimental(rpc) pub async fn disable(&self, params: SkillsDisableRequest) -> Result<(), Error> => "session.skills.disable", discard serde::de::IgnoredAny;

        /// Reloads skill definitions for the session.
        returns "Diagnostics from reloading skill definitions, with warnings and errors as separate lists."
        experimental(rpc) pub async fn reload(&self) -> Result<SkillsLoadDiagnostics, Error> => "session.skills.reload";

        /// Returns diagnostics from the session's most recent skill load without reloading definitions or waiting for MCP discovery.
        returns "Diagnostics from reloading skill definitions, with warnings and errors as separate lists."
        experimental(rpc) pub async fn get_diagnostics(&self) -> Result<SkillsLoadDiagnostics, Error> => "session.skills.getDiagnostics";

        /// Ensures the session's skill definitions have been loaded from disk.
        experimental(rpc) pub async fn ensure_loaded(&self) -> Result<(), Error> => "session.skills.ensureLoaded", discard serde::de::IgnoredAny;

    }

    SessionRpcTasks {
        /// Starts a background agent task in the session.
        params "Agent type, prompt, name, and optional description and model override for the new task."
        returns "Identifier assigned to the newly started background agent task."
        experimental(rpc) pub async fn start_agent(&self, params: TasksStartAgentRequest) -> Result<TasksStartAgentResult, Error> => "session.tasks.startAgent";

        /// Lists background tasks tracked by the session.
        returns "Background tasks currently tracked by the session."
        experimental(rpc) pub async fn list(&self) -> Result<TaskList, Error> => "session.tasks.list";

        /// Registers a client-owned task, or reclaims an orphaned task belonging to the same extension principal.
        params "Registers or reclaims a client-owned task."
        returns "Result of registering or reclaiming a client-owned task."
        experimental(rpc) pub async fn register(&self, params: TasksRegisterRequest) -> Result<TasksRegisterResult, Error> => "session.tasks.register";

        /// Publishes generic progress or a terminal outcome for a client-owned task.
        params "Updates a client-owned task."
        returns "Result of publishing a client-owned task update."
        experimental(rpc) pub async fn update(&self, params: TasksUpdateRequest) -> Result<TasksUpdateResult, Error> => "session.tasks.update";

        /// Refreshes metadata for any detached background shells the runtime knows about.
        returns "Refresh metadata for any detached background shells the runtime knows about. Use after a long pause to pick up exit/output state for shells running outside the agent loop."
        experimental(rpc) pub async fn refresh(&self) -> Result<TasksRefreshResult, Error> => "session.tasks.refresh";

        /// Waits for all in-flight background tasks and any follow-up turns to settle.
        returns "Wait until all in-flight background tasks (agents + shells) and any follow-up turns scheduled by their completions have settled. Returns when the runtime is fully drained or after an internal timeout (default 10 minutes; configurable via COPILOT_TASK_WAIT_TIMEOUT_SECONDS)."
        experimental(rpc) pub async fn wait_for_pending(&self) -> Result<TasksWaitForPendingResult, Error> => "session.tasks.waitForPending";

        /// Returns progress information for a background task by ID.
        params "Identifier of the background task to fetch progress for."
        returns "Progress information for the task, or null when no task with that ID is tracked."
        experimental(rpc) pub async fn get_progress(&self, params: TasksGetProgressRequest) -> Result<TasksGetProgressResult, Error> => "session.tasks.getProgress";

        /// Reads a detached shell task's output after a cursor, optionally waiting for new output or for the shell to finish.
        params "Detached shell task to read output from, with an optional cursor and long-poll wait. waitMs defaults to zero (maximum 30000)."
        returns "Output a detached shell task wrote after the request cursor, with the cursor for the next read."
        experimental(rpc) pub async fn read_output(&self, params: TasksReadOutputRequest) -> Result<TasksReadOutputResult, Error> => "session.tasks.readOutput";

        /// Returns the first sync-waiting task that can currently be promoted to background mode.
        returns "The first sync-waiting task that can currently be promoted to background mode."
        experimental(rpc) pub async fn get_current_promotable(&self) -> Result<TasksGetCurrentPromotableResult, Error> => "session.tasks.getCurrentPromotable";

        /// Promotes an eligible synchronously-waited task so it continues running in the background.
        params "Identifier of the task to promote to background mode."
        returns "Indicates whether the task was successfully promoted to background mode."
        experimental(rpc) pub async fn promote_to_background(&self, params: TasksPromoteToBackgroundRequest) -> Result<TasksPromoteToBackgroundResult, Error> => "session.tasks.promoteToBackground";

        /// Atomically promotes the first promotable sync-waiting task to background mode and returns it.
        returns "The promoted task as it now exists in background mode, omitted if no promotable task was waiting."
        experimental(rpc) pub async fn promote_current_to_background(&self) -> Result<TasksPromoteCurrentToBackgroundResult, Error> => "session.tasks.promoteCurrentToBackground";

        /// Cancels a background task.
        params "Identifier of the background task to cancel."
        returns "Indicates whether the background task was successfully cancelled."
        experimental(rpc) pub async fn cancel(&self, params: TasksCancelRequest) -> Result<TasksCancelResult, Error> => "session.tasks.cancel";

        /// Removes a completed or cancelled background task from tracking.
        params "Identifier of the completed or cancelled task to remove from tracking."
        returns "Indicates whether the task was removed. False when the task does not exist or is still running/idle."
        experimental(rpc) pub async fn remove(&self, params: TasksRemoveRequest) -> Result<TasksRemoveResult, Error> => "session.tasks.remove";

        /// Sends a message to a background agent task.
        params "Identifier of the target agent task, message content, and optional sender agent ID."
        returns "Indicates whether the message was delivered, with an error message when delivery failed."
        experimental(rpc) pub async fn send_message(&self, params: TasksSendMessageRequest) -> Result<TasksSendMessageResult, Error> => "session.tasks.sendMessage";

    }

    SessionRpcTelemetry {
        /// Gets the telemetry engagement ID currently associated with the session, when available.
        returns "Telemetry engagement ID for the session, when available."
        experimental(rpc) pub async fn get_engagement_id(&self) -> Result<SessionTelemetryEngagement, Error> => "session.telemetry.getEngagementId";

        /// Reloads local OpenTelemetry settings from this session's configuration directory. Retains runtime overrides, managed policy precedence, and the session's credential identity. Returns after the exporter update completes, or retains an outstanding managed-policy fence until its owner settles it.
        experimental(rpc) pub async fn reload(&self) -> Result<(), Error> => "session.telemetry.reload", discard serde::de::IgnoredAny;

        /// Sets feature override key/value pairs to attach to subsequent telemetry events for the session.
        params "Feature override key/value pairs to attach to subsequent telemetry events from this session."
        experimental(rpc) pub async fn set_feature_overrides(&self, params: TelemetrySetFeatureOverridesRequest) -> Result<(), Error> => "session.telemetry.setFeatureOverrides", discard serde::de::IgnoredAny;

    }

    SessionRpcTools {
        /// Executes one tool from the session's currently offered tool set through the native invocation pipeline.
        params "A tool name and arguments to execute through the session's native invocation pipeline."
        returns "Canonical result returned by a session tool."
        experimental(rpc) pub async fn execute(&self, params: ToolsExecuteRequest) -> Result<ToolResult, Error> => "session.tools.execute";

        /// Returns the Rust-owned built-in tool descriptors used to construct the session's offered tool set.
        params "Options controlling how Rust-owned built-in tool descriptors are materialized."
        returns "Rust-owned built-in tool descriptors for the session."
        experimental(rpc) pub async fn get_builtin_descriptors(&self, params: ToolsGetBuiltinDescriptorsRequest) -> Result<ToolsGetBuiltinDescriptorsResult, Error> => "session.tools.getBuiltinDescriptors";

        /// Projects a completed task_complete tool call into its label-safe session event payload.
        params "Task-completion tool arguments and final result used to build a label-safe session event payload."
        returns "Task completion notification with summary from the agent"
        experimental(rpc) pub async fn task_complete_event_data(&self, params: ToolsTaskCompleteEventDataRequest) -> Result<TaskCompleteData, Error> => "session.tools.taskCompleteEventData";

        /// Provides the result for a pending external tool call.
        params "Pending external tool call request ID, with the tool result or an error describing why it failed."
        returns "Indicates whether the external tool call result was handled successfully."
        experimental(rpc) pub async fn handle_pending_tool_call(&self, params: HandlePendingToolCallRequest) -> Result<HandlePendingToolCallResult, Error> => "session.tools.handlePendingToolCall";

        /// Reports progress for a pending external tool call as a tool.execution_progress event on its tool call. An empty message, or progress for an unknown or already completed request, is ignored.
        params "Pending external tool call request ID and a progress message for its running tool call."
        experimental(rpc) pub async fn report_progress(&self, params: ToolsReportProgressRequest) -> Result<(), Error> => "session.tools.reportProgress", discard serde::de::IgnoredAny;

        /// Lists the external tool calls of the session and its sub-agents that are still waiting for session.tools.handlePendingToolCall.
        returns "External tool calls still waiting for a result."
        experimental(rpc) pub async fn list_pending_requests(&self) -> Result<PendingExternalToolRequestList, Error> => "session.tools.listPendingRequests";

        /// Resolves, builds, and validates the runtime tool list for the session.
        returns "Resolve, build, and validate the runtime tool list for this session. Subagent sessions and consumer flows that need an initialized tool set before `send` invoke this. Default base-class implementation is a no-op for sessions that don't support tool validation."
        experimental(rpc) pub async fn initialize_and_validate(&self) -> Result<ToolsInitializeAndValidateResult, Error> => "session.tools.initializeAndValidate";

        /// Returns lightweight metadata for the session's currently initialized tools.
        returns "Current lightweight tool metadata snapshot for the session."
        experimental(rpc) pub async fn get_current_metadata(&self) -> Result<ToolsGetCurrentMetadataResult, Error> => "session.tools.getCurrentMetadata";

        /// Atomically replaces the complete externally implemented tool list supplied by the calling connection. Built-in, MCP/plugin, extension-discovered, subagent, and tools supplied by other connections remain unchanged.
        params "Complete externally implemented tool list for the calling connection. An empty list removes every tool previously supplied by that connection."
        returns "Empty result after replacing the calling connection's externally implemented tools."
        experimental(rpc) pub async fn set(&self, params: ToolsSetRequest) -> Result<ToolsSetResult, Error> => "session.tools.set";

        /// Returns the session's live subagent settings override, or the current persisted user settings when no override is active. Returns null in subagents when no settings block exists; defaults, model inheritance, and billing limits are not resolved. Persisted settings are loaded strictly, including before the first turn, and loading errors are reported. Reading does not change the session or persist settings. Read-modify-write with updateSubagentSettings is not atomic; writing back creates a live override that ignores later persisted changes until cleared.
        returns "Current configured subagent settings for the session, before resolving defaults or inheritance."
        experimental(rpc) pub async fn get_subagent_settings(&self) -> Result<ToolsGetSubagentSettingsResult, Error> => "session.tools.getSubagentSettings";

        /// Replaces the current session's complete live subagent settings override; nested fields are not merged. The override takes precedence over persisted user settings until cleared. Persisted user settings remain the source of truth for future sessions.
        params "Subagent settings to apply to the current session"
        returns "Empty result after applying subagent settings"
        experimental(rpc) pub async fn update_subagent_settings(&self, params: UpdateSubagentSettingsRequest) -> Result<ToolsUpdateSubagentSettingsResult, Error> => "session.tools.updateSubagentSettings";

    }

    SessionRpcUi {
        /// Reads transient prompts and native service state for an attached conversation view.
        returns "Current transient prompts and native service state for an attached conversation view."
        experimental(rpc) pub async fn snapshot(&self) -> Result<UISnapshot, Error> => "session.ui.snapshot";

        /// Runs a transient no-tools model query against the current conversation context.
        params "Transient question to answer without adding it to conversation history."
        returns "Completed transient query. Ordered chunks and the terminal outcome are also delivered through `ui.ephemeral_query` session events while it runs."
        experimental(rpc) pub async fn ephemeral_query(&self, params: UIEphemeralQueryRequest) -> Result<UIEphemeralQueryResult, Error> => "session.ui.ephemeralQuery";

        /// Requests structured input from a UI-capable client.
        params "Prompt message and JSON schema describing the form fields to elicit from the user."
        returns "The elicitation response (accept with form values, decline, or cancel)"
        experimental(rpc) pub async fn elicitation(&self, params: UIElicitationRequest) -> Result<UIElicitationResponse, Error> => "session.ui.elicitation";

        /// Provides the user response for a pending elicitation request.
        params "Pending elicitation request ID and the user's response (accept/decline/cancel + form values)."
        returns "Indicates whether the elicitation response was accepted; false if it was already resolved by another client."
        experimental(rpc) pub async fn handle_pending_elicitation(&self, params: UIHandlePendingElicitationRequest) -> Result<UIElicitationResult, Error> => "session.ui.handlePendingElicitation";

        /// Records one positive or negative rating for a live Fusion feedback request in this session. Optional nonempty written detail is accepted only with a negative rating. Unknown, invalid, cross-session, and duplicate submissions return RPC errors. Returns null on success.
        params "Rate one live Fusion feedback request. Invalid, unknown, and duplicate submissions return RPC errors."
        experimental(rpc) pub async fn handle_pending_fusion_feedback(&self, params: SessionUiHandlePendingFusionFeedbackParams) -> Result<(), Error> => "session.ui.handlePendingFusionFeedback", discard serde::de::IgnoredAny;

        /// Adds nonempty written detail once to an already accepted negative Fusion rating in this session. Unknown, invalid, cross-session, premature, and duplicate submissions return RPC errors. Returns null on success.
        params "Add written detail once to an already accepted negative Fusion rating."
        experimental(rpc) pub async fn submit_fusion_feedback_detail(&self, params: SessionUiSubmitFusionFeedbackDetailParams) -> Result<(), Error> => "session.ui.submitFusionFeedbackDetail", discard serde::de::IgnoredAny;

        /// Resolves a pending `user_input.requested` event with the user's response.
        params "Request ID of a pending `user_input.requested` event and the user's response."
        returns "Indicates whether the pending UI request was resolved by this call."
        experimental(rpc) pub async fn handle_pending_user_input(&self, params: UIHandlePendingUserInputRequest) -> Result<UIHandlePendingResult, Error> => "session.ui.handlePendingUserInput";

        /// Resolves a pending `user_input.requested` event with the user's response.
        params "Request ID of a pending `user_input.requested` event and the user's response."
        returns "Indicates whether the pending UI request was resolved by this call."
        notes {
            ///
            /// Accepts image-only or text-and-image answers without changing legacy response literals.
        }
        experimental(rpc) pub async fn handle_pending_user_input_with_images(&self, params: UIHandlePendingUserInputWithImagesRequest) -> Result<UIHandlePendingResult, Error> => "session.ui.handlePendingUserInput";

        /// Resolves a pending `sampling.requested` event with a sampling result, or rejects it.
        params "Request ID of a pending `sampling.requested` event and an optional sampling result payload (omit to reject)."
        returns "Indicates whether the pending UI request was resolved by this call."
        experimental(rpc) pub async fn handle_pending_sampling(&self, params: UIHandlePendingSamplingRequest) -> Result<UIHandlePendingResult, Error> => "session.ui.handlePendingSampling";

        /// Resolves a pending `auto_mode_switch.requested` event with the user's accept/decline decision.
        params "Request ID of a pending `auto_mode_switch.requested` event and the user's response."
        returns "Indicates whether the pending UI request was resolved by this call."
        experimental(rpc) pub async fn handle_pending_auto_mode_switch(&self, params: UIHandlePendingAutoModeSwitchRequest) -> Result<UIHandlePendingResult, Error> => "session.ui.handlePendingAutoModeSwitch";

        /// Resolves a pending `session_limits_exhausted.requested` event with the user's selected limit action.
        params "Request ID of a pending `session_limits_exhausted.requested` event and the user's selected limit action."
        returns "Indicates whether the pending UI request was resolved by this call."
        experimental(rpc) pub async fn handle_pending_session_limits_exhausted(&self, params: UIHandlePendingSessionLimitsExhaustedRequest) -> Result<UIHandlePendingResult, Error> => "session.ui.handlePendingSessionLimitsExhausted";

        /// Resolves a pending `exit_plan_mode.requested` event with the user's response.
        params "Request ID of a pending `exit_plan_mode.requested` event and the user's response."
        returns "Indicates whether the pending UI request was resolved by this call."
        experimental(rpc) pub async fn handle_pending_exit_plan_mode(&self, params: UIHandlePendingExitPlanModeRequest) -> Result<UIHandlePendingResult, Error> => "session.ui.handlePendingExitPlanMode";

        /// Registers an in-process handler for auto-mode-switch requests so the server bridge skips dispatch. Set `autoModeRecovery` to also handle Auto recovery consent offers.
        returns "Registers an in-process Auto-switch responder and suppresses server-bridge dispatch to avoid competing responders for the same requestId. When requested, also enrolls the responder for active-request Auto recovery and acknowledges support. Attach the actual listener separately through standard event subscriptions before starting a turn, and release the handle when the responder is removed."
        experimental(rpc) pub async fn register_direct_auto_mode_switch_handler(&self) -> Result<UIRegisterDirectAutoModeSwitchHandlerResult, Error> => "session.ui.registerDirectAutoModeSwitchHandler";

        /// Registers an in-process handler for auto-mode-switch requests so the server bridge skips dispatch. Set `autoModeRecovery` to also handle Auto recovery consent offers.
        params "Optional recovery-aware enrollment for an in-process Auto-switch handler."
        returns "Registers an in-process Auto-switch responder and suppresses server-bridge dispatch to avoid competing responders for the same requestId. When requested, also enrolls the responder for active-request Auto recovery and acknowledges support. Attach the actual listener separately through standard event subscriptions before starting a turn, and release the handle when the responder is removed."
        experimental(rpc) pub async fn register_direct_auto_mode_switch_handler_with_params(&self, params: UIRegisterDirectAutoModeSwitchHandlerRequest) -> Result<UIRegisterDirectAutoModeSwitchHandlerResult, Error> => "session.ui.registerDirectAutoModeSwitchHandler";

        /// Unregisters a previously-registered in-process auto-mode-switch handler by its opaque handle.
        params "Opaque handle previously returned by `registerDirectAutoModeSwitchHandler` to release."
        returns "Indicates whether the handle was active and the registration count was decremented."
        experimental(rpc) pub async fn unregister_direct_auto_mode_switch_handler(&self, params: UIUnregisterDirectAutoModeSwitchHandlerRequest) -> Result<UIUnregisterDirectAutoModeSwitchHandlerResult, Error> => "session.ui.unregisterDirectAutoModeSwitchHandler";

    }

    SessionRpcUsage {
        /// Gets accumulated usage metrics for the session.
        returns "Accumulated session usage metrics, including premium request cost, token counts, model breakdown, and code-change totals."
        experimental(rpc) pub async fn get_metrics(&self) -> Result<UsageGetMetricsResult, Error> => "session.usage.getMetrics";

    }

    SessionRpcVisibility {
        /// Returns the session's current Mission Control sharing status and shareable GitHub URL. Reflects whether the synced session is visible to repository readers ("repo") or restricted to its creator and collaborators ("unshared").
        returns "Current sharing status and shareable GitHub URL for a session."
        experimental(rpc) pub async fn get(&self) -> Result<VisibilityGetResult, Error> => "session.visibility.get";

        /// Sets the session's Mission Control sharing status, controlling whether the synced session is visible to repository readers. Returns the effective status and shareable GitHub URL after the change.
        params "Desired sharing status for the session."
        returns "Effective sharing status and shareable GitHub URL after updating session visibility."
        experimental(rpc) pub async fn set(&self, params: VisibilitySetRequest) -> Result<VisibilitySetResult, Error> => "session.visibility.set";

    }

    SessionRpcWorkflow {
        /// Runs a registered dynamic workflow by name at the top level.
        params "Parameters for invoking a registered workflow."
        returns "Complete current or terminal workflow run envelope."
        experimental(rpc) pub async fn run(&self, params: WorkflowRunRequest) -> Result<WorkflowRunResult, Error> => "session.workflow.run";

        /// Resumes a dynamic workflow run using its persisted name, arguments, journal, and accounting.
        params "Parameters for resuming a workflow run from its persisted identity."
        returns "Resolved persisted workflow identity and resumed run envelope."
        experimental(rpc) pub async fn resume(&self, params: WorkflowResumeRequest) -> Result<WorkflowResumeResult, Error> => "session.workflow.resume";

        /// Gets the current or settled envelope for a dynamic workflow run.
        params "Parameters for retrieving a workflow run."
        returns "Complete current or terminal workflow run envelope."
        experimental(rpc) pub async fn get_run(&self, params: WorkflowGetRunRequest) -> Result<WorkflowRunResult, Error> => "session.workflow.getRun";

        /// Lists durable dynamic workflow runs for this session in creation order.
        params "Parameters for paging workflow runs."
        returns "A page of workflow runs in durable creation order."
        experimental(rpc) pub async fn list_runs(&self, params: WorkflowListRunsRequest) -> Result<WorkflowListRunsResult, Error> => "session.workflow.listRuns";

        /// Gets durable and live observability detail for one dynamic workflow run.
        params "Parameters for retrieving a workflow run."
        returns "Full workflow run observability detail."
        experimental(rpc) pub async fn get_run_detail(&self, params: WorkflowGetRunRequest) -> Result<WorkflowRunDetail, Error> => "session.workflow.getRunDetail";

        /// Pages durable progress for one dynamic workflow run.
        params "Parameters for paging workflow progress."
        returns "A bidirectional page of workflow progress."
        experimental(rpc) pub async fn get_run_progress(&self, params: WorkflowGetRunProgressRequest) -> Result<WorkflowProgressPage, Error> => "session.workflow.getRunProgress";

        /// Requests cancellation of a dynamic workflow run and returns its run envelope.
        params "Parameters for cancelling a workflow run."
        returns "Complete current or terminal workflow run envelope."
        experimental(rpc) pub async fn cancel(&self, params: WorkflowCancelRequest) -> Result<WorkflowRunResult, Error> => "session.workflow.cancel";

        /// Pauses a running dynamic workflow and returns its settled run envelope.
        params "Parameters for pausing a running workflow."
        returns "Complete current or terminal workflow run envelope."
        experimental(rpc) pub async fn pause(&self, params: WorkflowPauseRequest) -> Result<WorkflowRunResult, Error> => "session.workflow.pause";

        /// Records a batch of ordered dynamic workflow progress lines.
        params "Parameters for recording workflow progress."
        returns "Acknowledgement that a workflow request was accepted."
        experimental(rpc) pub async fn log(&self, params: WorkflowLogRequest) -> Result<WorkflowAckResult, Error> => "session.workflow.log";

        /// Runs one dynamic-workflow-scoped subagent and returns its result.
        params "Parameters for one workflow-scoped subagent call."
        returns "Result of one workflow-scoped subagent call."
        experimental(rpc) pub async fn agent(&self, params: WorkflowAgentRequest) -> Result<WorkflowAgentResult, Error> => "session.workflow.agent";

    }

    SessionRpcWorkflowJournal {
        /// Reads a memoized dynamic workflow journal entry.
        params "Parameters for reading a workflow journal entry."
        returns "Result of reading a workflow journal entry."
        experimental(rpc) pub async fn get(&self, params: WorkflowJournalGetRequest) -> Result<WorkflowJournalGetResult, Error> => "session.workflow.journal.get";

        /// Stores a memoized dynamic workflow journal entry.
        params "Parameters for storing a workflow journal entry."
        returns "Acknowledgement that a workflow request was accepted."
        experimental(rpc) pub async fn put(&self, params: WorkflowJournalPutRequest) -> Result<WorkflowAckResult, Error> => "session.workflow.journal.put";

    }

    SessionRpcWorkspaces {
        /// Gets current workspace metadata for the session.
        returns "Current workspace metadata for the session, including its absolute filesystem path when available."
        experimental(rpc) pub async fn get_workspace(&self) -> Result<WorkspacesGetWorkspaceResult, Error> => "session.workspaces.getWorkspace";

        /// Updates workspace metadata for a local session and returns the refreshed workspace.
        params "Workspace metadata fields to update."
        returns "Current workspace metadata for the session, including its absolute filesystem path when available."
        experimental(rpc) pub async fn update_metadata(&self, params: WorkspacesUpdateMetadataRequest) -> Result<WorkspacesGetWorkspaceResult, Error> => "session.workspaces.updateMetadata";

        /// Ensures a local session workspace exists and returns it.
        params "Optional session context used when creating a local workspace."
        returns "Current workspace metadata for the session, including its absolute filesystem path when available."
        experimental(rpc) pub async fn ensure(&self, params: WorkspacesEnsureRequest) -> Result<WorkspacesGetWorkspaceResult, Error> => "session.workspaces.ensure";

        /// Lists files stored in the session workspace files directory.
        returns "Relative paths of files stored in the session workspace files directory."
        experimental(rpc) pub async fn list_files(&self) -> Result<WorkspacesListFilesResult, Error> => "session.workspaces.listFiles";

        /// Reads a file from the session workspace files directory.
        params "Relative path of the workspace file to read."
        returns "Contents of the requested workspace file as a UTF-8 string."
        experimental(rpc) pub async fn read_file(&self, params: WorkspacesReadFileRequest) -> Result<WorkspacesReadFileResult, Error> => "session.workspaces.readFile";

        /// Creates or overwrites a file in the session workspace files directory.
        params "Relative path and UTF-8 content for the workspace file to create or overwrite."
        experimental(rpc) pub async fn create_file(&self, params: WorkspacesCreateFileRequest) -> Result<(), Error> => "session.workspaces.createFile", discard serde::de::IgnoredAny;

        /// Returns metadata for a file or directory in the session workspace files directory.
        params "Relative path of the workspace file or directory to inspect."
        returns "Filesystem metadata for a path in the session workspace files directory."
        experimental(rpc) pub async fn stat_file(&self, params: WorkspacesStatFileRequest) -> Result<WorkspacesStatFileResult, Error> => "session.workspaces.statFile";

        /// Creates a directory in the session workspace files directory.
        params "Directory to create within the session workspace files directory."
        experimental(rpc) pub async fn create_directory(&self, params: WorkspacesCreateDirectoryRequest) -> Result<(), Error> => "session.workspaces.createDirectory", discard serde::de::IgnoredAny;

        /// Removes a file or directory from the session workspace files directory.
        params "File or directory to remove from the session workspace files directory."
        experimental(rpc) pub async fn remove_path(&self, params: WorkspacesRemovePathRequest) -> Result<(), Error> => "session.workspaces.removePath", discard serde::de::IgnoredAny;

        /// Renames a file or directory within the session workspace files directory.
        params "Source and destination paths for a rename within the session workspace files directory."
        experimental(rpc) pub async fn rename_path(&self, params: WorkspacesRenamePathRequest) -> Result<(), Error> => "session.workspaces.renamePath", discard serde::de::IgnoredAny;

        /// Lists workspace checkpoints in chronological order.
        returns "Workspace checkpoints in chronological order; empty when the workspace is not enabled."
        experimental(rpc) pub async fn list_checkpoints(&self) -> Result<WorkspacesListCheckpointsResult, Error> => "session.workspaces.listCheckpoints";

        /// Reads the content of a workspace checkpoint by number.
        params "Checkpoint number to read."
        returns "Checkpoint content as a UTF-8 string, or null when the checkpoint or workspace is missing."
        experimental(rpc) pub async fn read_checkpoint(&self, params: WorkspacesReadCheckpointRequest) -> Result<WorkspacesReadCheckpointResult, Error> => "session.workspaces.readCheckpoint";

        /// Adds a compaction summary checkpoint to the local session workspace.
        params "Compaction summary checkpoint to persist."
        returns "Persisted summary metadata and refreshed workspace metadata."
        experimental(rpc) pub async fn add_summary(&self, params: WorkspacesAddSummaryRequest) -> Result<WorkspacesAddSummaryResult, Error> => "session.workspaces.addSummary";

        /// Truncates local workspace compaction summaries after a rollback.
        params "Rollback point for local workspace summaries."
        returns "Current workspace metadata for the session, including its absolute filesystem path when available."
        experimental(rpc) pub async fn truncate_summaries(&self, params: WorkspacesTruncateSummariesRequest) -> Result<WorkspacesGetWorkspaceResult, Error> => "session.workspaces.truncateSummaries";

        /// Reads the autopilot objective state file from the local session workspace.
        returns "Autopilot objective file content, or null when missing."
        experimental(rpc) pub async fn read_autopilot_objective(&self) -> Result<WorkspacesReadAutopilotObjectiveResult, Error> => "session.workspaces.readAutopilotObjective";

        /// Writes the autopilot objective state file in the local session workspace.
        params "Autopilot objective file content to persist."
        returns "Result of writing the autopilot objective file."
        experimental(rpc) pub async fn write_autopilot_objective(&self, params: WorkspacesWriteAutopilotObjectiveRequest) -> Result<WorkspacesWriteAutopilotObjectiveResult, Error> => "session.workspaces.writeAutopilotObjective";

        /// Deletes the autopilot objective state file from the local session workspace.
        returns "Result of deleting the autopilot objective file."
        experimental(rpc) pub async fn delete_autopilot_objective(&self) -> Result<WorkspacesDeleteAutopilotObjectiveResult, Error> => "session.workspaces.deleteAutopilotObjective";

        /// Checks whether the local session workspace has an autopilot objective state file.
        returns "Whether the autopilot objective file exists."
        experimental(rpc) pub async fn autopilot_objective_exists(&self) -> Result<WorkspacesAutopilotObjectiveExistsResult, Error> => "session.workspaces.autopilotObjectiveExists";

        /// Saves pasted content as a UTF-8 file in the session workspace.
        params "Pasted content to save as a UTF-8 file in the session workspace."
        returns "Descriptor for the saved paste file, or null when the workspace is unavailable."
        experimental(rpc) pub async fn save_large_paste(&self, params: WorkspacesSaveLargePasteRequest) -> Result<WorkspacesSaveLargePasteResult, Error> => "session.workspaces.saveLargePaste";

        /// Computes a diff for the session workspace. Never rejects for a busy session: a `session`-mode diff that cannot read the session's file-change captures falls back to an unstaged git diff with `isFallback: true` and reports why in `unavailableReason`.
        params "Parameters for computing a workspace diff."
        returns "Workspace diff result for the requested mode."
        experimental(rpc) pub async fn diff(&self, params: WorkspacesDiffRequest) -> Result<WorkspaceDiffResult, Error> => "session.workspaces.diff";

    }

}
