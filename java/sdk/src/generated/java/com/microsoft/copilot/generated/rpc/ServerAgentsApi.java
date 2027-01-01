/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.microsoft.copilot.CopilotExperimental;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code agents} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerAgentsApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerAgentsApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Validates an agent name against caller-visible custom agents and builtin names, with equivalent colon and slash namespaces. Does not discover or load agents; callers can check builtins first without consulting a custom-agent loader.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AgentsValidateSpawnAgentNameResult> validateSpawnAgentName(AgentsValidateSpawnAgentNameParams params) {
        return caller.invoke("agents.validateSpawnAgentName", params, AgentsValidateSpawnAgentNameResult.class);
    }

    /**
     * Checks whether an agent name produces a usable filename, without filesystem access.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AgentsValidateNameResult> validateName(AgentsValidateNameParams params) {
        return caller.invoke("agents.validateName", params, AgentsValidateNameResult.class);
    }

    /**
     * Validates a local working directory before spawn using the runtime host filesystem. All stat failures return cwd-not-found; a successful stat of a non-directory returns cwd-not-directory.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AgentsValidateSpawnCwdResult> validateSpawnCwd(AgentsValidateSpawnCwdParams params) {
        return caller.invoke("agents.validateSpawnCwd", params, AgentsValidateSpawnCwdResult.class);
    }

    /**
     * Lists the closed agent tool groups in canonical display order for agent-file authoring.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AgentsListToolCategoriesResult> listToolCategories() {
        return caller.invoke("agents.listToolCategories", java.util.Map.of(), AgentsListToolCategoriesResult.class);
    }

    /**
     * Renders agent Markdown without writing a file. Omitted tools allow all tools; an empty list allows none.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AgentsGenerateFileContentResult> generateFileContent(AgentsGenerateFileContentParams params) {
        return caller.invoke("agents.generateFileContent", params, AgentsGenerateFileContentResult.class);
    }

    /**
     * Parses supplied agent Markdown without file access or session state. Returns authored values, parser defaults, and warnings, or the complete validation error.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AgentsParseMarkdownResult> parseMarkdown(AgentsParseMarkdownParams params) {
        return caller.invoke("agents.parseMarkdown", params, AgentsParseMarkdownResult.class);
    }

    /**
     * Creates an agent file in the project or user agent directory without replacing an existing file. Returns validation and filesystem errors as author-visible outcomes.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AgentsCreateFileResult> createFile(AgentsCreateFileParams params) {
        return caller.invoke("agents.createFile", params, AgentsCreateFileResult.class);
    }

    /**
     * Discovers custom agents across user, project, plugin, and remote sources.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AgentsDiscoverResult> discover(AgentsDiscoverParams params) {
        return caller.invoke("agents.discover", params, AgentsDiscoverResult.class);
    }

    /**
     * Returns the canonical directories where a client may create custom agents that the runtime will recognize, including ones that do not exist yet. Project directories become active once created.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<AgentsGetDiscoveryPathsResult> getDiscoveryPaths(AgentsGetDiscoveryPathsParams params) {
        return caller.invoke("agents.getDiscoveryPaths", params, AgentsGetDiscoveryPathsResult.class);
    }

}

/**
 * Agent Markdown to validate without file access or session state.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AgentsParseMarkdownParams(
    /** The complete agent Markdown, including its frontmatter. */
    @JsonProperty("markdown") String markdown
) {

    /** {@return a new builder requiring calls to {@code markdown}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String markdown;

        /**
         * Required, non-null {@code markdown}: The complete agent Markdown, including its frontmatter.
         */
        public Builder markdown(String value) {
            this.markdown = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AgentsParseMarkdownParams build() {
            return new AgentsParseMarkdownParams(WireJson.required(markdown, "markdown"));
        }
    }
}

/**
 * The parser outcome, including warnings or an accumulated validation error.
 *
 * @since 1.0.0
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "kind", visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = AgentsParseMarkdownResultSuccess.class, name = "success"),
    @JsonSubTypes.Type(value = AgentsParseMarkdownResultError.class, name = "error")
})
@JsonIgnoreProperties(ignoreUnknown = true)
@javax.annotation.processing.Generated("copilot-sdk-codegen")
abstract class AgentsParseMarkdownResult {

    /**
     * Returns the discriminator value for this variant.
     *
     * @return the kind discriminator
     */
    public abstract String getKind();
}

