/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code sessions} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerSessionsApi {

    private final RpcCaller caller;

    /** API methods for the {@code sessions.forgeProposals} sub-namespace. */
    final ServerSessionsForgeProposalsApi forgeProposals;

    /** @param caller the RPC transport function */
    ServerSessionsApi(RpcCaller caller) {
        this.caller = caller;
        this.forgeProposals = new ServerSessionsForgeProposalsApi(caller);
    }

    /**
     * Validates semantic session JSONL and imports a new local session. Dry runs create no session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsImportResult> import_(SessionsImportParams params) {
        return caller.invoke("sessions.import", params, SessionsImportResult.class);
    }

    /**
     * Validates semantic session JSONL and imports a new local session. Dry runs create no session.
     * <p>
     * Accepts the extensible request, including inputs added after the params record.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsImportResult> import_(SessionImportRequest request) {
        return caller.invoke("sessions.import", Objects.requireNonNull(request, "request"), SessionsImportResult.class);
    }

    /**
     * Creates or resumes a local session and returns the opened session ID.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsOpenResult> open(SessionsOpenParams params) {
        return caller.invoke("sessions.open", params, SessionsOpenResult.class);
    }

    /**
     * Creates a new session by forking persisted history from an existing session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsForkResult> fork(SessionsForkParams params) {
        return caller.invoke("sessions.fork", params, SessionsForkResult.class);
    }

    /**
     * Connects to an existing remote session and exposes it as an SDK session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsConnectResult> connect(SessionsConnectParams params) {
        return caller.invoke("sessions.connect", params, SessionsConnectResult.class);
    }

    /**
     * Lists sessions, optionally filtered by source and working-directory context. Returned entries are discriminated by `isRemote`: local entries carry only the lightweight `LocalSessionMetadataValue` shape; remote entries carry the full `RemoteSessionMetadataValue` shape (repository, PR number, taskType, etc.).
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsListResult> list() {
        return list(null);
    }

    /**
     * Lists sessions, optionally filtered by source and working-directory context. Returned entries are discriminated by `isRemote`: local entries carry only the lightweight `LocalSessionMetadataValue` shape; remote entries carry the full `RemoteSessionMetadataValue` shape (repository, PR number, taskType, etc.).
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsListResult> list(SessionsListParams params) {
        return caller.invoke("sessions.list", params == null ? java.util.Map.of() : params, SessionsListResult.class);
    }

    /**
     * Reads client-owned metadata for multiple persisted local sessions without opening them. Results preserve request order and report missing, corrupt, unsupported, or temporarily unavailable sessions independently.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<List<Object>> getClientMetadata(SessionsGetClientMetadataParams params) {
        return caller.invoke("sessions.getClientMetadata", params, RpcMapper.INSTANCE.getTypeFactory().constructCollectionType(List.class, Object.class));
    }

    /**
     * Reads a page of durable events directly from a local session's persisted journal without creating, resuming, or activating the session. The first read pins the currently opened journal generation and its byte-length boundary; opaque cursor continuations remain on that generation across runtime-owned compaction, truncation, and rewrite operations, which replace the live path atomically, and events appended after the boundary are excluded. For cold hydration, await the first successful page before activation and establish lossless live-event buffering before resume; merge subsequent live events by ID, preserving persisted order and letting live payloads win. Continuations are process-local, single-use capabilities bound to the originating session and storage context and must be paged sequentially; concurrent or repeated use of the same cursor expires that duplicate read rather than reading the generation twice. A complete snapshot has cursorStatus 'ok' and hasMore false. Snapshots expire after five idle minutes, with at most eight retained per process and idle-only eviction under pressure; completion and cancelled-worker exit release their handles. No transcript copy is created, but retained handles may keep replaced files' disk blocks alive until release. A recorded built-in ask_user response, its direct durable session.binary_asset children, and any intervening ancestry-transparent receipts are returned as one chronological reconstruction unit; the children are otherwise private, and binaryReferences 'keep' omits them because the response's images stay referenced by the tool.execution_complete that follows it. When that unit is the page's first item it may exceed the requested event count or soft 1 MiB serialized event-array budget so the response is never exposed without its image records, but a later unit is deferred after the budget is exhausted. One other oversized event is returned alone to guarantee progress. Working memory also includes a record/lookahead and asset resolution; resolving the first binary reference may scan the full pinned generation to build a bounded offset index; binaryReferences 'keep' skips asset resolution. If the snapshot expires, is evicted, is cancelled before a continuation is established, or becomes unreadable after an observable unsupported in-place shortening, the continuation returns cursorStatus 'expired' with an empty terminal page and never falls back to a different generation. A missing or initially unreadable journal is an RPC error. Persisted history excludes ephemeral events and may omit payloads that are reconstructed only for an active session; use the active session event stream for post-resume live events.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsReadPersistedEventsResult> readPersistedEvents(SessionsReadPersistedEventsParams params) {
        return caller.invoke("sessions.readPersistedEvents", params, SessionsReadPersistedEventsResult.class);
    }

    /**
     * Reads one binary asset that a local session's history references by assetId, such as a reference returned by session.eventLog.read or sessions.readPersistedEvents with binaryReferences 'keep', without creating, resuming, or activating the session. An active session answers from its asset registry and stored history; otherwise, or when the active session cannot answer, the runtime reads the persisted journal, including archived predecessor journals that still exist and checkpoint copies that outlived a deleted predecessor. The result omits the asset when the history holds no usable record with this id. A missing or unreadable journal is an RPC error, like sessions.readPersistedEvents. An inactive read may scan the whole persisted history. It opens the journal from the same limited pool as sessions.readPersistedEvents snapshots, but never evicts an idle snapshot to do so: when the pool is full it fails with the same capacity error, and the caller can retry after an active read finishes or an idle snapshot expires.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsReadBinaryAssetResult> readBinaryAsset(SessionsReadBinaryAssetParams params) {
        return caller.invoke("sessions.readBinaryAsset", params, SessionsReadBinaryAssetResult.class);
    }

    /**
     * Finds the local session bound to a GitHub task ID, if any.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsFindByTaskIdResult> findByTaskId(SessionsFindByTaskIdParams params) {
        return caller.invoke("sessions.findByTaskId", params, SessionsFindByTaskIdResult.class);
    }

    /**
     * Resolves a UUID prefix to a unique session ID, if exactly one session matches.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsFindByPrefixResult> findByPrefix(SessionsFindByPrefixParams params) {
        return caller.invoke("sessions.findByPrefix", params, SessionsFindByPrefixResult.class);
    }

    /**
     * Finds all exact friendly-name candidates in the configured or explicitly selected local session profile without opening sessions or reading history. Matches persisted workspace names, not deprecated summaries. Unreadable or malformed candidate metadata is skipped. A missing store returns no matches; other store enumeration errors fail the request.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsFindByNameResult> findByName(SessionsFindByNameParams params) {
        return caller.invoke("sessions.findByName", params, SessionsFindByNameResult.class);
    }

    /**
     * Returns the most-relevant prior session for a given working-directory context.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsGetLastForContextResult> getLastForContext(SessionsGetLastForContextParams params) {
        return caller.invoke("sessions.getLastForContext", params, SessionsGetLastForContextResult.class);
    }

    /**
     * Checks whether a local session's persisted event-log path exists, including an empty log, without opening the session or scanning the session catalog. Hosts use this to prefer an exact local session over a remote task or a UUID-prefix lookup. Metadata-only sessions without a log return false.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsHasEventsResult> hasEvents(SessionsHasEventsParams params) {
        return caller.invoke("sessions.hasEvents", params, SessionsHasEventsResult.class);
    }

    /**
     * Returns the on-disk byte size of each session's workspace directory.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsGetSizesResult> getSizes() {
        return caller.invoke("sessions.getSizes", java.util.Map.of(), SessionsGetSizesResult.class);
    }

    /**
     * Returns the subset of the supplied session IDs that are currently held by another running process.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsCheckInUseResult> checkInUse(SessionsCheckInUseParams params) {
        return caller.invoke("sessions.checkInUse", params, SessionsCheckInUseResult.class);
    }

    /**
     * Closes a session: emits shutdown, flushes pending events, releases the in-use lock, and disposes the active session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> close(SessionsCloseParams params) {
        return caller.invoke("sessions.close", params, Void.class);
    }

    /**
     * Closes, deactivates, and deletes a set of sessions, returning the bytes freed per session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsBulkDeleteResult> bulkDelete(SessionsBulkDeleteParams params) {
        return caller.invoke("sessions.bulkDelete", params, SessionsBulkDeleteResult.class);
    }

    /**
     * Deletes sessions older than the given threshold, with optional dry-run and exclusion list.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsPruneOldResult> pruneOld(SessionsPruneOldParams params) {
        return caller.invoke("sessions.pruneOld", params, SessionsPruneOldResult.class);
    }

    /**
     * Flushes a session's pending events to disk.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> save(SessionsSaveParams params) {
        return caller.invoke("sessions.save", params, Void.class);
    }

    /**
     * Flushes a session's pending events to disk.
     * <p>
     * Accepts the extensible request, including inputs added after the params record.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> save(SessionsSaveRequest request) {
        return caller.invoke("sessions.save", Objects.requireNonNull(request, "request"), Void.class);
    }

    /**
     * Releases the in-use lock held by this process for a session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> releaseLock(SessionsReleaseLockParams params) {
        return caller.invoke("sessions.releaseLock", params, Void.class);
    }

    /**
     * Backfills missing summary and context fields on the supplied session metadata records.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsEnrichMetadataResult> enrichMetadata(SessionsEnrichMetadataParams params) {
        return caller.invoke("sessions.enrichMetadata", params, SessionsEnrichMetadataResult.class);
    }

    /**
     * Reloads user, plugin, and (optionally) repo hooks on the active session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> reloadPluginHooks(SessionsReloadPluginHooksParams params) {
        return caller.invoke("sessions.reloadPluginHooks", params, Void.class);
    }

    /**
     * Reloads user, plugin, and (optionally) repo hooks on the active session.
     * <p>
     * Accepts the extensible request, including inputs added after the params record.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> reloadPluginHooks(SessionsReloadPluginHooksRequest request) {
        return caller.invoke("sessions.reloadPluginHooks", Objects.requireNonNull(request, "request"), Void.class);
    }

    /**
     * Loads previously-deferred repo-level hooks on the active session, returning queued startup prompts.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsLoadDeferredRepoHooksResult> loadDeferredRepoHooks(SessionsLoadDeferredRepoHooksParams params) {
        return caller.invoke("sessions.loadDeferredRepoHooks", params, SessionsLoadDeferredRepoHooksResult.class);
    }

    /**
     * Replaces the manager-wide additional plugins registered with the session manager.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> setAdditionalPlugins(SessionsSetAdditionalPluginsParams params) {
        return caller.invoke("sessions.setAdditionalPlugins", params, Void.class);
    }

    /**
     * Attaches the runtime-managed remote-control singleton to a session, awaiting initial setup. If remote control is already attached to a different session, the singleton is transferred (preserving the underlying Mission Control connection). Returns the final status.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsStartRemoteControlResult> startRemoteControl(SessionsStartRemoteControlParams params) {
        return caller.invoke("sessions.startRemoteControl", params, SessionsStartRemoteControlResult.class);
    }

    /**
     * Atomically rebinds the remote-control singleton to a different session, preserving the underlying Mission Control connection. When `expectedFromSessionId` is provided and does not match the singleton's current `attachedSessionId`, the transfer is rejected with `transferred: false` and the current status is returned unchanged.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsTransferRemoteControlResult> transferRemoteControl(SessionsTransferRemoteControlParams params) {
        return caller.invoke("sessions.transferRemoteControl", params, SessionsTransferRemoteControlResult.class);
    }

    /**
     * Patches the steering state of the active remote-control singleton. When remote control is off, this is a no-op and the off status is returned. Today only `enabled: true` is actionable on the underlying exporter; passing `false` is reserved for future use.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsSetRemoteControlSteeringResult> setRemoteControlSteering(SessionsSetRemoteControlSteeringParams params) {
        return caller.invoke("sessions.setRemoteControlSteering", params, SessionsSetRemoteControlSteeringResult.class);
    }

    /**
     * Stops the remote-control singleton. When `expectedSessionId` is provided and does not match the singleton's current `attachedSessionId`, the stop is rejected with `stopped: false` and the current status is returned unchanged (unless `force` is set, in which case the singleton is unconditionally torn down).
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsStopRemoteControlResult> stopRemoteControl() {
        return stopRemoteControl(null);
    }

    /**
     * Stops the remote-control singleton. When `expectedSessionId` is provided and does not match the singleton's current `attachedSessionId`, the stop is rejected with `stopped: false` and the current status is returned unchanged (unless `force` is set, in which case the singleton is unconditionally torn down).
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsStopRemoteControlResult> stopRemoteControl(SessionsStopRemoteControlParams params) {
        return caller.invoke("sessions.stopRemoteControl", params == null ? java.util.Map.of() : params, SessionsStopRemoteControlResult.class);
    }

    /**
     * Returns the current state of the remote-control singleton, including the attached session id and frontend URL when active.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionsGetRemoteControlStatusResult> getRemoteControlStatus() {
        return caller.invoke("sessions.getRemoteControlStatus", java.util.Map.of(), SessionsGetRemoteControlStatusResult.class);
    }

}
