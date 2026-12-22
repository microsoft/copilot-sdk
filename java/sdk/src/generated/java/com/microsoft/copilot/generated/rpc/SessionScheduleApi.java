/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code schedule} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionScheduleApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionScheduleApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Lists the session's currently active scheduled prompts.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionScheduleListResult> list() {
        return caller.invoke("session.schedule.list", java.util.Map.of("sessionId", this.sessionId), SessionScheduleListResult.class);
    }

    /**
     * Hydrates the native schedule registry from persisted session events.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> hydrate() {
        return caller.invoke("session.schedule.hydrate", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

    /**
     * Reports whether the session has an active self-paced scheduled prompt.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ScheduleHasSelfPacedResult> hasSelfPaced() {
        return caller.invoke("session.schedule.hasSelfPaced", java.util.Map.of("sessionId", this.sessionId), ScheduleHasSelfPacedResult.class);
    }

    /**
     * Registers a relative-interval scheduled prompt.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ScheduleAddResult> add(SessionScheduleAddParams params) {
        return caller.invoke("session.schedule.add", RpcMapper.sessionParams(params, this.sessionId), ScheduleAddResult.class);
    }

    /**
     * Registers a recurring cron scheduled prompt.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ScheduleAddResult> addCron(SessionScheduleAddCronParams params) {
        return caller.invoke("session.schedule.addCron", RpcMapper.sessionParams(params, this.sessionId), ScheduleAddResult.class);
    }

    /**
     * Registers an absolute-time scheduled prompt.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ScheduleAddResult> addAt(SessionScheduleAddAtParams params) {
        return caller.invoke("session.schedule.addAt", RpcMapper.sessionParams(params, this.sessionId), ScheduleAddResult.class);
    }

    /**
     * Registers a self-paced scheduled prompt.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ScheduleAddResult> addSelfPaced(SessionScheduleAddSelfPacedParams params) {
        return caller.invoke("session.schedule.addSelfPaced", RpcMapper.sessionParams(params, this.sessionId), ScheduleAddResult.class);
    }

    /**
     * Re-arms an active self-paced scheduled prompt.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ScheduleAddResult> rearmSelfPaced(SessionScheduleRearmSelfPacedParams params) {
        return caller.invoke("session.schedule.rearmSelfPaced", RpcMapper.sessionParams(params, this.sessionId), ScheduleAddResult.class);
    }

    /**
     * Removes a scheduled prompt by id.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionScheduleStopResult> stop(SessionScheduleStopParams params) {
        return caller.invoke("session.schedule.stop", RpcMapper.sessionParams(params, this.sessionId), SessionScheduleStopResult.class);
    }

}
