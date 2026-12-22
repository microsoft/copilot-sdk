/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code tasks} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionTasksApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionTasksApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Starts a background agent task in the session.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksStartAgentResult> startAgent(SessionTasksStartAgentParams params) {
        return caller.invoke("session.tasks.startAgent", RpcMapper.sessionParams(params, this.sessionId), SessionTasksStartAgentResult.class);
    }

    /**
     * Lists background tasks tracked by the session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksListResult> list() {
        return caller.invoke("session.tasks.list", java.util.Map.of("sessionId", this.sessionId), SessionTasksListResult.class);
    }

    /**
     * Registers a client-owned task, or reclaims an orphaned task belonging to the same extension principal.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksRegisterResult> register(SessionTasksRegisterParams params) {
        return caller.invoke("session.tasks.register", RpcMapper.sessionParams(params, this.sessionId), SessionTasksRegisterResult.class);
    }

    /**
     * Publishes generic progress or a terminal outcome for a client-owned task.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksUpdateResult> update(SessionTasksUpdateParams params) {
        return caller.invoke("session.tasks.update", RpcMapper.sessionParams(params, this.sessionId), SessionTasksUpdateResult.class);
    }

    /**
     * Refreshes metadata for any detached background shells the runtime knows about.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> refresh() {
        return caller.invoke("session.tasks.refresh", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

    /**
     * Waits for all in-flight background tasks and any follow-up turns to settle.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> waitForPending() {
        return caller.invoke("session.tasks.waitForPending", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

    /**
     * Returns progress information for a background task by ID.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksGetProgressResult> getProgress(SessionTasksGetProgressParams params) {
        return caller.invoke("session.tasks.getProgress", RpcMapper.sessionParams(params, this.sessionId), SessionTasksGetProgressResult.class);
    }

    /**
     * Reads a detached shell task's output after a cursor, optionally waiting for new output or for the shell to finish.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksReadOutputResult> readOutput(SessionTasksReadOutputParams params) {
        return caller.invoke("session.tasks.readOutput", RpcMapper.sessionParams(params, this.sessionId), SessionTasksReadOutputResult.class);
    }

    /**
     * Returns the first sync-waiting task that can currently be promoted to background mode.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksGetCurrentPromotableResult> getCurrentPromotable() {
        return caller.invoke("session.tasks.getCurrentPromotable", java.util.Map.of("sessionId", this.sessionId), SessionTasksGetCurrentPromotableResult.class);
    }

    /**
     * Promotes an eligible synchronously-waited task so it continues running in the background.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksPromoteToBackgroundResult> promoteToBackground(SessionTasksPromoteToBackgroundParams params) {
        return caller.invoke("session.tasks.promoteToBackground", RpcMapper.sessionParams(params, this.sessionId), SessionTasksPromoteToBackgroundResult.class);
    }

    /**
     * Atomically promotes the first promotable sync-waiting task to background mode and returns it.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksPromoteCurrentToBackgroundResult> promoteCurrentToBackground() {
        return caller.invoke("session.tasks.promoteCurrentToBackground", java.util.Map.of("sessionId", this.sessionId), SessionTasksPromoteCurrentToBackgroundResult.class);
    }

    /**
     * Cancels a background task.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksCancelResult> cancel(SessionTasksCancelParams params) {
        return caller.invoke("session.tasks.cancel", RpcMapper.sessionParams(params, this.sessionId), SessionTasksCancelResult.class);
    }

    /**
     * Removes a completed or cancelled background task from tracking.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksRemoveResult> remove(SessionTasksRemoveParams params) {
        return caller.invoke("session.tasks.remove", RpcMapper.sessionParams(params, this.sessionId), SessionTasksRemoveResult.class);
    }

    /**
     * Sends a message to a background agent task.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionTasksSendMessageResult> sendMessage(SessionTasksSendMessageParams params) {
        return caller.invoke("session.tasks.sendMessage", RpcMapper.sessionParams(params, this.sessionId), SessionTasksSendMessageResult.class);
    }

}
