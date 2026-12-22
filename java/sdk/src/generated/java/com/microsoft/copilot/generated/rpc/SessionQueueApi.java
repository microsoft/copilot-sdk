/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code queue} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionQueueApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionQueueApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Returns the local session's pending user-facing queued items and steering messages.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueuePendingItemsResult> pendingItems() {
        return caller.invoke("session.queue.pendingItems", java.util.Map.of("sessionId", this.sessionId), SessionQueuePendingItemsResult.class);
    }

    /**
     * Returns the internal native queue snapshot for in-process session orchestration.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<QueueSnapshotResult> snapshot() {
        return caller.invoke("session.queue.snapshot", java.util.Map.of("sessionId", this.sessionId), QueueSnapshotResult.class);
    }

    /**
     * Moves an addressable queued item to a public visible position.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueueMoveItemResult> moveItem(SessionQueueMoveItemParams params) {
        return caller.invoke("session.queue.moveItem", RpcMapper.sessionParams(params, this.sessionId), SessionQueueMoveItemResult.class);
    }

    /**
     * Inserts a new queued message at a public visible position.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueueInsertAtResult> insertAt(SessionQueueInsertAtParams params) {
        return caller.invoke("session.queue.insertAt", RpcMapper.sessionParams(params, this.sessionId), SessionQueueInsertAtResult.class);
    }

    /**
     * Removes an addressable queued item by its stable id.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueueRemoveAtResult> removeAt(SessionQueueRemoveAtParams params) {
        return caller.invoke("session.queue.removeAt", RpcMapper.sessionParams(params, this.sessionId), SessionQueueRemoveAtResult.class);
    }

    /**
     * Updates the text of an addressable single-message queue item.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueueUpdateTextResult> updateText(SessionQueueUpdateTextParams params) {
        return caller.invoke("session.queue.updateText", RpcMapper.sessionParams(params, this.sessionId), SessionQueueUpdateTextResult.class);
    }

    /**
     * Atomically withdraws an unchanged user message of a local session: from the queued or steering lane while unconsumed, or from the running turn it started while the model has not answered it and nothing the user sent after it is pending. Withdrawing from the running turn interrupts that turn and removes its events from history. A client retaining the original draft may restore it only when removed is true.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueueWithdrawMessageResult> withdrawMessage(SessionQueueWithdrawMessageParams params) {
        return caller.invoke("session.queue.withdrawMessage", RpcMapper.sessionParams(params, this.sessionId), SessionQueueWithdrawMessageResult.class);
    }

    /**
     * Atomically appends text and attachments to an unchanged, unconsumed local steering message. Returns updated=false if delivery or withdrawal already claimed the message.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueueAppendSteeringResult> appendSteering(SessionQueueAppendSteeringParams params) {
        return caller.invoke("session.queue.appendSteering", RpcMapper.sessionParams(params, this.sessionId), SessionQueueAppendSteeringResult.class);
    }

    /**
     * Duplicates an addressable queued item immediately after its source.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueueDuplicateAtResult> duplicateAt(SessionQueueDuplicateAtParams params) {
        return caller.invoke("session.queue.duplicateAt", RpcMapper.sessionParams(params, this.sessionId), SessionQueueDuplicateAtResult.class);
    }

    /**
     * Acquires or releases the queued-lane drain pause.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> setDrainPaused(SessionQueueSetDrainPausedParams params) {
        return caller.invoke("session.queue.setDrainPaused", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Moves an addressable queued message into the live turn's steering lane.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueueSendNowResult> sendNow(SessionQueueSendNowParams params) {
        return caller.invoke("session.queue.sendNow", RpcMapper.sessionParams(params, this.sessionId), SessionQueueSendNowResult.class);
    }

    /**
     * Reports whether the local session has native queued work pending.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<QueueHasPendingResult> hasPending() {
        return caller.invoke("session.queue.hasPending", java.util.Map.of("sessionId", this.sessionId), QueueHasPendingResult.class);
    }

    /**
     * Begins a native deferred-idle drain when background work has quiesced.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<QueueBeginDeferredIdleDrainResult> beginDeferredIdleDrain(SessionQueueBeginDeferredIdleDrainParams params) {
        return caller.invoke("session.queue.beginDeferredIdleDrain", RpcMapper.sessionParams(params, this.sessionId), QueueBeginDeferredIdleDrainResult.class);
    }

    /**
     * Finishes a native deferred-idle drain and reports whether to drain queue work or emit idle.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<QueueFinishDeferredIdleDrainResult> finishDeferredIdleDrain(SessionQueueFinishDeferredIdleDrainParams params) {
        return caller.invoke("session.queue.finishDeferredIdleDrain", RpcMapper.sessionParams(params, this.sessionId), QueueFinishDeferredIdleDrainResult.class);
    }

    /**
     * Marks session.idle as deferred by native background work state.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> deferSessionIdle(SessionQueueDeferSessionIdleParams params) {
        return caller.invoke("session.queue.deferSessionIdle", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Removes the most recently queued user-facing item (LIFO).
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionQueueRemoveMostRecentResult> removeMostRecent() {
        return caller.invoke("session.queue.removeMostRecent", java.util.Map.of("sessionId", this.sessionId), SessionQueueRemoveMostRecentResult.class);
    }

    /**
     * Clears all pending queued items on the local session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> clear() {
        return caller.invoke("session.queue.clear", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

    /**
     * Consumes queued native system notifications matching an internal filter.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<QueueRemoveMostRecentResult> consumeSystemNotifications(SessionQueueConsumeSystemNotificationsParams params) {
        return caller.invoke("session.queue.consumeSystemNotifications", RpcMapper.sessionParams(params, this.sessionId), QueueRemoveMostRecentResult.class);
    }

    /**
     * Enqueues the internal resume-pending wake item when orphan handling needs a follow-up turn.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<QueueEnqueueResumePendingResult> enqueueResumePending() {
        return caller.invoke("session.queue.enqueueResumePending", java.util.Map.of("sessionId", this.sessionId), QueueEnqueueResumePendingResult.class);
    }

    /**
     * Drains the native local-session work queue for in-process session orchestration.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> process() {
        return caller.invoke("session.queue.process", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

}
