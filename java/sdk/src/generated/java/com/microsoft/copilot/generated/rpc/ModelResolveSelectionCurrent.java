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
 * Selected model facts captured before resolution.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelResolveSelectionCurrent(
    /** Selected model ID. */
    @JsonProperty("modelId") String modelId,
    /** Selected provider ID. */
    @JsonProperty("providerId") String providerId,
    /** Selected reasoning effort. */
    @JsonProperty("reasoningEffort") String reasoningEffort
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String modelId;
        private String providerId;
        private String reasoningEffort;

        /**
         * Optional {@code modelId}: Selected model ID.
         */
        public Builder modelId(String value) {
            this.modelId = value;
            return this;
        }

        /**
         * Optional {@code providerId}: Selected provider ID.
         */
        public Builder providerId(String value) {
            this.providerId = value;
            return this;
        }

        /**
         * Optional {@code reasoningEffort}: Selected reasoning effort.
         */
        public Builder reasoningEffort(String value) {
            this.reasoningEffort = value;
            return this;
        }

        /** {@return a new record} */
        public ModelResolveSelectionCurrent build() {
            return new ModelResolveSelectionCurrent(modelId, providerId, reasoningEffort);
        }
    }
}
