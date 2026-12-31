/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Host environment fields that affect model selection.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelResolveSelectionEnvironment(
    /** Whether alternate providers are enabled. */
    @JsonProperty("altProvidersEnabled") Boolean altProvidersEnabled,
    /** Agent model from the environment. */
    @JsonProperty("agentModel") String agentModel,
    /** Model from the environment. */
    @JsonProperty("model") String model
) {

    /** {@return a new builder requiring calls to {@code altProvidersEnabled}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean altProvidersEnabled;
        private String agentModel;
        private String model;

        /**
         * Required, non-null {@code altProvidersEnabled}: Whether alternate providers are enabled.
         */
        public Builder altProvidersEnabled(Boolean value) {
            this.altProvidersEnabled = value;
            return this;
        }

        /**
         * Optional {@code agentModel}: Agent model from the environment.
         */
        public Builder agentModel(String value) {
            this.agentModel = value;
            return this;
        }

        /**
         * Optional {@code model}: Model from the environment.
         */
        public Builder model(String value) {
            this.model = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelResolveSelectionEnvironment build() {
            return new ModelResolveSelectionEnvironment(WireJson.required(altProvidersEnabled, "altProvidersEnabled"), agentModel, model);
        }
    }
}
