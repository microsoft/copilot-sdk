/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.microsoft.copilot.CopilotExperimental;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code model} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionModelApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** API methods for the {@code model.listWatch} sub-namespace. */
    final SessionModelListWatchApi listWatch;

    /** @param caller the RPC transport function */
    SessionModelApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
        this.listWatch = new SessionModelListWatchApi(caller, sessionId);
    }

    /**
     * Refines draft text with the original session's utility-model policy and renewable credentials. Does not send a conversation turn, run tools, or change history.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<UtilityPromptResult> refinePrompt(SessionModelRefinePromptParams params) {
        return caller.invoke("session.model.refinePrompt", RpcMapper.sessionParams(params, this.sessionId), UtilityPromptResult.class);
    }

    /**
     * Generates a branch slug with the original session's model policy and renewable credentials, including its established derived-name fallback.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelGenerateBranchSlugResult> generateBranchSlug(SessionModelGenerateBranchSlugParams params) {
        return caller.invoke("session.model.generateBranchSlug", RpcMapper.sessionParams(params, this.sessionId), ModelGenerateBranchSlugResult.class);
    }

    /**
     * Gets the session's authoritative model snapshot, including the committed Auto preference and any newer unclaimed Auto preference waiting for a future user turn.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelGetCurrentResult> getCurrent() {
        return caller.invoke("session.model.getCurrent", java.util.Map.of("sessionId", this.sessionId), SessionModelGetCurrentResult.class);
    }

    /**
     * Resolves a default model from fresh host settings, the host environment, and the caller's exact catalog snapshot, without retaining the current model or reasoning override. Does not fetch models, read the session catalog cache, or mutate selection. Requires a trusted host because the request supplies a settings context.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelResolveDefaultResult> resolveDefault(SessionModelResolveDefaultParams params) {
        return caller.invoke("session.model.resolveDefault", RpcMapper.sessionParams(params, this.sessionId), ModelResolveDefaultResult.class);
    }

    /**
     * Resolves a model from a trusted host's captured selection, settings, catalog, and provider context without changing the session.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelResolveSelectionResult> resolveSelection(SessionModelResolveSelectionParams params) {
        return caller.invoke("session.model.resolveSelection", RpcMapper.sessionParams(params, this.sessionId), ModelResolveSelectionResult.class);
    }

    /**
     * Reads the session's cached startup model state without fetching a catalog or resolving credentials. An interactive host can claim the one-time enablement prompt after applying its startup configuration. Claims remain shared with the owning host and are scoped to this session's lifetime.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelStartupAdmissionResult> startupAdmission(SessionModelStartupAdmissionParams params) {
        return caller.invoke("session.model.startupAdmission", RpcMapper.sessionParams(params, this.sessionId), SessionModelStartupAdmissionResult.class);
    }

    /**
     * Reports Auto eligibility for a model picker without fetching a catalog or resolving credentials. An unhydrated roster account is ineligible. Other accounts use the runtime process COPILOT_API_URL or the account API endpoint. This differs from turn resolution eligibility.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Boolean> isAutoAvailableForPicker() {
        return caller.invoke("session.model.isAutoAvailableForPicker", java.util.Map.of("sessionId", this.sessionId), Boolean.class);
    }

    /**
     * Classifies a serialized model-catalog error and returns request identifiers, authorization details, and the bound account's Copilot settings URL. Hosts use these facts to present catalog failures without parsing provider errors or deriving enterprise URLs themselves. Does not resolve credentials or fetch models.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelLoadErrorDetails> describeLoadError(SessionModelDescribeLoadErrorParams params) {
        return caller.invoke("session.model.describeLoadError", RpcMapper.sessionParams(params, this.sessionId), ModelLoadErrorDetails.class);
    }

    /**
     * Switches the session to a model and optional reasoning configuration.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelSwitchToResult> switchTo(SessionModelSwitchToParams params) {
        return caller.invoke("session.model.switchTo", RpcMapper.sessionParams(params, this.sessionId), SessionModelSwitchToResult.class);
    }

    /**
     * Requests an Auto preference change without changing the session's selected model. The latest unclaimed request wins; the runtime commits it only after a later prompt using the `auto` model mints a usable model and token pair. A `pending` response confirms that the request was accepted, not that it committed. Observe eventual success through `session.model_change`, failure through the ephemeral `session.auto_tier_switch_failed` event, or current unclaimed state through `session.model.getCurrent`.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelSwitchAutoTierResult> switchAutoTier(SessionModelSwitchAutoTierParams params) {
        return caller.invoke("session.model.switchAutoTier", RpcMapper.sessionParams(params, this.sessionId), SessionModelSwitchAutoTierResult.class);
    }

    /**
     * Requests a Copilot Fusion tier without changing the session's selected model, naming the tier as the CLI's `--fusion-tier` does. The runtime resolves the tier to the Auto routing preference it stands for and then behaves exactly like `switchAutoTier`: the latest unclaimed request wins, and the runtime commits it only after a later prompt using the `auto` model mints a usable model and token pair.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelSwitchAutoTierResult> switchFusionTier(SessionModelSwitchFusionTierParams params) {
        return caller.invoke("session.model.switchFusionTier", RpcMapper.sessionParams(params, this.sessionId), SessionModelSwitchAutoTierResult.class);
    }

    /**
     * Resolves and applies organization-managed and repository model overlays.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelSwitchToResult> applyStartupOverlay(SessionModelApplyStartupOverlayParams params) {
        return caller.invoke("session.model.applyStartupOverlay", RpcMapper.sessionParams(params, this.sessionId), ModelSwitchToResult.class);
    }

    /**
     * Clears an unchanged startup model/provider seed before default-model resolution, optionally installing a session model assignment first. Never clears a resumed or user-selected model.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelClearStartupSeedResult> clearStartupSeed(SessionModelClearStartupSeedParams params) {
        return caller.invoke("session.model.clearStartupSeed", RpcMapper.sessionParams(params, this.sessionId), ModelClearStartupSeedResult.class);
    }

    /**
     * Makes an AI-credit limit the host requested for a cold resume the session's limit, replacing the one replay restored, without a limit-change event or telemetry. A limit at or below the AI credits the session has already used is refused, and the session keeps its recorded limit.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelApplyRequestedSessionLimitsResult> applyRequestedSessionLimits(SessionModelApplyRequestedSessionLimitsParams params) {
        return caller.invoke("session.model.applyRequestedSessionLimits", RpcMapper.sessionParams(params, this.sessionId), ModelApplyRequestedSessionLimitsResult.class);
    }

    /**
     * Replaces or clears the host-supplied model allowlist for a running session.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelSetAllowedModelsResult> setAllowedModels(SessionModelSetAllowedModelsParams params) {
        return caller.invoke("session.model.setAllowedModels", RpcMapper.sessionParams(params, this.sessionId), SessionModelSetAllowedModelsResult.class);
    }

    /**
     * Updates the session's reasoning effort without changing the selected model.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelSetReasoningEffortResult> setReasoningEffort(SessionModelSetReasoningEffortParams params) {
        return caller.invoke("session.model.setReasoningEffort", RpcMapper.sessionParams(params, this.sessionId), SessionModelSetReasoningEffortResult.class);
    }

    /**
     * Reads pricing, enablement, entitled reasoning policy, and selectable context tiers from the session's cached and registered model catalog. IDE and protocol hosts use this to render model selectors without duplicating runtime policy. This read never resolves credentials or fetches a catalog. Call session.model.list first; ready remains false until a cached or registered model catalog is available.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelGetSelectionPolicyResult> getSelectionPolicy() {
        return caller.invoke("session.model.getSelectionPolicy", java.util.Map.of("sessionId", this.sessionId), SessionModelGetSelectionPolicyResult.class);
    }

    /**
     * Reads allowed cached model metadata and runtime selection, account, and Auto policy without discovery, credential resolution, or mutation.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelSelectionCatalog> getSelectionCatalog(SessionModelGetSelectionCatalogParams params) {
        return caller.invoke("session.model.getSelectionCatalog", RpcMapper.sessionParams(params, this.sessionId), ModelSelectionCatalog.class);
    }

    /**
     * Reads the session's model selection with its status-line label, Auto routing, and Auto billing facts. This read never resolves credentials, fetches a catalog, or changes the selection.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelStatus> getStatus() {
        return getStatus(null);
    }

    /**
     * Reads the session's model selection with its status-line label, Auto routing, and Auto billing facts. This read never resolves credentials, fetches a catalog, or changes the selection.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelStatus> getStatus(SessionModelGetStatusParams params) {
        return caller.invoke("session.model.getStatus", RpcMapper.optionalSessionParams(params, this.sessionId), ModelStatus.class);
    }

    /**
     * Resolves and commits the interactive host's startup model, reasoning effort, and context tier for its own session after the model catalog loads, then returns the resulting status. Requires the trusted in-process CLI host. Returns ready false while the catalog is not loaded.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelStatus> initializeSelection(SessionModelInitializeSelectionParams params) {
        return caller.invoke("session.model.initializeSelection", RpcMapper.sessionParams(params, this.sessionId), ModelStatus.class);
    }

    /**
     * Updates the session's service tier preference without changing the selected model or its other settings.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelSetServiceTierResult> setServiceTier(SessionModelSetServiceTierParams params) {
        return caller.invoke("session.model.setServiceTier", RpcMapper.sessionParams(params, this.sessionId), SessionModelSetServiceTierResult.class);
    }

    /**
     * Reads canonical repository model restrictions and fallback choice for a directory supplied by the session's host. SDK applications use this to present repository restrictions separately from catalog pricing and host allowlists. The runtime inspects the supplied directory on this host, even for a relay session; it never substitutes the session directory. Missing or empty cwd returns a deny-all policy and a notice only once per runtime process. This read does not change model selection or host restrictions. Policy load errors reject the request.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelGetRepositoryPolicyResult> getRepositoryPolicy(SessionModelGetRepositoryPolicyParams params) {
        return caller.invoke("session.model.getRepositoryPolicy", RpcMapper.sessionParams(params, this.sessionId), ModelGetRepositoryPolicyResult.class);
    }

    /**
     * Reads the initial provider-defined reasoning effort for a session without changing its selection. An existing session effort takes precedence.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelGetProviderReasoningDefaultResult> getProviderReasoningDefault(SessionModelGetProviderReasoningDefaultParams params) {
        return caller.invoke("session.model.getProviderReasoningDefault", RpcMapper.sessionParams(params, this.sessionId), ModelGetProviderReasoningDefaultResult.class);
    }

    /**
     * Computes whether the session's current model shows reasoning summaries and how a host should present them: the default Ctrl+T visibility, reasoning headers, the hidden-summaries hint, and whether a persisted `showReasoning` setting is redundant. The runtime folds in the session's model catalog, selection and reasoning-summaries experiment assignment; the host supplies only its own persisted setting and current visibility. This method reads the session's resolved model catalog rather than resolving it, so call `session.model.list` first on a session that has not listed models or run a turn; until then the result is `ready: false`. A session that resolves models without a Copilot catalog, that is a BYOK registry or an alternate provider, never caches one and stays `ready: false`.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelGetReasoningSummariesResult> getReasoningSummaries(SessionModelGetReasoningSummariesParams params) {
        return caller.invoke("session.model.getReasoningSummaries", RpcMapper.sessionParams(params, this.sessionId), SessionModelGetReasoningSummariesResult.class);
    }

    /**
     * Runs the one-time cleanup of a persisted `showReasoning` setting that only restates the session model's default. The runtime deletes the setting only when its value and in-process mutation revision are unchanged, then records the `reasoningSummariesCleanupDone` global state marker. It runs at most once for each session and does nothing when the marker exists or the global state document is unreadable. Returns `ready: false` without changes until the session has a model catalog and a selected model.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelInitializeReasoningSummariesResult> initializeReasoningSummaries(SessionModelInitializeReasoningSummariesParams params) {
        return caller.invoke("session.model.initializeReasoningSummaries", RpcMapper.sessionParams(params, this.sessionId), ModelInitializeReasoningSummariesResult.class);
    }

    /**
     * Claims the `client_version_deprecated` warnings that the service published for the session's selected model, so the host can show them once at startup. The first call after the session has a model catalog and a selected model returns the warnings and records the claim for the session in this runtime process; later calls return no warnings. Calls before then return no warnings and do not record the claim. Only the session's original host can call this method.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelClaimStartupDeprecationWarningsResult> claimStartupDeprecationWarnings() {
        return caller.invoke("session.model.claimStartupDeprecationWarnings", java.util.Map.of("sessionId", this.sessionId), ModelClaimStartupDeprecationWarningsResult.class);
    }

    /**
     * Gets the complementary-family critic model that the rubber-duck agent's `complementary` strategy selects for the session's selected model. The runtime resolves a model display name or alias against the session's model catalog and uses the catalog's price category for that model. This method reads the session's cached model catalog and does not resolve it, so call `session.model.list` first on a session that has not listed models or run a turn; until then `modelId` is omitted.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelGetComplementaryCriticResult> getComplementaryCritic() {
        return caller.invoke("session.model.getComplementaryCritic", java.util.Map.of("sessionId", this.sessionId), ModelGetComplementaryCriticResult.class);
    }

    /**
     * Describes this client's Copilot model catalog using the session's original authentication and integration. Remote clients can enrich host models without forwarding this request to that host or changing its advertised membership. The result preserves raw CAPI descriptions, including billing.token_prices, capability flags, and snake_case limits. Unlike models.list and session.model.list, it does not normalize model fields. Sessions without Copilot authentication or with a custom provider return an empty list. Omitted skipCache preserves existing cache behavior.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelDescribeClientCatalogResult> describeClientCatalog(SessionModelDescribeClientCatalogParams params) {
        return caller.invoke("session.model.describeClientCatalog", RpcMapper.sessionParams(params, this.sessionId), ModelDescribeClientCatalogResult.class);
    }

    /**
     * Enables the organization policy for a catalog model with the session's credentials. A failure returns type error and its message, not a rejected request.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelEnablePolicyResult> enablePolicy(SessionModelEnablePolicyParams params) {
        return caller.invoke("session.model.enablePolicy", RpcMapper.sessionParams(params, this.sessionId), ModelEnablePolicyResult.class);
    }

    /**
     * Lists models available to this session using its own auth and integration context. Connected hosts (CLI TUI, GitHub App) should call this through the session client so remote sessions return the remote CLI's available models rather than the caller's.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelListResult> list() {
        return list(null);
    }

    /**
     * Lists models available to this session using its own auth and integration context. Connected hosts (CLI TUI, GitHub App) should call this through the session client so remote sessions return the remote CLI's available models rather than the caller's.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionModelListResult> list(SessionModelListParams params) {
        return caller.invoke("session.model.list", RpcMapper.optionalSessionParams(params, this.sessionId), SessionModelListResult.class);
    }

}

/**
 * Data type {@code ModelApplyRequestedSessionLimitsResult}.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelApplyRequestedSessionLimitsResult(
    /** Why the session keeps its recorded limit. Absent when the requested limit is the session's limit. */
    @JsonProperty("rejection") String rejection
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String rejection;

        /**
         * Optional {@code rejection}: Why the session keeps its recorded limit. Absent when the requested limit is the
         * session's limit.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder rejection(String value) {
            this.rejection = value;
            return this;
        }

        /** {@return a new record} */
        public ModelApplyRequestedSessionLimitsResult build() {
            return new ModelApplyRequestedSessionLimitsResult(rejection);
        }
    }
}

