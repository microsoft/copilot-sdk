/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code host} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionHostApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionHostApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Updates transient callback and queue controls owned by the original private embedding host. Foreign and extension connections cannot update these controls.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostUpdateControlsResult> updateControls(SessionHostUpdateControlsParams params) {
        return caller.invoke("session.host.updateControls", RpcMapper.sessionParams(params, this.sessionId), HostUpdateControlsResult.class);
    }

    /**
     * Returns the callback file sinks currently stored for the session. The original host reads them to configure its trajectory and events-log writers.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostCallbackFileSinksResult> getCallbackFileSinks() {
        return caller.invoke("session.host.getCallbackFileSinks", java.util.Map.of("sessionId", this.sessionId), HostCallbackFileSinksResult.class);
    }

    /**
     * Waits until this canonical session generation starts disposal or this original host attachment closes. The original host uses this subscription to release its SDK handles and callback channels.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> watchClose() {
        return caller.invoke("session.host.watchClose", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

}
