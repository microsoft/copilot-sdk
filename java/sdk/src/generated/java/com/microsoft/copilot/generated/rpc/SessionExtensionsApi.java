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
 * API methods for the {@code extensions} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionExtensionsApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionExtensionsApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Updates the original host's live extension management-tool gate. Returns false when no service is configured.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Boolean> setManagementToolsEnabled(SessionExtensionsSetManagementToolsEnabledParams params) {
        return caller.invoke("session.extensions.setManagementToolsEnabled", RpcMapper.sessionParams(params, this.sessionId), Boolean.class);
    }

    /**
     * Configures the original host's extension service with runtime-owned settings, policy, plugin discovery, and lifecycle fences. Only the original session host may supply launch resources.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SessionExtensionsInspectServiceResult> configureHost(SessionExtensionsConfigureHostParams params) {
        return caller.invoke("session.extensions.configureHost", RpcMapper.sessionParams(params, this.sessionId), SessionExtensionsInspectServiceResult.class);
    }

    /**
     * Inspects whether the selected session has an attached extension service and returns its current inventory without starting or replacing it.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SessionExtensionsInspectServiceResult> inspectService() {
        return caller.invoke("session.extensions.inspectService", java.util.Map.of("sessionId", this.sessionId), SessionExtensionsInspectServiceResult.class);
    }

    /**
     * Installs the canonical extension service for a local session through the host's registered extension launch provider. Preserves startup barriers, trust source restrictions, disabled overrides, launch gates, and unchanged activations. Available only to the original SDK-owned runtime controller or the trusted in-process CLI host. Network clients and extensions cannot configure the host service.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> configure(SessionExtensionsConfigureParams params) {
        return caller.invoke("session.extensions.configure", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Reads canonical extension opt-out and startup state for an existing local session. Only the original runtime controller or its trusted in-process session host may query this state. A failed or canceled resume preserves the preceding explicit opt-out.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ExtensionsHostState> getHostState() {
        return caller.invoke("session.extensions.getHostState", java.util.Map.of("sessionId", this.sessionId), ExtensionsHostState.class);
    }

    /**
     * Changes the live management gate on the canonical extension service without restarting its processes. Available only to the original SDK-owned runtime controller or the trusted in-process CLI host. A session without an installed service remains unchanged.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> setManagementTools(SessionExtensionsSetManagementToolsParams params) {
        return caller.invoke("session.extensions.setManagementTools", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Stops the canonical extension service and waits for its process and contribution cleanup. Available only to the original SDK-owned runtime controller or the trusted in-process CLI host. Does not close the session or its host.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> shutdown() {
        return caller.invoke("session.extensions.shutdown", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

    /**
     * Returns the runtime-derived extension policy for the session's actual project and managed-settings context. managedAllowedSources reports only the effective managed policy; it does not include user enablement, session source selection, plugin activation, discovered entries, or launch approval. A null managedAllowedSources value means policy is unresolved, while omission means the runtime does not support this report. enforcementVersion 1 means this runtime enforces strictPluginOnlyCustomization for executable extensions. Hosts executing independent extension targets must deny standalone targets unless standalone is allowed; plugin_only requires runtime-verified eligible plugin provenance, not a caller-supplied source label or transport bridge. pending is not confirmed absence. Older runtimes return method-not-found and must not be represented as enforcing this restriction. Re-read on managed-settings changes; a snapshot is not a launch authorization token.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionExtensionsGetPolicyResult> getPolicy() {
        return caller.invoke("session.extensions.getPolicy", java.util.Map.of("sessionId", this.sessionId), SessionExtensionsGetPolicyResult.class);
    }

    /**
     * Lists extensions discovered for the session and their current status.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionExtensionsListResult> list() {
        return caller.invoke("session.extensions.list", java.util.Map.of("sessionId", this.sessionId), SessionExtensionsListResult.class);
    }

    /**
     * Enables an extension for the session and persists the preference when the session has a settings store. Hosts synchronizing effective membership should use extensions.reconcile instead.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> enable(SessionExtensionsEnableParams params) {
        return caller.invoke("session.extensions.enable", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Disables an extension for the session and persists the preference when the session has a settings store. Hosts synchronizing effective membership should use extensions.reconcile instead.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> disable(SessionExtensionsDisableParams params) {
        return caller.invoke("session.extensions.disable", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Replaces the session-scoped list of disabled extension IDs without modifying persisted user settings or saved launch approvals. Composes restrictively (union) with persisted global disables and managed policy: global disables and managed denials always win. Stops newly disabled extensions and hides their tools, canvases, and commands, and re-admits newly re-enabled extensions without restarting unrelated running extensions. Callable only by the session owner.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionExtensionsSetDisabledResult> setDisabled(SessionExtensionsSetDisabledParams params) {
        return caller.invoke("session.extensions.setDisabled", RpcMapper.sessionParams(params, this.sessionId), SessionExtensionsSetDisabledResult.class);
    }

    /**
     * Reloads extension definitions and processes for the session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> reload() {
        return caller.invoke("session.extensions.reload", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

    /**
     * Host-only reconciliation of authoritative session-effective extension membership and enablement. Refreshes runtime-owned discovery and preferences without persisting settings, installing plugins, or restarting unchanged activations. Returns ExtensionList only after required starts and process/contribution cleanup settle. Success means every stop, cleanup, contribution refresh and revalidation completed; an enabled extension that fails to start does not fail reconciliation and is reported with status failed, so read statuses rather than assuming every enabled extension is running. Takes no caller inventory or overrides. Missing controllers, unready/incomplete discovery, unavailable workspaces, superseded inputs, and other lifecycle failures (including managed-policy launch denials and failed stops or cleanup) are errors, not empty membership. Independently proven revocations may be applied before an error; retry converges without restarting healthy activations. Error data contains lifecycleChangesApplied and code: extension_reconciliation_host_required, extension_reconciliation_unavailable, extension_reconciliation_not_ready, extension_reconciliation_discovery_failed, extension_reconciliation_workspace_unavailable, extension_reconciliation_superseded, or extension_reconciliation_lifecycle_failed. Mark host reconciliation state applied only on success. On older runtimes, method-not-found must not fall back to global discovery and persistent extension disables.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionExtensionsReconcileResult> reconcile() {
        return caller.invoke("session.extensions.reconcile", java.util.Map.of("sessionId", this.sessionId), SessionExtensionsReconcileResult.class);
    }

    /**
     * Push attachments into the next user-message turn from an extension. The host should surface them as composer pills and forward them via the next session.send call. Callable only by extension-owned connections.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> sendAttachmentsToMessage(SessionExtensionsSendAttachmentsToMessageParams params) {
        return caller.invoke("session.extensions.sendAttachmentsToMessage", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

}

/**
 * Extension preference, independent of workspace readiness.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum ExtensionHostMode {
    /** The {@code disabled} variant. */
    DISABLED("disabled"),
    /** The {@code load_only} variant. */
    LOAD_ONLY("load_only"),
    /** The {@code load_and_augment} variant. */
    LOAD_AND_AUGMENT("load_and_augment");

    private final String value;
    ExtensionHostMode(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static ExtensionHostMode fromValue(String value) {
        return WireJson.enumValue(values(), ExtensionHostMode::getValue, value, "ExtensionHostMode");
    }
}

