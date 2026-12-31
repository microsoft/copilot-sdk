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

/**
 * Outcome of an atomic user or repository settings edit.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SettingsEditResult(
    /** Changed, unchanged or invalid existing file. Rejected input, validation failures and I/O errors remain RPC errors. */
    @JsonProperty("status") SettingsEditStatus status
) {

    /** {@return a new builder requiring calls to {@code status}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private SettingsEditStatus status;

        /**
         * Required, non-null {@code status}: Changed, unchanged or invalid existing file. Rejected input, validation
         * failures and I/O errors remain RPC errors.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder status(SettingsEditStatus value) {
            this.status = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SettingsEditResult build() {
            return new SettingsEditResult(WireJson.required(status, "status"));
        }
    }
}

/**
 * Whether one atomic settings edit changed a file.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SettingsEditStatus {
    /** The {@code changed} variant. */
    CHANGED("changed"),
    /** The {@code unchanged} variant. */
    UNCHANGED("unchanged"),
    /** The {@code invalid} variant. */
    INVALID("invalid");

    private final String value;
    SettingsEditStatus(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SettingsEditStatus fromValue(String value) {
        return WireJson.enumValue(values(), SettingsEditStatus::getValue, value, "SettingsEditStatus");
    }
}
