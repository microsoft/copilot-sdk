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
     * Replaces an owned session subscription in release and restore phases. Release returns a generation so the caller can check cancellation before restore. Restore requires the same lease and generation and waits for the authoritative snapshot to apply.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpSessionLeaseResult> reattach(SessionRemoteReattachParams params) {
        return caller.invoke("session.remote.reattach", RpcMapper.sessionParams(params, this.sessionId), AhpSessionLeaseResult.class);
    }

    /**
     * Reads this caller's read-only AHP collaboration and pending-request projection, waiting after an unchanged revision.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpSessionProjectionResult> readProjection(SessionRemoteReadProjectionParams params) {
        return caller.invoke("session.remote.readProjection", RpcMapper.sessionParams(params, this.sessionId), AhpSessionProjectionResult.class);
    }

    /**
     * Submits one message through its originating trusted CLI host's request-owned admission callback. The runtime owns preparation, routing, and the admitted write.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SendResult> sendWithAdmission(SessionRemoteSendWithAdmissionParams params) {
        return caller.invoke("session.remote.sendWithAdmission", RpcMapper.sessionParams(params, this.sessionId), SendResult.class);
    }

    /**
     * Publishes composer or view state through an owned AHP session. The runtime coalesces updates and owns retries.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> publishState(SessionRemotePublishStateParams params) {
        return caller.invoke("session.remote.publishState", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Attaches runtime-owned Mission Control polling and steering to a retained session facade. SDK hosts and ACP clients can follow a cloud task without receiving a bearer token.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<RemoteAttachMissionControlResult> attachMissionControl(SessionRemoteAttachMissionControlParams params) {
        return caller.invoke("session.remote.attachMissionControl", RpcMapper.sessionParams(params, this.sessionId), RemoteAttachMissionControlResult.class);
    }

    /**
     * Waits for an attached cloud task to publish session.start. SDK hosts and ACP clients can distinguish an attached poller from a ready remote host. The caller retains timeout cleanup ownership.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<RemoteWaitForStartResult> waitForStart(SessionRemoteWaitForStartParams params) {
        return caller.invoke("session.remote.waitForStart", RpcMapper.sessionParams(params, this.sessionId), RemoteWaitForStartResult.class);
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
