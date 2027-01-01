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
    /// Evaluation inputs for the bound session's feature service, not authentication claims.
    pub struct FeatureFlagServiceConfigureParams {
        /// Explicit assignment replacement or clear; omission retains current assignments.
        "assignments" if is_none => pub assignments: Option<FeatureFlagAssignmentsUpdate>,
        /// The retained user-settings snapshot.
        "config" if is_none => pub config: Option<serde_json::Value>,
        /// Host environment snapshot; omit to use the live process environment.
        "environment" if is_none => pub environment: Option<HashMap<String, String>>,
        /// Explicit experiment overrides, after delivered assignments.
        "expFlagOverrides" if is_none => pub exp_flag_overrides: Option<HashMap<String, serde_json::Value>>,
        /// Installation first-launch time in Unix milliseconds, when known.
        "firstLaunchAtMillis" if is_none => pub first_launch_at_millis: Option<f64>,
        /// Explicit static overrides, after environment and user settings.
        "flagOverrides" if is_none => pub flag_overrides: Option<HashMap<String, bool>>,
        /// Constructor scalar seed; omission retains the existing constructor snapshot.
        "initialSessionFlags" if is_none => pub initial_session_flags: Option<HashMap<String, bool>>,
        /// Whether experimental features are enabled.
        "isExperimental" => pub is_experimental: bool,
        /// Static staff availability; this does not establish staff authentication.
        "isStaff" => pub is_staff: bool,
        /// GitHub staff population, when the host recorded split populations.
        "isStaffGithub" if is_none => pub is_staff_github: Option<bool>,
        /// Microsoft staff population, when the host recorded split populations.
        "isStaffMicrosoft" if is_none => pub is_staff_microsoft: Option<bool>,
        /// Static team availability; this does not select the authenticated account.
        "isTeam" => pub is_team: bool,
        /// Install the existing online assignment source unless assignments are explicit.
        "online" => pub online: bool,
        /// Whether online segmentation withholds audience populations.
        "streamerMode" => pub streamer_mode: bool,
    }

    /// Optional evaluations and readiness barriers for one feature snapshot.
    pub struct FeatureFlagServiceReadParams {
        /// Wait for a different revision or service disposal using the existing change notification.
        "afterRevision" if is_none => pub after_revision: Option<i64>,
        /// Return only the redacted UI projection, without assignment data or requested evaluations.
        "displayOnly" if is_none => pub display_only: Option<bool>,
        /// Feature names evaluated with their canonical experiment mappings.
        "flags" if is_none => pub flags: Option<Vec<String>>,
        /// Explicit experiment/static queries, in result order.
        "overrides" if is_none => pub overrides: Option<Vec<FeatureFlagExpOverrideQuery>>,
        /// Original display generation; a replaced service returns an unavailable projection.
        "serviceId" if is_none => pub service_id: Option<String>,
        /// Wait for the current assignment. Omission does not wait.
        "waitForExpResponse" if is_none => pub wait_for_exp_response: Option<bool>,
    }

    /// Changes apply in field order: config, preference, assignments, secondary context.
    pub struct FeatureFlagServiceUpdateParams {
        /// Replace or clear delivered assignments.
        "assignments" if is_none => pub assignments: Option<FeatureFlagAssignmentsUpdate>,
        /// Patch the retained configuration.
        "configPatch" if is_none => pub config_patch: Option<FeatureFlagConfigPatch>,
        /// Apply or remove one preference.
        "enabledOverride" if is_none => pub enabled_override: Option<FeatureFlagEnabledOverride>,
        /// Retain a nonempty secondary context using the original whitespace rules.
        "secondaryAssignmentContext" if is_none => pub secondary_assignment_context: Option<String>,
    }

    /// Organization support information for end users.
    pub struct ManagedCommunicationSupport {
        /// Absolute http or https URL of an organization-maintained help page, for example one that names who administers Copilot. Clients may link to it wherever they would otherwise tell users to contact their administrator. Open it only in an external browser.
        "url" if is_none => pub url: Option<String>,
    }

    /// Organization-specific information that clients surface to end users. Informational only; the runtime does not enforce it.
    pub struct ManagedCommunicationSettings {
        /// Where end users find help for this organization's Copilot deployment.
        "support" if is_none => pub support: Option<ManagedCommunicationSupport>,
    }

    pub struct ManagedPermissionOperation {
        /// Operation to evaluate. Currently only url is supported.
        "kind" => pub kind: ManagedPermissionOperationKind,
        /// Absolute HTTP(S) URL with a host. Invalid URLs reject the entire evaluation batch.
        "url" => pub url: String,
    }

    pub struct ManagedPermissionEvaluation {
        /// Original input operation associated with this verdict.
        "operation" => pub operation: ManagedPermissionOperation,
        /// Managed-policy decision only; never bypasses user permissions or other security controls.
        "verdict" => pub verdict: ManagedPermissionVerdict,
    }

    /// Managed policy context and ordered operations for pure, sessionless evaluation.
    pub struct ManagedPermissionsEvaluateRequest {
        /// Trusted, reusable managed permission policy snapshot; no policy is discovered during evaluation.
        "context" => pub context: ManagedPermissionsContext,
        /// Operations to evaluate, preserving input order and duplicates. An empty batch is valid.
        "operations" => pub operations: Vec<ManagedPermissionOperation>,
    }

    /// Lock state and provenance of one managed setting.
    pub struct ManagedSettingMeta {
        /// Whether users and repositories may choose a different value. `false` means policy locks the value.
        "overridable" => pub overridable: bool,
        /// Original managed value when the runtime adjusted it to a supported effective value. Omitted when no adjustment was needed.
        "requested" if is_none => pub requested: Option<String>,
        /// Channel that supplied this scalar value, matching a `layers[].source`: `device`, `server`, or `policyHelper`. These scalar defaults select one winning channel, not a mixed source. Treat unknown values as additional channels; more may be added.
        "source" => pub source: String,
    }

    /// One candidate channel; absent settings represents a channel that delivered no document.
    pub struct ManagedSettingsComposeLayer {
        /// Candidate managed-settings document. Omit when the channel delivered none, as in resolve output.
        "settings" if is_none => pub settings: Option<serde_json::Value>,
        /// The channel whose candidate document is being supplied.
        "source" => pub source: ManagedSettingsChannel,
    }

    /// Candidate managed-settings documents to merge without applying them.
    pub struct ManagedSettingsComposeRequest {
        /// One entry per channel. `source` must be `device`, `server`, or `policyHelper`, each at most once (checked at runtime); order does not matter, because channel precedence is fixed. To preview documents from resolve output, map recognized source strings to ManagedSettingsChannel and copy their settings; generated resolve and compose layer types are distinct. Omitted settings means this channel delivered no document. Supplied documents must be valid within the preview limits; warnings are returned in diagnostics. Compose does not reproduce source-failure state or retained enforcement floors from resolve.
        "layers" => pub layers: Vec<ManagedSettingsComposeLayer>,
    }

    /// One validation finding for a managed-settings document.
    pub struct ManagedSettingsDiagnostic {
        /// Human-readable description of the finding.
        "message" => pub message: String,
        /// Dot-separated path of the offending setting, such as `autoTier.overridable`. Empty for the document as a whole.
        "path" => pub path: String,
        /// Whether the finding rejects the document.
        "severity" => pub severity: ManagedSettingsDiagnosticSeverity,
    }

    /// One managed-settings channel and the document it delivered.
    pub struct ManagedSettingsLayer {
        /// Validated managed-settings document this channel delivered. Absent when the channel delivered none.
        "settings" if is_none => pub settings: Option<serde_json::Value>,
        /// Channel identifier: `device` (MDM, plist, registry, or managed file), `server` (account or organization policy), or `policyHelper` (session-local helper output, supported by compose). Treat unknown output values as additional channels; more may be added.
        "source" => pub source: String,
    }

    /// Per-key lock state and provenance for `ManagedSettingsValues`, with the same field names. Producers emit each typed key in values and meta together; both outer objects are omitted when no typed key is set.
    pub struct ManagedSettingsMeta {
        /// Lock state and provenance of `values.autoTier`.
        "autoTier" if is_none => pub auto_tier: Option<ManagedSettingMeta>,
        /// Provenance of `values.communication`. Always reported as not overridable: users cannot replace the organization's information.
        "communication" if is_none => pub communication: Option<ManagedSettingMeta>,
        /// Lock state and provenance of `values.contextTier`.
        "contextTier" if is_none => pub context_tier: Option<ManagedSettingMeta>,
        /// Lock state and provenance of `values.effortLevel`.
        "effortLevel" if is_none => pub effort_level: Option<ManagedSettingMeta>,
        /// Lock state and provenance of values.fusionTier, including a legacy alias's original source. An unmanaged value imposes no tier lock.
        "fusionTier" if is_none => pub fusion_tier: Option<ManagedSettingMeta>,
        /// Lock state and provenance of `values.model`.
        "model" if is_none => pub model: Option<ManagedSettingMeta>,
        /// Lock state and provenance of `values.modelDefaultMode`, not of the session model.
        "modelDefaultMode" if is_none => pub model_default_mode: Option<ManagedSettingMeta>,
    }

    /// Typed effective values of managed settings. Each field mirrors the managed-settings schema key of the same name; more keys are added as they are typed.
    pub struct ManagedSettingsValues {
        /// Managed Auto routing preference, used when the selected model is `auto`.
        "autoTier" if is_none => pub auto_tier: Option<AutoTier>,
        /// Organization-specific information for clients to surface to end users. Present when policy sets `communication.support.url`.
        "communication" if is_none => pub communication: Option<ManagedCommunicationSettings>,
        /// Managed context-tier default for the managed concrete model.
        "contextTier" if is_none => pub context_tier: Option<ContextTier>,
        /// Managed reasoning-effort default for the managed concrete model. The runtime clamps it to an entitled effort when model availability is known.
        "effortLevel" if is_none => pub effort_level: Option<String>,
        /// Managed Fusion preference. Takes precedence over autoTier even when unmanaged, which means no managed tier and forbids legacy fallback. Legacy Auto values are mapped only when no managed source supplies fusionTier.
        "fusionTier" if is_none => pub fusion_tier: Option<ManagedFusionTier>,
        /// Managed default model identifier. When model availability was resolved, aliases and family names are projected to a concrete available model ID; otherwise the configured value is returned.
        "model" if is_none => pub model: Option<String>,
        /// Precedence of the managed startup model. Absent when policy does not set a mode.
        "modelDefaultMode" if is_none => pub model_default_mode: Option<ManagedModelDefaultMode>,
    }

    /// The effective managed settings the runtime would enforce for the given documents, in the same shape `managedSettings.resolve` returns.
    pub struct ManagedSettingsComposeResult {
        /// Warnings about ignored content, with paths prefixed by the channel name.
        "diagnostics" => pub diagnostics: Vec<ManagedSettingsDiagnostic>,
        /// Only the supplied channels, strongest first, with canonical documents. Empty canonical documents are represented as absent settings, as in live resolution.
        "layers" => pub layers: Vec<ManagedSettingsLayer>,
        /// Per-key lock state and provenance for `values`.
        "meta" if is_none => pub meta: Option<ManagedSettingsMeta>,
        /// Effective managed settings, in the same shape as `session.managedSettings.get`.
        "resolved" => pub resolved: ManagedSettingsResolvedData,
        /// Typed effective values, as in `managedSettings.resolve`.
        "values" if is_none => pub values: Option<ManagedSettingsValues>,
    }

    /// Validated device-managed settings discovered before a session exists.
    pub struct ManagedSettingsReadResult {
        /// Discovery or validation error text when managed settings could not be read safely.
        "errorMessage" if is_none => pub error_message: Option<String>,
        /// Validated, canonical managed-settings JSON. Omitted when no managed settings were discovered or when discovered settings failed validation.
        "settingsJson" if is_none => pub settings_json: Option<serde_json::Value>,
    }

    /// Optional opaque account selection or GitHub token whose managed settings are resolved.
    pub struct ManagedSettingsResolveRequest {
        /// Embedding client identity for server policy requests, as in session creation. Omit for the CLI identity.
        "clientName" if is_none => pub client_name: Option<String>,
        /// GitHub token to resolve instead of the current account. The call fails when the token cannot be resolved.
        "gitHubToken" if is_none => pub git_hub_token: Option<String>,
        /// Opaque account identifier returned by `account.getAllUsers`. When omitted, the current account is used, or device policy only when no account is signed in.
        "selectionId" if is_none => pub selection_id: Option<String>,
        /// Working directory used to run an organization policy helper. When omitted, sessionless resolution does not run the helper.
        "workingDirectory" if is_none => pub working_directory: Option<String>,
    }

    /// Effective enterprise managed settings for an account, resolved without a session.
    pub struct ManagedSettingsResolveResult {
        /// Printable opaque identity of the account the settings were resolved for, suitable for comparison and storage, not an account selectionId. Absent when no account was available, in which case only device policy is reported.
        "account" if is_none => pub account: Option<String>,
        /// Warnings about unavailable policy sources or a failed refresh served from cache. A cached response is not proof of a successful live fetch; `resolved.failClosed` separately describes enforcement.
        "diagnostics" => pub diagnostics: Vec<ManagedSettingsDiagnostic>,
        /// Each managed-settings channel consulted, strongest first, with the validated document it delivered before merging. `resolved.settings` is the merged result. More channels may be added over time.
        "layers" => pub layers: Vec<ManagedSettingsLayer>,
        /// Per-key lock state and provenance for the entries in `values`, using the same key names.
        "meta" if is_none => pub meta: Option<ManagedSettingsMeta>,
        /// Reusable source-composed permission policy for managedSettings.permissions.evaluate. Unlike resolved.settings.permissions, this retains every source's allowlist and default-prompt semantics. Refresh through resolve when account/device policy changes. Absent on runtimes that do not support permission evaluation.
        "permissionsContext" if is_none => pub permissions_context: Option<ManagedPermissionsContext>,
        /// Effective managed settings from the device and account (server) channels, in the same shape as `session.managedSettings.get`, excluding session-local injection.
        "resolved" => pub resolved: ManagedSettingsResolvedData,
        /// Typed effective values of managed settings, keyed like the managed-settings schema and already resolved across channels, with the `{ "overridable": ... }` wrapper removed. Present when policy sets at least one typed key. Keys not typed here are available in `resolved.settings`.
        "values" if is_none => pub values: Option<ManagedSettingsValues>,
    }

    /// The authoring JSON schema for managed settings recognized by this runtime.
    pub struct ManagedSettingsSchemaResult {
        /// Version of the runtime that owns this schema.
        "runtimeVersion" => pub runtime_version: String,
        /// JSON schema (draft 2020-12) with descriptive shared `x-composition` annotations, not a complete runtime composition contract. Model, effortLevel, and contextTier remain coupled; use `managedSettings.compose` for the runtime's effective result.
        "schema" => pub schema: serde_json::Value,
    }

    /// A candidate managed-settings document to validate without applying it.
    pub struct ManagedSettingsValidateRequest {
        /// The document to validate: a JSON object, or a string containing the document's JSON text. Preview documents are limited to 1 MiB and 64 levels of nesting, a stricter resource limit than delivered-policy parsing; violations are returned as diagnostics.
        "content" => pub content: serde_json::Value,
        /// Channel the document is meant for (`device`, `server`, or `policyHelper`). Some keys are only honored in some channels; for example, a `policyHelper` registration is ignored in policy-helper output. When omitted, no channel-specific checks run.
        "layer" if is_none => pub layer: Option<String>,
    }

    /// Result of validating a managed-settings document.
    pub struct ManagedSettingsValidateResult {
        /// Errors that reject the document and warnings about content the runtime ignores.
        "diagnostics" => pub diagnostics: Vec<ManagedSettingsDiagnostic>,
        /// Canonical form of the document the runtime would apply, with unrecognized keys removed. Absent when the document is invalid.
        "settings" if is_none => pub settings: Option<serde_json::Value>,
        /// Whether the runtime would accept the document within the preview resource limits. Always equals whether `settings` is present. An invalid document is rejected as a whole.
        "valid" => pub valid: bool,
    }

    /// A single user setting's effective value alongside its default, so consumers can render settings left at their default.
    pub struct UserSettingMetadata {
        /// The centrally-known default for this setting (null when no default is registered).
        "default" => pub default: serde_json::Value,
        /// True when the user has not set an explicit value for this setting (i.e. it is left at its default). Reflects whether the user has overridden the key, not whether the effective value happens to equal the default — a key explicitly set to a value identical to the default still reports false.
        "isDefault" => pub is_default: bool,
        /// The effective value: the user's value if set, otherwise the default.
        "value" => pub value: serde_json::Value,
    }

    /// A single top-level setting subtree to validate and write.
    pub struct UserSettingsApplyTopKeyRequest {
        /// Canonical path of the setting the caller is editing. Currently informational only.
        "canonicalPath" => pub canonical_path: Vec<String>,
        /// Records that the user chose an update channel explicitly, so the one-time staff channel migration stops reapplying. Honored only for the `autoUpdatesChannel` key.
        "completeStaffUpdateChannelMigration" if is_none => pub complete_staff_update_channel_migration: Option<bool>,
        /// True to remove the top-level key instead of writing it.
        "delete" if is_none => pub delete: Option<bool>,
        /// Top-level setting name to write.
        "topKey" => pub top_key: String,
        /// Value to write for the whole top-level key. Omitted when `delete` is true. Explicit null is preserved and validated as null.
        "value" if is_none => pub value: Option<serde_json::Value>,
    }

    /// One problem found while validating a setting value.
    pub struct UserSettingsValidationIssue {
        /// Human-readable description of the problem.
        "message" => pub message: String,
        /// Where in the settings tree the problem sits, as object keys and array indices. The first element is the top-level key; a whole-value problem is reported as that single key.
        "path" => pub path: Vec<serde_json::Value>,
    }

    /// Outcome of validating and writing one top-level setting subtree.
    pub struct UserSettingsApplyTopKeyResult {
        /// Why the write failed, present only when `status` is `write-error`.
        "error" if is_none => pub error: Option<String>,
        /// Problems found, present only when `status` is `validation-error`.
        "issues" if is_none => pub issues: Option<Vec<UserSettingsValidationIssue>>,
        /// `ok` when the value was written, `validation-error` when it was rejected before any write, `write-error` when validation passed but the write failed.
        "status" => pub status: String,
    }

    /// Select the canonical settings document without normalizing its contents.
    pub struct UserSettingsDocumentRequest {
        /// Explicit Copilot configuration directory; omission uses the SDK server's configured home.
        "configDir" if is_none => pub config_dir: Option<String>,
    }

    /// Selects which settings file paths to resolve.
    pub struct UserSettingsGetPathsRequest {
        /// Absolute path of a repository root. Supply it to also resolve that repository's two settings file paths; omit it to resolve only the user path.
        "repoRoot" if is_none => pub repo_root: Option<String>,
    }

    /// On-disk locations of the settings files this runtime reads. A path is reported whether or not the file exists.
    pub struct UserSettingsGetPathsResult {
        /// The repository's local, untracked settings file, or null when no repository root was supplied.
        "repoLocalSettings" if is_none => pub repo_local_settings: Option<String>,
        /// The repository's checked-in settings file, or null when no repository root was supplied.
        "repoSettings" if is_none => pub repo_settings: Option<String>,
        /// The user settings file: `settings.json` under the resolved Copilot home. This is the file `user.settings.get`, `user.settings.loadWithWarning`, and `user.settings.set` read and write.
        "userSettings" => pub user_settings: String,
    }

    /// Per-key metadata for every known user setting in settings.json, including settings left at their default. Excludes repository- and enterprise-managed overrides.
    pub struct UserSettingsGetResult {
        /// Every known user setting keyed by setting name, each with its effective value, default, and whether it is at the default.
        "settings" => pub settings: HashMap<String, UserSettingMetadata>,
    }

    /// Contents of settings.json as stored, for a caller about to rewrite it.
    pub struct UserSettingsLoadForEditResult {
        /// Parsed contents, present only when `status` is `ok`.
        "settings" if is_none => pub settings: Option<serde_json::Value>,
        /// `ok` when the file parsed, `missing` when there is no file yet, `invalid` when the file exists but will not parse.
        "status" => pub status: String,
    }

    /// Selects the repository whose checked-in settings to read.
    pub struct UserSettingsLoadRepoRequest {
        /// Host home directory and hook environment to resolve the repository settings with. Omit it to use the server's home directory and startup environment.
        "context" if is_none => pub context: Option<UserSettingsHostContext>,
        /// Absolute path of the repository root whose settings to read. When this is the user's home directory, the Claude-compatible configuration is skipped, so a home-directory session does not inherit a personal config as if it were repository policy.
        "repoRoot" => pub repo_root: String,
    }

    /// A repository's settings as stored, together with any diagnostic raised while reading them.
    pub struct UserSettingsLoadRepoResult {
        /// The repository's settings document, keyed by setting name, with each value carried verbatim. Null when the repository declares no settings.
        "settings" if is_none => pub settings: Option<HashMap<String, serde_json::Value>>,
        /// Why part of the document was ignored, as a single human-readable string joining every diagnostic with `; `. Null when the document loaded cleanly. The settings that did load are still reported, so a consumer should surface this and continue rather than treat it as a failure.
        "warning" if is_none => pub warning: Option<String>,
    }

    /// Where a repository's hooks would load from once the folder is trusted.
    pub struct UserSettingsRepoHookSources {
        /// Absolute paths of the hook directories that hold at least one hook file: the conventional `.github/hooks` directory first, then each directory inside the repository that the repository settings list in `hookDirectories`. Empty when the repository settings set `disableAllHooks`.
        "directories" => pub directories: Vec<String>,
        /// Whether the repository settings declare hooks inline, in a non-empty `hooks` object. False when the repository settings set `disableAllHooks`.
        "hasInlineHooks" => pub has_inline_hooks: bool,
    }

    /// The user's stored settings, together with any diagnostic raised while reading them.
    pub struct UserSettingsLoadWithWarningResult {
        /// The stored user settings document, keyed by setting name, with each value carried verbatim. Empty when the file could not be read at all.
        "settings" => pub settings: HashMap<String, serde_json::Value>,
        /// Why part of the document was ignored, phrased for display to the user. Null when the document loaded cleanly. The settings that did load are still reported, so a consumer may surface this and continue rather than treat it as a failure.
        "warning" if is_none => pub warning: Option<String>,
    }

    /// The user layer folded over the managed layer.
    pub struct UserSettingsMergeManagedAndUserResult {
        /// The merged settings. An empty object when neither layer was supplied, so an unmanaged host with no user settings governs nothing.
        "settingsJson" => pub settings_json: serde_json::Value,
    }

    /// The repository layer folded into the user layer.
    pub struct UserSettingsMergeRepoValueResult {
        /// The merged settings, with the per-entry managed control maps re-stamped from the runtime's ambient managed policy.
        "settingsJson" => pub settings_json: serde_json::Value,
    }

    /// Settings object whose key names should be canonicalized.
    pub struct UserSettingsNormalizeRequest {
        /// Free-form settings object, possibly using legacy or snake_case key names.
        "settings" => pub settings: serde_json::Value,
    }

    /// Settings object with canonical key names.
    pub struct UserSettingsNormalizeResult {
        /// The same settings with every legacy or snake_case key renamed to its canonical spelling.
        "settings" => pub settings: serde_json::Value,
    }

    /// The settings layer a problem was found in.
    pub struct UserSettingsProblemLocation {
        /// Absolute path of the file backing this layer.
        "filePath" => pub file_path: String,
        /// Which layer this is: `user`, `repo`, or `local`.
        "kind" => pub kind: String,
        /// The caller-supplied display label for the layer.
        "label" => pub label: String,
    }

    /// One setting that will not take effect, and why.
    pub struct UserSettingsProblem {
        /// Coarse grouping for the problem, for a caller that presents problems in sections.
        "category" => pub category: String,
        /// Why the setting will not take effect. Never contains the setting's value, which may be a token or another secret.
        "explanation" => pub explanation: String,
        /// Stable identifier for this problem within the reported set, so a caller can track a selection across refreshes.
        "id" => pub id: String,
        /// What is wrong in machine-readable form, for a caller that wants to branch rather than display.
        "kind" => pub kind: String,
        /// The offending key as written in the file, when the problem is attributable to a single key. Absent when the whole file is at fault.
        "rawKey" if is_none => pub raw_key: Option<String>,
        /// The settings layer the problem was found in.
        "source" => pub source: UserSettingsProblemLocation,
    }

    /// One already-loaded settings layer to diagnose.
    pub struct UserSettingsProblemSource {
        /// The layer's settings exactly as loaded, unnormalized. Empty when the file is missing or failed to parse.
        "config" if is_none => pub config: Option<HashMap<String, serde_json::Value>>,
        /// Absolute path of the file backing this layer.
        "filePath" => pub file_path: String,
        /// True when the file itself failed to parse, so its keys could not be read at all.
        "invalid" if is_none => pub invalid: Option<bool>,
        /// Which layer this is: `user`, `repo`, or `local`.
        "kind" => pub kind: String,
        /// Caller-chosen display label for the layer, echoed back on each problem so a caller can group by layer without re-deriving its own naming.
        "label" => pub label: String,
    }

    /// The settings layers to diagnose.
    pub struct UserSettingsProblemsRequest {
        /// Layers to diagnose, in the precedence order the caller applies them.
        "sources" if is_none => pub sources: Option<Vec<UserSettingsProblemSource>>,
    }

    /// Partial user settings to write to settings.json. Each top-level key is written individually, replacing the existing value; a key whose value is null is removed.
    pub struct UserSettingsSetRequest {
        /// Partial user settings to write, as a free-form object keyed by setting name
        "settings" => pub settings: serde_json::Value,
    }

    /// A single top-level setting subtree to validate.
    pub struct UserSettingsValidateRequest {
        /// True to validate a removal of this key. The current settings file is not read.
        "delete" if is_none => pub delete: Option<bool>,
        /// Top-level setting name to validate.
        "topKey" => pub top_key: String,
        /// Value to validate. Omitted when `delete` is true.
        "value" if is_none => pub value: Option<serde_json::Value>,
    }

    /// Outcome of validating one top-level setting subtree.
    pub struct UserSettingsValidateResult {
        /// Problems found, empty when `ok` is true.
        "issues" if is_none => pub issues: Option<Vec<UserSettingsValidationIssue>>,
        /// True when the subtree is valid.
        "ok" => pub ok: bool,
    }

    /// A whole-file settings replacement guarded by the exact original file text.
    pub struct UserSettingsWriteAllIfUnchangedRequest {
        /// Optional trusted-host context that selects the settings file. Omit it to use the configured host profile.
        "context" if is_none => pub context: Option<UserSettingsHostContext>,
        /// Exact original file text, including whitespace and comments. A missing file compares as "{}\n".
        "expectedFileText" => pub expected_file_text: String,
        /// Settings object that replaces the entire file when the precondition matches.
        "settings" => pub settings: serde_json::Value,
    }

    /// The whole content to store in the user settings file.
    pub struct UserSettingsWriteAllRequest {
        /// The settings object to store. It replaces the file's entire content, so a key absent here is removed.
        "settings" => pub settings: serde_json::Value,
    }

    /// A raw top-level setting edit with explicit read-failure behavior.
    pub struct UserSettingsWriteKeyRequest {
        /// Optional host paths and environment. Omit to use the server's settings home.
        "context" if is_none => pub context: Option<UserSettingsHostContext>,
        /// Remove the key instead of writing it. Defaults to false.
        "delete" if is_none => pub delete: Option<bool>,
        /// The top-level setting to write without canonicalizing legacy siblings.
        "key" => pub key: String,
        /// Refuse to replace an unreadable or invalid file. Defaults to false.
        "refuseOnReadFailure" if is_none => pub refuse_on_read_failure: Option<bool>,
        /// Refuse content no JSONC recovery pass reads as an object. Defaults to false.
        /// Recoverable content can still be repaired when refuseOnReadFailure is false.
        "refuseOnUnrecoverableReadFailure" if is_none => pub refuse_on_unrecoverable_read_failure: Option<bool>,
        /// The value to store. Explicit null is retained. Pass null when deleting.
        "value" => pub value: Option<serde_json::Value>,
    }
}