/**
 * Parsing or MCP configuration materialization failed.
 *
 * @since 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class AgentsParseMarkdownResultError extends AgentsParseMarkdownResult {

    @JsonProperty("kind")
    private final String kind = "error";

    @Override
    public String getKind() { return kind; }

    /** Empty on failure, matching the parser's legacy result. */
    @JsonProperty("warnings")
    private List<String> warnings;

    /** The complete error message, including all validation issues. */
    @JsonProperty("message")
    private String message;

    public List<String> getWarnings() { return warnings; }
    public void setWarnings(List<String> warnings) { this.warnings = warnings; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }


    /**
     * Returns a named builder.
     * @return a new builder
     * @since 2.0.0
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named construction for this record.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<String> warnings;
        private String message;

        /**
         * Sets the {@code warnings} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder warnings(List<String> value) {
            this.warnings = value;
            return this;
        }

        /**
         * Sets the {@code message} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /**
         * Builds a variant after checking required property presence.
         * @return a new variant
         * @throws IllegalStateException if a required property is missing
         * @since 2.0.0
         */
        public AgentsParseMarkdownResultError build() {
            AgentsParseMarkdownResultError instance = new AgentsParseMarkdownResultError();
            instance.setWarnings(WireJson.required(warnings, "warnings"));
            instance.setMessage(WireJson.required(message, "message"));
            return instance;
        }
    }
}

/**
 * Parsing and MCP configuration materialization succeeded.
 *
 * @since 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class AgentsParseMarkdownResultSuccess extends AgentsParseMarkdownResult {

    @JsonProperty("kind")
    private final String kind = "success";

    @Override
    public String getKind() { return kind; }

    /** The authored values with parser defaults applied. */
    @JsonProperty("agent")
    private ParsedAgentMarkdown agent;

    /** Warnings for ignored or unsupported fields, in parser order. */
    @JsonProperty("warnings")
    private List<String> warnings;

    public ParsedAgentMarkdown getAgent() { return agent; }
    public void setAgent(ParsedAgentMarkdown agent) { this.agent = agent; }

    public List<String> getWarnings() { return warnings; }
    public void setWarnings(List<String> warnings) { this.warnings = warnings; }


    /**
     * Returns a named builder.
     * @return a new builder
     * @since 2.0.0
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named construction for this record.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private ParsedAgentMarkdown agent;
        private List<String> warnings;

        /**
         * Sets the {@code agent} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder agent(ParsedAgentMarkdown value) {
            this.agent = value;
            return this;
        }

        /**
         * Sets the {@code warnings} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder warnings(List<String> value) {
            this.warnings = value;
            return this;
        }

        /**
         * Builds a variant after checking required property presence.
         * @return a new variant
         * @throws IllegalStateException if a required property is missing
         * @since 2.0.0
         */
        public AgentsParseMarkdownResultSuccess build() {
            AgentsParseMarkdownResultSuccess instance = new AgentsParseMarkdownResultSuccess();
            instance.setAgent(WireJson.required(agent, "agent"));
            instance.setWarnings(WireJson.required(warnings, "warnings"));
            return instance;
        }
    }
}