/**
 * Client-version deprecation warnings for the session's selected model, returned at most once for each session.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelClaimStartupDeprecationWarningsResult(
    /** Warning messages to show, in catalog order. Empty until the session has a model catalog and a selected model, and empty after an earlier call returned them. */
    @JsonProperty("warnings") List<String> warnings
) {

    /** {@return a new builder requiring calls to {@code warnings}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private List<String> warnings;

        /**
         * Required, non-null {@code warnings}: Warning messages to show, in catalog order. Empty until the session has
         * a model catalog and a selected model, and empty after an earlier call returned them.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder warnings(List<String> value) {
            this.warnings = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelClaimStartupDeprecationWarningsResult build() {
            return new ModelClaimStartupDeprecationWarningsResult(WireJson.required(warnings, "warnings"));
        }
    }
}

/**
 * Data type {@code ModelClearStartupSeedResult}.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelClearStartupSeedResult(
    @JsonProperty("cleared") Boolean cleared
) {

    /** {@return a new builder requiring calls to {@code cleared}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean cleared;

        /**
         * Required, non-null {@code cleared}.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cleared(Boolean value) {
            this.cleared = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelClearStartupSeedResult build() {
            return new ModelClearStartupSeedResult(WireJson.required(cleared, "cleared"));
        }
    }
}

/**
 * Raw CAPI model descriptions for client-side catalog enrichment.
Unlike `models.list` and `session.model.list`, this result does not normalize model fields.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelDescribeClientCatalogResult(
    /** Complete model descriptions with their original CAPI field names.
These include `billing.token_prices`, `capabilities.supports.tool_calls`, and snake_case token limits. */
    @JsonProperty("models") List<Object> models
) {

    /** {@return a new builder requiring calls to {@code models}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private List<Object> models;

        /**
         * Required, non-null {@code models}: Complete model descriptions with their original CAPI field names. These
         * include `billing.token_prices`, `capabilities.supports.tool_calls`, and snake_case token limits.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder models(List<Object> value) {
            this.models = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelDescribeClientCatalogResult build() {
            return new ModelDescribeClientCatalogResult(WireJson.required(models, "models"));
        }
    }
}

/**
 * The result of a model policy enablement.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelEnablePolicyResult(
    /** Result kind. */
    @JsonProperty("type") ModelEnablePolicyResultType type,
    /** Failure message. Present on error. */
    @JsonProperty("error") String error,
    /** Whether the user can enable the policy, when the service reported it. */
    @JsonProperty("canBeEnabled") Boolean canBeEnabled
) {

    /** {@return a new builder requiring calls to {@code type}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private ModelEnablePolicyResultType type;
        private String error;
        private Boolean canBeEnabled;

        /**
         * Required, non-null {@code type}: Result kind.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder type(ModelEnablePolicyResultType value) {
            this.type = value;
            return this;
        }

        /**
         * Optional {@code error}: Failure message. Present on error.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder error(String value) {
            this.error = value;
            return this;
        }

        /**
         * Optional {@code canBeEnabled}: Whether the user can enable the policy, when the service reported it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder canBeEnabled(Boolean value) {
            this.canBeEnabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelEnablePolicyResult build() {
            return new ModelEnablePolicyResult(WireJson.required(type, "type"), error, canBeEnabled);
        }
    }
}

/**
 * The kind of a model policy enablement result.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum ModelEnablePolicyResultType {
    /** The {@code success} variant. */
    SUCCESS("success"),
    /** The {@code error} variant. */
    ERROR("error");

    private final String value;
    ModelEnablePolicyResultType(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static ModelEnablePolicyResultType fromValue(String value) {
        return WireJson.enumValue(values(), ModelEnablePolicyResultType::getValue, value, "ModelEnablePolicyResultType");
    }
}

/**
 * A generated or derived branch slug.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelGenerateBranchSlugResult(
    /** Branch slug under the runtime's existing fallback policy. */
    @JsonProperty("slug") String slug
) {

    /** {@return a new builder requiring calls to {@code slug}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String slug;

        /**
         * Required, non-null {@code slug}: Branch slug under the runtime's existing fallback policy.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder slug(String value) {
            this.slug = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelGenerateBranchSlugResult build() {
            return new ModelGenerateBranchSlugResult(WireJson.required(slug, "slug"));
        }
    }
}

/**
 * The complementary-family critic model for the session's selected model.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelGetComplementaryCriticResult(
    /** The critic model ID. Omitted when the session has no cached model catalog, when the
catalog has no supported price category for the selected model, or when the
complementary critic is not in the catalog. */
    @JsonProperty("modelId") String modelId
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String modelId;

        /**
         * Optional {@code modelId}: The critic model ID. Omitted when the session has no cached model catalog, when the
         * catalog has no supported price category for the selected model, or when the complementary critic is not in
         * the catalog.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder modelId(String value) {
            this.modelId = value;
            return this;
        }

        /** {@return a new record} */
        public ModelGetComplementaryCriticResult build() {
            return new ModelGetComplementaryCriticResult(modelId);
        }
    }
}

/**
 * The provider's initial reasoning effort, when applicable.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelGetProviderReasoningDefaultResult(
    /** The effort to apply, omitted when no provider default applies. */
    @JsonProperty("reasoningEffort") String reasoningEffort
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String reasoningEffort;

        /**
         * Optional {@code reasoningEffort}: The effort to apply, omitted when no provider default applies.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder reasoningEffort(String value) {
            this.reasoningEffort = value;
            return this;
        }

        /** {@return a new record} */
        public ModelGetProviderReasoningDefaultResult build() {
            return new ModelGetProviderReasoningDefaultResult(reasoningEffort);
        }
    }
}