request_options! {
    #[doc = experimental_type_docs!()]
    pub struct UserSettingsLoadRepoOptions {
        legacy: UserSettingsLoadRepoRequest,
        new(repo_root: impl Into<String> => into);
        optional {
            /// Host home directory and hook environment to resolve the repository settings with. Omit it to use the server's home directory and startup environment.
            context => pub fn(UserSettingsHostContext),
        }
        added {
            /// When true, report only where the repository's hooks would load from once the folder is trusted, in `hookSources`, and omit `settings` and `warning`. This probe reads the repository settings with bounded, non-blocking reads, so it is safe on an untrusted checkout whose settings file is a FIFO or another special file.
            hook_sources_only: Option<bool> => pub fn(bool),
        }
    }
}

wire_struct! {
    /// A repository's settings as stored, together with any diagnostic raised while reading them.
    ///
    /// Expanded projection for the existing `Client::call` API. It includes fields added after `UserSettingsLoadRepoResult` was published.
    #[doc = experimental_type_docs!()]
    #[non_exhaustive]
    pub struct UserSettingsLoadRepoResultDetails {
        /// Where the repository's hooks would load from once the folder is trusted. Present only when the request sets `hookSourcesOnly`.
        "hookSources" if is_none => pub hook_sources: Option<UserSettingsRepoHookSources>,
        /// The repository's settings document, keyed by setting name, with each value carried verbatim. Null when the repository declares no settings.
        "settings" if is_none => pub settings: Option<HashMap<String, serde_json::Value>>,
        /// Why part of the document was ignored, as a single human-readable string joining every diagnostic with `; `. Null when the document loaded cleanly. The settings that did load are still reported, so a consumer should surface this and continue rather than treat it as a failure.
        "warning" if is_none => pub warning: Option<String>,
    }
}

