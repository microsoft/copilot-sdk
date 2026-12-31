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
 * API methods for the {@code providers} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerProvidersApi {

    private final RpcCaller caller;

    /** API methods for the {@code providers.config} sub-namespace. */
    public final ServerProvidersConfigApi config;

    /** @param caller the RPC transport function */
    ServerProvidersApi(RpcCaller caller) {
        this.caller = caller;
        this.config = new ServerProvidersConfigApi(caller);
    }

    /**
     * Resolves the host provider context and its diagnostics before creating a session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ProviderContextResolveResult> resolveContext(ProvidersResolveContextParams params) {
        return caller.invoke("providers.resolveContext", params, ProviderContextResolveResult.class);
    }

}

/**
 * Provider context and diagnostics for the host.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ProviderContextResolveResult(
    /** Opaque identifier of the configured provider context. */
    @JsonProperty("contextId") String contextId,
    /** Whether a provider context was configured. */
    @JsonProperty("configured") Boolean configured,
    /** Selected model identifier, when present. */
    @JsonProperty("modelId") String modelId,
    /** Nonfatal diagnostics. */
    @JsonProperty("warnings") List<String> warnings,
    /** Provider configuration errors. */
    @JsonProperty("errors") List<String> errors,
    /** Whether the provider is a GHES provider. */
    @JsonProperty("isGhes") Boolean isGhes,
    /** Whether GHES credentials were ignored because offline mode is disabled. */
    @JsonProperty("ghesCredentialsIgnoredOfflineOff") Boolean ghesCredentialsIgnoredOfflineOff
) {

    /**
     * {@return a new builder requiring calls to {@code configured, warnings, errors, isGhes,
     * ghesCredentialsIgnoredOfflineOff}}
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
        private String contextId;
        private Boolean configured;
        private String modelId;
        private List<String> warnings;
        private List<String> errors;
        private Boolean isGhes;
        private Boolean ghesCredentialsIgnoredOfflineOff;

        /**
         * Optional {@code contextId}: Opaque identifier of the configured provider context.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder contextId(String value) {
            this.contextId = value;
            return this;
        }

        /**
         * Required, non-null {@code configured}: Whether a provider context was configured.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder configured(Boolean value) {
            this.configured = value;
            return this;
        }

        /**
         * Optional {@code modelId}: Selected model identifier, when present.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder modelId(String value) {
            this.modelId = value;
            return this;
        }

        /**
         * Required, non-null {@code warnings}: Nonfatal diagnostics.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder warnings(List<String> value) {
            this.warnings = value;
            return this;
        }

        /**
         * Required, non-null {@code errors}: Provider configuration errors.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errors(List<String> value) {
            this.errors = value;
            return this;
        }

        /**
         * Required, non-null {@code isGhes}: Whether the provider is a GHES provider.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isGhes(Boolean value) {
            this.isGhes = value;
            return this;
        }

        /**
         * Required, non-null {@code ghesCredentialsIgnoredOfflineOff}: Whether GHES credentials were ignored because
         * offline mode is disabled.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder ghesCredentialsIgnoredOfflineOff(Boolean value) {
            this.ghesCredentialsIgnoredOfflineOff = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ProviderContextResolveResult build() {
            return new ProviderContextResolveResult(contextId, WireJson.required(configured, "configured"), modelId, WireJson.required(warnings, "warnings"), WireJson.required(errors, "errors"),
                    WireJson.required(isGhes, "isGhes"), WireJson.required(ghesCredentialsIgnoredOfflineOff, "ghesCredentialsIgnoredOfflineOff"));
        }
    }
}

/**
 * Inputs for resolving a host provider context.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ProvidersResolveContextParams(
    /** Path to the host's provider configuration file. Native wire requests can omit this path for environment-only resolution. */
    @JsonProperty("path") String path,
    /** Whether the host selected the path explicitly. */
    @JsonProperty("isExplicitSource") Boolean isExplicitSource,
    /** Model selected by the host, when present. */
    @JsonProperty("cliModel") String cliModel,
    /** Exact environment snapshot. Omit to read the process environment; an empty map disables ambient discovery. */
    @JsonProperty("environment") Map<String, String> environment
) {

    /** {@return a new builder requiring calls to {@code isExplicitSource}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String path;
        private Boolean isExplicitSource;
        private String cliModel;
        private Map<String, String> environment;

        /**
         * Optional {@code path}: Path to the host's provider configuration file. Native wire requests can omit this
         * path for environment-only resolution.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Required, non-null {@code isExplicitSource}: Whether the host selected the path explicitly.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder isExplicitSource(Boolean value) {
            this.isExplicitSource = value;
            return this;
        }

        /**
         * Optional {@code cliModel}: Model selected by the host, when present.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cliModel(String value) {
            this.cliModel = value;
            return this;
        }

        /**
         * Optional {@code environment}: Exact environment snapshot. Omit to read the process environment; an empty map
         * disables ambient discovery.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder environment(Map<String, String> value) {
            this.environment = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ProvidersResolveContextParams build() {
            return new ProvidersResolveContextParams(path, WireJson.required(isExplicitSource, "isExplicitSource"), cliModel, environment);
        }
    }
}
