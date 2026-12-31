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
 * API methods for the {@code plugins.sources} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerPluginsSourcesApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerPluginsSourcesApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Resolves persisted, explicit, and trusted live plugins with runtime-owned managed policy. Live records remain separate from persisted installations.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<PluginSourcesResolveResult> resolve(PluginsSourcesResolveParams params) {
        return caller.invoke("plugins.sources.resolve", params, PluginSourcesResolveResult.class);
    }

}

/**
 * Active plugins and the separate persisted inventory, without persisting live directory records.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PluginSourcesResolveResult(
    /** Active records, including trusted live marketplaces and explicit directories. */
    @JsonProperty("plugins") List<Object> plugins,
    /** Registered builtins with activation from this configuration root and managed policy. */
    @JsonProperty("builtinPlugins") List<Object> builtinPlugins,
    /** Persisted ambient records, including disabled or shadowed installations. */
    @JsonProperty("persistedPlugins") List<Object> persistedPlugins,
    /** Live directory records, including inactive records that still own their names. */
    @JsonProperty("livePlugins") List<Object> livePlugins,
    /** Whether this pass confirmed the live tier instead of using persisted fallback. */
    @JsonProperty("liveTierKnown") Boolean liveTierKnown,
    /** Scanner and live-marketplace warnings for this exact source pass. */
    @JsonProperty("warnings") List<String> warnings
) {

    /** {@return a new builder requiring calls to {@code plugins, persistedPlugins, warnings}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<Object> plugins;
        private List<Object> builtinPlugins;
        private List<Object> persistedPlugins;
        private List<Object> livePlugins;
        private Boolean liveTierKnown;
        private List<String> warnings;

        /**
         * Required, non-null {@code plugins}: Active records, including trusted live marketplaces and explicit
         * directories.
         */
        public Builder plugins(List<Object> value) {
            this.plugins = value;
            return this;
        }

        /**
         * Optional {@code builtinPlugins}: Registered builtins with activation from this configuration root and managed
         * policy.
         */
        public Builder builtinPlugins(List<Object> value) {
            this.builtinPlugins = value;
            return this;
        }

        /**
         * Required, non-null {@code persistedPlugins}: Persisted ambient records, including disabled or shadowed
         * installations.
         */
        public Builder persistedPlugins(List<Object> value) {
            this.persistedPlugins = value;
            return this;
        }

        /**
         * Optional {@code livePlugins}: Live directory records, including inactive records that still own their names.
         */
        public Builder livePlugins(List<Object> value) {
            this.livePlugins = value;
            return this;
        }

        /**
         * Optional {@code liveTierKnown}: Whether this pass confirmed the live tier instead of using persisted
         * fallback.
         */
        public Builder liveTierKnown(Boolean value) {
            this.liveTierKnown = value;
            return this;
        }

        /**
         * Required, non-null {@code warnings}: Scanner and live-marketplace warnings for this exact source pass.
         */
        public Builder warnings(List<String> value) {
            this.warnings = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PluginSourcesResolveResult build() {
            return new PluginSourcesResolveResult(WireJson.required(plugins, "plugins"), builtinPlugins, WireJson.required(persistedPlugins, "persistedPlugins"), livePlugins, liveTierKnown,
                    WireJson.required(warnings, "warnings"));
        }
    }
}

/**
 * Resolves active plugin sources with runtime-owned folder trust and managed policy.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PluginsSourcesResolveParams(
    /** Configuration root for user settings and persisted installations. */
    @JsonProperty("configDir") String configDir,
    /** Working directory for trusted repository overlays and live marketplaces. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Explicit plugin directories in host precedence order. */
    @JsonProperty("pluginDirectories") List<String> pluginDirectories
) {

    /** {@return a new builder requiring calls to {@code configDir, workingDirectory}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String configDir;
        private String workingDirectory;
        private List<String> pluginDirectories;

        /**
         * Required, non-null {@code configDir}: Configuration root for user settings and persisted installations.
         */
        public Builder configDir(String value) {
            this.configDir = value;
            return this;
        }

        /**
         * Required, non-null {@code workingDirectory}: Working directory for trusted repository overlays and live
         * marketplaces.
         */
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Optional {@code pluginDirectories}: Explicit plugin directories in host precedence order.
         */
        public Builder pluginDirectories(List<String> value) {
            this.pluginDirectories = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PluginsSourcesResolveParams build() {
            return new PluginsSourcesResolveParams(WireJson.required(configDir, "configDir"), WireJson.required(workingDirectory, "workingDirectory"), pluginDirectories);
        }
    }
}
