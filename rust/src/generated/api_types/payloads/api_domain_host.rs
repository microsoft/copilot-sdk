//! Auto-generated from api.schema.json — do not edit manually.

#![allow(clippy::large_enum_variant)]
#![allow(deprecated)]
#![allow(dead_code)]
#![allow(unused_imports)]
#![allow(rustdoc::invalid_html_tags)]

use std::collections::HashMap;

use super::api_domain_shared::*;
use crate::types::{RequestId, SessionEvent, SessionId};
use serde::{Deserialize, Serialize};

experimental_wire! { wire_struct;
    /// Authenticated account entry returned by `account.getAllUsers`.
    pub struct AccountAllUsers {
        /// Credential-free authentication identity for this user
        "authInfo" => pub auth_info: AuthIdentity,
        /// Opaque identifier accepted by account and model selection APIs
        "selectionId" if is_none => pub selection_id: Option<String>,
        /// Associated token, if available
        "token" if is_none => pub token: Option<String>,
    }

    /// The runtime's new credential-free authentication state after its signed-in account changed.
    pub(crate) struct AccountAuthChangedNotification {
        /// New authentication information. Absent when no account is signed in.
        "authInfo" if is_none => pub auth_info: Option<AuthIdentity>,
        /// Opaque credential selector for the signed-in account, as returned by `account.getAllUsers`. Absent when no account is signed in.
        "selectionId" if is_none => pub selection_id: Option<String>,
    }

    /// Advance a flow, with a plaintext decision only when requested.
    pub struct AccountAuthenticateAdvanceRequest {
        /// Explicit decision after a plaintext-consent-required result.
        "allowPlaintext" if is_none => pub allow_plaintext: Option<bool>,
        /// Identifier returned by account.authenticate.begin.
        "flowId" => pub flow_id: String,
    }

    /// Open the GitHub authorization URL.
    pub struct AccountAuthenticateStepOpenUrl {
        /// Authentication step variant discriminator.
        "kind" => pub kind: AccountAuthenticateStepOpenUrlKind,
        /// URL to open in a browser.
        "url" => pub url: String,
    }

    /// Show the authorization code and verification URL.
    pub struct AccountAuthenticateStepDeviceCode {
        /// Time until the code expires, in seconds.
        "expiresIn" => pub expires_in: i64,
        /// Minimum polling interval, in seconds.
        "interval" => pub interval: i64,
        /// Authentication step variant discriminator.
        "kind" => pub kind: AccountAuthenticateStepDeviceCodeKind,
        /// Short code the user enters in their browser.
        "userCode" => pub user_code: String,
        /// Verification URL for the code.
        "verificationUri" => pub verification_uri: String,
    }

    /// Secure storage is unavailable; ask before saving plaintext.
    pub struct AccountAuthenticateStepPlaintextConsentRequired {
        /// Authentication step variant discriminator.
        "kind" => pub kind: AccountAuthenticateStepPlaintextConsentRequiredKind,
    }

    /// The account was saved but was not activated.
    pub struct AccountAuthenticateStepCompleted {
        /// Credential-free metadata for the saved account.
        "account" => pub account: Account,
        /// Authentication step variant discriminator.
        "kind" => pub kind: AccountAuthenticateStepCompletedKind,
    }

    /// Authentication ended without completing.
    pub struct AccountAuthenticateStepFailed {
        /// Authentication step variant discriminator.
        "kind" => pub kind: AccountAuthenticateStepFailedKind,
        /// Human-readable explanation.
        "message" => pub message: String,
        /// Machine-readable failure reason.
        "reason" => pub reason: AccountAuthenticateFailure,
    }

    /// Current authentication state
    pub struct AccountGetCurrentAuthResult {
        /// Authentication errors from the last auth attempt, if any
        "authErrors" if is_none => pub auth_errors: Option<Vec<String>>,
        /// Current authentication information, if authenticated
        "authInfo" if is_none => pub auth_info: Option<AuthIdentity>,
    }

    /// Select a saved account or supply a GitHub token. Omit both for the connection's default account.
    pub struct AccountGetQuotaRequest {
        /// Explicit GitHub token. Do not combine with accountId.
        "gitHubToken" if is_none => pub git_hub_token: Option<String>,
    }

    /// Quota usage snapshot for a Copilot quota type, including entitlement, used requests, overage, reset date, and remaining percentage.
    pub struct AccountQuotaSnapshot {
        /// Number of requests included in the entitlement, or -1 for unlimited entitlements
        "entitlementRequests" => pub entitlement_requests: i64,
        /// Whether the user has an unlimited usage entitlement
        "isUnlimitedEntitlement" => pub is_unlimited_entitlement: bool,
        /// Number of additional usage requests made this period
        "overage" => pub overage: f64,
        /// Whether additional usage is allowed when quota is exhausted
        "overageAllowedWithExhaustedQuota" => pub overage_allowed_with_exhausted_quota: bool,
        /// Percentage of entitlement remaining
        "remainingPercentage" => pub remaining_percentage: f64,
        /// Date when the quota resets (ISO 8601 string)
        "resetDate" if is_none => pub reset_date: Option<String>,
        /// Whether usage is still permitted after quota exhaustion
        "usageAllowedWithExhaustedQuota" => pub usage_allowed_with_exhausted_quota: bool,
        /// Number of requests used so far this period
        "usedRequests" => pub used_requests: i64,
    }

    /// Quota for the current or selected account.
    pub struct AccountGetQuotaResult {
        /// Provider-specific information, omitted when no readings are available.
        "details" if is_none => pub details: Option<QuotaDetails>,
        /// Known allowances. An empty list does not imply exhaustion.
        "meters" => pub meters: Vec<QuotaMeter>,
        /// Deprecated: use meters for allowances or details.snapshots for GitHub Copilot budgets. This map contains only monthly Copilot snapshots.
        #[doc(hidden)]
        #[deprecated(note = "use meters for allowances or details.snapshots for GitHub Copilot budgets. This map contains only monthly Copilot snapshots.")]
        "quotaSnapshots" => pub quota_snapshots: HashMap<String, AccountQuotaSnapshot>,
    }

    /// Credentials to validate and store. Omit login to resolve the authenticated user from the token.
    pub struct AccountLoginRequest {
        /// GitHub host URL
        "host" => pub host: String,
        /// User login/username. When omitted, the runtime validates the token and resolves the login from GitHub.
        "login" if is_none => pub login: Option<String>,
        /// GitHub authentication token
        "token" => pub token: String,
    }

    /// Result of a successful login; throws on failure
    pub struct AccountLoginResult {
        /// Whether the credential was persisted to a secure store (system keychain, or the config file when plaintext storage is enabled). False when no secure store was available and the token was not saved, so the consumer can decide how to proceed.
        "storedInVault" => pub stored_in_vault: bool,
    }

    /// User to log out. Do not combine accountId with selectionId or authInfo. When both legacy fields are present, selectionId takes precedence.
    pub struct AccountLogoutRequest {
        /// Authentication identity accepted for compatibility with existing SDK clients
        "authInfo" if is_none => pub auth_info: Option<AuthIdentity>,
        /// Opaque credential selector returned by `account.getAllUsers`
        "selectionId" if is_none => pub selection_id: Option<String>,
    }

    /// Select a signed-in account for this session.
    pub struct AccountSetActiveRequest {
        /// Opaque account identifier from account.list. The runtime resolves the credential and checks its eligibility for this session.
        "accountId" => pub account_id: String,
    }

    /// A credential-free account choice after sign-in.
    pub struct AuthLoginAccount {
        /// Opaque identifier supplied to the next login step to select this account.
        "accountId" => pub account_id: String,
        /// Host coordinate owned by the selected account's provider.
        "host" => pub host: String,
        /// Provider kind that owns this account choice.
        "kind" => pub kind: AccountKind,
        /// Human-readable login for the account choice.
        "login" => pub login: String,
    }

    pub struct AuthLoginStepOpenUrl {
        /// Login flow step variant discriminator.
        "kind" => pub kind: AuthLoginStepOpenUrlKind,
        /// Authorize URL the consumer should open in a browser (consumer-driven browser-open).
        "url" => pub url: String,
    }

    pub struct AuthLoginStepInputRequired {
        /// Login flow step variant discriminator.
        "kind" => pub kind: AuthLoginStepInputRequiredKind,
        /// Prompt for the value the provider needs; the consumer supplies it as advance input (e.g. a GitHub Enterprise Cloud host, *.ghe.com).
        "prompt" => pub prompt: String,
    }

    pub struct AuthLoginStepAwaiting {
        /// Login flow step variant discriminator.
        "kind" => pub kind: AuthLoginStepAwaitingKind,
    }

    pub struct AuthLoginStepNeedsInteraction {
        /// Login flow step variant discriminator.
        "kind" => pub kind: AuthLoginStepNeedsInteractionKind,
    }

    /// Result of an interactive login flow. Pending consent or account selection is not terminal.
    pub struct AuthLoginResultDto {
        /// Available accounts when sign-in is awaiting account selection, ordered with Microsoft 365 first.
        "accounts" if is_none => pub accounts: Option<Vec<AuthLoginAccount>>,
        /// Host that was signed in, when completed.
        "host" if is_none => pub host: Option<String>,
        /// Login that was signed in, when completed.
        "login" if is_none => pub login: Option<String>,
        /// Current disposition of the login, including pending user decisions.
        "status" => pub status: AuthLoginResultStatus,
    }

    pub struct AuthLoginStepCompleted {
        /// Login flow step variant discriminator.
        "kind" => pub kind: AuthLoginStepCompletedKind,
        /// Login result. When status is needs-plaintext-consent or needs-account-selection, advance with the user's decision to continue.
        "result" => pub result: AuthLoginResultDto,
    }

    pub struct AuthLoginStepError {
        /// Login flow step variant discriminator.
        "kind" => pub kind: AuthLoginStepErrorKind,
        /// Human-readable failure message.
        "message" => pub message: String,
    }

    pub struct AuthLoginStepDeviceCode {
        /// Seconds until the one-time code expires, measured from when this step was produced. Consumers can show a countdown or pick their own timeout instead of blocking until the provider rejects the code.
        "expiresIn" => pub expires_in: i64,
        /// Minimum seconds between authorization polls required by the provider. The runtime performs the polling itself for the duration of the single `advance` call, so this is informational (for example to drive a progress indicator); repeating `advance` is rejected as already advancing.
        "interval" => pub interval: i64,
        /// Login flow step variant discriminator.
        "kind" => pub kind: AuthLoginStepDeviceCodeKind,
        /// One-time code the user enters at the verification URI.
        "userCode" => pub user_code: String,
        /// Page where the user enters the one-time code (consumer-driven browser-open).
        "verificationUri" => pub verification_uri: String,
    }

    /// An authentication provider offered for interactive login.
    pub struct AuthProviderDescriptor {
        /// Whether this transport currently supports signing in with this provider.
        "available" => pub available: bool,
        /// The authentication provider kind.
        "kind" => pub kind: LoginProviderKind,
        /// Human-readable menu label, owned by the runtime so every consumer renders identical text.
        "label" => pub label: String,
    }

    /// Runtime-to-owner cancellation request for a client-owned task.
    pub struct ClientTaskCancelRequest {
        /// Opaque identifier shared by coalesced cancellation callers
        "cancellationId" => pub cancellation_id: String,
        /// Owner-scoped task key included for correlation
        "clientTaskId" => pub client_task_id: String,
        /// Canonical runtime-generated task identifier
        "id" => pub id: String,
        /// Reason the runtime requests cancellation
        "reason" => pub reason: ClientTaskCancelReason,
        /// Session that owns the client task
        "sessionId" => pub session_id: SessionId,
    }

    /// Whether the client authoritatively confirmed its external work stopped.
    pub struct ClientTaskCancelResult {
        /// True only when the owner confirms that external work stopped before responding
        "cancelled" => pub cancelled: bool,
    }

    /// One retained session-scoped diagnostic record. Potentially content-bearing diagnostic data is opt-in and must not be exported automatically as telemetry.
    pub struct DiagnosticEntry {
        /// Agent identifier for a subagent host. Omitted for the root agent.
        "agentId" if is_none => pub agent_id: Option<String>,
        /// Typed MCP diagnostic detail.
        "details" => pub details: McpDiagnosticDetails,
        /// Severity of this emitted diagnostic record.
        "level" => pub level: DiagnosticSeverity,
        /// Human-readable diagnostic summary.
        "message" => pub message: String,
        /// Original byte count when a known-size message or data value was truncated.
        "originalBytes" if is_none => pub original_bytes: Option<i64>,
        /// Diagnostic source identifying the typed details payload.
        "source" => pub source: DiagnosticEntrySource,
        /// UTC RFC 3339 timestamp captured at the diagnostic source.
        "timestamp" => pub timestamp: String,
        /// Whether message or data was truncated to the record-size bound.
        "truncated" if is_none => pub truncated: Option<bool>,
    }

    /// Patch session diagnostic thresholds for explicitly supplied sources.
    pub struct DiagnosticsConfigureRequest {
        /// Sources to configure. At least one supported source must be supplied.
        "sources" => pub sources: DiagnosticSourcesConfiguration,
    }

    /// Cursor-based request for session diagnostics. The default limit is 100 (maximum 500); the default waitMs is zero (maximum 30000).
    pub struct DiagnosticsReadRequest {
        /// Opaque cursor returned by an earlier read. Omit to start at the oldest retained record.
        "cursor" if is_none => pub cursor: Option<String>,
        /// Maximum number of records to return, from 1 through 500. Omit for 100.
        "max" if is_none => pub max: Option<i64>,
        /// Nonempty selection of sources to read. Each source may be listed once.
        "sources" => pub sources: Vec<DiagnosticSource>,
        /// Maximum time in milliseconds to wait for a new record, from 0 through 30000.
        "waitMs" if is_none => pub wait_ms: Option<i32>,
    }

    /// One cursor-addressed page of retained session diagnostics.
    pub struct DiagnosticsReadResult {
        /// Opaque cursor for the next independent read.
        "cursor" => pub cursor: String,
        /// Whether the requested cursor remained within the retained buffer window.
        "cursorStatus" => pub cursor_status: DiagnosticCursorStatus,
        /// Number of records lost before this page when known. Omitted when a buffer generation change makes the count unknowable.
        "droppedCount" if is_none => pub dropped_count: Option<i64>,
        /// Retained records beginning at the requested cursor.
        "entries" => pub entries: Vec<DiagnosticsReadResultEntriesItem>,
        /// Whether additional retained records follow this page.
        "hasMore" => pub has_more: bool,
    }

    /// Opens the exact output target granted by the native host, never a request-selected path.
    pub struct FileLogOpenRequest {
        /// Additional environment variable names that enable debug output when set to true or 1.
        "debugEnvironmentVariables" if is_none => pub debug_environment_variables: Option<Vec<String>>,
        /// Explicit verbosity. If absent, the runtime applies its debug environment and default level.
        "level" if is_none => pub level: Option<FileLogLevel>,
        /// Additional secrets registered with the shared process filter before any log write.
        "secretValues" if is_none => pub secret_values: Option<Vec<String>>,
    }

    /// Appends a redacted record to an owned file logger.
    pub struct FileLogWriteRequest {
        /// Optional verbosity, with the runtime's existing group-level semantics.
        "groupLevel" if is_none => pub group_level: Option<FileLogLevel>,
        /// Opaque connection-owned logger identifier.
        "logId" => pub log_id: String,
        /// Text to redact and append. Use an empty string for endGroup.
        "message" => pub message: String,
        /// Operation whose level and category the runtime applies.
        "operation" => pub operation: FileLogOperation,
    }

    /// A branch in a local repository.
    pub struct GitBranchRequest {
        /// Branch name to check.
        "branch" => pub branch: String,
        /// Absolute repository root.
        "gitRoot" => pub git_root: String,
    }

    /// Counts of index, checkout, and untracked changes.
    pub struct GitChangeCountsResult {
        /// Whether any status entries exist.
        "hasChanges" => pub has_changes: bool,
        /// Number of index changes.
        "staged" => pub staged: i64,
        /// Number of tracked checkout changes.
        "unstaged" => pub unstaged: i64,
        /// Number of untracked entries.
        "untracked" => pub untracked: i64,
    }

    /// Stage and commit all changes in a checkout.
    pub struct GitCommitAllRequest {
        /// Absolute checkout directory.
        "cwd" => pub cwd: String,
        /// Commit message, passed as one Git argument.
        "message" => pub message: String,
    }

    /// The created commit.
    pub struct GitCommitAllResult {
        /// Short commit hash.
        "commitHash" => pub commit_hash: String,
        /// Commit message.
        "commitMessage" => pub commit_message: String,
    }

    /// Directory context with optional expensive branch and base probes.
    pub struct GitContextRequest {
        /// Absolute working-tree directory.
        "cwd" => pub cwd: String,
        /// Include merge-base probes. Defaults to true; false supports fast startup.
        "includeBaseCommit" if is_none => pub include_base_commit: Option<bool>,
        /// Include the default branch. Defaults to false.
        "includeDefaultBranch" if is_none => pub include_default_branch: Option<bool>,
    }

    /// Create a branch at HEAD and push it with upstream tracking.
    pub struct GitCreateAndPushBranchRequest {
        /// New branch name.
        "branch" => pub branch: String,
        /// Absolute checkout directory.
        "cwd" => pub cwd: String,
        /// Remote name. Omission selects origin.
        "remote" if is_none => pub remote: Option<String>,
    }

    /// Repository and optional remote whose default branch to resolve.
    pub struct GitDefaultBranchRequest {
        /// Absolute working-tree directory.
        "cwd" => pub cwd: String,
        /// Remote name. Omission selects the helper's normal remote.
        "remote" if is_none => pub remote: Option<String>,
    }

    /// Directory or already-discovered root whose remotes to classify.
    pub struct GitDetectRemoteHostsRequest {
        /// Absolute directory, or the discovered root when fromRoot is true.
        "cwd" => pub cwd: String,
        /// Whether prior discovery found a root. False returns no known hosts.
        "found" if is_none => pub found: Option<bool>,
        /// Skip root discovery. Defaults to false.
        "fromRoot" if is_none => pub from_root: Option<bool>,
    }

    /// Working-tree changes to collect.
    pub struct GitDiffChangesRequest {
        /// Absolute working-tree directory.
        "cwd" => pub cwd: String,
        /// Omit whitespace-only changes. Defaults to false.
        "ignoreWhitespace" if is_none => pub ignore_whitespace: Option<bool>,
    }

    /// One changed file and its bounded diff.
    pub struct GitDiffFileChange {
        /// Change kind: added, modified, deleted, or renamed.
        "changeType" => pub change_type: GitDiffChangeType,
        /// Unified diff.
        "diff" => pub diff: String,
        /// Whether the diff exceeds its size budget.
        "isTruncated" if is_none => pub is_truncated: Option<bool>,
        /// Previous path for a rename.
        "oldPath" if is_none => pub old_path: Option<String>,
        /// Repository-relative file path.
        "path" => pub path: String,
    }

    /// Changed files in a checkout.
    pub struct GitDiffChangesResult {
        /// Changes in repository order.
        "changes" => pub changes: Vec<GitDiffFileChange>,
    }

    /// Parameters for an unstaged repository diff without a live model session.
    pub struct GitDiffRequest {
        /// Absolute working directory. Changes cover its entire Git working tree.
        "cwd" => pub cwd: String,
        /// Ignore whitespace-only changes. Defaults to false.
        "ignoreWhitespace" if is_none => pub ignore_whitespace: Option<bool>,
    }

    /// The directory and root-resolution policy for repository discovery.
    pub struct GitFindRootRequest {
        /// Absolute directory from which to discover the repository.
        "cwd" => pub cwd: String,
        /// Resolve a linked worktree to its main repository. Defaults to false.
        "resolveWorktrees" if is_none => pub resolve_worktrees: Option<bool>,
    }

    /// One HTTP header in an ordered list.
    pub(crate) struct GitHubFetchHeader {
        /// HTTP header name. The list preserves order and repeated names.
        "name" => pub name: String,
        /// HTTP header value.
        "value" => pub value: String,
    }

    /// A user-facing HTTP failure formatted in the runtime.
    pub(crate) struct GitHubFetchHttpError {
        /// Complete user-facing error text.
        "message" => pub message: String,
        /// Parsed response body serialized as JSON, when available.
        "responseBodyJson" if is_none => pub response_body_json: Option<String>,
    }

    /// A pre-resolved address for a GitHub request.
    pub struct GitHubFetchPinnedAddress {
        /// Address the network transport must use.
        "address" => pub address: String,
    }

    /// Proxy environment for one authenticated GitHub request.
    pub struct GitHubFetchProxyEnvironment {
        /// Proxy for HTTP requests.
        "httpProxy" if is_none => pub http_proxy: Option<String>,
        /// Proxy for HTTPS requests.
        "httpsProxy" if is_none => pub https_proxy: Option<String>,
        /// Hosts that bypass the proxy.
        "noProxy" if is_none => pub no_proxy: Option<String>,
    }

    /// Owner, name, and host of a GitHub repository, as resolved from a git remote URL.
    pub struct GitHubRepositoryIdentity {
        /// Host the remote points at, for example `github.com` or a GitHub Enterprise hostname.
        "host" => pub host: String,
        /// Repository name, without the owner prefix or the `.git` suffix.
        "name" => pub name: String,
        /// Repository owner login (user or organization).
        "owner" => pub owner: String,
    }

    /// Client environment metadata describing the process that produced a telemetry event.
    pub struct GitHubTelemetryClientInfo {
        /// Copilot CLI version string.
        "cli_version" => pub cli_version: String,
        /// Name of the client application.
        "client_name" if is_none => pub client_name: Option<String>,
        /// Type of client.
        "client_type" if is_none => pub client_type: Option<String>,
        /// Copilot subscription plan, when known.
        "copilot_plan" if is_none => pub copilot_plan: Option<String>,
        /// Number of logical CPU cores on the host.
        "cpu_count" if is_none => pub cpu_count: Option<i64>,
        /// Distinct CPU model names for the host, comma-separated.
        "cpu_model" if is_none => pub cpu_model: Option<String>,
        /// Stable machine identifier for the device.
        "dev_device_id" if is_none => pub dev_device_id: Option<String>,
        /// Whether the user is a GitHub/Microsoft staff member.
        "is_staff" if is_none => pub is_staff: Option<bool>,
        /// Node.js runtime version string.
        "node_version" => pub node_version: String,
        /// Operating system architecture (e.g. arm64, x64).
        "os_arch" => pub os_arch: String,
        /// Operating system platform (e.g. darwin, linux, win32).
        "os_platform" => pub os_platform: String,
        /// Operating system version string.
        "os_version" => pub os_version: String,
    }

    /// A single telemetry event in the runtime's native GitHub-shaped telemetry format, forwarded verbatim to opted-in hosts. The `restricted` flag on the enclosing GitHubTelemetryNotification distinguishes standard from restricted events; the payload shape is identical for both.
    pub struct GitHubTelemetryEvent {
        /// Client environment metadata.
        "client" if is_none => pub client: Option<GitHubTelemetryClientInfo>,
        /// Copilot tracking ID for user-level attribution.
        "copilot_tracking_id" if is_none => pub copilot_tracking_id: Option<String>,
        /// Timestamp when the event was created (ISO 8601 format).
        "created_at" if is_none => pub created_at: Option<String>,
        /// Experiment assignment context.
        "exp_assignment_context" if is_none => pub exp_assignment_context: Option<String>,
        /// Feature flags enabled for this session, as a map from flag to value.
        "features" if is_none => pub features: Option<HashMap<String, String>>,
        /// Event type/kind (e.g. get_completion_with_tools_turn, tool_call_executed).
        "kind" => pub kind: String,
        /// Numeric metrics as a map from key to value.
        "metrics" => pub metrics: HashMap<String, f64>,
        /// Reference to the model call that produced this event.
        "model_call_id" if is_none => pub model_call_id: Option<String>,
        /// String-valued properties as a map from key to value.
        "properties" => pub properties: HashMap<String, String>,
        /// Session identifier the event belongs to.
        "session_id" if is_none => pub session_id: Option<String>,
    }

    /// Payload for a `gitHubTelemetry.event` notification: a single GitHub telemetry event the runtime forwards to a host connection that opted into telemetry forwarding during the `server.connect` handshake.
    pub struct GitHubTelemetryNotification {
        /// The telemetry event, in the runtime's native GitHub-shaped telemetry format.
        "event" => pub event: GitHubTelemetryEvent,
        /// Whether this is a restricted telemetry event (cli.restricted_telemetry). Hosts must route restricted events to first-party Microsoft stores only.
        "restricted" => pub restricted: bool,
        /// Session the telemetry event belongs to, when it is session-scoped. Omitted for sessionless events (for example, `server.sendTelemetry` calls with no session id), which are still forwarded to opted-in connections.
        "sessionId" if is_none => pub session_id: Option<SessionId>,
    }

    /// Asks the SDK client to acquire a GitHub access token from an opaque callback registration.
    pub struct GitHubTokenAcquireRequest {
        /// Effective GitHub host for which the callback must return a token.
        "host" => pub host: String,
        /// Why the runtime is requesting a GitHub credential.
        "reason" => pub reason: GitHubTokenAcquireReason,
        /// Opaque identifier generated by the SDK for this callback registration.
        "registrationId" => pub registration_id: String,
        /// Session receiving the token. Absent only before a cloud session has been assigned its id.
        "sessionId" if is_none => pub session_id: Option<SessionId>,
    }

    /// Carry persisted trust from a repository root to a new worktree, without granting trust from a narrower subdirectory.
    pub struct GitInheritTrustRequest {
        /// Host configuration directory. Omission uses the normal configuration root.
        "configDir" if is_none => pub config_dir: Option<String>,
        /// Destination worktree directory.
        "destination" => pub destination: String,
        /// Source checkout directory; resolved to the main repository root before the trust check.
        "source" => pub source: String,
    }

    /// A worktree with restored local changes.
    pub struct GitMovedWorktree {
        /// Actual branch name.
        "branch" => pub branch: String,
        /// Untracked nested repositories that remain in the source checkout.
        "leftBehindRepositories" => pub left_behind_repositories: Vec<String>,
        /// Submodules whose local changes remain in the source checkout.
        "leftBehindSubmodules" => pub left_behind_submodules: Vec<String>,
        /// Whether changes moved.
        "movedChanges" => pub moved_changes: bool,
        /// Destination directory.
        "path" => pub path: String,
    }

    /// A worktree to receive checkout changes from the current HEAD.
    pub struct GitMoveWorktreeRequest {
        /// Permit a numeric suffix on branch collisions.
        "allowSuffix" => pub allow_suffix: bool,
        /// Requested branch name.
        "branch" => pub branch: String,
        /// Absolute repository root.
        "gitRoot" => pub git_root: String,
        /// Worktree path template. Omission uses the normal sibling layout.
        "pathTemplate" if is_none => pub path_template: Option<String>,
    }

    /// A named worktree to create, reuse, or check for collisions.
    pub struct GitNamedWorktreeRequest {
        /// Base ref. Omission resolves the default branch with a HEAD fallback.
        "baseRef" if is_none => pub base_ref: Option<String>,
        /// Absolute repository root.
        "gitRoot" => pub git_root: String,
        /// Worktree branch name.
        "name" => pub name: String,
        /// Worktree path template.
        "pathTemplate" if is_none => pub path_template: Option<String>,
    }

    /// Read a file from the HEAD tree, without changing the checkout.
    pub struct GitReadHeadFileRequest {
        /// Absolute checkout directory.
        "cwd" => pub cwd: String,
        /// Repository-relative file path.
        "path" => pub path: String,
    }

    /// The remote names configured in a checkout.
    pub struct GitRemotesResult {
        /// Remote names in Git's order.
        "remotes" => pub remotes: Vec<String>,
    }

    /// Repository identity and forge host.
    pub struct GitRepoIdentifierInfo {
        /// Forge host.
        "host" => pub host: String,
        /// Forge type: github or ado.
        "hostType" => pub host_type: SessionWorkingDirectoryContextHostType,
        /// Repository identifier.
        "identifier" => pub identifier: String,
    }

    /// A worktree for an issue or pull request.
    pub struct GitResourceWorktreeRequest {
        /// Absolute repository root.
        "gitRoot" => pub git_root: String,
        /// Issue or pull request number.
        "number" => pub number: i64,
        /// Worktree path template.
        "pathTemplate" if is_none => pub path_template: Option<String>,
        /// Remote to fetch. Omission uses the normal remote.
        "remote" if is_none => pub remote: Option<String>,
        /// Resource title used in the branch name.
        "title" => pub title: String,
    }

    /// Working-tree status and explicit failure policy.
    pub struct GitWorkingTreeStatusRequest {
        /// Absolute working-tree directory.
        "cwd" => pub cwd: String,
        /// Return a clean status on failure. Defaults to false, which propagates errors.
        "fallbackToClean" if is_none => pub fallback_to_clean: Option<bool>,
    }

    /// A worktree to create from a selected base.
    pub struct GitWorktreeRequest {
        /// Permit a numeric suffix on branch collisions.
        "allowSuffix" => pub allow_suffix: bool,
        /// Base ref. Omission resolves the default branch, with a HEAD fallback.
        "baseRef" if is_none => pub base_ref: Option<String>,
        /// Requested branch name.
        "branch" => pub branch: String,
        /// Absolute repository root.
        "gitRoot" => pub git_root: String,
        /// Worktree path template. Omission uses the normal sibling layout.
        "pathTemplate" if is_none => pub path_template: Option<String>,
    }

    /// Checkout changes to summarize.
    pub struct GitWorktreeSummaryRequest {
        /// Absolute repository root.
        "gitRoot" => pub git_root: String,
        /// Maximum number of files to include.
        "maxFiles" => pub max_files: i64,
    }

    /// Remote control is connected to a local session.
    pub struct RemoteControlStatusActive {
        /// Session id remote control is pointed at.
        "attachedSessionId" => pub attached_session_id: String,
        /// True while a read-only/session-sync export is deferred, awaiting the first `user.message` before its MC session exists. Marked internal: this field is excluded from the public SDK surface and is populated only on the CLI in-process path.
        #[doc(hidden)]
        "awaitingFirstMessage" if is_none => pub(crate) awaiting_first_message: Option<bool>,
        /// MC frontend URL for this session, when known.
        "frontendUrl" if is_none => pub frontend_url: Option<String>,
        /// Whether the MC session may steer this session.
        "isSteerable" => pub is_steerable: bool,
        /// In-process prompt-manager handle (CLI-only optimization). Marked internal: this field is excluded from the public SDK surface. Retained as an optional compatibility field; native remote control does not populate or consume it.
        #[doc(hidden)]
        "promptManager" if is_none => pub(crate) prompt_manager: Option<serde_json::Value>,
        /// Remote control state tag: active.
        "state" => pub state: RemoteControlStatusActiveState,
    }

    /// Remote control is in the middle of initial setup.
    pub struct RemoteControlStatusConnecting {
        /// Session id the connection is attaching to.
        "attachedSessionId" => pub attached_session_id: String,
        /// Remote control state tag: connecting.
        "state" => pub state: RemoteControlStatusConnectingState,
    }

    /// The last setup attempt failed. The singleton is otherwise off.
    pub struct RemoteControlStatusError {
        /// Session id the failing setup attempt targeted, when known.
        "attachedSessionId" if is_none => pub attached_session_id: Option<String>,
        /// Human-readable error message from the last setup attempt.
        "error" => pub error: String,
        /// Remote control state tag: setup failed.
        "state" => pub state: RemoteControlStatusErrorState,
    }

    /// Remote control is not connected.
    pub struct RemoteControlStatusOff {
        /// Remote control state tag: not connected.
        "state" => pub state: RemoteControlStatusOffState,
    }

    /// Optional remote session mode ("off", "export", or "on"); defaults to enabling both export and remote steering.
    pub struct RemoteEnableRequest {
        /// Per-session remote mode. "off" disables remote, "export" exports session events to GitHub without enabling remote steering, "on" enables both export and remote steering.
        "mode" if is_none => pub mode: Option<RemoteSessionMode>,
    }

    /// Reads a registered task link. A trusted in-process CLI host can select its live local attachment.
    pub struct RemoteGetFrontendUrlRequest {
        /// Original local attachment identity. Only the trusted in-process CLI host can use this field.
        "attachId" if is_none => pub attach_id: Option<i64>,
    }

    /// Authenticate resources using the connection owner's renewable credential.
    pub struct RemoteHostAuthenticateResourcesRequest {
        /// Additional protected resources to answer alongside advertised requirements.
        "extraResources" if is_none => pub extra_resources: Option<Vec<String>>,
        /// Owned outgoing connection UUID.
        "hostId" => pub host_id: String,
    }

    /// Authentication outcome for one protected resource.
    pub struct RemoteHostResourceAuthentication {
        /// Host failure detail when authentication failed.
        "error" if is_none => pub error: Option<String>,
        /// Whether the host accepted the credential.
        "ok" => pub ok: bool,
        /// Protected resource URI.
        "resource" => pub resource: String,
    }

    /// Create a session on the existing remote host.
    pub struct RemoteHostCreateSessionRequest {
        /// Owned outgoing connection UUID.
        "hostId" => pub host_id: String,
        /// Native AHP session options, including model, provider, directory, and project selection.
        "options" if is_none => pub options: Option<serde_json::Value>,
        /// Optional initial prompt, sent exactly once by the owning engine.
        "text" if is_none => pub text: Option<String>,
    }

    /// Address an outgoing connection owned by this SDK connection.
    pub struct RemoteHostRequest {
        /// Outgoing connection UUID returned by create.
        "hostId" => pub host_id: String,
    }

    /// Operate on a session belonging to an owned outgoing connection.
    pub struct RemoteHostSessionRequest {
        /// Owned outgoing connection UUID.
        "hostId" => pub host_id: String,
        /// AHP session URI advertised by that connection.
        "sessionUri" => pub session_uri: String,
    }

    /// New remote-steerability state to persist as a `session.remote_steerable_changed` event.
    pub struct RemoteNotifySteerableChangedRequest {
        /// Whether the session now supports remote steering via GitHub. The runtime persists this as a `session.remote_steerable_changed` event so resume/replay sees the up-to-date capability.
        "remoteSteerable" => pub remote_steerable: bool,
    }

    /// Compaction summary checkpoint to persist.
    pub struct WorkspacesAddSummaryRequest {
        /// Markdown summary content to persist.
        "content" => pub content: String,
        /// Summary title shown in checkpoint listings.
        "title" => pub title: String,
    }

    /// Directory to create within the session workspace files directory.
    pub struct WorkspacesCreateDirectoryRequest {
        /// Slash-separated relative path within the workspace files directory
        "path" => pub path: String,
        /// Whether to create missing parent directories. Defaults to false.
        "recursive" if is_none => pub recursive: Option<bool>,
    }

    /// Relative path and UTF-8 content for the workspace file to create or overwrite.
    pub struct WorkspacesCreateFileRequest {
        /// File content to write as a UTF-8 string
        "content" => pub content: String,
        /// Slash-separated relative path within the workspace files directory
        "path" => pub path: String,
    }

    /// Parameters for computing a workspace diff.
    pub struct WorkspacesDiffRequest {
        /// When true, ignore whitespace-only changes (git `--ignore-all-space`). Defaults to false.
        "ignoreWhitespace" if is_none => pub ignore_whitespace: Option<bool>,
        /// Include the full before/after text used to compute each session diff. Defaults to false; true is accepted only for session mode. Existing capture/read limits still apply, and binary or unavailable contents are not returned. This can substantially increase response size.
        "includeContents" if is_none => pub include_contents: Option<bool>,
        /// Diff mode requested by the client.
        "mode" => pub mode: WorkspaceDiffMode,
    }

    /// Optional session context used when creating a local workspace.
    pub struct WorkspacesEnsureRequest {
        /// Opaque workspace context supplied by the session host.
        "context" if is_none => pub context: Option<serde_json::Value>,
    }

    /// Current workspace metadata for the session, including its absolute filesystem path when available.
    pub struct WorkspacesGetWorkspaceResult {
        /// Absolute filesystem path to the workspace directory. Omitted when the session has no workspace (e.g. remote sessions).
        "path" if is_none => pub path: Option<String>,
        /// Current workspace metadata, or null if not available
        "workspace" => pub workspace: Option<WorkspacesGetWorkspaceResultWorkspace>,
    }

    /// Checkpoint number to read.
    pub struct WorkspacesReadCheckpointRequest {
        /// Checkpoint number to read
        "number" => pub number: i64,
    }

    /// Relative path of the workspace file to read.
    pub struct WorkspacesReadFileRequest {
        /// Slash-separated relative path within the workspace files directory
        "path" => pub path: String,
    }

    /// File or directory to remove from the session workspace files directory.
    pub struct WorkspacesRemovePathRequest {
        /// Whether a missing path should be treated as success. Defaults to false.
        "force" if is_none => pub force: Option<bool>,
        /// Slash-separated relative path within the workspace files directory
        "path" => pub path: String,
        /// Whether to remove directory contents recursively. Defaults to false.
        "recursive" if is_none => pub recursive: Option<bool>,
    }

    /// Source and destination paths for a rename within the session workspace files directory.
    pub struct WorkspacesRenamePathRequest {
        /// Slash-separated destination path relative to the workspace files directory
        "destination" => pub destination: String,
        /// Slash-separated source path relative to the workspace files directory
        "source" => pub source: String,
    }

    /// Pasted content to save as a UTF-8 file in the session workspace.
    pub struct WorkspacesSaveLargePasteRequest {
        /// Pasted content to save as a UTF-8 file
        "content" => pub content: String,
    }

    /// Descriptor for the saved paste file, or null when the workspace is unavailable.
    pub struct WorkspacesSaveLargePasteResult {
        /// Saved-paste descriptor, or null when the workspace is unavailable (e.g. CCA runtime, non-infinite sessions, remote sessions)
        "saved" => pub saved: Option<WorkspacesSaveLargePasteResultSaved>,
    }

    /// Relative path of the workspace file or directory to inspect.
    pub struct WorkspacesStatFileRequest {
        /// Slash-separated relative path within the workspace files directory
        "path" => pub path: String,
    }

    /// Rollback point for local workspace summaries.
    pub struct WorkspacesTruncateSummariesRequest {
        /// Highest checkpoint number to keep. Checkpoints 1 through keepCount (the oldest) are kept and every later checkpoint is deleted; 0 deletes all.
        "keepCount" => pub keep_count: i64,
    }

    /// Public-facing workspace metadata for this session, or null if the session has no associated workspace. Excludes runtime-internal fields (GitHub IDs, summary count, internal flags).
    pub struct WorkspaceSummary {
        /// Branch checked out at session start, if any
        "branch" if is_none => pub branch: Option<String>,
        /// ISO 8601 timestamp when the workspace was created
        "created_at" if is_none => pub created_at: Option<String>,
        /// Current working directory at session start
        "cwd" if is_none => pub cwd: Option<String>,
        /// Resolved git root for cwd, if any
        "git_root" if is_none => pub git_root: Option<String>,
        /// Repository host type, if known
        "host_type" if is_none => pub host_type: Option<WorkspaceSummaryHostType>,
        /// Workspace identifier (1:1 with sessionId)
        "id" => pub id: String,
        /// Display name for the session, if set
        "name" if is_none => pub name: Option<String>,
        /// Repository identifier in 'owner/repo' or 'org/project/repo' format, if any
        "repository" if is_none => pub repository: Option<String>,
        /// ISO 8601 timestamp when the workspace was last updated
        "updated_at" if is_none => pub updated_at: Option<String>,
        /// Whether the display name was explicitly set by the user
        "user_named" if is_none => pub user_named: Option<bool>,
    }

    /// Workspace metadata fields to update.
    pub struct WorkspacesUpdateMetadataRequest {
        /// Opaque workspace context supplied by the session host.
        "context" if is_none => pub context: Option<serde_json::Value>,
        /// Optional workspace display name override.
        "name" if is_none => pub name: Option<String>,
    }

    /// Autopilot objective file content to persist.
    pub struct WorkspacesWriteAutopilotObjectiveRequest {
        /// Autopilot objective file content.
        "content" => pub content: String,
    }
}

