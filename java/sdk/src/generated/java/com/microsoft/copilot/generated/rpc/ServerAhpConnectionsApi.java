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
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code ahp.connections} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerAhpConnectionsApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerAhpConnectionsApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Creates a session at the remote AHP source and returns its refreshed catalog state. This does not create a local SDK attachment.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpConnectionCreateSessionResult> createSession(AhpConnectionsCreateSessionParams params) {
        return caller.invoke("ahp.connections.createSession", params, AhpConnectionCreateSessionResult.class);
    }

    /**
     * Selects a source catalog session without subscribing to its complete state. A null summary means no session matched.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpConnectionSelectSessionResult> selectSession(AhpConnectionsSelectSessionParams params) {
        return caller.invoke("ahp.connections.selectSession", params, AhpConnectionSelectSessionResult.class);
    }

    /**
     * Disposes a session at the remote source for every attached client. This is not a local SDK detach.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> disposeSession(AhpConnectionsDisposeSessionParams params) {
        return caller.invoke("ahp.connections.disposeSession", params, Void.class);
    }

    /**
     * Creates an inert outgoing AHP connection owned by this admitted SDK connection. Uses the account of the named session that this connection owns, else the connection's original auth owner or server auth context. Never accepts a setup bearer.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpConnectionStateResult> create(AhpConnectionsCreateParams params) {
        return caller.invoke("ahp.connections.create", params, AhpConnectionStateResult.class);
    }

    /**
     * Attaches a runtime-owned SDK session facade to a session on the caller's outgoing AHP connection. Session state, history, approvals, and turn lifetimes stay in the runtime.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpSessionAttachResult> attachSession(AhpConnectionsAttachSessionParams params) {
        return caller.invoke("ahp.connections.attachSession", params, AhpSessionAttachResult.class);
    }

    /**
     * Releases the caller's AHP session facade, settles pending requests, and releases its subscription without disposing the host session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> detachSession(AhpConnectionsDetachSessionParams params) {
        return caller.invoke("ahp.connections.detachSession", params, Void.class);
    }

    /**
     * Connects and initializes an owned outgoing AHP connection. Connection errors remain in the returned state.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpConnectionStateResult> connect(AhpConnectionsConnectParams params) {
        return caller.invoke("ahp.connections.connect", params, AhpConnectionStateResult.class);
    }

    /**
     * Reconnects the same outgoing client and restores its active subscriptions.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpConnectionStateResult> reconnect(AhpConnectionsReconnectParams params) {
        return caller.invoke("ahp.connections.reconnect", params, AhpConnectionStateResult.class);
    }

    /**
     * Refreshes the outgoing connection's session catalog.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpConnectionStateResult> refresh(AhpConnectionsRefreshParams params) {
        return caller.invoke("ahp.connections.refresh", params, AhpConnectionStateResult.class);
    }

    /**
     * Authenticates pending protected resources with this connection's renewable account-bound credential. Reports failures per resource.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<List<AhpConnectionResourceAuthResult>> authenticate(AhpConnectionsAuthenticateParams params) {
        return caller.invoke("ahp.connections.authenticate", params, RpcMapper.INSTANCE.getTypeFactory().constructCollectionType(List.class, AhpConnectionResourceAuthResult.class));
    }

    /**
     * Waits for the next connection-owned event batch. Only one reader may wait at a time. Disposal releases the waiter.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpConnectionReadEventsResult> readEvents(AhpConnectionsReadEventsParams params) {
        return caller.invoke("ahp.connections.readEvents", params, AhpConnectionReadEventsResult.class);
    }

    /**
     * Disposes an owned outgoing connection, cancels its protocol work, and releases its subscriptions.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> dispose(AhpConnectionsDisposeParams params) {
        return caller.invoke("ahp.connections.dispose", params, Void.class);
    }

}

/**
 * A session created at the remote source and its refreshed connection snapshot.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionCreateSessionResult(
    /** Remote AHP session URI. */
    @JsonProperty("uri") String uri,
    /** Connection state after the source refreshed its catalog. */
    @JsonProperty("stateJson") String stateJson
) {

    /** {@return a new builder requiring calls to {@code uri, stateJson}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String uri;
        private String stateJson;

        /**
         * Required, non-null {@code uri}: Remote AHP session URI.
         */
        public Builder uri(String value) {
            this.uri = value;
            return this;
        }

        /**
         * Required, non-null {@code stateJson}: Connection state after the source refreshed its catalog.
         */
        public Builder stateJson(String value) {
            this.stateJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionCreateSessionResult build() {
            return new AhpConnectionCreateSessionResult(WireJson.required(uri, "uri"), WireJson.required(stateJson, "stateJson"));
        }
    }
}

