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
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code plugins.builtin} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerPluginsBuiltinApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerPluginsBuiltinApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Replaces this server's trusted built-in plugin directories while no sessions are active.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> set(PluginsBuiltinSetParams params) {
        return caller.invoke("plugins.builtin.set", params, Void.class);
    }

    /**
     * Replaces this server's trusted built-in plugin directories while no sessions are active.
     * <p>
     * Accepts the extensible request, including inputs added after the params record.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> set(PluginsBuiltinSetRequest request) {
        return caller.invoke("plugins.builtin.set", Objects.requireNonNull(request, "request"), Void.class);
    }

    /**
     * Discovers bundled plugins through the installed distribution resolver and authoritative manifest scanner.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<PluginBuiltinDiscoverResult> discover(PluginsBuiltinDiscoverParams params) {
        return caller.invoke("plugins.builtin.discover", params, PluginBuiltinDiscoverResult.class);
    }

    /**
     * Resolves bundled Browser activation from managed-over-user whole-plugin policy through this connection's original credential owner. Preserves policy-helper and forced-refresh failures and the existing two-second inspection budget.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<PluginsBuiltinResolveActivationResult> resolveActivation(PluginsBuiltinResolveActivationParams params) {
        return caller.invoke("plugins.builtin.resolveActivation", params, PluginsBuiltinResolveActivationResult.class);
    }

}

/**
 * Bundled plugin records and diagnostics from the original manifest scanner.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PluginBuiltinDiscoverResult(
    /** Scanned bundled records in host precedence order. */
    @JsonProperty("plugins") List<Object> plugins,
    /** Manifest and filesystem diagnostics, including a missing required bundle. */
    @JsonProperty("warnings") List<String> warnings
) {

    /** {@return a new builder requiring calls to {@code plugins, warnings}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<Object> plugins;
        private List<String> warnings;

        /**
         * Required, non-null {@code plugins}: Scanned bundled records in host precedence order.
         */
        public Builder plugins(List<Object> value) {
            this.plugins = value;
            return this;
        }

        /**
         * Required, non-null {@code warnings}: Manifest and filesystem diagnostics, including a missing required
         * bundle.
         */
        public Builder warnings(List<String> value) {
            this.warnings = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PluginBuiltinDiscoverResult build() {
            return new PluginBuiltinDiscoverResult(WireJson.required(plugins, "plugins"), WireJson.required(warnings, "warnings"));
        }
    }
}

/**
 * Locates bundled plugin manifests relative to one installed host directory.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PluginsBuiltinDiscoverParams(
    /** Host module directory used to locate the installed distribution. */
    @JsonProperty("baseDirectory") String baseDirectory
) {

    /** {@return a new builder requiring calls to {@code baseDirectory}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String baseDirectory;

        /**
         * Required, non-null {@code baseDirectory}: Host module directory used to locate the installed distribution.
         */
        public Builder baseDirectory(String value) {
            this.baseDirectory = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PluginsBuiltinDiscoverParams build() {
            return new PluginsBuiltinDiscoverParams(WireJson.required(baseDirectory, "baseDirectory"));
        }
    }
}

/**
 * Resolve managed Browser activation through the connection's original credential owner.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PluginsBuiltinResolveActivationParams(
    /** Embedding client identity for the policy helper. */
    @JsonProperty("clientName") String clientName,
    /** Working directory for the policy helper. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Effective user and trusted repository settings. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("userSettings") Object userSettings,
    /** Existing launch populations for the policy-helper gate. */
    @JsonProperty("audience") McpInvocationAudience audience
) {

    /** {@return a new builder requiring calls to {@code clientName, workingDirectory, userSettings, audience}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String clientName;
        private String workingDirectory;
        private Object userSettings;
        private boolean $presence2;
        private McpInvocationAudience audience;

        /**
         * Required, non-null {@code clientName}: Embedding client identity for the policy helper.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder clientName(String value) {
            this.clientName = value;
            return this;
        }

        /**
         * Required, non-null {@code workingDirectory}: Working directory for the policy helper.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Must call this setter for {@code userSettings}, even if null: Effective user and trusted repository settings.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder userSettings(Object value) {
            this.userSettings = value;
            this.$presence2 = true;
            return this;
        }

        /**
         * Required, non-null {@code audience}: Existing launch populations for the policy-helper gate.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder audience(McpInvocationAudience value) {
            this.audience = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PluginsBuiltinResolveActivationParams build() {
            return new PluginsBuiltinResolveActivationParams(WireJson.required(clientName, "clientName"), WireJson.required(workingDirectory, "workingDirectory"),
                    WireJson.required(userSettings, "userSettings", $presence2), WireJson.required(audience, "audience"));
        }
    }
}

/**
 * Browser activation after the managed-over-user whole-plugin policy.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PluginsBuiltinResolveActivationResult(
    /** Whether the bundled Browser may contribute MCP servers. */
    @JsonProperty("browserEnabled") Boolean browserEnabled,
    /** Whether policy resolution exceeded the existing two-second budget. */
    @JsonProperty("timedOut") Boolean timedOut
) {

    /** {@return a new builder requiring calls to {@code browserEnabled, timedOut}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean browserEnabled;
        private Boolean timedOut;

        /**
         * Required, non-null {@code browserEnabled}: Whether the bundled Browser may contribute MCP servers.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder browserEnabled(Boolean value) {
            this.browserEnabled = value;
            return this;
        }

        /**
         * Required, non-null {@code timedOut}: Whether policy resolution exceeded the existing two-second budget.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder timedOut(Boolean value) {
            this.timedOut = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PluginsBuiltinResolveActivationResult build() {
            return new PluginsBuiltinResolveActivationResult(WireJson.required(browserEnabled, "browserEnabled"), WireJson.required(timedOut, "timedOut"));
        }
    }
}
