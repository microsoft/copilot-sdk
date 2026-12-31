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
 * User settings that affect model selection.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelResolveSelectionSettings(
    /** Saved model ID. */
    @JsonProperty("model") String model,
    /** Saved provider ID. */
    @JsonProperty("modelProviderId") String modelProviderId,
    /** Saved reasoning effort. */
    @JsonProperty("effortLevel") String effortLevel
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String model;
        private String modelProviderId;
        private String effortLevel;

        /**
         * Optional {@code model}: Saved model ID.
         */
        public Builder model(String value) {
            this.model = value;
            return this;
        }

        /**
         * Optional {@code modelProviderId}: Saved provider ID.
         */
        public Builder modelProviderId(String value) {
            this.modelProviderId = value;
            return this;
        }

        /**
         * Optional {@code effortLevel}: Saved reasoning effort.
         */
        public Builder effortLevel(String value) {
            this.effortLevel = value;
            return this;
        }

        /** {@return a new record} */
        public ModelResolveSelectionSettings build() {
            return new ModelResolveSelectionSettings(model, modelProviderId, effortLevel);
        }
    }
}