request_options! {
    #[doc = experimental_type_docs!()]
    pub struct UserSettingsProblemsOptions {
        legacy: UserSettingsProblemsRequest,
        new();
        optional {
            /// Layers to diagnose, in the precedence order the caller applies them.
            sources => pub fn(Vec<UserSettingsProblemSource>),
        }
        added {
            /// Whether the caller's own settings loader allows authorization-affecting HTTP hooks. `false` reports those hooks as problems even when the server's environment allows them. `true` or absent leaves the server's environment in charge; it never allows a hook the server rejects.
            allow_http_auth_hooks: Option<bool> => pub fn(bool),
            /// Whether the caller's own settings loader allows localhost and plaintext-HTTP hooks. `false` reports those hooks as problems even when the server's environment allows them. `true` or absent leaves the server's environment in charge; it never allows a hook the server rejects.
            allow_localhost_hooks: Option<bool> => pub fn(bool),
        }
    }
}

request_options! {
    #[doc = experimental_type_docs!()]
    pub struct UserSettingsValidateOptions {
        legacy: UserSettingsValidateRequest,
        new(top_key: impl Into<String> => into);
        optional {
            /// Value to validate. Omitted when `delete` is true.
            value => pub fn(serde_json::Value),
            /// True to validate a removal of this key. The current settings file is not read.
            delete => pub fn(bool),
        }
        added {
            /// Optional trusted-host context whose environment controls hook validation.
            context: Option<UserSettingsHostContext> => pub fn(UserSettingsHostContext),
        }
    }
}

