/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code connectors.gitHubCliAuthorization} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionConnectorsGitHubCliAuthorizationApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionConnectorsGitHubCliAuthorizationApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Starts `gh auth refresh` to add the Connector scopes to the session's current GitHub CLI account. The selection ID must match the session's current credential. The flow belongs to this connection, and closing the connection abandons it.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ConnectorGitHubCliAuthorizationBegun> begin(SessionConnectorsGitHubCliAuthorizationBeginParams params) {
        return caller.invoke("session.connectors.gitHubCliAuthorization.begin", RpcMapper.sessionParams(params, this.sessionId), ConnectorGitHubCliAuthorizationBegun.class);
    }

    /**
     * Reads the GitHub CLI instructions written so far. The output can contain a one-time code.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ConnectorGitHubCliAuthorizationOutput> readOutput(SessionConnectorsGitHubCliAuthorizationReadOutputParams params) {
        return caller.invoke("session.connectors.gitHubCliAuthorization.readOutput", RpcMapper.sessionParams(params, this.sessionId), ConnectorGitHubCliAuthorizationOutput.class);
    }

    /**
     * Waits for GitHub CLI authorization to finish and verifies that gh still uses the original account. Returns the refreshed credential-source selection and credential-free identity. It does not change the session credential.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SessionAuthState> complete(SessionConnectorsGitHubCliAuthorizationCompleteParams params) {
        return caller.invoke("session.connectors.gitHubCliAuthorization.complete", RpcMapper.sessionParams(params, this.sessionId), SessionAuthState.class);
    }

    /**
     * Applies the verified GitHub CLI credential to the session. The flow ends when this succeeds.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> apply(SessionConnectorsGitHubCliAuthorizationApplyParams params) {
        return caller.invoke("session.connectors.gitHubCliAuthorization.apply", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Requests cancellation of a running GitHub CLI authorization. Call abandon to end the flow.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> cancel(SessionConnectorsGitHubCliAuthorizationCancelParams params) {
        return caller.invoke("session.connectors.gitHubCliAuthorization.cancel", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Ends the flow without applying it. When gh already rotated the credential, restores the session's previous credential if possible. Returns the credential the session was left on after an abandoned or failed apply, or null.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @return a future that completes with the {@code SessionAuthState} value,
     *     or {@code null} when the result is absent. Callers must handle the
     *     {@code null} completion value.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SessionAuthState> abandon(SessionConnectorsGitHubCliAuthorizationAbandonParams params) {
        return caller.invoke("session.connectors.gitHubCliAuthorization.abandon", RpcMapper.sessionParams(params, this.sessionId), SessionAuthState.class);
    }

}
