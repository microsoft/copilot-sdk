/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code diagnostics} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionDiagnosticsApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** API methods for the {@code diagnostics.lifecycle} sub-namespace. */
    final SessionDiagnosticsLifecycleApi lifecycle;

    /** @param caller the RPC transport function */
    SessionDiagnosticsApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
        this.lifecycle = new SessionDiagnosticsLifecycleApi(caller, sessionId);
    }

    /**
     * Patches configured session diagnostic sources without restarting their producers. Setting a source level to off clears its retained diagnostics and invalidates cursors selecting that source.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionDiagnosticsConfigureResult> configure(SessionDiagnosticsConfigureParams params) {
        return caller.invoke("session.diagnostics.configure", RpcMapper.sessionParams(params, this.sessionId), SessionDiagnosticsConfigureResult.class);
    }

    /**
     * Reads a bounded batch of retained session diagnostics for the selected sources. Records are never consumed and each reader advances independently through its opaque cursor.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionDiagnosticsReadResult> read(SessionDiagnosticsReadParams params) {
        return caller.invoke("session.diagnostics.read", RpcMapper.sessionParams(params, this.sessionId), SessionDiagnosticsReadResult.class);
    }

}