wire_struct! {
    /// Authenticate to github.com.
    pub struct AccountAuthenticateBeginRequestGitHub {
        /// Account provider to authenticate.
        "kind" => pub kind: AccountAuthenticateBeginRequestGitHubKind,
        /// Authorization method; omitted means web.
        "method" if is_none => pub method: Option<AuthenticateMethod>,
    }

    /// Authenticate to a GitHub Enterprise Cloud host.
    pub struct AccountAuthenticateBeginRequestGitHubEnterpriseCloud {
        /// GitHub Enterprise Cloud hostname or URL.
        "host" => pub host: String,
        /// Account provider to authenticate.
        "kind" => pub kind: AccountAuthenticateBeginRequestGitHubEnterpriseCloudKind,
        /// Authorization method; omitted means web.
        "method" if is_none => pub method: Option<AuthenticateMethod>,
    }

    /// Establish a Microsoft Entra base identity.
    pub struct AccountAuthenticateBeginRequestEntra {
        /// Existing Entra account to authenticate, if one was selected.
        "accountId" if is_none => pub account_id: Option<String>,
        /// When to prompt; omitted means silent then interactive.
        "interaction" if is_none => pub interaction: Option<AuthenticateInteraction>,
        /// Account provider to authenticate.
        "kind" => pub kind: AccountAuthenticateBeginRequestEntraKind,
    }

    /// Authenticate a GitHub Enterprise Managed User linked to an Entra identity.
    pub struct AccountAuthenticateBeginRequestEntraEmu {
        /// The saved Entra base account to use.
        "baseAccountId" => pub base_account_id: String,
        /// When to prompt; omitted means silent then interactive.
        "interaction" if is_none => pub interaction: Option<AuthenticateInteraction>,
        /// Account provider to authenticate.
        "kind" => pub kind: AccountAuthenticateBeginRequestEntraEmuKind,
    }

    /// Silently authenticate Microsoft 365 Copilot with a saved Entra identity.
    pub struct AccountAuthenticateBeginRequestMicrosoft365Copilot {
        /// The saved Entra base account to use.
        "baseAccountId" => pub base_account_id: String,
        /// Account provider to authenticate.
        "kind" => pub kind: AccountAuthenticateBeginRequestMicrosoft365CopilotKind,
    }

    pub struct DiagnosticsReadResultEntriesItem {
        /// Agent identifier for a subagent host. Omitted for the root agent.
        "agentId" if is_none => pub agent_id: Option<String>,
        /// Typed MCP diagnostic detail.
        "details" => pub details: McpDiagnosticDetails,
        /// Severity of this emitted diagnostic record.
        "level" => pub level: DiagnosticSeverity,
        /// Human-readable diagnostic summary.
        "message" => pub message: String,
        /// Original byte count when a known-size message or data value was truncated.
        "originalBytes" if is_none => pub original_bytes: Option<i64>,
        /// Diagnostic source identifying the typed details payload.
        "source" => pub source: DiagnosticsReadResultEntriesItemSource,
        /// UTC RFC 3339 timestamp captured at the diagnostic source.
        "timestamp" => pub timestamp: String,
        /// Whether message or data was truncated to the record-size bound.
        "truncated" if is_none => pub truncated: Option<bool>,
    }

    pub struct GitHubFetchResultResponse {
        /// Complete response bytes encoded as base64.
        "bodyBase64" => pub body_base64: String,
        /// Response headers.
        #[doc(hidden)]
        "headers" => pub(crate) headers: Vec<GitHubFetchHeader>,
        /// Formatted non-success response for a named operation.
        #[doc(hidden)]
        "httpError" if is_none => pub(crate) http_error: Option<GitHubFetchHttpError>,
        "kind" => pub kind: GitHubFetchResultResponseKind,
        /// HTTP status, including non-success responses.
        "status" => pub status: i32,
        /// HTTP status text.
        "statusText" => pub status_text: String,
        /// Final response URL.
        "url" => pub url: String,
    }

    pub struct GitHubFetchResultCircuitBreaker {
        /// Host whose breaker is open.
        "host" => pub host: String,
        "kind" => pub kind: GitHubFetchResultCircuitBreakerKind,
        /// Complete circuit-breaker message.
        "message" => pub message: String,
        /// Remaining backoff in milliseconds.
        "timeUntilRetryMs" => pub time_until_retry_ms: i64,
    }

    pub struct GitHubFetchResultProxyResponse {
        "kind" => pub kind: GitHubFetchResultProxyResponseKind,
        /// Complete proxy failure message.
        "message" => pub message: String,
        /// HTTP proxy status.
        "status" => pub status: i32,
    }

    pub struct GitHubFetchResultFailed {
        "kind" => pub kind: GitHubFetchResultFailedKind,
        /// Authentication, transport, or cancellation error.
        "message" => pub message: String,
    }

    pub struct GitHubTokenAcquireResultToken {
        /// GitHub access token acquired by the SDK host.
        "accessToken" => pub access_token: String,
        /// Remaining token lifetime in seconds when callback execution completes. It must exceed the one-hour preflight refresh threshold, and still exceed it after the runtime validates the token: validation time counts against this lifetime, so a value just above 3600 can be rejected.
        "expiresIn" => pub expires_in: i64,
        /// GitHub credential response variant discriminator.
        "kind" => pub kind: GitHubTokenAcquireResultTokenKind,
        /// OAuth token type. Defaults to bearer when omitted.
        "tokenType" if is_none => pub token_type: Option<String>,
    }

    pub struct GitHubTokenAcquireResultCancelled {
        /// GitHub credential response variant discriminator.
        "kind" => pub kind: GitHubTokenAcquireResultCancelledKind,
    }

    /// Select a session from the engine's existing catalog.
    pub struct RemoteHostCommandSelectSession {
        /// Optional session identifier; absence selects the engine's default.
        "sessionId" if is_none => pub session_id: Option<SessionId>,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSelectSessionType,
    }

    /// Read the effective client identity assigned during connection.
    pub struct RemoteHostCommandClientId {
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandClientIdType,
    }

    /// Prepare local controller attachments before they cross the remote boundary.
    pub struct RemoteHostCommandPrepareAttachments {
        /// Existing SDK attachment descriptions.
        "attachments" => pub attachments: Vec<serde_json::Value>,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandPrepareAttachmentsType,
    }

    /// Start a remote turn exactly once.
    pub struct RemoteHostCommandStartTurn {
        /// Prepared AHP attachments.
        "attachments" if is_none => pub attachments: Option<Vec<serde_json::Value>>,
        /// Optional distinct model prompt.
        "modelText" if is_none => pub model_text: Option<String>,
        /// Display prompt.
        "text" => pub text: String,
        /// Optional caller-selected turn identifier.
        "turnId" if is_none => pub turn_id: Option<String>,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandStartTurnType,
    }

    /// Cancel an existing remote turn.
    pub struct RemoteHostCommandCancelTurn {
        /// Turn identifier.
        "turnId" => pub turn_id: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandCancelTurnType,
    }

    /// Answer a pending tool approval.
    pub struct RemoteHostCommandConfirmToolCall {
        /// Approval decision.
        "approved" => pub approved: bool,
        /// Permission context forwarded to the session owner.
        "decisionContext" if is_none => pub decision_context: Option<serde_json::Value>,
        /// Machine-readable decision reason.
        "reason" if is_none => pub reason: Option<String>,
        /// User-visible reason.
        "reasonMessage" if is_none => pub reason_message: Option<String>,
        /// Host-advertised option identifier.
        "selectedOptionId" if is_none => pub selected_option_id: Option<String>,
        /// Tool call identifier.
        "toolCallId" => pub tool_call_id: String,
        /// Turn identifier.
        "turnId" => pub turn_id: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandConfirmToolCallType,
    }

    /// Answer approval for a tool result.
    pub struct RemoteHostCommandConfirmToolResult {
        /// Approval decision.
        "approved" => pub approved: bool,
        /// Permission context.
        "decisionContext" if is_none => pub decision_context: Option<serde_json::Value>,
        /// Tool call identifier.
        "toolCallId" => pub tool_call_id: String,
        /// Turn identifier.
        "turnId" => pub turn_id: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandConfirmToolResultType,
    }

    /// Complete a tool call on its owning chat.
    pub struct RemoteHostCommandCompleteToolCall {
        /// AHP tool result.
        "result" => pub result: serde_json::Value,
        /// Tool call identifier.
        "toolCallId" => pub tool_call_id: String,
        /// Turn identifier.
        "turnId" => pub turn_id: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandCompleteToolCallType,
    }

    /// Change the remote session mode.
    pub struct RemoteHostCommandSetMode {
        /// Remote mode identifier.
        "mode" => pub mode: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSetModeType,
    }

    /// Set permitted model identifiers.
    pub struct RemoteHostCommandSetAllowedModels {
        /// Null restores the host's default model policy.
        "allowedModels" if is_none => pub allowed_models: Option<Vec<String>>,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSetAllowedModelsType,
    }

    /// Read models through the remote owner.
    pub struct RemoteHostCommandGetSessionModels {
        /// Whether to bypass the host model cache.
        "skipCache" => pub skip_cache: bool,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandGetSessionModelsType,
    }

    /// Change the approval mode.
    pub struct RemoteHostCommandSetApprovalMode {
        /// Approval mode identifier.
        "mode" => pub mode: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSetApprovalModeType,
    }

    /// Set the remote session's approve-all state.
    pub struct RemoteHostCommandSetSessionApproveAll {
        /// Whether approve-all is enabled.
        "enabled" => pub enabled: bool,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSetSessionApproveAllType,
    }

    /// Answer a pending plan approval.
    pub struct RemoteHostCommandCompleteExitPlanInput {
        /// Approval decision.
        "approved" => pub approved: bool,
        /// Optional user feedback.
        "feedback" if is_none => pub feedback: Option<String>,
        /// Pending request identifier.
        "requestId" => pub request_id: RequestId,
        /// Selected host action.
        "selectedAction" if is_none => pub selected_action: Option<String>,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandCompleteExitPlanInputType,
    }

    /// Answer an interactive user question.
    pub struct RemoteHostCommandCompleteUserInput {
        /// User answer.
        "answer" => pub answer: String,
        /// Whether the user dismissed the question.
        "dismissed" => pub dismissed: bool,
        /// Whether the answer is text.
        "isText" => pub is_text: bool,
        /// Optional question identifier.
        "questionId" if is_none => pub question_id: Option<String>,
        /// Pending request identifier.
        "requestId" => pub request_id: RequestId,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandCompleteUserInputType,
        /// Whether the answer came from a freeform entry.
        "wasFreeform" => pub was_freeform: bool,
    }

    /// Select an AHP model.
    pub struct RemoteHostCommandSetModel {
        /// Host-advertised model selection.
        "model" => pub model: serde_json::Value,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSetModelType,
    }

    /// Publish shared composer text.
    pub struct RemoteHostCommandSetDraftText {
        /// Composer text.
        "text" => pub text: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSetDraftTextType,
    }

    /// Publish shared terminal view state.
    pub struct RemoteHostCommandPublishViewState {
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandPublishViewStateType,
        /// Application view projection.
        "view" => pub view: serde_json::Value,
    }

    /// Select a host agent.
    pub struct RemoteHostCommandSelectAgent {
        /// Agent URI; null selects the host default.
        "agentUri" if is_none => pub agent_uri: Option<String>,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSelectAgentType,
    }

    /// Insert or replace a queued or steering message.
    pub struct RemoteHostCommandSetPendingMessage {
        /// Prepared AHP attachments.
        "attachments" if is_none => pub attachments: Option<Vec<serde_json::Value>>,
        /// Message identifier.
        "id" => pub id: String,
        /// AHP pending message kind.
        "kind" => pub kind: RemoteHostPendingMessageKind,
        /// Optional distinct model prompt.
        "modelText" if is_none => pub model_text: Option<String>,
        /// Display prompt.
        "text" => pub text: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSetPendingMessageType,
    }

    /// Remove a queued or steering message.
    pub struct RemoteHostCommandRemovePendingMessage {
        /// Message identifier.
        "id" => pub id: String,
        /// AHP pending message kind.
        "kind" => pub kind: RemoteHostPendingMessageKind,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandRemovePendingMessageType,
    }

    /// Read the remote session's changeset.
    pub struct RemoteHostCommandSessionDiff {
        /// Requested workspace diff mode.
        "mode" => pub mode: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSessionDiffType,
    }

    /// Announce this client's presence.
    pub struct RemoteHostCommandAnnounceActiveClient {
        /// Optional client display name.
        "displayName" if is_none => pub display_name: Option<String>,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandAnnounceActiveClientType,
    }

    /// Withdraw this client's presence.
    pub struct RemoteHostCommandRemoveActiveClient {
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandRemoveActiveClientType,
    }

    /// Change a remote session title.
    pub struct RemoteHostCommandSetTitle {
        /// New title.
        "title" => pub title: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandSetTitleType,
    }

    /// Read the owner-authoritative Autopilot objective.
    pub struct RemoteHostCommandGetAutopilotObjectiveState {
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandGetAutopilotObjectiveStateType,
    }

    /// Disable the sandbox through its pending owner request.
    pub struct RemoteHostCommandDisableSandboxForSession {
        /// Permission decision context.
        "decisionContext" if is_none => pub decision_context: Option<serde_json::Value>,
        /// Pending request identifier.
        "requestId" => pub request_id: RequestId,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandDisableSandboxForSessionType,
    }

    /// Read the remote plan.
    pub struct RemoteHostCommandGetPlan {
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandGetPlanType,
    }

    /// List checkpoint titles.
    pub struct RemoteHostCommandListCheckpoints {
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandListCheckpointsType,
    }

    /// Read one checkpoint.
    pub struct RemoteHostCommandReadCheckpoint {
        /// Checkpoint number.
        "number" => pub number: i64,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandReadCheckpointType,
    }

    /// List remote workspace files.
    pub struct RemoteHostCommandListWorkspaceFiles {
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandListWorkspaceFilesType,
    }

    /// Request remote composer completions.
    pub struct RemoteHostCommandCompletions {
        /// Cursor offset in UTF-16 code units.
        "offset" => pub offset: i64,
        /// Composer text.
        "text" => pub text: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandCompletionsType,
    }

    /// Associate local shell routing with the remote session.
    pub struct RemoteHostCommandBindUserRequestedShell {
        /// Native session identifier owned by the same runtime.
        "nativeSessionId" => pub native_session_id: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandBindUserRequestedShellType,
    }

    /// Resolve a pending MCP resource approval through the session owner.
    pub struct RemoteHostCommandAuthorizeMcpResource {
        /// Existing resource authorization context.
        "context" => pub context: serde_json::Value,
        /// Native session identifier.
        "nativeSessionId" => pub native_session_id: String,
        /// Pending request identifier.
        "requestId" => pub request_id: RequestId,
        /// Protected resource URI.
        "resource" => pub resource: String,
        /// Native operation executed by the owning remote connection.
        "type" => pub r#type: RemoteHostCommandAuthorizeMcpResourceType,
    }

    /// Connect directly without sharing a GitHub credential unless explicitly allowed.
    pub struct RemoteHostTransportDirect {
        /// Explicit user permission to share the owner's GitHub credential with this endpoint.
        "authenticateWithGitHub" if is_none => pub authenticate_with_git_hub: Option<bool>,
        /// Outgoing AHP transport selected by the application.
        "kind" => pub kind: RemoteHostTransportDirectKind,
        /// Absolute WebSocket endpoint selected by the application.
        "url" => pub url: String,
    }

    /// Connect through the authenticated account's Mission Control environment.
    pub struct RemoteHostTransportMissionControl {
        /// Mission Control service endpoint.
        "baseUrl" => pub base_url: String,
        /// Environment identifier, preserving its original case.
        "environmentId" => pub environment_id: String,
        /// Outgoing AHP transport selected by the application.
        "kind" => pub kind: RemoteHostTransportMissionControlKind,
    }

    /// A session action projected by the existing relay engine.
    pub struct RemoteHostSessionChanged {
        /// Existing engine projection of the remote action.
        "dispatch" => pub dispatch: serde_json::Value,
        /// Owned outgoing connection UUID.
        "hostId" => pub host_id: String,
        /// Subscribed AHP session URI.
        "sessionUri" => pub session_uri: String,
    }

    /// Revisioned connection notification, delivered only to its owning SDK peer.
    pub struct RemoteHostStateChanged {
        /// Owned outgoing connection UUID.
        "hostId" => pub host_id: String,
        /// Canonical engine state.
        "state" => pub state: serde_json::Value,
    }
}

