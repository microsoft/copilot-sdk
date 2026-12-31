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
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code commands} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionCommandsApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionCommandsApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Lists slash commands available in the session.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionCommandsListResult> list() {
        return list(null);
    }

    /**
     * Lists slash commands available in the session.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionCommandsListResult> list(SessionCommandsListParams params) {
        return caller.invoke("session.commands.list", RpcMapper.optionalSessionParams(params, this.sessionId), SessionCommandsListResult.class);
    }

    /**
     * Invokes a slash command in the session.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SlashCommandInvocationResult> invoke(SessionCommandsInvokeParams params) {
        return caller.invoke("session.commands.invoke", RpcMapper.sessionParams(params, this.sessionId), SlashCommandInvocationResult.class);
    }

    /**
     * Finalizes persistence associated with a client-applied slash-command effect.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CommandsFinalizeInvocationEffectResult> finalizeInvocationEffect(SessionCommandsFinalizeInvocationEffectParams params) {
        return caller.invoke("session.commands.finalizeInvocationEffect", RpcMapper.sessionParams(params, this.sessionId), CommandsFinalizeInvocationEffectResult.class);
    }

    /**
     * Reports completion of a pending client-handled slash command.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionCommandsHandlePendingCommandResult> handlePendingCommand(SessionCommandsHandlePendingCommandParams params) {
        return caller.invoke("session.commands.handlePendingCommand", RpcMapper.sessionParams(params, this.sessionId), SessionCommandsHandlePendingCommandResult.class);
    }

    /**
     * Executes a slash command synchronously and returns any error.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionCommandsExecuteResult> execute(SessionCommandsExecuteParams params) {
        return caller.invoke("session.commands.execute", RpcMapper.sessionParams(params, this.sessionId), SessionCommandsExecuteResult.class);
    }

    /**
     * Enqueues a slash command for FIFO processing on the local session.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<EnqueueCommandResult> enqueue(SessionCommandsEnqueueParams params) {
        return caller.invoke("session.commands.enqueue", RpcMapper.sessionParams(params, this.sessionId), EnqueueCommandResult.class);
    }

    /**
     * Reports whether the host actually executed a queued command and whether to continue processing.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionCommandsRespondToQueuedCommandResult> respondToQueuedCommand(SessionCommandsRespondToQueuedCommandParams params) {
        return caller.invoke("session.commands.respondToQueuedCommand", RpcMapper.sessionParams(params, this.sessionId), SessionCommandsRespondToQueuedCommandResult.class);
    }

    /**
     * Reports that the host's execution of a queued command started or stopped waiting for runtime state, so lifecycle progress can attribute the wait. Observational only: it never changes command execution.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CommandsReportQueuedCommandWaitResult> reportQueuedCommandWait(SessionCommandsReportQueuedCommandWaitParams params) {
        return caller.invoke("session.commands.reportQueuedCommandWait", RpcMapper.sessionParams(params, this.sessionId), CommandsReportQueuedCommandWaitResult.class);
    }

}

/**
 * Whether finalizing the invocation effect succeeded, and the failure reason when it did not.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CommandsFinalizeInvocationEffectResult(
    /** Whether the pending invocation effect was finalized successfully. */
    @JsonProperty("success") Boolean success,
    /** Failure reason when the invocation effect could not be finalized. */
    @JsonProperty("error") String error
) {

    /** {@return a new builder requiring calls to {@code success}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean success;
        private String error;

        /**
         * Required, non-null {@code success}: Whether the pending invocation effect was finalized successfully.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder success(Boolean value) {
            this.success = value;
            return this;
        }

        /**
         * Optional {@code error}: Failure reason when the invocation effect could not be finalized.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder error(String value) {
            this.error = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CommandsFinalizeInvocationEffectResult build() {
            return new CommandsFinalizeInvocationEffectResult(WireJson.required(success, "success"), error);
        }
    }
}

/**
 * Whether a pending slash-command invocation effect was applied or cancelled by the host.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum CommandsInvocationEffectOutcome {
    /** The {@code applied} variant. */
    APPLIED("applied"),
    /** The {@code cancelled} variant. */
    CANCELLED("cancelled");

    private final String value;
    CommandsInvocationEffectOutcome(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static CommandsInvocationEffectOutcome fromValue(String value) {
        return WireJson.enumValue(values(), CommandsInvocationEffectOutcome::getValue, value, "CommandsInvocationEffectOutcome");
    }
}

/**
 * Whether the runtime recorded the queued-command wait.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CommandsReportQueuedCommandWaitResult(
    /** False when the queued command is no longer pending or the awaited state is not observed. */
    @JsonProperty("recorded") Boolean recorded
) {

    /** {@return a new builder requiring calls to {@code recorded}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean recorded;

        /**
         * Required, non-null {@code recorded}: False when the queued command is no longer pending or the awaited state
         * is not observed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder recorded(Boolean value) {
            this.recorded = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CommandsReportQueuedCommandWaitResult build() {
            return new CommandsReportQueuedCommandWaitResult(WireJson.required(recorded, "recorded"));
        }
    }
}

/**
 * Runtime state a host waits for while it executes a queued command.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum QueuedCommandWaitRequirement {
    /** The {@code managed-policy-published} variant. */
    MANAGED_POLICY_PUBLISHED("managed-policy-published");

    private final String value;
    QueuedCommandWaitRequirement(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static QueuedCommandWaitRequirement fromValue(String value) {
        return WireJson.enumValue(values(), QueuedCommandWaitRequirement::getValue, value, "QueuedCommandWaitRequirement");
    }
}

/**
 * The pending slash-command invocation effect to finalize, plus whether the host applied or cancelled it.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionCommandsFinalizeInvocationEffectParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** The slash-command result object that produced the pending effect, echoed back unchanged. */
    @JsonProperty("effect") Map<String, Object> effect,
    /** Whether the host applied or cancelled the pending invocation effect. */
    @JsonProperty("outcome") CommandsInvocationEffectOutcome outcome
) {

    /** {@return a new builder requiring calls to {@code effect, outcome}} */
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
        private Map<String, Object> effect;
        private CommandsInvocationEffectOutcome outcome;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code effect}: The slash-command result object that produced the pending effect, echoed
         * back unchanged.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder effect(Map<String, Object> value) {
            this.effect = value;
            return this;
        }

        /**
         * Required, non-null {@code outcome}: Whether the host applied or cancelled the pending invocation effect.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder outcome(CommandsInvocationEffectOutcome value) {
            this.outcome = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionCommandsFinalizeInvocationEffectParams build() {
            return new SessionCommandsFinalizeInvocationEffectParams(sessionId, WireJson.required(effect, "effect"), WireJson.required(outcome, "outcome"));
        }
    }
}

/**
 * Host report that its execution of a queued command started or stopped waiting for runtime state. The report is observational and never changes command execution.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionCommandsReportQueuedCommandWaitParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Request ID from the `command.queued` event the host is executing. */
    @JsonProperty("requestId") String requestId,
    /** Stable identity of the account whose managed policy the host awaits. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("accountIdentity") String accountIdentity,
    /** Runtime state the host waits for. */
    @JsonProperty("requirement") QueuedCommandWaitRequirement requirement,
    /** True when the wait starts and false when it ends. */
    @JsonProperty("waiting") Boolean waiting
) {

    /** {@return a new builder requiring calls to {@code requestId, accountIdentity, requirement, waiting}} */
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
        private String requestId;
        private String accountIdentity;
        private boolean $presence2;
        private QueuedCommandWaitRequirement requirement;
        private Boolean waiting;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code requestId}: Request ID from the `command.queued` event the host is executing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requestId(String value) {
            this.requestId = value;
            return this;
        }

        /**
         * Must call this setter for {@code accountIdentity}, even if null: Stable identity of the account whose managed
         * policy the host awaits.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder accountIdentity(String value) {
            this.accountIdentity = value;
            this.$presence2 = true;
            return this;
        }

        /**
         * Required, non-null {@code requirement}: Runtime state the host waits for.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requirement(QueuedCommandWaitRequirement value) {
            this.requirement = value;
            return this;
        }

        /**
         * Required, non-null {@code waiting}: True when the wait starts and false when it ends.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder waiting(Boolean value) {
            this.waiting = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionCommandsReportQueuedCommandWaitParams build() {
            return new SessionCommandsReportQueuedCommandWaitParams(sessionId, WireJson.required(requestId, "requestId"), WireJson.required(accountIdentity, "accountIdentity", $presence2),
                    WireJson.required(requirement, "requirement"), WireJson.required(waiting, "waiting"));
        }
    }
}
