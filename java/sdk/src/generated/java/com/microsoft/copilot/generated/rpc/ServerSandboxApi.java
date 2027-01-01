/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code sandbox} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerSandboxApi {

    private final RpcCaller caller;

    /** API methods for the {@code sandbox.proxyCa} sub-namespace. */
    public final ServerSandboxProxyCaApi proxyCa;
    /** API methods for the {@code sandbox.proxySecret} sub-namespace. */
    final ServerSandboxProxySecretApi proxySecret;
    /** API methods for the {@code sandbox.settings} sub-namespace. */
    final ServerSandboxSettingsApi settings;

    /** @param caller the RPC transport function */
    ServerSandboxApi(RpcCaller caller) {
        this.caller = caller;
        this.proxyCa = new ServerSandboxProxyCaApi(caller);
        this.proxySecret = new ServerSandboxProxySecretApi(caller);
        this.settings = new ServerSandboxSettingsApi(caller);
    }

    /**
     * Reports whether the host running this runtime can run the command sandbox, without starting a session or spawning a sandboxed command.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SandboxGetHostSupportResult> getHostSupport() {
        return caller.invoke("sandbox.getHostSupport", java.util.Map.of(), SandboxGetHostSupportResult.class);
    }

    /**
     * Lists every host dependency the command sandbox needs for both filesystem and network isolation, with whether each is met, and the fixed command that installs the missing ones. Each requirement is checked directly rather than through the sandbox backend's own probe, which stops at the first missing piece. Changes nothing on the host. Only Linux has installable dependencies.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SandboxCheckRequirementsResult> checkRequirements() {
        return caller.invoke("sandbox.checkRequirements", java.util.Map.of(), SandboxCheckRequirementsResult.class);
    }

    /**
     * Checks that the command sandbox works by running it: an explicit Bubblewrap launch, a sandbox that must enforce read/write, read-only and denied paths, and a request from inside the sandbox. Use it after installing the missing requirements to decide whether the repair worked and whether the runtime process must restart before sessions can use the sandbox. Can take tens of seconds on a slow network.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SandboxVerifyRequirementsResult> verifyRequirements() {
        return caller.invoke("sandbox.verifyRequirements", java.util.Map.of(), SandboxVerifyRequirementsResult.class);
    }

}
