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
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code skills.resources} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionSkillsResourcesApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionSkillsResourcesApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Installs a local or HTTPS skill definition or registers a skill directory under the selected session's profile and working directory. Reuses the canonical installer and refreshes the session-owned catalog.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SkillResourceInstallResult> install(SessionSkillsResourcesInstallParams params) {
        return caller.invoke("session.skills.resources.install", RpcMapper.sessionParams(params, this.sessionId), SkillResourceInstallResult.class);
    }

    /**
     * Removes a personal or project skill or unregisters a directory under the selected session's profile. Uses the full session-owned provider inventory for conservative disabled-identity cleanup.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SkillResourceRemoveResult> remove(SessionSkillsResourcesRemoveParams params) {
        return caller.invoke("session.skills.resources.remove", RpcMapper.sessionParams(params, this.sessionId), SkillResourceRemoveResult.class);
    }

}

/**
 * Install a skill with the selected session's profile and working directory.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSkillsResourcesInstallParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Local definition, directory, or HTTPS source. */
    @JsonProperty("source") String source,
    /** Install into the preferred project directory instead of personal storage. */
    @JsonProperty("project") Boolean project
) {

    /** {@return a new builder requiring calls to {@code source}} */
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
        private String source;
        private Boolean project;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code source}: Local definition, directory, or HTTPS source.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder source(String value) {
            this.source = value;
            return this;
        }

        /**
         * Optional {@code project}: Install into the preferred project directory instead of personal storage.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder project(Boolean value) {
            this.project = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionSkillsResourcesInstallParams build() {
            return new SessionSkillsResourcesInstallParams(sessionId, WireJson.required(source, "source"), project);
        }
    }
}

/**
 * Remove a skill with the selected session's full inventory and profile.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSkillsResourcesRemoveParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Skill name or registered directory. */
    @JsonProperty("target") String target
) {

    /** {@return a new builder requiring calls to {@code target}} */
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
        private String target;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code target}: Skill name or registered directory.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder target(String value) {
            this.target = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionSkillsResourcesRemoveParams build() {
            return new SessionSkillsResourcesRemoveParams(sessionId, WireJson.required(target, "target"));
        }
    }
}
