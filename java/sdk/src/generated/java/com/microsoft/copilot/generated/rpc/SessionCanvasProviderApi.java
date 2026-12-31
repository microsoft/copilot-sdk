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
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code canvas.provider} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionCanvasProviderApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionCanvasProviderApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Registers an internal canvas provider connection and its contributions.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> register(SessionCanvasProviderRegisterParams params) {
        return caller.invoke("session.canvas.provider.register", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Unregisters an internal canvas provider connection.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> unregister(SessionCanvasProviderUnregisterParams params) {
        return caller.invoke("session.canvas.provider.unregister", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

}

/**
 * Internal canvas provider registration parameters.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionCanvasProviderRegisterParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Connection identifier for callback routing */
    @JsonProperty("connectionId") String connectionId,
    /** Provider metadata supplied by the host */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("info") Object info,
    /** Canvas contributions supplied by the provider */
    @JsonProperty("canvases") List<?> canvases
) {

    /** {@return a new builder requiring calls to {@code connectionId, info, canvases}} */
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
        private String connectionId;
        private Object info;
        private boolean $presence2;
        private List<?> canvases;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code connectionId}: Connection identifier for callback routing
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /**
         * Must call this setter for {@code info}, even if null: Provider metadata supplied by the host
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder info(Object value) {
            this.info = value;
            this.$presence2 = true;
            return this;
        }

        /**
         * Required, non-null {@code canvases}: Canvas contributions supplied by the provider
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder canvases(List<?> value) {
            this.canvases = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionCanvasProviderRegisterParams build() {
            return new SessionCanvasProviderRegisterParams(sessionId, WireJson.required(connectionId, "connectionId"), WireJson.required(info, "info", $presence2),
                    WireJson.required(canvases, "canvases"));
        }
    }
}

/**
 * Internal canvas provider unregistration parameters.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionCanvasProviderUnregisterParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Connection identifier to unregister */
    @JsonProperty("connectionId") String connectionId
) {

    /** {@return a new builder requiring calls to {@code connectionId}} */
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
        private String connectionId;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code connectionId}: Connection identifier to unregister
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder connectionId(String value) {
            this.connectionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionCanvasProviderUnregisterParams build() {
            return new SessionCanvasProviderUnregisterParams(sessionId, WireJson.required(connectionId, "connectionId"));
        }
    }
}
