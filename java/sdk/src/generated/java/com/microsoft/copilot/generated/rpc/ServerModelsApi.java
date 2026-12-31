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
 * API methods for the {@code models} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerModelsApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerModelsApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Lists Copilot models available to the authenticated user.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<ModelsListResult> list() {
        return list(null);
    }

    /**
     * Lists Copilot models available to the authenticated user.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<ModelsListResult> list(ModelsListParams params) {
        return caller.invoke("models.list", params == null ? java.util.Map.of() : params, ModelsListResult.class);
    }

    /**
     * Resolves a trusted host's captured selection using its local provider context without changing a session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelResolveSelectionResult> resolveSelection(ModelsResolveSelectionParams params) {
        return caller.invoke("models.resolveSelection", params, ModelResolveSelectionResult.class);
    }

    /**
     * Returns the running runtime's complete catalog of well-known built-in model IDs without authentication or network access.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<ModelsGetBuiltInCatalogResult> getBuiltInCatalog() {
        return caller.invoke("models.getBuiltInCatalog", java.util.Map.of(), ModelsGetBuiltInCatalogResult.class);
    }

    /**
     * Resolves the model, Auto routing profile, reasoning effort, and context tier a host's first session starts with, from the command-line, settings, and environment sources the host gathered. Command-line values win over settings, and settings win over the environment. Rejects a command-line Auto routing profile with a concrete model, an unknown profile, or a command-line profile the host cannot route on. An ambient profile the host cannot route on is ignored and reported in `autoTierFallbackNotice`. Needs no session, credentials, or network access.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelsResolveStartupConfigurationResult> resolveStartupConfiguration(ModelsResolveStartupConfigurationParams params) {
        return caller.invoke("models.resolveStartupConfiguration", params, ModelsResolveStartupConfigurationResult.class);
    }

    /**
     * Validates the model, reasoning effort, and plan-mode selection a trusted in-process CLI host gathered for a non-interactive session before its first turn. Reads the calling host's state for `sessionId`, claims an explicit command-line reasoning effort, and records the plan-mode Auto fallback.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelsResolveHeadlessConfigurationResult> resolveHeadlessConfiguration(ModelsResolveHeadlessConfigurationParams params) {
        return caller.invoke("models.resolveHeadlessConfiguration", params, ModelsResolveHeadlessConfigurationResult.class);
    }

    /**
     * Reports the unit of each model's published token prices: AI Credits or nano-AIU. Pair these units with models.list prices by model ID and use identical account-selection options for both calls. When options are omitted, the current account and its model providers are used.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<ModelsListTokenPriceUnitsResult> listTokenPriceUnits() {
        return listTokenPriceUnits(null);
    }

    /**
     * Reports the unit of each model's published token prices: AI Credits or nano-AIU. Pair these units with models.list prices by model ID and use identical account-selection options for both calls. When options are omitted, the current account and its model providers are used.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<ModelsListTokenPriceUnitsResult> listTokenPriceUnits(ModelsListTokenPriceUnitsParams params) {
        return caller.invoke("models.listTokenPriceUnits", params == null ? java.util.Map.of() : params, ModelsListTokenPriceUnitsResult.class);
    }

    /**
     * Resolves the default model from the calling host's settings, without the managed model of any session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ModelResolveDefaultResult> resolveDefault(ModelsResolveDefaultParams params) {
        return caller.invoke("models.resolveDefault", params, ModelResolveDefaultResult.class);
    }

    /**
     * Reads Auto picker availability from the controller's local session snapshot.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Boolean> hostAutoAvailability(ModelsHostAutoAvailabilityParams params) {
        return caller.invoke("models.hostAutoAvailability", params, Boolean.class);
    }

}

/**
 * A message the host shows before its first turn.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelsHeadlessConfigurationMessage(
    /** Message level: `info` or `warning`. */
    @JsonProperty("level") String level,
    /** Message text. */
    @JsonProperty("text") String text
) {

    /** {@return a new builder requiring calls to {@code level, text}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String level;
        private String text;

        /**
         * Required, non-null {@code level}: Message level: `info` or `warning`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder level(String value) {
            this.level = value;
            return this;
        }

        /**
         * Required, non-null {@code text}: Message text.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder text(String value) {
            this.text = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelsHeadlessConfigurationMessage build() {
            return new ModelsHeadlessConfigurationMessage(WireJson.required(level, "level"), WireJson.required(text, "text"));
        }
    }
}

/**
 * Selects the controller's local session projection for an Auto picker read.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelsHostAutoAvailabilityParams(
    /** Session identifier in the controller's runtime. */
    @JsonProperty("sessionId") String sessionId
) {

    /** {@return a new builder requiring calls to {@code sessionId}} */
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

        /**
         * Required, non-null {@code sessionId}: Session identifier in the controller's runtime.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelsHostAutoAvailabilityParams build() {
            return new ModelsHostAutoAvailabilityParams(WireJson.required(sessionId, "sessionId"));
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
record ModelsResolveDefaultParams(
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
        private Long attachId;
        private ModelPickerSettingsContext settingsContext;
        private String cliModel;
        private List<ModelDefaultResolutionCatalogEntry> models;
        private Boolean isStaff;
        private Boolean autoAvailable;
        private Boolean gptDefaultEnabled;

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
        public ModelsResolveDefaultParams build() {
            return new ModelsResolveDefaultParams(attachId, WireJson.required(settingsContext, "settingsContext"), cliModel, WireJson.required(models, "models"), isStaff,
                    WireJson.required(autoAvailable, "autoAvailable"), WireJson.required(gptDefaultEnabled, "gptDefaultEnabled"));
        }
    }
}

/**
 * The model selection a non-interactive host validates before its first turn.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelsResolveHeadlessConfigurationParams(
    /** Session the host runs the turn in. */
    @JsonProperty("sessionId") String sessionId,
    /** Whether the host configured a custom model provider. */
    @JsonProperty("providerConfigured") Boolean providerConfigured,
    /** Whether alternative model providers are enabled. */
    @JsonProperty("altProvidersEnabled") Boolean altProvidersEnabled,
    /** Model the host pins for its agent, which owns reasoning-effort semantics when set. */
    @JsonProperty("agentModel") String agentModel,
    /** Model named on the command line. */
    @JsonProperty("cliModel") String cliModel,
    /** Model the session had before the host selected one. */
    @JsonProperty("initialModel") String initialModel,
    /** Model the host selected for the session. */
    @JsonProperty("selectedModel") String selectedModel,
    /** Reasoning effort the session currently holds. */
    @JsonProperty("sessionReasoningEffort") String sessionReasoningEffort,
    /** Reasoning effort named on the command line. */
    @JsonProperty("cliReasoningEffort") String cliReasoningEffort,
    /** Reasoning effort named in the merged settings. */
    @JsonProperty("configReasoningEffort") String configReasoningEffort,
    /** Model family the merged settings select. */
    @JsonProperty("modelFamily") String modelFamily,
    /** Model entries from a successful `session.model.list`. Omitted when the host has no catalog. */
    @JsonProperty("models") List<?> models,
    /** Whether the user has token-based billing. */
    @JsonProperty("tokenBasedBilling") Boolean tokenBasedBilling,
    /** Agent mode the session starts in. */
    @JsonProperty("initialAgentMode") String initialAgentMode,
    /** Model named in the merged settings for plan mode. */
    @JsonProperty("planModel") String planModel,
    /** Reasoning effort named in the merged settings for plan mode. */
    @JsonProperty("planReasoningEffort") String planReasoningEffort,
    /** Context tier named in the merged settings for plan mode. */
    @JsonProperty("planContextTier") String planContextTier
) {

    /**
     * {@return a new builder requiring calls to {@code sessionId, providerConfigured, altProvidersEnabled,
     * selectedModel, tokenBasedBilling}}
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
        private Boolean providerConfigured;
        private Boolean altProvidersEnabled;
        private String agentModel;
        private String cliModel;
        private String initialModel;
        private String selectedModel;
        private String sessionReasoningEffort;
        private String cliReasoningEffort;
        private String configReasoningEffort;
        private String modelFamily;
        private List<?> models;
        private Boolean tokenBasedBilling;
        private String initialAgentMode;
        private String planModel;
        private String planReasoningEffort;
        private String planContextTier;

        /**
         * Required, non-null {@code sessionId}: Session the host runs the turn in.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code providerConfigured}: Whether the host configured a custom model provider.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder providerConfigured(Boolean value) {
            this.providerConfigured = value;
            return this;
        }

        /**
         * Required, non-null {@code altProvidersEnabled}: Whether alternative model providers are enabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder altProvidersEnabled(Boolean value) {
            this.altProvidersEnabled = value;
            return this;
        }

        /**
         * Optional {@code agentModel}: Model the host pins for its agent, which owns reasoning-effort semantics when
         * set.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder agentModel(String value) {
            this.agentModel = value;
            return this;
        }

        /**
         * Optional {@code cliModel}: Model named on the command line.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliModel(String value) {
            this.cliModel = value;
            return this;
        }

        /**
         * Optional {@code initialModel}: Model the session had before the host selected one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialModel(String value) {
            this.initialModel = value;
            return this;
        }

        /**
         * Required, non-null {@code selectedModel}: Model the host selected for the session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder selectedModel(String value) {
            this.selectedModel = value;
            return this;
        }

        /**
         * Optional {@code sessionReasoningEffort}: Reasoning effort the session currently holds.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionReasoningEffort(String value) {
            this.sessionReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code cliReasoningEffort}: Reasoning effort named on the command line.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliReasoningEffort(String value) {
            this.cliReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code configReasoningEffort}: Reasoning effort named in the merged settings.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configReasoningEffort(String value) {
            this.configReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code modelFamily}: Model family the merged settings select.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder modelFamily(String value) {
            this.modelFamily = value;
            return this;
        }

        /**
         * Optional {@code models}: Model entries from a successful `session.model.list`. Omitted when the host has no
         * catalog.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder models(List<?> value) {
            this.models = value;
            return this;
        }

        /**
         * Required, non-null {@code tokenBasedBilling}: Whether the user has token-based billing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder tokenBasedBilling(Boolean value) {
            this.tokenBasedBilling = value;
            return this;
        }

        /**
         * Optional {@code initialAgentMode}: Agent mode the session starts in.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialAgentMode(String value) {
            this.initialAgentMode = value;
            return this;
        }

        /**
         * Optional {@code planModel}: Model named in the merged settings for plan mode.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder planModel(String value) {
            this.planModel = value;
            return this;
        }

        /**
         * Optional {@code planReasoningEffort}: Reasoning effort named in the merged settings for plan mode.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder planReasoningEffort(String value) {
            this.planReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code planContextTier}: Context tier named in the merged settings for plan mode.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder planContextTier(String value) {
            this.planContextTier = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelsResolveHeadlessConfigurationParams build() {
            return new ModelsResolveHeadlessConfigurationParams(WireJson.required(sessionId, "sessionId"), WireJson.required(providerConfigured, "providerConfigured"),
                    WireJson.required(altProvidersEnabled, "altProvidersEnabled"), agentModel, cliModel, initialModel, WireJson.required(selectedModel, "selectedModel"), sessionReasoningEffort,
                    cliReasoningEffort, configReasoningEffort, modelFamily, models, WireJson.required(tokenBasedBilling, "tokenBasedBilling"), initialAgentMode, planModel, planReasoningEffort,
                    planContextTier);
        }
    }
}

/**
 * The validated model, reasoning effort, and plan-mode selection for a non-interactive first turn.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelsResolveHeadlessConfigurationResult(
    /** Model the turn runs on. */
    @JsonProperty("effectiveModel") String effectiveModel,
    /** Model the host must switch the session to, when it differs from the selection. */
    @JsonProperty("switchModel") String switchModel,
    /** Reasoning effort the turn runs with. */
    @JsonProperty("reasoningEffort") String reasoningEffort,
    /** Error that stops the run, when the selection is not valid. */
    @JsonProperty("fatalError") String fatalError,
    /** Messages to show before the turn. */
    @JsonProperty("messages") List<ModelsHeadlessConfigurationMessage> messages,
    /** Validated plan-mode model. */
    @JsonProperty("planModel") String planModel,
    /** Validated plan-mode reasoning effort. */
    @JsonProperty("planReasoningEffort") String planReasoningEffort,
    /** Plan-mode context tier. */
    @JsonProperty("planContextTier") String planContextTier
) {

    /** {@return a new builder requiring calls to {@code effectiveModel, messages}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String effectiveModel;
        private String switchModel;
        private String reasoningEffort;
        private String fatalError;
        private List<ModelsHeadlessConfigurationMessage> messages;
        private String planModel;
        private String planReasoningEffort;
        private String planContextTier;

        /**
         * Required, non-null {@code effectiveModel}: Model the turn runs on.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder effectiveModel(String value) {
            this.effectiveModel = value;
            return this;
        }

        /**
         * Optional {@code switchModel}: Model the host must switch the session to, when it differs from the selection.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder switchModel(String value) {
            this.switchModel = value;
            return this;
        }

        /**
         * Optional {@code reasoningEffort}: Reasoning effort the turn runs with.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder reasoningEffort(String value) {
            this.reasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code fatalError}: Error that stops the run, when the selection is not valid.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder fatalError(String value) {
            this.fatalError = value;
            return this;
        }

        /**
         * Required, non-null {@code messages}: Messages to show before the turn.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder messages(List<ModelsHeadlessConfigurationMessage> value) {
            this.messages = value;
            return this;
        }

        /**
         * Optional {@code planModel}: Validated plan-mode model.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder planModel(String value) {
            this.planModel = value;
            return this;
        }

        /**
         * Optional {@code planReasoningEffort}: Validated plan-mode reasoning effort.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder planReasoningEffort(String value) {
            this.planReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code planContextTier}: Plan-mode context tier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder planContextTier(String value) {
            this.planContextTier = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelsResolveHeadlessConfigurationResult build() {
            return new ModelsResolveHeadlessConfigurationResult(WireJson.required(effectiveModel, "effectiveModel"), switchModel, reasoningEffort, fatalError, WireJson.required(messages, "messages"),
                    planModel, planReasoningEffort, planContextTier);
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
record ModelsResolveSelectionParams(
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
        public ModelsResolveSelectionParams build() {
            return new ModelsResolveSelectionParams(cliModel, models, providerContextId, isStaff, WireJson.required(autoAvailable, "autoAvailable"), WireJson.required(current, "current"),
                    WireJson.required(settings, "settings"), WireJson.required(gptDefaultEnabled, "gptDefaultEnabled"), sessionModelOverride, providerDiscoveredModelIds, managedModelDefaultMode,
                    WireJson.required(environment, "environment"));
        }
    }
}

/**
 * The model selection sources a host gathered before it creates its first session.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelsResolveStartupConfigurationParams(
    /** Whether the host configured a custom model provider. */
    @JsonProperty("providerConfigured") Boolean providerConfigured,
    /** Whether alternative model providers are enabled. */
    @JsonProperty("altProvidersEnabled") Boolean altProvidersEnabled,
    /** Model the host pins for its agent, which owns reasoning-effort semantics when set. */
    @JsonProperty("agentModel") String agentModel,
    /** Model named on the command line. */
    @JsonProperty("cliModel") String cliModel,
    /** Model named in the merged settings. */
    @JsonProperty("configModel") String configModel,
    /** Model named in the environment. */
    @JsonProperty("environmentModel") String environmentModel,
    /** Provider ID the merged settings pair with their model. */
    @JsonProperty("configProviderId") String configProviderId,
    /** Auto routing profile named on the command line. */
    @JsonProperty("cliAutoTier") String cliAutoTier,
    /** Auto routing profile named in the merged settings. */
    @JsonProperty("configAutoTier") String configAutoTier,
    /** Fusion tier named in the merged settings, unwrapped from its overridable form. A Fusion tier outranks the settings Auto routing profile. */
    @JsonProperty("configFusionTier") String configFusionTier,
    /** Auto routing profile named in the environment. */
    @JsonProperty("environmentAutoTier") String environmentAutoTier,
    /** Reasoning effort named on the command line. */
    @JsonProperty("cliReasoningEffort") String cliReasoningEffort,
    /** Reasoning effort named in the merged settings. */
    @JsonProperty("configReasoningEffort") String configReasoningEffort,
    /** Context tier named on the command line. */
    @JsonProperty("cliContextTier") String cliContextTier,
    /** Context tier named in the merged settings. */
    @JsonProperty("configContextTier") String configContextTier,
    /** Model family the merged settings select. */
    @JsonProperty("modelFamily") String modelFamily,
    /** Whether dynamic Auto routing is available to the session the host will create. Omitted means unavailable. */
    @JsonProperty("dynamicAutoTiersEnabled") Boolean dynamicAutoTiersEnabled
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
        private Boolean providerConfigured;
        private Boolean altProvidersEnabled;
        private String agentModel;
        private String cliModel;
        private String configModel;
        private String environmentModel;
        private String configProviderId;
        private String cliAutoTier;
        private String configAutoTier;
        private String configFusionTier;
        private String environmentAutoTier;
        private String cliReasoningEffort;
        private String configReasoningEffort;
        private String cliContextTier;
        private String configContextTier;
        private String modelFamily;
        private Boolean dynamicAutoTiersEnabled;

        /**
         * Required, non-null {@code providerConfigured}: Whether the host configured a custom model provider.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder providerConfigured(Boolean value) {
            this.providerConfigured = value;
            return this;
        }

        /**
         * Required, non-null {@code altProvidersEnabled}: Whether alternative model providers are enabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder altProvidersEnabled(Boolean value) {
            this.altProvidersEnabled = value;
            return this;
        }

        /**
         * Optional {@code agentModel}: Model the host pins for its agent, which owns reasoning-effort semantics when
         * set.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder agentModel(String value) {
            this.agentModel = value;
            return this;
        }

        /**
         * Optional {@code cliModel}: Model named on the command line.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliModel(String value) {
            this.cliModel = value;
            return this;
        }

        /**
         * Optional {@code configModel}: Model named in the merged settings.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configModel(String value) {
            this.configModel = value;
            return this;
        }

        /**
         * Optional {@code environmentModel}: Model named in the environment.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder environmentModel(String value) {
            this.environmentModel = value;
            return this;
        }

        /**
         * Optional {@code configProviderId}: Provider ID the merged settings pair with their model.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configProviderId(String value) {
            this.configProviderId = value;
            return this;
        }

        /**
         * Optional {@code cliAutoTier}: Auto routing profile named on the command line.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliAutoTier(String value) {
            this.cliAutoTier = value;
            return this;
        }

        /**
         * Optional {@code configAutoTier}: Auto routing profile named in the merged settings.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configAutoTier(String value) {
            this.configAutoTier = value;
            return this;
        }

        /**
         * Optional {@code configFusionTier}: Fusion tier named in the merged settings, unwrapped from its overridable
         * form. A Fusion tier outranks the settings Auto routing profile.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configFusionTier(String value) {
            this.configFusionTier = value;
            return this;
        }

        /**
         * Optional {@code environmentAutoTier}: Auto routing profile named in the environment.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder environmentAutoTier(String value) {
            this.environmentAutoTier = value;
            return this;
        }

        /**
         * Optional {@code cliReasoningEffort}: Reasoning effort named on the command line.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliReasoningEffort(String value) {
            this.cliReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code configReasoningEffort}: Reasoning effort named in the merged settings.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configReasoningEffort(String value) {
            this.configReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code cliContextTier}: Context tier named on the command line.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliContextTier(String value) {
            this.cliContextTier = value;
            return this;
        }

        /**
         * Optional {@code configContextTier}: Context tier named in the merged settings.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configContextTier(String value) {
            this.configContextTier = value;
            return this;
        }

        /**
         * Optional {@code modelFamily}: Model family the merged settings select.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder modelFamily(String value) {
            this.modelFamily = value;
            return this;
        }

        /**
         * Optional {@code dynamicAutoTiersEnabled}: Whether dynamic Auto routing is available to the session the host
         * will create. Omitted means unavailable.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder dynamicAutoTiersEnabled(Boolean value) {
            this.dynamicAutoTiersEnabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelsResolveStartupConfigurationParams build() {
            return new ModelsResolveStartupConfigurationParams(WireJson.required(providerConfigured, "providerConfigured"), WireJson.required(altProvidersEnabled, "altProvidersEnabled"), agentModel,
                    cliModel, configModel, environmentModel, configProviderId, cliAutoTier, configAutoTier, configFusionTier, environmentAutoTier, cliReasoningEffort, configReasoningEffort,
                    cliContextTier, configContextTier, modelFamily, dynamicAutoTiersEnabled);
        }
    }
}

/**
 * The model, Auto routing profile, reasoning effort, and context tier a host's first session starts with.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelsResolveStartupConfigurationResult(
    /** Whether the selected provider defines reasoning-effort semantics. */
    @JsonProperty("usesProviderDefinedReasoningEffort") Boolean usesProviderDefinedReasoningEffort,
    /** Model the session starts with, when one was named. */
    @JsonProperty("initialModel") String initialModel,
    /** Provider ID paired with a settings-selected model. */
    @JsonProperty("initialProviderId") String initialProviderId,
    /** Runnable Auto routing profile. Omitted when a configured profile was ignored. */
    @JsonProperty("initialAutoTier") String initialAutoTier,
    /** Whether the Auto routing profile came from the command line or the environment rather than settings. Resume applies only an explicit profile. */
    @JsonProperty("initialAutoTierIsExplicit") Boolean initialAutoTierIsExplicit,
    /** Notice to show when a configured profile the host cannot route on was ignored. */
    @JsonProperty("autoTierFallbackNotice") String autoTierFallbackNotice,
    /** Reasoning effort the session starts with. */
    @JsonProperty("initialReasoningEffort") String initialReasoningEffort,
    /** Context tier the session starts with. */
    @JsonProperty("initialContextTier") String initialContextTier
) {

    /**
     * {@return a new builder requiring calls to {@code usesProviderDefinedReasoningEffort, initialAutoTierIsExplicit}}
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
        private Boolean usesProviderDefinedReasoningEffort;
        private String initialModel;
        private String initialProviderId;
        private String initialAutoTier;
        private Boolean initialAutoTierIsExplicit;
        private String autoTierFallbackNotice;
        private String initialReasoningEffort;
        private String initialContextTier;

        /**
         * Required, non-null {@code usesProviderDefinedReasoningEffort}: Whether the selected provider defines
         * reasoning-effort semantics.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder usesProviderDefinedReasoningEffort(Boolean value) {
            this.usesProviderDefinedReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code initialModel}: Model the session starts with, when one was named.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialModel(String value) {
            this.initialModel = value;
            return this;
        }

        /**
         * Optional {@code initialProviderId}: Provider ID paired with a settings-selected model.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialProviderId(String value) {
            this.initialProviderId = value;
            return this;
        }

        /**
         * Optional {@code initialAutoTier}: Runnable Auto routing profile. Omitted when a configured profile was
         * ignored.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialAutoTier(String value) {
            this.initialAutoTier = value;
            return this;
        }

        /**
         * Required, non-null {@code initialAutoTierIsExplicit}: Whether the Auto routing profile came from the command
         * line or the environment rather than settings. Resume applies only an explicit profile.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialAutoTierIsExplicit(Boolean value) {
            this.initialAutoTierIsExplicit = value;
            return this;
        }

        /**
         * Optional {@code autoTierFallbackNotice}: Notice to show when a configured profile the host cannot route on
         * was ignored.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder autoTierFallbackNotice(String value) {
            this.autoTierFallbackNotice = value;
            return this;
        }

        /**
         * Optional {@code initialReasoningEffort}: Reasoning effort the session starts with.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialReasoningEffort(String value) {
            this.initialReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code initialContextTier}: Context tier the session starts with.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialContextTier(String value) {
            this.initialContextTier = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelsResolveStartupConfigurationResult build() {
            return new ModelsResolveStartupConfigurationResult(WireJson.required(usesProviderDefinedReasoningEffort, "usesProviderDefinedReasoningEffort"), initialModel, initialProviderId,
                    initialAutoTier, WireJson.required(initialAutoTierIsExplicit, "initialAutoTierIsExplicit"), autoTierFallbackNotice, initialReasoningEffort, initialContextTier);
        }
    }
}
