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
 * API methods for the {@code logging.runtime} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerLoggingRuntimeApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerLoggingRuntimeApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Starts forwarding the runtime's own tracing records to the trusted CLI host as log host events, for a host that has no runtime-written process log. The first call sets the level; later calls do nothing. Marked internal because it exists to carry the CLI's runtime log sink off the napi boundary.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> forward(LoggingRuntimeForwardParams params) {
        return caller.invoke("logging.runtime.forward", params, Void.class);
    }

}

/**
 * Forwards the runtime's own `tracing` records to the calling host.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record LoggingRuntimeForwardParams(
    /** The most verbose record level to forward when forwarding starts. */
    @JsonProperty("maxLevel") FileLogLevel maxLevel
) {

    /** {@return a new builder requiring calls to {@code maxLevel}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private FileLogLevel maxLevel;

        /**
         * Required, non-null {@code maxLevel}: The most verbose record level to forward when forwarding starts.
         */
        public Builder maxLevel(FileLogLevel value) {
            this.maxLevel = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public LoggingRuntimeForwardParams build() {
            return new LoggingRuntimeForwardParams(WireJson.required(maxLevel, "maxLevel"));
        }
    }
}