/**
 * Repository policy and the runtime's process-wide missing-directory notice.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelGetRepositoryPolicyResult(
    /** Canonical repository restrictions for the supplied directory. */
    @JsonProperty("policy") RepositoryAllowedModelPolicy policy,
    /** Missing-directory notice, returned only once per runtime process. */
    @JsonProperty("warning") String warning
) {

    /** {@return a new builder requiring calls to {@code policy}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private RepositoryAllowedModelPolicy policy;
        private String warning;

        /**
         * Required, non-null {@code policy}: Canonical repository restrictions for the supplied directory.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder policy(RepositoryAllowedModelPolicy value) {
            this.policy = value;
            return this;
        }

        /**
         * Optional {@code warning}: Missing-directory notice, returned only once per runtime process.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder warning(String value) {
            this.warning = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelGetRepositoryPolicyResult build() {
            return new ModelGetRepositoryPolicyResult(WireJson.required(policy, "policy"), warning);
        }
    }
}

/**
 * Outcome of the one-time reasoning-summaries settings cleanup.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelInitializeReasoningSummariesResult(
    /** False until the session has a model catalog and a selected model. While false, the runtime changes no file. */
    @JsonProperty("ready") Boolean ready,
    /** Whether this call deleted the redundant `showReasoning` setting from the settings document. */
    @JsonProperty("configCleared") Boolean configCleared
) {

    /** {@return a new builder requiring calls to {@code ready, configCleared}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean ready;
        private Boolean configCleared;

        /**
         * Required, non-null {@code ready}: False until the session has a model catalog and a selected model. While
         * false, the runtime changes no file.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ready(Boolean value) {
            this.ready = value;
            return this;
        }

        /**
         * Required, non-null {@code configCleared}: Whether this call deleted the redundant `showReasoning` setting
         * from the settings document.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configCleared(Boolean value) {
            this.configCleared = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelInitializeReasoningSummariesResult build() {
            return new ModelInitializeReasoningSummariesResult(WireJson.required(ready, "ready"), WireJson.required(configCleared, "configCleared"));
        }
    }
}

/**
 * The runtime's classification and explanation of a model authorization failure.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelLoadAuthorizationError(
    /** Authorization failure classification, such as trial-paused or not-authorized. */
    @JsonProperty("kind") String kind,
    /** The runtime's explanation of the authorization failure. */
    @JsonProperty("message") String message
) {

    /** {@return a new builder requiring calls to {@code kind, message}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String kind;
        private String message;

        /**
         * Required, non-null {@code kind}: Authorization failure classification, such as trial-paused or
         * not-authorized.
         */
        public Builder kind(String value) {
            this.kind = value;
            return this;
        }

        /**
         * Required, non-null {@code message}: The runtime's explanation of the authorization failure.
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelLoadAuthorizationError build() {
            return new ModelLoadAuthorizationError(WireJson.required(kind, "kind"), WireJson.required(message, "message"));
        }
    }
}

/**
 * Model-catalog failure facts without host-specific presentation text.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelLoadErrorDetails(
    /** HTTP status reported by the provider, if available. */
    @JsonProperty("status") Long status,
    /** Request identifier extracted from the provider error. */
    @JsonProperty("requestId") String requestId,
    /** Service request identifier extracted from the provider error. */
    @JsonProperty("serviceRequestId") String serviceRequestId,
    /** Classified authorization failure for an HTTP 403 response, when recognized. */
    @JsonProperty("authorization") ModelLoadAuthorizationError authorization,
    /** Copilot settings URL for the session's account when a policy refusal needs remediation. */
    @JsonProperty("settingsUrl") String settingsUrl
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Long status;
        private String requestId;
        private String serviceRequestId;
        private ModelLoadAuthorizationError authorization;
        private String settingsUrl;

        /**
         * Optional {@code status}: HTTP status reported by the provider, if available.
         */
        public Builder status(Long value) {
            this.status = value;
            return this;
        }

        /**
         * Optional {@code requestId}: Request identifier extracted from the provider error.
         */
        public Builder requestId(String value) {
            this.requestId = value;
            return this;
        }

        /**
         * Optional {@code serviceRequestId}: Service request identifier extracted from the provider error.
         */
        public Builder serviceRequestId(String value) {
            this.serviceRequestId = value;
            return this;
        }

        /**
         * Optional {@code authorization}: Classified authorization failure for an HTTP 403 response, when recognized.
         */
        public Builder authorization(ModelLoadAuthorizationError value) {
            this.authorization = value;
            return this;
        }

        /**
         * Optional {@code settingsUrl}: Copilot settings URL for the session's account when a policy refusal needs
         * remediation.
         */
        public Builder settingsUrl(String value) {
            this.settingsUrl = value;
            return this;
        }

        /** {@return a new record} */
        public ModelLoadErrorDetails build() {
            return new ModelLoadErrorDetails(status, requestId, serviceRequestId, authorization, settingsUrl);
        }
    }
}

/**
 * Account identity against which catalog costs apply.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum ModelSelectionBillingIdentity {
    /** The {@code unknown} variant. */
    UNKNOWN("unknown"),
    /** The {@code token-based} variant. */
    TOKEN_BASED("token-based"),
    /** The {@code premium-requests} variant. */
    PREMIUM_REQUESTS("premium-requests");

    private final String value;
    ModelSelectionBillingIdentity(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static ModelSelectionBillingIdentity fromValue(String value) {
        return WireJson.enumValue(values(), ModelSelectionBillingIdentity::getValue, value, "ModelSelectionBillingIdentity");
    }
}

/**
 * Immutable catalog and runtime selection facts, without discovery or Auto resolution.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelSelectionCatalog(
    /** Whether discovery loaded a cache or a provider registered catalog models. */
    @JsonProperty("ready") Boolean ready,
    /** All cached source candidates followed by registered candidates, in stable source order.
Membership identifies merge survivors before selection policy; category indices identify admitted entries. */
    @JsonProperty("models") List<ModelSelectionCatalogEntry> models,
    /** Available standard model indices into models, in runtime preference order. */
    @JsonProperty("available") List<Long> available,
    /** Available custom model indices into models. */
    @JsonProperty("customModels") List<Long> customModels,
    /** Invalid custom model indices into models. */
    @JsonProperty("invalidCustomModels") List<Long> invalidCustomModels,
    /** Models that require enablement or administrator policy changes. */
    @JsonProperty("policyBlocked") List<ModelSelectionCatalogUnavailable> policyBlocked,
    /** Models unavailable under the current subscription. */
    @JsonProperty("subscriptionUnavailable") List<ModelSelectionCatalogUnavailable> subscriptionUnavailable,
    /** Runtime catalog default identity, independent of the current selection. */
    @JsonProperty("defaultModelId") String defaultModelId,
    /** Managed model identity after catalog alias resolution. */
    @JsonProperty("managedModelId") String managedModelId,
    /** Whether the account uses token billing. */
    @JsonProperty("tokenBasedBilling") Boolean tokenBasedBilling,
    /** Authenticated billing identity, unknown for offline or provider-only sessions. */
    @JsonProperty("billingIdentity") ModelSelectionBillingIdentity billingIdentity,
    /** Whether this account can upgrade its subscription. */
    @JsonProperty("canUpgradePlan") Boolean canUpgradePlan,
    /** Normalized account plan tier. */
    @JsonProperty("planTier") String planTier,
    /** Account settings URL, without credentials. */
    @JsonProperty("settingsLink") String settingsLink,
    /** Whether Auto is available under the current cached account and catalog facts. */
    @JsonProperty("autoAvailable") Boolean autoAvailable,
    /** Live resolved discount, or catalog hint only before live billing resolves. */
    @JsonProperty("autoDiscountPercent") Double autoDiscountPercent,
    /** Whether the runtime permits dynamic Auto tiers. */
    @JsonProperty("dynamicAutoTiers") Boolean dynamicAutoTiers,
    /** Cached service Auto tiers, when discovery supplied them. */
    @JsonProperty("autoTierMetadata") AutoTierMetadata autoTierMetadata
) {

    /**
     * {@return a new builder requiring calls to {@code ready, models, available, customModels, invalidCustomModels,
     * policyBlocked, subscriptionUnavailable, tokenBasedBilling, billingIdentity, canUpgradePlan, planTier,
     * autoAvailable, dynamicAutoTiers}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean ready;
        private List<ModelSelectionCatalogEntry> models;
        private List<Long> available;
        private List<Long> customModels;
        private List<Long> invalidCustomModels;
        private List<ModelSelectionCatalogUnavailable> policyBlocked;
        private List<ModelSelectionCatalogUnavailable> subscriptionUnavailable;
        private String defaultModelId;
        private String managedModelId;
        private Boolean tokenBasedBilling;
        private ModelSelectionBillingIdentity billingIdentity;
        private Boolean canUpgradePlan;
        private String planTier;
        private String settingsLink;
        private Boolean autoAvailable;
        private Double autoDiscountPercent;
        private Boolean dynamicAutoTiers;
        private AutoTierMetadata autoTierMetadata;

        /**
         * Required, non-null {@code ready}: Whether discovery loaded a cache or a provider registered catalog models.
         */
        public Builder ready(Boolean value) {
            this.ready = value;
            return this;
        }

        /**
         * Required, non-null {@code models}: All cached source candidates followed by registered candidates, in stable
         * source order. Membership identifies merge survivors before selection policy; category indices identify
         * admitted entries.
         */
        public Builder models(List<ModelSelectionCatalogEntry> value) {
            this.models = value;
            return this;
        }

        /**
         * Required, non-null {@code available}: Available standard model indices into models, in runtime preference
         * order.
         */
        public Builder available(List<Long> value) {
            this.available = value;
            return this;
        }

        /**
         * Required, non-null {@code customModels}: Available custom model indices into models.
         */
        public Builder customModels(List<Long> value) {
            this.customModels = value;
            return this;
        }

        /**
         * Required, non-null {@code invalidCustomModels}: Invalid custom model indices into models.
         */
        public Builder invalidCustomModels(List<Long> value) {
            this.invalidCustomModels = value;
            return this;
        }

        /**
         * Required, non-null {@code policyBlocked}: Models that require enablement or administrator policy changes.
         */
        public Builder policyBlocked(List<ModelSelectionCatalogUnavailable> value) {
            this.policyBlocked = value;
            return this;
        }

        /**
         * Required, non-null {@code subscriptionUnavailable}: Models unavailable under the current subscription.
         */
        public Builder subscriptionUnavailable(List<ModelSelectionCatalogUnavailable> value) {
            this.subscriptionUnavailable = value;
            return this;
        }

        /**
         * Optional {@code defaultModelId}: Runtime catalog default identity, independent of the current selection.
         */
        public Builder defaultModelId(String value) {
            this.defaultModelId = value;
            return this;
        }

        /**
         * Optional {@code managedModelId}: Managed model identity after catalog alias resolution.
         */
        public Builder managedModelId(String value) {
            this.managedModelId = value;
            return this;
        }

        /**
         * Required, non-null {@code tokenBasedBilling}: Whether the account uses token billing.
         */
        public Builder tokenBasedBilling(Boolean value) {
            this.tokenBasedBilling = value;
            return this;
        }

        /**
         * Required, non-null {@code billingIdentity}: Authenticated billing identity, unknown for offline or
         * provider-only sessions.
         */
        public Builder billingIdentity(ModelSelectionBillingIdentity value) {
            this.billingIdentity = value;
            return this;
        }

        /**
         * Required, non-null {@code canUpgradePlan}: Whether this account can upgrade its subscription.
         */
        public Builder canUpgradePlan(Boolean value) {
            this.canUpgradePlan = value;
            return this;
        }

        /**
         * Required, non-null {@code planTier}: Normalized account plan tier.
         */
        public Builder planTier(String value) {
            this.planTier = value;
            return this;
        }

        /**
         * Optional {@code settingsLink}: Account settings URL, without credentials.
         */
        public Builder settingsLink(String value) {
            this.settingsLink = value;
            return this;
        }

        /**
         * Required, non-null {@code autoAvailable}: Whether Auto is available under the current cached account and
         * catalog facts.
         */
        public Builder autoAvailable(Boolean value) {
            this.autoAvailable = value;
            return this;
        }

        /**
         * Optional {@code autoDiscountPercent}: Live resolved discount, or catalog hint only before live billing
         * resolves.
         */
        public Builder autoDiscountPercent(Double value) {
            this.autoDiscountPercent = value;
            return this;
        }

        /**
         * Required, non-null {@code dynamicAutoTiers}: Whether the runtime permits dynamic Auto tiers.
         */
        public Builder dynamicAutoTiers(Boolean value) {
            this.dynamicAutoTiers = value;
            return this;
        }

        /**
         * Optional {@code autoTierMetadata}: Cached service Auto tiers, when discovery supplied them.
         */
        public Builder autoTierMetadata(AutoTierMetadata value) {
            this.autoTierMetadata = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelSelectionCatalog build() {
            return new ModelSelectionCatalog(WireJson.required(ready, "ready"), WireJson.required(models, "models"), WireJson.required(available, "available"),
                    WireJson.required(customModels, "customModels"), WireJson.required(invalidCustomModels, "invalidCustomModels"), WireJson.required(policyBlocked, "policyBlocked"),
                    WireJson.required(subscriptionUnavailable, "subscriptionUnavailable"), defaultModelId, managedModelId, WireJson.required(tokenBasedBilling, "tokenBasedBilling"),
                    WireJson.required(billingIdentity, "billingIdentity"), WireJson.required(canUpgradePlan, "canUpgradePlan"), WireJson.required(planTier, "planTier"), settingsLink,
                    WireJson.required(autoAvailable, "autoAvailable"), autoDiscountPercent, WireJson.required(dynamicAutoTiers, "dynamicAutoTiers"), autoTierMetadata);
        }
    }
}