request_options! {
    #[doc = experimental_type_docs!()]
    pub struct AccountGetQuotaOptions {
        legacy: AccountGetQuotaRequest,
        new();
        optional {
            /// Explicit GitHub token. Do not combine with accountId.
            git_hub_token => pub fn(impl Into<String> => into),
        }
        added {
            /// Saved account ID from account.list. Do not combine with gitHubToken.
            account_id: Option<String> => pub fn(impl Into<String> => into),
            /// Omit to reuse recent readings and fetch missing or stale data.
            cache_policy: Option<QuotaCachePolicy> => pub fn(QuotaCachePolicy),
        }
    }
}

request_options! {
    #[doc = experimental_type_docs!()]
    pub struct AccountLogoutOptions {
        legacy: AccountLogoutRequest,
        new();
        optional {
            /// Opaque credential selector returned by `account.getAllUsers`
            selection_id => pub fn(impl Into<String> => into),
            /// Authentication identity accepted for compatibility with existing SDK clients
            auth_info => pub fn(AuthIdentity),
        }
        added {
            /// Opaque account identifier from account.list. Removes saved accounts even when their credentials are unavailable.
            account_id: Option<String> => pub fn(impl Into<String> => into),
        }
    }
}

/// A started login flow: its opaque id and first step.
#[doc = experimental_type_docs!()]
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct AuthLoginBegun {
    /// Opaque flow id used to advance or cancel this login.
    pub flow_id: String,
    /// The first step of the flow.
    pub step: AuthLoginStep,
}

