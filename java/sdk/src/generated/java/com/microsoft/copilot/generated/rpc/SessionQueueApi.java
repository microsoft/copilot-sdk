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
import java.util.List;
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

/**
 * Whether a deferred-idle drain should run.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record QueueBeginDeferredIdleDrainResult(
    /** True when the host should run finishDeferredIdleDrain asynchronously. */
    @JsonProperty("shouldDrain") Boolean shouldDrain
) {

    /** {@return a new builder requiring calls to {@code shouldDrain}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean shouldDrain;

        /**
         * Required, non-null {@code shouldDrain}: True when the host should run finishDeferredIdleDrain asynchronously.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder shouldDrain(Boolean value) {
            this.shouldDrain = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public QueueBeginDeferredIdleDrainResult build() {
            return new QueueBeginDeferredIdleDrainResult(WireJson.required(shouldDrain, "shouldDrain"));
        }
    }
}

/**
 * Result of enqueueing the resume-pending wake item.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record QueueEnqueueResumePendingResult(
    /** True when a wake item was newly queued. */
    @JsonProperty("queued") Boolean queued
) {

    /** {@return a new builder requiring calls to {@code queued}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean queued;

        /**
         * Required, non-null {@code queued}: True when a wake item was newly queued.
         */
        public Builder queued(Boolean value) {
            this.queued = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public QueueEnqueueResumePendingResult build() {
            return new QueueEnqueueResumePendingResult(WireJson.required(queued, "queued"));
        }
    }
}

/**
 * Action selected by the native deferred-idle drain.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record QueueFinishDeferredIdleDrainResult(
    /** One of none, processQueue, or emitSessionIdle. */
    @JsonProperty("action") String action,
    /** Whether the deferred idle was caused by an aborted foreground turn. */
    @JsonProperty("aborted") Boolean aborted
) {

    /** {@return a new builder requiring calls to {@code action, aborted}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String action;
        private Boolean aborted;

        /**
         * Required, non-null {@code action}: One of none, processQueue, or emitSessionIdle.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder action(String value) {
            this.action = value;
            return this;
        }

        /**
         * Required, non-null {@code aborted}: Whether the deferred idle was caused by an aborted foreground turn.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder aborted(Boolean value) {
            this.aborted = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public QueueFinishDeferredIdleDrainResult build() {
            return new QueueFinishDeferredIdleDrainResult(WireJson.required(action, "action"), WireJson.required(aborted, "aborted"));
        }
    }
}

/**
 * Whether the native queue has pending work.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record QueueHasPendingResult(
    /** True when queued or immediate native work is pending. */
    @JsonProperty("hasPending") Boolean hasPending
) {

    /** {@return a new builder requiring calls to {@code hasPending}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean hasPending;

        /**
         * Required, non-null {@code hasPending}: True when queued or immediate native work is pending.
         */
        public Builder hasPending(Boolean value) {
            this.hasPending = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public QueueHasPendingResult build() {
            return new QueueHasPendingResult(WireJson.required(hasPending, "hasPending"));
        }
    }
}

/**
 * Internal snapshot of native queue state for local session orchestration.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record QueueSnapshotResult(
    /** Queue item identifier of a model switch that has been dequeued but not yet applied. */
    @JsonProperty("inFlightModelChangeId") String inFlightModelChangeId,
    /** User-facing pending items in FIFO order. */
    @JsonProperty("items") List<QueuePendingItems> items,
    /** Immediate steering messages waiting for an active turn. */
    @JsonProperty("steeringMessages") List<String> steeringMessages,
    /** Insertion orders for queued items, aligned with `items`. */
    @JsonProperty("itemOrders") List<Long> itemOrders,
    /** Insertion orders for immediate steering messages, aligned with `steeringMessages`. */
    @JsonProperty("steeringMessageOrders") List<Long> steeringMessageOrders
) {

    /** {@return a new builder requiring calls to {@code items, steeringMessages}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String inFlightModelChangeId;
        private List<QueuePendingItems> items;
        private List<String> steeringMessages;
        private List<Long> itemOrders;
        private List<Long> steeringMessageOrders;

        /**
         * Optional {@code inFlightModelChangeId}: Queue item identifier of a model switch that has been dequeued but
         * not yet applied.
         */
        public Builder inFlightModelChangeId(String value) {
            this.inFlightModelChangeId = value;
            return this;
        }

        /**
         * Required, non-null {@code items}: User-facing pending items in FIFO order.
         */
        public Builder items(List<QueuePendingItems> value) {
            this.items = value;
            return this;
        }

        /**
         * Required, non-null {@code steeringMessages}: Immediate steering messages waiting for an active turn.
         */
        public Builder steeringMessages(List<String> value) {
            this.steeringMessages = value;
            return this;
        }

        /**
         * Optional {@code itemOrders}: Insertion orders for queued items, aligned with `items`.
         */
        public Builder itemOrders(List<Long> value) {
            this.itemOrders = value;
            return this;
        }

        /**
         * Optional {@code steeringMessageOrders}: Insertion orders for immediate steering messages, aligned with
         * `steeringMessages`.
         */
        public Builder steeringMessageOrders(List<Long> value) {
            this.steeringMessageOrders = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public QueueSnapshotResult build() {
            return new QueueSnapshotResult(inFlightModelChangeId, WireJson.required(items, "items"), WireJson.required(steeringMessages, "steeringMessages"), itemOrders, steeringMessageOrders);
        }
    }
}

