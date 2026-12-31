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
 * API methods for the {@code prAuto} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionPrAutoApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionPrAutoApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Starts or replaces the runtime-owned pull request automation controller for the session.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<PrAutoStatusResult> start(SessionPrAutoStartParams params) {
        return caller.invoke("session.prAuto.start", RpcMapper.sessionParams(params, this.sessionId), PrAutoStatusResult.class);
    }

    /**
     * Returns the current status of the session's runtime-owned pull request automation controller.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<PrAutoStatusResult> status() {
        return caller.invoke("session.prAuto.status", java.util.Map.of("sessionId", this.sessionId), PrAutoStatusResult.class);
    }

    /**
     * Stops the session's runtime-owned pull request automation controller.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<PrAutoStopResult> stop() {
        return stop(null);
    }

    /**
     * Stops the session's runtime-owned pull request automation controller.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<PrAutoStopResult> stop(SessionPrAutoStopParams params) {
        return caller.invoke("session.prAuto.stop", RpcMapper.optionalSessionParams(params, this.sessionId), PrAutoStopResult.class);
    }

}

/**
 * Target completion goal for a runtime-owned pull request automation controller.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum PrAutoGoal {
    /** The {@code green} variant. */
    GREEN("green"),
    /** The {@code merge} variant. */
    MERGE("merge"),
    /** The {@code changed} variant. */
    CHANGED("changed");

    private final String value;
    PrAutoGoal(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static PrAutoGoal fromValue(String value) {
        return WireJson.enumValue(values(), PrAutoGoal::getValue, value, "PrAutoGoal");
    }
}

/**
 * Lifecycle state of the session's runtime-owned pull request automation controller.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum PrAutoState {
    /** The {@code idle} variant. */
    IDLE("idle"),
    /** The {@code observing} variant. */
    OBSERVING("observing"),
    /** The {@code actionPending} variant. */
    ACTIONPENDING("actionPending"),
    /** The {@code blocked} variant. */
    BLOCKED("blocked"),
    /** The {@code complete} variant. */
    COMPLETE("complete"),
    /** The {@code stopped} variant. */
    STOPPED("stopped");

    private final String value;
    PrAutoState(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static PrAutoState fromValue(String value) {
        return WireJson.enumValue(values(), PrAutoState::getValue, value, "PrAutoState");
    }
}