/// Execute a closed native operation on an owned remote host.
#[doc = experimental_type_docs!()]
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct RemoteHostCommandRequest {
    /// Native engine command; arbitrary protocol methods are not accepted.
    pub command: RemoteHostCommand,
    /// Owned outgoing connection UUID.
    pub host_id: String,
    /// AHP session or chat URI; absent only for connection-wide commands.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub session_uri: Option<String>,
}

/// Allocate an inert outgoing connection under the calling SDK connection.
#[doc = experimental_type_docs!()]
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct RemoteHostCreateRequest {
    /// Optional stable application client identity for the AHP handshake.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub client_id: Option<String>,
    /// Optional file logger owned by this SDK connection, with its filter and flush boundary.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub diagnostic_log_id: Option<String>,
    /// Application-generated UUID, also usable to dispose a canceled creation.
    pub host_id: String,
    /// The single endpoint this connection may contact.
    pub transport: RemoteHostTransport,
}

experimental_wire! { empty_record;
    /// Completion of an outgoing connection operation with no result.
    pub struct RemoteHostEmptyResult {}

    /// Persist a steerability change as a `session.remote_steerable_changed` event. Used by the host (CLI / SDK consumer) when it has just finished enabling or disabling steering on a remote exporter that the runtime does not directly own.
    pub struct RemoteNotifySteerableChangedResult {}

    /// Completion of an outgoing connection operation with no result.
    pub struct RemoteHostsDisposeResult {}

    /// Completion of an outgoing connection operation with no result.
    pub struct RemoteHostsDeleteSessionResult {}

    /// Completion of an outgoing connection operation with no result.
    pub struct RemoteHostsSubscribeSessionResult {}

    /// Completion of an outgoing connection operation with no result.
    pub struct RemoteHostsUnsubscribeSessionResult {}
}

