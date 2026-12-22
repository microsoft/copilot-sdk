/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code plugins.marketplaces} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionPluginsMarketplacesApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionPluginsMarketplacesApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Lists registered and enterprise-managed desired marketplaces using the live session's retained policy.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPluginsMarketplacesListResult> list() {
        return caller.invoke("session.plugins.marketplaces.list", java.util.Map.of("sessionId", this.sessionId), SessionPluginsMarketplacesListResult.class);
    }

    /**
     * Adds a marketplace when permitted by the live session's retained managed policy.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPluginsMarketplacesAddResult> add(SessionPluginsMarketplacesAddParams params) {
        return caller.invoke("session.plugins.marketplaces.add", RpcMapper.sessionParams(params, this.sessionId), SessionPluginsMarketplacesAddResult.class);
    }

    /**
     * Removes a marketplace when permitted by the live session's retained managed policy.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPluginsMarketplacesRemoveResult> remove(SessionPluginsMarketplacesRemoveParams params) {
        return caller.invoke("session.plugins.marketplaces.remove", RpcMapper.sessionParams(params, this.sessionId), SessionPluginsMarketplacesRemoveResult.class);
    }

    /**
     * Browses a marketplace resolved through the live session's working directory and retained managed policy.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPluginsMarketplacesBrowseResult> browse(SessionPluginsMarketplacesBrowseParams params) {
        return caller.invoke("session.plugins.marketplaces.browse", RpcMapper.sessionParams(params, this.sessionId), SessionPluginsMarketplacesBrowseResult.class);
    }

    /**
     * Refreshes marketplaces resolved through the live session's working directory and retained managed policy.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPluginsMarketplacesRefreshResult> refresh() {
        return refresh(null);
    }

    /**
     * Refreshes marketplaces resolved through the live session's working directory and retained managed policy.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPluginsMarketplacesRefreshResult> refresh(SessionPluginsMarketplacesRefreshParams params) {
        return caller.invoke("session.plugins.marketplaces.refresh", RpcMapper.optionalSessionParams(params, this.sessionId), SessionPluginsMarketplacesRefreshResult.class);
    }

    /**
     * Searches all configured plugin marketplaces using the session's authoritative configuration, credentials, working directory, and managed policy. Returns installation state and partial errors. This is not Agent Finder search.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPluginsMarketplacesSearchResult> search(SessionPluginsMarketplacesSearchParams params) {
        return caller.invoke("session.plugins.marketplaces.search", RpcMapper.sessionParams(params, this.sessionId), SessionPluginsMarketplacesSearchResult.class);
    }

    /**
     * Probes a configured marketplace's revision without refreshing or creating its cached checkout.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPluginsMarketplacesCheckUpdateResult> checkUpdate(SessionPluginsMarketplacesCheckUpdateParams params) {
        return caller.invoke("session.plugins.marketplaces.checkUpdate", RpcMapper.sessionParams(params, this.sessionId), SessionPluginsMarketplacesCheckUpdateResult.class);
    }

}