/**
 * Current status of the session's runtime-owned pull request automation controller.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PrAutoStatusResult(
    /** Whether a pull request automation controller is currently active. */
    @JsonProperty("active") Boolean active,
    /** Current lifecycle state of the controller. */
    @JsonProperty("state") PrAutoState state,
    /** Repository owner for the watched pull request, when configured. */
    @JsonProperty("owner") String owner,
    /** Repository name for the watched pull request, when configured. */
    @JsonProperty("repo") String repo,
    /** Pull request number, when configured. */
    @JsonProperty("number") Long number,
    /** Target goal for the watched pull request, when configured. */
    @JsonProperty("goal") PrAutoGoal goal,
    /** Most recently observed pull request head commit SHA. */
    @JsonProperty("headSha") String headSha,
    /** Current wake transport mode. */
    @JsonProperty("transportMode") PrAutoTransportMode transportMode,
    /** Reason the controller is blocked, when state is blocked. */
    @JsonProperty("blockedReason") String blockedReason,
    /** Concise human-readable status summary. */
    @JsonProperty("summary") String summary,
    /** Configured user prompt or extra instructions for the active controller, when provided. */
    @JsonProperty("instructions") String instructions
) {

    /** {@return a new builder requiring calls to {@code active, state}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean active;
        private PrAutoState state;
        private String owner;
        private String repo;
        private Long number;
        private PrAutoGoal goal;
        private String headSha;
        private PrAutoTransportMode transportMode;
        private String blockedReason;
        private String summary;
        private String instructions;

        /**
         * Required, non-null {@code active}: Whether a pull request automation controller is currently active.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder active(Boolean value) {
            this.active = value;
            return this;
        }

        /**
         * Required, non-null {@code state}: Current lifecycle state of the controller.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder state(PrAutoState value) {
            this.state = value;
            return this;
        }

        /**
         * Optional {@code owner}: Repository owner for the watched pull request, when configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder owner(String value) {
            this.owner = value;
            return this;
        }

        /**
         * Optional {@code repo}: Repository name for the watched pull request, when configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repo(String value) {
            this.repo = value;
            return this;
        }

        /**
         * Optional {@code number}: Pull request number, when configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder number(Long value) {
            this.number = value;
            return this;
        }

        /**
         * Optional {@code goal}: Target goal for the watched pull request, when configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder goal(PrAutoGoal value) {
            this.goal = value;
            return this;
        }

        /**
         * Optional {@code headSha}: Most recently observed pull request head commit SHA.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder headSha(String value) {
            this.headSha = value;
            return this;
        }

        /**
         * Optional {@code transportMode}: Current wake transport mode.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder transportMode(PrAutoTransportMode value) {
            this.transportMode = value;
            return this;
        }

        /**
         * Optional {@code blockedReason}: Reason the controller is blocked, when state is blocked.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder blockedReason(String value) {
            this.blockedReason = value;
            return this;
        }

        /**
         * Optional {@code summary}: Concise human-readable status summary.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder summary(String value) {
            this.summary = value;
            return this;
        }

        /**
         * Optional {@code instructions}: Configured user prompt or extra instructions for the active controller, when
         * provided.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder instructions(String value) {
            this.instructions = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PrAutoStatusResult build() {
            return new PrAutoStatusResult(WireJson.required(active, "active"), WireJson.required(state, "state"), owner, repo, number, goal, headSha, transportMode, blockedReason, summary,
                    instructions);
        }
    }
}

/**
 * Result of stopping the session's runtime-owned pull request automation controller.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PrAutoStopResult(
    /** Whether an active controller was running and stopped by this call. */
    @JsonProperty("stopped") Boolean stopped,
    /** Controller status after stop. */
    @JsonProperty("status") PrAutoStatusResult status
) {

    /** {@return a new builder requiring calls to {@code stopped, status}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean stopped;
        private PrAutoStatusResult status;

        /**
         * Required, non-null {@code stopped}: Whether an active controller was running and stopped by this call.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder stopped(Boolean value) {
            this.stopped = value;
            return this;
        }

        /**
         * Required, non-null {@code status}: Controller status after stop.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder status(PrAutoStatusResult value) {
            this.status = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PrAutoStopResult build() {
            return new PrAutoStopResult(WireJson.required(stopped, "stopped"), WireJson.required(status, "status"));
        }
    }
}

/**
 * Current wake transport mode for the pull request automation controller.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum PrAutoTransportMode {
    /** The {@code sse} variant. */
    SSE("sse"),
    /** The {@code pollingFallback} variant. */
    POLLINGFALLBACK("pollingFallback"),
    /** The {@code inactive} variant. */
    INACTIVE("inactive");

    private final String value;
    PrAutoTransportMode(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static PrAutoTransportMode fromValue(String value) {
        return WireJson.enumValue(values(), PrAutoTransportMode::getValue, value, "PrAutoTransportMode");
    }
}

/**
 * Start or replace the runtime-owned pull request automation controller for the session.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionPrAutoStartParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** GitHub repository owner (organization or user login). */
    @JsonProperty("owner") String owner,
    /** GitHub repository name. */
    @JsonProperty("repo") String repo,
    /** Pull request number. */
    @JsonProperty("number") Long number,
    /** Target goal for the pull request automation loop. */
    @JsonProperty("goal") PrAutoGoal goal,
    /** Optional GitHub host name (defaults to github.com). */
    @JsonProperty("host") String host,
    /** Optional additional user instructions carried into bounded action turns. */
    @JsonProperty("instructions") String instructions
) {

    /** {@return a new builder requiring calls to {@code owner, repo, number, goal}} */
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
        private String owner;
        private String repo;
        private Long number;
        private PrAutoGoal goal;
        private String host;
        private String instructions;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code owner}: GitHub repository owner (organization or user login).
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder owner(String value) {
            this.owner = value;
            return this;
        }

        /**
         * Required, non-null {@code repo}: GitHub repository name.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repo(String value) {
            this.repo = value;
            return this;
        }

        /**
         * Required, non-null {@code number}: Pull request number.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder number(Long value) {
            this.number = value;
            return this;
        }

        /**
         * Required, non-null {@code goal}: Target goal for the pull request automation loop.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder goal(PrAutoGoal value) {
            this.goal = value;
            return this;
        }

        /**
         * Optional {@code host}: Optional GitHub host name (defaults to github.com).
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder host(String value) {
            this.host = value;
            return this;
        }

        /**
         * Optional {@code instructions}: Optional additional user instructions carried into bounded action turns.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder instructions(String value) {
            this.instructions = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionPrAutoStartParams build() {
            return new SessionPrAutoStartParams(sessionId, WireJson.required(owner, "owner"), WireJson.required(repo, "repo"), WireJson.required(number, "number"), WireJson.required(goal, "goal"),
                    host, instructions);
        }
    }
}

/**
 * Stop the session's runtime-owned pull request automation controller.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionPrAutoStopParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Optional target goal that must match the active controller for stop to detach it. */
    @JsonProperty("expectedGoal") PrAutoGoal expectedGoal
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
        private String sessionId;
        private PrAutoGoal expectedGoal;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code expectedGoal}: Optional target goal that must match the active controller for stop to detach
         * it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder expectedGoal(PrAutoGoal value) {
            this.expectedGoal = value;
            return this;
        }

        /** {@return a new record} */
        public SessionPrAutoStopParams build() {
            return new SessionPrAutoStopParams(sessionId, expectedGoal);
        }
    }
}
