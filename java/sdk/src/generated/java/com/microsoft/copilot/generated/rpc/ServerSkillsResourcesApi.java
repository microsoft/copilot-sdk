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
 * API methods for the {@code skills.resources} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerSkillsResourcesApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerSkillsResourcesApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Loads standalone skill records and diagnostics with explicit host settings, workspace paths, and plugin sources.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SkillResourceDiscoverResult> discover(SkillsResourcesDiscoverParams params) {
        return caller.invoke("skills.resources.discover", params, SkillResourceDiscoverResult.class);
    }

    /**
     * Registers a skill directory or installs a local or HTTPS definition through the original runtime owner.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SkillResourceInstallResult> install(SkillsResourcesInstallParams params) {
        return caller.invoke("skills.resources.install", params, SkillResourceInstallResult.class);
    }

    /**
     * Removes a personal or project skill or unregisters a directory with the existing scoped removal rules.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SkillResourceRemoveResult> remove(SkillsResourcesRemoveParams params) {
        return caller.invoke("skills.resources.remove", params, SkillResourceRemoveResult.class);
    }

    /**
     * Atomically changes one user's skill disable entry under explicit host settings paths.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> setEnabled(SkillsResourcesSetEnabledParams params) {
        return caller.invoke("skills.resources.setEnabled", params, Void.class);
    }

}

/**
 * Host-owned paths and environment for standalone skill management.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SkillResourceContext(
    /** Settings paths and hook environment for the original host. */
    @JsonProperty("context") UserSettingsHostContext context,
    /** Workspace directory for repository sources and relative paths. */
    @JsonProperty("workingDirectory") String workingDirectory
) {

    /** {@return a new builder requiring calls to {@code context, workingDirectory}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private UserSettingsHostContext context;
        private String workingDirectory;

        /**
         * Required, non-null {@code context}: Settings paths and hook environment for the original host.
         */
        public Builder context(UserSettingsHostContext value) {
            this.context = value;
            return this;
        }

        /**
         * Required, non-null {@code workingDirectory}: Workspace directory for repository sources and relative paths.
         */
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SkillResourceContext build() {
            return new SkillResourceContext(WireJson.required(context, "context"), WireJson.required(workingDirectory, "workingDirectory"));
        }
    }
}

/**
 * Full local skill inventory and report-and-ignore source diagnostics.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SkillResourceDiscoverResult(
    /** Local skill records with invocation identity, content paths, and command metadata. */
    @JsonProperty("skills") List<Object> skills,
    /** Nonfatal loader and manifest warnings. */
    @JsonProperty("warnings") List<String> warnings,
    /** Explicit plugin scan warnings, separate from skill loader diagnostics. */
    @JsonProperty("sourceWarnings") List<String> sourceWarnings,
    /** Sources that failed to load; the remaining inventory is incomplete. */
    @JsonProperty("errors") List<String> errors
) {

    /** {@return a new builder requiring calls to {@code skills, warnings, sourceWarnings, errors}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<Object> skills;
        private List<String> warnings;
        private List<String> sourceWarnings;
        private List<String> errors;

        /**
         * Required, non-null {@code skills}: Local skill records with invocation identity, content paths, and command
         * metadata.
         */
        public Builder skills(List<Object> value) {
            this.skills = value;
            return this;
        }

        /**
         * Required, non-null {@code warnings}: Nonfatal loader and manifest warnings.
         */
        public Builder warnings(List<String> value) {
            this.warnings = value;
            return this;
        }

        /**
         * Required, non-null {@code sourceWarnings}: Explicit plugin scan warnings, separate from skill loader
         * diagnostics.
         */
        public Builder sourceWarnings(List<String> value) {
            this.sourceWarnings = value;
            return this;
        }

        /**
         * Required, non-null {@code errors}: Sources that failed to load; the remaining inventory is incomplete.
         */
        public Builder errors(List<String> value) {
            this.errors = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SkillResourceDiscoverResult build() {
            return new SkillResourceDiscoverResult(WireJson.required(skills, "skills"), WireJson.required(warnings, "warnings"), WireJson.required(sourceWarnings, "sourceWarnings"),
                    WireJson.required(errors, "errors"));
        }
    }
}

