/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.microsoft.copilot.CopilotExperimental;
import com.microsoft.copilot.generated.SessionEvent;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code cloudTasks} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerCloudTasksApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerCloudTasksApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Builds remote-session metadata from an accepted Mission Control task and the host's repository context. An IDE or SDK host uses this after cloud-task creation to register the same session identity, timestamps, name, ordered session ids, and environment id as the CLI. This pure operation makes no network request and creates no session. Nonempty repository owners take precedence over the account owner. Service-owned task fields remain unrestricted. Extensions cannot use this host operation.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksBuildSessionMetadataResult> buildSessionMetadata(CloudTasksBuildSessionMetadataParams params) {
        return caller.invoke("cloudTasks.buildSessionMetadata", params, CloudTasksBuildSessionMetadataResult.class);
    }

    /**
     * Selects the ordered session logs and boundary prompts for an existing remote task record. IDE and SDK hosts can reconstruct remote history with the same task-session ordering as the CLI. This pure operation does not fetch logs, create sessions, or resolve credentials. Explicit nonempty sessionIds preserve caller order; an empty or omitted list uses the task's sessions in creation order. Unlike cloudTasks.getSessionReplay, this accepts a task the host already fetched and permits explicit session selection. Extensions cannot call this internal host operation.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksPlanSessionLogsResult> planSessionLogs(CloudTasksPlanSessionLogsParams params) {
        return caller.invoke("cloudTasks.planSessionLogs", params, CloudTasksPlanSessionLogsResult.class);
    }

    /**
     * Starts a cloud coding-agent task, the remote run whose record `cloudTasks.get` later reads. Answered above any session because the task it creates is not a background task inside one. Hosts other than the CLI want this: a GitHub App or an SDK consumer that hands work to a cloud agent creates the same task under the same credential, and resolving it here keeps one credential, endpoint and validation path. Target the task either by repository, supplying both `repositoryOwner` and `repositoryName`, or by `owner` alone for an account-level run. The result separates a rejected request from a failed one: when `ok` is false, `reason` categorises the rejection and `message` carries the explanation to show, while `failure` describes the HTTP call itself and is present only when one was actually made.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksCreateResult> create(CloudTasksCreateParams params) {
        return caller.invoke("cloudTasks.create", params, CloudTasksCreateResult.class);
    }

    /**
     * Deletes one cloud coding-agent task, the remote run `cloudTasks.create` started. The deletion is a soft one: the service withdraws the task from its listings rather than destroying the record, so a host removing a run from its own UI is the intended caller. Answered above any session for the same reason as `cloudTasks.get` -- the task is remote and has no local counterpart. Hosts other than the CLI want this: a GitHub App or an SDK consumer that manages cloud agent runs withdraws the same record under the same credential, and resolving it here keeps one credential-resolution and endpoint path. The runtime resolves each token from `authInfo` or `authContextId`. A host may preserve an explicit `baseUrl`; omission derives the endpoint from `authInfo`. Set `requireCredential` to stop before HTTP when no nonempty GitHub credential resolves; `credentialResolved` then distinguishes that case from an HTTP failure. Omission preserves the existing request and result behavior. HTTP failures retain `statusCode`, `errorMessage` and `errorPayloadJson` instead of being raised as errors.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksDeleteResult> delete(CloudTasksDeleteParams params) {
        return caller.invoke("cloudTasks.delete", params, CloudTasksDeleteResult.class);
    }

    /**
     * Lists remote task metadata for an explicit account, with numbered pagination, optional full-catalog scans and structured HTTP failures. SDK hosts and the CLI use the same credential, Mission Control endpoint and repository-enrichment pipeline.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksListResult> list(CloudTasksListParams params) {
        return caller.invoke("cloudTasks.list", params, CloudTasksListResult.class);
    }

    /**
     * Reads one cloud coding-agent task from Mission Control, through GitHub's API gateway. This is the task a cloud agent runs on a host's behalf, not a background task inside a session, so it is answered above any session and the `tasks` group does not cover it. Hosts other than the CLI want this: a GitHub App or an SDK consumer that shows the state of a cloud agent run must read the same task record, and resolving it here keeps one credential-resolution, task-URL and circuit-breaker path instead of each host rebuilding them. The result is the HTTP outcome rather than the task itself: a caller must read `ok` and `statusCode` before `payloadJson`, because a 404 is reported as a non-ok result rather than an error, which is what lets a caller tell "no such task" apart from "the API call failed".
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksGetResult> get(CloudTasksGetParams params) {
        return caller.invoke("cloudTasks.get", params, CloudTasksGetResult.class);
    }

    /**
     * Reads a Mission Control session to resolve its environment and connection target. SDK hosts and ACP clients use this before attaching to a cloud session. The runtime resolves the credential and endpoint for each request; HTTP failures remain structured results.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksGetResult> getSession(CloudTasksGetSessionParams params) {
        return caller.invoke("cloudTasks.getSession", params, CloudTasksGetResult.class);
    }

    /**
     * Checks whether a GitHub repository can host a multiplayer cloud task. The runtime resolves the repository's numeric GitHub id and asks Mission Control under the supplied credential, so no raw token crosses the SDK boundary and a repository the user cannot see is reported as `repository_required`. `baseUrl` is the host-selected Mission Control endpoint, including any configured staging override. Read `repositoryFound` first, then `ok`; a failed Mission Control request carries `statusCode` and `errorMessage`, while a successful one carries `eligible` and an optional service-provided `reason`.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksGetMultiplayerEligibilityResult> getMultiplayerEligibility(CloudTasksGetMultiplayerEligibilityParams params) {
        return caller.invoke("cloudTasks.getMultiplayerEligibility", params, CloudTasksGetMultiplayerEligibilityResult.class);
    }

    /**
     * Reads the logs a cloud coding-agent session produced, from Mission Control through GitHub's API gateway. Answered above any session, for the same reason as `cloudTasks.get`: the session being asked about runs remotely and has no local counterpart. Read `resolved` first. It is false when no Copilot API URL could be resolved for the credential, which is a different outcome from a request that was made and failed, and a caller that treats the two alike will report a transport error for an account that simply has no API endpoint. When `resolved` is true, `debugMessages` carries the diagnostics the fetch produced and should be logged whatever the outcome, `errorString` reports a retrieval fault, and only then do `ok` and `statusCode` describe the HTTP result.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksGetSessionLogsResult> getSessionLogs(CloudTasksGetSessionLogsParams params) {
        return caller.invoke("cloudTasks.getSessionLogs", params, CloudTasksGetSessionLogsResult.class);
    }

    /**
     * Assembles a task's event timeline from recorded Mission Control session logs in caller order. SDK hosts with cached logs or a selected subset use this without another network request. Empty log arrays contribute nothing; prompts precede their session's converted events, and only the first session.start remains. This operation creates no local session and needs no credentials.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksAssembleSessionEventsResult> assembleSessionEvents(CloudTasksAssembleSessionEventsParams params) {
        return caller.invoke("cloudTasks.assembleSessionEvents", params, CloudTasksAssembleSessionEventsResult.class);
    }

    /**
     * Replays a cloud task's recorded event timeline and returns the event log a session resumed from it would hold. The runtime resumes the timeline into a temporary session that no host owns, reads its whole log through the same filtering and externalization as `session.eventLog.read`, and removes the session before it answers. Replay can compact history and remove transient events, so the result can differ from the input. An empty timeline is a task that has not started and returns no events. Use this to inspect or export a remote task's history without a session handle. This operation makes no network request and needs no credentials.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksReplaySessionEventsResult> replaySessionEvents(CloudTasksReplaySessionEventsParams params) {
        return caller.invoke("cloudTasks.replaySessionEvents", params, CloudTasksReplaySessionEventsResult.class);
    }

    /**
     * Reconstructs the session a cloud coding-agent task recorded, by reading that task's events and ordering them for replay. Answered above any session, for the same reason as `cloudTasks.get`: the session being rebuilt ran remotely and has no local counterpart. Hosts other than the CLI want this: an SDK consumer attaching to a run in progress, an ACP client resuming one, or a GitHub App rendering a task's transcript all rebuild the same history from the same events, and resolving it here keeps one credential, endpoint, ordering and anchor-detection path. A newly created task has no events yet, so this polls for them and fails once they do not arrive. Read `preStart` before either list: when it is true the session has not started, `replayEventsJson` is deliberately empty because there is no history to reconstruct, and only `observedEventsJson` is meaningful.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksGetSessionReplayResult> getSessionReplay(CloudTasksGetSessionReplayParams params) {
        return caller.invoke("cloudTasks.getSessionReplay", params, CloudTasksGetSessionReplayResult.class);
    }

    /**
     * Reads whether one cloud coding-agent task is shared, from the Mission Control service. Answered above any session, for the same reason as `cloudTasks.get`: the task is a remote record with no local counterpart. Hosts other than the CLI want this: an SDK consumer or a GitHub App that offers a "share this run" affordance must read the same flag from the same service, and resolving it here keeps one credential-resolution and endpoint path. The credential is resolved from `authInfo` inside the runtime rather than being carried across the door, so no caller handles a raw token. Read `credentialResolved` first: it is false when the account has no usable credential, in which case no request was made at all, which a caller must not report as a failed request.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksSharingStatusResult> getSharingStatus(CloudTasksGetSharingStatusParams params) {
        return caller.invoke("cloudTasks.getSharingStatus", params, CloudTasksSharingStatusResult.class);
    }

    /**
     * Changes whether one cloud coding-agent task is shared, through the Mission Control service, and reports the status the task carries afterwards. The companion to `cloudTasks.getSharingStatus` and answered above any session for the same reason. The status is sent verbatim and is not narrowed to a closed set, because the service owns these values. The credential is resolved from `authInfo` inside the runtime rather than being carried across the door. Read `credentialResolved` first: it is false when the account has no usable credential, in which case nothing was changed and no request was made.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksSharingStatusResult> setSharingStatus(CloudTasksSetSharingStatusParams params) {
        return caller.invoke("cloudTasks.setSharingStatus", params, CloudTasksSharingStatusResult.class);
    }

    /**
     * Finds a cloud task identifier from a cloud history session UUID. IDEs and SDK hosts use this lookup before opening a cloud task link. Multiple task mappings remain ambiguous, and history without a task mapping remains cloud-only. The runtime resolves current account credentials for each request and does not open or take ownership of the remote session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksLookupCloudHistoryIdResult> lookupCloudHistoryId(CloudTasksLookupCloudHistoryIdParams params) {
        return caller.invoke("cloudTasks.lookupCloudHistoryId", params, CloudTasksLookupCloudHistoryIdResult.class);
    }

    /**
     * Finds the session a caller should open for one cloud coding-agent task. A task identifier alone does not say what to open: the run may already exist locally, it may exist only in the cloud, or it may be a task that cannot be resumed at all. Resolving that needs a local session scan and a Mission Control lookup that agree on identity, which is why it is answered here rather than left to each host. Hosts other than the CLI want it: an IDE or a GitHub App that opens a run from a task link faces the same three outcomes. Read `kind` before any other field. `local-session` carries `sessionId`, `remote-session` carries `metadataJson`, `unresumable-task` means the task exists but cannot be continued, and `none` means no session matched. A failed service call is reported as `error` rather than raised, so a caller can surface the service's own message. Pass every local session identifier already rejected in `ignoredLocalSessionIds` and call again to get the next candidate; that is how a host skips a local session it could not load.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksResolveTaskIdResult> resolveTaskId(CloudTasksResolveTaskIdParams params) {
        return caller.invoke("cloudTasks.resolveTaskId", params, CloudTasksResolveTaskIdResult.class);
    }

    /**
     * Resolves one resume value to the session a host should open. The value can be a local session identifier or prefix, or a cloud task identifier. The runtime checks persisted local sessions first, then, when `authInfo` is present, the Mission Control task and its sessions, and decides whether a remote session can be hosted in the working directory. Hosts other than the CLI want this: an IDE or SDK host that resumes by identifier faces the same local, hosted, handoff and repository-mismatch outcomes. The runtime resolves the current credential for each request. A failed service call is reported in the error fields rather than raised. Read `kind` before any other field. When the caller cannot load a returned local candidate, it calls again with the matching skip flag or with the identifier in `ignoredLocalSessionIds`.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksResolveResumeTargetResult> resolveResumeTarget(CloudTasksResolveResumeTargetParams params) {
        return caller.invoke("cloudTasks.resolveResumeTarget", params, CloudTasksResolveResumeTargetResult.class);
    }

    /**
     * Resolves task type, expiration timestamp, and state before a host reconstructs a remote session. IDE and SDK hosts need the same collaborator classification and explicit-override rules as the CLI. This operation reads the supplied Mission Control record without network requests or session creation. The service owns the task record's shape; unknown fields do not affect resolution. Explicit taskType and state values take precedence, including empty strings. The host applies any Date override after this call.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<CloudTasksResolveSessionFacetsResult> resolveSessionFacets(CloudTasksResolveSessionFacetsParams params) {
        return caller.invoke("cloudTasks.resolveSessionFacets", params, CloudTasksResolveSessionFacetsResult.class);
    }

}

/**
 * Recorded remote sessions in the order their events must appear.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksAssembleSessionEventsParams(
    /** Ordered sessions. Sessions with empty logs contribute no events or prompt. */
    @JsonProperty("sessions") List<CloudTasksSessionLogsInput> sessions
) {

    /** {@return a new builder requiring calls to {@code sessions}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private List<CloudTasksSessionLogsInput> sessions;

        /**
         * Required, non-null {@code sessions}: Ordered sessions. Sessions with empty logs contribute no events or
         * prompt.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessions(List<CloudTasksSessionLogsInput> value) {
            this.sessions = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksAssembleSessionEventsParams build() {
            return new CloudTasksAssembleSessionEventsParams(WireJson.required(sessions, "sessions"));
        }
    }
}

/**
 * The event timeline assembled from recorded remote sessions.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksAssembleSessionEventsResult(
    /** JSON event array with one session.start, followed by ordered prompts and converted logs. Empty when no logs produce events. */
    @JsonProperty("eventsJson") String eventsJson
) {

    /** {@return a new builder requiring calls to {@code eventsJson}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String eventsJson;

        /**
         * Required, non-null {@code eventsJson}: JSON event array with one session.start, followed by ordered prompts
         * and converted logs. Empty when no logs produce events.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder eventsJson(String value) {
            this.eventsJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksAssembleSessionEventsResult build() {
            return new CloudTasksAssembleSessionEventsResult(WireJson.required(eventsJson, "eventsJson"));
        }
    }
}

/**
 * Inputs for reconstructing host metadata from an accepted cloud task.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksBuildSessionMetadataParams(
    /** Task record returned by Mission Control; service-owned fields remain unrestricted. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("task") Object task,
    /** Account owner used when the repository has no nonempty owner. */
    @JsonProperty("owner") String owner,
    /** Repository supplied when the host created the task. */
    @JsonProperty("repository") RemoteSessionRepository repository
) {

    /** {@return a new builder requiring calls to {@code task}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object task;
        private boolean $presence0;
        private String owner;
        private RemoteSessionRepository repository;

        /**
         * Must call this setter for {@code task}, even if null: Task record returned by Mission Control; service-owned
         * fields remain unrestricted.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder task(Object value) {
            this.task = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Optional {@code owner}: Account owner used when the repository has no nonempty owner.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder owner(String value) {
            this.owner = value;
            return this;
        }

        /**
         * Optional {@code repository}: Repository supplied when the host created the task.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repository(RemoteSessionRepository value) {
            this.repository = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public CloudTasksBuildSessionMetadataParams build() {
            return new CloudTasksBuildSessionMetadataParams(WireJson.required(task, "task", $presence0), owner, repository);
        }
    }
}

/**
 * Session metadata and the first nonempty environment id carried by the task.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = CloudTasksBuildSessionMetadataResult.$NullableDeserializer.class)
record CloudTasksBuildSessionMetadataResult(
    /** Metadata the host registers for the new remote session. */
    @JsonProperty("metadata") RemoteSessionMetadataValue metadata,
    /** Environment id from the task's sessions, or null when none is present. */
    @JsonProperty("environmentId") String environmentId,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    CloudTasksBuildSessionMetadataResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code metadata}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private RemoteSessionMetadataValue metadata;
        private String environmentId;

        /**
         * Required, non-null {@code metadata}: Metadata the host registers for the new remote session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder metadata(RemoteSessionMetadataValue value) {
            this.metadata = value;
            return this;
        }

        /**
         * Optional {@code environmentId}: Environment id from the task's sessions, or null when none is present.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder environmentId(String value) {
            this.environmentId = WireJson.trackNull(this.$explicitNulls, "environmentId", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksBuildSessionMetadataResult build() {
            return new CloudTasksBuildSessionMetadataResult(WireJson.required(metadata, "metadata"), environmentId, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, environmentId == null ? "environmentId" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<CloudTasksBuildSessionMetadataResult> {
        @Override
        public CloudTasksBuildSessionMetadataResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, CloudTasksBuildSessionMetadataResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "environmentId");
            return new CloudTasksBuildSessionMetadataResult(WireJson.readProperty(context, tree, "metadata", new com.fasterxml.jackson.core.type.TypeReference<RemoteSessionMetadataValue>() {}), WireJson.readProperty(context, tree, "environmentId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Describes the cloud coding-agent task to start and the credential to start it under. Target it either by repository, supplying both `repositoryOwner` and `repositoryName`, or by `owner` alone for an account-level run.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksCreateParams(
    /** Explicit Mission Control endpoint selected by the host. Omission derives it from the identity. */
    @JsonProperty("baseUrl") String baseUrl,
    /** The credential the task is created under, carried opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from it. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. Omit it to resolve the default for the supplied `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** Name of the embedding client, reported to the service so it can attribute the request. */
    @JsonProperty("integrationId") String integrationId,
    /** Account or organization owning the repository the task runs against. Supply it together with `repositoryName`. */
    @JsonProperty("repositoryOwner") String repositoryOwner,
    /** Name of the repository the task runs against. Supply it together with `repositoryOwner`. */
    @JsonProperty("repositoryName") String repositoryName,
    /** Creates an organization-owned, unlisted multiplayer task when true. */
    @JsonProperty("multiplayer") Boolean multiplayer,
    /** Account the task is created for when it is not tied to a repository. Supply it only when `repositoryOwner` and `repositoryName` are omitted. */
    @JsonProperty("owner") String owner
) {

    /** {@return a new builder requiring calls to {@code authInfo, integrationId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String baseUrl;
        private Object authInfo;
        private boolean $presence1;
        private String authContextId;
        private String integrationId;
        private String repositoryOwner;
        private String repositoryName;
        private Boolean multiplayer;
        private String owner;

        /**
         * Optional {@code baseUrl}: Explicit Mission Control endpoint selected by the host. Omission derives it from
         * the identity.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder baseUrl(String value) {
            this.baseUrl = value;
            return this;
        }

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the task is created under, carried
         * opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from
         * it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         * Omit it to resolve the default for the supplied `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Name of the embedding client, reported to the service so it can
         * attribute the request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Optional {@code repositoryOwner}: Account or organization owning the repository the task runs against. Supply
         * it together with `repositoryName`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repositoryOwner(String value) {
            this.repositoryOwner = value;
            return this;
        }

        /**
         * Optional {@code repositoryName}: Name of the repository the task runs against. Supply it together with
         * `repositoryOwner`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repositoryName(String value) {
            this.repositoryName = value;
            return this;
        }

        /**
         * Optional {@code multiplayer}: Creates an organization-owned, unlisted multiplayer task when true.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder multiplayer(Boolean value) {
            this.multiplayer = value;
            return this;
        }

        /**
         * Optional {@code owner}: Account the task is created for when it is not tied to a repository. Supply it only
         * when `repositoryOwner` and `repositoryName` are omitted.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder owner(String value) {
            this.owner = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksCreateParams build() {
            return new CloudTasksCreateParams(baseUrl, WireJson.required(authInfo, "authInfo", $presence1), authContextId, WireJson.required(integrationId, "integrationId"), repositoryOwner,
                    repositoryName, multiplayer, owner);
        }
    }
}

/**
 * The outcome of starting a cloud task. A rejected request and a failed one are reported separately: `reason` and `message` describe a request the service declined, while `statusCode` and `errorMessage` describe the HTTP call itself and appear only when one was actually made.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksCreateResult(
    /** Whether the task was created. */
    @JsonProperty("ok") Boolean ok,
    /** The created task record, as returned by the service. Present only when `ok` is true; a caller parses it itself because the runtime does not narrow the service's own shape. */
    @JsonProperty("responseJson") String responseJson,
    /** Why the request was declined, when it was. Carried as a free-form string rather than a fixed set because the vocabulary is the service's and grows with it; `policy_blocked`, `validation`, `rate_limited` and `error` are the values seen so far, and a caller should treat an unrecognised one as a generic failure rather than rejecting the response. */
    @JsonProperty("reason") String reason,
    /** The explanation to show for a declined request, when the service supplied one. This describes the rejection itself, unlike `errorMessage`, which describes a failed HTTP call. */
    @JsonProperty("message") String message,
    /** HTTP status code of the response, when one was received. */
    @JsonProperty("statusCode") Long statusCode,
    /** Human-readable explanation of a failed HTTP call, when one failed. */
    @JsonProperty("errorMessage") String errorMessage,
    /** The error body the service returned, preserved verbatim so a host can surface the service's own message. */
    @JsonProperty("errorPayloadJson") String errorPayloadJson
) {

    /** {@return a new builder requiring calls to {@code ok}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean ok;
        private String responseJson;
        private String reason;
        private String message;
        private Long statusCode;
        private String errorMessage;
        private String errorPayloadJson;

        /**
         * Required, non-null {@code ok}: Whether the task was created.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ok(Boolean value) {
            this.ok = value;
            return this;
        }

        /**
         * Optional {@code responseJson}: The created task record, as returned by the service. Present only when `ok` is
         * true; a caller parses it itself because the runtime does not narrow the service's own shape.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder responseJson(String value) {
            this.responseJson = value;
            return this;
        }

        /**
         * Optional {@code reason}: Why the request was declined, when it was. Carried as a free-form string rather than
         * a fixed set because the vocabulary is the service's and grows with it; `policy_blocked`, `validation`,
         * `rate_limited` and `error` are the values seen so far, and a caller should treat an unrecognised one as a
         * generic failure rather than rejecting the response.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder reason(String value) {
            this.reason = value;
            return this;
        }

        /**
         * Optional {@code message}: The explanation to show for a declined request, when the service supplied one. This
         * describes the rejection itself, unlike `errorMessage`, which describes a failed HTTP call.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /**
         * Optional {@code statusCode}: HTTP status code of the response, when one was received.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder statusCode(Long value) {
            this.statusCode = value;
            return this;
        }

        /**
         * Optional {@code errorMessage}: Human-readable explanation of a failed HTTP call, when one failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        /**
         * Optional {@code errorPayloadJson}: The error body the service returned, preserved verbatim so a host can
         * surface the service's own message.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorPayloadJson(String value) {
            this.errorPayloadJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksCreateResult build() {
            return new CloudTasksCreateResult(WireJson.required(ok, "ok"), responseJson, reason, message, statusCode, errorMessage, errorPayloadJson);
        }
    }
}

/**
 * Identifies one cloud coding-agent task to delete, and the credential to delete it under.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksDeleteParams(
    /** Explicit Mission Control endpoint selected by the host. Omission derives it from the identity. */
    @JsonProperty("baseUrl") String baseUrl,
    /** The credential the deletion is performed under, carried opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from it. Required: the task endpoint is per-account, so there is no unauthenticated form of this call. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. Omit it to resolve the default for the supplied `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** When true, stop without an HTTP request if the identity has no nonempty GitHub credential. Omission preserves the existing request behavior, including the Mission Control access-token override. */
    @JsonProperty("requireCredential") Boolean requireCredential,
    /** Name of the embedding client, reported to Mission Control so the service can attribute the request. */
    @JsonProperty("integrationId") String integrationId,
    /** Identifier of the cloud task to delete. */
    @JsonProperty("taskId") String taskId
) {

    /** {@return a new builder requiring calls to {@code authInfo, integrationId, taskId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String baseUrl;
        private Object authInfo;
        private boolean $presence1;
        private String authContextId;
        private Boolean requireCredential;
        private String integrationId;
        private String taskId;

        /**
         * Optional {@code baseUrl}: Explicit Mission Control endpoint selected by the host. Omission derives it from
         * the identity.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder baseUrl(String value) {
            this.baseUrl = value;
            return this;
        }

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the deletion is performed under,
         * carried opaquely because its shape is the host's own and the runtime only resolves a token and an API
         * endpoint from it. Required: the task endpoint is per-account, so there is no unauthenticated form of this
         * call.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         * Omit it to resolve the default for the supplied `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Optional {@code requireCredential}: When true, stop without an HTTP request if the identity has no nonempty
         * GitHub credential. Omission preserves the existing request behavior, including the Mission Control
         * access-token override.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requireCredential(Boolean value) {
            this.requireCredential = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Name of the embedding client, reported to Mission Control so the
         * service can attribute the request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Required, non-null {@code taskId}: Identifier of the cloud task to delete.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskId(String value) {
            this.taskId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksDeleteParams build() {
            return new CloudTasksDeleteParams(baseUrl, WireJson.required(authInfo, "authInfo", $presence1), authContextId, requireCredential, WireJson.required(integrationId, "integrationId"),
                    WireJson.required(taskId, "taskId"));
        }
    }
}

/**
 * The HTTP outcome of deleting a cloud task. When `requireCredential` is true, `credentialResolved` distinguishes missing credentials from an HTTP outcome. HTTP failures retain the service's explanation instead of being raised as errors.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksDeleteResult(
    /** Whether the service accepted the deletion. */
    @JsonProperty("ok") Boolean ok,
    /** Present when requireCredential is true. False means no credential was resolved and no HTTP request was made. */
    @JsonProperty("credentialResolved") Boolean credentialResolved,
    /** HTTP status code of the response, when one was received. */
    @JsonProperty("statusCode") Long statusCode,
    /** Human-readable failure explanation, when the call failed. */
    @JsonProperty("errorMessage") String errorMessage,
    /** The error body the service returned, preserved verbatim so a host can surface the service's own message. */
    @JsonProperty("errorPayloadJson") String errorPayloadJson
) {

    /** {@return a new builder requiring calls to {@code ok}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean ok;
        private Boolean credentialResolved;
        private Long statusCode;
        private String errorMessage;
        private String errorPayloadJson;

        /**
         * Required, non-null {@code ok}: Whether the service accepted the deletion.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ok(Boolean value) {
            this.ok = value;
            return this;
        }

        /**
         * Optional {@code credentialResolved}: Present when requireCredential is true. False means no credential was
         * resolved and no HTTP request was made.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder credentialResolved(Boolean value) {
            this.credentialResolved = value;
            return this;
        }

        /**
         * Optional {@code statusCode}: HTTP status code of the response, when one was received.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder statusCode(Long value) {
            this.statusCode = value;
            return this;
        }

        /**
         * Optional {@code errorMessage}: Human-readable failure explanation, when the call failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        /**
         * Optional {@code errorPayloadJson}: The error body the service returned, preserved verbatim so a host can
         * surface the service's own message.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorPayloadJson(String value) {
            this.errorPayloadJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksDeleteResult build() {
            return new CloudTasksDeleteResult(WireJson.required(ok, "ok"), credentialResolved, statusCode, errorMessage, errorPayloadJson);
        }
    }
}

/**
 * Checks whether the supplied GitHub repository can host a multiplayer cloud task.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetMultiplayerEligibilityParams(
    /** The credential the repository lookup and Mission Control request use, carried opaquely so no raw token crosses the SDK boundary. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. */
    @JsonProperty("authContextId") String authContextId,
    /** Name of the embedding client, reported to Mission Control. */
    @JsonProperty("integrationId") String integrationId,
    /** Optional Mission Control base URL override. When omitted, the runtime selects the credential owner's route, including any configured staging override. */
    @JsonProperty("baseUrl") String baseUrl,
    /** GitHub repository owner. */
    @JsonProperty("repositoryOwner") String repositoryOwner,
    /** GitHub repository name. */
    @JsonProperty("repositoryName") String repositoryName
) {

    /** {@return a new builder requiring calls to {@code authInfo, integrationId, repositoryOwner, repositoryName}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object authInfo;
        private boolean $presence0;
        private String authContextId;
        private String integrationId;
        private String baseUrl;
        private String repositoryOwner;
        private String repositoryName;

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the repository lookup and Mission
         * Control request use, carried opaquely so no raw token crosses the SDK boundary.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Name of the embedding client, reported to Mission Control.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Optional {@code baseUrl}: Optional Mission Control base URL override. When omitted, the runtime selects the
         * credential owner's route, including any configured staging override.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder baseUrl(String value) {
            this.baseUrl = value;
            return this;
        }

        /**
         * Required, non-null {@code repositoryOwner}: GitHub repository owner.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repositoryOwner(String value) {
            this.repositoryOwner = value;
            return this;
        }

        /**
         * Required, non-null {@code repositoryName}: GitHub repository name.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repositoryName(String value) {
            this.repositoryName = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetMultiplayerEligibilityParams build() {
            return new CloudTasksGetMultiplayerEligibilityParams(WireJson.required(authInfo, "authInfo", $presence0), authContextId, WireJson.required(integrationId, "integrationId"), baseUrl,
                    WireJson.required(repositoryOwner, "repositoryOwner"), WireJson.required(repositoryName, "repositoryName"));
        }
    }
}

/**
 * The repository lookup and Mission Control eligibility outcome. `repositoryFound` is false when the supplied credential cannot see that repository; `ok` describes the Mission Control request and is meaningful only when the repository was found.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetMultiplayerEligibilityResult(
    /** Whether the supplied GitHub credential can resolve the repository. */
    @JsonProperty("repositoryFound") Boolean repositoryFound,
    /** Whether the Mission Control request succeeded. Meaningful only when `repositoryFound` is true. */
    @JsonProperty("ok") Boolean ok,
    /** Whether Mission Control allows multiplayer for the repository. Absent when the request failed. */
    @JsonProperty("eligible") Boolean eligible,
    /** The service-provided eligibility reason, or `repository_required` when the repository is unavailable to this credential. */
    @JsonProperty("reason") String reason,
    /** HTTP status code when the Mission Control request failed. */
    @JsonProperty("statusCode") Long statusCode,
    /** Human-readable explanation when the Mission Control request failed. */
    @JsonProperty("errorMessage") String errorMessage
) {

    /** {@return a new builder requiring calls to {@code repositoryFound, ok}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean repositoryFound;
        private Boolean ok;
        private Boolean eligible;
        private String reason;
        private Long statusCode;
        private String errorMessage;

        /**
         * Required, non-null {@code repositoryFound}: Whether the supplied GitHub credential can resolve the
         * repository.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repositoryFound(Boolean value) {
            this.repositoryFound = value;
            return this;
        }

        /**
         * Required, non-null {@code ok}: Whether the Mission Control request succeeded. Meaningful only when
         * `repositoryFound` is true.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ok(Boolean value) {
            this.ok = value;
            return this;
        }

        /**
         * Optional {@code eligible}: Whether Mission Control allows multiplayer for the repository. Absent when the
         * request failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder eligible(Boolean value) {
            this.eligible = value;
            return this;
        }

        /**
         * Optional {@code reason}: The service-provided eligibility reason, or `repository_required` when the
         * repository is unavailable to this credential.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder reason(String value) {
            this.reason = value;
            return this;
        }

        /**
         * Optional {@code statusCode}: HTTP status code when the Mission Control request failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder statusCode(Long value) {
            this.statusCode = value;
            return this;
        }

        /**
         * Optional {@code errorMessage}: Human-readable explanation when the Mission Control request failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetMultiplayerEligibilityResult build() {
            return new CloudTasksGetMultiplayerEligibilityResult(WireJson.required(repositoryFound, "repositoryFound"), WireJson.required(ok, "ok"), eligible, reason, statusCode, errorMessage);
        }
    }
}

/**
 * Identifies one cloud coding-agent task and the credential to read it under.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetParams(
    /** The credential the read is performed under, carried opaquely because its shape is the host's own and the runtime only resolves a token from it. Required: the task endpoint is per-account, so there is no unauthenticated form of this read. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. Omit it to resolve the default for the supplied `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** Name of the embedding client, reported to the task API so the service can attribute the request. */
    @JsonProperty("integrationId") String integrationId,
    /** Identifier of the cloud task to read. */
    @JsonProperty("taskId") String taskId
) {

    /** {@return a new builder requiring calls to {@code authInfo, integrationId, taskId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object authInfo;
        private boolean $presence0;
        private String authContextId;
        private String integrationId;
        private String taskId;

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the read is performed under, carried
         * opaquely because its shape is the host's own and the runtime only resolves a token from it. Required: the
         * task endpoint is per-account, so there is no unauthenticated form of this read.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         * Omit it to resolve the default for the supplied `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Name of the embedding client, reported to the task API so the
         * service can attribute the request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Required, non-null {@code taskId}: Identifier of the cloud task to read.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskId(String value) {
            this.taskId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetParams build() {
            return new CloudTasksGetParams(WireJson.required(authInfo, "authInfo", $presence0), authContextId, WireJson.required(integrationId, "integrationId"), WireJson.required(taskId, "taskId"));
        }
    }
}

/**
 * The HTTP outcome of reading a cloud task, rather than the task alone. A 404 arrives here as a non-ok result with `statusCode` 404, not as an error, so a caller can tell an absent task apart from a failed call.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetResult(
    /** Whether the API returned the task successfully. */
    @JsonProperty("ok") Boolean ok,
    /** The task record, as returned by the API. Present only when `ok` is true; a caller parses it itself because the runtime does not narrow the API's own shape. */
    @JsonProperty("payloadJson") String payloadJson,
    /** HTTP status code of the response, when one was received. */
    @JsonProperty("statusCode") Long statusCode,
    /** Human-readable failure explanation, when the call failed. */
    @JsonProperty("errorMessage") String errorMessage,
    /** Categorised failure kind, when the call failed. */
    @JsonProperty("errorKind") String errorKind,
    /** The error body the API returned, preserved verbatim so a host can surface the service's own message. */
    @JsonProperty("errorPayloadJson") String errorPayloadJson
) {

    /** {@return a new builder requiring calls to {@code ok}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean ok;
        private String payloadJson;
        private Long statusCode;
        private String errorMessage;
        private String errorKind;
        private String errorPayloadJson;

        /**
         * Required, non-null {@code ok}: Whether the API returned the task successfully.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ok(Boolean value) {
            this.ok = value;
            return this;
        }

        /**
         * Optional {@code payloadJson}: The task record, as returned by the API. Present only when `ok` is true; a
         * caller parses it itself because the runtime does not narrow the API's own shape.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder payloadJson(String value) {
            this.payloadJson = value;
            return this;
        }

        /**
         * Optional {@code statusCode}: HTTP status code of the response, when one was received.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder statusCode(Long value) {
            this.statusCode = value;
            return this;
        }

        /**
         * Optional {@code errorMessage}: Human-readable failure explanation, when the call failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        /**
         * Optional {@code errorKind}: Categorised failure kind, when the call failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorKind(String value) {
            this.errorKind = value;
            return this;
        }

        /**
         * Optional {@code errorPayloadJson}: The error body the API returned, preserved verbatim so a host can surface
         * the service's own message.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorPayloadJson(String value) {
            this.errorPayloadJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetResult build() {
            return new CloudTasksGetResult(WireJson.required(ok, "ok"), payloadJson, statusCode, errorMessage, errorKind, errorPayloadJson);
        }
    }
}

/**
 * Identifies one cloud coding-agent session whose logs are to be read, and the credential to read them under.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetSessionLogsParams(
    /** The credential the read is performed under, carried opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from it. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. Omit it to resolve the default for the supplied `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** Identifier of the cloud session whose logs are read. */
    @JsonProperty("sessionId") String sessionId
) {

    /** {@return a new builder requiring calls to {@code authInfo, sessionId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object authInfo;
        private boolean $presence0;
        private String authContextId;
        private String sessionId;

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the read is performed under, carried
         * opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from
         * it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         * Omit it to resolve the default for the supplied `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code sessionId}: Identifier of the cloud session whose logs are read.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetSessionLogsParams build() {
            return new CloudTasksGetSessionLogsParams(WireJson.required(authInfo, "authInfo", $presence0), authContextId, WireJson.required(sessionId, "sessionId"));
        }
    }
}

/**
 * The outcome of reading a cloud session's logs. `resolved` distinguishes "this credential has no Copilot API endpoint" from "the request was made and failed"; every other field describes a request that was actually attempted.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetSessionLogsResult(
    /** Whether a Copilot API endpoint could be resolved for the credential at all. When false no request was attempted and every other field is absent or empty, which a caller must not report as a transport failure. */
    @JsonProperty("resolved") Boolean resolved,
    /** Whether the API returned the logs successfully. Meaningful only when `resolved` is true. */
    @JsonProperty("ok") Boolean ok,
    /** The logs, as returned by the API. Absent when none were returned; a caller that wants a list should treat absence as empty. */
    @JsonProperty("logsJson") String logsJson,
    /** Diagnostics the retrieval produced, in order. Worth logging whatever the outcome, because they explain a partial or empty result that is otherwise reported as success. */
    @JsonProperty("debugMessages") List<String> debugMessages,
    /** A retrieval fault that is not an HTTP status, such as a malformed response body. */
    @JsonProperty("errorString") String errorString,
    /** HTTP status code of the response, when one was received. */
    @JsonProperty("statusCode") Long statusCode,
    /** Human-readable failure explanation, when the call failed. */
    @JsonProperty("errorMessage") String errorMessage,
    /** Categorised failure kind, when the call failed. */
    @JsonProperty("errorKind") String errorKind,
    /** The error body the API returned, preserved verbatim so a host can surface the service's own message. */
    @JsonProperty("errorPayloadJson") String errorPayloadJson
) {

    /** {@return a new builder requiring calls to {@code resolved, ok}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean resolved;
        private Boolean ok;
        private String logsJson;
        private List<String> debugMessages;
        private String errorString;
        private Long statusCode;
        private String errorMessage;
        private String errorKind;
        private String errorPayloadJson;

        /**
         * Required, non-null {@code resolved}: Whether a Copilot API endpoint could be resolved for the credential at
         * all. When false no request was attempted and every other field is absent or empty, which a caller must not
         * report as a transport failure.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder resolved(Boolean value) {
            this.resolved = value;
            return this;
        }

        /**
         * Required, non-null {@code ok}: Whether the API returned the logs successfully. Meaningful only when
         * `resolved` is true.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ok(Boolean value) {
            this.ok = value;
            return this;
        }

        /**
         * Optional {@code logsJson}: The logs, as returned by the API. Absent when none were returned; a caller that
         * wants a list should treat absence as empty.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder logsJson(String value) {
            this.logsJson = value;
            return this;
        }

        /**
         * Optional {@code debugMessages}: Diagnostics the retrieval produced, in order. Worth logging whatever the
         * outcome, because they explain a partial or empty result that is otherwise reported as success.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder debugMessages(List<String> value) {
            this.debugMessages = value;
            return this;
        }

        /**
         * Optional {@code errorString}: A retrieval fault that is not an HTTP status, such as a malformed response
         * body.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorString(String value) {
            this.errorString = value;
            return this;
        }

        /**
         * Optional {@code statusCode}: HTTP status code of the response, when one was received.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder statusCode(Long value) {
            this.statusCode = value;
            return this;
        }

        /**
         * Optional {@code errorMessage}: Human-readable failure explanation, when the call failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        /**
         * Optional {@code errorKind}: Categorised failure kind, when the call failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorKind(String value) {
            this.errorKind = value;
            return this;
        }

        /**
         * Optional {@code errorPayloadJson}: The error body the API returned, preserved verbatim so a host can surface
         * the service's own message.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorPayloadJson(String value) {
            this.errorPayloadJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetSessionLogsResult build() {
            return new CloudTasksGetSessionLogsResult(WireJson.required(resolved, "resolved"), WireJson.required(ok, "ok"), logsJson, debugMessages, errorString, statusCode, errorMessage, errorKind,
                    errorPayloadJson);
        }
    }
}

/**
 * Identifies a Mission Control session and the identity that reads its connection target.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetSessionParams(
    /** Identity whose credential and Copilot endpoint the runtime resolves for this request. */
    @JsonProperty("authInfo") AuthIdentity authInfo,
    /** Registered credential owner, when the host uses one. */
    @JsonProperty("authContextId") String authContextId,
    /** Live session owned by this SDK server whose retained credential authenticates the lookup.
The identity must match that session. Cannot be combined with authContextId. */
    @JsonProperty("credentialSessionId") String credentialSessionId,
    /** Integration identifier sent to Mission Control. */
    @JsonProperty("integrationId") String integrationId,
    /** Remote Mission Control session identifier. */
    @JsonProperty("sessionId") String sessionId
) {

    /** {@return a new builder requiring calls to {@code authInfo, integrationId, sessionId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private AuthIdentity authInfo;
        private String authContextId;
        private String credentialSessionId;
        private String integrationId;
        private String sessionId;

        /**
         * Required, non-null {@code authInfo}: Identity whose credential and Copilot endpoint the runtime resolves for
         * this request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(AuthIdentity value) {
            this.authInfo = value;
            return this;
        }

        /**
         * Optional {@code authContextId}: Registered credential owner, when the host uses one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Optional {@code credentialSessionId}: Live session owned by this SDK server whose retained credential
         * authenticates the lookup. The identity must match that session. Cannot be combined with authContextId.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder credentialSessionId(String value) {
            this.credentialSessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Integration identifier sent to Mission Control.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Required, non-null {@code sessionId}: Remote Mission Control session identifier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetSessionParams build() {
            return new CloudTasksGetSessionParams(WireJson.required(authInfo, "authInfo"), authContextId, credentialSessionId, WireJson.required(integrationId, "integrationId"),
                    WireJson.required(sessionId, "sessionId"));
        }
    }
}

/**
 * Identifies one cloud coding-agent task whose recorded session is to be replayed, and the credential to read it under.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetSessionReplayParams(
    /** Explicit Mission Control endpoint selected by the host. Omission derives it from the identity. */
    @JsonProperty("baseUrl") String baseUrl,
    /** The credential the read is performed under, carried opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from it. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. Omit it to resolve the default for the supplied `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** Name of the embedding client, reported to the service so it can attribute the request. */
    @JsonProperty("integrationId") String integrationId,
    /** Identifier of the cloud task whose recorded events are replayed. */
    @JsonProperty("taskId") String taskId
) {

    /** {@return a new builder requiring calls to {@code authInfo, integrationId, taskId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String baseUrl;
        private Object authInfo;
        private boolean $presence1;
        private String authContextId;
        private String integrationId;
        private String taskId;

        /**
         * Optional {@code baseUrl}: Explicit Mission Control endpoint selected by the host. Omission derives it from
         * the identity.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder baseUrl(String value) {
            this.baseUrl = value;
            return this;
        }

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the read is performed under, carried
         * opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from
         * it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         * Omit it to resolve the default for the supplied `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Name of the embedding client, reported to the service so it can
         * attribute the request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Required, non-null {@code taskId}: Identifier of the cloud task whose recorded events are replayed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskId(String value) {
            this.taskId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetSessionReplayParams build() {
            return new CloudTasksGetSessionReplayParams(baseUrl, WireJson.required(authInfo, "authInfo", $presence1), authContextId, WireJson.required(integrationId, "integrationId"),
                    WireJson.required(taskId, "taskId"));
        }
    }
}

/**
 * A cloud task's recorded events, ordered for replay. Read `preStart` first: it selects which of the two event lists a caller should use, and they differ deliberately.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetSessionReplayResult(
    /** The events to replay in order to reconstruct the session, as a JSON array. Empty when `preStart` is true, because a session that has not started has nothing to reconstruct and replaying its pending events would invent a history it never had. */
    @JsonProperty("replayEventsJson") String replayEventsJson,
    /** Every recorded event in the same replay order, as a JSON array, whether or not the session has started. This is the list to hand to a subsequent ingress so it can tell which events it has already seen, and unlike `replayEventsJson` it is never emptied. */
    @JsonProperty("observedEventsJson") String observedEventsJson,
    /** True when the task has recorded events but the session has not started yet, so only queued work exists. A started session is anchored by either `session.start` or, for a resumed one, `session.resume`. */
    @JsonProperty("preStart") Boolean preStart
) {

    /** {@return a new builder requiring calls to {@code replayEventsJson, observedEventsJson, preStart}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String replayEventsJson;
        private String observedEventsJson;
        private Boolean preStart;

        /**
         * Required, non-null {@code replayEventsJson}: The events to replay in order to reconstruct the session, as a
         * JSON array. Empty when `preStart` is true, because a session that has not started has nothing to reconstruct
         * and replaying its pending events would invent a history it never had.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder replayEventsJson(String value) {
            this.replayEventsJson = value;
            return this;
        }

        /**
         * Required, non-null {@code observedEventsJson}: Every recorded event in the same replay order, as a JSON
         * array, whether or not the session has started. This is the list to hand to a subsequent ingress so it can
         * tell which events it has already seen, and unlike `replayEventsJson` it is never emptied.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder observedEventsJson(String value) {
            this.observedEventsJson = value;
            return this;
        }

        /**
         * Required, non-null {@code preStart}: True when the task has recorded events but the session has not started
         * yet, so only queued work exists. A started session is anchored by either `session.start` or, for a resumed
         * one, `session.resume`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder preStart(Boolean value) {
            this.preStart = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetSessionReplayResult build() {
            return new CloudTasksGetSessionReplayResult(WireJson.required(replayEventsJson, "replayEventsJson"), WireJson.required(observedEventsJson, "observedEventsJson"),
                    WireJson.required(preStart, "preStart"));
        }
    }
}

/**
 * Identifies one cloud coding-agent task whose sharing status is to be read, and the credential to read it under.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksGetSharingStatusParams(
    /** Explicit Mission Control endpoint selected by the host. Omission derives it from the identity. */
    @JsonProperty("baseUrl") String baseUrl,
    /** The credential the read is performed under, carried opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from it. The token itself is never carried across the door. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. Omit it to resolve the default for the supplied `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** Name of the embedding client, reported to the service so it can attribute the request. */
    @JsonProperty("integrationId") String integrationId,
    /** Identifier of the cloud task whose sharing status is read. */
    @JsonProperty("taskId") String taskId
) {

    /** {@return a new builder requiring calls to {@code authInfo, integrationId, taskId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String baseUrl;
        private Object authInfo;
        private boolean $presence1;
        private String authContextId;
        private String integrationId;
        private String taskId;

        /**
         * Optional {@code baseUrl}: Explicit Mission Control endpoint selected by the host. Omission derives it from
         * the identity.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder baseUrl(String value) {
            this.baseUrl = value;
            return this;
        }

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the read is performed under, carried
         * opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from
         * it. The token itself is never carried across the door.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         * Omit it to resolve the default for the supplied `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Name of the embedding client, reported to the service so it can
         * attribute the request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Required, non-null {@code taskId}: Identifier of the cloud task whose sharing status is read.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskId(String value) {
            this.taskId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksGetSharingStatusParams build() {
            return new CloudTasksGetSharingStatusParams(baseUrl, WireJson.required(authInfo, "authInfo", $presence1), authContextId, WireJson.required(integrationId, "integrationId"),
                    WireJson.required(taskId, "taskId"));
        }
    }
}

/**
 * Lists Mission Control task metadata under an explicit account, preserving numbered pagination.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksListParams(
    /** Account whose remote tasks are listed. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Retained credential context for the account, when supplied by the host. */
    @JsonProperty("authContextId") String authContextId,
    /** Embedding client attribution sent to Mission Control. */
    @JsonProperty("integrationId") String integrationId,
    /** Include archived tasks as well as active tasks. */
    @JsonProperty("includeArchived") Boolean includeArchived,
    /** Maximum tasks requested per service page. */
    @JsonProperty("limit") Double limit,
    /** Fetch all numbered pages instead of only the first page. */
    @JsonProperty("allPages") Boolean allPages,
    /** Positive numbered page to fetch; cannot be combined with allPages. */
    @JsonProperty("page") Long page,
    /** Maximum raw records to read before filtering and deduplication. */
    @JsonProperty("maxRecords") Long maxRecords,
    /** Preserve all tasks instead of only resumable remote sessions. */
    @JsonProperty("taskCatalog") Boolean taskCatalog,
    /** List the multiplayer tasks the user created or joined instead of the tasks they own. */
    @JsonProperty("joined") Boolean joined,
    /** GitHub repository-enrichment endpoint override. */
    @JsonProperty("debugGithubApiUrl") String debugGitHubApiUrl,
    /** Overall listing deadline in milliseconds. */
    @JsonProperty("timeoutMs") Double timeoutMs
) {

    /**
     * {@return a new builder requiring calls to {@code authInfo, integrationId, includeArchived, limit, allPages,
     * taskCatalog, timeoutMs}}
     */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object authInfo;
        private boolean $presence0;
        private String authContextId;
        private String integrationId;
        private Boolean includeArchived;
        private Double limit;
        private Boolean allPages;
        private Long page;
        private Long maxRecords;
        private Boolean taskCatalog;
        private Boolean joined;
        private String debugGitHubApiUrl;
        private Double timeoutMs;

        /**
         * Must call this setter for {@code authInfo}, even if null: Account whose remote tasks are listed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Retained credential context for the account, when supplied by the host.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Embedding client attribution sent to Mission Control.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Required, non-null {@code includeArchived}: Include archived tasks as well as active tasks.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder includeArchived(Boolean value) {
            this.includeArchived = value;
            return this;
        }

        /**
         * Required, non-null {@code limit}: Maximum tasks requested per service page.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder limit(Double value) {
            this.limit = value;
            return this;
        }

        /**
         * Required, non-null {@code allPages}: Fetch all numbered pages instead of only the first page.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder allPages(Boolean value) {
            this.allPages = value;
            return this;
        }

        /**
         * Optional {@code page}: Positive numbered page to fetch; cannot be combined with allPages.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder page(Long value) {
            this.page = value;
            return this;
        }

        /**
         * Optional {@code maxRecords}: Maximum raw records to read before filtering and deduplication.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder maxRecords(Long value) {
            this.maxRecords = value;
            return this;
        }

        /**
         * Required, non-null {@code taskCatalog}: Preserve all tasks instead of only resumable remote sessions.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskCatalog(Boolean value) {
            this.taskCatalog = value;
            return this;
        }

        /**
         * Optional {@code joined}: List the multiplayer tasks the user created or joined instead of the tasks they own.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder joined(Boolean value) {
            this.joined = value;
            return this;
        }

        /**
         * Optional {@code debugGithubApiUrl}: GitHub repository-enrichment endpoint override.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder debugGitHubApiUrl(String value) {
            this.debugGitHubApiUrl = value;
            return this;
        }

        /**
         * Required, non-null {@code timeoutMs}: Overall listing deadline in milliseconds.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder timeoutMs(Double value) {
            this.timeoutMs = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksListParams build() {
            return new CloudTasksListParams(WireJson.required(authInfo, "authInfo", $presence0), authContextId, WireJson.required(integrationId, "integrationId"),
                    WireJson.required(includeArchived, "includeArchived"), WireJson.required(limit, "limit"), WireJson.required(allPages, "allPages"), page, maxRecords,
                    WireJson.required(taskCatalog, "taskCatalog"), joined, debugGitHubApiUrl, WireJson.required(timeoutMs, "timeoutMs"));
        }
    }
}

/**
 * Remote task metadata and pagination, including structured HTTP or partial-archive failures.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksListResult(
    /** Whether the active task listing succeeded. */
    @JsonProperty("ok") Boolean ok,
    /** Whether raw task pages indicate more records may remain. */
    @JsonProperty("hasMore") Boolean hasMore,
    /** Raw task records read before filtering and deduplication. */
    @JsonProperty("recordCount") Long recordCount,
    /** Server-requested cooldown in milliseconds. */
    @JsonProperty("retryAfterMs") Double retryAfterMs,
    /** JSON array of remote session metadata on success. */
    @JsonProperty("sessionsJson") String sessionsJson,
    /** Archived-task failure accompanying a successful active listing. */
    @JsonProperty("archivedFailure") String archivedFailure,
    /** Whether the overall listing deadline expired. */
    @JsonProperty("timedOut") Boolean timedOut,
    /** HTTP status for a failed listing. */
    @JsonProperty("statusCode") Long statusCode,
    /** Explanation of a failed listing. */
    @JsonProperty("errorMessage") String errorMessage,
    /** Service failure classification. */
    @JsonProperty("errorKind") String errorKind,
    /** Original service error payload serialized as JSON. */
    @JsonProperty("errorPayloadJson") String errorPayloadJson
) {

    /** {@return a new builder requiring calls to {@code ok, hasMore, recordCount, timedOut}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean ok;
        private Boolean hasMore;
        private Long recordCount;
        private Double retryAfterMs;
        private String sessionsJson;
        private String archivedFailure;
        private Boolean timedOut;
        private Long statusCode;
        private String errorMessage;
        private String errorKind;
        private String errorPayloadJson;

        /**
         * Required, non-null {@code ok}: Whether the active task listing succeeded.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ok(Boolean value) {
            this.ok = value;
            return this;
        }

        /**
         * Required, non-null {@code hasMore}: Whether raw task pages indicate more records may remain.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder hasMore(Boolean value) {
            this.hasMore = value;
            return this;
        }

        /**
         * Required, non-null {@code recordCount}: Raw task records read before filtering and deduplication.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder recordCount(Long value) {
            this.recordCount = value;
            return this;
        }

        /**
         * Optional {@code retryAfterMs}: Server-requested cooldown in milliseconds.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder retryAfterMs(Double value) {
            this.retryAfterMs = value;
            return this;
        }

        /**
         * Optional {@code sessionsJson}: JSON array of remote session metadata on success.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionsJson(String value) {
            this.sessionsJson = value;
            return this;
        }

        /**
         * Optional {@code archivedFailure}: Archived-task failure accompanying a successful active listing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder archivedFailure(String value) {
            this.archivedFailure = value;
            return this;
        }

        /**
         * Required, non-null {@code timedOut}: Whether the overall listing deadline expired.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder timedOut(Boolean value) {
            this.timedOut = value;
            return this;
        }

        /**
         * Optional {@code statusCode}: HTTP status for a failed listing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder statusCode(Long value) {
            this.statusCode = value;
            return this;
        }

        /**
         * Optional {@code errorMessage}: Explanation of a failed listing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        /**
         * Optional {@code errorKind}: Service failure classification.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorKind(String value) {
            this.errorKind = value;
            return this;
        }

        /**
         * Optional {@code errorPayloadJson}: Original service error payload serialized as JSON.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorPayloadJson(String value) {
            this.errorPayloadJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksListResult build() {
            return new CloudTasksListResult(WireJson.required(ok, "ok"), WireJson.required(hasMore, "hasMore"), WireJson.required(recordCount, "recordCount"), retryAfterMs, sessionsJson,
                    archivedFailure, WireJson.required(timedOut, "timedOut"), statusCode, errorMessage, errorKind, errorPayloadJson);
        }
    }
}

/**
 * Looks up the cloud task recorded for a cloud history session, without opening or transferring the remote session.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksLookupCloudHistoryIdParams(
    /** Cloud history session UUID to look up. */
    @JsonProperty("sessionId") String sessionId,
    /** Account identity used to resolve the current credential and Copilot endpoint. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Local credential-owning session attached to this connection on this SDK engine. This routes to the session's current auth owner; it grants no access. Its identity must match authInfo. Never supply the target cloud UUID. Omit for the connection's default credential owner. */
    @JsonProperty("authSessionId") String authSessionId,
    /** Retained credential owner used to renew credentials for this request. */
    @JsonProperty("authContextId") String authContextId,
    /** Client integration identifier sent with the history request. */
    @JsonProperty("integrationId") String integrationId,
    /** Expected Copilot API endpoint. When supplied, it must match the credential owner's configured endpoint. */
    @JsonProperty("copilotApiUrl") String copilotApiUrl
) {

    /** {@return a new builder requiring calls to {@code sessionId, authInfo, integrationId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private Object authInfo;
        private boolean $presence1;
        private String authSessionId;
        private String authContextId;
        private String integrationId;
        private String copilotApiUrl;

        /**
         * Required, non-null {@code sessionId}: Cloud history session UUID to look up.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Must call this setter for {@code authInfo}, even if null: Account identity used to resolve the current
         * credential and Copilot endpoint.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code authSessionId}: Local credential-owning session attached to this connection on this SDK
         * engine. This routes to the session's current auth owner; it grants no access. Its identity must match
         * authInfo. Never supply the target cloud UUID. Omit for the connection's default credential owner.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authSessionId(String value) {
            this.authSessionId = value;
            return this;
        }

        /**
         * Optional {@code authContextId}: Retained credential owner used to renew credentials for this request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Client integration identifier sent with the history request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Optional {@code copilotApiUrl}: Expected Copilot API endpoint. When supplied, it must match the credential
         * owner's configured endpoint.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder copilotApiUrl(String value) {
            this.copilotApiUrl = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksLookupCloudHistoryIdParams build() {
            return new CloudTasksLookupCloudHistoryIdParams(WireJson.required(sessionId, "sessionId"), WireJson.required(authInfo, "authInfo", $presence1), authSessionId, authContextId,
                    WireJson.required(integrationId, "integrationId"), copilotApiUrl);
        }
    }
}

/**
 * Cloud history lookup outcome. This result never opens the mapped task.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksLookupCloudHistoryIdResult(
    /** Outcome: task-id, cloud-only, ambiguous, not-found, or unavailable. */
    @JsonProperty("kind") String kind,
    /** Canonical session UUID, or the unchanged input when it is not a UUID. */
    @JsonProperty("sessionId") String sessionId,
    /** Unique mapped task identifier when the outcome is task-id. */
    @JsonProperty("taskId") String taskId,
    /** Failure detail when cloud history is unavailable. */
    @JsonProperty("diagnostic") String diagnostic
) {

    /** {@return a new builder requiring calls to {@code kind, sessionId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String kind;
        private String sessionId;
        private String taskId;
        private String diagnostic;

        /**
         * Required, non-null {@code kind}: Outcome: task-id, cloud-only, ambiguous, not-found, or unavailable.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder kind(String value) {
            this.kind = value;
            return this;
        }

        /**
         * Required, non-null {@code sessionId}: Canonical session UUID, or the unchanged input when it is not a UUID.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code taskId}: Unique mapped task identifier when the outcome is task-id.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskId(String value) {
            this.taskId = value;
            return this;
        }

        /**
         * Optional {@code diagnostic}: Failure detail when cloud history is unavailable.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder diagnostic(String value) {
            this.diagnostic = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksLookupCloudHistoryIdResult build() {
            return new CloudTasksLookupCloudHistoryIdResult(WireJson.required(kind, "kind"), WireJson.required(sessionId, "sessionId"), taskId, diagnostic);
        }
    }
}

/**
 * Selects the recorded sessions a host will read for a remote task.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksPlanSessionLogsParams(
    /** Service-owned task record, or null when the task lookup produced no record. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("task") Object task,
    /** Explicit session order. An empty list falls back to the task's sessions. */
    @JsonProperty("sessionIds") List<String> sessionIds,
    /** Remote resource identifier included in the diagnostic result. */
    @JsonProperty("resourceId") String resourceId
) {

    /** {@return a new builder requiring calls to {@code task, resourceId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object task;
        private boolean $presence0;
        private List<String> sessionIds;
        private String resourceId;

        /**
         * Must call this setter for {@code task}, even if null: Service-owned task record, or null when the task lookup
         * produced no record.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder task(Object value) {
            this.task = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Optional {@code sessionIds}: Explicit session order. An empty list falls back to the task's sessions.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionIds(List<String> value) {
            this.sessionIds = value;
            return this;
        }

        /**
         * Required, non-null {@code resourceId}: Remote resource identifier included in the diagnostic result.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder resourceId(String value) {
            this.resourceId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksPlanSessionLogsParams build() {
            return new CloudTasksPlanSessionLogsParams(WireJson.required(task, "task", $presence0), sessionIds, WireJson.required(resourceId, "resourceId"));
        }
    }
}

/**
 * Ordered session-log requests without fetching logs or opening a session.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = CloudTasksPlanSessionLogsResult.$NullableDeserializer.class)
record CloudTasksPlanSessionLogsResult(
    /** Whether at least one underlying session was selected. */
    @JsonProperty("found") Boolean found,
    /** Explicit caller order, or task sessions ordered by creation time. */
    @JsonProperty("sessionIds") List<String> sessionIds,
    /** Task name, then the first task-session name, or null when neither exists. */
    @JsonProperty("sessionName") String sessionName,
    /** Session identifiers and prompts in the selected order. */
    @JsonProperty("sessionLogs") List<CloudTasksSessionLog> sessionLogs,
    /** Diagnostic for the selected sessions, or null when no diagnostic exists. */
    @JsonProperty("debugMessage") String debugMessage,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    CloudTasksPlanSessionLogsResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code found, sessionIds, sessionLogs}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private Boolean found;
        private List<String> sessionIds;
        private String sessionName;
        private List<CloudTasksSessionLog> sessionLogs;
        private String debugMessage;

        /**
         * Required, non-null {@code found}: Whether at least one underlying session was selected.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder found(Boolean value) {
            this.found = value;
            return this;
        }

        /**
         * Required, non-null {@code sessionIds}: Explicit caller order, or task sessions ordered by creation time.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionIds(List<String> value) {
            this.sessionIds = value;
            return this;
        }

        /**
         * Optional {@code sessionName}: Task name, then the first task-session name, or null when neither exists.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionName(String value) {
            this.sessionName = WireJson.trackNull(this.$explicitNulls, "sessionName", value);
            return this;
        }

        /**
         * Required, non-null {@code sessionLogs}: Session identifiers and prompts in the selected order.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionLogs(List<CloudTasksSessionLog> value) {
            this.sessionLogs = value;
            return this;
        }

        /**
         * Optional {@code debugMessage}: Diagnostic for the selected sessions, or null when no diagnostic exists.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder debugMessage(String value) {
            this.debugMessage = WireJson.trackNull(this.$explicitNulls, "debugMessage", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksPlanSessionLogsResult build() {
            return new CloudTasksPlanSessionLogsResult(WireJson.required(found, "found"), WireJson.required(sessionIds, "sessionIds"), sessionName, WireJson.required(sessionLogs, "sessionLogs"),
                    debugMessage, WireJson.explicitNulls($explicitNulls::contains, "sessionName", "debugMessage"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, sessionName == null ? "sessionName" : null, debugMessage == null ? "debugMessage" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<CloudTasksPlanSessionLogsResult> {
        @Override
        public CloudTasksPlanSessionLogsResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, CloudTasksPlanSessionLogsResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "sessionName", "debugMessage");
            return new CloudTasksPlanSessionLogsResult(WireJson.readProperty(context, tree, "found", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "sessionIds", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), WireJson.readProperty(context, tree, "sessionName", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "sessionLogs", new com.fasterxml.jackson.core.type.TypeReference<List<CloudTasksSessionLog>>() {}), WireJson.readProperty(context, tree, "debugMessage", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A cloud task's recorded event timeline to replay.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksReplaySessionEventsParams(
    /** JSON event array, as cloudTasks.assembleSessionEvents returns in eventsJson or cloudTasks.getSessionReplay returns in replayEventsJson. */
    @JsonProperty("eventsJson") String eventsJson
) {

    /** {@return a new builder requiring calls to {@code eventsJson}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String eventsJson;

        /**
         * Required, non-null {@code eventsJson}: JSON event array, as cloudTasks.assembleSessionEvents returns in
         * eventsJson or cloudTasks.getSessionReplay returns in replayEventsJson.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder eventsJson(String value) {
            this.eventsJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksReplaySessionEventsParams build() {
            return new CloudTasksReplaySessionEventsParams(WireJson.required(eventsJson, "eventsJson"));
        }
    }
}

/**
 * The event log a session resumed from the timeline holds.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksReplaySessionEventsResult(
    /** Every event, in order, as session.eventLog.read returns it for the resumed session. */
    @JsonProperty("events") List<SessionEvent> events
) {

    /** {@return a new builder requiring calls to {@code events}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private List<SessionEvent> events;

        /**
         * Required, non-null {@code events}: Every event, in order, as session.eventLog.read returns it for the resumed
         * session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder events(List<SessionEvent> value) {
            this.events = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksReplaySessionEventsResult build() {
            return new CloudTasksReplaySessionEventsResult(WireJson.required(events, "events"));
        }
    }
}

/**
 * Identifies one resume value to resolve to an openable session, the credential for its Mission Control steps, and the candidates the caller has already rejected.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = CloudTasksResolveResumeTargetParams.$NullableDeserializer.class)
record CloudTasksResolveResumeTargetParams(
    /** The resume value to resolve: a local session identifier or prefix, or a cloud task identifier. */
    @JsonProperty("id") String id,
    /** Account identity for the Mission Control steps. The runtime resolves the current token for each request. Omit it to run only the local lookups. */
    @JsonProperty("authInfo") Object authInfo,
    /** Retained credential owner used to renew credentials for this request. Omit it to resolve the default credential for `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** Name of the embedding client, reported to Mission Control so the service can attribute the request. */
    @JsonProperty("integrationId") String integrationId,
    /** Overrides the GitHub API base URL the task lookup goes to. Intended for testing against a non-production service; omit it in normal use. */
    @JsonProperty("debugGithubApiUrl") String debugGitHubApiUrl,
    /** Directory holding persisted session state to scan for a local match. Omit it to use the default session home. */
    @JsonProperty("sessionsHome") String sessionsHome,
    /** Whether a task with no recorded CLI run can be hosted locally. Set it when the caller resumes with a remote session. */
    @JsonProperty("allowEmptyCliTask") Boolean allowEmptyCliTask,
    /** Whether the caller can open a cloud session. When false, a task that resolves only to a remote run is reported as unresumable. */
    @JsonProperty("hasRemoteSessionManager") Boolean hasRemoteSessionManager,
    /** Working-directory repository context used to check whether a remote session can be hosted here. Omit it when the caller has no context. */
    @JsonProperty("workingDirectory") CloudTasksResumeWorkingDirectory workingDirectory,
    /** Skip the exact and prefix local-session lookups, because the caller already rejected their candidate. */
    @JsonProperty("skipExactLocal") Boolean skipExactLocal,
    /** Skip the local lookup by task identifier, because the caller already rejected its candidate. */
    @JsonProperty("skipTaskLocal") Boolean skipTaskLocal,
    /** Local session identifiers the caller has already rejected, so resolution skips them and returns the next candidate. Pass the identifiers accumulated across earlier calls. */
    @JsonProperty("ignoredLocalSessionIds") List<String> ignoredLocalSessionIds,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    CloudTasksResolveResumeTargetParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /**
     * {@return a new builder requiring calls to {@code id, integrationId, allowEmptyCliTask, hasRemoteSessionManager,
     * skipExactLocal, skipTaskLocal, ignoredLocalSessionIds}}
     */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String id;
        private Object authInfo;
        private String authContextId;
        private String integrationId;
        private String debugGitHubApiUrl;
        private String sessionsHome;
        private Boolean allowEmptyCliTask;
        private Boolean hasRemoteSessionManager;
        private CloudTasksResumeWorkingDirectory workingDirectory;
        private Boolean skipExactLocal;
        private Boolean skipTaskLocal;
        private List<String> ignoredLocalSessionIds;

        /**
         * Required, non-null {@code id}: The resume value to resolve: a local session identifier or prefix, or a cloud
         * task identifier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Optional {@code authInfo}: Account identity for the Mission Control steps. The runtime resolves the current
         * token for each request. Omit it to run only the local lookups.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = WireJson.trackNull(this.$explicitNulls, "authInfo", value);
            return this;
        }

        /**
         * Optional {@code authContextId}: Retained credential owner used to renew credentials for this request. Omit it
         * to resolve the default credential for `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Name of the embedding client, reported to Mission Control so the
         * service can attribute the request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Optional {@code debugGithubApiUrl}: Overrides the GitHub API base URL the task lookup goes to. Intended for
         * testing against a non-production service; omit it in normal use.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder debugGitHubApiUrl(String value) {
            this.debugGitHubApiUrl = value;
            return this;
        }

        /**
         * Optional {@code sessionsHome}: Directory holding persisted session state to scan for a local match. Omit it
         * to use the default session home.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionsHome(String value) {
            this.sessionsHome = value;
            return this;
        }

        /**
         * Required, non-null {@code allowEmptyCliTask}: Whether a task with no recorded CLI run can be hosted locally.
         * Set it when the caller resumes with a remote session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder allowEmptyCliTask(Boolean value) {
            this.allowEmptyCliTask = value;
            return this;
        }

        /**
         * Required, non-null {@code hasRemoteSessionManager}: Whether the caller can open a cloud session. When false,
         * a task that resolves only to a remote run is reported as unresumable.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder hasRemoteSessionManager(Boolean value) {
            this.hasRemoteSessionManager = value;
            return this;
        }

        /**
         * Optional {@code workingDirectory}: Working-directory repository context used to check whether a remote
         * session can be hosted here. Omit it when the caller has no context.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder workingDirectory(CloudTasksResumeWorkingDirectory value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Required, non-null {@code skipExactLocal}: Skip the exact and prefix local-session lookups, because the
         * caller already rejected their candidate.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder skipExactLocal(Boolean value) {
            this.skipExactLocal = value;
            return this;
        }

        /**
         * Required, non-null {@code skipTaskLocal}: Skip the local lookup by task identifier, because the caller
         * already rejected its candidate.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder skipTaskLocal(Boolean value) {
            this.skipTaskLocal = value;
            return this;
        }

        /**
         * Required, non-null {@code ignoredLocalSessionIds}: Local session identifiers the caller has already rejected,
         * so resolution skips them and returns the next candidate. Pass the identifiers accumulated across earlier
         * calls.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ignoredLocalSessionIds(List<String> value) {
            this.ignoredLocalSessionIds = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksResolveResumeTargetParams build() {
            return new CloudTasksResolveResumeTargetParams(WireJson.required(id, "id"), authInfo, authContextId, WireJson.required(integrationId, "integrationId"), debugGitHubApiUrl, sessionsHome,
                    WireJson.required(allowEmptyCliTask, "allowEmptyCliTask"), WireJson.required(hasRemoteSessionManager, "hasRemoteSessionManager"), workingDirectory,
                    WireJson.required(skipExactLocal, "skipExactLocal"), WireJson.required(skipTaskLocal, "skipTaskLocal"), WireJson.required(ignoredLocalSessionIds, "ignoredLocalSessionIds"),
                    $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, authInfo == null ? "authInfo" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<CloudTasksResolveResumeTargetParams> {
        @Override
        public CloudTasksResolveResumeTargetParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, CloudTasksResolveResumeTargetParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "authInfo");
            return new CloudTasksResolveResumeTargetParams(WireJson.readProperty(context, tree, "id", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "authInfo", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "authContextId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "integrationId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "debugGithubApiUrl", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "sessionsHome", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "allowEmptyCliTask", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "hasRemoteSessionManager", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "workingDirectory", new com.fasterxml.jackson.core.type.TypeReference<CloudTasksResumeWorkingDirectory>() {}), WireJson.readProperty(context, tree, "skipExactLocal", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "skipTaskLocal", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "ignoredLocalSessionIds", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), $explicitNulls);
        }
    }
}

/**
 * One step of resume-target resolution. Read `kind` before any other field. A caller that rejects a `session` candidate calls again with the matching skip flag or ignored identifier.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksResolveResumeTargetResult(
    /** Outcome: `session` when a session to open matched, `handoff` when the remote session must be handed off, `repo-mismatch` when the remote session belongs to another repository, and `not-found` when nothing matched. */
    @JsonProperty("kind") String kind,
    /** Identifier of the session to open. Present only when `kind` is `session`. */
    @JsonProperty("sessionId") String sessionId,
    /** Where the session candidate came from: `exact-local`, `task-local`, `task-api-local`, or `hosted-remote`. */
    @JsonProperty("sessionSource") String sessionSource,
    /** True when the caller must create a local session that hosts the remote session, instead of resuming a persisted one. */
    @JsonProperty("createLocal") Boolean createLocal,
    /** True when the value resolved to an existing local session, remote session, or known but unresumable task. */
    @JsonProperty("resolvedToExisting") Boolean resolvedToExisting,
    /** Warning to show before the caller hosts the remote session. */
    @JsonProperty("warning") String warning,
    /** Mission Control task identifier for a hosted remote session. */
    @JsonProperty("mcTaskId") String mcTaskId,
    /** Existing Mission Control session identifier for a hosted remote session, when the task already has one. */
    @JsonProperty("existingMcSessionId") String existingMcSessionId,
    /** The remote session record, serialized. Present only when `kind` is `handoff`. It is carried as text because its shape is the service's own. */
    @JsonProperty("metadataJson") String metadataJson,
    /** Repository the remote session expects. Present only when `kind` is `repo-mismatch`. */
    @JsonProperty("expected") String expected,
    /** Repository of the current working directory. Present only when `kind` is `repo-mismatch`. */
    @JsonProperty("current") String current,
    /** Why the cloud lookup produced less than it could have, for logging. It can accompany a successful outcome, so it is not a failure signal. */
    @JsonProperty("diagnostic") String diagnostic,
    /** Human-readable explanation of a failed Mission Control call. Resolution still reports its outcome. */
    @JsonProperty("errorMessage") String errorMessage,
    /** HTTP status code of the failed call, when one was received. */
    @JsonProperty("errorStatusCode") Long errorStatusCode,
    /** Machine-readable classification of the failure, when the service supplied one. Treat an unrecognized value as a generic failure. */
    @JsonProperty("errorKind") String errorKind,
    /** The error body the service returned, preserved verbatim so a host can surface the service's own message. */
    @JsonProperty("errorPayloadJson") String errorPayloadJson
) {

    /** {@return a new builder requiring calls to {@code kind, createLocal, resolvedToExisting}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String kind;
        private String sessionId;
        private String sessionSource;
        private Boolean createLocal;
        private Boolean resolvedToExisting;
        private String warning;
        private String mcTaskId;
        private String existingMcSessionId;
        private String metadataJson;
        private String expected;
        private String current;
        private String diagnostic;
        private String errorMessage;
        private Long errorStatusCode;
        private String errorKind;
        private String errorPayloadJson;

        /**
         * Required, non-null {@code kind}: Outcome: `session` when a session to open matched, `handoff` when the remote
         * session must be handed off, `repo-mismatch` when the remote session belongs to another repository, and
         * `not-found` when nothing matched.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder kind(String value) {
            this.kind = value;
            return this;
        }

        /**
         * Optional {@code sessionId}: Identifier of the session to open. Present only when `kind` is `session`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code sessionSource}: Where the session candidate came from: `exact-local`, `task-local`,
         * `task-api-local`, or `hosted-remote`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionSource(String value) {
            this.sessionSource = value;
            return this;
        }

        /**
         * Required, non-null {@code createLocal}: True when the caller must create a local session that hosts the
         * remote session, instead of resuming a persisted one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder createLocal(Boolean value) {
            this.createLocal = value;
            return this;
        }

        /**
         * Required, non-null {@code resolvedToExisting}: True when the value resolved to an existing local session,
         * remote session, or known but unresumable task.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder resolvedToExisting(Boolean value) {
            this.resolvedToExisting = value;
            return this;
        }

        /**
         * Optional {@code warning}: Warning to show before the caller hosts the remote session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder warning(String value) {
            this.warning = value;
            return this;
        }

        /**
         * Optional {@code mcTaskId}: Mission Control task identifier for a hosted remote session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder mcTaskId(String value) {
            this.mcTaskId = value;
            return this;
        }

        /**
         * Optional {@code existingMcSessionId}: Existing Mission Control session identifier for a hosted remote
         * session, when the task already has one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder existingMcSessionId(String value) {
            this.existingMcSessionId = value;
            return this;
        }

        /**
         * Optional {@code metadataJson}: The remote session record, serialized. Present only when `kind` is `handoff`.
         * It is carried as text because its shape is the service's own.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder metadataJson(String value) {
            this.metadataJson = value;
            return this;
        }

        /**
         * Optional {@code expected}: Repository the remote session expects. Present only when `kind` is
         * `repo-mismatch`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder expected(String value) {
            this.expected = value;
            return this;
        }

        /**
         * Optional {@code current}: Repository of the current working directory. Present only when `kind` is
         * `repo-mismatch`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder current(String value) {
            this.current = value;
            return this;
        }

        /**
         * Optional {@code diagnostic}: Why the cloud lookup produced less than it could have, for logging. It can
         * accompany a successful outcome, so it is not a failure signal.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder diagnostic(String value) {
            this.diagnostic = value;
            return this;
        }

        /**
         * Optional {@code errorMessage}: Human-readable explanation of a failed Mission Control call. Resolution still
         * reports its outcome.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        /**
         * Optional {@code errorStatusCode}: HTTP status code of the failed call, when one was received.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorStatusCode(Long value) {
            this.errorStatusCode = value;
            return this;
        }

        /**
         * Optional {@code errorKind}: Machine-readable classification of the failure, when the service supplied one.
         * Treat an unrecognized value as a generic failure.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorKind(String value) {
            this.errorKind = value;
            return this;
        }

        /**
         * Optional {@code errorPayloadJson}: The error body the service returned, preserved verbatim so a host can
         * surface the service's own message.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorPayloadJson(String value) {
            this.errorPayloadJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksResolveResumeTargetResult build() {
            return new CloudTasksResolveResumeTargetResult(WireJson.required(kind, "kind"), sessionId, sessionSource, WireJson.required(createLocal, "createLocal"),
                    WireJson.required(resolvedToExisting, "resolvedToExisting"), warning, mcTaskId, existingMcSessionId, metadataJson, expected, current, diagnostic, errorMessage, errorStatusCode,
                    errorKind, errorPayloadJson);
        }
    }
}

/**
 * Resolves task-derived metadata before a host reconstructs a remote session.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = CloudTasksResolveSessionFacetsParams.$NullableDeserializer.class)
record CloudTasksResolveSessionFacetsParams(
    /** Mission Control task record, with its service-owned fields preserved. */
    @JsonProperty("task") Object task,
    /** Explicit task type that takes precedence over the task's collaborators. */
    @JsonProperty("taskType") String taskType,
    /** Explicit session state that takes precedence over the task's state. */
    @JsonProperty("state") String state,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    CloudTasksResolveSessionFacetsParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private Object task;
        private String taskType;
        private String state;

        /**
         * Optional {@code task}: Mission Control task record, with its service-owned fields preserved.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder task(Object value) {
            this.task = WireJson.trackNull(this.$explicitNulls, "task", value);
            return this;
        }

        /**
         * Optional {@code taskType}: Explicit task type that takes precedence over the task's collaborators.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskType(String value) {
            this.taskType = value;
            return this;
        }

        /**
         * Optional {@code state}: Explicit session state that takes precedence over the task's state.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder state(String value) {
            this.state = value;
            return this;
        }

        /** {@return a new record} */
        public CloudTasksResolveSessionFacetsParams build() {
            return new CloudTasksResolveSessionFacetsParams(task, taskType, state, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, task == null ? "task" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<CloudTasksResolveSessionFacetsParams> {
        @Override
        public CloudTasksResolveSessionFacetsParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, CloudTasksResolveSessionFacetsParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "task");
            return new CloudTasksResolveSessionFacetsParams(WireJson.readProperty(context, tree, "task", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "taskType", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "state", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Metadata for a reconstructed remote session, after explicit overrides apply.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksResolveSessionFacetsResult(
    /** Resolved task type, absent when neither a task nor an override exists. */
    @JsonProperty("taskType") String taskType,
    /** Nonempty task expiration timestamp; the host retains its own Date override. */
    @JsonProperty("staleAt") String staleAt,
    /** Resolved session state, including an explicit empty-string override. */
    @JsonProperty("state") String state
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String taskType;
        private String staleAt;
        private String state;

        /**
         * Optional {@code taskType}: Resolved task type, absent when neither a task nor an override exists.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskType(String value) {
            this.taskType = value;
            return this;
        }

        /**
         * Optional {@code staleAt}: Nonempty task expiration timestamp; the host retains its own Date override.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder staleAt(String value) {
            this.staleAt = value;
            return this;
        }

        /**
         * Optional {@code state}: Resolved session state, including an explicit empty-string override.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder state(String value) {
            this.state = value;
            return this;
        }

        /** {@return a new record} */
        public CloudTasksResolveSessionFacetsResult build() {
            return new CloudTasksResolveSessionFacetsResult(taskType, staleAt, state);
        }
    }
}

/**
 * Identifies one cloud coding-agent task to resolve to an openable session, the credential to resolve it under, and the local candidates the caller has already rejected.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksResolveTaskIdParams(
    /** Identifier of the cloud task to resolve. */
    @JsonProperty("taskId") String taskId,
    /** The credential the lookup is performed under, carried opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from it. Required: the task endpoint is per-account, so there is no unauthenticated form of this call. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. Omit it to resolve the default for the supplied `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** Name of the embedding client, reported to Mission Control so the service can attribute the request. */
    @JsonProperty("integrationId") String integrationId,
    /** Overrides the GitHub API base URL the task lookup goes to. Intended for testing against a non-production service; omit it in normal use. */
    @JsonProperty("debugGithubApiUrl") String debugGitHubApiUrl,
    /** Directory holding persisted session state to scan for a local match. Omit it to use the default session home. */
    @JsonProperty("sessionsHome") String sessionsHome,
    /** Whether a task carrying no recorded CLI run still counts as a match. Set it when the caller wants the task itself, not only a run that already produced a session. */
    @JsonProperty("allowEmptyCliTask") Boolean allowEmptyCliTask,
    /** Whether the caller can open a cloud session. When false, a task that resolves only to a remote run is reported as unresumable instead, because the caller could not act on it. */
    @JsonProperty("hasRemoteSessionManager") Boolean hasRemoteSessionManager,
    /** Local session identifiers the caller has already rejected, so resolution skips them and returns the next candidate. Pass the identifiers accumulated across earlier calls, not only the last one. */
    @JsonProperty("ignoredLocalSessionIds") List<String> ignoredLocalSessionIds
) {

    /**
     * {@return a new builder requiring calls to {@code taskId, authInfo, integrationId, allowEmptyCliTask,
     * hasRemoteSessionManager, ignoredLocalSessionIds}}
     */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String taskId;
        private Object authInfo;
        private boolean $presence1;
        private String authContextId;
        private String integrationId;
        private String debugGitHubApiUrl;
        private String sessionsHome;
        private Boolean allowEmptyCliTask;
        private Boolean hasRemoteSessionManager;
        private List<String> ignoredLocalSessionIds;

        /**
         * Required, non-null {@code taskId}: Identifier of the cloud task to resolve.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskId(String value) {
            this.taskId = value;
            return this;
        }

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the lookup is performed under,
         * carried opaquely because its shape is the host's own and the runtime only resolves a token and an API
         * endpoint from it. Required: the task endpoint is per-account, so there is no unauthenticated form of this
         * call.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         * Omit it to resolve the default for the supplied `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Name of the embedding client, reported to Mission Control so the
         * service can attribute the request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Optional {@code debugGithubApiUrl}: Overrides the GitHub API base URL the task lookup goes to. Intended for
         * testing against a non-production service; omit it in normal use.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder debugGitHubApiUrl(String value) {
            this.debugGitHubApiUrl = value;
            return this;
        }

        /**
         * Optional {@code sessionsHome}: Directory holding persisted session state to scan for a local match. Omit it
         * to use the default session home.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionsHome(String value) {
            this.sessionsHome = value;
            return this;
        }

        /**
         * Required, non-null {@code allowEmptyCliTask}: Whether a task carrying no recorded CLI run still counts as a
         * match. Set it when the caller wants the task itself, not only a run that already produced a session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder allowEmptyCliTask(Boolean value) {
            this.allowEmptyCliTask = value;
            return this;
        }

        /**
         * Required, non-null {@code hasRemoteSessionManager}: Whether the caller can open a cloud session. When false,
         * a task that resolves only to a remote run is reported as unresumable instead, because the caller could not
         * act on it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder hasRemoteSessionManager(Boolean value) {
            this.hasRemoteSessionManager = value;
            return this;
        }

        /**
         * Required, non-null {@code ignoredLocalSessionIds}: Local session identifiers the caller has already rejected,
         * so resolution skips them and returns the next candidate. Pass the identifiers accumulated across earlier
         * calls, not only the last one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ignoredLocalSessionIds(List<String> value) {
            this.ignoredLocalSessionIds = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksResolveTaskIdParams build() {
            return new CloudTasksResolveTaskIdParams(WireJson.required(taskId, "taskId"), WireJson.required(authInfo, "authInfo", $presence1), authContextId,
                    WireJson.required(integrationId, "integrationId"), debugGitHubApiUrl, sessionsHome, WireJson.required(allowEmptyCliTask, "allowEmptyCliTask"),
                    WireJson.required(hasRemoteSessionManager, "hasRemoteSessionManager"), WireJson.required(ignoredLocalSessionIds, "ignoredLocalSessionIds"));
        }
    }
}

/**
 * What a caller should open for the task. The four outcomes are distinct and carry different payloads, so read `kind` before any other field.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksResolveTaskIdResult(
    /** Outcome of the resolution: `local-session` when a persisted session matched, `remote-session` when only a cloud run did, `unresumable-task` when the task exists but cannot be continued, `none` when nothing matched, and `error` when the service call failed. */
    @JsonProperty("kind") String kind,
    /** Identifier of the matched local session. Present only when `kind` is `local-session`. */
    @JsonProperty("sessionId") String sessionId,
    /** The cloud session record, serialized, describing the run to open. Present only when `kind` is `remote-session`. It is carried as text because its shape is the service's own and the runtime does not narrow it. */
    @JsonProperty("metadataJson") String metadataJson,
    /** Why the cloud lookup produced less than it could have, for logging. It accompanies a successful outcome as well, so it is not a failure signal. */
    @JsonProperty("diagnostic") String diagnostic,
    /** Human-readable explanation of a failed service call. Present only when `kind` is `error`. */
    @JsonProperty("errorMessage") String errorMessage,
    /** HTTP status code of the failed call, when one was received. */
    @JsonProperty("errorStatusCode") Long errorStatusCode,
    /** Machine-readable classification of the failure, when the service supplied one. The vocabulary is the service's and grows with it, so treat an unrecognized value as a generic failure. */
    @JsonProperty("errorKind") String errorKind,
    /** The error body the service returned, preserved verbatim so a host can surface the service's own message. */
    @JsonProperty("errorPayloadJson") String errorPayloadJson
) {

    /** {@return a new builder requiring calls to {@code kind}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String kind;
        private String sessionId;
        private String metadataJson;
        private String diagnostic;
        private String errorMessage;
        private Long errorStatusCode;
        private String errorKind;
        private String errorPayloadJson;

        /**
         * Required, non-null {@code kind}: Outcome of the resolution: `local-session` when a persisted session matched,
         * `remote-session` when only a cloud run did, `unresumable-task` when the task exists but cannot be continued,
         * `none` when nothing matched, and `error` when the service call failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder kind(String value) {
            this.kind = value;
            return this;
        }

        /**
         * Optional {@code sessionId}: Identifier of the matched local session. Present only when `kind` is
         * `local-session`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code metadataJson}: The cloud session record, serialized, describing the run to open. Present only
         * when `kind` is `remote-session`. It is carried as text because its shape is the service's own and the runtime
         * does not narrow it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder metadataJson(String value) {
            this.metadataJson = value;
            return this;
        }

        /**
         * Optional {@code diagnostic}: Why the cloud lookup produced less than it could have, for logging. It
         * accompanies a successful outcome as well, so it is not a failure signal.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder diagnostic(String value) {
            this.diagnostic = value;
            return this;
        }

        /**
         * Optional {@code errorMessage}: Human-readable explanation of a failed service call. Present only when `kind`
         * is `error`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        /**
         * Optional {@code errorStatusCode}: HTTP status code of the failed call, when one was received.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorStatusCode(Long value) {
            this.errorStatusCode = value;
            return this;
        }

        /**
         * Optional {@code errorKind}: Machine-readable classification of the failure, when the service supplied one.
         * The vocabulary is the service's and grows with it, so treat an unrecognized value as a generic failure.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorKind(String value) {
            this.errorKind = value;
            return this;
        }

        /**
         * Optional {@code errorPayloadJson}: The error body the service returned, preserved verbatim so a host can
         * surface the service's own message.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorPayloadJson(String value) {
            this.errorPayloadJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksResolveTaskIdResult build() {
            return new CloudTasksResolveTaskIdResult(WireJson.required(kind, "kind"), sessionId, metadataJson, diagnostic, errorMessage, errorStatusCode, errorKind, errorPayloadJson);
        }
    }
}

/**
 * Repository context of the working directory that would host a resumed remote session.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksResumeWorkingDirectory(
    /** Repository host type, for example `github`. */
    @JsonProperty("hostType") String hostType,
    /** Repository in `owner/name` form. */
    @JsonProperty("repository") String repository,
    /** Checked-out branch. */
    @JsonProperty("branch") String branch
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String hostType;
        private String repository;
        private String branch;

        /**
         * Optional {@code hostType}: Repository host type, for example `github`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder hostType(String value) {
            this.hostType = value;
            return this;
        }

        /**
         * Optional {@code repository}: Repository in `owner/name` form.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repository(String value) {
            this.repository = value;
            return this;
        }

        /**
         * Optional {@code branch}: Checked-out branch.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /** {@return a new record} */
        public CloudTasksResumeWorkingDirectory build() {
            return new CloudTasksResumeWorkingDirectory(hostType, repository, branch);
        }
    }
}

/**
 * One selected session and the prompt to insert before its recorded events.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = CloudTasksSessionLog.$NullableDeserializer.class)
record CloudTasksSessionLog(
    /** Session whose logs the host reads. */
    @JsonProperty("sessionId") String sessionId,
    /** Task-session prompt, or null when that session has no recorded prompt. */
    @JsonProperty("prompt") String prompt,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    CloudTasksSessionLog { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code sessionId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String sessionId;
        private String prompt;

        /**
         * Required, non-null {@code sessionId}: Session whose logs the host reads.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code prompt}: Task-session prompt, or null when that session has no recorded prompt.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder prompt(String value) {
            this.prompt = WireJson.trackNull(this.$explicitNulls, "prompt", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksSessionLog build() {
            return new CloudTasksSessionLog(WireJson.required(sessionId, "sessionId"), prompt, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, prompt == null ? "prompt" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<CloudTasksSessionLog> {
        @Override
        public CloudTasksSessionLog deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, CloudTasksSessionLog.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "prompt");
            return new CloudTasksSessionLog(WireJson.readProperty(context, tree, "sessionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "prompt", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Recorded Mission Control logs and the prompt for one remote session.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = CloudTasksSessionLogsInput.$NullableDeserializer.class)
record CloudTasksSessionLogsInput(
    /** Prompt to insert before this session's events. Missing, null, or empty inserts no prompt. */
    @JsonProperty("prompt") String prompt,
    /** JSON array of Mission Control logs, as returned by cloudTasks.getSessionLogs. Use [] for absent logs. */
    @JsonProperty("logsJson") String logsJson,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    CloudTasksSessionLogsInput { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code logsJson}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String prompt;
        private String logsJson;

        /**
         * Optional {@code prompt}: Prompt to insert before this session's events. Missing, null, or empty inserts no
         * prompt.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder prompt(String value) {
            this.prompt = WireJson.trackNull(this.$explicitNulls, "prompt", value);
            return this;
        }

        /**
         * Required, non-null {@code logsJson}: JSON array of Mission Control logs, as returned by
         * cloudTasks.getSessionLogs. Use [] for absent logs.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder logsJson(String value) {
            this.logsJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksSessionLogsInput build() {
            return new CloudTasksSessionLogsInput(prompt, WireJson.required(logsJson, "logsJson"), $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, prompt == null ? "prompt" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<CloudTasksSessionLogsInput> {
        @Override
        public CloudTasksSessionLogsInput deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, CloudTasksSessionLogsInput.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "prompt");
            return new CloudTasksSessionLogsInput(WireJson.readProperty(context, tree, "prompt", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "logsJson", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Identifies one cloud coding-agent task whose sharing status is to be changed, the status to set, and the credential to change it under.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksSetSharingStatusParams(
    /** Explicit Mission Control endpoint selected by the host. Omission derives it from the identity. */
    @JsonProperty("baseUrl") String baseUrl,
    /** The credential the change is performed under, carried opaquely because its shape is the host's own and the runtime only resolves a token and an API endpoint from it. The token itself is never carried across the door. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. Omit it to resolve the default for the supplied `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** Name of the embedding client, reported to the service so it can attribute the request. */
    @JsonProperty("integrationId") String integrationId,
    /** Identifier of the cloud task whose sharing status is changed. */
    @JsonProperty("taskId") String taskId,
    /** The sharing status to set, sent to the service verbatim. It is a free-form string rather than a closed set because the service owns these values and may add one; narrowing it here would reject a status the service accepts. */
    @JsonProperty("sharingStatus") String sharingStatus
) {

    /** {@return a new builder requiring calls to {@code authInfo, integrationId, taskId, sharingStatus}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String baseUrl;
        private Object authInfo;
        private boolean $presence1;
        private String authContextId;
        private String integrationId;
        private String taskId;
        private String sharingStatus;

        /**
         * Optional {@code baseUrl}: Explicit Mission Control endpoint selected by the host. Omission derives it from
         * the identity.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder baseUrl(String value) {
            this.baseUrl = value;
            return this;
        }

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the change is performed under,
         * carried opaquely because its shape is the host's own and the runtime only resolves a token and an API
         * endpoint from it. The token itself is never carried across the door.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         * Omit it to resolve the default for the supplied `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Name of the embedding client, reported to the service so it can
         * attribute the request.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Required, non-null {@code taskId}: Identifier of the cloud task whose sharing status is changed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder taskId(String value) {
            this.taskId = value;
            return this;
        }

        /**
         * Required, non-null {@code sharingStatus}: The sharing status to set, sent to the service verbatim. It is a
         * free-form string rather than a closed set because the service owns these values and may add one; narrowing it
         * here would reject a status the service accepts.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sharingStatus(String value) {
            this.sharingStatus = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksSetSharingStatusParams build() {
            return new CloudTasksSetSharingStatusParams(baseUrl, WireJson.required(authInfo, "authInfo", $presence1), authContextId, WireJson.required(integrationId, "integrationId"),
                    WireJson.required(taskId, "taskId"), WireJson.required(sharingStatus, "sharingStatus"));
        }
    }
}

/**
 * The sharing status a cloud task carries after the call. Read `credentialResolved` first: when it is false no request was attempted at all, which is a different outcome from a request the service declined.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record CloudTasksSharingStatusResult(
    /** Whether a credential could be resolved for the supplied `authInfo` at all. When false no request was attempted and every other field is absent, which a caller must not report as a transport failure: the account simply has no usable credential. */
    @JsonProperty("credentialResolved") Boolean credentialResolved,
    /** Whether the service returned the task successfully. Meaningful only when `credentialResolved` is true. */
    @JsonProperty("ok") Boolean ok,
    /** The task's sharing status, as the service reported it. Absent when the call did not succeed, and also when the service returned a task that carries no sharing status at all. It is a free-form string rather than a closed set because the service owns these values; a caller that only understands some of them should treat an unrecognized one as unknown rather than as an error. */
    @JsonProperty("sharingStatus") String sharingStatus
) {

    /** {@return a new builder requiring calls to {@code credentialResolved, ok}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean credentialResolved;
        private Boolean ok;
        private String sharingStatus;

        /**
         * Required, non-null {@code credentialResolved}: Whether a credential could be resolved for the supplied
         * `authInfo` at all. When false no request was attempted and every other field is absent, which a caller must
         * not report as a transport failure: the account simply has no usable credential.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder credentialResolved(Boolean value) {
            this.credentialResolved = value;
            return this;
        }

        /**
         * Required, non-null {@code ok}: Whether the service returned the task successfully. Meaningful only when
         * `credentialResolved` is true.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ok(Boolean value) {
            this.ok = value;
            return this;
        }

        /**
         * Optional {@code sharingStatus}: The task's sharing status, as the service reported it. Absent when the call
         * did not succeed, and also when the service returned a task that carries no sharing status at all. It is a
         * free-form string rather than a closed set because the service owns these values; a caller that only
         * understands some of them should treat an unrecognized one as unknown rather than as an error.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sharingStatus(String value) {
            this.sharingStatus = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public CloudTasksSharingStatusResult build() {
            return new CloudTasksSharingStatusResult(WireJson.required(credentialResolved, "credentialResolved"), WireJson.required(ok, "ok"), sharingStatus);
        }
    }
}
