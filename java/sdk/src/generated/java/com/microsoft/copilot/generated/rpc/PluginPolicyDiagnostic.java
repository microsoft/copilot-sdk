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
 * A diagnostic from plugin policy resolution.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PluginPolicyDiagnostic(
    /** Diagnostic severity: debug, info, warning, or error. */
    @JsonProperty("level") String level,
    /** Diagnostic text for the host's private log. */
    @JsonProperty("message") String message
) {

    /** {@return a new builder requiring calls to {@code level, message}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String level;
        private String message;

        /**
         * Required, non-null {@code level}: Diagnostic severity: debug, info, warning, or error.
         */
        public Builder level(String value) {
            this.level = value;
            return this;
        }

        /**
         * Required, non-null {@code message}: Diagnostic text for the host's private log.
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PluginPolicyDiagnostic build() {
            return new PluginPolicyDiagnostic(WireJson.required(level, "level"), WireJson.required(message, "message"));
        }
    }
}
