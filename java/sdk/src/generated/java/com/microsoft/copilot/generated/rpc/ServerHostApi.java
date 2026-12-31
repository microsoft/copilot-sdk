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
 * API methods for the {@code host} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerHostApi {

    private final RpcCaller caller;

    /** API methods for the {@code host.transports} sub-namespace. */
    public final ServerHostTransportsApi transports;
    /** API methods for the {@code host.callbacks} sub-namespace. */
    public final ServerHostCallbacksApi callbacks;
    /** API methods for the {@code host.events} sub-namespace. */
    final ServerHostEventsApi events;

    /** @param caller the RPC transport function */
    ServerHostApi(RpcCaller caller) {
        this.caller = caller;
        this.transports = new ServerHostTransportsApi(caller);
        this.callbacks = new ServerHostCallbacksApi(caller);
        this.events = new ServerHostEventsApi(caller);
    }

    /**
     * Reads or atomically creates the stable compute UUID used by hosted environments in the selected canonical settings document. Preserves concurrent edits and refuses malformed files or identities.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostComputeIdentityResult> getOrCreateComputeId(HostGetOrCreateComputeIdParams params) {
        return caller.invoke("host.getOrCreateComputeId", params, HostComputeIdentityResult.class);
    }

    /**
     * Publishes an attached resident session for this listener's lifetime without copying it.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<HostPublishSessionResult> publishSession(HostPublishSessionParams params) {
        return caller.invoke("host.publishSession", params, HostPublishSessionResult.class);
    }

    /**
     * Runs an in-process SDK embedder's private credential lifecycle protocol. The runtime retains each transaction and its displaced registration. Callback admission uses the original connection in this same engine. This is host migration plumbing, not a public credential API.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostCredentialLifecycleResult> credentials(HostCredentialsParams params) {
        return caller.invoke("host.credentials", params, HostCredentialLifecycleResult.class);
    }

    /**
     * Withdraws a live or dormant application publication from an owned live host and revokes AHP attachments without deleting local session history, worktrees, or ongoing work. Returns false when already absent; rejects nonapplication publications.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<HostUnpublishSessionResult> unpublishSession(HostUnpublishSessionParams params) {
        return caller.invoke("host.unpublishSession", params, HostUnpublishSessionResult.class);
    }

    /**
     * Reads the complete advertised live and dormant session catalog of an existing host owned by this connection. Does not start hosting, subscribe to sessions, or guarantee resumability.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<HostListSessionsResult> listSessions(HostListSessionsParams params) {
        return caller.invoke("host.listSessions", params, HostListSessionsResult.class);
    }

    /**
     * Requests app-owned materialization over the owning SDK participant.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostSessionCreateResult> createSession(HostCreateSessionParams params) {
        return caller.invoke("host.createSession", params, HostSessionCreateResult.class);
    }

    /**
     * Releases app ownership retention after AHP detaches.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> releaseSession(HostReleaseSessionParams params) {
        return caller.invoke("host.releaseSession", params, Void.class);
    }

    /**
     * Starts a connection-owned AHP host with explicit localServer and/or githubEnvironment transports as a supervised SDK participant.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<HostStartResult> start(HostStartParams params) {
        return caller.invoke("host.start", params, HostStartResult.class);
    }

    /**
     * Stops a listener owned by this SDK connection and joins its cleanup without deleting sessions.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> dispose(HostDisposeParams params) {
        return caller.invoke("host.dispose", params, Void.class);
    }

    /**
     * Applies supplied session-default fields to this SDK-owned runtime host. Only its original native SDK owner can update defaults. Omitted fields and existing sessions stay unchanged. configDirectory is startup-only and is rejected here. Hosts can resolve policy through the runtime before configuring defaults and starting transports.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> configureSessionDefaults(HostConfigureSessionDefaultsParams params) {
        return caller.invoke("host.configureSessionDefaults", params, Void.class);
    }

    /**
     * Validates explicit GitHub-account MCP server approvals and retains the native grants on this canonical host. Only the original runtime controller may call this method, before sessions use the policy. Returns the remaining explicit MCP configuration without exporting approval handles.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostPrepareMcpGitHubAuthResult> prepareMcpGithubAuth(HostPrepareMcpGithubAuthParams params) {
        return caller.invoke("host.prepareMcpGithubAuth", params, HostPrepareMcpGitHubAuthResult.class);
    }

    /**
     * Supplies resolved application facts to a runtime started with applicationTelemetry enabled. Only the original SDK controller can configure this process pipeline. Configuration is accepted once, before telemetry initialization completes; credentials remain with the live runtime auth owner.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> configureTelemetry(HostConfigureTelemetryParams params) {
        return caller.invoke("host.configureTelemetry", params, Void.class);
    }

    /**
     * Publishes the original SDK controller's existing local foreground selection without requesting a UI switch. Null clears selection. Publication requests return an exact cleanup receipt; conditional clears preserve successor selections. Only the original runtime controller can publish, and the selected local session must belong to this host.
     *
     * @return a future that completes with the {@code HostForegroundSessionUpdate} value,
     *     or {@code null} when the result is absent. Callers must handle the
     *     {@code null} completion value.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostForegroundSessionUpdate> setForegroundSession(HostSetForegroundSessionParams params) {
        return caller.invoke("host.setForegroundSession", params, HostForegroundSessionUpdate.class);
    }

    /**
     * Retains an existing local session for the original SDK controller independently of foreground selection. The runtime binds the lease to its session generation and controller connection. Controller disconnection releases the lease.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostRetainSessionResult> retainSession(HostRetainSessionParams params) {
        return caller.invoke("host.retainSession", params, HostRetainSessionResult.class);
    }

    /**
     * Releases a retention lease only on its original SDK controller connection. Returns false for a foreign, unknown, or already released lease. Does not close the session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostReleaseSessionRetentionResult> releaseSessionRetention(HostReleaseSessionRetentionParams params) {
        return caller.invoke("host.releaseSessionRetention", params, HostReleaseSessionRetentionResult.class);
    }

    /**
     * Changes remote creation admission on a host owned by this SDK connection without disconnecting clients. Acknowledgement means subsequent admissions use the new policy; already-admitted creation may complete.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> setSessionCreationPolicy(HostSetSessionCreationPolicyParams params) {
        return caller.invoke("host.setSessionCreationPolicy", params, Void.class);
    }

    /**
     * Resolves current authenticated credentials and remote-control policy only for the runtime-owned Mission Control hosting participant.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostEnvironmentCredentials> getEnvironmentCredentials() {
        return caller.invoke("host.getEnvironmentCredentials", java.util.Map.of(), HostEnvironmentCredentials.class);
    }

    /**
     * Returns listener settings only to the supervised hosting participant over its SDK connection.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostConfiguration> getConfiguration() {
        return caller.invoke("host.getConfiguration", java.util.Map.of(), HostConfiguration.class);
    }

    /**
     * Resolves the host account credential without applying Mission Control transport policy, only for its supervised GitHub hosting participant.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostEnvironmentCredentials> getAuthenticationCredentials() {
        return caller.invoke("host.getAuthenticationCredentials", java.util.Map.of(), HostEnvironmentCredentials.class);
    }

    /**
     * Validates a decrypted admission credential through the owning application, only for its supervised custom-authentication participant.
     *
     * @return a future that completes with the {@code HostAuthenticationResult} value,
     *     or {@code null} when the result is absent. Callers must handle the
     *     {@code null} completion value.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HostAuthenticationResult> authenticate(HostAuthenticateParams params) {
        return caller.invoke("host.authenticate", params, HostAuthenticationResult.class);
    }

    /**
     * Cancels a supervised participant's pending admission validation.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> cancelAuthentication(HostCancelAuthenticationParams params) {
        return caller.invoke("host.cancelAuthentication", params, Void.class);
    }

    /**
     * Reports a supervised hosting participant's bound AHP endpoint after its SDK handshake.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> ready(HostReadyParams params) {
        return caller.invoke("host.ready", params, Void.class);
    }

}

/**
 * A decrypted credential presented by a supervised hosting participant.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostAuthenticateParams(
    /** Unique validation attempt, scoped to this host. */
    @JsonProperty("requestId") String requestId,
    /** Decrypted admission token, never an inference credential. */
    @JsonProperty("token") String token
) {

    /** {@return a new builder requiring calls to {@code requestId, token}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String requestId;
        private String token;

        /**
         * Required, non-null {@code requestId}: Unique validation attempt, scoped to this host.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requestId(String value) {
            this.requestId = value;
            return this;
        }

        /**
         * Required, non-null {@code token}: Decrypted admission token, never an inference credential.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder token(String value) {
            this.token = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostAuthenticateParams build() {
            return new HostAuthenticateParams(WireJson.required(requestId, "requestId"), WireJson.required(token, "token"));
        }
    }
}

/**
 * A validated credential with a required, future RFC3339 expiration.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostAuthenticationResult(
    /** Stable identity, required to match the configured owner exactly. */
    @JsonProperty("identity") String identity,
    /** Required future expiration in RFC3339 format. */
    @JsonProperty("expiresAt") String expiresAt
) {

    /** {@return a new builder requiring calls to {@code identity, expiresAt}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String identity;
        private String expiresAt;

        /**
         * Required, non-null {@code identity}: Stable identity, required to match the configured owner exactly.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder identity(String value) {
            this.identity = value;
            return this;
        }

        /**
         * Required, non-null {@code expiresAt}: Required future expiration in RFC3339 format.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder expiresAt(String value) {
            this.expiresAt = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostAuthenticationResult build() {
            return new HostAuthenticationResult(WireJson.required(identity, "identity"), WireJson.required(expiresAt, "expiresAt"));
        }
    }
}

/**
 * Cancels a pending validation on the supervised participant's connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostCancelAuthenticationParams(
    /** Validation attempt to cancel. */
    @JsonProperty("requestId") String requestId
) {

    /** {@return a new builder requiring calls to {@code requestId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String requestId;

        /**
         * Required, non-null {@code requestId}: Validation attempt to cancel.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requestId(String value) {
            this.requestId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostCancelAuthenticationParams build() {
            return new HostCancelAuthenticationParams(WireJson.required(requestId, "requestId"));
        }
    }
}

/**
 * Stable compute identity stored atomically in the canonical settings document.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostComputeIdentityResult(
    /** Existing or newly allocated UUID; malformed existing identities are never replaced. */
    @JsonProperty("computeId") String computeId
) {

    /** {@return a new builder requiring calls to {@code computeId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String computeId;

        /**
         * Required, non-null {@code computeId}: Existing or newly allocated UUID; malformed existing identities are
         * never replaced.
         */
        public Builder computeId(String value) {
            this.computeId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostComputeIdentityResult build() {
            return new HostComputeIdentityResult(WireJson.required(computeId, "computeId"));
        }
    }
}

