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
 * API methods for the {@code mcp.externalClient} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionMcpExternalClientApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionMcpExternalClientApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Private trusted CLI transport for a caller-owned live MCP client. Exchanges serializable advertisements, correlated tool and protocol callbacks, progress, reverse requests, cancellation, and catalog notifications. The caller retains the client and transport.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpExternalClientResult> exchange(SessionMcpExternalClientExchangeParams params) {
        return caller.invoke("session.mcp.externalClient.exchange", RpcMapper.sessionParams(params, this.sessionId), McpExternalClientResult.class);
    }

}

/**
 * Operation-specific reply or a complete live-client callback frame.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpExternalClientResult(
    /** Operation-specific reply or callback frame. A null next value closes the channel.
Memory opens return bridgeId, completion returns registered, and next returns
{"kind":"memory","frameJson":"..."} for each complete client-to-server packet. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("value") Object value
) {

    /** {@return a new builder requiring calls to {@code value}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object value;
        private boolean $presence0;

        /**
         * Must call this setter for {@code value}, even if null: Operation-specific reply or callback frame. A null
         * next value closes the channel. Memory opens return bridgeId, completion returns registered, and next returns
         * {"kind":"memory","frameJson":"..."} for each complete client-to-server packet.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder value(Object value) {
            this.value = value;
            this.$presence0 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public McpExternalClientResult build() {
            return new McpExternalClientResult(WireJson.required(value, "value", $presence0));
        }
    }
}

/**
 * Object envelope for one trusted live-client transport operation.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionMcpExternalClientExchangeParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** The operation and its serializable arguments. */
    @JsonProperty("request") Object request
) {

    /** {@return a new builder requiring calls to {@code request}} */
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
        private Object request;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code request}: The operation and its serializable arguments.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder request(Object value) {
            this.request = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionMcpExternalClientExchangeParams build() {
            return new SessionMcpExternalClientExchangeParams(sessionId, WireJson.required(request, "request"));
        }
    }
}
