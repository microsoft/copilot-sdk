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
 * Feature populations for a sessionless capability inspection.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpInvocationAudience(
    /** Whether this installation belongs to staff. */
    @JsonProperty("isStaff") Boolean isStaff,
    /** Whether this installation belongs to GitHub staff. */
    @JsonProperty("isStaffGithub") Boolean isStaffGitHub,
    /** Whether this installation belongs to Microsoft staff. */
    @JsonProperty("isStaffMicrosoft") Boolean isStaffMicrosoft,
    /** Whether experimental capabilities are enabled. */
    @JsonProperty("isExperimental") Boolean isExperimental,
    /** Whether team capabilities are enabled. */
    @JsonProperty("isTeam") Boolean isTeam,
    /** Whether streamer mode is active. */
    @JsonProperty("streamerMode") Boolean streamerMode,
    /** First launch time in Unix milliseconds. */
    @JsonProperty("firstLaunchAtMillis") Double firstLaunchAtMillis
) {

    /** {@return a new builder requiring calls to {@code isStaff, isExperimental, isTeam, streamerMode}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean isStaff;
        private Boolean isStaffGitHub;
        private Boolean isStaffMicrosoft;
        private Boolean isExperimental;
        private Boolean isTeam;
        private Boolean streamerMode;
        private Double firstLaunchAtMillis;

        /**
         * Required, non-null {@code isStaff}: Whether this installation belongs to staff.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isStaff(Boolean value) {
            this.isStaff = value;
            return this;
        }

        /**
         * Optional {@code isStaffGithub}: Whether this installation belongs to GitHub staff.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isStaffGitHub(Boolean value) {
            this.isStaffGitHub = value;
            return this;
        }

        /**
         * Optional {@code isStaffMicrosoft}: Whether this installation belongs to Microsoft staff.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isStaffMicrosoft(Boolean value) {
            this.isStaffMicrosoft = value;
            return this;
        }

        /**
         * Required, non-null {@code isExperimental}: Whether experimental capabilities are enabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isExperimental(Boolean value) {
            this.isExperimental = value;
            return this;
        }

        /**
         * Required, non-null {@code isTeam}: Whether team capabilities are enabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isTeam(Boolean value) {
            this.isTeam = value;
            return this;
        }

        /**
         * Required, non-null {@code streamerMode}: Whether streamer mode is active.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder streamerMode(Boolean value) {
            this.streamerMode = value;
            return this;
        }

        /**
         * Optional {@code firstLaunchAtMillis}: First launch time in Unix milliseconds.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder firstLaunchAtMillis(Double value) {
            this.firstLaunchAtMillis = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpInvocationAudience build() {
            return new McpInvocationAudience(WireJson.required(isStaff, "isStaff"), isStaffGitHub, isStaffMicrosoft, WireJson.required(isExperimental, "isExperimental"),
                    WireJson.required(isTeam, "isTeam"), WireJson.required(streamerMode, "streamerMode"), firstLaunchAtMillis);
        }
    }
}