/**
 * Retained outcome of the original host's extension reconciliation.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = ExtensionsHostReconciliation.$NullableDeserializer.class)
record ExtensionsHostReconciliation(
    /** Current host preference. */
    @JsonProperty("mode") ExtensionHostMode mode,
    /** Shared configuration revision within this runtime host. */
    @JsonProperty("configurationRevision") Long configurationRevision,
    /** Admission or completion remains pending. */
    @JsonProperty("pending") Boolean pending,
    /** Running count after completion or adoption. Absent before any outcome. */
    @JsonProperty("runningCount") Long runningCount,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    ExtensionsHostReconciliation { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code mode, configurationRevision, pending}} */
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
        private ExtensionHostMode mode;
        private Long configurationRevision;
        private Boolean pending;
        private Long runningCount;

        /**
         * Required, non-null {@code mode}: Current host preference.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder mode(ExtensionHostMode value) {
            this.mode = value;
            return this;
        }

        /**
         * Required, non-null {@code configurationRevision}: Shared configuration revision within this runtime host.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configurationRevision(Long value) {
            this.configurationRevision = value;
            return this;
        }

        /**
         * Required, non-null {@code pending}: Admission or completion remains pending.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder pending(Boolean value) {
            this.pending = value;
            return this;
        }

        /**
         * Optional {@code runningCount}: Running count after completion or adoption. Absent before any outcome.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder runningCount(Long value) {
            this.runningCount = WireJson.trackNull(this.$explicitNulls, "runningCount", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ExtensionsHostReconciliation build() {
            return new ExtensionsHostReconciliation(WireJson.required(mode, "mode"), WireJson.required(configurationRevision, "configurationRevision"), WireJson.required(pending, "pending"),
                    runningCount, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, runningCount == null ? "runningCount" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<ExtensionsHostReconciliation> {
        @Override
        public ExtensionsHostReconciliation deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, ExtensionsHostReconciliation.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "runningCount");
            return new ExtensionsHostReconciliation(WireJson.readProperty(context, tree, "mode", new com.fasterxml.jackson.core.type.TypeReference<ExtensionHostMode>() {}), WireJson.readProperty(context, tree, "configurationRevision", new com.fasterxml.jackson.core.type.TypeReference<Long>() {}), WireJson.readProperty(context, tree, "pending", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "runningCount", new com.fasterxml.jackson.core.type.TypeReference<Long>() {}), $explicitNulls);
        }
    }
}

/**
 * Canonical extension policy and readiness for an existing local session.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = ExtensionsHostState.$NullableDeserializer.class)
record ExtensionsHostState(
    /** Configuration directory from the canonical session settings, when set. */
    @JsonProperty("configDir") String configDir,
    /** An SDK create or resume explicitly disabled extensions for this session. */
    @JsonProperty("userOptedOut") Boolean userOptedOut,
    /** Extension configuration, session negotiation, or initial extension startup remains active. */
    @JsonProperty("initialStartupPending") Boolean initialStartupPending,
    /** Retained extension outcome when the original application supplies readiness. */
    @JsonProperty("reconciliation") ExtensionsHostReconciliation reconciliation,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    ExtensionsHostState { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code userOptedOut, initialStartupPending}} */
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
        private String configDir;
        private Boolean userOptedOut;
        private Boolean initialStartupPending;
        private ExtensionsHostReconciliation reconciliation;

        /**
         * Optional {@code configDir}: Configuration directory from the canonical session settings, when set.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configDir(String value) {
            this.configDir = WireJson.trackNull(this.$explicitNulls, "configDir", value);
            return this;
        }

        /**
         * Required, non-null {@code userOptedOut}: An SDK create or resume explicitly disabled extensions for this
         * session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder userOptedOut(Boolean value) {
            this.userOptedOut = value;
            return this;
        }

        /**
         * Required, non-null {@code initialStartupPending}: Extension configuration, session negotiation, or initial
         * extension startup remains active.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialStartupPending(Boolean value) {
            this.initialStartupPending = value;
            return this;
        }

        /**
         * Optional {@code reconciliation}: Retained extension outcome when the original application supplies readiness.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder reconciliation(ExtensionsHostReconciliation value) {
            this.reconciliation = WireJson.trackNull(this.$explicitNulls, "reconciliation", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ExtensionsHostState build() {
            return new ExtensionsHostState(configDir, WireJson.required(userOptedOut, "userOptedOut"), WireJson.required(initialStartupPending, "initialStartupPending"), reconciliation,
                    WireJson.explicitNulls($explicitNulls::contains, "configDir", "reconciliation"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, configDir == null ? "configDir" : null, reconciliation == null ? "reconciliation" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<ExtensionsHostState> {
        @Override
        public ExtensionsHostState deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, ExtensionsHostState.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "configDir", "reconciliation");
            return new ExtensionsHostState(WireJson.readProperty(context, tree, "configDir", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "userOptedOut", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "initialStartupPending", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "reconciliation", new com.fasterxml.jackson.core.type.TypeReference<ExtensionsHostReconciliation>() {}), $explicitNulls);
        }
    }
}

/**
 * Host launch resources and lifecycle options for the original session's extension service.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionExtensionsConfigureHostParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Existing extension host engine. The original session authority must own its session generation. */
    @JsonProperty("hostServerId") Long hostServerId,
    /** Path to the host's extension SDK. */
    @JsonProperty("sdkPath") String sdkPath,
    /** Directory that contains the host's CLI distribution. */
    @JsonProperty("cliDistDir") String cliDistDir,
    /** Executable that launches extension processes. */
    @JsonProperty("launcherProgram") String launcherProgram,
    /** Working directory captured by the host for this configuration. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Existing initial startup token, when configuration belongs to startup. */
    @JsonProperty("initialStartupToken") String initialStartupToken,
    /** Opaque token for the original host's eligibility check after native discovery. */
    @JsonProperty("hostValidationToken") String hostValidationToken,
    /** Explicit disabled IDs. When absent, the runtime reads the selected profile. */
    @JsonProperty("disabledIds") List<String> disabledIds,
    /** Explicit source filters. When absent, the runtime uses all allowed sources. */
    @JsonProperty("includeSources") List<String> includeSources,
    /** Host-mounted plugins outside the persisted installation records. */
    @JsonProperty("mountedPlugins") List<?> mountedPlugins,
    /** Whether this configuration permits extension processes to launch. */
    @JsonProperty("launchProcesses") Boolean launchProcesses,
    /** Whether compatible unchanged processes remain active. */
    @JsonProperty("retainProcessesIfUnchanged") Boolean retainProcessesIfUnchanged,
    /** Host gate for extension management tools. */
    @JsonProperty("managementToolsEnabled") Boolean managementToolsEnabled
) {

    /**
     * {@return a new builder requiring calls to {@code hostServerId, sdkPath, cliDistDir, launcherProgram,
     * workingDirectory, launchProcesses, retainProcessesIfUnchanged, managementToolsEnabled}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private Long hostServerId;
        private String sdkPath;
        private String cliDistDir;
        private String launcherProgram;
        private String workingDirectory;
        private String initialStartupToken;
        private String hostValidationToken;
        private List<String> disabledIds;
        private List<String> includeSources;
        private List<?> mountedPlugins;
        private Boolean launchProcesses;
        private Boolean retainProcessesIfUnchanged;
        private Boolean managementToolsEnabled;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code hostServerId}: Existing extension host engine. The original session authority must
         * own its session generation.
         */
        public Builder hostServerId(Long value) {
            this.hostServerId = value;
            return this;
        }

        /**
         * Required, non-null {@code sdkPath}: Path to the host's extension SDK.
         */
        public Builder sdkPath(String value) {
            this.sdkPath = value;
            return this;
        }

        /**
         * Required, non-null {@code cliDistDir}: Directory that contains the host's CLI distribution.
         */
        public Builder cliDistDir(String value) {
            this.cliDistDir = value;
            return this;
        }

        /**
         * Required, non-null {@code launcherProgram}: Executable that launches extension processes.
         */
        public Builder launcherProgram(String value) {
            this.launcherProgram = value;
            return this;
        }

        /**
         * Required, non-null {@code workingDirectory}: Working directory captured by the host for this configuration.
         */
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Optional {@code initialStartupToken}: Existing initial startup token, when configuration belongs to startup.
         */
        public Builder initialStartupToken(String value) {
            this.initialStartupToken = value;
            return this;
        }

        /**
         * Optional {@code hostValidationToken}: Opaque token for the original host's eligibility check after native
         * discovery.
         */
        public Builder hostValidationToken(String value) {
            this.hostValidationToken = value;
            return this;
        }

        /**
         * Optional {@code disabledIds}: Explicit disabled IDs. When absent, the runtime reads the selected profile.
         */
        public Builder disabledIds(List<String> value) {
            this.disabledIds = value;
            return this;
        }

        /**
         * Optional {@code includeSources}: Explicit source filters. When absent, the runtime uses all allowed sources.
         */
        public Builder includeSources(List<String> value) {
            this.includeSources = value;
            return this;
        }

        /**
         * Optional {@code mountedPlugins}: Host-mounted plugins outside the persisted installation records.
         */
        public Builder mountedPlugins(List<?> value) {
            this.mountedPlugins = value;
            return this;
        }

        /**
         * Required, non-null {@code launchProcesses}: Whether this configuration permits extension processes to launch.
         */
        public Builder launchProcesses(Boolean value) {
            this.launchProcesses = value;
            return this;
        }

        /**
         * Required, non-null {@code retainProcessesIfUnchanged}: Whether compatible unchanged processes remain active.
         */
        public Builder retainProcessesIfUnchanged(Boolean value) {
            this.retainProcessesIfUnchanged = value;
            return this;
        }

        /**
         * Required, non-null {@code managementToolsEnabled}: Host gate for extension management tools.
         */
        public Builder managementToolsEnabled(Boolean value) {
            this.managementToolsEnabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionExtensionsConfigureHostParams build() {
            return new SessionExtensionsConfigureHostParams(sessionId, WireJson.required(hostServerId, "hostServerId"), WireJson.required(sdkPath, "sdkPath"),
                    WireJson.required(cliDistDir, "cliDistDir"), WireJson.required(launcherProgram, "launcherProgram"), WireJson.required(workingDirectory, "workingDirectory"), initialStartupToken,
                    hostValidationToken, disabledIds, includeSources, mountedPlugins, WireJson.required(launchProcesses, "launchProcesses"),
                    WireJson.required(retainProcessesIfUnchanged, "retainProcessesIfUnchanged"), WireJson.required(managementToolsEnabled, "managementToolsEnabled"));
        }
    }
}