/// Current retained policy event payload, or null before policy resolution.
#[doc = experimental_type_docs!()]
pub type ManagedSettingsCurrentSnapshotResult = Option<ManagedSettingsResolvedData>;

/// The stored user settings document, keyed by setting name.
#[doc = experimental_type_docs!()]
pub type UserSettingsLoadForConfigDirResult = HashMap<String, serde_json::Value>;

/// The normalized user settings document as JSON text.
#[doc = experimental_type_docs!()]
pub type UserSettingsLoadForConfigDirJsonResult = String;

/// The effective runtime settings, keyed by setting name. Keys this runtime does not recognize are preserved rather than dropped, so a caller reading a document written by a newer runtime keeps every value.
#[doc = experimental_type_docs!()]
pub type UserSettingsBuildRuntimeResult = HashMap<String, serde_json::Value>;

/// True when the replacement committed; false when the original file text no longer matches.
#[doc = experimental_type_docs!()]
pub type UserSettingsWriteAllIfUnchangedResult = bool;

/// The normalized user document with trusted repository settings.
#[doc = experimental_type_docs!()]
pub type UserSettingsLoadForWorkingDirectoryResult = HashMap<String, serde_json::Value>;

/// The persisted AHP environment compute identity.
#[doc = experimental_type_docs!()]
pub type UserSettingsGetOrCreateAhpEnvironmentComputeIdResult = String;

