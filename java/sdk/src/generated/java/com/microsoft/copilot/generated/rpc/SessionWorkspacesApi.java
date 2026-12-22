/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code workspaces} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionWorkspacesApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionWorkspacesApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Gets current workspace metadata for the session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesGetWorkspaceResult> getWorkspace() {
        return caller.invoke("session.workspaces.getWorkspace", java.util.Map.of("sessionId", this.sessionId), SessionWorkspacesGetWorkspaceResult.class);
    }

    /**
     * Updates workspace metadata for a local session and returns the refreshed workspace.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesUpdateMetadataResult> updateMetadata(SessionWorkspacesUpdateMetadataParams params) {
        return caller.invoke("session.workspaces.updateMetadata", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesUpdateMetadataResult.class);
    }

    /**
     * Ensures a local session workspace exists and returns it.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesEnsureResult> ensure(SessionWorkspacesEnsureParams params) {
        return caller.invoke("session.workspaces.ensure", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesEnsureResult.class);
    }

    /**
     * Lists files stored in the session workspace files directory.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesListFilesResult> listFiles() {
        return caller.invoke("session.workspaces.listFiles", java.util.Map.of("sessionId", this.sessionId), SessionWorkspacesListFilesResult.class);
    }

    /**
     * Reads a file from the session workspace files directory.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesReadFileResult> readFile(SessionWorkspacesReadFileParams params) {
        return caller.invoke("session.workspaces.readFile", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesReadFileResult.class);
    }

    /**
     * Creates or overwrites a file in the session workspace files directory.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> createFile(SessionWorkspacesCreateFileParams params) {
        return caller.invoke("session.workspaces.createFile", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Returns metadata for a file or directory in the session workspace files directory.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesStatFileResult> statFile(SessionWorkspacesStatFileParams params) {
        return caller.invoke("session.workspaces.statFile", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesStatFileResult.class);
    }

    /**
     * Creates a directory in the session workspace files directory.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> createDirectory(SessionWorkspacesCreateDirectoryParams params) {
        return caller.invoke("session.workspaces.createDirectory", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Removes a file or directory from the session workspace files directory.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> removePath(SessionWorkspacesRemovePathParams params) {
        return caller.invoke("session.workspaces.removePath", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Renames a file or directory within the session workspace files directory.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> renamePath(SessionWorkspacesRenamePathParams params) {
        return caller.invoke("session.workspaces.renamePath", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Lists workspace checkpoints in chronological order.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesListCheckpointsResult> listCheckpoints() {
        return caller.invoke("session.workspaces.listCheckpoints", java.util.Map.of("sessionId", this.sessionId), SessionWorkspacesListCheckpointsResult.class);
    }

    /**
     * Reads the content of a workspace checkpoint by number.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesReadCheckpointResult> readCheckpoint(SessionWorkspacesReadCheckpointParams params) {
        return caller.invoke("session.workspaces.readCheckpoint", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesReadCheckpointResult.class);
    }

    /**
     * Adds a compaction summary checkpoint to the local session workspace.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesAddSummaryResult> addSummary(SessionWorkspacesAddSummaryParams params) {
        return caller.invoke("session.workspaces.addSummary", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesAddSummaryResult.class);
    }

    /**
     * Truncates local workspace compaction summaries after a rollback.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesTruncateSummariesResult> truncateSummaries(SessionWorkspacesTruncateSummariesParams params) {
        return caller.invoke("session.workspaces.truncateSummaries", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesTruncateSummariesResult.class);
    }

    /**
     * Reads the autopilot objective state file from the local session workspace.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesReadAutopilotObjectiveResult> readAutopilotObjective() {
        return caller.invoke("session.workspaces.readAutopilotObjective", java.util.Map.of("sessionId", this.sessionId), SessionWorkspacesReadAutopilotObjectiveResult.class);
    }

    /**
     * Writes the autopilot objective state file in the local session workspace.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesWriteAutopilotObjectiveResult> writeAutopilotObjective(SessionWorkspacesWriteAutopilotObjectiveParams params) {
        return caller.invoke("session.workspaces.writeAutopilotObjective", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesWriteAutopilotObjectiveResult.class);
    }

    /**
     * Deletes the autopilot objective state file from the local session workspace.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesDeleteAutopilotObjectiveResult> deleteAutopilotObjective() {
        return caller.invoke("session.workspaces.deleteAutopilotObjective", java.util.Map.of("sessionId", this.sessionId), SessionWorkspacesDeleteAutopilotObjectiveResult.class);
    }

    /**
     * Checks whether the local session workspace has an autopilot objective state file.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesAutopilotObjectiveExistsResult> autopilotObjectiveExists() {
        return caller.invoke("session.workspaces.autopilotObjectiveExists", java.util.Map.of("sessionId", this.sessionId), SessionWorkspacesAutopilotObjectiveExistsResult.class);
    }

    /**
     * Saves pasted content as a UTF-8 file in the session workspace.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesSaveLargePasteResult> saveLargePaste(SessionWorkspacesSaveLargePasteParams params) {
        return caller.invoke("session.workspaces.saveLargePaste", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesSaveLargePasteResult.class);
    }

    /**
     * Computes a diff for the session workspace. Never rejects for a busy session: a `session`-mode diff that cannot read the session's file-change captures falls back to an unstaged git diff with `isFallback: true` and reports why in `unavailableReason`.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionWorkspacesDiffResult> diff(SessionWorkspacesDiffParams params) {
        return caller.invoke("session.workspaces.diff", RpcMapper.sessionParams(params, this.sessionId), SessionWorkspacesDiffResult.class);
    }

}