/**
 * Host-owned extension installation inputs. The runtime retains the service, process policy, and connection lifecycle.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = SessionExtensionsConfigureParams.$NullableDeserializer.class)
record SessionExtensionsConfigureParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Existing runtime startup barrier to settle with this installation. */
    @JsonProperty("initialStartupToken") String initialStartupToken,
    /** Configuration home used for extension discovery and logs. */
    @JsonProperty("homeDirectory") String homeDirectory,
    /** Project root used for extension discovery. */
    @JsonProperty("projectRoot") String projectRoot,
    /** Session state directory, when workspace storage is enabled. */
    @JsonProperty("sessionStatePath") String sessionStatePath,
    /** Working directory used for extension discovery and child processes. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** SDK module path supplied to extension children. */
    @JsonProperty("sdkPath") String sdkPath,
    /** Environment names excluded from inherited child environments. */
    @JsonProperty("blockedEnv") List<String> blockedEnv,
    /** Source-qualified extension identifiers disabled by the host. */
    @JsonProperty("disabledIds") List<String> disabledIds,
    /** Whether disabled identifiers follow the persisted settings on subsequent reloads. */
    @JsonProperty("disabledIdsFromSettings") Boolean disabledIdsFromSettings,
    /** Discovery sources allowed by workspace trust. Omit to permit every policy-eligible source. */
    @JsonProperty("includeSources") List<String> includeSources,
    /** Whether installation starts extension processes. */
    @JsonProperty("launchProcesses") Boolean launchProcesses,
    /** Whether unchanged activations survive this installation. */
    @JsonProperty("retainProcessesIfUnchanged") Boolean retainProcessesIfUnchanged,
    /** Whether extension management tools can change extension state. */
    @JsonProperty("managementToolsEnabled") Boolean managementToolsEnabled,
    /** Whether this host offers the extension management tools to the model. */
    @JsonProperty("exposeManagementTools") Boolean exposeManagementTools,
    /** Settings file used to persist extension preferences. */
    @JsonProperty("settingsPath") String settingsPath,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    SessionExtensionsConfigureParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /**
     * {@return a new builder requiring calls to {@code homeDirectory, projectRoot, workingDirectory, sdkPath,
     * blockedEnv, disabledIds, disabledIdsFromSettings, launchProcesses, retainProcessesIfUnchanged,
     * managementToolsEnabled}}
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
        private String sessionId;
        private String initialStartupToken;
        private String homeDirectory;
        private String projectRoot;
        private String sessionStatePath;
        private String workingDirectory;
        private String sdkPath;
        private List<String> blockedEnv;
        private List<String> disabledIds;
        private Boolean disabledIdsFromSettings;
        private List<String> includeSources;
        private Boolean launchProcesses;
        private Boolean retainProcessesIfUnchanged;
        private Boolean managementToolsEnabled;
        private Boolean exposeManagementTools;
        private String settingsPath;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code initialStartupToken}: Existing runtime startup barrier to settle with this installation.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder initialStartupToken(String value) {
            this.initialStartupToken = WireJson.trackNull(this.$explicitNulls, "initialStartupToken", value);
            return this;
        }

        /**
         * Required, non-null {@code homeDirectory}: Configuration home used for extension discovery and logs.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder homeDirectory(String value) {
            this.homeDirectory = value;
            return this;
        }

        /**
         * Required, non-null {@code projectRoot}: Project root used for extension discovery.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder projectRoot(String value) {
            this.projectRoot = value;
            return this;
        }

        /**
         * Optional {@code sessionStatePath}: Session state directory, when workspace storage is enabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionStatePath(String value) {
            this.sessionStatePath = WireJson.trackNull(this.$explicitNulls, "sessionStatePath", value);
            return this;
        }

        /**
         * Required, non-null {@code workingDirectory}: Working directory used for extension discovery and child
         * processes.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Required, non-null {@code sdkPath}: SDK module path supplied to extension children.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sdkPath(String value) {
            this.sdkPath = value;
            return this;
        }

        /**
         * Required, non-null {@code blockedEnv}: Environment names excluded from inherited child environments.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder blockedEnv(List<String> value) {
            this.blockedEnv = value;
            return this;
        }

        /**
         * Required, non-null {@code disabledIds}: Source-qualified extension identifiers disabled by the host.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder disabledIds(List<String> value) {
            this.disabledIds = value;
            return this;
        }

        /**
         * Required, non-null {@code disabledIdsFromSettings}: Whether disabled identifiers follow the persisted
         * settings on subsequent reloads.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder disabledIdsFromSettings(Boolean value) {
            this.disabledIdsFromSettings = value;
            return this;
        }

        /**
         * Optional {@code includeSources}: Discovery sources allowed by workspace trust. Omit to permit every
         * policy-eligible source.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder includeSources(List<String> value) {
            this.includeSources = WireJson.trackNull(this.$explicitNulls, "includeSources", value);
            return this;
        }

        /**
         * Required, non-null {@code launchProcesses}: Whether installation starts extension processes.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder launchProcesses(Boolean value) {
            this.launchProcesses = value;
            return this;
        }

        /**
         * Required, non-null {@code retainProcessesIfUnchanged}: Whether unchanged activations survive this
         * installation.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder retainProcessesIfUnchanged(Boolean value) {
            this.retainProcessesIfUnchanged = value;
            return this;
        }

        /**
         * Required, non-null {@code managementToolsEnabled}: Whether extension management tools can change extension
         * state.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder managementToolsEnabled(Boolean value) {
            this.managementToolsEnabled = value;
            return this;
        }

        /**
         * Optional {@code exposeManagementTools}: Whether this host offers the extension management tools to the model.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder exposeManagementTools(Boolean value) {
            this.exposeManagementTools = value;
            return this;
        }

        /**
         * Optional {@code settingsPath}: Settings file used to persist extension preferences.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder settingsPath(String value) {
            this.settingsPath = WireJson.trackNull(this.$explicitNulls, "settingsPath", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionExtensionsConfigureParams build() {
            return new SessionExtensionsConfigureParams(sessionId, initialStartupToken, WireJson.required(homeDirectory, "homeDirectory"), WireJson.required(projectRoot, "projectRoot"),
                    sessionStatePath, WireJson.required(workingDirectory, "workingDirectory"), WireJson.required(sdkPath, "sdkPath"), WireJson.required(blockedEnv, "blockedEnv"),
                    WireJson.required(disabledIds, "disabledIds"), WireJson.required(disabledIdsFromSettings, "disabledIdsFromSettings"), includeSources,
                    WireJson.required(launchProcesses, "launchProcesses"), WireJson.required(retainProcessesIfUnchanged, "retainProcessesIfUnchanged"),
                    WireJson.required(managementToolsEnabled, "managementToolsEnabled"), exposeManagementTools, settingsPath,
                    WireJson.explicitNulls($explicitNulls::contains, "initialStartupToken", "sessionStatePath", "includeSources", "settingsPath"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, initialStartupToken == null ? "initialStartupToken" : null, sessionStatePath == null ? "sessionStatePath" : null,
                includeSources == null ? "includeSources" : null, settingsPath == null ? "settingsPath" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<SessionExtensionsConfigureParams> {
        @Override
        public SessionExtensionsConfigureParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, SessionExtensionsConfigureParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "initialStartupToken", "sessionStatePath", "includeSources", "settingsPath");
            return new SessionExtensionsConfigureParams(WireJson.readProperty(context, tree, "sessionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "initialStartupToken", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "homeDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "projectRoot", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "sessionStatePath", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "workingDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "sdkPath", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "blockedEnv", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), WireJson.readProperty(context, tree, "disabledIds", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), WireJson.readProperty(context, tree, "disabledIdsFromSettings", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "includeSources", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), WireJson.readProperty(context, tree, "launchProcesses", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "retainProcessesIfUnchanged", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "managementToolsEnabled", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "exposeManagementTools", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "settingsPath", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Distinguishes an absent extension service from an installed service with an empty inventory.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionExtensionsInspectServiceResult(
    /** Whether the original session has an attached extension service. */
    @JsonProperty("configured") Boolean configured,
    /** Current discovered extensions and their status. */
    @JsonProperty("inventory") ExtensionList inventory
) {

    /** {@return a new builder requiring calls to {@code configured, inventory}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean configured;
        private ExtensionList inventory;

        /**
         * Required, non-null {@code configured}: Whether the original session has an attached extension service.
         */
        public Builder configured(Boolean value) {
            this.configured = value;
            return this;
        }

        /**
         * Required, non-null {@code inventory}: Current discovered extensions and their status.
         */
        public Builder inventory(ExtensionList value) {
            this.inventory = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionExtensionsInspectServiceResult build() {
            return new SessionExtensionsInspectServiceResult(WireJson.required(configured, "configured"), WireJson.required(inventory, "inventory"));
        }
    }
}

/**
 * Updates the original host's live management-tool gate without reinstalling its extension service.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionExtensionsSetManagementToolsEnabledParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Whether the host permits extension management tools. */
    @JsonProperty("enabled") Boolean enabled
) {

    /** {@return a new builder requiring calls to {@code enabled}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String sessionId;
        private Boolean enabled;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code enabled}: Whether the host permits extension management tools.
         */
        public Builder enabled(Boolean value) {
            this.enabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionExtensionsSetManagementToolsEnabledParams build() {
            return new SessionExtensionsSetManagementToolsEnabledParams(sessionId, WireJson.required(enabled, "enabled"));
        }
    }
}

/**
 * The live extension management gate for the current session service.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionExtensionsSetManagementToolsParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Whether extension management tools can change extension state. */
    @JsonProperty("enabled") Boolean enabled
) {

    /** {@return a new builder requiring calls to {@code enabled}} */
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
        private Boolean enabled;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code enabled}: Whether extension management tools can change extension state.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder enabled(Boolean value) {
            this.enabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionExtensionsSetManagementToolsParams build() {
            return new SessionExtensionsSetManagementToolsParams(sessionId, WireJson.required(enabled, "enabled"));
        }
    }
}