/// The resolved gates, keyed by flag name.
#[doc = experimental_type_docs!()]
pub type FeatureFlagsResolveStartupGatesResult = HashMap<String, bool>;

/// The resolved feature flags, keyed by flag name.
#[doc = experimental_type_docs!()]
pub type FeatureFlagsResolveResult = HashMap<String, bool>;

experimental_wire! { closed_enum;
    /// Administrator-configured Fusion preference, independent of execution support.
    pub enum ManagedFusionTier {
        /// Use Auto Balance to balance capability, speed, and cost.
        Standard => "standard",
        /// Use HydraFusion, falling back to Auto Intelligence when unavailable.
        High => "high",
        /// Use HydraFusion Max to prioritize quality.
        Max => "max",
        /// Leave tier selection unmanaged without falling back to legacy Auto policy.
        Unmanaged => "unmanaged",
    }

    /// How the managed model is prioritized when choosing a new session's model.
    pub enum ManagedModelDefaultMode {
        /// Prefer the managed model.
        Enforced => "enforced",
        /// Prefer an eligible saved personal default, then the managed model.
        Soft => "soft",
        /// Reserved in policy. The runtime treats this as enforced at startup.
        LastUsed => "last-used",
    }

    /// Managed-policy verdict only: deny blocks the URL, ask requires approval, allow approves under managed policy, and unmanaged leaves the normal consumer permission flow in effect. No verdict bypasses other security controls.
    pub enum ManagedPermissionVerdict {
        /// Managed policy prohibits the operation; do not offer approval.
        Deny => "deny",
        /// Managed policy requires the consumer to obtain approval.
        Ask => "ask",
        /// Managed policy allows the operation, subject to other security controls.
        Allow => "allow",
        /// Managed policy does not decide the operation; use the consumer's normal permission flow.
        Unmanaged => "unmanaged",
    }

    /// A channel accepted by managedSettings.compose.
    pub enum ManagedSettingsChannel {
        /// Device policy, the strongest channel.
        Device => "device",
        /// Account or organization policy.
        Server => "server",
        /// Session-local helper output, the weakest channel.
        PolicyHelper => "policyHelper",
    }

    /// Severity of a managed-settings validation finding.
    pub enum ManagedSettingsDiagnosticSeverity {
        /// The runtime rejects the document.
        Error => "error",
        /// The runtime accepts the document but ignores the flagged content.
        Warning => "warning",
    }

    /// What the one-time staff log-level migration did.
    pub enum StaffLogLevelMigrationStatus {
        /// The account is not a staff account, so the migration does not apply and nothing was recorded.
        Ineligible => "ineligible",
        /// The migration already ran; the stored completion timestamp is returned unchanged.
        Current => "current",
        /// The migration ran now. The persisted settings may have changed, so the host should adopt the returned settings when they are present.
        Refreshed => "refreshed",
    }

    /// What the one-time staff update-channel migration did.
    pub enum StaffUpdateChannelMigrationStatus {
        /// The account is not a staff account, so the migration does not apply and nothing was recorded.
        Ineligible => "ineligible",
        /// The migration already ran within the cutoff window; the stored completion timestamp is returned unchanged.
        Current => "current",
        /// The persisted update channel was changed to stable. Only this outcome requires the host to reload its configuration.
        Migrated => "migrated",
        /// The persisted channel was already stable, so nothing changed, but the migration is now recorded as done.
        Completed => "completed",
        /// The account is on the experimental channel, which the migration deliberately leaves alone, and the migration is recorded as done.
        ExcludedExperimental => "excluded-experimental",
    }
}

