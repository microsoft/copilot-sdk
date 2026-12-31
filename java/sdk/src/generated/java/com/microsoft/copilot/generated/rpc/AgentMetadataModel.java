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

/**
 * Model facts used to select an agent metadata model and preserve inherited reasoning effort.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AgentMetadataModel(
    /** The model identifier from the caller's displayed model list. */
    @JsonProperty("id") String id,
    /** The model display name. */
    @JsonProperty("name") String name,
    /** The billing multiplier, when the catalog supplies one. */
    @JsonProperty("billingMultiplier") Double billingMultiplier,
    /** The model family reported by the catalog. */
    @JsonProperty("family") String family,
    /** The catalog vendor used to interpret local reasoning capabilities. */
    @JsonProperty("vendor") String vendor,
    /** The supported provider endpoints used to interpret reasoning capabilities. */
    @JsonProperty("supportedEndpoints") List<String> supportedEndpoints,
    /** The reasoning effort levels reported by the catalog. */
    @JsonProperty("reasoningEfforts") List<String> reasoningEfforts,
    /** The catalog's resolved adaptive thinking capability. */
    @JsonProperty("adaptiveThinking") AdaptiveThinkingSupport adaptiveThinking
) {

    /** {@return a new builder requiring calls to {@code id, name}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String id;
        private String name;
        private Double billingMultiplier;
        private String family;
        private String vendor;
        private List<String> supportedEndpoints;
        private List<String> reasoningEfforts;
        private AdaptiveThinkingSupport adaptiveThinking;

        /**
         * Required, non-null {@code id}: The model identifier from the caller's displayed model list.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: The model display name.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Optional {@code billingMultiplier}: The billing multiplier, when the catalog supplies one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder billingMultiplier(Double value) {
            this.billingMultiplier = value;
            return this;
        }

        /**
         * Optional {@code family}: The model family reported by the catalog.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder family(String value) {
            this.family = value;
            return this;
        }

        /**
         * Optional {@code vendor}: The catalog vendor used to interpret local reasoning capabilities.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder vendor(String value) {
            this.vendor = value;
            return this;
        }

        /**
         * Optional {@code supportedEndpoints}: The supported provider endpoints used to interpret reasoning
         * capabilities.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder supportedEndpoints(List<String> value) {
            this.supportedEndpoints = value;
            return this;
        }

        /**
         * Optional {@code reasoningEfforts}: The reasoning effort levels reported by the catalog.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder reasoningEfforts(List<String> value) {
            this.reasoningEfforts = value;
            return this;
        }

        /**
         * Optional {@code adaptiveThinking}: The catalog's resolved adaptive thinking capability.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder adaptiveThinking(AdaptiveThinkingSupport value) {
            this.adaptiveThinking = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AgentMetadataModel build() {
            return new AgentMetadataModel(WireJson.required(id, "id"), WireJson.required(name, "name"), billingMultiplier, family, vendor, supportedEndpoints, reasoningEfforts, adaptiveThinking);
        }
    }
}
