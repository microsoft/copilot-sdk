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
 * API methods for the {@code mcp.github} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerMcpGithubApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerMcpGithubApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Resolves a secret-free built-in GitHub MCP descriptor through this connection's original credential owner. Preserves invocation tool overrides, shell filters, Azure DevOps narrowing, and cached GitHub IQ selection within the existing two-second inspection budget. Does not start an MCP connection.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpGitHubResolveInvocationResult> resolveForInvocation(McpGithubResolveForInvocationParams params) {
        return caller.invoke("mcp.github.resolveForInvocation", params, McpGitHubResolveInvocationResult.class);
    }

}

/**
 * One invocation's GitHub MCP tool overrides.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpGitHubInvocationToolOptions(
    /** Expose all supported tools. */
    @JsonProperty("enableAllTools") Boolean enableAllTools,
    /** Additional toolsets. */
    @JsonProperty("additionalToolsets") List<String> additionalToolsets,
    /** Additional tools. */
    @JsonProperty("additionalTools") List<String> additionalTools,
    /** Select the insiders endpoint. */
    @JsonProperty("enableInsidersMode") Boolean enableInsidersMode,
    /** Override form deferral when the shared tool resolver supports it. */
    @JsonProperty("disableFormDeferral") Boolean disableFormDeferral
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
        private Boolean enableAllTools;
        private List<String> additionalToolsets;
        private List<String> additionalTools;
        private Boolean enableInsidersMode;
        private Boolean disableFormDeferral;

        /**
         * Optional {@code enableAllTools}: Expose all supported tools.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder enableAllTools(Boolean value) {
            this.enableAllTools = value;
            return this;
        }

        /**
         * Optional {@code additionalToolsets}: Additional toolsets.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder additionalToolsets(List<String> value) {
            this.additionalToolsets = value;
            return this;
        }

        /**
         * Optional {@code additionalTools}: Additional tools.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder additionalTools(List<String> value) {
            this.additionalTools = value;
            return this;
        }

        /**
         * Optional {@code enableInsidersMode}: Select the insiders endpoint.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder enableInsidersMode(Boolean value) {
            this.enableInsidersMode = value;
            return this;
        }

        /**
         * Optional {@code disableFormDeferral}: Override form deferral when the shared tool resolver supports it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder disableFormDeferral(Boolean value) {
            this.disableFormDeferral = value;
            return this;
        }

        /** {@return a new record} */
        public McpGitHubInvocationToolOptions build() {
            return new McpGitHubInvocationToolOptions(enableAllTools, additionalToolsets, additionalTools, enableInsidersMode, disableFormDeferral);
        }
    }
}

