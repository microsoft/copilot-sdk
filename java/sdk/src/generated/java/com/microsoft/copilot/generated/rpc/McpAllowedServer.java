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
 * MCP server allowed by policy, with server name and optional PII-free explanatory note.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpAllowedServer(
    /** Allowed server name */
    @JsonProperty("name") String name,
    /** PII-free note explaining why the server was allowed */
    @JsonProperty("redactedNote") String redactedNote
) {

    /** {@return a new builder requiring calls to {@code name}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String name;
        private String redactedNote;

        /**
         * Required, non-null {@code name}: Allowed server name
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Optional {@code redactedNote}: PII-free note explaining why the server was allowed
         */
        public Builder redactedNote(String value) {
            this.redactedNote = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpAllowedServer build() {
            return new McpAllowedServer(WireJson.required(name, "name"), redactedNote);
        }
    }
}
