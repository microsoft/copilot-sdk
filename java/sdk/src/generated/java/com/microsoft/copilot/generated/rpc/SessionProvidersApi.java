/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code providers} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionProvidersApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** API methods for the {@code providers.models} sub-namespace. */
    public final SessionProvidersModelsApi models;

    /** @param caller the RPC transport function */
    SessionProvidersApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
        this.models = new SessionProvidersModelsApi(caller, sessionId);
    }

    /**
     * Returns adapter definitions and supported operations in this session's effective provider catalog, without running discovery. Does not list provider instances or select inference models.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionProvidersGetCatalogResult> getCatalog() {
        return caller.invoke("session.providers.getCatalog", java.util.Map.of("sessionId", this.sessionId), SessionProvidersGetCatalogResult.class);
    }

    /**
     * Discovers reachable instances using an adapter from this session's effective provider catalog and provider-specific discovery input.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionProvidersDiscoverResult> discover(SessionProvidersDiscoverParams params) {
        return caller.invoke("session.providers.discover", RpcMapper.sessionParams(params, this.sessionId), SessionProvidersDiscoverResult.class);
    }

    /**
     * Gets current health and version information for a discovered model-provider instance.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionProvidersGetStatusResult> getStatus(SessionProvidersGetStatusParams params) {
        return caller.invoke("session.providers.getStatus", RpcMapper.sessionParams(params, this.sessionId), SessionProvidersGetStatusResult.class);
    }

}
