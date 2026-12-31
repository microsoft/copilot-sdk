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
 * API methods for the {@code mcp.computerUse} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerMcpComputerUseApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerMcpComputerUseApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Applies the runtime host's existing Computer Use platform overlay to a complete MCP server map and effective disabled list. Preserves configuration and provenance outside that overlay and starts no server.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<McpComputerUseApplyConfigurationResult> applyConfiguration(McpComputerUseApplyConfigurationParams params) {
        return caller.invoke("mcp.computerUse.applyConfiguration", params, McpComputerUseApplyConfigurationResult.class);
    }

}

/**
 * Apply the host's Computer Use platform overlay without starting a server.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpComputerUseApplyConfigurationParams(
    /** Complete server map, including provenance and fields unknown to older clients. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("servers") Object servers,
    /** Disabled servers after invocation precedence. */
    @JsonProperty("disabledServers") List<String> disabledServers,
    /** Explicitly enabled servers. */
    @JsonProperty("enabledServers") List<String> enabledServers
) {

    /** {@return a new builder requiring calls to {@code servers, disabledServers, enabledServers}} */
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
        private List<String> disabledServers;
        private List<String> enabledServers;

        /**
         * Must call this setter for {@code servers}, even if null: Complete server map, including provenance and fields
         * unknown to older clients.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder servers(Object value) {
            this.servers = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Required, non-null {@code disabledServers}: Disabled servers after invocation precedence.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder disabledServers(List<String> value) {
            this.disabledServers = value;
            return this;
        }

        /**
         * Required, non-null {@code enabledServers}: Explicitly enabled servers.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder enabledServers(List<String> value) {
            this.enabledServers = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpComputerUseApplyConfigurationParams build() {
            return new McpComputerUseApplyConfigurationParams(WireJson.required(servers, "servers", $presence0), WireJson.required(disabledServers, "disabledServers"),
                    WireJson.required(enabledServers, "enabledServers"));
        }
    }
}

/**
 * Effective configuration after the existing platform overlay.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record McpComputerUseApplyConfigurationResult(
    /** Server map with only the platform overlay's changes. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("servers") Object servers,
    /** Effective disabled server names. */
    @JsonProperty("disabledServers") List<String> disabledServers
) {

    /** {@return a new builder requiring calls to {@code servers, disabledServers}} */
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
        private List<String> disabledServers;

        /**
         * Must call this setter for {@code servers}, even if null: Server map with only the platform overlay's changes.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder servers(Object value) {
            this.servers = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Required, non-null {@code disabledServers}: Effective disabled server names.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder disabledServers(List<String> value) {
            this.disabledServers = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public McpComputerUseApplyConfigurationResult build() {
            return new McpComputerUseApplyConfigurationResult(WireJson.required(servers, "servers", $presence0), WireJson.required(disabledServers, "disabledServers"));
        }
    }
}