/**
 * Loads full local skill records, including disabled records and command metadata.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SkillsResourcesDiscoverParams(
    /** Host paths and working directory. */
    @JsonProperty("host") SkillResourceContext host,
    /** Explicit plugin directories, appended after persisted and live plugin sources. */
    @JsonProperty("pluginDirectories") List<String> pluginDirectories
) {

    /** {@return a new builder requiring calls to {@code host}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private SkillResourceContext host;
        private List<String> pluginDirectories;

        /**
         * Required, non-null {@code host}: Host paths and working directory.
         */
        public Builder host(SkillResourceContext value) {
            this.host = value;
            return this;
        }

        /**
         * Optional {@code pluginDirectories}: Explicit plugin directories, appended after persisted and live plugin
         * sources.
         */
        public Builder pluginDirectories(List<String> value) {
            this.pluginDirectories = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SkillsResourcesDiscoverParams build() {
            return new SkillsResourcesDiscoverParams(WireJson.required(host, "host"), pluginDirectories);
        }
    }
}

/**
 * Registers a skill directory or installs a local or HTTPS skill definition.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SkillsResourcesInstallParams(
    /** Host paths and working directory. */
    @JsonProperty("host") SkillResourceContext host,
    /** Local file, directory, or HTTPS source. */
    @JsonProperty("source") String source,
    /** Use the preferred project creation directory instead of personal storage. */
    @JsonProperty("project") Boolean project,
    /** User agent for the existing runtime HTTPS fetcher. */
    @JsonProperty("userAgent") String userAgent
) {

    /** {@return a new builder requiring calls to {@code host, source}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private SkillResourceContext host;
        private String source;
        private Boolean project;
        private String userAgent;

        /**
         * Required, non-null {@code host}: Host paths and working directory.
         */
        public Builder host(SkillResourceContext value) {
            this.host = value;
            return this;
        }

        /**
         * Required, non-null {@code source}: Local file, directory, or HTTPS source.
         */
        public Builder source(String value) {
            this.source = value;
            return this;
        }

        /**
         * Optional {@code project}: Use the preferred project creation directory instead of personal storage.
         */
        public Builder project(Boolean value) {
            this.project = value;
            return this;
        }

        /**
         * Optional {@code userAgent}: User agent for the existing runtime HTTPS fetcher.
         */
        public Builder userAgent(String value) {
            this.userAgent = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SkillsResourcesInstallParams build() {
            return new SkillsResourcesInstallParams(WireJson.required(host, "host"), WireJson.required(source, "source"), project, userAgent);
        }
    }
}

/**
 * Removes a personal or project skill, or unregisters a custom directory.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SkillsResourcesRemoveParams(
    /** Host paths and working directory. */
    @JsonProperty("host") SkillResourceContext host,
    /** Skill name or registered directory. */
    @JsonProperty("target") String target
) {

    /** {@return a new builder requiring calls to {@code host, target}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private SkillResourceContext host;
        private String target;

        /**
         * Required, non-null {@code host}: Host paths and working directory.
         */
        public Builder host(SkillResourceContext value) {
            this.host = value;
            return this;
        }

        /**
         * Required, non-null {@code target}: Skill name or registered directory.
         */
        public Builder target(String value) {
            this.target = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SkillsResourcesRemoveParams build() {
            return new SkillsResourcesRemoveParams(WireJson.required(host, "host"), WireJson.required(target, "target"));
        }
    }
}

/**
 * Atomically changes only one user's disabled skill entry under explicit host paths.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SkillsResourcesSetEnabledParams(
    /** Host paths and working directory. */
    @JsonProperty("host") SkillResourceContext host,
    /** Invocation name to enable or disable. */
    @JsonProperty("name") String name,
    /** Desired user-scope enablement. */
    @JsonProperty("enabled") Boolean enabled
) {

    /** {@return a new builder requiring calls to {@code host, name, enabled}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private SkillResourceContext host;
        private String name;
        private Boolean enabled;

        /**
         * Required, non-null {@code host}: Host paths and working directory.
         */
        public Builder host(SkillResourceContext value) {
            this.host = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Invocation name to enable or disable.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required, non-null {@code enabled}: Desired user-scope enablement.
         */
        public Builder enabled(Boolean value) {
            this.enabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SkillsResourcesSetEnabledParams build() {
            return new SkillsResourcesSetEnabledParams(WireJson.required(host, "host"), WireJson.required(name, "name"), WireJson.required(enabled, "enabled"));
        }
    }
}