constant_enum! {
    /// Operation to evaluate. Currently only url is supported.
    pub enum ManagedPermissionOperationKind { Url => "url" }
}

experimental_wire! { shared_wire_struct;
    /// Ordered managed permission verdicts and the supplied policy's fail-closed posture.
    pub struct ManagedPermissionsEvaluateResult,
    pub struct ManagedSettingsPermissionsEvaluateResult {
        /// Managed permission policy could not be determined; every operation is denied.
        "failClosed" => pub fail_closed: bool,
        /// One verdict per input operation, in the same order, including duplicates.
        "results" => pub results: Vec<ManagedPermissionEvaluation>,
    }

    /// Top-level user-setting keys grouped by who may govern them.
    pub struct UserSettingsGovernanceKeysResult,
    pub struct UserSettingsListGovernanceKeysResult {
        /// Top-level keys a repository may override through a Claude-compatible repository config.
        "claudeRepo" => pub claude_repo: Vec<String>,
        /// Top-level keys an enterprise policy may fix through managed settings.
        "managed" => pub managed: Vec<String>,
        /// Top-level keys a repository may override through `.github/copilot/settings.json` or `.github/copilot/settings.local.json`.
        "repo" => pub repo: Vec<String>,
    }

    /// The on-disk location of the user's settings document.
    pub struct UserSettingsPathResult,
    pub struct UserSettingsGetPathResult {
        /// Absolute path to the settings file this runtime reads and writes. Normally `settings.json` under the Copilot configuration directory; an extensionless legacy `settings` file is reported instead when it exists and `settings.json` does not.
        "path" => pub path: String,
    }

    /// The settings that will not take effect across the given layers.
    pub struct UserSettingsProblemsResult,
    pub struct UserSettingsDiagnoseProblemsResult {
        /// Each setting that will not take effect, and why. Empty when every layer is healthy.
        "problems" if is_none => pub problems: Option<Vec<UserSettingsProblem>>,
    }
}