/**
 * A secret-free GitHub descriptor, an ordinary signed-out result, or a bounded degraded result.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = McpGitHubResolveInvocationResult.$NullableDeserializer.class)
record McpGitHubResolveInvocationResult(
    /** Built-in descriptor without authentication headers; absent when unavailable. */
    @JsonProperty("server") Object server,
    /** Whether the existing two-second resolution budget expired. */
    @JsonProperty("timedOut") Boolean timedOut,
    /** Resolution failure detail, distinct from an ordinary signed-out result. */
    @JsonProperty("warning") String warning,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    McpGitHubResolveInvocationResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code timedOut}} */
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
        private Object server;
        private Boolean timedOut;
        private String warning;

        /**
         * Optional {@code server}: Built-in descriptor without authentication headers; absent when unavailable.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder server(Object value) {
            this.server = WireJson.trackNull(this.$explicitNulls, "server", value);
            return this;
        }

        /**
         * Required, non-null {@code timedOut}: Whether the existing two-second resolution budget expired.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder timedOut(Boolean value) {
            this.timedOut = value;
            return this;
        }

        /**
         * Optional {@code warning}: Resolution failure detail, distinct from an ordinary signed-out result.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder warning(String value) {
            this.warning = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpGitHubResolveInvocationResult build() {
            return new McpGitHubResolveInvocationResult(server, WireJson.required(timedOut, "timedOut"), warning, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, server == null ? "server" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<McpGitHubResolveInvocationResult> {
        @Override
        public McpGitHubResolveInvocationResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, McpGitHubResolveInvocationResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "server");
            return new McpGitHubResolveInvocationResult(WireJson.readProperty(context, tree, "server", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "timedOut", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "warning", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Resolve the authentication-derived built-in without a session or MCP connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpGithubResolveForInvocationParams(
    /** Repository context for host detection and shell availability. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Effective user and trusted repository settings. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("userSettings") Object userSettings,
    /** Invocation tool overrides, above settings. */
    @JsonProperty("flags") McpGitHubInvocationToolOptions flags,
    /** Tool filters used by the session this invocation describes. */
    @JsonProperty("toolFilters") McpShouldExcludeGitHubToolsRequest toolFilters,
    /** Effective disabled servers, after enable overrides. */
    @JsonProperty("disabledServers") List<String> disabledServers,
    /** Client integration identifier for the secret-free descriptor. */
    @JsonProperty("integrationId") String integrationId,
    /** Existing launch populations; account identity comes only from the connection. */
    @JsonProperty("audience") McpInvocationAudience audience
) {

    /**
     * {@return a new builder requiring calls to {@code workingDirectory, userSettings, disabledServers, integrationId,
     * audience}}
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
        private String workingDirectory;
        private Object userSettings;
        private boolean $presence1;
        private McpGitHubInvocationToolOptions flags;
        private McpShouldExcludeGitHubToolsRequest toolFilters;
        private List<String> disabledServers;
        private String integrationId;
        private McpInvocationAudience audience;

        /**
         * Required, non-null {@code workingDirectory}: Repository context for host detection and shell availability.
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
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code flags}: Invocation tool overrides, above settings.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder flags(McpGitHubInvocationToolOptions value) {
            this.flags = value;
            return this;
        }

        /**
         * Optional {@code toolFilters}: Tool filters used by the session this invocation describes.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder toolFilters(McpShouldExcludeGitHubToolsRequest value) {
            this.toolFilters = value;
            return this;
        }

        /**
         * Required, non-null {@code disabledServers}: Effective disabled servers, after enable overrides.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder disabledServers(List<String> value) {
            this.disabledServers = value;
            return this;
        }

        /**
         * Required, non-null {@code integrationId}: Client integration identifier for the secret-free descriptor.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder integrationId(String value) {
            this.integrationId = value;
            return this;
        }

        /**
         * Required, non-null {@code audience}: Existing launch populations; account identity comes only from the
         * connection.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder audience(McpInvocationAudience value) {
            this.audience = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpGithubResolveForInvocationParams build() {
            return new McpGithubResolveForInvocationParams(WireJson.required(workingDirectory, "workingDirectory"), WireJson.required(userSettings, "userSettings", $presence1), flags, toolFilters,
                    WireJson.required(disabledServers, "disabledServers"), WireJson.required(integrationId, "integrationId"), WireJson.required(audience, "audience"));
        }
    }
}

/**
 * The session tool filters that decide whether the session still has a shell to run `gh` with.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = McpShouldExcludeGitHubToolsRequest.$NullableDeserializer.class)
record McpShouldExcludeGitHubToolsRequest(
    /** The session's tool allowlist, when it set one. Omitted means the session constrains nothing this way. */
    @JsonProperty("availableTools") List<String> availableTools,
    /** The session's tool denylist, when it set one. Omitted means the session constrains nothing this way. */
    @JsonProperty("excludedTools") List<String> excludedTools,
    /** How the allowlist and denylist combine when both are set. Omitted uses the default excluded precedence; supply the session's explicit Update selection when present. */
    @JsonProperty("toolFilterPrecedence") OptionsUpdateToolFilterPrecedence toolFilterPrecedence,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    McpShouldExcludeGitHubToolsRequest { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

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
        private List<String> availableTools;
        private List<String> excludedTools;
        private OptionsUpdateToolFilterPrecedence toolFilterPrecedence;

        /**
         * Optional {@code availableTools}: The session's tool allowlist, when it set one. Omitted means the session
         * constrains nothing this way.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder availableTools(List<String> value) {
            this.availableTools = value;
            return this;
        }

        /**
         * Optional {@code excludedTools}: The session's tool denylist, when it set one. Omitted means the session
         * constrains nothing this way.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder excludedTools(List<String> value) {
            this.excludedTools = value;
            return this;
        }

        /**
         * Optional {@code toolFilterPrecedence}: How the allowlist and denylist combine when both are set. Omitted uses
         * the default excluded precedence; supply the session's explicit Update selection when present.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder toolFilterPrecedence(OptionsUpdateToolFilterPrecedence value) {
            this.toolFilterPrecedence = WireJson.trackNull(this.$explicitNulls, "toolFilterPrecedence", value);
            return this;
        }

        /** {@return a new record} */
        public McpShouldExcludeGitHubToolsRequest build() {
            return new McpShouldExcludeGitHubToolsRequest(availableTools, excludedTools, toolFilterPrecedence, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, toolFilterPrecedence == null ? "toolFilterPrecedence" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<McpShouldExcludeGitHubToolsRequest> {
        @Override
        public McpShouldExcludeGitHubToolsRequest deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, McpShouldExcludeGitHubToolsRequest.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "toolFilterPrecedence");
            return new McpShouldExcludeGitHubToolsRequest(WireJson.readProperty(context, tree, "availableTools", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), WireJson.readProperty(context, tree, "excludedTools", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), WireJson.readProperty(context, tree, "toolFilterPrecedence", new com.fasterxml.jackson.core.type.TypeReference<OptionsUpdateToolFilterPrecedence>() {}), $explicitNulls);
        }
    }
}
