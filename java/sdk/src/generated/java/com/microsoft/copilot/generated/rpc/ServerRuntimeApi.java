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
 * API methods for the {@code runtime} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerRuntimeApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerRuntimeApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Gracefully shuts down an SDK-owned runtime. The response is sent only after cleanup completes; callers may then terminate the owned runtime process.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> shutdown() {
        return caller.invoke("runtime.shutdown", java.util.Map.of(), Void.class);
    }

    /**
     * Opens an authorization URL using the same browser policy as the runtime's OAuth flows, including BROWSER and COPILOT_DEBUG_BROWSER. Refuses extension callers.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> openBrowser(RuntimeOpenBrowserParams params) {
        return caller.invoke("runtime.openBrowser", params, Void.class);
    }

    /**
     * Opens an authorization URL with the platform browser or COPILOT_DEBUG_BROWSER. Requires a trusted in-process CLI host.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> openPlatformBrowser(RuntimeOpenPlatformBrowserParams params) {
        return caller.invoke("runtime.openPlatformBrowser", params, Void.class);
    }

}

/**
 * An authorization URL for the host browser.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RuntimeOpenBrowserParams(
    /** The URL to open. */
    @JsonProperty("url") String url
) {

    /** {@return a new builder requiring calls to {@code url}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String url;

        /**
         * Required, non-null {@code url}: The URL to open.
         */
        public Builder url(String value) {
            this.url = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RuntimeOpenBrowserParams build() {
            return new RuntimeOpenBrowserParams(WireJson.required(url, "url"));
        }
    }
}

/**
 * An authorization URL for the host browser.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RuntimeOpenPlatformBrowserParams(
    /** The URL to open. */
    @JsonProperty("url") String url
) {

    /** {@return a new builder requiring calls to {@code url}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String url;

        /**
         * Required, non-null {@code url}: The URL to open.
         */
        public Builder url(String value) {
            this.url = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RuntimeOpenPlatformBrowserParams build() {
            return new RuntimeOpenPlatformBrowserParams(WireJson.required(url, "url"));
        }
    }
}
