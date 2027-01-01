/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code remote} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionRemoteApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionRemoteApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Gets this session's runtime-registered Mission Control task URL, or null without an attachment. SDK clients can display task links without reconstructing service-specific URLs.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionRemoteGetFrontendUrlResult> getFrontendUrl() {
        return getFrontendUrl(null);
    }

    /**
     * Gets this session's runtime-registered Mission Control task URL, or null without an attachment. SDK clients can display task links without reconstructing service-specific URLs.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionRemoteGetFrontendUrlResult> getFrontendUrl(SessionRemoteGetFrontendUrlParams params) {
        return caller.invoke("session.remote.getFrontendUrl", RpcMapper.optionalSessionParams(params, this.sessionId), SessionRemoteGetFrontendUrlResult.class);
    }

    /**
     * Enables remote session export or steering.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionRemoteEnableResult> enable(SessionRemoteEnableParams params) {
        return caller.invoke("session.remote.enable", RpcMapper.sessionParams(params, this.sessionId), SessionRemoteEnableResult.class);
    }

    /**
     * Disables remote session export and steering.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> disable() {
        return caller.invoke("session.remote.disable", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

    /**
     * Persists a remote-steerability change emitted by the host as a session event.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> notifySteerableChanged(SessionRemoteNotifySteerableChangedParams params) {
        return caller.invoke("session.remote.notifySteerableChanged", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

}