/// A started login flow: its opaque id and first step.
#[doc = experimental_type_docs!()]
#[derive(Debug, Clone, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct AccountWebReauthorizeBeginResult {
    /// Opaque flow id used to advance or cancel this login.
    pub flow_id: String,
    /// The first step of the flow.
    pub step: AuthLoginStep,
}

/// The selected account, or null when none is active.
#[doc = experimental_type_docs!()]
pub type AccountGetActiveResult = Option<Account>;

/// Known shared accounts, one entry per canonical account identifier.
#[doc = experimental_type_docs!()]
pub type AccountList = Vec<Account>;

/// Authentication providers offered for interactive login.
#[doc = experimental_type_docs!()]
pub type AuthProvidersList = Vec<AuthProviderDescriptor>;

/// Validation errors from the most recent authentication attempt.
#[doc = experimental_type_docs!()]
pub type AuthValidationErrors = Vec<AuthValidationError>;

/// Client-owned, case-sensitive string metadata persisted with a local session. Clients should namespace keys by owner. Keys must be non-empty and at most 256 UTF-8 bytes; keys under `copilot/` and `github/` are reserved. Values may contain at most 16 KiB of UTF-8 data. A bag may contain at most 128 entries and its serialized sidecar may contain at most 64 KiB. The runtime stores but never interprets these values.
#[doc = experimental_type_docs!()]
pub type ClientMetadata = HashMap<String, String>;

