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
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code eventLog} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionEventLogApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionEventLogApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Publishes an existing event type for an admitted controller. The runtime validates, timestamps, orders, projects, and stores the event.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SessionEventPublishResult> publish(SessionEventLogPublishParams params) {
        return caller.invoke("session.eventLog.publish", RpcMapper.sessionParams(params, this.sessionId), SessionEventPublishResult.class);
    }

    /**
     * Reads a batch of session events from a cursor, optionally waiting for new events. Supports tail-first reads via `direction: backward`.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionEventLogReadResult> read(SessionEventLogReadParams params) {
        return caller.invoke("session.eventLog.read", RpcMapper.sessionParams(params, this.sessionId), SessionEventLogReadResult.class);
    }

    /**
     * Returns a snapshot of the current tail cursor without consuming events.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionEventLogTailResult> tail() {
        return caller.invoke("session.eventLog.tail", java.util.Map.of("sessionId", this.sessionId), SessionEventLogTailResult.class);
    }

    /**
     * Attempts to release in-memory copies of persisted events without removing history or changing the model context. Subsequent history reads can return the same reduced payloads as a resumed session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> evict() {
        return caller.invoke("session.eventLog.evict", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

    /**
     * Registers consumer interest in an event type for runtime gating purposes.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionEventLogRegisterInterestResult> registerInterest(SessionEventLogRegisterInterestParams params) {
        return caller.invoke("session.eventLog.registerInterest", RpcMapper.sessionParams(params, this.sessionId), SessionEventLogRegisterInterestResult.class);
    }

    /**
     * Releases a consumer's previously-registered interest in an event type.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionEventLogReleaseInterestResult> releaseInterest(SessionEventLogReleaseInterestParams params) {
        return caller.invoke("session.eventLog.releaseInterest", RpcMapper.sessionParams(params, this.sessionId), SessionEventLogReleaseInterestResult.class);
    }

}

/**
 * Publishes a controller event through the runtime-owned session log.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = SessionEventLogPublishParams.$NullableDeserializer.class)
record SessionEventLogPublishParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Controller-assigned UUID returned to its synchronous UI caller. */
    @JsonProperty("eventId") String eventId,
    /** Existing session event type. */
    @JsonProperty("eventType") String eventType,
    /** Serialized event payload. */
    @JsonProperty("dataJson") String dataJson,
    /** Whether this event belongs only to the live event stream. */
    @JsonProperty("ephemeral") Boolean ephemeral,
    /** Optional agent attribution. */
    @JsonProperty("agentId") String agentId,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    SessionEventLogPublishParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code eventId, eventType, dataJson, ephemeral}} */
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
        private String eventId;
        private String eventType;
        private String dataJson;
        private Boolean ephemeral;
        private String agentId;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code eventId}: Controller-assigned UUID returned to its synchronous UI caller.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder eventId(String value) {
            this.eventId = value;
            return this;
        }

        /**
         * Required, non-null {@code eventType}: Existing session event type.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder eventType(String value) {
            this.eventType = value;
            return this;
        }

        /**
         * Required, non-null {@code dataJson}: Serialized event payload.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder dataJson(String value) {
            this.dataJson = value;
            return this;
        }

        /**
         * Required, non-null {@code ephemeral}: Whether this event belongs only to the live event stream.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ephemeral(Boolean value) {
            this.ephemeral = value;
            return this;
        }

        /**
         * Optional {@code agentId}: Optional agent attribution.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder agentId(String value) {
            this.agentId = WireJson.trackNull(this.$explicitNulls, "agentId", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionEventLogPublishParams build() {
            return new SessionEventLogPublishParams(sessionId, WireJson.required(eventId, "eventId"), WireJson.required(eventType, "eventType"), WireJson.required(dataJson, "dataJson"),
                    WireJson.required(ephemeral, "ephemeral"), agentId, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, agentId == null ? "agentId" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<SessionEventLogPublishParams> {
        @Override
        public SessionEventLogPublishParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, SessionEventLogPublishParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "agentId");
            return new SessionEventLogPublishParams(WireJson.readProperty(context, tree, "sessionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "eventId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "eventType", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "dataJson", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "ephemeral", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "agentId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Runtime acceptance of a controller event.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionEventPublishResult(
    /** The accepted event's identity. */
    @JsonProperty("eventId") String eventId
) {

    /** {@return a new builder requiring calls to {@code eventId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String eventId;

        /**
         * Required, non-null {@code eventId}: The accepted event's identity.
         */
        public Builder eventId(String value) {
            this.eventId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionEventPublishResult build() {
            return new SessionEventPublishResult(WireJson.required(eventId, "eventId"));
        }
    }
}