/**
 * Seeds a model selection on a newly created AHP session.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionModelSelection(
    /** Host-advertised model identifier. */
    @JsonProperty("id") String id,
    /** Provider-defined model configuration. */
    @JsonInclude(value = JsonInclude.Include.NON_NULL, content = JsonInclude.Include.ALWAYS)
    @JsonProperty("config") Map<String, Object> config
) {

    /** {@return a new builder requiring calls to {@code id}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String id;
        private Map<String, Object> config;

        /**
         * Required, non-null {@code id}: Host-advertised model identifier.
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Optional {@code config}: Provider-defined model configuration.
         */
        public Builder config(Map<String, Object> value) {
            this.config = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionModelSelection build() {
            return new AhpConnectionModelSelection(WireJson.required(id, "id"), config);
        }
    }
}

/**
 * Seeds project provisioning on a newly created AHP session.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = AhpConnectionProjectOptions.$NullableDeserializer.class)
record AhpConnectionProjectOptions(
    /** Credential-free HTTPS clone URL. */
    @JsonProperty("cloneUrl") String cloneUrl,
    /** Optional branch for the session worktree. */
    @JsonProperty("baseBranch") String baseBranch,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    AhpConnectionProjectOptions { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code cloneUrl}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String cloneUrl;
        private String baseBranch;

        /**
         * Required, non-null {@code cloneUrl}: Credential-free HTTPS clone URL.
         */
        public Builder cloneUrl(String value) {
            this.cloneUrl = value;
            return this;
        }

        /**
         * Optional {@code baseBranch}: Optional branch for the session worktree.
         */
        public Builder baseBranch(String value) {
            this.baseBranch = WireJson.trackNull(this.$explicitNulls, "baseBranch", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionProjectOptions build() {
            return new AhpConnectionProjectOptions(WireJson.required(cloneUrl, "cloneUrl"), baseBranch, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, baseBranch == null ? "baseBranch" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<AhpConnectionProjectOptions> {
        @Override
        public AhpConnectionProjectOptions deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, AhpConnectionProjectOptions.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "baseBranch");
            return new AhpConnectionProjectOptions(WireJson.readProperty(context, tree, "cloneUrl", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "baseBranch", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Events admitted for this connection, in protocol order.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionReadEventsResult(
    /** The next queued events. Empty only after disposal. */
    @JsonProperty("events") List<Object> events
) {

    /** {@return a new builder requiring calls to {@code events}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<Object> events;

        /**
         * Required, non-null {@code events}: The next queued events. Empty only after disposal.
         */
        public Builder events(List<Object> value) {
            this.events = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionReadEventsResult build() {
            return new AhpConnectionReadEventsResult(WireJson.required(events, "events"));
        }
    }
}

/**
 * The outcome for one protected resource.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = AhpConnectionResourceAuthResult.$NullableDeserializer.class)
record AhpConnectionResourceAuthResult(
    /** Protected resource URI. */
    @JsonProperty("resource") String resource,
    /** Whether the host accepted the credential. */
    @JsonProperty("ok") Boolean ok,
    /** Failure detail when the host rejected the credential. */
    @JsonProperty("error") String error,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    AhpConnectionResourceAuthResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code resource, ok}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String resource;
        private Boolean ok;
        private String error;

        /**
         * Required, non-null {@code resource}: Protected resource URI.
         */
        public Builder resource(String value) {
            this.resource = value;
            return this;
        }

        /**
         * Required, non-null {@code ok}: Whether the host accepted the credential.
         */
        public Builder ok(Boolean value) {
            this.ok = value;
            return this;
        }

        /**
         * Optional {@code error}: Failure detail when the host rejected the credential.
         */
        public Builder error(String value) {
            this.error = WireJson.trackNull(this.$explicitNulls, "error", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionResourceAuthResult build() {
            return new AhpConnectionResourceAuthResult(WireJson.required(resource, "resource"), WireJson.required(ok, "ok"), error, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, error == null ? "error" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<AhpConnectionResourceAuthResult> {
        @Override
        public AhpConnectionResourceAuthResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, AhpConnectionResourceAuthResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "error");
            return new AhpConnectionResourceAuthResult(WireJson.readProperty(context, tree, "resource", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "ok", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "error", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * The selected source catalog row.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionSelectSessionResult(
    /** Serialized AHP session summary, or null when no row matches. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("summaryJson") String summaryJson
) {

    /** {@return a new builder requiring calls to {@code summaryJson}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String summaryJson;
        private boolean $presence0;

        /**
         * Must call this setter for {@code summaryJson}, even if null: Serialized AHP session summary, or null when no
         * row matches.
         */
        public Builder summaryJson(String value) {
            this.summaryJson = value;
            this.$presence0 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public AhpConnectionSelectSessionResult build() {
            return new AhpConnectionSelectSessionResult(WireJson.required(summaryJson, "summaryJson", $presence0));
        }
    }
}

/**
 * Options understood by the remote AHP session source.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = AhpConnectionSessionOptions.$NullableDeserializer.class)
record AhpConnectionSessionOptions(
    /** Host-advertised agent provider. */
    @JsonProperty("provider") String provider,
    /** Initial model selection. */
    @JsonProperty("model") AhpConnectionModelSelection model,
    /** Agent-specific initial configuration. */
    @JsonInclude(value = JsonInclude.Include.NON_NULL, content = JsonInclude.Include.ALWAYS)
    @JsonProperty("config") Map<String, Object> config,
    /** Directory on the remote host. Omission uses its default. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Optional project to provision before session creation. */
    @JsonProperty("project") AhpConnectionProjectOptions project,
    /** UUID for the created session. Omission picks a fresh one. A Mission Control multiplayer
task passes its allocated root session ID, which other participants' clients bind to. */
    @JsonProperty("sessionId") String sessionId,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    AhpConnectionSessionOptions { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String provider;
        private AhpConnectionModelSelection model;
        private Map<String, Object> config;
        private String workingDirectory;
        private AhpConnectionProjectOptions project;
        private String sessionId;

        /**
         * Optional {@code provider}: Host-advertised agent provider.
         */
        public Builder provider(String value) {
            this.provider = WireJson.trackNull(this.$explicitNulls, "provider", value);
            return this;
        }

        /**
         * Optional {@code model}: Initial model selection.
         */
        public Builder model(AhpConnectionModelSelection value) {
            this.model = WireJson.trackNull(this.$explicitNulls, "model", value);
            return this;
        }

        /**
         * Optional {@code config}: Agent-specific initial configuration.
         */
        public Builder config(Map<String, Object> value) {
            this.config = value;
            return this;
        }

        /**
         * Optional {@code workingDirectory}: Directory on the remote host. Omission uses its default.
         */
        public Builder workingDirectory(String value) {
            this.workingDirectory = WireJson.trackNull(this.$explicitNulls, "workingDirectory", value);
            return this;
        }

        /**
         * Optional {@code project}: Optional project to provision before session creation.
         */
        public Builder project(AhpConnectionProjectOptions value) {
            this.project = WireJson.trackNull(this.$explicitNulls, "project", value);
            return this;
        }

        /**
         * Optional {@code sessionId}: UUID for the created session. Omission picks a fresh one. A Mission Control
         * multiplayer task passes its allocated root session ID, which other participants' clients bind to.
         */
        public Builder sessionId(String value) {
            this.sessionId = WireJson.trackNull(this.$explicitNulls, "sessionId", value);
            return this;
        }

        /** {@return a new record} */
        public AhpConnectionSessionOptions build() {
            return new AhpConnectionSessionOptions(provider, model, config, workingDirectory, project, sessionId,
                    WireJson.explicitNulls($explicitNulls::contains, "provider", "model", "workingDirectory", "project", "sessionId"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, provider == null ? "provider" : null, model == null ? "model" : null, workingDirectory == null ? "workingDirectory" : null,
                project == null ? "project" : null, sessionId == null ? "sessionId" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<AhpConnectionSessionOptions> {
        @Override
        public AhpConnectionSessionOptions deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, AhpConnectionSessionOptions.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "provider", "model", "workingDirectory", "project", "sessionId");
            return new AhpConnectionSessionOptions(WireJson.readProperty(context, tree, "provider", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "model", new com.fasterxml.jackson.core.type.TypeReference<AhpConnectionModelSelection>() {}), WireJson.readProperty(context, tree, "config", new com.fasterxml.jackson.core.type.TypeReference<Map<String, Object>>() {}), WireJson.readProperty(context, tree, "workingDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "project", new com.fasterxml.jackson.core.type.TypeReference<AhpConnectionProjectOptions>() {}), WireJson.readProperty(context, tree, "sessionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * The connection's current protocol snapshot and negotiated client identity.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionStateResult(
    /** Opaque connection identifier scoped to the originating SDK connection. */
    @JsonProperty("connectionId") String connectionId,
    /** Serialized AHP relay state, including its monotonic revision. */
    @JsonProperty("stateJson") String stateJson,
    /** Effective client identity, including any Mission Control assignment. */
    @JsonProperty("clientId") String clientId
) {

    /** {@return a new builder requiring calls to {@code connectionId, stateJson, clientId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String connectionId;
        private String stateJson;
        private String clientId;

        /**
         * Required, non-null {@code connectionId}: Opaque connection identifier scoped to the originating SDK
         * connection.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /**
         * Required, non-null {@code stateJson}: Serialized AHP relay state, including its monotonic revision.
         */
        public Builder stateJson(String value) {
            this.stateJson = value;
            return this;
        }

        /**
         * Required, non-null {@code clientId}: Effective client identity, including any Mission Control assignment.
         */
        public Builder clientId(String value) {
            this.clientId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionStateResult build() {
            return new AhpConnectionStateResult(WireJson.required(connectionId, "connectionId"), WireJson.required(stateJson, "stateJson"), WireJson.required(clientId, "clientId"));
        }
    }
}

/**
 * Attaches a runtime session facade to an existing AHP session.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionsAttachSessionParams(
    /** Connection returned by ahp.connections.create, owned by this caller. */
    @JsonProperty("connectionId") String connectionId,
    /** Session URI advertised by that connection's host. */
    @JsonProperty("sessionUri") String sessionUri,
    /** Serialized session options. The runtime retains its existing auth owner. */
    @JsonProperty("optionsJson") String optionsJson,
    /** Controller working directory used only by local UI services. */
    @JsonProperty("processWorkingDirectory") String processWorkingDirectory,
    /** Controller feature service configuration, without live native handles. */
    @JsonProperty("featureFlagServiceJson") String featureFlagServiceJson
) {

    /**
     * {@return a new builder requiring calls to {@code connectionId, sessionUri, optionsJson, processWorkingDirectory,
     * featureFlagServiceJson}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String connectionId;
        private String sessionUri;
        private String optionsJson;
        private String processWorkingDirectory;
        private String featureFlagServiceJson;

        /**
         * Required, non-null {@code connectionId}: Connection returned by ahp.connections.create, owned by this caller.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /**
         * Required, non-null {@code sessionUri}: Session URI advertised by that connection's host.
         */
        public Builder sessionUri(String value) {
            this.sessionUri = value;
            return this;
        }

        /**
         * Required, non-null {@code optionsJson}: Serialized session options. The runtime retains its existing auth
         * owner.
         */
        public Builder optionsJson(String value) {
            this.optionsJson = value;
            return this;
        }

        /**
         * Required, non-null {@code processWorkingDirectory}: Controller working directory used only by local UI
         * services.
         */
        public Builder processWorkingDirectory(String value) {
            this.processWorkingDirectory = value;
            return this;
        }

        /**
         * Required, non-null {@code featureFlagServiceJson}: Controller feature service configuration, without live
         * native handles.
         */
        public Builder featureFlagServiceJson(String value) {
            this.featureFlagServiceJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsAttachSessionParams build() {
            return new AhpConnectionsAttachSessionParams(WireJson.required(connectionId, "connectionId"), WireJson.required(sessionUri, "sessionUri"), WireJson.required(optionsJson, "optionsJson"),
                    WireJson.required(processWorkingDirectory, "processWorkingDirectory"), WireJson.required(featureFlagServiceJson, "featureFlagServiceJson"));
        }
    }
}

/**
 * Authenticates pending protected resources with the connection's renewable credential source.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionsAuthenticateParams(
    /** Opaque connection identifier. */
    @JsonProperty("connectionId") String connectionId,
    /** Additional resources to authenticate. An omitted list is empty. */
    @JsonProperty("extraResources") List<String> extraResources
) {

    /** {@return a new builder requiring calls to {@code connectionId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String connectionId;
        private List<String> extraResources;

        /**
         * Required, non-null {@code connectionId}: Opaque connection identifier.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /**
         * Optional {@code extraResources}: Additional resources to authenticate. An omitted list is empty.
         */
        public Builder extraResources(List<String> value) {
            this.extraResources = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsAuthenticateParams build() {
            return new AhpConnectionsAuthenticateParams(WireJson.required(connectionId, "connectionId"), extraResources);
        }
    }
}

/**
 * Selects an outgoing connection owned by this SDK connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionsConnectParams(
    /** Opaque identifier returned by ahp.connections.create. */
    @JsonProperty("connectionId") String connectionId
) {

    /** {@return a new builder requiring calls to {@code connectionId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String connectionId;

        /**
         * Required, non-null {@code connectionId}: Opaque identifier returned by ahp.connections.create.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsConnectParams build() {
            return new AhpConnectionsConnectParams(WireJson.required(connectionId, "connectionId"));
        }
    }
}

/**
 * Creates an inert outgoing connection under the named owned session's account, else the caller's original auth owner or server auth context.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = AhpConnectionsCreateParams.$NullableDeserializer.class)
record AhpConnectionsCreateParams(
    /** The one transport this connection uses. */
    @JsonProperty("transport") Object transport,
    /** Optional stable client identity. Omission uses Mission Control's assigned identity or the engine default. */
    @JsonProperty("clientId") String clientId,
    /** Optional connection-owned diagnostic log created before authentication. */
    @JsonProperty("logId") String logId,
    /** A session this SDK connection owns. Its account supplies the GitHub credential. Omission selects the original owner or server auth context. */
    @JsonProperty("sessionId") String sessionId,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    AhpConnectionsCreateParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code transport}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private Object transport;
        private String clientId;
        private String logId;
        private String sessionId;

        /**
         * Required, non-null {@code transport}: The one transport this connection uses.
         */
        public Builder transport(Object value) {
            this.transport = value;
            return this;
        }

        /**
         * Optional {@code clientId}: Optional stable client identity. Omission uses Mission Control's assigned identity
         * or the engine default.
         */
        public Builder clientId(String value) {
            this.clientId = WireJson.trackNull(this.$explicitNulls, "clientId", value);
            return this;
        }

        /**
         * Optional {@code logId}: Optional connection-owned diagnostic log created before authentication.
         */
        public Builder logId(String value) {
            this.logId = WireJson.trackNull(this.$explicitNulls, "logId", value);
            return this;
        }

        /**
         * Optional {@code sessionId}: A session this SDK connection owns. Its account supplies the GitHub credential.
         * Omission selects the original owner or server auth context.
         */
        public Builder sessionId(String value) {
            this.sessionId = WireJson.trackNull(this.$explicitNulls, "sessionId", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsCreateParams build() {
            return new AhpConnectionsCreateParams(WireJson.required(transport, "transport"), clientId, logId, sessionId,
                    WireJson.explicitNulls($explicitNulls::contains, "clientId", "logId", "sessionId"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, clientId == null ? "clientId" : null, logId == null ? "logId" : null, sessionId == null ? "sessionId" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<AhpConnectionsCreateParams> {
        @Override
        public AhpConnectionsCreateParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, AhpConnectionsCreateParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "clientId", "logId", "sessionId");
            return new AhpConnectionsCreateParams(WireJson.readProperty(context, tree, "transport", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "clientId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "logId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "sessionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Creates a session at the remote source, not a local SDK attachment.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = AhpConnectionsCreateSessionParams.$NullableDeserializer.class)
record AhpConnectionsCreateSessionParams(
    /** Owned outgoing connection identifier. */
    @JsonProperty("connectionId") String connectionId,
    /** Optional initial turn text. */
    @JsonProperty("text") String text,
    /** Source-side creation options. */
    @JsonProperty("options") AhpConnectionSessionOptions options,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    AhpConnectionsCreateSessionParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code connectionId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String connectionId;
        private String text;
        private AhpConnectionSessionOptions options;

        /**
         * Required, non-null {@code connectionId}: Owned outgoing connection identifier.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /**
         * Optional {@code text}: Optional initial turn text.
         */
        public Builder text(String value) {
            this.text = WireJson.trackNull(this.$explicitNulls, "text", value);
            return this;
        }

        /**
         * Optional {@code options}: Source-side creation options.
         */
        public Builder options(AhpConnectionSessionOptions value) {
            this.options = WireJson.trackNull(this.$explicitNulls, "options", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsCreateSessionParams build() {
            return new AhpConnectionsCreateSessionParams(WireJson.required(connectionId, "connectionId"), text, options, WireJson.explicitNulls($explicitNulls::contains, "text", "options"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, text == null ? "text" : null, options == null ? "options" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<AhpConnectionsCreateSessionParams> {
        @Override
        public AhpConnectionsCreateSessionParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, AhpConnectionsCreateSessionParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "text", "options");
            return new AhpConnectionsCreateSessionParams(WireJson.readProperty(context, tree, "connectionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "text", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "options", new com.fasterxml.jackson.core.type.TypeReference<AhpConnectionSessionOptions>() {}), $explicitNulls);
        }
    }
}

/**
 * Releases this caller's runtime facade without disposing the host's session.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionsDetachSessionParams(
    /** Runtime session identity returned by ahp.connections.attachSession. */
    @JsonProperty("sessionId") String sessionId,
    /** Lease returned to this facade by attachSession. */
    @JsonProperty("attachmentId") String attachmentId
) {

    /** {@return a new builder requiring calls to {@code sessionId, attachmentId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String attachmentId;

        /**
         * Required, non-null {@code sessionId}: Runtime session identity returned by ahp.connections.attachSession.
         */
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code attachmentId}: Lease returned to this facade by attachSession.
         */
        public Builder attachmentId(String value) {
            this.attachmentId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsDetachSessionParams build() {
            return new AhpConnectionsDetachSessionParams(WireJson.required(sessionId, "sessionId"), WireJson.required(attachmentId, "attachmentId"));
        }
    }
}

/**
 * Selects an outgoing connection owned by this SDK connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionsDisposeParams(
    /** Opaque identifier returned by ahp.connections.create. */
    @JsonProperty("connectionId") String connectionId
) {

    /** {@return a new builder requiring calls to {@code connectionId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String connectionId;

        /**
         * Required, non-null {@code connectionId}: Opaque identifier returned by ahp.connections.create.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsDisposeParams build() {
            return new AhpConnectionsDisposeParams(WireJson.required(connectionId, "connectionId"));
        }
    }
}

/**
 * Disposes a remote source session for every attached client.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionsDisposeSessionParams(
    /** Owned outgoing connection identifier. */
    @JsonProperty("connectionId") String connectionId,
    /** Remote AHP session URI. */
    @JsonProperty("sessionUri") String sessionUri
) {

    /** {@return a new builder requiring calls to {@code connectionId, sessionUri}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String connectionId;
        private String sessionUri;

        /**
         * Required, non-null {@code connectionId}: Owned outgoing connection identifier.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /**
         * Required, non-null {@code sessionUri}: Remote AHP session URI.
         */
        public Builder sessionUri(String value) {
            this.sessionUri = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsDisposeSessionParams build() {
            return new AhpConnectionsDisposeSessionParams(WireJson.required(connectionId, "connectionId"), WireJson.required(sessionUri, "sessionUri"));
        }
    }
}

/**
 * Selects an outgoing connection owned by this SDK connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionsReadEventsParams(
    /** Opaque identifier returned by ahp.connections.create. */
    @JsonProperty("connectionId") String connectionId
) {

    /** {@return a new builder requiring calls to {@code connectionId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String connectionId;

        /**
         * Required, non-null {@code connectionId}: Opaque identifier returned by ahp.connections.create.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsReadEventsParams build() {
            return new AhpConnectionsReadEventsParams(WireJson.required(connectionId, "connectionId"));
        }
    }
}

/**
 * Selects an outgoing connection owned by this SDK connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionsReconnectParams(
    /** Opaque identifier returned by ahp.connections.create. */
    @JsonProperty("connectionId") String connectionId
) {

    /** {@return a new builder requiring calls to {@code connectionId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String connectionId;

        /**
         * Required, non-null {@code connectionId}: Opaque identifier returned by ahp.connections.create.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsReconnectParams build() {
            return new AhpConnectionsReconnectParams(WireJson.required(connectionId, "connectionId"));
        }
    }
}

/**
 * Selects an outgoing connection owned by this SDK connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionsRefreshParams(
    /** Opaque identifier returned by ahp.connections.create. */
    @JsonProperty("connectionId") String connectionId
) {

    /** {@return a new builder requiring calls to {@code connectionId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String connectionId;

        /**
         * Required, non-null {@code connectionId}: Opaque identifier returned by ahp.connections.create.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsRefreshParams build() {
            return new AhpConnectionsRefreshParams(WireJson.required(connectionId, "connectionId"));
        }
    }
}

/**
 * Selects a remote source session without opening a session subscription.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = AhpConnectionsSelectSessionParams.$NullableDeserializer.class)
record AhpConnectionsSelectSessionParams(
    /** Owned outgoing connection identifier. */
    @JsonProperty("connectionId") String connectionId,
    /** Optional session identifier. Omission selects the host's default session. */
    @JsonProperty("sessionId") String sessionId,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    AhpConnectionsSelectSessionParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code connectionId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String connectionId;
        private String sessionId;

        /**
         * Required, non-null {@code connectionId}: Owned outgoing connection identifier.
         */
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /**
         * Optional {@code sessionId}: Optional session identifier. Omission selects the host's default session.
         */
        public Builder sessionId(String value) {
            this.sessionId = WireJson.trackNull(this.$explicitNulls, "sessionId", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionsSelectSessionParams build() {
            return new AhpConnectionsSelectSessionParams(WireJson.required(connectionId, "connectionId"), sessionId, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, sessionId == null ? "sessionId" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<AhpConnectionsSelectSessionParams> {
        @Override
        public AhpConnectionsSelectSessionParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, AhpConnectionsSelectSessionParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "sessionId");
            return new AhpConnectionsSelectSessionParams(WireJson.readProperty(context, tree, "connectionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "sessionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A registered runtime session and its independent attachment lease.
Read session.remote.readProjection before using host state.
The first read waits for subscription readiness and reports initialization errors.
Release the lease if initialization fails.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpSessionAttachResult(
    /** Runtime identity, distinct from the host's AHP URI. */
    @JsonProperty("sessionId") String sessionId,
    /** Lease for independent facade teardown on this SDK connection. */
    @JsonProperty("attachmentId") String attachmentId,
    /** Host metadata used for the SDK attachment. */
    @JsonProperty("metadata") AhpSessionMetadata metadata
) {

    /** {@return a new builder requiring calls to {@code sessionId, attachmentId, metadata}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private String attachmentId;
        private AhpSessionMetadata metadata;

        /**
         * Required, non-null {@code sessionId}: Runtime identity, distinct from the host's AHP URI.
         */
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code attachmentId}: Lease for independent facade teardown on this SDK connection.
         */
        public Builder attachmentId(String value) {
            this.attachmentId = value;
            return this;
        }

        /**
         * Required, non-null {@code metadata}: Host metadata used for the SDK attachment.
         */
        public Builder metadata(AhpSessionMetadata value) {
            this.metadata = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpSessionAttachResult build() {
            return new AhpSessionAttachResult(WireJson.required(sessionId, "sessionId"), WireJson.required(attachmentId, "attachmentId"), WireJson.required(metadata, "metadata"));
        }
    }
}

/**
 * Host timestamps and title for the attached session.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = AhpSessionMetadata.$NullableDeserializer.class)
record AhpSessionMetadata(
    /** Runtime identity used by all standard session methods. */
    @JsonProperty("sessionId") String sessionId,
    /** Host creation time in ISO 8601 format. */
    @JsonProperty("startTime") String startTime,
    /** Host modification time in ISO 8601 format. */
    @JsonProperty("modifiedTime") String modifiedTime,
    /** Host session title. */
    @JsonProperty("summary") String summary,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    AhpSessionMetadata { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code sessionId, startTime, modifiedTime}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String sessionId;
        private String startTime;
        private String modifiedTime;
        private String summary;

        /**
         * Required, non-null {@code sessionId}: Runtime identity used by all standard session methods.
         */
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code startTime}: Host creation time in ISO 8601 format.
         */
        public Builder startTime(String value) {
            this.startTime = value;
            return this;
        }

        /**
         * Required, non-null {@code modifiedTime}: Host modification time in ISO 8601 format.
         */
        public Builder modifiedTime(String value) {
            this.modifiedTime = value;
            return this;
        }

        /**
         * Optional {@code summary}: Host session title.
         */
        public Builder summary(String value) {
            this.summary = WireJson.trackNull(this.$explicitNulls, "summary", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpSessionMetadata build() {
            return new AhpSessionMetadata(WireJson.required(sessionId, "sessionId"), WireJson.required(startTime, "startTime"), WireJson.required(modifiedTime, "modifiedTime"), summary,
                    $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, summary == null ? "summary" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<AhpSessionMetadata> {
        @Override
        public AhpSessionMetadata deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, AhpSessionMetadata.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "summary");
            return new AhpSessionMetadata(WireJson.readProperty(context, tree, "sessionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "startTime", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "modifiedTime", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "summary", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}
