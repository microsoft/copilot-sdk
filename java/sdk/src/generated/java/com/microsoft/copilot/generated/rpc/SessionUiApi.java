/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code ui} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionUiApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionUiApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Reads transient prompts and native service state for an attached conversation view.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiSnapshotResult> snapshot() {
        return caller.invoke("session.ui.snapshot", java.util.Map.of("sessionId", this.sessionId), SessionUiSnapshotResult.class);
    }

    /**
     * Runs a transient no-tools model query against the current conversation context.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiEphemeralQueryResult> ephemeralQuery(SessionUiEphemeralQueryParams params) {
        return caller.invoke("session.ui.ephemeralQuery", RpcMapper.sessionParams(params, this.sessionId), SessionUiEphemeralQueryResult.class);
    }

    /**
     * Requests structured input from a UI-capable client.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiElicitationResult> elicitation(SessionUiElicitationParams params) {
        return caller.invoke("session.ui.elicitation", RpcMapper.sessionParams(params, this.sessionId), SessionUiElicitationResult.class);
    }

    /**
     * Provides the user response for a pending elicitation request.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiHandlePendingElicitationResult> handlePendingElicitation(SessionUiHandlePendingElicitationParams params) {
        return caller.invoke("session.ui.handlePendingElicitation", RpcMapper.sessionParams(params, this.sessionId), SessionUiHandlePendingElicitationResult.class);
    }

    /**
     * Records one positive or negative rating for a live Fusion feedback request in this session. Optional nonempty written detail is accepted only with a negative rating. Unknown, invalid, cross-session, and duplicate submissions return RPC errors. Returns null on success.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> handlePendingFusionFeedback(SessionUiHandlePendingFusionFeedbackParams params) {
        return caller.invoke("session.ui.handlePendingFusionFeedback", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Adds nonempty written detail once to an already accepted negative Fusion rating in this session. Unknown, invalid, cross-session, premature, and duplicate submissions return RPC errors. Returns null on success.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> submitFusionFeedbackDetail(SessionUiSubmitFusionFeedbackDetailParams params) {
        return caller.invoke("session.ui.submitFusionFeedbackDetail", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Resolves a pending elicitation request after direct interaction in the trusted in-process client or authenticated owning host. Only a response to the built-in ask_user tool becomes trusted human evidence; a decline or dismissal records the person's refusal, which grants nothing.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<UIElicitationResult> handleHumanAskUser(SessionUiHandleHumanAskUserParams params) {
        return caller.invoke("session.ui.handleHumanAskUser", RpcMapper.sessionParams(params, this.sessionId), UIElicitationResult.class);
    }

    /**
     * Resolves a pending `user_input.requested` event with the user's response.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiHandlePendingUserInputResult> handlePendingUserInput(SessionUiHandlePendingUserInputParams params) {
        return caller.invoke("session.ui.handlePendingUserInput", RpcMapper.sessionParams(params, this.sessionId), SessionUiHandlePendingUserInputResult.class);
    }

    /**
     * Resolves a pending `user_input.requested` event after direct interaction in the trusted in-process client or authenticated owning host.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<UIHandlePendingResult> handleHumanUserInput(SessionUiHandleHumanUserInputParams params) {
        return caller.invoke("session.ui.handleHumanUserInput", RpcMapper.sessionParams(params, this.sessionId), UIHandlePendingResult.class);
    }

    /**
     * Resolves a pending `sampling.requested` event with a sampling result, or rejects it.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiHandlePendingSamplingResult> handlePendingSampling(SessionUiHandlePendingSamplingParams params) {
        return caller.invoke("session.ui.handlePendingSampling", RpcMapper.sessionParams(params, this.sessionId), SessionUiHandlePendingSamplingResult.class);
    }

    /**
     * Resolves a pending `auto_mode_switch.requested` event with the user's accept/decline decision.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiHandlePendingAutoModeSwitchResult> handlePendingAutoModeSwitch(SessionUiHandlePendingAutoModeSwitchParams params) {
        return caller.invoke("session.ui.handlePendingAutoModeSwitch", RpcMapper.sessionParams(params, this.sessionId), SessionUiHandlePendingAutoModeSwitchResult.class);
    }

    /**
     * Resolves a pending `session_limits_exhausted.requested` event with the user's selected limit action.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiHandlePendingSessionLimitsExhaustedResult> handlePendingSessionLimitsExhausted(SessionUiHandlePendingSessionLimitsExhaustedParams params) {
        return caller.invoke("session.ui.handlePendingSessionLimitsExhausted", RpcMapper.sessionParams(params, this.sessionId), SessionUiHandlePendingSessionLimitsExhaustedResult.class);
    }

    /**
     * Resolves a pending `exit_plan_mode.requested` event with the user's response.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiHandlePendingExitPlanModeResult> handlePendingExitPlanMode(SessionUiHandlePendingExitPlanModeParams params) {
        return caller.invoke("session.ui.handlePendingExitPlanMode", RpcMapper.sessionParams(params, this.sessionId), SessionUiHandlePendingExitPlanModeResult.class);
    }

    /**
     * Resolves a pending `exit_plan_mode.requested` event after direct interaction in the trusted in-process client or authenticated owning host.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<UIHandlePendingResult> handleHumanExitPlanMode(SessionUiHandleHumanExitPlanModeParams params) {
        return caller.invoke("session.ui.handleHumanExitPlanMode", RpcMapper.sessionParams(params, this.sessionId), UIHandlePendingResult.class);
    }

    /**
     * Registers an in-process handler for auto-mode-switch requests so the server bridge skips dispatch. Set `autoModeRecovery` to also handle Auto recovery consent offers.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiRegisterDirectAutoModeSwitchHandlerResult> registerDirectAutoModeSwitchHandler() {
        return registerDirectAutoModeSwitchHandler(null);
    }

    /**
     * Registers an in-process handler for auto-mode-switch requests so the server bridge skips dispatch. Set `autoModeRecovery` to also handle Auto recovery consent offers.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiRegisterDirectAutoModeSwitchHandlerResult> registerDirectAutoModeSwitchHandler(SessionUiRegisterDirectAutoModeSwitchHandlerParams params) {
        return caller.invoke("session.ui.registerDirectAutoModeSwitchHandler", RpcMapper.optionalSessionParams(params, this.sessionId), SessionUiRegisterDirectAutoModeSwitchHandlerResult.class);
    }

    /**
     * Registers an in-process handler for auto-mode-switch requests so the server bridge skips dispatch. Set `autoModeRecovery` to also handle Auto recovery consent offers.
     *
     * @param autoModeRecovery whether to also handle Auto recovery consent offers
     * @return a future with the registration handle and recovery acknowledgment
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiRegisterDirectAutoModeSwitchHandlerResult> registerDirectAutoModeSwitchHandler(boolean autoModeRecovery) {
        return registerDirectAutoModeSwitchHandler(SessionUiRegisterDirectAutoModeSwitchHandlerParams.builder().sessionId(this.sessionId).autoModeRecovery(autoModeRecovery).build());
    }

    /**
     * Unregisters a previously-registered in-process auto-mode-switch handler by its opaque handle.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionUiUnregisterDirectAutoModeSwitchHandlerResult> unregisterDirectAutoModeSwitchHandler(SessionUiUnregisterDirectAutoModeSwitchHandlerParams params) {
        return caller.invoke("session.ui.unregisterDirectAutoModeSwitchHandler", RpcMapper.sessionParams(params, this.sessionId), SessionUiUnregisterDirectAutoModeSwitchHandlerResult.class);
    }

}
