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
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code autopilot} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionAutopilotApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionAutopilotApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Applies the runtime-owned Autopilot continuation policy at the session-idle decision point and routes any admitted continuation through the normal session send lifecycle. Only the SDK connection that owns the session can invoke this method.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AutopilotEvaluateIdleContinuationResult> evaluateIdleContinuation() {
        return caller.invoke("session.autopilot.evaluateIdleContinuation", java.util.Map.of("sessionId", this.sessionId), AutopilotEvaluateIdleContinuationResult.class);
    }

}

/**
 * Outcome of applying the session-idle Autopilot continuation policy.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum AutopilotEvaluateIdleContinuationOutcome {
    /** The {@code continued} variant. */
    CONTINUED("continued"),
    /** The {@code stopped} variant. */
    STOPPED("stopped"),
    /** The {@code notApplicable} variant. */
    NOTAPPLICABLE("notApplicable");

    private final String value;
    AutopilotEvaluateIdleContinuationOutcome(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static AutopilotEvaluateIdleContinuationOutcome fromValue(String value) {
        return WireJson.enumValue(values(), AutopilotEvaluateIdleContinuationOutcome::getValue, value, "AutopilotEvaluateIdleContinuationOutcome");
    }
}

/**
 * Result of applying the ordinary session-idle Autopilot continuation decision.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AutopilotEvaluateIdleContinuationResult(
    /** Applied continuation outcome. */
    @JsonProperty("outcome") AutopilotEvaluateIdleContinuationOutcome outcome
) {

    /** {@return a new builder requiring calls to {@code outcome}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private AutopilotEvaluateIdleContinuationOutcome outcome;

        /**
         * Required, non-null {@code outcome}: Applied continuation outcome.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder outcome(AutopilotEvaluateIdleContinuationOutcome value) {
            this.outcome = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AutopilotEvaluateIdleContinuationResult build() {
            return new AutopilotEvaluateIdleContinuationResult(WireJson.required(outcome, "outcome"));
        }
    }
}