/**
 * Runtime policy for one cached catalog entry.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelSelectionCatalogEntry(
    /** Raw model metadata, using the catalog's capability and billing field names.
This contains catalog data only, never authentication or session state. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("metadata") Object metadata,
    /** Whether this source participates after catalog exclusions and registered-model deduplication.
This precedes selection exclusions and allowed-model policy. */
    @JsonProperty("includedInCatalog") Boolean includedInCatalog,
    /** Whether this entry survives selection exclusions and runtime allowed-model policy before categorization. */
    @JsonProperty("admitted") Boolean admitted,
    /** Model identity. */
    @JsonProperty("modelId") String modelId,
    /** Provider identity, when the catalog qualifies the model. */
    @JsonProperty("providerId") String providerId,
    /** Premium-request multiplier for this exact catalog entry. */
    @JsonProperty("multiplier") Double multiplier,
    /** Whether runtime policy requires user enablement for this catalog entry. */
    @JsonProperty("needsEnablement") Boolean needsEnablement,
    /** Entitled reasoning choices, empty when the runtime controls reasoning per turn. */
    @JsonProperty("reasoningEfforts") List<String> reasoningEfforts,
    /** Default reasoning effort, when a reasoning choice exists. */
    @JsonProperty("defaultReasoningEffort") String defaultReasoningEffort,
    /** Runtime reasoning control kind: reasoning or effort. */
    @JsonProperty("reasoningPickerType") String reasoningPickerType,
    /** Whether this identity routes to a concrete model per turn. */
    @JsonProperty("routing") Boolean routing,
    /** Whether this identity executes a Fusion workflow. */
    @JsonProperty("fusion") Boolean fusion,
    /** Whether default-context pricing may include the one-hour cache write price. */
    @JsonProperty("showOneHourCacheWritePriceDefault") Boolean showOneHourCacheWritePriceDefault,
    /** Whether long-context pricing may include the one-hour cache write price. */
    @JsonProperty("showOneHourCacheWritePriceLong") Boolean showOneHourCacheWritePriceLong
) {

    /**
     * {@return a new builder requiring calls to {@code metadata, includedInCatalog, admitted, modelId, multiplier,
     * needsEnablement, reasoningEfforts, reasoningPickerType, routing, fusion, showOneHourCacheWritePriceDefault,
     * showOneHourCacheWritePriceLong}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Object metadata;
        private boolean $presence0;
        private Boolean includedInCatalog;
        private Boolean admitted;
        private String modelId;
        private String providerId;
        private Double multiplier;
        private Boolean needsEnablement;
        private List<String> reasoningEfforts;
        private String defaultReasoningEffort;
        private String reasoningPickerType;
        private Boolean routing;
        private Boolean fusion;
        private Boolean showOneHourCacheWritePriceDefault;
        private Boolean showOneHourCacheWritePriceLong;

        /**
         * Must call this setter for {@code metadata}, even if null: Raw model metadata, using the catalog's capability
         * and billing field names. This contains catalog data only, never authentication or session state.
         */
        public Builder metadata(Object value) {
            this.metadata = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Required, non-null {@code includedInCatalog}: Whether this source participates after catalog exclusions and
         * registered-model deduplication. This precedes selection exclusions and allowed-model policy.
         */
        public Builder includedInCatalog(Boolean value) {
            this.includedInCatalog = value;
            return this;
        }

        /**
         * Required, non-null {@code admitted}: Whether this entry survives selection exclusions and runtime
         * allowed-model policy before categorization.
         */
        public Builder admitted(Boolean value) {
            this.admitted = value;
            return this;
        }

        /**
         * Required, non-null {@code modelId}: Model identity.
         */
        public Builder modelId(String value) {
            this.modelId = value;
            return this;
        }

        /**
         * Optional {@code providerId}: Provider identity, when the catalog qualifies the model.
         */
        public Builder providerId(String value) {
            this.providerId = value;
            return this;
        }

        /**
         * Required, non-null {@code multiplier}: Premium-request multiplier for this exact catalog entry.
         */
        public Builder multiplier(Double value) {
            this.multiplier = value;
            return this;
        }

        /**
         * Required, non-null {@code needsEnablement}: Whether runtime policy requires user enablement for this catalog
         * entry.
         */
        public Builder needsEnablement(Boolean value) {
            this.needsEnablement = value;
            return this;
        }

        /**
         * Required, non-null {@code reasoningEfforts}: Entitled reasoning choices, empty when the runtime controls
         * reasoning per turn.
         */
        public Builder reasoningEfforts(List<String> value) {
            this.reasoningEfforts = value;
            return this;
        }

        /**
         * Optional {@code defaultReasoningEffort}: Default reasoning effort, when a reasoning choice exists.
         */
        public Builder defaultReasoningEffort(String value) {
            this.defaultReasoningEffort = value;
            return this;
        }

        /**
         * Required, non-null {@code reasoningPickerType}: Runtime reasoning control kind: reasoning or effort.
         */
        public Builder reasoningPickerType(String value) {
            this.reasoningPickerType = value;
            return this;
        }

        /**
         * Required, non-null {@code routing}: Whether this identity routes to a concrete model per turn.
         */
        public Builder routing(Boolean value) {
            this.routing = value;
            return this;
        }

        /**
         * Required, non-null {@code fusion}: Whether this identity executes a Fusion workflow.
         */
        public Builder fusion(Boolean value) {
            this.fusion = value;
            return this;
        }

        /**
         * Required, non-null {@code showOneHourCacheWritePriceDefault}: Whether default-context pricing may include the
         * one-hour cache write price.
         */
        public Builder showOneHourCacheWritePriceDefault(Boolean value) {
            this.showOneHourCacheWritePriceDefault = value;
            return this;
        }

        /**
         * Required, non-null {@code showOneHourCacheWritePriceLong}: Whether long-context pricing may include the
         * one-hour cache write price.
         */
        public Builder showOneHourCacheWritePriceLong(Boolean value) {
            this.showOneHourCacheWritePriceLong = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelSelectionCatalogEntry build() {
            return new ModelSelectionCatalogEntry(WireJson.required(metadata, "metadata", $presence0), WireJson.required(includedInCatalog, "includedInCatalog"),
                    WireJson.required(admitted, "admitted"), WireJson.required(modelId, "modelId"), providerId, WireJson.required(multiplier, "multiplier"),
                    WireJson.required(needsEnablement, "needsEnablement"), WireJson.required(reasoningEfforts, "reasoningEfforts"), defaultReasoningEffort,
                    WireJson.required(reasoningPickerType, "reasoningPickerType"), WireJson.required(routing, "routing"), WireJson.required(fusion, "fusion"),
                    WireJson.required(showOneHourCacheWritePriceDefault, "showOneHourCacheWritePriceDefault"), WireJson.required(showOneHourCacheWritePriceLong, "showOneHourCacheWritePriceLong"));
        }
    }
}

/**
 * Runtime categorization for an unavailable model, including absent catalog identities.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelSelectionCatalogUnavailable(
    /** Source index into models, omitted for synthetic subscription entries. */
    @JsonProperty("catalogIndex") Long catalogIndex,
    /** Model identity. */
    @JsonProperty("id") String id,
    /** Catalog name, or the built-in identity when no catalog entry exists. */
    @JsonProperty("name") String name,
    /** Runtime availability reason. */
    @JsonProperty("reason") String reason,
    /** Runtime policy reason description. */
    @JsonProperty("reasonLabel") String reasonLabel,
    /** Premium-request multiplier. */
    @JsonProperty("multiplier") Double multiplier,
    /** Token billing price category, when known. */
    @JsonProperty("priceCategory") String priceCategory
) {

    /** {@return a new builder requiring calls to {@code id, name, reason, reasonLabel, multiplier}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Long catalogIndex;
        private String id;
        private String name;
        private String reason;
        private String reasonLabel;
        private Double multiplier;
        private String priceCategory;

        /**
         * Optional {@code catalogIndex}: Source index into models, omitted for synthetic subscription entries.
         */
        public Builder catalogIndex(Long value) {
            this.catalogIndex = value;
            return this;
        }

        /**
         * Required, non-null {@code id}: Model identity.
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Catalog name, or the built-in identity when no catalog entry exists.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required, non-null {@code reason}: Runtime availability reason.
         */
        public Builder reason(String value) {
            this.reason = value;
            return this;
        }

        /**
         * Required, non-null {@code reasonLabel}: Runtime policy reason description.
         */
        public Builder reasonLabel(String value) {
            this.reasonLabel = value;
            return this;
        }

        /**
         * Required, non-null {@code multiplier}: Premium-request multiplier.
         */
        public Builder multiplier(Double value) {
            this.multiplier = value;
            return this;
        }

        /**
         * Optional {@code priceCategory}: Token billing price category, when known.
         */
        public Builder priceCategory(String value) {
            this.priceCategory = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelSelectionCatalogUnavailable build() {
            return new ModelSelectionCatalogUnavailable(catalogIndex, WireJson.required(id, "id"), WireJson.required(name, "name"), WireJson.required(reason, "reason"),
                    WireJson.required(reasonLabel, "reasonLabel"), WireJson.required(multiplier, "multiplier"), priceCategory);
        }
    }
}