/// List of all authenticated users
#[doc = experimental_type_docs!()]
pub type AccountGetAllUsersResult = Vec<AccountAllUsers>;

/// Known shared accounts, one entry per canonical account identifier.
#[doc = experimental_type_docs!()]
pub type AccountListResult = Vec<Account>;

/// Authentication providers offered for interactive login.
#[doc = experimental_type_docs!()]
pub type AccountAuthProviderListResult = Vec<AuthProviderDescriptor>;

/// Whether an active Copilot-managed identity was signed out.
#[doc = experimental_type_docs!()]
pub type AccountLogoutCurrentResult = bool;

/// The authenticated account's GitHub API URL, or null when no usable credential exists.
#[doc = experimental_type_docs!()]
pub type AccountGetGitHubApiUrlIfAuthenticatedResult = Option<String>;

constant_enum! {
    /// Account provider to authenticate.
    pub enum AccountAuthenticateBeginRequestGitHubKind { GitHub => "gitHub" },
    pub enum AccountAuthenticateBeginRequestGitHubEnterpriseCloudKind { GitHubEnterpriseCloud => "gitHubEnterpriseCloud" },
    pub enum AccountAuthenticateBeginRequestEntraKind { Entra => "entra" },
    pub enum AccountAuthenticateBeginRequestEntraEmuKind { EntraEmu => "entraEmu" },
    pub enum AccountAuthenticateBeginRequestMicrosoft365CopilotKind { Microsoft365Copilot => "microsoft365Copilot" }

    /// Authentication step variant discriminator.
    pub enum AccountAuthenticateStepOpenUrlKind { OpenUrl => "open-url" },
    pub enum AccountAuthenticateStepDeviceCodeKind { DeviceCode => "device-code" },
    pub enum AccountAuthenticateStepPlaintextConsentRequiredKind { PlaintextConsentRequired => "plaintext-consent-required" },
    pub enum AccountAuthenticateStepCompletedKind { Completed => "completed" },
    pub enum AccountAuthenticateStepFailedKind { Failed => "failed" }

    /// Login flow step variant discriminator.
    pub enum AuthLoginStepOpenUrlKind { OpenUrl => "open-url" },
    pub enum AuthLoginStepInputRequiredKind { InputRequired => "input-required" },
    pub enum AuthLoginStepAwaitingKind { Awaiting => "awaiting" },
    pub enum AuthLoginStepNeedsInteractionKind { NeedsInteraction => "needs-interaction" },
    pub enum AuthLoginStepCompletedKind { Completed => "completed" },
    pub enum AuthLoginStepErrorKind { Error => "error" },
    pub enum AuthLoginStepDeviceCodeKind { DeviceCode => "device-code" }

    /// Diagnostic source identifying the typed details payload.
    pub enum DiagnosticEntrySource { Mcp => "mcp" },
    pub enum DiagnosticsReadResultEntriesItemSource { Mcp => "mcp" }

    pub enum GitHubFetchResultResponseKind { Response => "response" },
    pub enum GitHubFetchResultCircuitBreakerKind { CircuitBreaker => "circuit-breaker" },
    pub enum GitHubFetchResultProxyResponseKind { ProxyResponse => "proxy-response" },
    pub enum GitHubFetchResultFailedKind { Failed => "failed" }

    /// GitHub credential response variant discriminator.
    pub enum GitHubTokenAcquireResultTokenKind { Token => "token" },
    pub enum GitHubTokenAcquireResultCancelledKind { Cancelled => "cancelled" }

    /// Remote control state tag: active.
    pub enum RemoteControlStatusActiveState { Active => "active" }

    /// Remote control state tag: connecting.
    pub enum RemoteControlStatusConnectingState { Connecting => "connecting" }

    /// Remote control state tag: setup failed.
    pub enum RemoteControlStatusErrorState { Error => "error" }

    /// Remote control state tag: not connected.
    pub enum RemoteControlStatusOffState { Off => "off" }

    /// Native operation executed by the owning remote connection.
    pub enum RemoteHostCommandSelectSessionType { SelectSession => "selectSession" },
    pub enum RemoteHostCommandClientIdType { ClientId => "clientId" },
    pub enum RemoteHostCommandPrepareAttachmentsType { PrepareAttachments => "prepareAttachments" },
    pub enum RemoteHostCommandStartTurnType { StartTurn => "startTurn" },
    pub enum RemoteHostCommandCancelTurnType { CancelTurn => "cancelTurn" },
    pub enum RemoteHostCommandConfirmToolCallType { ConfirmToolCall => "confirmToolCall" },
    pub enum RemoteHostCommandConfirmToolResultType { ConfirmToolResult => "confirmToolResult" },
    pub enum RemoteHostCommandCompleteToolCallType { CompleteToolCall => "completeToolCall" },
    pub enum RemoteHostCommandSetModeType { SetMode => "setMode" },
    pub enum RemoteHostCommandSetAllowedModelsType { SetAllowedModels => "setAllowedModels" },
    pub enum RemoteHostCommandGetSessionModelsType { GetSessionModels => "getSessionModels" },
    pub enum RemoteHostCommandSetApprovalModeType { SetApprovalMode => "setApprovalMode" },
    pub enum RemoteHostCommandSetSessionApproveAllType { SetSessionApproveAll => "setSessionApproveAll" },
    pub enum RemoteHostCommandCompleteExitPlanInputType { CompleteExitPlanInput => "completeExitPlanInput" },
    pub enum RemoteHostCommandCompleteUserInputType { CompleteUserInput => "completeUserInput" },
    pub enum RemoteHostCommandSetModelType { SetModel => "setModel" },
    pub enum RemoteHostCommandSetDraftTextType { SetDraftText => "setDraftText" },
    pub enum RemoteHostCommandPublishViewStateType { PublishViewState => "publishViewState" },
    pub enum RemoteHostCommandSelectAgentType { SelectAgent => "selectAgent" },
    pub enum RemoteHostCommandSetPendingMessageType { SetPendingMessage => "setPendingMessage" },
    pub enum RemoteHostCommandRemovePendingMessageType { RemovePendingMessage => "removePendingMessage" },
    pub enum RemoteHostCommandSessionDiffType { SessionDiff => "sessionDiff" },
    pub enum RemoteHostCommandAnnounceActiveClientType { AnnounceActiveClient => "announceActiveClient" },
    pub enum RemoteHostCommandRemoveActiveClientType { RemoveActiveClient => "removeActiveClient" },
    pub enum RemoteHostCommandSetTitleType { SetTitle => "setTitle" },
    pub enum RemoteHostCommandGetAutopilotObjectiveStateType { GetAutopilotObjectiveState => "getAutopilotObjectiveState" },
    pub enum RemoteHostCommandDisableSandboxForSessionType { DisableSandboxForSession => "disableSandboxForSession" },
    pub enum RemoteHostCommandGetPlanType { GetPlan => "getPlan" },
    pub enum RemoteHostCommandListCheckpointsType { ListCheckpoints => "listCheckpoints" },
    pub enum RemoteHostCommandReadCheckpointType { ReadCheckpoint => "readCheckpoint" },
    pub enum RemoteHostCommandListWorkspaceFilesType { ListWorkspaceFiles => "listWorkspaceFiles" },
    pub enum RemoteHostCommandCompletionsType { Completions => "completions" },
    pub enum RemoteHostCommandBindUserRequestedShellType { BindUserRequestedShell => "bindUserRequestedShell" },
    pub enum RemoteHostCommandAuthorizeMcpResourceType { AuthorizeMcpResource => "authorizeMcpResource" }

    /// Outgoing AHP transport selected by the application.
    pub enum RemoteHostTransportDirectKind { Direct => "direct" },
    pub enum RemoteHostTransportMissionControlKind { MissionControl => "missionControl" }
}

