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
 * Parameters for an owned durable pause checkpoint.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionWorkflowPauseAtCheckpointParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Workflow run identifier. */
    @JsonProperty("runId") String runId,
    /** Opaque token identifying the execution attempt that reached the checkpoint. */
    @JsonProperty("executionToken") String executionToken,
    /** Stable author-defined checkpoint key. */
    @JsonProperty("key") String key
) {

    /** {@return a new builder requiring calls to {@code runId, executionToken, key}} */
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
        private String executionToken;
        private String key;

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
         * Required, non-null {@code executionToken}: Opaque token identifying the execution attempt that reached the
         * checkpoint.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder executionToken(String value) {
            this.executionToken = value;
            return this;
        }

        /**
         * Required, non-null {@code key}: Stable author-defined checkpoint key.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder key(String value) {
            this.key = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionWorkflowPauseAtCheckpointParams build() {
            return new SessionWorkflowPauseAtCheckpointParams(sessionId, WireJson.required(runId, "runId"), WireJson.required(executionToken, "executionToken"), WireJson.required(key, "key"));
        }
    }
}