/**
 * Inputs for starting a deferred-idle drain.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionQueueBeginDeferredIdleDrainParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Whether the host still has active background work. */
    @JsonProperty("activeBackgroundWork") Boolean activeBackgroundWork
) {

    /** {@return a new builder requiring calls to {@code activeBackgroundWork}} */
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
        private Boolean activeBackgroundWork;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code activeBackgroundWork}: Whether the host still has active background work.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder activeBackgroundWork(Boolean value) {
            this.activeBackgroundWork = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionQueueBeginDeferredIdleDrainParams build() {
            return new SessionQueueBeginDeferredIdleDrainParams(sessionId, WireJson.required(activeBackgroundWork, "activeBackgroundWork"));
        }
    }
}

/**
 * Internal filter for consuming queued system notifications.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionQueueConsumeSystemNotificationsParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Opaque runtime-owned filter object. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("filter") Object filter
) {

    /** {@return a new builder requiring calls to {@code filter}} */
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
        private Object filter;
        private boolean $presence1;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Must call this setter for {@code filter}, even if null: Opaque runtime-owned filter object.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder filter(Object value) {
            this.filter = value;
            this.$presence1 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public SessionQueueConsumeSystemNotificationsParams build() {
            return new SessionQueueConsumeSystemNotificationsParams(sessionId, WireJson.required(filter, "filter", $presence1));
        }
    }
}

/**
 * Inputs for marking session.idle deferred in native state.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionQueueDeferSessionIdleParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Whether the deferred idle was caused by an aborted foreground turn. */
    @JsonProperty("aborted") Boolean aborted
) {

    /** {@return a new builder requiring calls to {@code aborted}} */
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
        private Boolean aborted;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code aborted}: Whether the deferred idle was caused by an aborted foreground turn.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder aborted(Boolean value) {
            this.aborted = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionQueueDeferSessionIdleParams build() {
            return new SessionQueueDeferSessionIdleParams(sessionId, WireJson.required(aborted, "aborted"));
        }
    }
}

/**
 * Inputs for completing a deferred-idle drain.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionQueueFinishDeferredIdleDrainParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Whether the host still has active background work. */
    @JsonProperty("activeBackgroundWork") Boolean activeBackgroundWork,
    /** Whether native queued work remains. */
    @JsonProperty("hasPending") Boolean hasPending
) {

    /** {@return a new builder requiring calls to {@code activeBackgroundWork, hasPending}} */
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
        private Boolean activeBackgroundWork;
        private Boolean hasPending;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code activeBackgroundWork}: Whether the host still has active background work.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder activeBackgroundWork(Boolean value) {
            this.activeBackgroundWork = value;
            return this;
        }

        /**
         * Required, non-null {@code hasPending}: Whether native queued work remains.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder hasPending(Boolean value) {
            this.hasPending = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionQueueFinishDeferredIdleDrainParams build() {
            return new SessionQueueFinishDeferredIdleDrainParams(sessionId, WireJson.required(activeBackgroundWork, "activeBackgroundWork"), WireJson.required(hasPending, "hasPending"));
        }
    }
}
