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
 * Selection facts without mutating the session.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelResolveSelectionResult(
    /** Resolved model ID, if available. */
    @JsonProperty("modelId") String modelId,
    /** Resolved provider ID, if available. */
    @JsonProperty("providerId") String providerId,
    /** Source of the selected model. */
    @JsonProperty("source") String source
) {

    /** {@return a new builder requiring calls to {@code source}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String modelId;
        private String providerId;
        private String source;

        /**
         * Optional {@code modelId}: Resolved model ID, if available.
         */
        public Builder modelId(String value) {
            this.modelId = value;
            return this;
        }

        /**
         * Optional {@code providerId}: Resolved provider ID, if available.
         */
        public Builder providerId(String value) {
            this.providerId = value;
            return this;
        }

        /**
         * Required, non-null {@code source}: Source of the selected model.
         */
        public Builder source(String value) {
            this.source = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelResolveSelectionResult build() {
            return new ModelResolveSelectionResult(modelId, providerId, WireJson.required(source, "source"));
        }
    }
}
