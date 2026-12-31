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
 * Default selection facts. Resolution does not change the session or persisted settings.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelResolveDefaultResult(
    /** Resolved model, omitted when no supported default exists. */
    @JsonProperty("modelId") String modelId,
    /** Provider identity attached to the resolved saved selection. */
    @JsonProperty("providerId") String providerId,
    /** Reasoning effort to restore. Null explicitly clears an agent override. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("reasoningEffort") String reasoningEffort,
    /** Resolver source annotation, distinct from a later model-switch source. */
    @JsonProperty("source") String source,
    /** Nonfatal selection warning. The runtime also logs resolver diagnostics. */
    @JsonProperty("warning") String warning
) {

    /** {@return a new builder requiring calls to {@code reasoningEffort, source}} */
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
        private boolean $presence2;
        private String source;
        private String warning;

        /**
         * Optional {@code modelId}: Resolved model, omitted when no supported default exists.
         */
        public Builder modelId(String value) {
            this.modelId = value;
            return this;
        }

        /**
         * Optional {@code providerId}: Provider identity attached to the resolved saved selection.
         */
        public Builder providerId(String value) {
            this.providerId = value;
            return this;
        }

        /**
         * Must call this setter for {@code reasoningEffort}, even if null: Reasoning effort to restore. Null explicitly
         * clears an agent override.
         */
        public Builder reasoningEffort(String value) {
            this.reasoningEffort = value;
            this.$presence2 = true;
            return this;
        }

        /**
         * Required, non-null {@code source}: Resolver source annotation, distinct from a later model-switch source.
         */
        public Builder source(String value) {
            this.source = value;
            return this;
        }

        /**
         * Optional {@code warning}: Nonfatal selection warning. The runtime also logs resolver diagnostics.
         */
        public Builder warning(String value) {
            this.warning = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelResolveDefaultResult build() {
            return new ModelResolveDefaultResult(modelId, providerId, WireJson.required(reasoningEffort, "reasoningEffort", $presence2), WireJson.required(source, "source"), warning);
        }
    }
}