/**
 * The session's model selection and the display facts derived from it.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelStatus(
    /** False while the session's model catalog is not loaded yet. */
    @JsonProperty("ready") Boolean ready,
    /** Error text when a configured provider offers no supported model. */
    @JsonProperty("missingModelMessage") String missingModelMessage,
    /** Selected model identifier. */
    @JsonProperty("selectedModel") String selectedModel,
    /** Provider of the selected model. */
    @JsonProperty("selectedProviderId") String selectedProviderId,
    /** Whether the selected model is Auto. */
    @JsonProperty("isAuto") Boolean isAuto,
    /** Committed Auto tier. Omitted for provider-default routing. */
    @JsonProperty("autoTier") String autoTier,
    /** Requested Auto tier that a later turn commits. */
    @JsonProperty("pendingAutoTier") String pendingAutoTier,
    /** Reasoning effort of the selection. */
    @JsonProperty("reasoningEffort") String reasoningEffort,
    /** Context tier of the selection. */
    @JsonProperty("contextTier") String contextTier,
    /** Model label for a status line, empty when no model is selected. */
    @JsonProperty("modelDisplay") String modelDisplay,
    /** One-time warning when the requested model was replaced. */
    @JsonProperty("fallbackMessage") String fallbackMessage,
    /** One-time warning when the requested reasoning effort was rejected. */
    @JsonProperty("invalidReasoningEffortMessage") String invalidReasoningEffortMessage,
    /** Model that Auto routed to. */
    @JsonProperty("autoModeResolvedModel") String autoModeResolvedModel,
    /** Rounded Auto discount percent from live billing. */
    @JsonProperty("autoModeDiscountPercent") Double autoModeDiscountPercent,
    /** Unrounded fractional Auto discount from live billing, never a catalog fallback. */
    @JsonProperty("autoModeDiscountRate") Double autoModeDiscountRate,
    /** Whether live Auto billing resolved for the current account, also without a discount. */
    @JsonProperty("autoModeDiscountResolved") Boolean autoModeDiscountResolved,
    /** Fingerprint of the billing account, stable across token refreshes. */
    @JsonProperty("autoModeBillingAuthIdentity") String autoModeBillingAuthIdentity,
    /** Whether the Auto billing lookup failed. */
    @JsonProperty("autoModeDiscountLookupFailed") Boolean autoModeDiscountLookupFailed,
    /** Whether the account can select Auto. */
    @JsonProperty("autoModeAvailable") Boolean autoModeAvailable
) {

    /**
     * {@return a new builder requiring calls to {@code ready, isAuto, modelDisplay, autoModeDiscountResolved,
     * autoModeDiscountLookupFailed, autoModeAvailable}}
     */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean ready;
        private String missingModelMessage;
        private String selectedModel;
        private String selectedProviderId;
        private Boolean isAuto;
        private String autoTier;
        private String pendingAutoTier;
        private String reasoningEffort;
        private String contextTier;
        private String modelDisplay;
        private String fallbackMessage;
        private String invalidReasoningEffortMessage;
        private String autoModeResolvedModel;
        private Double autoModeDiscountPercent;
        private Double autoModeDiscountRate;
        private Boolean autoModeDiscountResolved;
        private String autoModeBillingAuthIdentity;
        private Boolean autoModeDiscountLookupFailed;
        private Boolean autoModeAvailable;

        /**
         * Required, non-null {@code ready}: False while the session's model catalog is not loaded yet.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ready(Boolean value) {
            this.ready = value;
            return this;
        }

        /**
         * Optional {@code missingModelMessage}: Error text when a configured provider offers no supported model.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder missingModelMessage(String value) {
            this.missingModelMessage = value;
            return this;
        }

        /**
         * Optional {@code selectedModel}: Selected model identifier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder selectedModel(String value) {
            this.selectedModel = value;
            return this;
        }

        /**
         * Optional {@code selectedProviderId}: Provider of the selected model.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder selectedProviderId(String value) {
            this.selectedProviderId = value;
            return this;
        }

        /**
         * Required, non-null {@code isAuto}: Whether the selected model is Auto.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isAuto(Boolean value) {
            this.isAuto = value;
            return this;
        }

        /**
         * Optional {@code autoTier}: Committed Auto tier. Omitted for provider-default routing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoTier(String value) {
            this.autoTier = value;
            return this;
        }

        /**
         * Optional {@code pendingAutoTier}: Requested Auto tier that a later turn commits.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder pendingAutoTier(String value) {
            this.pendingAutoTier = value;
            return this;
        }

        /**
         * Optional {@code reasoningEffort}: Reasoning effort of the selection.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder reasoningEffort(String value) {
            this.reasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code contextTier}: Context tier of the selection.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder contextTier(String value) {
            this.contextTier = value;
            return this;
        }

        /**
         * Required, non-null {@code modelDisplay}: Model label for a status line, empty when no model is selected.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder modelDisplay(String value) {
            this.modelDisplay = value;
            return this;
        }

        /**
         * Optional {@code fallbackMessage}: One-time warning when the requested model was replaced.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder fallbackMessage(String value) {
            this.fallbackMessage = value;
            return this;
        }

        /**
         * Optional {@code invalidReasoningEffortMessage}: One-time warning when the requested reasoning effort was
         * rejected.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder invalidReasoningEffortMessage(String value) {
            this.invalidReasoningEffortMessage = value;
            return this;
        }

        /**
         * Optional {@code autoModeResolvedModel}: Model that Auto routed to.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoModeResolvedModel(String value) {
            this.autoModeResolvedModel = value;
            return this;
        }

        /**
         * Optional {@code autoModeDiscountPercent}: Rounded Auto discount percent from live billing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoModeDiscountPercent(Double value) {
            this.autoModeDiscountPercent = value;
            return this;
        }

        /**
         * Optional {@code autoModeDiscountRate}: Unrounded fractional Auto discount from live billing, never a catalog
         * fallback.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoModeDiscountRate(Double value) {
            this.autoModeDiscountRate = value;
            return this;
        }

        /**
         * Required, non-null {@code autoModeDiscountResolved}: Whether live Auto billing resolved for the current
         * account, also without a discount.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoModeDiscountResolved(Boolean value) {
            this.autoModeDiscountResolved = value;
            return this;
        }

        /**
         * Optional {@code autoModeBillingAuthIdentity}: Fingerprint of the billing account, stable across token
         * refreshes.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoModeBillingAuthIdentity(String value) {
            this.autoModeBillingAuthIdentity = value;
            return this;
        }

        /**
         * Required, non-null {@code autoModeDiscountLookupFailed}: Whether the Auto billing lookup failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoModeDiscountLookupFailed(Boolean value) {
            this.autoModeDiscountLookupFailed = value;
            return this;
        }

        /**
         * Required, non-null {@code autoModeAvailable}: Whether the account can select Auto.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoModeAvailable(Boolean value) {
            this.autoModeAvailable = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelStatus build() {
            return new ModelStatus(WireJson.required(ready, "ready"), missingModelMessage, selectedModel, selectedProviderId, WireJson.required(isAuto, "isAuto"), autoTier, pendingAutoTier,
                    reasoningEffort, contextTier, WireJson.required(modelDisplay, "modelDisplay"), fallbackMessage, invalidReasoningEffortMessage, autoModeResolvedModel, autoModeDiscountPercent,
                    autoModeDiscountRate, WireJson.required(autoModeDiscountResolved, "autoModeDiscountResolved"), autoModeBillingAuthIdentity,
                    WireJson.required(autoModeDiscountLookupFailed, "autoModeDiscountLookupFailed"), WireJson.required(autoModeAvailable, "autoModeAvailable"));
        }
    }
}

/**
 * Repository restrictions without the session's separate host allowlist.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RepositoryAllowedModelPolicy(
    /** Allowed model identifier patterns. */
    @JsonProperty("globs") List<String> globs,
    /** Replacement for a restricted model, when the policy specifies one. */
    @JsonProperty("fallbackModel") String fallbackModel,
    /** Policy origin: default, local, or empty. */
    @JsonProperty("source") String source,
    /** Runtime display label for the policy origin. */
    @JsonProperty("sourceLabel") String sourceLabel
) {

    /** {@return a new builder requiring calls to {@code globs, source, sourceLabel}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private List<String> globs;
        private String fallbackModel;
        private String source;
        private String sourceLabel;

        /**
         * Required, non-null {@code globs}: Allowed model identifier patterns.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder globs(List<String> value) {
            this.globs = value;
            return this;
        }

        /**
         * Optional {@code fallbackModel}: Replacement for a restricted model, when the policy specifies one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder fallbackModel(String value) {
            this.fallbackModel = value;
            return this;
        }

        /**
         * Required, non-null {@code source}: Policy origin: default, local, or empty.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder source(String value) {
            this.source = value;
            return this;
        }

        /**
         * Required, non-null {@code sourceLabel}: Runtime display label for the policy origin.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sourceLabel(String value) {
            this.sourceLabel = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RepositoryAllowedModelPolicy build() {
            return new RepositoryAllowedModelPolicy(WireJson.required(globs, "globs"), fallbackModel, WireJson.required(source, "source"), WireJson.required(sourceLabel, "sourceLabel"));
        }
    }
}

/**
 * Request parameters for the {@code session.model.applyRequestedSessionLimits} RPC method.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelApplyRequestedSessionLimitsParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** AI-credit limit the host requested for this resume. */
    @JsonProperty("maxAiCredits") Double maxAiCredits
) {

    /** {@return a new builder requiring calls to {@code maxAiCredits}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private Double maxAiCredits;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code maxAiCredits}: AI-credit limit the host requested for this resume.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder maxAiCredits(Double value) {
            this.maxAiCredits = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionModelApplyRequestedSessionLimitsParams build() {
            return new SessionModelApplyRequestedSessionLimitsParams(sessionId, WireJson.required(maxAiCredits, "maxAiCredits"));
        }
    }
}

/**
 * Managed, repository, and CLI model overrides to overlay onto the session at startup.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelApplyStartupOverlayParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Model required by device-managed policy, when configured. */
    @JsonProperty("deviceManagedModel") String deviceManagedModel,
    /** Model required by server-managed policy, when configured. */
    @JsonProperty("serverManagedModel") String serverManagedModel,
    /** Startup default model from the enterprise policy helper, when configured. Weakest of the managed sources: it applies only when neither device nor server policy names a model, and an explicit user selection still wins. */
    @JsonProperty("policyHelperModel") String policyHelperModel,
    /** Composed managed startup mode. Used only when a managed model is present. */
    @JsonProperty("modelDefaultMode") String modelDefaultMode,
    /** The CLI's explicitly saved personal default, not its current session model. */
    @JsonProperty("savedModel") String savedModel,
    /** The provider of the saved personal default, if one was specified. */
    @JsonProperty("savedModelProviderId") String savedModelProviderId,
    /** Effective default Auto routing preference from user and managed settings. Applies only to fresh sessions and never replaces a per-session selection. */
    @JsonProperty("autoTier") AutoTier autoTier,
    /** Model selected by repository settings, when configured. */
    @JsonProperty("repoModel") String repoModel,
    /** Provider owning the repository-selected model. Omitted repository provider identity retains legacy bare-model behavior. */
    @JsonProperty("repoModelProviderId") String repoModelProviderId,
    /** Reasoning effort selected by repository settings, when configured. */
    @JsonProperty("repoReasoningEffort") String repoReasoningEffort,
    /** Context tier selected by repository settings, when configured. */
    @JsonProperty("repoContextTier") String repoContextTier,
    /** Auto routing preference selected by repository settings, when configured. Applied only when the overlay selects the Auto model; beside a concrete model it stays dormant. */
    @JsonProperty("repoAutoTier") String repoAutoTier,
    /** Model explicitly selected by the CLI, when provided. */
    @JsonProperty("cliModel") String cliModel,
    /** Whether the overlay is being applied while resuming a deferred session. */
    @JsonProperty("deferredResume") Boolean deferredResume,
    /** Whether the account's startup model policy is still pending. The overlay then seeds only the Auto routing preference and leaves the model decision to a later overlay. */
    @JsonProperty("startupModelPolicyPending") Boolean startupModelPolicyPending,
    /** Reasoning effort paired with the effective organization-managed model. Applies only when that concrete managed model is selected; it is ignored for Auto and for CLI, resume, or user overrides. */
    @JsonProperty("managedReasoningEffort") String managedReasoningEffort,
    /** Context tier paired with the effective organization-managed model. Applies only when that concrete managed model is selected; it is ignored for Auto and for CLI, resume, or user overrides. */
    @JsonProperty("managedContextTier") String managedContextTier
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String deviceManagedModel;
        private String serverManagedModel;
        private String policyHelperModel;
        private String modelDefaultMode;
        private String savedModel;
        private String savedModelProviderId;
        private AutoTier autoTier;
        private String repoModel;
        private String repoModelProviderId;
        private String repoReasoningEffort;
        private String repoContextTier;
        private String repoAutoTier;
        private String cliModel;
        private Boolean deferredResume;
        private Boolean startupModelPolicyPending;
        private String managedReasoningEffort;
        private String managedContextTier;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code deviceManagedModel}: Model required by device-managed policy, when configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder deviceManagedModel(String value) {
            this.deviceManagedModel = value;
            return this;
        }

        /**
         * Optional {@code serverManagedModel}: Model required by server-managed policy, when configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder serverManagedModel(String value) {
            this.serverManagedModel = value;
            return this;
        }

        /**
         * Optional {@code policyHelperModel}: Startup default model from the enterprise policy helper, when configured.
         * Weakest of the managed sources: it applies only when neither device nor server policy names a model, and an
         * explicit user selection still wins.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder policyHelperModel(String value) {
            this.policyHelperModel = value;
            return this;
        }

        /**
         * Optional {@code modelDefaultMode}: Composed managed startup mode. Used only when a managed model is present.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder modelDefaultMode(String value) {
            this.modelDefaultMode = value;
            return this;
        }

        /**
         * Optional {@code savedModel}: The CLI's explicitly saved personal default, not its current session model.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder savedModel(String value) {
            this.savedModel = value;
            return this;
        }

        /**
         * Optional {@code savedModelProviderId}: The provider of the saved personal default, if one was specified.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder savedModelProviderId(String value) {
            this.savedModelProviderId = value;
            return this;
        }

        /**
         * Optional {@code autoTier}: Effective default Auto routing preference from user and managed settings. Applies
         * only to fresh sessions and never replaces a per-session selection.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoTier(AutoTier value) {
            this.autoTier = value;
            return this;
        }

        /**
         * Optional {@code repoModel}: Model selected by repository settings, when configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repoModel(String value) {
            this.repoModel = value;
            return this;
        }

        /**
         * Optional {@code repoModelProviderId}: Provider owning the repository-selected model. Omitted repository
         * provider identity retains legacy bare-model behavior.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repoModelProviderId(String value) {
            this.repoModelProviderId = value;
            return this;
        }

        /**
         * Optional {@code repoReasoningEffort}: Reasoning effort selected by repository settings, when configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repoReasoningEffort(String value) {
            this.repoReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code repoContextTier}: Context tier selected by repository settings, when configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repoContextTier(String value) {
            this.repoContextTier = value;
            return this;
        }

        /**
         * Optional {@code repoAutoTier}: Auto routing preference selected by repository settings, when configured.
         * Applied only when the overlay selects the Auto model; beside a concrete model it stays dormant.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repoAutoTier(String value) {
            this.repoAutoTier = value;
            return this;
        }

        /**
         * Optional {@code cliModel}: Model explicitly selected by the CLI, when provided.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliModel(String value) {
            this.cliModel = value;
            return this;
        }

        /**
         * Optional {@code deferredResume}: Whether the overlay is being applied while resuming a deferred session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder deferredResume(Boolean value) {
            this.deferredResume = value;
            return this;
        }

        /**
         * Optional {@code startupModelPolicyPending}: Whether the account's startup model policy is still pending. The
         * overlay then seeds only the Auto routing preference and leaves the model decision to a later overlay.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder startupModelPolicyPending(Boolean value) {
            this.startupModelPolicyPending = value;
            return this;
        }

        /**
         * Optional {@code managedReasoningEffort}: Reasoning effort paired with the effective organization-managed
         * model. Applies only when that concrete managed model is selected; it is ignored for Auto and for CLI, resume,
         * or user overrides.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder managedReasoningEffort(String value) {
            this.managedReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code managedContextTier}: Context tier paired with the effective organization-managed model.
         * Applies only when that concrete managed model is selected; it is ignored for Auto and for CLI, resume, or
         * user overrides.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder managedContextTier(String value) {
            this.managedContextTier = value;
            return this;
        }

        /** {@return a new record} */
        public SessionModelApplyStartupOverlayParams build() {
            return new SessionModelApplyStartupOverlayParams(sessionId, deviceManagedModel, serverManagedModel, policyHelperModel, modelDefaultMode, savedModel, savedModelProviderId, autoTier,
                    repoModel, repoModelProviderId, repoReasoningEffort, repoContextTier, repoAutoTier, cliModel, deferredResume, startupModelPolicyPending, managedReasoningEffort,
                    managedContextTier);
        }
    }
}

