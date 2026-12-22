/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code permissions} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionPermissionsApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** API methods for the {@code permissions.additionalDirectories} sub-namespace. */
    public final SessionPermissionsAdditionalDirectoriesApi additionalDirectories;
    /** API methods for the {@code permissions.paths} sub-namespace. */
    public final SessionPermissionsPathsApi paths;
    /** API methods for the {@code permissions.locations} sub-namespace. */
    public final SessionPermissionsLocationsApi locations;
    /** API methods for the {@code permissions.folderTrust} sub-namespace. */
    public final SessionPermissionsFolderTrustApi folderTrust;
    /** API methods for the {@code permissions.urls} sub-namespace. */
    public final SessionPermissionsUrlsApi urls;

    /** @param caller the RPC transport function */
    SessionPermissionsApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
        this.additionalDirectories = new SessionPermissionsAdditionalDirectoriesApi(caller, sessionId);
        this.paths = new SessionPermissionsPathsApi(caller, sessionId);
        this.locations = new SessionPermissionsLocationsApi(caller, sessionId);
        this.folderTrust = new SessionPermissionsFolderTrustApi(caller, sessionId);
        this.urls = new SessionPermissionsUrlsApi(caller, sessionId);
    }

    /**
     * Replaces selected session permission fields, including rules, paths, URLs, exclusions, allow-all flags, user-authored judge instructions, bounded host-supplied advisory judge context, owner-authenticated session authority, host-bound targets, delegated user messages, typed ephemeral authority grants, and the owner's host-policy declaration for its own tools.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsConfigureResult> configure(SessionPermissionsConfigureParams params) {
        return caller.invoke("session.permissions.configure", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsConfigureResult.class);
    }

    /**
     * Provides a decision for a pending tool permission request.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsHandlePendingPermissionRequestResult> handlePendingPermissionRequest(SessionPermissionsHandlePendingPermissionRequestParams params) {
        return caller.invoke("session.permissions.handlePendingPermissionRequest", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsHandlePendingPermissionRequestResult.class);
    }

    /**
     * Reconstructs the set of pending tool permission requests from the session's event history.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsPendingRequestsResult> pendingRequests() {
        return caller.invoke("session.permissions.pendingRequests", java.util.Map.of("sessionId", this.sessionId), SessionPermissionsPendingRequestsResult.class);
    }

    /**
     * Enables or disables automatic approval of tool permission requests for the session.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsSetApproveAllResult> setApproveAll(SessionPermissionsSetApproveAllParams params) {
        return caller.invoke("session.permissions.setApproveAll", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsSetApproveAllResult.class);
    }

    /**
     * Sets the permission mode for the session. `manual` follows the normal approval flow, `assisted` attaches LLM safety recommendations, and `allow-all` automatically approves permission requests. The result returns the authoritative post-mutation mode so callers can update local state without racing the `session.permissions_changed` notification.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsSetModeResult> setMode(SessionPermissionsSetModeParams params) {
        return caller.invoke("session.permissions.setMode", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsSetModeResult.class);
    }

    /**
     * Returns the current permission mode for the session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsGetModeResult> getMode() {
        return caller.invoke("session.permissions.getMode", java.util.Map.of("sessionId", this.sessionId), SessionPermissionsGetModeResult.class);
    }

    /**
     * Returns the approval modes currently available under the session's feature and managed permission policy. This read does not change permissions; mutations must still check their authoritative result because policy may change.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsGetCapabilitiesResult> getCapabilities() {
        return caller.invoke("session.permissions.getCapabilities", java.util.Map.of("sessionId", this.sessionId), SessionPermissionsGetCapabilitiesResult.class);
    }

    /**
     * Adds or removes session-scoped or location-scoped permission rules.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsModifyRulesResult> modifyRules(SessionPermissionsModifyRulesParams params) {
        return caller.invoke("session.permissions.modifyRules", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsModifyRulesResult.class);
    }

    /**
     * Reads effective escalation and the original launch baseline from the session permission owner.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsGetAllowAllResult> getAllowAll() {
        return caller.invoke("session.permissions.getAllowAll", java.util.Map.of("sessionId", this.sessionId), SessionPermissionsGetAllowAllResult.class);
    }

    /**
     * Checks standing MCP sampling approval against the session's live permission policy. Conditional sandbox-only blanket approval does not preapprove sampling; explicit server and wildcard sampling grants remain effective.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsCheckSamplingApprovalResult> checkSamplingApproval(SessionPermissionsCheckSamplingApprovalParams params) {
        return caller.invoke("session.permissions.checkSamplingApproval", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsCheckSamplingApprovalResult.class);
    }

    /**
     * Checks whether the session's current managed policy requires review of a permission request.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Boolean> managedReviewRequired(SessionPermissionsManagedReviewRequiredParams params) {
        return caller.invoke("session.permissions.managedReviewRequired", RpcMapper.sessionParams(params, this.sessionId), Boolean.class);
    }

    /**
     * Re-checks a permission request against the session's current managed rules after an approval, so an approval can clear a managed ask gate but never a managed deny.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<PermissionsEvaluateManagedDenialResult> evaluateManagedDenial(SessionPermissionsEvaluateManagedDenialParams params) {
        return caller.invoke("session.permissions.evaluateManagedDenial", RpcMapper.sessionParams(params, this.sessionId), PermissionsEvaluateManagedDenialResult.class);
    }

    /**
     * Records `permission_prompt` telemetry for a decision that a host-side handler settled outside the session's permission service, so the request still counts in the decision rates.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> recordPreServiceDecision(SessionPermissionsRecordPreServiceDecisionParams params) {
        return caller.invoke("session.permissions.recordPreServiceDecision", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Declares whether the runtime settles the session's custom-tool permission requests in unattended Assisted Autopilot instead of the terminal host's permission handler. A headless terminal host whose handler does not answer custom-tool requests sets it. Only the session's non-extension connections may set it.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> setRuntimeOwnedCustomTools(SessionPermissionsSetRuntimeOwnedCustomToolsParams params) {
        return caller.invoke("session.permissions.setRuntimeOwnedCustomTools", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Reads whether permission prompts must produce session events after pending original-host permission updates settle. Hosts use this authoritative state before a temporary permission provider takes ownership.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Boolean> getRequired() {
        return caller.invoke("session.permissions.getRequired", java.util.Map.of("sessionId", this.sessionId), Boolean.class);
    }

    /**
     * Sets a direct host requirement for permission events, or registers and releases a connection-scoped provider without overriding later host controls.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsSetRequiredResult> setRequired(SessionPermissionsSetRequiredParams params) {
        return caller.invoke("session.permissions.setRequired", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsSetRequiredResult.class);
    }

    /**
     * Clears session-scoped tool approvals and, for full resets, exact session-approved paths.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsResetSessionApprovalsResult> resetSessionApprovals(SessionPermissionsResetSessionApprovalsParams params) {
        return caller.invoke("session.permissions.resetSessionApprovals", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsResetSessionApprovalsResult.class);
    }

    /**
     * Clears, in memory only, the allow-all and assisted-approval posture that resuming the session restored from its history. No permission event is recorded, so a later resume restores the user's choice again. A headless caller, which has no one to approve requests, calls it before configuring permissions from its own flags.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsClearResumeEscalationResult> clearResumeEscalation() {
        return caller.invoke("session.permissions.clearResumeEscalation", java.util.Map.of("sessionId", this.sessionId), SessionPermissionsClearResumeEscalationResult.class);
    }

    /**
     * Notifies the runtime that a permission prompt UI has been shown to the user.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsNotifyPromptShownResult> notifyPromptShown(SessionPermissionsNotifyPromptShownParams params) {
        return caller.invoke("session.permissions.notifyPromptShown", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsNotifyPromptShownResult.class);
    }

    /**
     * Reports that a client rendered a pending permission prompt. Fires the notification hook with the runtime-captured message and original owner. Returns false if the request no longer exists.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionPermissionsNotifyPromptShownResult> notifyPendingPromptShown(SessionPermissionsNotifyPendingPromptShownParams params) {
        return caller.invoke("session.permissions.notifyPendingPromptShown", RpcMapper.sessionParams(params, this.sessionId), SessionPermissionsNotifyPromptShownResult.class);
    }

    /**
     * Reads advisory repository-owned resource disables using the bound session's configuration and matching workspace trust.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<RepositoryDisabledNamesResult> repositoryDisabledNames(SessionPermissionsRepositoryDisabledNamesParams params) {
        return caller.invoke("session.permissions.repositoryDisabledNames", RpcMapper.sessionParams(params, this.sessionId), RepositoryDisabledNamesResult.class);
    }

}
