/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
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