/**
 * Request parameters for the {@code session.model.clearStartupSeed} RPC method.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelClearStartupSeedParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    @JsonProperty("expectedModel") String expectedModel,
    /** Provider captured with the startup seed; omission matches only an unqualified seed. */
    @JsonProperty("expectedProviderId") String expectedProviderId,
    /** Session-scoped default-model assignment. When present, the runtime first installs the
session's standard model inputs (`expectedModel` as the saved settings model, plus
`configProviderId`, `isStaff` and `gptDefaultModelEnabled`) and then clears the seed, so the
clear never resolves against empty inputs. The install happens even when the seed is kept. */
    @JsonProperty("sessionModelOverride") String sessionModelOverride,
    /** Saved settings provider installed with `sessionModelOverride`; ignored without it. */
    @JsonProperty("configProviderId") String configProviderId,
    /** Staff flag installed with `sessionModelOverride`; omission means false. */
    @JsonProperty("isStaff") Boolean isStaff,
    /** GPT default-model experiment flag installed with `sessionModelOverride`; omission means false. */
    @JsonProperty("gptDefaultModelEnabled") Boolean gptDefaultModelEnabled
) {

    /** {@return a new builder requiring calls to {@code expectedModel}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String expectedModel;
        private String expectedProviderId;
        private String sessionModelOverride;
        private String configProviderId;
        private Boolean isStaff;
        private Boolean gptDefaultModelEnabled;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code expectedModel}.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder expectedModel(String value) {
            this.expectedModel = value;
            return this;
        }

        /**
         * Optional {@code expectedProviderId}: Provider captured with the startup seed; omission matches only an
         * unqualified seed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder expectedProviderId(String value) {
            this.expectedProviderId = value;
            return this;
        }

        /**
         * Optional {@code sessionModelOverride}: Session-scoped default-model assignment. When present, the runtime
         * first installs the session's standard model inputs (`expectedModel` as the saved settings model, plus
         * `configProviderId`, `isStaff` and `gptDefaultModelEnabled`) and then clears the seed, so the clear never
         * resolves against empty inputs. The install happens even when the seed is kept.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionModelOverride(String value) {
            this.sessionModelOverride = value;
            return this;
        }

        /**
         * Optional {@code configProviderId}: Saved settings provider installed with `sessionModelOverride`; ignored
         * without it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configProviderId(String value) {
            this.configProviderId = value;
            return this;
        }

        /**
         * Optional {@code isStaff}: Staff flag installed with `sessionModelOverride`; omission means false.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isStaff(Boolean value) {
            this.isStaff = value;
            return this;
        }

        /**
         * Optional {@code gptDefaultModelEnabled}: GPT default-model experiment flag installed with
         * `sessionModelOverride`; omission means false.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder gptDefaultModelEnabled(Boolean value) {
            this.gptDefaultModelEnabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionModelClearStartupSeedParams build() {
            return new SessionModelClearStartupSeedParams(sessionId, WireJson.required(expectedModel, "expectedModel"), expectedProviderId, sessionModelOverride, configProviderId, isStaff,
                    gptDefaultModelEnabled);
        }
    }
}

/**
 * Options for the client's session-authenticated description catalog.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelDescribeClientCatalogParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Bypass the existing catalog cache. The default is false. */
    @JsonProperty("skipCache") Boolean skipCache
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private Boolean skipCache;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code skipCache}: Bypass the existing catalog cache. The default is false.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder skipCache(Boolean value) {
            this.skipCache = value;
            return this;
        }

        /** {@return a new record} */
        public SessionModelDescribeClientCatalogParams build() {
            return new SessionModelDescribeClientCatalogParams(sessionId, skipCache);
        }
    }
}

