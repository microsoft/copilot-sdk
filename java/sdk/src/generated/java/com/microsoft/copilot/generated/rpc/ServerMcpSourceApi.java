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
 * API methods for the {@code mcpSource} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerMcpSourceApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerMcpSourceApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Validates explicit account-authenticated MCP approvals and retains opaque grants in the original engine before any session opens. Requires the private CLI host capability.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpGitHubAuthPrepareResult> prepareGitHubAuth(McpSourcePrepareGitHubAuthParams params) {
        return caller.invoke("mcpSource.prepareGitHubAuth", params, McpGitHubAuthPrepareResult.class);
    }

}

/**
 * Configuration after the original engine retains approved account-authenticated servers.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpGitHubAuthPrepareResult(
    /** Remaining ordinary MCP configuration. Approval grants never leave the engine. */
    @JsonProperty("additionalConfigJson") String additionalConfigJson
) {

    /** {@return a new builder requiring calls to {@code additionalConfigJson}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String additionalConfigJson;

        /**
         * Required, non-null {@code additionalConfigJson}: Remaining ordinary MCP configuration. Approval grants never
         * leave the engine.
         */
        public Builder additionalConfigJson(String value) {
            this.additionalConfigJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpGitHubAuthPrepareResult build() {
            return new McpGitHubAuthPrepareResult(WireJson.required(additionalConfigJson, "additionalConfigJson"));
        }
    }
}

/**
 * Explicit host approval for account-authenticated MCP endpoints.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpSourcePrepareGitHubAuthParams(
    /** Explicit server-name and exact-origin approvals from the host command line. */
    @JsonProperty("specifications") List<String> specifications,
    /** Additional MCP configuration before approved servers leave ordinary configuration. */
    @JsonProperty("additionalConfigJson") String additionalConfigJson
) {

    /** {@return a new builder requiring calls to {@code specifications, additionalConfigJson}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<String> specifications;
        private String additionalConfigJson;

        /**
         * Required, non-null {@code specifications}: Explicit server-name and exact-origin approvals from the host
         * command line.
         */
        public Builder specifications(List<String> value) {
            this.specifications = value;
            return this;
        }

        /**
         * Required, non-null {@code additionalConfigJson}: Additional MCP configuration before approved servers leave
         * ordinary configuration.
         */
        public Builder additionalConfigJson(String value) {
            this.additionalConfigJson = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpSourcePrepareGitHubAuthParams build() {
            return new McpSourcePrepareGitHubAuthParams(WireJson.required(specifications, "specifications"), WireJson.required(additionalConfigJson, "additionalConfigJson"));
        }
    }
}
