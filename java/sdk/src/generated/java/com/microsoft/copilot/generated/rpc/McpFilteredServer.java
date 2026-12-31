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
 * MCP server filtered by policy, with name, reason, and optional redacted reason.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpFilteredServer(
    /** Filtered server name */
    @JsonProperty("name") String name,
    /** Human-readable filter reason */
    @JsonProperty("reason") String reason,
    /** PII-free filter reason */
    @JsonProperty("redactedReason") String redactedReason
) {

    /** {@return a new builder requiring calls to {@code name, reason}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String name;
        private String reason;
        private String redactedReason;

        /**
         * Required, non-null {@code name}: Filtered server name
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required, non-null {@code reason}: Human-readable filter reason
         */
        public Builder reason(String value) {
            this.reason = value;
            return this;
        }

        /**
         * Optional {@code redactedReason}: PII-free filter reason
         */
        public Builder redactedReason(String value) {
            this.redactedReason = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpFilteredServer build() {
            return new McpFilteredServer(WireJson.required(name, "name"), WireJson.required(reason, "reason"), redactedReason);
        }
    }
}