/**
 * A serialized provider error from a failed model-catalog request.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelDescribeLoadErrorParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Provider error JSON, when the catalog supplied structured error details. */
    @JsonProperty("wireErrorJson") String wireErrorJson
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String wireErrorJson;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code wireErrorJson}: Provider error JSON, when the catalog supplied structured error details.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder wireErrorJson(String value) {
            this.wireErrorJson = value;
            return this;
        }

        /** {@return a new record} */
        public SessionModelDescribeLoadErrorParams build() {
            return new SessionModelDescribeLoadErrorParams(sessionId, wireErrorJson);
        }
    }
}

/**
 * A model whose organization policy the user asks to enable.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelEnablePolicyParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Catalog model identifier. */
    @JsonProperty("modelId") String modelId
) {

    /** {@return a new builder requiring calls to {@code modelId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String modelId;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code modelId}: Catalog model identifier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder modelId(String value) {
            this.modelId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionModelEnablePolicyParams build() {
            return new SessionModelEnablePolicyParams(sessionId, WireJson.required(modelId, "modelId"));
        }
    }
}

/**
 * Conversation and changes for a utility-model branch slug.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelGenerateBranchSlugParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Conversation messages in their original order. */
    @JsonProperty("conversation") List<String> conversation,
    /** Summary of the changes the branch will contain. */
    @JsonProperty("changeSummary") String changeSummary,
    /** Original task, when available. */
    @JsonProperty("taskPrompt") String taskPrompt,
    /** Prefix for the established derived-name fallback. */
    @JsonProperty("fallbackPrefix") String fallbackPrefix
) {

    /** {@return a new builder requiring calls to {@code conversation, changeSummary, fallbackPrefix}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private List<String> conversation;
        private String changeSummary;
        private String taskPrompt;
        private String fallbackPrefix;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code conversation}: Conversation messages in their original order.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder conversation(List<String> value) {
            this.conversation = value;
            return this;
        }

        /**
         * Required, non-null {@code changeSummary}: Summary of the changes the branch will contain.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder changeSummary(String value) {
            this.changeSummary = value;
            return this;
        }

        /**
         * Optional {@code taskPrompt}: Original task, when available.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskPrompt(String value) {
            this.taskPrompt = value;
            return this;
        }

        /**
         * Required, non-null {@code fallbackPrefix}: Prefix for the established derived-name fallback.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder fallbackPrefix(String value) {
            this.fallbackPrefix = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionModelGenerateBranchSlugParams build() {
            return new SessionModelGenerateBranchSlugParams(sessionId, WireJson.required(conversation, "conversation"), WireJson.required(changeSummary, "changeSummary"), taskPrompt,
                    WireJson.required(fallbackPrefix, "fallbackPrefix"));
        }
    }
}

/**
 * Provider context for a session's initial reasoning effort.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelGetProviderReasoningDefaultParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Whether the host configured a custom provider. */
    @JsonProperty("providerConfigured") Boolean providerConfigured,
    /** Whether alternate providers are enabled. */
    @JsonProperty("altProvidersEnabled") Boolean altProvidersEnabled,
    /** The host's alternate agent model setting. */
    @JsonProperty("agentModel") String agentModel,
    /** The model family selected by the host's merged settings. */
    @JsonProperty("modelFamily") String modelFamily
) {

    /** {@return a new builder requiring calls to {@code providerConfigured, altProvidersEnabled}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private Boolean providerConfigured;
        private Boolean altProvidersEnabled;
        private String agentModel;
        private String modelFamily;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code providerConfigured}: Whether the host configured a custom provider.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder providerConfigured(Boolean value) {
            this.providerConfigured = value;
            return this;
        }

        /**
         * Required, non-null {@code altProvidersEnabled}: Whether alternate providers are enabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder altProvidersEnabled(Boolean value) {
            this.altProvidersEnabled = value;
            return this;
        }

        /**
         * Optional {@code agentModel}: The host's alternate agent model setting.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder agentModel(String value) {
            this.agentModel = value;
            return this;
        }

        /**
         * Optional {@code modelFamily}: The model family selected by the host's merged settings.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder modelFamily(String value) {
            this.modelFamily = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionModelGetProviderReasoningDefaultParams build() {
            return new SessionModelGetProviderReasoningDefaultParams(sessionId, WireJson.required(providerConfigured, "providerConfigured"),
                    WireJson.required(altProvidersEnabled, "altProvidersEnabled"), agentModel, modelFamily);
        }
    }
}

/**
 * Directory supplied by a host for a repository policy read.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelGetRepositoryPolicyParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Host directory to inspect. Missing or empty means deny all, not the session directory. */
    @JsonProperty("cwd") String cwd
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String cwd;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code cwd}: Host directory to inspect. Missing or empty means deny all, not the session directory.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /** {@return a new record} */
        public SessionModelGetRepositoryPolicyParams build() {
            return new SessionModelGetRepositoryPolicyParams(sessionId, cwd);
        }
    }
}

/**
 * Exclusions applied to a cache-only selection catalog read.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelGetSelectionCatalogParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Selection exclusions after the cached/registered merge. Bare IDs match all providers.
JSON [providerId, modelId] keys match one provider; null matches no provider. */
    @JsonProperty("excludedModelIds") List<String> excludedModelIds,
    /** Azure registry names excluded from each raw source before the cached/registered merge.
The predicate applies on every read, including newly cached or registered sources. */
    @JsonProperty("excludedAzureRegistries") List<String> excludedAzureRegistries,
    /** Model kinds excluded after merge: fusion and routing. Other values have no effect. */
    @JsonProperty("excludedModelKinds") List<String> excludedModelKinds,
    /** Excludes Fusion identities offered as enabled, visible tiers by dynamic Auto metadata. */
    @JsonProperty("excludeAutoTierModels") Boolean excludeAutoTierModels
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private List<String> excludedModelIds;
        private List<String> excludedAzureRegistries;
        private List<String> excludedModelKinds;
        private Boolean excludeAutoTierModels;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code excludedModelIds}: Selection exclusions after the cached/registered merge. Bare IDs match all
         * providers. JSON [providerId, modelId] keys match one provider; null matches no provider.
         */
        public Builder excludedModelIds(List<String> value) {
            this.excludedModelIds = value;
            return this;
        }

        /**
         * Optional {@code excludedAzureRegistries}: Azure registry names excluded from each raw source before the
         * cached/registered merge. The predicate applies on every read, including newly cached or registered sources.
         */
        public Builder excludedAzureRegistries(List<String> value) {
            this.excludedAzureRegistries = value;
            return this;
        }

        /**
         * Optional {@code excludedModelKinds}: Model kinds excluded after merge: fusion and routing. Other values have
         * no effect.
         */
        public Builder excludedModelKinds(List<String> value) {
            this.excludedModelKinds = value;
            return this;
        }

        /**
         * Optional {@code excludeAutoTierModels}: Excludes Fusion identities offered as enabled, visible tiers by
         * dynamic Auto metadata.
         */
        public Builder excludeAutoTierModels(Boolean value) {
            this.excludeAutoTierModels = value;
            return this;
        }

        /** {@return a new record} */
        public SessionModelGetSelectionCatalogParams build() {
            return new SessionModelGetSelectionCatalogParams(sessionId, excludedModelIds, excludedAzureRegistries, excludedModelKinds, excludeAutoTierModels);
        }
    }
}

/**
 * Presentation options for a model status read.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelGetStatusParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Masks model names that the catalog marks as hidden in streamer mode. */
    @JsonProperty("streamerMode") Boolean streamerMode
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private Boolean streamerMode;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code streamerMode}: Masks model names that the catalog marks as hidden in streamer mode.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder streamerMode(Boolean value) {
            this.streamerMode = value;
            return this;
        }

        /** {@return a new record} */
        public SessionModelGetStatusParams build() {
            return new SessionModelGetStatusParams(sessionId, streamerMode);
        }
    }
}