/**
 * The authored values and parser defaults of an agent Markdown document.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ParsedAgentMarkdown(
    /** The authored name, or the parser's empty default. */
    @JsonProperty("name") String name,
    /** The display name, which defaults to the authored name. */
    @JsonProperty("displayName") String displayName,
    /** The required agent description. */
    @JsonProperty("description") String description,
    /** Allowed tool names. The default is all tools. */
    @JsonProperty("tools") List<String> tools,
    /** The Markdown body after the frontmatter. */
    @JsonProperty("prompt") String prompt,
    /** Materialized MCP server configurations, keyed by server name. */
    @JsonInclude(value = JsonInclude.Include.NON_NULL, content = JsonInclude.Include.ALWAYS)
    @JsonProperty("mcpServers") Map<String, Object> mcpServers,
    /** Whether model-driven invocation is disabled. Defaults to false. */
    @JsonProperty("disableModelInvocation") Boolean disableModelInvocation,
    /** Whether users can select the agent. Defaults to true. */
    @JsonProperty("userInvocable") Boolean userInvocable,
    /** The scalar model name, absent when the author supplied a list. */
    @JsonProperty("model") String model,
    /** Authored model names in priority order, including a scalar as one entry. */
    @JsonProperty("models") List<String> models,
    /** Whether authored models are preferences or required constraints. */
    @JsonProperty("modelPolicy") AgentModelPolicy modelPolicy,
    /** The authored reasoning effort. */
    @JsonProperty("reasoningEffort") String reasoningEffort,
    /** Authored GitHub configuration, including additional authored properties. */
    @JsonInclude(value = JsonInclude.Include.NON_NULL, content = JsonInclude.Include.ALWAYS)
    @JsonProperty("github") Map<String, Object> gitHub,
    /** Skill names to preload. */
    @JsonProperty("skills") List<String> skills,
    /** Whether to defer tool loading. */
    @JsonProperty("deferredToolLoading") Boolean deferredToolLoading,
    /** Whether the authored tool list is strict. */
    @JsonProperty("strictToolsList") Boolean strictToolsList,
    /** Whether to include repository custom instructions. */
    @JsonProperty("includeCustomInstructions") Boolean includeCustomInstructions,
    /** Normalized declarative hook actions, keyed by event name. */
    @JsonProperty("hooks") Map<String, List<Map<String, Object>>> hooks
) {

    /**
     * {@return a new builder requiring calls to {@code name, displayName, description, tools, prompt,
     * disableModelInvocation, userInvocable}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String name;
        private String displayName;
        private String description;
        private List<String> tools;
        private String prompt;
        private Map<String, Object> mcpServers;
        private Boolean disableModelInvocation;
        private Boolean userInvocable;
        private String model;
        private List<String> models;
        private AgentModelPolicy modelPolicy;
        private String reasoningEffort;
        private Map<String, Object> gitHub;
        private List<String> skills;
        private Boolean deferredToolLoading;
        private Boolean strictToolsList;
        private Boolean includeCustomInstructions;
        private Map<String, List<Map<String, Object>>> hooks;

        /**
         * Required, non-null {@code name}: The authored name, or the parser's empty default.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required, non-null {@code displayName}: The display name, which defaults to the authored name.
         */
        public Builder displayName(String value) {
            this.displayName = value;
            return this;
        }

        /**
         * Required, non-null {@code description}: The required agent description.
         */
        public Builder description(String value) {
            this.description = value;
            return this;
        }

        /**
         * Required, non-null {@code tools}: Allowed tool names. The default is all tools.
         */
        public Builder tools(List<String> value) {
            this.tools = value;
            return this;
        }

        /**
         * Required, non-null {@code prompt}: The Markdown body after the frontmatter.
         */
        public Builder prompt(String value) {
            this.prompt = value;
            return this;
        }

        /**
         * Optional {@code mcpServers}: Materialized MCP server configurations, keyed by server name.
         */
        public Builder mcpServers(Map<String, Object> value) {
            this.mcpServers = value;
            return this;
        }

        /**
         * Required, non-null {@code disableModelInvocation}: Whether model-driven invocation is disabled. Defaults to
         * false.
         */
        public Builder disableModelInvocation(Boolean value) {
            this.disableModelInvocation = value;
            return this;
        }

        /**
         * Required, non-null {@code userInvocable}: Whether users can select the agent. Defaults to true.
         */
        public Builder userInvocable(Boolean value) {
            this.userInvocable = value;
            return this;
        }

        /**
         * Optional {@code model}: The scalar model name, absent when the author supplied a list.
         */
        public Builder model(String value) {
            this.model = value;
            return this;
        }

        /**
         * Optional {@code models}: Authored model names in priority order, including a scalar as one entry.
         */
        public Builder models(List<String> value) {
            this.models = value;
            return this;
        }

        /**
         * Optional {@code modelPolicy}: Whether authored models are preferences or required constraints.
         */
        public Builder modelPolicy(AgentModelPolicy value) {
            this.modelPolicy = value;
            return this;
        }

        /**
         * Optional {@code reasoningEffort}: The authored reasoning effort.
         */
        public Builder reasoningEffort(String value) {
            this.reasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code github}: Authored GitHub configuration, including additional authored properties.
         */
        public Builder gitHub(Map<String, Object> value) {
            this.gitHub = value;
            return this;
        }

        /**
         * Optional {@code skills}: Skill names to preload.
         */
        public Builder skills(List<String> value) {
            this.skills = value;
            return this;
        }

        /**
         * Optional {@code deferredToolLoading}: Whether to defer tool loading.
         */
        public Builder deferredToolLoading(Boolean value) {
            this.deferredToolLoading = value;
            return this;
        }

        /**
         * Optional {@code strictToolsList}: Whether the authored tool list is strict.
         */
        public Builder strictToolsList(Boolean value) {
            this.strictToolsList = value;
            return this;
        }

        /**
         * Optional {@code includeCustomInstructions}: Whether to include repository custom instructions.
         */
        public Builder includeCustomInstructions(Boolean value) {
            this.includeCustomInstructions = value;
            return this;
        }

        /**
         * Optional {@code hooks}: Normalized declarative hook actions, keyed by event name.
         */
        public Builder hooks(Map<String, List<Map<String, Object>>> value) {
            this.hooks = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ParsedAgentMarkdown build() {
            return new ParsedAgentMarkdown(WireJson.required(name, "name"), WireJson.required(displayName, "displayName"), WireJson.required(description, "description"),
                    WireJson.required(tools, "tools"), WireJson.required(prompt, "prompt"), mcpServers, WireJson.required(disableModelInvocation, "disableModelInvocation"),
                    WireJson.required(userInvocable, "userInvocable"), model, models, modelPolicy, reasoningEffort, gitHub, skills, deferredToolLoading, strictToolsList, includeCustomInstructions,
                    hooks);
        }
    }
}