/**
 * Normalized listener settings delivered only to the supervised hosting participant.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostConfiguration(
    /** Explicit host-wide admission policy. Always supplied by the runtime after validating host.start. */
    @JsonProperty("authentication") Object authentication,
    /** Normalized local listener settings, absent for relay-only hosts. */
    @JsonProperty("localServer") HostLocalServerConfiguration localServer,
    /** Requested GitHub Mission Control registration. */
    @JsonProperty("githubEnvironment") HostGitHubEnvironmentOptions gitHubEnvironment,
    /** Whether session materialization is delegated to the owning application. */
    @JsonProperty("sessionFactory") Boolean sessionFactory,
    /** Whether app-owned durable sessions are resumed by the owning application. */
    @JsonProperty("resumeFactory") Boolean resumeFactory,
    /** Initial remote creation policy, independent of application session factories. Defaults to denied when omitted. */
    @JsonProperty("allowCreatingNewSessions") Boolean allowCreatingNewSessions
) {

    /** {@return a new builder requiring calls to {@code sessionFactory, resumeFactory}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object authentication;
        private HostLocalServerConfiguration localServer;
        private HostGitHubEnvironmentOptions gitHubEnvironment;
        private Boolean sessionFactory;
        private Boolean resumeFactory;
        private Boolean allowCreatingNewSessions;

        /**
         * Optional {@code authentication}: Explicit host-wide admission policy. Always supplied by the runtime after
         * validating host.start.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authentication(Object value) {
            this.authentication = value;
            return this;
        }

        /**
         * Optional {@code localServer}: Normalized local listener settings, absent for relay-only hosts.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder localServer(HostLocalServerConfiguration value) {
            this.localServer = value;
            return this;
        }

        /**
         * Optional {@code githubEnvironment}: Requested GitHub Mission Control registration.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder gitHubEnvironment(HostGitHubEnvironmentOptions value) {
            this.gitHubEnvironment = value;
            return this;
        }

        /**
         * Required, non-null {@code sessionFactory}: Whether session materialization is delegated to the owning
         * application.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionFactory(Boolean value) {
            this.sessionFactory = value;
            return this;
        }

        /**
         * Required, non-null {@code resumeFactory}: Whether app-owned durable sessions are resumed by the owning
         * application.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder resumeFactory(Boolean value) {
            this.resumeFactory = value;
            return this;
        }

        /**
         * Optional {@code allowCreatingNewSessions}: Initial remote creation policy, independent of application session
         * factories. Defaults to denied when omitted.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder allowCreatingNewSessions(Boolean value) {
            this.allowCreatingNewSessions = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostConfiguration build() {
            return new HostConfiguration(authentication, localServer, gitHubEnvironment, WireJson.required(sessionFactory, "sessionFactory"), WireJson.required(resumeFactory, "resumeFactory"),
                    allowCreatingNewSessions);
        }
    }
}

/**
 * Session defaults for an SDK-owned in-process runtime. Omitted values retain runtime defaults.

Authentication remains with the live auth owner or the SDK's authentication configuration.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = HostConfigureSessionDefaultsParams.$NullableDeserializer.class)
record HostConfigureSessionDefaultsParams(
    /** State and configuration directory. Applied before authentication and settings initialization. */
    @JsonProperty("configDirectory") String configDirectory,
    /** Working directory for host defaults and relative launcher paths; does not change process cwd. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Consumer integration identity for sessions created by the host. */
    @JsonProperty("integrationId") String integrationId,
    /** Let the original application configure process telemetry after startup policy resolves.
The runtime queues telemetry until host.configureTelemetry supplies those facts. */
    @JsonProperty("applicationTelemetry") Boolean applicationTelemetry,
    /** Capabilities that the host provides to its sessions. */
    @JsonProperty("sessionCapabilities") List<String> sessionCapabilities,
    /** Use the runtime's CLI capability defaults unless sessionCapabilities is explicit. */
    @JsonProperty("useCliSessionCapabilities") Boolean useCliSessionCapabilities,
    /** Default extension SDK override. An explicit session path takes precedence, even when invalid. */
    @JsonProperty("extensionSdkPath") String extensionSdkPath,
    /** Bundled extension SDK path used when the selected session or host override is absent or invalid. */
    @JsonProperty("bundledExtensionSdkPath") String bundledExtensionSdkPath,
    /** Whether the host supports MCP App requests. */
    @JsonProperty("mcpAppsRequestEnabled") Boolean mcpAppsRequestEnabled,
    /** Whether sessions accept instructions from all configured MCP servers. */
    @JsonProperty("allowAllMcpServerInstructions") Boolean allowAllMcpServerInstructions,
    /** Require managed settings even when a session request does not opt in. */
    @JsonProperty("requireManagedSettings") Boolean requireManagedSettings,
    /** Hook default for SDK creation and cold resume. Raw sessions.open retains its existing defaults. */
    @JsonProperty("sessionLifecycleMode") SessionLifecycleMode sessionLifecycleMode,
    /** Persist local sessions that have no user-supplied name. */
    @JsonProperty("persistUnnamedSessions") Boolean persistUnnamedSessions,
    /** Claim existing local storage before reading a resumed session, including resident resumes. */
    @JsonProperty("claimSessionOnResume") Boolean claimSessionOnResume,
    /** Refuse cold resume when another live process owns the session. Claims before reading history. */
    @JsonProperty("rejectResumeOfSessionInUse") Boolean rejectResumeOfSessionInUse,
    /** Resolved host feature flags. Session construction retains caller-specific flags separately. */
    @JsonProperty("featureFlags") Object featureFlags,
    /** Resolved host experimental feature flags. */
    @JsonProperty("experimentalFeatureFlags") Object experimentalFeatureFlags,
    /** Resolved host non-experimental feature flags. */
    @JsonProperty("nonExperimentalFeatureFlags") Object nonExperimentalFeatureFlags,
    /** Host defaults for the session's live feature service, separate from resolved assignments. */
    @JsonProperty("featureFlagConfiguration") SessionFeatureFlagConfiguration featureFlagConfiguration,
    /** Explicit host preference for context-management tools. */
    @JsonProperty("contextManagementToolsConfigPreference") Boolean contextManagementToolsConfigPreference,
    /** Explicit host preference for subagent context-management tools. */
    @JsonProperty("contextManagementToolsSubagentsConfigPreference") Boolean contextManagementToolsSubagentsConfigPreference,
    /** Audience inputs used by the host's experiment assignment cache. */
    @JsonProperty("expAudience") RuntimeHostExpAudience expAudience,
    /** Explicit host override for the CONNECTORS flag. */
    @JsonProperty("connectorsHostOverride") Boolean connectorsHostOverride,
    /** Explicit host override for the managed MCP experiment. */
    @JsonProperty("managedMcpExpOverride") Object managedMcpExpOverride,
    /** Resolved host value of the MANAGED_MCP_SERVERS flag. */
    @JsonProperty("managedMcpHostOverride") Boolean managedMcpHostOverride,
    /** Host-owned connectors setting, when it replaces the stored user preference. */
    @JsonProperty("connectorsHostConfigPreference") Boolean connectorsHostConfigPreference,
    /** Host flag-resolution environment, separate from the live credential owner. */
    @JsonProperty("connectorFlagEnvironment") Map<String, String> connectorFlagEnvironment,
    /** Default model family for new sessions. */
    @JsonProperty("modelFamily") String modelFamily,
    /** Host-owned built-in plugin descriptors. */
    @JsonProperty("builtinPlugins") List<?> builtinPlugins,
    /** Additional host plugin descriptors. */
    @JsonProperty("additionalPlugins") List<?> additionalPlugins,
    /** Additional MCP server defaults. Explicit session entries take precedence. */
    @JsonProperty("additionalMcpServers") Map<String, Object> additionalMcpServers,
    /** Directory that contains host-provided built-in skills. */
    @JsonProperty("builtinSkillsDirectory") String builtinSkillsDirectory,
    /** Optional destination for session event logs. */
    @JsonProperty("eventsLogDirectory") String eventsLogDirectory,
    /** Include subagent events in the configured event logs. */
    @JsonProperty("eventsLogIncludesSubagents") Boolean eventsLogIncludesSubagents,
    /** When true, start one best-effort background PowerShell prompt resolution as this configuration is applied.
It has no effect off Windows or when a resolution is already reusable or in flight. False or omitted starts nothing. */
    @JsonProperty("powerShellPromptPrewarm") Boolean powerShellPromptPrewarm,
    /** When true, arm the managed MCP policy gate for interactive sessions as this configuration is applied.
Interactive sessions then wait for the managed policy before they start MCP servers. False or omitted changes nothing. */
    @JsonProperty("expectManagedMcpPolicy") Boolean expectManagedMcpPolicy,
    /** Additional secret environment variable names. The runtime strips them from shell, MCP,
extension and hook environments, and redacts their values. Applied before host startup. */
    @JsonProperty("additionalEnvVarNamesToFilterFromShellsAndMcp") List<String> additionalEnvVarNamesToFilterFromShellsAndMcp,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    HostConfigureSessionDefaultsParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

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
        private String configDirectory;
        private String workingDirectory;
        private String integrationId;
        private Boolean applicationTelemetry;
        private List<String> sessionCapabilities;
        private Boolean useCliSessionCapabilities;
        private String extensionSdkPath;
        private String bundledExtensionSdkPath;
        private Boolean mcpAppsRequestEnabled;
        private Boolean allowAllMcpServerInstructions;
        private Boolean requireManagedSettings;
        private SessionLifecycleMode sessionLifecycleMode;
        private Boolean persistUnnamedSessions;
        private Boolean claimSessionOnResume;
        private Boolean rejectResumeOfSessionInUse;
        private Object featureFlags;
        private Object experimentalFeatureFlags;
        private Object nonExperimentalFeatureFlags;
        private SessionFeatureFlagConfiguration featureFlagConfiguration;
        private Boolean contextManagementToolsConfigPreference;
        private Boolean contextManagementToolsSubagentsConfigPreference;
        private RuntimeHostExpAudience expAudience;
        private Boolean connectorsHostOverride;
        private Object managedMcpExpOverride;
        private Boolean managedMcpHostOverride;
        private Boolean connectorsHostConfigPreference;
        private Map<String, String> connectorFlagEnvironment;
        private String modelFamily;
        private List<?> builtinPlugins;
        private List<?> additionalPlugins;
        private Map<String, Object> additionalMcpServers;
        private String builtinSkillsDirectory;
        private String eventsLogDirectory;
        private Boolean eventsLogIncludesSubagents;
        private Boolean powerShellPromptPrewarm;
        private Boolean expectManagedMcpPolicy;
        private List<String> additionalEnvVarNamesToFilterFromShellsAndMcp;

        /**
         * Optional {@code configDirectory}: State and configuration directory. Applied before authentication and
         * settings initialization.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configDirectory(String value) {
            this.configDirectory = value;
            return this;
        }

        /**
         * Optional {@code workingDirectory}: Working directory for host defaults and relative launcher paths; does not
         * change process cwd.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Optional {@code integrationId}: Consumer integration identity for sessions created by the host.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Optional {@code applicationTelemetry}: Let the original application configure process telemetry after startup
         * policy resolves. The runtime queues telemetry until host.configureTelemetry supplies those facts.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder applicationTelemetry(Boolean value) {
            this.applicationTelemetry = value;
            return this;
        }

        /**
         * Optional {@code sessionCapabilities}: Capabilities that the host provides to its sessions.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionCapabilities(List<String> value) {
            this.sessionCapabilities = value;
            return this;
        }

        /**
         * Optional {@code useCliSessionCapabilities}: Use the runtime's CLI capability defaults unless
         * sessionCapabilities is explicit.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder useCliSessionCapabilities(Boolean value) {
            this.useCliSessionCapabilities = value;
            return this;
        }

        /**
         * Optional {@code extensionSdkPath}: Default extension SDK override. An explicit session path takes precedence,
         * even when invalid.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder extensionSdkPath(String value) {
            this.extensionSdkPath = value;
            return this;
        }

        /**
         * Optional {@code bundledExtensionSdkPath}: Bundled extension SDK path used when the selected session or host
         * override is absent or invalid.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder bundledExtensionSdkPath(String value) {
            this.bundledExtensionSdkPath = value;
            return this;
        }

        /**
         * Optional {@code mcpAppsRequestEnabled}: Whether the host supports MCP App requests.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder mcpAppsRequestEnabled(Boolean value) {
            this.mcpAppsRequestEnabled = value;
            return this;
        }

        /**
         * Optional {@code allowAllMcpServerInstructions}: Whether sessions accept instructions from all configured MCP
         * servers.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder allowAllMcpServerInstructions(Boolean value) {
            this.allowAllMcpServerInstructions = value;
            return this;
        }

        /**
         * Optional {@code requireManagedSettings}: Require managed settings even when a session request does not opt
         * in.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requireManagedSettings(Boolean value) {
            this.requireManagedSettings = value;
            return this;
        }

        /**
         * Optional {@code sessionLifecycleMode}: Hook default for SDK creation and cold resume. Raw sessions.open
         * retains its existing defaults.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionLifecycleMode(SessionLifecycleMode value) {
            this.sessionLifecycleMode = value;
            return this;
        }

        /**
         * Optional {@code persistUnnamedSessions}: Persist local sessions that have no user-supplied name.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder persistUnnamedSessions(Boolean value) {
            this.persistUnnamedSessions = value;
            return this;
        }

        /**
         * Optional {@code claimSessionOnResume}: Claim existing local storage before reading a resumed session,
         * including resident resumes.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder claimSessionOnResume(Boolean value) {
            this.claimSessionOnResume = value;
            return this;
        }

        /**
         * Optional {@code rejectResumeOfSessionInUse}: Refuse cold resume when another live process owns the session.
         * Claims before reading history.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder rejectResumeOfSessionInUse(Boolean value) {
            this.rejectResumeOfSessionInUse = value;
            return this;
        }

        /**
         * Optional {@code featureFlags}: Resolved host feature flags. Session construction retains caller-specific
         * flags separately.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder featureFlags(Object value) {
            this.featureFlags = WireJson.trackNull(this.$explicitNulls, "featureFlags", value);
            return this;
        }

        /**
         * Optional {@code experimentalFeatureFlags}: Resolved host experimental feature flags.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder experimentalFeatureFlags(Object value) {
            this.experimentalFeatureFlags = WireJson.trackNull(this.$explicitNulls, "experimentalFeatureFlags", value);
            return this;
        }

        /**
         * Optional {@code nonExperimentalFeatureFlags}: Resolved host non-experimental feature flags.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder nonExperimentalFeatureFlags(Object value) {
            this.nonExperimentalFeatureFlags = WireJson.trackNull(this.$explicitNulls, "nonExperimentalFeatureFlags", value);
            return this;
        }

        /**
         * Optional {@code featureFlagConfiguration}: Host defaults for the session's live feature service, separate
         * from resolved assignments.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder featureFlagConfiguration(SessionFeatureFlagConfiguration value) {
            this.featureFlagConfiguration = value;
            return this;
        }

        /**
         * Optional {@code contextManagementToolsConfigPreference}: Explicit host preference for context-management
         * tools.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder contextManagementToolsConfigPreference(Boolean value) {
            this.contextManagementToolsConfigPreference = value;
            return this;
        }

        /**
         * Optional {@code contextManagementToolsSubagentsConfigPreference}: Explicit host preference for subagent
         * context-management tools.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder contextManagementToolsSubagentsConfigPreference(Boolean value) {
            this.contextManagementToolsSubagentsConfigPreference = value;
            return this;
        }

        /**
         * Optional {@code expAudience}: Audience inputs used by the host's experiment assignment cache.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder expAudience(RuntimeHostExpAudience value) {
            this.expAudience = value;
            return this;
        }

        /**
         * Optional {@code connectorsHostOverride}: Explicit host override for the CONNECTORS flag.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder connectorsHostOverride(Boolean value) {
            this.connectorsHostOverride = value;
            return this;
        }

        /**
         * Optional {@code managedMcpExpOverride}: Explicit host override for the managed MCP experiment.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder managedMcpExpOverride(Object value) {
            this.managedMcpExpOverride = WireJson.trackNull(this.$explicitNulls, "managedMcpExpOverride", value);
            return this;
        }

        /**
         * Optional {@code managedMcpHostOverride}: Resolved host value of the MANAGED_MCP_SERVERS flag.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder managedMcpHostOverride(Boolean value) {
            this.managedMcpHostOverride = value;
            return this;
        }

        /**
         * Optional {@code connectorsHostConfigPreference}: Host-owned connectors setting, when it replaces the stored
         * user preference.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder connectorsHostConfigPreference(Boolean value) {
            this.connectorsHostConfigPreference = value;
            return this;
        }

        /**
         * Optional {@code connectorFlagEnvironment}: Host flag-resolution environment, separate from the live
         * credential owner.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder connectorFlagEnvironment(Map<String, String> value) {
            this.connectorFlagEnvironment = value;
            return this;
        }

        /**
         * Optional {@code modelFamily}: Default model family for new sessions.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder modelFamily(String value) {
            this.modelFamily = value;
            return this;
        }

        /**
         * Optional {@code builtinPlugins}: Host-owned built-in plugin descriptors.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder builtinPlugins(List<?> value) {
            this.builtinPlugins = value;
            return this;
        }

        /**
         * Optional {@code additionalPlugins}: Additional host plugin descriptors.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder additionalPlugins(List<?> value) {
            this.additionalPlugins = value;
            return this;
        }

        /**
         * Optional {@code additionalMcpServers}: Additional MCP server defaults. Explicit session entries take
         * precedence.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder additionalMcpServers(Map<String, Object> value) {
            this.additionalMcpServers = value;
            return this;
        }

        /**
         * Optional {@code builtinSkillsDirectory}: Directory that contains host-provided built-in skills.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder builtinSkillsDirectory(String value) {
            this.builtinSkillsDirectory = value;
            return this;
        }

        /**
         * Optional {@code eventsLogDirectory}: Optional destination for session event logs.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder eventsLogDirectory(String value) {
            this.eventsLogDirectory = value;
            return this;
        }

        /**
         * Optional {@code eventsLogIncludesSubagents}: Include subagent events in the configured event logs.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder eventsLogIncludesSubagents(Boolean value) {
            this.eventsLogIncludesSubagents = value;
            return this;
        }

        /**
         * Optional {@code powerShellPromptPrewarm}: When true, start one best-effort background PowerShell prompt
         * resolution as this configuration is applied. It has no effect off Windows or when a resolution is already
         * reusable or in flight. False or omitted starts nothing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder powerShellPromptPrewarm(Boolean value) {
            this.powerShellPromptPrewarm = value;
            return this;
        }

        /**
         * Optional {@code expectManagedMcpPolicy}: When true, arm the managed MCP policy gate for interactive sessions
         * as this configuration is applied. Interactive sessions then wait for the managed policy before they start MCP
         * servers. False or omitted changes nothing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder expectManagedMcpPolicy(Boolean value) {
            this.expectManagedMcpPolicy = value;
            return this;
        }

        /**
         * Optional {@code additionalEnvVarNamesToFilterFromShellsAndMcp}: Additional secret environment variable names.
         * The runtime strips them from shell, MCP, extension and hook environments, and redacts their values. Applied
         * before host startup.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder additionalEnvVarNamesToFilterFromShellsAndMcp(List<String> value) {
            this.additionalEnvVarNamesToFilterFromShellsAndMcp = value;
            return this;
        }

        /** {@return a new record} */
        public HostConfigureSessionDefaultsParams build() {
            return new HostConfigureSessionDefaultsParams(configDirectory, workingDirectory, integrationId, applicationTelemetry, sessionCapabilities, useCliSessionCapabilities, extensionSdkPath,
                    bundledExtensionSdkPath, mcpAppsRequestEnabled, allowAllMcpServerInstructions, requireManagedSettings, sessionLifecycleMode, persistUnnamedSessions, claimSessionOnResume,
                    rejectResumeOfSessionInUse, featureFlags, experimentalFeatureFlags, nonExperimentalFeatureFlags, featureFlagConfiguration, contextManagementToolsConfigPreference,
                    contextManagementToolsSubagentsConfigPreference, expAudience, connectorsHostOverride, managedMcpExpOverride, managedMcpHostOverride, connectorsHostConfigPreference,
                    connectorFlagEnvironment, modelFamily, builtinPlugins, additionalPlugins, additionalMcpServers, builtinSkillsDirectory, eventsLogDirectory, eventsLogIncludesSubagents,
                    powerShellPromptPrewarm, expectManagedMcpPolicy, additionalEnvVarNamesToFilterFromShellsAndMcp,
                    WireJson.explicitNulls($explicitNulls::contains, "featureFlags", "experimentalFeatureFlags", "nonExperimentalFeatureFlags", "managedMcpExpOverride"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, featureFlags == null ? "featureFlags" : null, experimentalFeatureFlags == null ? "experimentalFeatureFlags" : null,
                nonExperimentalFeatureFlags == null ? "nonExperimentalFeatureFlags" : null, managedMcpExpOverride == null ? "managedMcpExpOverride" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<HostConfigureSessionDefaultsParams> {
        @Override
        public HostConfigureSessionDefaultsParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, HostConfigureSessionDefaultsParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "featureFlags", "experimentalFeatureFlags", "nonExperimentalFeatureFlags", "managedMcpExpOverride");
            return new HostConfigureSessionDefaultsParams(WireJson.readProperty(context, tree, "configDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "workingDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "integrationId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "applicationTelemetry", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "sessionCapabilities", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), WireJson.readProperty(context, tree, "useCliSessionCapabilities", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "extensionSdkPath", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "bundledExtensionSdkPath", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "mcpAppsRequestEnabled", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "allowAllMcpServerInstructions", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "requireManagedSettings", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "sessionLifecycleMode", new com.fasterxml.jackson.core.type.TypeReference<SessionLifecycleMode>() {}), WireJson.readProperty(context, tree, "persistUnnamedSessions", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "claimSessionOnResume", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "rejectResumeOfSessionInUse", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "featureFlags", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "experimentalFeatureFlags", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "nonExperimentalFeatureFlags", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "featureFlagConfiguration", new com.fasterxml.jackson.core.type.TypeReference<SessionFeatureFlagConfiguration>() {}), WireJson.readProperty(context, tree, "contextManagementToolsConfigPreference", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "contextManagementToolsSubagentsConfigPreference", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "expAudience", new com.fasterxml.jackson.core.type.TypeReference<RuntimeHostExpAudience>() {}), WireJson.readProperty(context, tree, "connectorsHostOverride", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "managedMcpExpOverride", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "managedMcpHostOverride", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "connectorsHostConfigPreference", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "connectorFlagEnvironment", new com.fasterxml.jackson.core.type.TypeReference<Map<String, String>>() {}), WireJson.readProperty(context, tree, "modelFamily", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "builtinPlugins", new com.fasterxml.jackson.core.type.TypeReference<List<?>>() {}), WireJson.readProperty(context, tree, "additionalPlugins", new com.fasterxml.jackson.core.type.TypeReference<List<?>>() {}), WireJson.readProperty(context, tree, "additionalMcpServers", new com.fasterxml.jackson.core.type.TypeReference<Map<String, Object>>() {}), WireJson.readProperty(context, tree, "builtinSkillsDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "eventsLogDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "eventsLogIncludesSubagents", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "powerShellPromptPrewarm", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "expectManagedMcpPolicy", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "additionalEnvVarNamesToFilterFromShellsAndMcp", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), $explicitNulls);
        }
    }
}

/**
 * Application facts for the runtime-owned process telemetry pipeline.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostConfigureTelemetryParams(
    /** Resolved application telemetry policy and attribution. */
    @JsonProperty("options") HostTelemetryOptions options,
    /** Runtime telemetry service configuration serialized by the host. */
    @JsonProperty("hostConfigJson") String hostConfigJson
) {

    /** {@return a new builder requiring calls to {@code options, hostConfigJson}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private HostTelemetryOptions options;
        private String hostConfigJson;

        /**
         * Required, non-null {@code options}: Resolved application telemetry policy and attribution.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder options(HostTelemetryOptions value) {
            this.options = value;
            return this;
        }

        /**
         * Required, non-null {@code hostConfigJson}: Runtime telemetry service configuration serialized by the host.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder hostConfigJson(String value) {
            this.hostConfigJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostConfigureTelemetryParams build() {
            return new HostConfigureTelemetryParams(WireJson.required(options, "options"), WireJson.required(hostConfigJson, "hostConfigJson"));
        }
    }
}

/**
 * One application-owned session handoff, requested by the supervised hosting participant.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostCreateSessionParams(
    /** Trusted admission identity supplied by the hosting participant. Required by the runtime before a handoff is admitted. */
    @JsonProperty("authentication") Object authentication,
    /** Unique identity for this participation, independent of the session lifetime. */
    @JsonProperty("handoffId") String handoffId,
    /** Resume an app-owned durable session instead of creating a new session. */
    @JsonProperty("resume") Boolean resume,
    /** For an explicit publication, borrow an existing owning-connection resident
instead of invoking the resume factory. Cold sessions still use the factory. */
    @JsonProperty("preferResident") Boolean preferResident,
    /** Host-selected SDK creation or resume settings, without executable callbacks or tools. */
    @JsonProperty("config") Map<String, Object> config
) {

    /** {@return a new builder requiring calls to {@code handoffId, config}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object authentication;
        private String handoffId;
        private Boolean resume;
        private Boolean preferResident;
        private Map<String, Object> config;

        /**
         * Optional {@code authentication}: Trusted admission identity supplied by the hosting participant. Required by
         * the runtime before a handoff is admitted.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authentication(Object value) {
            this.authentication = value;
            return this;
        }

        /**
         * Required, non-null {@code handoffId}: Unique identity for this participation, independent of the session
         * lifetime.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder handoffId(String value) {
            this.handoffId = value;
            return this;
        }

        /**
         * Optional {@code resume}: Resume an app-owned durable session instead of creating a new session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder resume(Boolean value) {
            this.resume = value;
            return this;
        }

        /**
         * Optional {@code preferResident}: For an explicit publication, borrow an existing owning-connection resident
         * instead of invoking the resume factory. Cold sessions still use the factory.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder preferResident(Boolean value) {
            this.preferResident = value;
            return this;
        }

        /**
         * Required, non-null {@code config}: Host-selected SDK creation or resume settings, without executable
         * callbacks or tools.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder config(Map<String, Object> value) {
            this.config = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostCreateSessionParams build() {
            return new HostCreateSessionParams(authentication, WireJson.required(handoffId, "handoffId"), resume, preferResident, WireJson.required(config, "config"));
        }
    }
}

/**
 * Private transition in an admitted host's credential lifecycle.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum HostCredentialLifecycleAction {
    /** The {@code begin} variant. */
    BEGIN("begin"),
    /** The {@code bind} variant. */
    BIND("bind"),
    /** The {@code adopt} variant. */
    ADOPT("adopt"),
    /** The {@code restore} variant. */
    RESTORE("restore"),
    /** The {@code discard} variant. */
    DISCARD("discard"),
    /** The {@code accept} variant. */
    ACCEPT("accept"),
    /** The {@code auth} variant. */
    AUTH("auth"),
    /** The {@code session} variant. */
    SESSION("session"),
    /** The {@code release} variant. */
    RELEASE("release"),
    /** The {@code restoreSession} variant. */
    RESTORESESSION("restoreSession");

    private final String value;
    HostCredentialLifecycleAction(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static HostCredentialLifecycleAction fromValue(String value) {
        return WireJson.enumValue(values(), HostCredentialLifecycleAction::getValue, value, "HostCredentialLifecycleAction");
    }
}

/**
 * Projection of the authoritative runtime credential transaction.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = HostCredentialLifecycleResult.$NullableDeserializer.class)
record HostCredentialLifecycleResult(
    /** Opaque runtime transaction capability. */
    @JsonProperty("transactionId") String transactionId,
    /** Current registration when one exists. */
    @JsonProperty("registrationId") String registrationId,
    /** Pinned identity resolved through the original credential owner. */
    @JsonProperty("authInfo") Object authInfo,
    /** Whether resume retains the session's existing registration. */
    @JsonProperty("reusingSessionRegistration") Boolean reusingSessionRegistration,
    /** Whether the runtime transaction bound its registration. */
    @JsonProperty("committed") Boolean committed,
    /** Whether rollback restored the displaced mapping. */
    @JsonProperty("restored") Boolean restored,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    HostCredentialLifecycleResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String transactionId;
        private String registrationId;
        private Object authInfo;
        private Boolean reusingSessionRegistration;
        private Boolean committed;
        private Boolean restored;

        /**
         * Optional {@code transactionId}: Opaque runtime transaction capability.
         */
        public Builder transactionId(String value) {
            this.transactionId = value;
            return this;
        }

        /**
         * Optional {@code registrationId}: Current registration when one exists.
         */
        public Builder registrationId(String value) {
            this.registrationId = WireJson.trackNull(this.$explicitNulls, "registrationId", value);
            return this;
        }

        /**
         * Optional {@code authInfo}: Pinned identity resolved through the original credential owner.
         */
        public Builder authInfo(Object value) {
            this.authInfo = WireJson.trackNull(this.$explicitNulls, "authInfo", value);
            return this;
        }

        /**
         * Optional {@code reusingSessionRegistration}: Whether resume retains the session's existing registration.
         */
        public Builder reusingSessionRegistration(Boolean value) {
            this.reusingSessionRegistration = value;
            return this;
        }

        /**
         * Optional {@code committed}: Whether the runtime transaction bound its registration.
         */
        public Builder committed(Boolean value) {
            this.committed = value;
            return this;
        }

        /**
         * Optional {@code restored}: Whether rollback restored the displaced mapping.
         */
        public Builder restored(Boolean value) {
            this.restored = value;
            return this;
        }

        /** {@return a new record} */
        public HostCredentialLifecycleResult build() {
            return new HostCredentialLifecycleResult(transactionId, registrationId, authInfo, reusingSessionRegistration, committed, restored,
                    WireJson.explicitNulls($explicitNulls::contains, "registrationId", "authInfo"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, registrationId == null ? "registrationId" : null, authInfo == null ? "authInfo" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<HostCredentialLifecycleResult> {
        @Override
        public HostCredentialLifecycleResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, HostCredentialLifecycleResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "registrationId", "authInfo");
            return new HostCredentialLifecycleResult(WireJson.readProperty(context, tree, "transactionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "registrationId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "authInfo", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "reusingSessionRegistration", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "committed", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "restored", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), $explicitNulls);
        }
    }
}

/**
 * Private host protocol for one runtime-owned credential transaction. Only an in-process SDK embedder connection can use this protocol.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostCredentialsParams(
    /** Credential lifecycle transition or host-owned credential observation. */
    @JsonProperty("action") HostCredentialLifecycleAction action,
    /** Opaque runtime transaction capability returned by begin. */
    @JsonProperty("transactionId") String transactionId,
    /** Original callback connection. The runtime verifies that it belongs to this host's engine. */
    @JsonProperty("connectionId") Long connectionId,
    /** Existing credential registration, never a bearer token. */
    @JsonProperty("registrationId") String registrationId,
    /** Session resolved by the original host lifecycle. */
    @JsonProperty("sessionId") String sessionId,
    /** Registration retained by a resident ambient-auth rollback. */
    @JsonProperty("previousRegistrationId") String previousRegistrationId,
    /** Whether begin resumes an existing session. */
    @JsonProperty("resume") Boolean resume,
    /** Whether the original connection owns a renewable SDK callback rather than a static token context. */
    @JsonProperty("callback") Boolean callback
) {

    /** {@return a new builder requiring calls to {@code action}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private HostCredentialLifecycleAction action;
        private String transactionId;
        private Long connectionId;
        private String registrationId;
        private String sessionId;
        private String previousRegistrationId;
        private Boolean resume;
        private Boolean callback;

        /**
         * Required, non-null {@code action}: Credential lifecycle transition or host-owned credential observation.
         */
        public Builder action(HostCredentialLifecycleAction value) {
            this.action = value;
            return this;
        }

        /**
         * Optional {@code transactionId}: Opaque runtime transaction capability returned by begin.
         */
        public Builder transactionId(String value) {
            this.transactionId = value;
            return this;
        }

        /**
         * Optional {@code connectionId}: Original callback connection. The runtime verifies that it belongs to this
         * host's engine.
         */
        public Builder connectionId(Long value) {
            this.connectionId = value;
            return this;
        }

        /**
         * Optional {@code registrationId}: Existing credential registration, never a bearer token.
         */
        public Builder registrationId(String value) {
            this.registrationId = value;
            return this;
        }

        /**
         * Optional {@code sessionId}: Session resolved by the original host lifecycle.
         */
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code previousRegistrationId}: Registration retained by a resident ambient-auth rollback.
         */
        public Builder previousRegistrationId(String value) {
            this.previousRegistrationId = value;
            return this;
        }

        /**
         * Optional {@code resume}: Whether begin resumes an existing session.
         */
        public Builder resume(Boolean value) {
            this.resume = value;
            return this;
        }

        /**
         * Optional {@code callback}: Whether the original connection owns a renewable SDK callback rather than a static
         * token context.
         */
        public Builder callback(Boolean value) {
            this.callback = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostCredentialsParams build() {
            return new HostCredentialsParams(WireJson.required(action, "action"), transactionId, connectionId, registrationId, sessionId, previousRegistrationId, resume, callback);
        }
    }
}

/**
 * Private credentials delivered only to a runtime-owned Mission Control hosting participant.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostEnvironmentCredentials(
    /** Current bearer token for the authenticated GitHub identity. */
    @JsonProperty("token") String token,
    /** Hostname of the authenticated GitHub service. */
    @JsonProperty("githubHost") String gitHubHost,
    /** GitHub API base URL for the authenticated service. */
    @JsonProperty("githubApiUrl") String gitHubApiUrl,
    /** Mission Control API origin for environment registration and management. */
    @JsonProperty("missionControlUrl") String missionControlUrl
) {

    /** {@return a new builder requiring calls to {@code token, gitHubHost, gitHubApiUrl, missionControlUrl}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String token;
        private String gitHubHost;
        private String gitHubApiUrl;
        private String missionControlUrl;

        /**
         * Required, non-null {@code token}: Current bearer token for the authenticated GitHub identity.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder token(String value) {
            this.token = value;
            return this;
        }

        /**
         * Required, non-null {@code githubHost}: Hostname of the authenticated GitHub service.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder gitHubHost(String value) {
            this.gitHubHost = value;
            return this;
        }

        /**
         * Required, non-null {@code githubApiUrl}: GitHub API base URL for the authenticated service.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder gitHubApiUrl(String value) {
            this.gitHubApiUrl = value;
            return this;
        }

        /**
         * Required, non-null {@code missionControlUrl}: Mission Control API origin for environment registration and
         * management.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder missionControlUrl(String value) {
            this.missionControlUrl = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostEnvironmentCredentials build() {
            return new HostEnvironmentCredentials(WireJson.required(token, "token"), WireJson.required(gitHubHost, "githubHost"), WireJson.required(gitHubApiUrl, "githubApiUrl"),
                    WireJson.required(missionControlUrl, "missionControlUrl"));
        }
    }
}

/**
 * Runtime identity of one foreground publication.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostForegroundSessionPublication(
    /** Session displayed by this view. */
    @JsonProperty("sessionId") String sessionId,
    /** Identity of this publication, including repeated selection of the same session. */
    @JsonProperty("selectionId") Long selectionId,
    /** Canonical session incarnation admitted by this publication. */
    @JsonProperty("sessionGeneration") Long sessionGeneration
) {

    /** {@return a new builder requiring calls to {@code sessionId, selectionId, sessionGeneration}} */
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
        private Long selectionId;
        private Long sessionGeneration;

        /**
         * Required, non-null {@code sessionId}: Session displayed by this view.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code selectionId}: Identity of this publication, including repeated selection of the
         * same session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder selectionId(Long value) {
            this.selectionId = value;
            return this;
        }

        /**
         * Required, non-null {@code sessionGeneration}: Canonical session incarnation admitted by this publication.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionGeneration(Long value) {
            this.sessionGeneration = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostForegroundSessionPublication build() {
            return new HostForegroundSessionPublication(WireJson.required(sessionId, "sessionId"), WireJson.required(selectionId, "selectionId"),
                    WireJson.required(sessionGeneration, "sessionGeneration"));
        }
    }
}

/**
 * Outcome of an explicit foreground publication or conditional clear.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostForegroundSessionUpdate(
    /** False when the expected publication or session incarnation has changed. */
    @JsonProperty("applied") Boolean applied,
    /** New identity when returnPublication is enabled. */
    @JsonProperty("publication") HostForegroundSessionPublication publication
) {

    /** {@return a new builder requiring calls to {@code applied}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean applied;
        private HostForegroundSessionPublication publication;

        /**
         * Required, non-null {@code applied}: False when the expected publication or session incarnation has changed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder applied(Boolean value) {
            this.applied = value;
            return this;
        }

        /**
         * Optional {@code publication}: New identity when returnPublication is enabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder publication(HostForegroundSessionPublication value) {
            this.publication = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostForegroundSessionUpdate build() {
            return new HostForegroundSessionUpdate(WireJson.required(applied, "applied"), publication);
        }
    }
}

/**
 * Select the canonical settings document without normalizing its contents.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = HostGetOrCreateComputeIdParams.$NullableDeserializer.class)
record HostGetOrCreateComputeIdParams(
    /** Explicit Copilot configuration directory; omission uses the SDK server's configured home. */
    @JsonProperty("configDir") String configDir,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    HostGetOrCreateComputeIdParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String configDir;

        /**
         * Optional {@code configDir}: Explicit Copilot configuration directory; omission uses the SDK server's
         * configured home.
         */
        public Builder configDir(String value) {
            this.configDir = WireJson.trackNull(this.$explicitNulls, "configDir", value);
            return this;
        }

        /** {@return a new record} */
        public HostGetOrCreateComputeIdParams build() {
            return new HostGetOrCreateComputeIdParams(configDir, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, configDir == null ? "configDir" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<HostGetOrCreateComputeIdParams> {
        @Override
        public HostGetOrCreateComputeIdParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, HostGetOrCreateComputeIdParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "configDir");
            return new HostGetOrCreateComputeIdParams(WireJson.readProperty(context, tree, "configDir", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Normalized local WebSocket listener settings.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostLocalServerConfiguration(
    /** Hostname or IP address to bind. */
    @JsonProperty("hostname") String hostname,
    /** Port to bind, with zero requesting OS allocation. */
    @JsonProperty("port") Long port,
    /** Secret connection token, absent when authentication is disabled. */
    @JsonProperty("token") String token,
    /** Whether the listener requires token authentication. */
    @JsonProperty("requireConnectionToken") Boolean requireConnectionToken
) {

    /** {@return a new builder requiring calls to {@code hostname, port, requireConnectionToken}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String hostname;
        private Long port;
        private String token;
        private Boolean requireConnectionToken;

        /**
         * Required, non-null {@code hostname}: Hostname or IP address to bind.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder hostname(String value) {
            this.hostname = value;
            return this;
        }

        /**
         * Required, non-null {@code port}: Port to bind, with zero requesting OS allocation.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder port(Long value) {
            this.port = value;
            return this;
        }

        /**
         * Optional {@code token}: Secret connection token, absent when authentication is disabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder token(String value) {
            this.token = value;
            return this;
        }

        /**
         * Required, non-null {@code requireConnectionToken}: Whether the listener requires token authentication.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requireConnectionToken(Boolean value) {
            this.requireConnectionToken = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostLocalServerConfiguration build() {
            return new HostLocalServerConfiguration(WireJson.required(hostname, "hostname"), WireJson.required(port, "port"), token,
                    WireJson.required(requireConnectionToken, "requireConnectionToken"));
        }
    }
}

/**
 * Remaining MCP configuration after the canonical runtime records GitHub-account approvals.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostPrepareMcpGitHubAuthResult(
    /** Explicit MCP configuration after approved servers move into native grant storage. */
    @JsonProperty("additionalConfigJson") String additionalConfigJson
) {

    /** {@return a new builder requiring calls to {@code additionalConfigJson}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String additionalConfigJson;

        /**
         * Required, non-null {@code additionalConfigJson}: Explicit MCP configuration after approved servers move into
         * native grant storage.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder additionalConfigJson(String value) {
            this.additionalConfigJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostPrepareMcpGitHubAuthResult build() {
            return new HostPrepareMcpGitHubAuthResult(WireJson.required(additionalConfigJson, "additionalConfigJson"));
        }
    }
}

/**
 * Explicit GitHub-account approvals for MCP servers supplied by the runtime owner.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostPrepareMcpGithubAuthParams(
    /** Explicit server-name and approved-origin pairs from the application. */
    @JsonProperty("specifications") List<String> specifications,
    /** Unprepared explicit MCP server configuration, serialized as JSON. */
    @JsonProperty("additionalConfigJson") String additionalConfigJson
) {

    /** {@return a new builder requiring calls to {@code specifications, additionalConfigJson}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private List<String> specifications;
        private String additionalConfigJson;

        /**
         * Required, non-null {@code specifications}: Explicit server-name and approved-origin pairs from the
         * application.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder specifications(List<String> value) {
            this.specifications = value;
            return this;
        }

        /**
         * Required, non-null {@code additionalConfigJson}: Unprepared explicit MCP server configuration, serialized as
         * JSON.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder additionalConfigJson(String value) {
            this.additionalConfigJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostPrepareMcpGithubAuthParams build() {
            return new HostPrepareMcpGithubAuthParams(WireJson.required(specifications, "specifications"), WireJson.required(additionalConfigJson, "additionalConfigJson"));
        }
    }
}

/**
 * Readiness reported by the supervised hosting participant on its own SDK connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostReadyParams(
    /** Current backend public sealing keys, supplied only for opted-in direct-listener discovery. */
    @JsonProperty("encryptionKeys") List<HostSealingKey> encryptionKeys,
    /** Actual bound WebSocket URL. */
    @JsonProperty("address") String address,
    /** Configured secret token, absent when authentication is disabled. */
    @JsonProperty("token") String token,
    /** Registered environment ID, reported only once the relay transport is connected. */
    @JsonProperty("environmentId") String environmentId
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
        private List<HostSealingKey> encryptionKeys;
        private String address;
        private String token;
        private String environmentId;

        /**
         * Optional {@code encryptionKeys}: Current backend public sealing keys, supplied only for opted-in
         * direct-listener discovery.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder encryptionKeys(List<HostSealingKey> value) {
            this.encryptionKeys = value;
            return this;
        }

        /**
         * Optional {@code address}: Actual bound WebSocket URL.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder address(String value) {
            this.address = value;
            return this;
        }

        /**
         * Optional {@code token}: Configured secret token, absent when authentication is disabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder token(String value) {
            this.token = value;
            return this;
        }

        /**
         * Optional {@code environmentId}: Registered environment ID, reported only once the relay transport is
         * connected.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder environmentId(String value) {
            this.environmentId = value;
            return this;
        }

        /** {@return a new record} */
        public HostReadyParams build() {
            return new HostReadyParams(encryptionKeys, address, token, environmentId);
        }
    }
}

/**
 * Ends one participation, not the application's session lifetime.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostReleaseSessionParams(
    /** Identity of the participation to release without destroying the session. */
    @JsonProperty("handoffId") String handoffId
) {

    /** {@return a new builder requiring calls to {@code handoffId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String handoffId;

        /**
         * Required, non-null {@code handoffId}: Identity of the participation to release without destroying the
         * session.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder handoffId(String value) {
            this.handoffId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostReleaseSessionParams build() {
            return new HostReleaseSessionParams(WireJson.required(handoffId, "handoffId"));
        }
    }
}

/**
 * Release a session retention lease from its original controller connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostReleaseSessionRetentionParams(
    /** Session associated with the lease. */
    @JsonProperty("sessionId") String sessionId,
    /** Runtime lease identifier from host.retainSession. */
    @JsonProperty("retentionId") Long retentionId
) {

    /** {@return a new builder requiring calls to {@code sessionId, retentionId}} */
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
        private Long retentionId;

        /**
         * Required, non-null {@code sessionId}: Session associated with the lease.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code retentionId}: Runtime lease identifier from host.retainSession.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder retentionId(Long value) {
            this.retentionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostReleaseSessionRetentionParams build() {
            return new HostReleaseSessionRetentionParams(WireJson.required(sessionId, "sessionId"), WireJson.required(retentionId, "retentionId"));
        }
    }
}

/**
 * Whether the caller released its session retention lease.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostReleaseSessionRetentionResult(
    /** False for an unknown, foreign, or already released lease. */
    @JsonProperty("released") Boolean released
) {

    /** {@return a new builder requiring calls to {@code released}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean released;

        /**
         * Required, non-null {@code released}: False for an unknown, foreign, or already released lease.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder released(Boolean value) {
            this.released = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostReleaseSessionRetentionResult build() {
            return new HostReleaseSessionRetentionResult(WireJson.required(released, "released"));
        }
    }
}

/**
 * A session retained by the original runtime controller.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostRetainSessionParams(
    /** Existing local session to retain independently of foreground selection. */
    @JsonProperty("sessionId") String sessionId
) {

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
        private String sessionId;

        /**
         * Required, non-null {@code sessionId}: Existing local session to retain independently of foreground selection.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostRetainSessionParams build() {
            return new HostRetainSessionParams(WireJson.required(sessionId, "sessionId"));
        }
    }
}

/**
 * A connection-owned session retention lease.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostRetainSessionResult(
    /** Runtime lease identifier, released automatically when its connection closes. */
    @JsonProperty("retentionId") Long retentionId
) {

    /** {@return a new builder requiring calls to {@code retentionId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Long retentionId;

        /**
         * Required, non-null {@code retentionId}: Runtime lease identifier, released automatically when its connection
         * closes.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder retentionId(Long value) {
            this.retentionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostRetainSessionResult build() {
            return new HostRetainSessionResult(WireJson.required(retentionId, "retentionId"));
        }
    }
}

/**
 * The resident session the application has materialized on its own connection.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostSessionCreateResult(
    /** Runtime session UUID materialized on the application's SDK connection. */
    @JsonProperty("sessionId") String sessionId
) {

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
        private String sessionId;

        /**
         * Required, non-null {@code sessionId}: Runtime session UUID materialized on the application's SDK connection.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostSessionCreateResult build() {
            return new HostSessionCreateResult(WireJson.required(sessionId, "sessionId"));
        }
    }
}

/**
 * The foreground selection already made by the original runtime controller.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostSetForegroundSessionParams(
    /** Existing local session, or null to clear the foreground selection. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("sessionId") String sessionId,
    /** Return a new publication identity for conditional cleanup. Requires a non-null sessionId. Defaults to false. */
    @JsonProperty("returnPublication") Boolean returnPublication,
    /** Clear only this matching publication and session incarnation. Requires a null sessionId. */
    @JsonProperty("expectedPublication") HostForegroundSessionPublication expectedPublication
) {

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
        private String sessionId;
        private boolean $presence0;
        private Boolean returnPublication;
        private HostForegroundSessionPublication expectedPublication;

        /**
         * Must call this setter for {@code sessionId}, even if null: Existing local session, or null to clear the
         * foreground selection.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Optional {@code returnPublication}: Return a new publication identity for conditional cleanup. Requires a
         * non-null sessionId. Defaults to false.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder returnPublication(Boolean value) {
            this.returnPublication = value;
            return this;
        }

        /**
         * Optional {@code expectedPublication}: Clear only this matching publication and session incarnation. Requires
         * a null sessionId.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder expectedPublication(HostForegroundSessionPublication value) {
            this.expectedPublication = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public HostSetForegroundSessionParams build() {
            return new HostSetForegroundSessionParams(WireJson.required(sessionId, "sessionId", $presence0), returnPublication, expectedPublication);
        }
    }
}

/**
 * Resolved attribution and policy for an application-owned runtime.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HostTelemetryOptions(
    /** First-party client type: cli-interactive, cli-prompt, cli-acp, or cli-server. */
    @JsonProperty("clientType") String clientType,
    /** Whether this application runs in server mode. */
    @JsonProperty("serverMode") Boolean serverMode,
    /** Whether a custom model provider disables first-party uploads. */
    @JsonProperty("hasCustomProvider") Boolean hasCustomProvider,
    /** Whether this application has staff configuration. */
    @JsonProperty("configStaff") Boolean configStaff,
    /** Whether streamer mode disables sensitive diagnostics. */
    @JsonProperty("streamerMode") Boolean streamerMode
) {

    /**
     * {@return a new builder requiring calls to {@code clientType, serverMode, hasCustomProvider, configStaff,
     * streamerMode}}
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
        private String clientType;
        private Boolean serverMode;
        private Boolean hasCustomProvider;
        private Boolean configStaff;
        private Boolean streamerMode;

        /**
         * Required, non-null {@code clientType}: First-party client type: cli-interactive, cli-prompt, cli-acp, or
         * cli-server.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder clientType(String value) {
            this.clientType = value;
            return this;
        }

        /**
         * Required, non-null {@code serverMode}: Whether this application runs in server mode.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder serverMode(Boolean value) {
            this.serverMode = value;
            return this;
        }

        /**
         * Required, non-null {@code hasCustomProvider}: Whether a custom model provider disables first-party uploads.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder hasCustomProvider(Boolean value) {
            this.hasCustomProvider = value;
            return this;
        }

        /**
         * Required, non-null {@code configStaff}: Whether this application has staff configuration.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configStaff(Boolean value) {
            this.configStaff = value;
            return this;
        }

        /**
         * Required, non-null {@code streamerMode}: Whether streamer mode disables sensitive diagnostics.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder streamerMode(Boolean value) {
            this.streamerMode = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HostTelemetryOptions build() {
            return new HostTelemetryOptions(WireJson.required(clientType, "clientType"), WireJson.required(serverMode, "serverMode"), WireJson.required(hasCustomProvider, "hasCustomProvider"),
                    WireJson.required(configStaff, "configStaff"), WireJson.required(streamerMode, "streamerMode"));
        }
    }
}

/**
 * Host experiment audience inputs. These values do not contain credentials.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RuntimeHostExpAudience(
    /** Whether the host enables experimental features. */
    @JsonProperty("isExperimental") Boolean isExperimental,
    /** Whether the host enables streamer mode. */
    @JsonProperty("streamerMode") Boolean streamerMode,
    /** Time of the first launch, in milliseconds since the Unix epoch. */
    @JsonProperty("firstLaunchAtMillis") Double firstLaunchAtMillis
) {

    /** {@return a new builder requiring calls to {@code isExperimental, streamerMode}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean isExperimental;
        private Boolean streamerMode;
        private Double firstLaunchAtMillis;

        /**
         * Required, non-null {@code isExperimental}: Whether the host enables experimental features.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isExperimental(Boolean value) {
            this.isExperimental = value;
            return this;
        }

        /**
         * Required, non-null {@code streamerMode}: Whether the host enables streamer mode.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder streamerMode(Boolean value) {
            this.streamerMode = value;
            return this;
        }

        /**
         * Optional {@code firstLaunchAtMillis}: Time of the first launch, in milliseconds since the Unix epoch.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder firstLaunchAtMillis(Double value) {
            this.firstLaunchAtMillis = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RuntimeHostExpAudience build() {
            return new RuntimeHostExpAudience(WireJson.required(isExperimental, "isExperimental"), WireJson.required(streamerMode, "streamerMode"), firstLaunchAtMillis);
        }
    }
}
