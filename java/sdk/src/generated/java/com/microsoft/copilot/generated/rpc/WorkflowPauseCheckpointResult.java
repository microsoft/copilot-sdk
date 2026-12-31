/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record WorkflowPauseCheckpointResult(
    /** Whether this execution attempt must pause or may continue. */
    @JsonProperty("action") WorkflowPauseCheckpointAction action
) {

    /** {@return a new builder requiring calls to {@code action}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private WorkflowPauseCheckpointAction action;

        /**
         * Required, non-null {@code action}: Whether this execution attempt must pause or may continue.
         */
        public Builder action(WorkflowPauseCheckpointAction value) {
            this.action = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public WorkflowPauseCheckpointResult build() {
            return new WorkflowPauseCheckpointResult(WireJson.required(action, "action"));
        }
    }
}

/**
 * Action the runtime selected for a durable workflow pause checkpoint.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum WorkflowPauseCheckpointAction {
    /** The {@code continue} variant. */
    CONTINUE("continue"),
    /** The {@code pause} variant. */
    PAUSE("pause");

    private final String value;
    WorkflowPauseCheckpointAction(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static WorkflowPauseCheckpointAction fromValue(String value) {
        return WireJson.enumValue(values(), WorkflowPauseCheckpointAction::getValue, value, "WorkflowPauseCheckpointAction");
    }
}
