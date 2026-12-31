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
 * Internal parameters for invoking a registered workflow from a tool.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionWorkflowRunFromToolParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Registered workflow name. */
    @JsonProperty("name") String name,
    /** Workflow input value. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("args") Object args,
    /** Tool-originated workflow invocation options. */
    @JsonProperty("options") WorkflowToolRunOptions options,
    /** Opaque identifier of the originating tool call. */
    @JsonProperty("toolCallId") String toolCallId
) {

    /** {@return a new builder requiring calls to {@code name, args}} */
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
        private String name;
        private Object args;
        private boolean $presence2;
        private WorkflowToolRunOptions options;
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
         * Required, non-null {@code name}: Registered workflow name.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Must call this setter for {@code args}, even if null: Workflow input value.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder args(Object value) {
            this.args = value;
            this.$presence2 = true;
            return this;
        }

        /**
         * Optional {@code options}: Tool-originated workflow invocation options.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder options(WorkflowToolRunOptions value) {
            this.options = value;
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
        public SessionWorkflowRunFromToolParams build() {
            return new SessionWorkflowRunFromToolParams(sessionId, WireJson.required(name, "name"), WireJson.required(args, "args", $presence2), options, toolCallId);
        }
    }
}

/**
 * Options for an internal tool-originated workflow invocation.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record WorkflowToolRunOptions(
    /** Per-invocation resource ceiling overrides. */
    @JsonProperty("limits") WorkflowRunLimits limits,
    /** Run identifier whose journal and progress should seed this resumed run. */
    @JsonProperty("resumeFromRunId") String resumeFromRunId
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private WorkflowRunLimits limits;
        private String resumeFromRunId;

        /**
         * Optional {@code limits}: Per-invocation resource ceiling overrides.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder limits(WorkflowRunLimits value) {
            this.limits = value;
            return this;
        }

        /**
         * Optional {@code resumeFromRunId}: Run identifier whose journal and progress should seed this resumed run.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder resumeFromRunId(String value) {
            this.resumeFromRunId = value;
            return this;
        }

        /** {@return a new record} */
        public WorkflowToolRunOptions build() {
            return new WorkflowToolRunOptions(limits, resumeFromRunId);
        }
    }
}
