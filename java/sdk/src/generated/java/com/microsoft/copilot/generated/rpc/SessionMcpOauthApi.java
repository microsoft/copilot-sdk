/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code mcp.oauth} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionMcpOauthApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionMcpOauthApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Resolves a pending MCP OAuth request with a host-provided token, cancellation, or a noninteractive runtime refresh handoff when the request advertises runtimeRefreshSupported. Acceptance resolves the host response, not credential installation, reconnect, or the original tool invocation.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionMcpOauthHandlePendingRequestResult> handlePendingRequest(SessionMcpOauthHandlePendingRequestParams params) {
        return caller.invoke("session.mcp.oauth.handlePendingRequest", RpcMapper.sessionParams(params, this.sessionId), SessionMcpOauthHandlePendingRequestResult.class);
    }

    /**
     * Notifies the session that MCP OAuth authentication succeeded and updated credentials were persisted, so cached tool definitions can be refreshed.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> authenticationStateChanged(SessionMcpOauthAuthenticationStateChangedParams params) {
        return caller.invoke("session.mcp.oauth.authenticationStateChanged", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Prepares an inert, expiring owned OAuth login bound to the original session requester and exact installation. Does not activate, connect, read credentials or open a browser.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionMcpOauthPrepareLoginResult> prepareLogin(SessionMcpOauthPrepareLoginParams params) {
        return caller.invoke("session.mcp.oauth.prepareLogin", RpcMapper.sessionParams(params, this.sessionId), SessionMcpOauthPrepareLoginResult.class);
    }

    /**
     * Reserves a host-driven OAuth flow identity before authentication or cancellation.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> prepareFlow(SessionMcpOauthPrepareFlowParams params) {
        return caller.invoke("session.mcp.oauth.prepareFlow", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Cancels an exact host-driven OAuth flow on its original session requester.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> cancelFlow(SessionMcpOauthCancelFlowParams params) {
        return caller.invoke("session.mcp.oauth.cancelFlow", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Authenticates an arbitrary MCP URL through the original session credential owner, with correlated host progress and authorization callbacks.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpOauthAuthenticateResult> authenticate(SessionMcpOauthAuthenticateParams params) {
        return caller.invoke("session.mcp.oauth.authenticate", RpcMapper.sessionParams(params, this.sessionId), McpOauthAuthenticateResult.class);
    }

    /**
     * Checks whether the selected MCP credential owner has a valid access token.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Boolean> hasValidTokens(SessionMcpOauthHasValidTokensParams params) {
        return caller.invoke("session.mcp.oauth.hasValidTokens", RpcMapper.sessionParams(params, this.sessionId), Boolean.class);
    }

    /**
     * Attempts silent MCP token refresh without opening a browser.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Boolean> tryRefreshTokens(SessionMcpOauthTryRefreshTokensParams params) {
        return caller.invoke("session.mcp.oauth.tryRefreshTokens", RpcMapper.sessionParams(params, this.sessionId), Boolean.class);
    }

    /**
     * Stores a confidential MCP client's static secret in its selected credential owner.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> saveStaticClientSecret(SessionMcpOauthSaveStaticClientSecretParams params) {
        return caller.invoke("session.mcp.oauth.saveStaticClientSecret", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Releases an explicit host-owned MCP OAuth store on its original session requester.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> disposeStore(SessionMcpOauthDisposeStoreParams params) {
        return caller.invoke("session.mcp.oauth.disposeStore", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Completes a tokenless initialize handshake for an unsaved remote MCP URL, preserving session egress and the refusing authentication challenge.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpOauthTestConnectionResult> testConnection(SessionMcpOauthTestConnectionParams params) {
        return caller.invoke("session.mcp.oauth.testConnection", RpcMapper.sessionParams(params, this.sessionId), McpOauthTestConnectionResult.class);
    }

    /**
     * Derives an MCP credential key through the selected session account and store owner.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<String> storeKey(SessionMcpOauthStoreKeyParams params) {
        return caller.invoke("session.mcp.oauth.storeKey", RpcMapper.sessionParams(params, this.sessionId), String.class);
    }

    /**
     * Starts OAuth authentication for a remote MCP server. Owned servers require the original one-use prepareLogin handle and exact installation ID; manual servers retain the existing direct login behaviour.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionMcpOauthLoginResult> login(SessionMcpOauthLoginParams params) {
        return caller.invoke("session.mcp.oauth.login", RpcMapper.sessionParams(params, this.sessionId), SessionMcpOauthLoginResult.class);
    }

    /**
     * Completes a runtime-managed MCP OAuth login after the authorization server redirects to a host-managed callback URL.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> complete(SessionMcpOauthCompleteParams params) {
        return caller.invoke("session.mcp.oauth.complete", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Passively probes a configured remote MCP server to classify whether OAuth is required or a cached/override token is accepted. Does not start OAuth, emit pending OAuth requests, or mutate MCP connection state.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<McpOauthProbeResult> probe(SessionMcpOauthProbeParams params) {
        return caller.invoke("session.mcp.oauth.probe", RpcMapper.sessionParams(params, this.sessionId), McpOauthProbeResult.class);
    }

    /**
     * Cancels the exact owned OAuth login issued to this original session requester, without clearing shared credentials.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionMcpOauthCancelLoginResult> cancelLogin(SessionMcpOauthCancelLoginParams params) {
        return caller.invoke("session.mcp.oauth.cancelLogin", RpcMapper.sessionParams(params, this.sessionId), SessionMcpOauthCancelLoginResult.class);
    }

    /**
     * Responds to a pending MCP OAuth authorization request by its request id.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionMcpOauthRespondResult> respond(SessionMcpOauthRespondParams params) {
        return caller.invoke("session.mcp.oauth.respond", RpcMapper.sessionParams(params, this.sessionId), SessionMcpOauthRespondResult.class);
    }

}
