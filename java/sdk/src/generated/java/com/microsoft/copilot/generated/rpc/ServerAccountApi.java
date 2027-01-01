/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code account} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerAccountApi {

    private final RpcCaller caller;

    /** API methods for the {@code account.authProvider} sub-namespace. */
    public final ServerAccountAuthProviderApi authProvider;
    /** API methods for the {@code account.authenticate} sub-namespace. */
    public final ServerAccountAuthenticateApi authenticate;
    /** API methods for the {@code account.webReauthorize} sub-namespace. */
    final ServerAccountWebReauthorizeApi webReauthorize;

    /** @param caller the RPC transport function */
    ServerAccountApi(RpcCaller caller) {
        this.caller = caller;
        this.authProvider = new ServerAccountAuthProviderApi(caller);
        this.authenticate = new ServerAccountAuthenticateApi(caller);
        this.webReauthorize = new ServerAccountWebReauthorizeApi(caller);
    }

    /**
     * Gets quota for the connection's default account, a saved account, or an explicit GitHub token.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AccountGetQuotaResult> getQuota() {
        return getQuota(null);
    }

    /**
     * Gets quota for the connection's default account, a saved account, or an explicit GitHub token.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AccountGetQuotaResult> getQuota(AccountGetQuotaParams params) {
        return caller.invoke("account.getQuota", params == null ? java.util.Map.of() : params, AccountGetQuotaResult.class);
    }

    /**
     * Gets the currently active authentication credentials from the global auth manager.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AccountGetCurrentAuthResult> getCurrentAuth() {
        return caller.invoke("account.getCurrentAuth", java.util.Map.of(), AccountGetCurrentAuthResult.class);
    }

    /**
     * Gets all authenticated users available for account switching.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<List<AccountAllUsers>> getAllUsers() {
        return caller.invoke("account.getAllUsers", java.util.Map.of(), RpcMapper.INSTANCE.getTypeFactory().constructCollectionType(List.class, AccountAllUsers.class));
    }

    /**
     * Lists the calling connection's saved accounts, including identities with unavailable credentials. Does not include external credentials or session-specific state.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<List<Account>> list() {
        return caller.invoke("account.list", java.util.Map.of(), RpcMapper.INSTANCE.getTypeFactory().constructCollectionType(List.class, Account.class));
    }

    /**
     * Validates and stores authentication credentials. When login is omitted, resolves the authenticated user from the token before persistence.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AccountLoginResult> login(AccountLoginParams params) {
        return caller.invoke("account.login", params, AccountLoginResult.class);
    }

    /**
     * Removes user authentication from keychain and persisted state.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> logout(AccountLogoutParams params) {
        return caller.invoke("account.logout", params, Void.class);
    }

    /**
     * Signs out the original connection's active Copilot-managed GitHub identity and clears its active authentication publication. Returns false when no identity exists. Refuses credentials owned by an environment variable, GitHub CLI, or an external host before changing authentication. Unlike account.logout, this does not immediately select a different saved account.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Boolean> logoutCurrent() {
        return caller.invoke("account.logoutCurrent", java.util.Map.of(), Boolean.class);
    }

}