experimental_wire! { closed_enum;
    /// How to authorize a GitHub account; defaults to web.
    pub enum AuthenticateMethod {
        /// Browser authorization with a loopback callback.
        Web => "web",
        /// Authorize a code at the GitHub device verification URL.
        DeviceCode => "device-code",
    }

    /// When Microsoft authentication can interact with the user; defaults to silentThenInteractive.
    pub enum AuthenticateInteraction {
        /// Do not prompt the user.
        SilentOnly => "silentOnly",
        /// Use a cached credential if possible, otherwise prompt.
        SilentThenInteractive => "silentThenInteractive",
        /// Prompt even if the credential is available silently.
        ForceInteractive => "forceInteractive",
    }

    /// The terminal authentication failure reason.
    pub enum AccountAuthenticateFailure {
        /// The provider needs user interaction.
        InteractionRequired => "interaction-required",
        /// The user or calling connection cancelled authentication.
        Cancelled => "cancelled",
        /// The user declined plaintext credential storage.
        StorageDeclined => "storage-declined",
        /// Tenant policy denies this provider.
        TenantDenied => "tenant-denied",
        /// GitHub could not verify the account due to a temporary failure.
        GitHubVerificationUnavailable => "github-verification-unavailable",
        /// The requested account or provider is unavailable.
        Unavailable => "unavailable",
        /// Authentication failed for another reason.
        Other => "other",
    }

    /// Disposition of a login attempt, including pending user decisions.
    pub enum AuthLoginResultStatus {
        /// The credential was persisted and the selected account is signed in.
        Completed => "completed",
        /// Persistence needs explicit consent to store the token in plaintext.
        NeedsPlaintextConsent => "needs-plaintext-consent",
        /// Credentials are saved; select an account using a returned accountId as advance input to complete sign-in.
        NeedsAccountSelection => "needs-account-selection",
        /// The user declined plaintext persistence.
        Declined => "declined",
    }

    /// A provider a consumer may interactively sign in with.
    pub enum LoginProviderKind {
        /// OAuth github.com sign-in, in the browser (web loopback + PKCE) or by device code — see the login method.
        GitHub => "gitHub",
        /// A GitHub Enterprise Cloud account on a non-github.com host, e.g. *.ghe.com; the host is supplied interactively through the input-required step.
        GitHubEnterpriseCloud => "gitHubEnterpriseCloud",
        /// Microsoft Entra sign-in that derives service accounts from a base identity.
        Entra => "entra",
    }

    /// Why the runtime requests client-task cancellation.
    pub enum ClientTaskCancelReason {
        /// A caller requested task cancellation.
        CancelRequested => "cancel_requested",
        /// The session is shutting down.
        SessionShutdown => "session_shutdown",
    }

    /// A supported diagnostic source.
    pub enum DiagnosticSource {
        Mcp => "mcp",
    }

    /// Operation applied by the runtime logger, including its filtering and category formatting.
    pub enum FileLogOperation {
        /// Writes an unconditional LOG record.
        Log => "log",
        /// Writes a DEBUG record at debug severity.
        Debug => "debug",
        /// Writes an INFO record at informational severity or the supplied group level.
        Info => "info",
        /// Writes a NOTICE record at warning severity.
        Notice => "notice",
        /// Writes a WARNING record at warning severity.
        Warning => "warning",
        /// Writes an ERROR record at error severity.
        Error => "error",
        /// Writes a START-GROUP record at informational severity or the supplied group level.
        StartGroup => "startGroup",
        /// Writes an END-GROUP record at informational severity or the supplied group level.
        EndGroup => "endGroup",
    }

    /// The change made to a checkout file.
    pub enum GitDiffChangeType {
        /// A new file.
        Added => "added",
        /// An edited file.
        Modified => "modified",
        /// A removed file.
        Deleted => "deleted",
        /// A moved file.
        Renamed => "renamed",
    }

    /// Per-session remote mode. "off" disables remote, "export" exports session events to GitHub without enabling remote steering, "on" enables both export and remote steering.
    pub enum RemoteSessionMode {
        /// Disable remote session export and steering.
        Off => "off",
        /// Export session events to GitHub without enabling remote steering.
        Export => "export",
        /// Enable both remote session export and remote steering.
        On => "on",
    }

    /// AHP message queue selection.
    pub enum RemoteHostPendingMessageKind {
        /// Steer the active turn.
        Steering => "steering",
        /// Dispatch after the active turn settles.
        Queued => "queued",
    }
}

