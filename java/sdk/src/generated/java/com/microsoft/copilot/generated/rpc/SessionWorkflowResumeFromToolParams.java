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
 * Internal parameters for resuming a workflow run from a tool.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionWorkflowResumeFromToolParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Workflow run identifier. */
    @JsonProperty("runId") String runId,
    /** Optional per-invocation resource ceiling overrides. */
    @JsonProperty("limits") WorkflowRunLimits limits,
    /** Opaque identifier of the originating tool call. */
    @JsonProperty("toolCallId") String toolCallId
) {

    /** {@return a new builder requiring calls to {@code runId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String runId;
        private WorkflowRunLimits limits;
        private String toolCallId;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code runId}: Workflow run identifier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder runId(String value) {
            this.runId = value;
            return this;
        }

        /**
         * Optional {@code limits}: Optional per-invocation resource ceiling overrides.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder limits(WorkflowRunLimits value) {
            this.limits = value;
            return this;
        }

        /**
         * Optional {@code toolCallId}: Opaque identifier of the originating tool call.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder toolCallId(String value) {
            this.toolCallId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionWorkflowResumeFromToolParams build() {
            return new SessionWorkflowResumeFromToolParams(sessionId, WireJson.required(runId, "runId"), limits, toolCallId);
        }
    }
}
