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
 * API methods for the {@code mcp.registry} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerMcpRegistryApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerMcpRegistryApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Allocates an ID for one cancellable MCP registry search. The ID exists before the search starts, so callers can cancel before it starts. The networking stack supplies the cancellation namespace. The runtime retains at most 1,024 unused IDs. At capacity, another allocation can reclaim an unused ID. Active searches retain their IDs until they finish.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpRegistryRequestIdResult> allocateRequestId() {
        return caller.invoke("mcp.registry.allocateRequestId", java.util.Map.of(), McpRegistryRequestIdResult.class);
    }

    /**
     * Searches the MCP registry the supplied credential may read, resolving the registry endpoint from policy first. Hosts usually send credential-free `AuthIdentity`; a `token` identity can be resolved only when it embeds a token, while `env` and `gh-cli` identities can use a token embedded in the request first. The runtime follows registry pages, keeps the newest entry per server name, cuts the list to `limit`, and sorts an empty-query result by GitHub stars. Each server object is carried opaquely.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpRegistrySearchResult> search(McpRegistrySearchParams params) {
        return caller.invoke("mcp.registry.search", params, McpRegistrySearchResult.class);
    }

    /**
     * Abandons the registry search that uses the given request ID. It acts only on IDs from `mcp.registry.allocateRequestId`, so it never cancels another component's request. Answers `canceled: true` when it stops a running search. Answers `canceled: false` for unknown or reclaimed IDs, completed or canceled searches, and unused reservations. It releases an unused reservation, so a later search with that ID is refused.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpRegistryCancelResult> cancel(McpRegistryCancelParams params) {
        return caller.invoke("mcp.registry.cancel", params, McpRegistryCancelResult.class);
    }

    /**
     * Resolves the enterprise MCP registry policy for a host that starts MCP servers outside a runtime session. The runtime resolves the account's credential, fetches the policy for the repository at `cwd`, and keeps each credential it resolves redacted from runtime output until the calling connection closes. The credential never crosses the boundary. A policy fetch failure resolves a policy that blocks every non-default server.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpRegistryResolvePolicyResult> resolvePolicy(McpRegistryResolvePolicyParams params) {
        return caller.invoke("mcp.registry.resolvePolicy", params, McpRegistryResolvePolicyResult.class);
    }

    /**
     * Removes the non-default MCP servers that a resolved registry policy blocks from a configuration. A registry policy asks each configured registry about each non-default server. Default servers always pass. The call keeps no state, so a host may filter several configurations with one policy.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpRegistryFilterConfigResult> filterConfig(McpRegistryFilterConfigParams params) {
        return caller.invoke("mcp.registry.filterConfig", params, McpRegistryFilterConfigResult.class);
    }

}

/**
 * Registry search to abandon.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistryCancelParams(
    /** Request ID from `mcp.registry.allocateRequestId` that the search uses. */
    @JsonProperty("requestId") Long requestId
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
        private Long requestId;

        /**
         * Required, non-null {@code requestId}: Request ID from `mcp.registry.allocateRequestId` that the search uses.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requestId(Long value) {
            this.requestId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpRegistryCancelParams build() {
            return new McpRegistryCancelParams(WireJson.required(requestId, "requestId"));
        }
    }
}

/**
 * Whether the cancel reached a live search.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistryCancelResult(
    /** True when the cancel stopped a running search. False for unknown or reclaimed IDs, completed or canceled searches, and unused reservations. The cancel releases an unused reservation. */
    @JsonProperty("canceled") Boolean canceled
) {

    /** {@return a new builder requiring calls to {@code canceled}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean canceled;

        /**
         * Required, non-null {@code canceled}: True when the cancel stopped a running search. False for unknown or
         * reclaimed IDs, completed or canceled searches, and unused reservations. The cancel releases an unused
         * reservation.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder canceled(Boolean value) {
            this.canceled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpRegistryCancelResult build() {
            return new McpRegistryCancelResult(WireJson.required(canceled, "canceled"));
        }
    }
}

/**
 * An MCP server configuration to filter through a resolved registry policy.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistryFilterConfigParams(
    /** The policy from `mcp.registry.resolvePolicy`. */
    @JsonProperty("policy") McpRegistryPolicy policy,
    /** The configuration to filter, with `mcpServers` keyed by server name. An in-process server carries `serverInstance` as a boolean marker. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("config") Object config
) {

    /** {@return a new builder requiring calls to {@code policy, config}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private McpRegistryPolicy policy;
        private Object config;
        private boolean $presence1;

        /**
         * Required, non-null {@code policy}: The policy from `mcp.registry.resolvePolicy`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder policy(McpRegistryPolicy value) {
            this.policy = value;
            return this;
        }

        /**
         * Must call this setter for {@code config}, even if null: The configuration to filter, with `mcpServers` keyed
         * by server name. An in-process server carries `serverInstance` as a boolean marker.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder config(Object value) {
            this.config = value;
            this.$presence1 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpRegistryFilterConfigParams build() {
            return new McpRegistryFilterConfigParams(WireJson.required(policy, "policy"), WireJson.required(config, "config", $presence1));
        }
    }
}

/**
 * The configuration with blocked servers removed, and the policy decision for each non-default server.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistryFilterConfigResult(
    /** The request configuration without the blocked servers. Other servers and fields are unchanged. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("config") Object config,
    /** Servers that the policy blocked. */
    @JsonProperty("filteredServers") List<McpFilteredServer> filteredServers,
    /** Non-default servers that the policy allowed. */
    @JsonProperty("allowedServers") List<McpAllowedServer> allowedServers,
    /** Log messages from the filter, in order. */
    @JsonProperty("logs") List<McpRegistryPolicyLog> logs
) {

    /** {@return a new builder requiring calls to {@code config, filteredServers, allowedServers, logs}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object config;
        private boolean $presence0;
        private List<McpFilteredServer> filteredServers;
        private List<McpAllowedServer> allowedServers;
        private List<McpRegistryPolicyLog> logs;

        /**
         * Must call this setter for {@code config}, even if null: The request configuration without the blocked
         * servers. Other servers and fields are unchanged.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder config(Object value) {
            this.config = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Required, non-null {@code filteredServers}: Servers that the policy blocked.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder filteredServers(List<McpFilteredServer> value) {
            this.filteredServers = value;
            return this;
        }

        /**
         * Required, non-null {@code allowedServers}: Non-default servers that the policy allowed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder allowedServers(List<McpAllowedServer> value) {
            this.allowedServers = value;
            return this;
        }

        /**
         * Required, non-null {@code logs}: Log messages from the filter, in order.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder logs(List<McpRegistryPolicyLog> value) {
            this.logs = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpRegistryFilterConfigResult build() {
            return new McpRegistryFilterConfigResult(WireJson.required(config, "config", $presence0), WireJson.required(filteredServers, "filteredServers"),
                    WireJson.required(allowedServers, "allowedServers"), WireJson.required(logs, "logs"));
        }
    }
}

/**
 * A resolved MCP registry policy. Send it back unchanged to `mcp.registry.filterConfig`.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistryPolicy(
    /** How the policy filters servers. */
    @JsonProperty("filterKind") McpRegistryPolicyFilterKind filterKind,
    /** The policy outcome for telemetry, such as `registry`, `no_org_plan`, or `policy_fetch_error`. */
    @JsonProperty("outcome") String outcome,
    /** Registries that decide which non-default servers are allowed. */
    @JsonProperty("registryUrls") List<String> registryUrls
) {

    /** {@return a new builder requiring calls to {@code filterKind, outcome, registryUrls}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private McpRegistryPolicyFilterKind filterKind;
        private String outcome;
        private List<String> registryUrls;

        /**
         * Required, non-null {@code filterKind}: How the policy filters servers.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder filterKind(McpRegistryPolicyFilterKind value) {
            this.filterKind = value;
            return this;
        }

        /**
         * Required, non-null {@code outcome}: The policy outcome for telemetry, such as `registry`, `no_org_plan`, or
         * `policy_fetch_error`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder outcome(String value) {
            this.outcome = value;
            return this;
        }

        /**
         * Required, non-null {@code registryUrls}: Registries that decide which non-default servers are allowed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder registryUrls(List<String> value) {
            this.registryUrls = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpRegistryPolicy build() {
            return new McpRegistryPolicy(WireJson.required(filterKind, "filterKind"), WireJson.required(outcome, "outcome"), WireJson.required(registryUrls, "registryUrls"));
        }
    }
}

/**
 * How a resolved MCP registry policy filters servers.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum McpRegistryPolicyFilterKind {
    /** The {@code noop} variant. */
    NOOP("noop"),
    /** The {@code block_all} variant. */
    BLOCK_ALL("block_all"),
    /** The {@code registry} variant. */
    REGISTRY("registry");

    private final String value;
    McpRegistryPolicyFilterKind(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static McpRegistryPolicyFilterKind fromValue(String value) {
        return WireJson.enumValue(values(), McpRegistryPolicyFilterKind::getValue, value, "McpRegistryPolicyFilterKind");
    }
}

/**
 * A log message the host writes to its own log.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistryPolicyLog(
    /** Message severity. */
    @JsonProperty("level") McpRegistryPolicyLogLevel level,
    /** Message text. */
    @JsonProperty("message") String message
) {

    /** {@return a new builder requiring calls to {@code level, message}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private McpRegistryPolicyLogLevel level;
        private String message;

        /**
         * Required, non-null {@code level}: Message severity.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder level(McpRegistryPolicyLogLevel value) {
            this.level = value;
            return this;
        }

        /**
         * Required, non-null {@code message}: Message text.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpRegistryPolicyLog build() {
            return new McpRegistryPolicyLog(WireJson.required(level, "level"), WireJson.required(message, "message"));
        }
    }
}

/**
 * Severity of an MCP registry policy log message.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum McpRegistryPolicyLogLevel {
    /** The {@code debug} variant. */
    DEBUG("debug"),
    /** The {@code warning} variant. */
    WARNING("warning");

    private final String value;
    McpRegistryPolicyLogLevel(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static McpRegistryPolicyLogLevel fromValue(String value) {
        return WireJson.enumValue(values(), McpRegistryPolicyLogLevel::getValue, value, "McpRegistryPolicyLogLevel");
    }
}

/**
 * Request id naming a cancellable registry search.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistryRequestIdResult(
    /** Request ID for `mcp.registry.search` and `mcp.registry.cancel`. It serves one search. Allocation can reclaim unused IDs at the 1,024-ID reservation limit. */
    @JsonProperty("requestId") Long requestId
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
        private Long requestId;

        /**
         * Required, non-null {@code requestId}: Request ID for `mcp.registry.search` and `mcp.registry.cancel`. It
         * serves one search. Allocation can reclaim unused IDs at the 1,024-ID reservation limit.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requestId(Long value) {
            this.requestId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpRegistryRequestIdResult build() {
            return new McpRegistryRequestIdResult(WireJson.required(requestId, "requestId"));
        }
    }
}

/**
 * The account and workspace whose MCP registry policy a host applies to servers it starts itself.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = McpRegistryResolvePolicyParams.$NullableDeserializer.class)
record McpRegistryResolvePolicyParams(
    /** The account whose policy applies, carried opaquely as the host's `AuthInfo`. The runtime resolves its credential and never returns it. Omitted resolves the policy without a credential. */
    @JsonProperty("authInfo") Object authInfo,
    /** A runtime session whose current credential is preferred when it matches `authInfo`. Omitted, unknown, or mismatched sessions resolve the credential from `authInfo` alone. */
    @JsonProperty("sessionId") String sessionId,
    /** The session's third-party MCP policy, as `session.mcp.getThirdPartyPolicy` reports it. */
    @JsonProperty("mcp3pEnabled") Boolean mcp3pEnabled,
    /** Working directory whose repository selects the organization policy. A missing or relative path uses the runtime process directory. */
    @JsonProperty("cwd") String cwd,
    /** User agent for the policy request. Omitted uses the runtime default. */
    @JsonProperty("userAgent") String userAgent,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    McpRegistryResolvePolicyParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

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
        private Object authInfo;
        private String sessionId;
        private Boolean mcp3pEnabled;
        private String cwd;
        private String userAgent;

        /**
         * Optional {@code authInfo}: The account whose policy applies, carried opaquely as the host's `AuthInfo`. The
         * runtime resolves its credential and never returns it. Omitted resolves the policy without a credential.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = WireJson.trackNull(this.$explicitNulls, "authInfo", value);
            return this;
        }

        /**
         * Optional {@code sessionId}: A runtime session whose current credential is preferred when it matches
         * `authInfo`. Omitted, unknown, or mismatched sessions resolve the credential from `authInfo` alone.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Optional {@code mcp3pEnabled}: The session's third-party MCP policy, as `session.mcp.getThirdPartyPolicy`
         * reports it.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder mcp3pEnabled(Boolean value) {
            this.mcp3pEnabled = value;
            return this;
        }

        /**
         * Optional {@code cwd}: Working directory whose repository selects the organization policy. A missing or
         * relative path uses the runtime process directory.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Optional {@code userAgent}: User agent for the policy request. Omitted uses the runtime default.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder userAgent(String value) {
            this.userAgent = value;
            return this;
        }

        /** {@return a new record} */
        public McpRegistryResolvePolicyParams build() {
            return new McpRegistryResolvePolicyParams(authInfo, sessionId, mcp3pEnabled, cwd, userAgent, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, authInfo == null ? "authInfo" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<McpRegistryResolvePolicyParams> {
        @Override
        public McpRegistryResolvePolicyParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, McpRegistryResolvePolicyParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "authInfo");
            return new McpRegistryResolvePolicyParams(WireJson.readProperty(context, tree, "authInfo", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "sessionId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "mcp3pEnabled", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "cwd", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "userAgent", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * The resolved MCP registry policy, its telemetry metadata, and its log messages.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistryResolvePolicyResult(
    /** The policy to pass to `mcp.registry.filterConfig`. */
    @JsonProperty("policy") McpRegistryPolicy policy,
    /** True when `authInfo` resolved a non-empty GitHub credential. The credential stays in the runtime. */
    @JsonProperty("hasGitHubToken") Boolean hasGitHubToken,
    /** Number of configured registries, when the policy was fetched. */
    @JsonProperty("registryCount") Long registryCount,
    /** Number of organizations in the policy, when the policy was fetched. */
    @JsonProperty("orgCount") Long orgCount,
    /** Milliseconds the policy resolution took. */
    @JsonProperty("durationMs") Long durationMs,
    /** Error category when the policy fetch failed. */
    @JsonProperty("errorType") String errorType,
    /** HTTP status of a failed policy fetch. */
    @JsonProperty("statusCode") Long statusCode,
    /** Error text when the policy fetch failed. */
    @JsonProperty("errorMessage") String errorMessage,
    /** Log messages from the policy resolution, in order. */
    @JsonProperty("logs") List<McpRegistryPolicyLog> logs
) {

    /** {@return a new builder requiring calls to {@code policy, hasGitHubToken, durationMs, logs}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private McpRegistryPolicy policy;
        private Boolean hasGitHubToken;
        private Long registryCount;
        private Long orgCount;
        private Long durationMs;
        private String errorType;
        private Long statusCode;
        private String errorMessage;
        private List<McpRegistryPolicyLog> logs;

        /**
         * Required, non-null {@code policy}: The policy to pass to `mcp.registry.filterConfig`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder policy(McpRegistryPolicy value) {
            this.policy = value;
            return this;
        }

        /**
         * Required, non-null {@code hasGitHubToken}: True when `authInfo` resolved a non-empty GitHub credential. The
         * credential stays in the runtime.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder hasGitHubToken(Boolean value) {
            this.hasGitHubToken = value;
            return this;
        }

        /**
         * Optional {@code registryCount}: Number of configured registries, when the policy was fetched.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder registryCount(Long value) {
            this.registryCount = value;
            return this;
        }

        /**
         * Optional {@code orgCount}: Number of organizations in the policy, when the policy was fetched.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder orgCount(Long value) {
            this.orgCount = value;
            return this;
        }

        /**
         * Required, non-null {@code durationMs}: Milliseconds the policy resolution took.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder durationMs(Long value) {
            this.durationMs = value;
            return this;
        }

        /**
         * Optional {@code errorType}: Error category when the policy fetch failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorType(String value) {
            this.errorType = value;
            return this;
        }

        /**
         * Optional {@code statusCode}: HTTP status of a failed policy fetch.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder statusCode(Long value) {
            this.statusCode = value;
            return this;
        }

        /**
         * Optional {@code errorMessage}: Error text when the policy fetch failed.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder errorMessage(String value) {
            this.errorMessage = value;
            return this;
        }

        /**
         * Required, non-null {@code logs}: Log messages from the policy resolution, in order.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder logs(List<McpRegistryPolicyLog> value) {
            this.logs = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpRegistryResolvePolicyResult build() {
            return new McpRegistryResolvePolicyResult(WireJson.required(policy, "policy"), WireJson.required(hasGitHubToken, "hasGitHubToken"), registryCount, orgCount,
                    WireJson.required(durationMs, "durationMs"), errorType, statusCode, errorMessage, WireJson.required(logs, "logs"));
        }
    }
}

/**
 * Registry search terms, the credential to search under, and the request id that makes the search cancellable.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistrySearchParams(
    /** Request ID from `mcp.registry.allocateRequestId`. The search refuses unknown, reclaimed, or canceled IDs and IDs that another search or request already uses. */
    @JsonProperty("requestId") Long requestId,
    /** The credential the search runs under, carried opaquely. Hosts usually send credential-free `AuthIdentity`; a `token` identity can be resolved only when it embeds a token, while `env` and `gh-cli` identities can use a token embedded in the request first. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Free-text query. Omitted or empty asks the registry for its top servers rather than searching. A value that is not a string is refused. */
    @JsonProperty("query") String query,
    /** Repository used for the policy lookup, as `owner/name`. The policy selects the registry URL and whether the user token goes to the registry. The registry receives this repository only when the policy entry lists it as required context. A value that is not a string is refused. */
    @JsonProperty("repository") String repository,
    /** Maximum number of servers to return. */
    @JsonProperty("limit") Long limit
) {

    /** {@return a new builder requiring calls to {@code requestId, authInfo, limit}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Long requestId;
        private Object authInfo;
        private boolean $presence1;
        private String query;
        private String repository;
        private Long limit;

        /**
         * Required, non-null {@code requestId}: Request ID from `mcp.registry.allocateRequestId`. The search refuses
         * unknown, reclaimed, or canceled IDs and IDs that another search or request already uses.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requestId(Long value) {
            this.requestId = value;
            return this;
        }

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the search runs under, carried
         * opaquely. Hosts usually send credential-free `AuthIdentity`; a `token` identity can be resolved only when it
         * embeds a token, while `env` and `gh-cli` identities can use a token embedded in the request first.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code query}: Free-text query. Omitted or empty asks the registry for its top servers rather than
         * searching. A value that is not a string is refused.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder query(String value) {
            this.query = value;
            return this;
        }

        /**
         * Optional {@code repository}: Repository used for the policy lookup, as `owner/name`. The policy selects the
         * registry URL and whether the user token goes to the registry. The registry receives this repository only when
         * the policy entry lists it as required context. A value that is not a string is refused.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repository(String value) {
            this.repository = value;
            return this;
        }

        /**
         * Required, non-null {@code limit}: Maximum number of servers to return.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder limit(Long value) {
            this.limit = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpRegistrySearchParams build() {
            return new McpRegistrySearchParams(WireJson.required(requestId, "requestId"), WireJson.required(authInfo, "authInfo", $presence1), query, repository, WireJson.required(limit, "limit"));
        }
    }
}

/**
 * Servers selected from the registry response.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpRegistrySearchResult(
    /** The server objects, carried opaquely. The runtime follows pages, keeps the newest entry per server name, cuts the list to `limit`, and sorts an empty-query result by GitHub stars. Each server object remains unchanged because the registry owns that shape. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("servers") Object servers
) {

    /** {@return a new builder requiring calls to {@code servers}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object servers;
        private boolean $presence0;

        /**
         * Must call this setter for {@code servers}, even if null: The server objects, carried opaquely. The runtime
         * follows pages, keeps the newest entry per server name, cuts the list to `limit`, and sorts an empty-query
         * result by GitHub stars. Each server object remains unchanged because the registry owns that shape.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder servers(Object value) {
            this.servers = value;
            this.$presence0 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public McpRegistrySearchResult build() {
            return new McpRegistrySearchResult(WireJson.required(servers, "servers", $presence0));
        }
    }
}