/**
 * Host settings for the one-time cleanup of a redundant reasoning-summaries setting.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelInitializeReasoningSummariesParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** The host's persisted `showReasoning` user setting, omitted when unset. */
    @JsonProperty("persistedShowReasoning") Boolean persistedShowReasoning,
    /** Settings paths and host environment that select the settings and global state documents. */
    @JsonProperty("settingsContext") ModelPickerSettingsContext settingsContext
) {

    /** {@return a new builder requiring calls to {@code settingsContext}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private Boolean persistedShowReasoning;
        private ModelPickerSettingsContext settingsContext;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code persistedShowReasoning}: The host's persisted `showReasoning` user setting, omitted when
         * unset.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder persistedShowReasoning(Boolean value) {
            this.persistedShowReasoning = value;
            return this;
        }

        /**
         * Required, non-null {@code settingsContext}: Settings paths and host environment that select the settings and
         * global state documents.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder settingsContext(ModelPickerSettingsContext value) {
            this.settingsContext = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionModelInitializeReasoningSummariesParams build() {
            return new SessionModelInitializeReasoningSummariesParams(sessionId, persistedShowReasoning, WireJson.required(settingsContext, "settingsContext"));
        }
    }
}

/**
 * Startup inputs that an interactive host applies once to its own session.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelInitializeSelectionParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Model requested on the command line or restored by the host. */
    @JsonProperty("cliModel") String cliModel,
    /** Reasoning effort requested on the command line. */
    @JsonProperty("cliReasoningEffort") String cliReasoningEffort,
    /** Context tier requested on the command line. */
    @JsonProperty("cliContextTier") String cliContextTier,
    /** Reasoning effort from host settings, used when the session has none. */
    @JsonProperty("fallbackReasoningEffort") String fallbackReasoningEffort,
    /** Context tier from host settings, used when the session has none. */
    @JsonProperty("fallbackContextTier") String fallbackContextTier,
    /** Whether the signed-in user has staff access. */
    @JsonProperty("stateStaff") Boolean stateStaff,
    /** Masks model names that the catalog marks as hidden in streamer mode. */
    @JsonProperty("streamerMode") Boolean streamerMode
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String cliModel;
        private String cliReasoningEffort;
        private String cliContextTier;
        private String fallbackReasoningEffort;
        private String fallbackContextTier;
        private Boolean stateStaff;
        private Boolean streamerMode;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code cliModel}: Model requested on the command line or restored by the host.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliModel(String value) {
            this.cliModel = value;
            return this;
        }

        /**
         * Optional {@code cliReasoningEffort}: Reasoning effort requested on the command line.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliReasoningEffort(String value) {
            this.cliReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code cliContextTier}: Context tier requested on the command line.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliContextTier(String value) {
            this.cliContextTier = value;
            return this;
        }

        /**
         * Optional {@code fallbackReasoningEffort}: Reasoning effort from host settings, used when the session has
         * none.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder fallbackReasoningEffort(String value) {
            this.fallbackReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code fallbackContextTier}: Context tier from host settings, used when the session has none.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder fallbackContextTier(String value) {
            this.fallbackContextTier = value;
            return this;
        }

        /**
         * Optional {@code stateStaff}: Whether the signed-in user has staff access.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder stateStaff(Boolean value) {
            this.stateStaff = value;
            return this;
        }

        /**
         * Optional {@code streamerMode}: Masks model names that the catalog marks as hidden in streamer mode.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder streamerMode(Boolean value) {
            this.streamerMode = value;
            return this;
        }

        /** {@return a new record} */
        public SessionModelInitializeSelectionParams build() {
            return new SessionModelInitializeSelectionParams(sessionId, cliModel, cliReasoningEffort, cliContextTier, fallbackReasoningEffort, fallbackContextTier, stateStaff, streamerMode);
        }
    }
}

/**
 * Input for utility-model prompt refinement without a conversation turn.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelRefinePromptParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Draft text to refine. The runtime does not add it to conversation history. */
    @JsonProperty("text") String text,
    /** Original authenticated local attachment, when the in-process CLI refines an attached draft. */
    @JsonProperty("attachId") Long attachId
) {

    /** {@return a new builder requiring calls to {@code text}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String text;
        private Long attachId;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code text}: Draft text to refine. The runtime does not add it to conversation history.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /**
         * Optional {@code attachId}: Original authenticated local attachment, when the in-process CLI refines an
         * attached draft.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder attachId(Long value) {
            this.attachId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionModelRefinePromptParams build() {
            return new SessionModelRefinePromptParams(sessionId, WireJson.required(text, "text"), attachId);
        }
    }
}

/**
 * Host inputs for resolving the default model without retaining an agent's selection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelResolveDefaultParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Original local attachment, supplied only by the trusted CLI bridge. */
    @JsonProperty("attachId") Long attachId,
    /** Settings paths and host environment, read afresh for this request. */
    @JsonProperty("settingsContext") ModelPickerSettingsContext settingsContext,
    /** Explicit command-line selection, when present. */
    @JsonProperty("cliModel") String cliModel,
    /** The caller's exact catalog snapshot, in its original order.
An unavailable catalog must be an empty array, not a cached session catalog. */
    @JsonProperty("models") List<ModelDefaultResolutionCatalogEntry> models,
    /** Staff status captured by the host. Missing status means false. */
    @JsonProperty("isStaff") Boolean isStaff,
    /** Whether the session currently permits Auto as a fallback. */
    @JsonProperty("autoAvailable") Boolean autoAvailable,
    /** The host's current GPT-default experiment evaluation. */
    @JsonProperty("gptDefaultEnabled") Boolean gptDefaultEnabled
) {

    /** {@return a new builder requiring calls to {@code settingsContext, models, autoAvailable, gptDefaultEnabled}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private Long attachId;
        private ModelPickerSettingsContext settingsContext;
        private String cliModel;
        private List<ModelDefaultResolutionCatalogEntry> models;
        private Boolean isStaff;
        private Boolean autoAvailable;
        private Boolean gptDefaultEnabled;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code attachId}: Original local attachment, supplied only by the trusted CLI bridge.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder attachId(Long value) {
            this.attachId = value;
            return this;
        }

        /**
         * Required, non-null {@code settingsContext}: Settings paths and host environment, read afresh for this
         * request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder settingsContext(ModelPickerSettingsContext value) {
            this.settingsContext = value;
            return this;
        }

        /**
         * Optional {@code cliModel}: Explicit command-line selection, when present.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliModel(String value) {
            this.cliModel = value;
            return this;
        }

        /**
         * Required, non-null {@code models}: The caller's exact catalog snapshot, in its original order. An unavailable
         * catalog must be an empty array, not a cached session catalog.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder models(List<ModelDefaultResolutionCatalogEntry> value) {
            this.models = value;
            return this;
        }

        /**
         * Optional {@code isStaff}: Staff status captured by the host. Missing status means false.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isStaff(Boolean value) {
            this.isStaff = value;
            return this;
        }

        /**
         * Required, non-null {@code autoAvailable}: Whether the session currently permits Auto as a fallback.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoAvailable(Boolean value) {
            this.autoAvailable = value;
            return this;
        }

        /**
         * Required, non-null {@code gptDefaultEnabled}: The host's current GPT-default experiment evaluation.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder gptDefaultEnabled(Boolean value) {
            this.gptDefaultEnabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionModelResolveDefaultParams build() {
            return new SessionModelResolveDefaultParams(sessionId, attachId, WireJson.required(settingsContext, "settingsContext"), cliModel, WireJson.required(models, "models"), isStaff,
                    WireJson.required(autoAvailable, "autoAvailable"), WireJson.required(gptDefaultEnabled, "gptDefaultEnabled"));
        }
    }
}

/**
 * Captured host inputs for resolving a session's selected model.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionModelResolveSelectionParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Explicit command-line selection. */
    @JsonProperty("cliModel") String cliModel,
    /** The captured catalog, or absent when no catalog was loaded. */
    @JsonProperty("models") List<ModelResolveSelectionCatalogEntry> models,
    /** The calling host's provider context identity. */
    @JsonProperty("providerContextId") String providerContextId,
    /** The calling host's staff status. */
    @JsonProperty("isStaff") Boolean isStaff,
    /** Whether Auto is available. */
    @JsonProperty("autoAvailable") Boolean autoAvailable,
    /** The model selection captured before resolution. */
    @JsonProperty("current") ModelResolveSelectionCurrent current,
    /** The effective user settings snapshot. */
    @JsonProperty("settings") ModelResolveSelectionSettings settings,
    /** Whether the GPT default experiment is enabled. */
    @JsonProperty("gptDefaultEnabled") Boolean gptDefaultEnabled,
    /** The session model experiment assignment. */
    @JsonProperty("sessionModelOverride") String sessionModelOverride,
    /** Provider model IDs in discovery order. */
    @JsonProperty("providerDiscoveredModelIds") List<String> providerDiscoveredModelIds,
    /** Composed startup mode for a fresh session with a managed model. */
    @JsonProperty("managedModelDefaultMode") String managedModelDefaultMode,
    /** The calling host's model environment snapshot. */
    @JsonProperty("environment") ModelResolveSelectionEnvironment environment
) {

    /**
     * {@return a new builder requiring calls to {@code autoAvailable, current, settings, gptDefaultEnabled,
     * environment}}
     */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String cliModel;
        private List<ModelResolveSelectionCatalogEntry> models;
        private String providerContextId;
        private Boolean isStaff;
        private Boolean autoAvailable;
        private ModelResolveSelectionCurrent current;
        private ModelResolveSelectionSettings settings;
        private Boolean gptDefaultEnabled;
        private String sessionModelOverride;
        private List<String> providerDiscoveredModelIds;
        private String managedModelDefaultMode;
        private ModelResolveSelectionEnvironment environment;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code cliModel}: Explicit command-line selection.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliModel(String value) {
            this.cliModel = value;
            return this;
        }

        /**
         * Optional {@code models}: The captured catalog, or absent when no catalog was loaded.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder models(List<ModelResolveSelectionCatalogEntry> value) {
            this.models = value;
            return this;
        }

        /**
         * Optional {@code providerContextId}: The calling host's provider context identity.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder providerContextId(String value) {
            this.providerContextId = value;
            return this;
        }

        /**
         * Optional {@code isStaff}: The calling host's staff status.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isStaff(Boolean value) {
            this.isStaff = value;
            return this;
        }

        /**
         * Required, non-null {@code autoAvailable}: Whether Auto is available.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoAvailable(Boolean value) {
            this.autoAvailable = value;
            return this;
        }

        /**
         * Required, non-null {@code current}: The model selection captured before resolution.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder current(ModelResolveSelectionCurrent value) {
            this.current = value;
            return this;
        }

        /**
         * Required, non-null {@code settings}: The effective user settings snapshot.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder settings(ModelResolveSelectionSettings value) {
            this.settings = value;
            return this;
        }

        /**
         * Required, non-null {@code gptDefaultEnabled}: Whether the GPT default experiment is enabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder gptDefaultEnabled(Boolean value) {
            this.gptDefaultEnabled = value;
            return this;
        }

        /**
         * Optional {@code sessionModelOverride}: The session model experiment assignment.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionModelOverride(String value) {
            this.sessionModelOverride = value;
            return this;
        }

        /**
         * Optional {@code providerDiscoveredModelIds}: Provider model IDs in discovery order.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder providerDiscoveredModelIds(List<String> value) {
            this.providerDiscoveredModelIds = value;
            return this;
        }

        /**
         * Optional {@code managedModelDefaultMode}: Composed startup mode for a fresh session with a managed model.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder managedModelDefaultMode(String value) {
            this.managedModelDefaultMode = value;
            return this;
        }

        /**
         * Required, non-null {@code environment}: The calling host's model environment snapshot.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder environment(ModelResolveSelectionEnvironment value) {
            this.environment = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionModelResolveSelectionParams build() {
            return new SessionModelResolveSelectionParams(sessionId, cliModel, models, providerContextId, isStaff, WireJson.required(autoAvailable, "autoAvailable"),
                    WireJson.required(current, "current"), WireJson.required(settings, "settings"), WireJson.required(gptDefaultEnabled, "gptDefaultEnabled"), sessionModelOverride,
                    providerDiscoveredModelIds, managedModelDefaultMode, WireJson.required(environment, "environment"));
        }
    }
}