experimental_wire! { untagged_enum;
    /// Provider and optional identity for a connection-owned authentication flow.
    pub enum AccountAuthenticateBeginRequest {
        GitHub(AccountAuthenticateBeginRequestGitHub),
        GitHubEnterpriseCloud(AccountAuthenticateBeginRequestGitHubEnterpriseCloud),
        Entra(AccountAuthenticateBeginRequestEntra),
        EntraEmu(AccountAuthenticateBeginRequestEntraEmu),
        Microsoft365Copilot(AccountAuthenticateBeginRequestMicrosoft365Copilot),
    }

    /// The next action or terminal result of a connection-owned authentication flow.
    pub enum AccountAuthenticateStep {
        OpenUrl(AccountAuthenticateStepOpenUrl),
        DeviceCode(AccountAuthenticateStepDeviceCode),
        PlaintextConsentRequired(AccountAuthenticateStepPlaintextConsentRequired),
        Completed(AccountAuthenticateStepCompleted),
        Failed(AccountAuthenticateStepFailed),
    }

    /// One step in an interactive login flow. The consumer acts on the step and calls advance to proceed. Browser-open is encoded as two distinct steps by design: `open-url` is CONSUMER-driven (the provider surfaces the authorize URL and the consumer opens it — github.com/GHEC web), while `needs-interaction` is PROVIDER-driven (the provider opens the browser or broker UI itself and does not surface a URL — Entra). A device-code flow surfaces its one-time code as `device-code`; the consumer shows the code, may open the verification URI, and calls advance, which resolves once the user has authorized the device.
    pub enum AuthLoginStep {
        OpenUrl(AuthLoginStepOpenUrl),
        InputRequired(AuthLoginStepInputRequired),
        Awaiting(AuthLoginStepAwaiting),
        NeedsInteraction(AuthLoginStepNeedsInteraction),
        Completed(AuthLoginStepCompleted),
        Error(AuthLoginStepError),
        DeviceCode(AuthLoginStepDeviceCode),
    }

    /// SDK host response to a GitHub credential request.
    pub enum GitHubTokenAcquireResult {
        Token(GitHubTokenAcquireResultToken),
        Cancelled(GitHubTokenAcquireResultCancelled),
    }

    /// A native relay operation, not an arbitrary remote JSON-RPC method.
    pub enum RemoteHostCommand {
        SelectSession(RemoteHostCommandSelectSession),
        ClientId(RemoteHostCommandClientId),
        PrepareAttachments(RemoteHostCommandPrepareAttachments),
        StartTurn(RemoteHostCommandStartTurn),
        CancelTurn(RemoteHostCommandCancelTurn),
        ConfirmToolCall(RemoteHostCommandConfirmToolCall),
        ConfirmToolResult(RemoteHostCommandConfirmToolResult),
        CompleteToolCall(RemoteHostCommandCompleteToolCall),
        SetMode(RemoteHostCommandSetMode),
        SetAllowedModels(RemoteHostCommandSetAllowedModels),
        GetSessionModels(RemoteHostCommandGetSessionModels),
        SetApprovalMode(RemoteHostCommandSetApprovalMode),
        SetSessionApproveAll(RemoteHostCommandSetSessionApproveAll),
        CompleteExitPlanInput(RemoteHostCommandCompleteExitPlanInput),
        CompleteUserInput(RemoteHostCommandCompleteUserInput),
        SetModel(RemoteHostCommandSetModel),
        SetDraftText(RemoteHostCommandSetDraftText),
        PublishViewState(RemoteHostCommandPublishViewState),
        SelectAgent(RemoteHostCommandSelectAgent),
        SetPendingMessage(RemoteHostCommandSetPendingMessage),
        RemovePendingMessage(RemoteHostCommandRemovePendingMessage),
        SessionDiff(RemoteHostCommandSessionDiff),
        AnnounceActiveClient(RemoteHostCommandAnnounceActiveClient),
        RemoveActiveClient(RemoteHostCommandRemoveActiveClient),
        SetTitle(RemoteHostCommandSetTitle),
        GetAutopilotObjectiveState(RemoteHostCommandGetAutopilotObjectiveState),
        DisableSandboxForSession(RemoteHostCommandDisableSandboxForSession),
        GetPlan(RemoteHostCommandGetPlan),
        ListCheckpoints(RemoteHostCommandListCheckpoints),
        ReadCheckpoint(RemoteHostCommandReadCheckpoint),
        ListWorkspaceFiles(RemoteHostCommandListWorkspaceFiles),
        Completions(RemoteHostCommandCompletions),
        BindUserRequestedShell(RemoteHostCommandBindUserRequestedShell),
        AuthorizeMcpResource(RemoteHostCommandAuthorizeMcpResource),
    }

    /// Exactly one outgoing AHP transport.
    pub enum RemoteHostTransport {
        Direct(RemoteHostTransportDirect),
        MissionControl(RemoteHostTransportMissionControl),
    }
}

closed_enum! {
    /// Why the runtime is requesting a GitHub credential.
    pub enum GitHubTokenAcquireReason {
        /// The runtime is acquiring the registration's first credential.
        Initial => "initial",
        /// The runtime is replacing a credential that is approaching expiry.
        Refresh => "refresh",
    }
}

experimental_wire! { shared_wire_struct;
    /// An opaque authentication identifier owned by the SDK connection.
    pub struct AccountAuthenticateFlow,
    pub struct AccountAuthenticateBeginResult {
        /// Identifier returned by account.authenticate.begin.
        "flowId" => pub flow_id: String,
    }

    /// Relay endpoints from the original account owner and its captured credential environment.
    pub struct AccountRelayBootstrapConfig,
    pub struct AccountGetRelayBootstrapConfigResult {
        /// Mission Control endpoint, including a configured endpoint override.
        "missionControlUrl" => pub mission_control_url: String,
        /// GitHub host of the active account.
        "relayHost" => pub relay_host: String,
        /// Whether an interactive flow can upgrade the active credential.
        "tokenUpgradeable" => pub token_upgradeable: bool,
    }

    /// The answer to a repository predicate.
    pub struct GitBooleanResult,
    pub struct GitBranchExistsResult,
    pub struct GitWorktreeNameAvailableResult,
    pub struct GitIsValidBranchNameResult {
        /// Whether the predicate holds.
        "value" => pub value: bool,
    }

    /// A new worktree and the base ref actually used.
    pub struct GitCreatedWorktree,
    pub struct GitCreateWorktreeFromBaseResult {
        /// Actual base ref, including the HEAD fallback.
        "baseRef" => pub base_ref: String,
        /// Actual branch name, including any collision suffix.
        "branch" => pub branch: String,
        /// Worktree directory.
        "path" => pub path: String,
    }

    /// A completed move or an actionable recovery message.
    pub struct GitMoveWorktreeResult,
    pub struct GitMoveWorktreeChangesResult {
        /// Recovery instructions when the move failed.
        "failureMessage" if is_none => pub failure_message: Option<String>,
        /// Successful move, when present.
        "moved" if is_none => pub moved: Option<GitMovedWorktree>,
    }

    /// A Git value, or null when the requested identity does not exist.
    pub struct GitOptionalStringResult,
    pub struct GitFindRootCheckedResult,
    pub struct GitCurrentBranchResult {
        /// The resolved value. Null represents an absent root or branch identity.
        "value" if is_none => pub value: Option<String>,
    }

    /// A created or reused worktree.
    pub struct GitPreparedWorktree,
    pub struct GitCreateWorktreeResult,
    pub struct GitCreatePullRequestWorktreeResult,
    pub struct GitCreateIssueWorktreeResult {
        /// Actual branch name.
        "branch" => pub branch: String,
        /// Worktree directory.
        "path" => pub path: String,
        /// Whether an existing worktree was reused.
        "reused" => pub reused: bool,
    }

    /// Known forge hosts reachable through repository remotes.
    pub struct GitRemoteHostDetection,
    pub struct GitDetectRemoteHostsResult {
        /// The Azure DevOps URL, when present.
        "azureDevOpsUrl" if is_none => pub azure_dev_ops_url: Option<String>,
        /// Whether a remote points to Azure DevOps.
        "hasAzureDevOps" => pub has_azure_dev_ops: bool,
        /// Whether a remote points to GitHub.
        "hasGitHub" => pub has_git_hub: bool,
    }

    /// Repository identity, or null when no supported forge is configured.
    pub struct GitRepoIdentifierResult,
    pub struct GitRepositoryIdentifierResult {
        /// The detected repository.
        "repository" if is_none => pub repository: Option<GitRepoIdentifierInfo>,
    }

    /// Repository discovery, including the explicit not-found result.
    pub struct GitRootResult,
    pub struct GitFindRootResult {
        /// Whether the directory belongs to a repository.
        "found" => pub found: bool,
        /// Root path, or the resolver's empty path when no repository exists.
        "gitRoot" => pub git_root: String,
    }

    /// A textual result of a Git operation.
    pub struct GitStringResult,
    pub struct GitBranchNameResult,
    pub struct GitRemoteUrlResult,
    pub struct GitReadHeadFileResult,
    pub struct GitDefaultBranchResult,
    pub struct GitWorktreeChangeSummaryResult {
        /// The operation's text.
        "value" => pub value: String,
    }

    /// Tracked and untracked changes in a checkout.
    pub struct GitWorkingTreeStatus,
    pub struct GitWorkingTreeStatusResult {
        /// Whether the index has staged changes.
        "hasStagedChanges" => pub has_staged_changes: bool,
        /// Whether tracked files have unstaged changes.
        "hasUnstagedChanges" => pub has_unstaged_changes: bool,
        /// Whether untracked files exist.
        "hasUntrackedFiles" => pub has_untracked_files: bool,
    }

    /// Independent authentication outcomes; one failure does not hide other outcomes.
    pub struct RemoteHostAuthenticateResourcesResult,
    pub struct RemoteHostsAuthenticateResourcesResult {
        /// One outcome for every resource answered.
        "resources" => pub resources: Vec<RemoteHostResourceAuthentication>,
    }

    /// Result of a closed native relay operation.
    pub struct RemoteHostCommandResult,
    pub struct RemoteHostsCommandResult {
        /// Native operation result; null indicates an absent optional host feature.
        "value" => pub value: serde_json::Value,
    }

    /// An allocated, inert outgoing connection.
    pub struct RemoteHostCreateResult,
    pub struct RemoteHostsCreateResult {
        /// Initial effective client identity.
        "clientId" => pub client_id: String,
        /// Application-selected connection UUID.
        "hostId" => pub host_id: String,
        /// Correlation identifier for existing host event consumers.
        "relayId" => pub relay_id: i64,
        /// Canonical initial engine state.
        "state" => pub state: serde_json::Value,
    }

    /// The created session and the refresh already performed by its owning engine.
    pub struct RemoteHostCreateSessionResult,
    pub struct RemoteHostsCreateSessionResult {
        /// Effective client identity after the connection's negotiation.
        "clientId" => pub client_id: String,
        /// Canonical engine state after creation.
        "state" => pub state: serde_json::Value,
        /// Newly created AHP session URI.
        "uri" => pub uri: String,
    }

    /// An outgoing connection's canonical engine snapshot.
    pub struct RemoteHostStateResult,
    pub struct RemoteHostsConnectResult,
    pub struct RemoteHostsReconnectResult,
    pub struct RemoteHostsGetStateResult,
    pub struct RemoteHostsListSessionsResult {
        /// Effective client identity assigned by the same relay engine.
        "clientId" => pub client_id: String,
        /// The runtime engine's revisioned AHP state, not another session model.
        "state" => pub state: serde_json::Value,
    }
}
