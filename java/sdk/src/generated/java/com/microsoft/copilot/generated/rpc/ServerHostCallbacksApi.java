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
 * API methods for the {@code host.callbacks} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerHostCallbacksApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerHostCallbacksApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Registers narrow foreground and controller-local spawn callbacks on the original SDK-owned runtime connection. Other connections cannot register them. Replaces this owner's previous registration and cancels its pending callbacks. Omitted flags disable their callback; disabling both clears the registration. The runtime keeps canonical session ownership.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> register(HostCallbacksRegisterParams params) {
        return caller.invoke("host.callbacks.register", params, Void.class);
    }

    /**
     * Updates application callback capabilities only on the original SDK runtime controller. Omitted flags preserve their current values; false disables the selected callback. This registration does not change foreground or spawn callbacks. The runtime retains session and process ownership.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> registerApplication(HostCallbacksRegisterApplicationParams params) {
        return caller.invoke("host.callbacks.registerApplication", params, Void.class);
    }

}

/**
 * Application callbacks from the original SDK-owned runtime controller.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostCallbacksRegisterApplicationParams(
    /** Forward host-driven MCP OAuth store, progress, and authorization requests to this application. */
    @JsonProperty("mcpOauth") Boolean mcpOauth,
    /** Ask the application to release session-local resources during canonical shutdown. */
    @JsonProperty("sessionDisposal") Boolean sessionDisposal,
    /** Allow memory snapshot requests to the original application. */
    @JsonProperty("memorySnapshots") Boolean memorySnapshots,
    /** Ask the original application to finish its cleanup and final telemetry before runtime shutdown. */
    @JsonProperty("shutdown") Boolean shutdown,
    /** Notify the original application when extension negotiation or configuration settles. */
    @JsonProperty("extensionHostStateChanged") Boolean extensionHostStateChanged,
    /** Ask the original application for its CLI documentation help. */
    @JsonProperty("cliDocumentationHelp") Boolean cliDocumentationHelp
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
        private Boolean mcpOauth;
        private Boolean sessionDisposal;
        private Boolean memorySnapshots;
        private Boolean shutdown;
        private Boolean extensionHostStateChanged;
        private Boolean cliDocumentationHelp;

        /**
         * Optional {@code mcpOauth}: Forward host-driven MCP OAuth store, progress, and authorization requests to this
         * application.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder mcpOauth(Boolean value) {
            this.mcpOauth = value;
            return this;
        }

        /**
         * Optional {@code sessionDisposal}: Ask the application to release session-local resources during canonical
         * shutdown.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionDisposal(Boolean value) {
            this.sessionDisposal = value;
            return this;
        }

        /**
         * Optional {@code memorySnapshots}: Allow memory snapshot requests to the original application.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder memorySnapshots(Boolean value) {
            this.memorySnapshots = value;
            return this;
        }

        /**
         * Optional {@code shutdown}: Ask the original application to finish its cleanup and final telemetry before
         * runtime shutdown.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder shutdown(Boolean value) {
            this.shutdown = value;
            return this;
        }

        /**
         * Optional {@code extensionHostStateChanged}: Notify the original application when extension negotiation or
         * configuration settles.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder extensionHostStateChanged(Boolean value) {
            this.extensionHostStateChanged = value;
            return this;
        }

        /**
         * Optional {@code cliDocumentationHelp}: Ask the original application for its CLI documentation help.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliDocumentationHelp(Boolean value) {
            this.cliDocumentationHelp = value;
            return this;
        }

        /** {@return a new record} */
        public HostCallbacksRegisterApplicationParams build() {
            return new HostCallbacksRegisterApplicationParams(mcpOauth, sessionDisposal, memorySnapshots, shutdown, extensionHostStateChanged, cliDocumentationHelp);
        }
    }
}
