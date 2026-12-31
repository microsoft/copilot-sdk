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
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code github} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionGithubApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionGithubApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Creates a secret GitHub gist with the bound session's renewable credential owner and existing account restrictions. Preserves session, research, debug, and prompt-mode export errors without returning credentials.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitHubCreateSecretGistResult> createSecretGist(SessionGithubCreateSecretGistParams params) {
        return caller.invoke("session.github.createSecretGist", RpcMapper.sessionParams(params, this.sessionId), GitHubCreateSecretGistResult.class);
    }

}

/**
 * The URL returned by GitHub after it creates the secret gist.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubCreateSecretGistResult(
    /** The URL of the new secret gist. */
    @JsonProperty("url") String url
) {

    /** {@return a new builder requiring calls to {@code url}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String url;

        /**
         * Required, non-null {@code url}: The URL of the new secret gist.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder url(String value) {
            this.url = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubCreateSecretGistResult build() {
            return new GitHubCreateSecretGistResult(WireJson.required(url, "url"));
        }
    }
}

/**
 * The text content of one secret gist file.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubSecretGistFile(
    /** The complete text content of the file. */
    @JsonProperty("content") String content
) {

    /** {@return a new builder requiring calls to {@code content}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String content;

        /**
         * Required, non-null {@code content}: The complete text content of the file.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder content(String value) {
            this.content = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubSecretGistFile build() {
            return new GitHubSecretGistFile(WireJson.required(content, "content"));
        }
    }
}

/**
 * The export purpose that selects existing account policy and error messages.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum GitHubSecretGistUseCase {
    /** The {@code session} variant. */
    SESSION("session"),
    /** The {@code research} variant. */
    RESEARCH("research"),
    /** The {@code debug} variant. */
    DEBUG("debug"),
    /** The {@code export} variant. */
    EXPORT("export");

    private final String value;
    GitHubSecretGistUseCase(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static GitHubSecretGistUseCase fromValue(String value) {
        return WireJson.enumValue(values(), GitHubSecretGistUseCase::getValue, value, "GitHubSecretGistUseCase");
    }
}

/**
 * Creates a secret gist through the bound session's original credential owner.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionGithubCreateSecretGistParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** File names mapped to their text content. */
    @JsonProperty("files") Map<String, GitHubSecretGistFile> files,
    /** The description that GitHub stores with the gist. */
    @JsonProperty("description") String description,
    /** The purpose that selects account restrictions and error messages. */
    @JsonProperty("useCase") GitHubSecretGistUseCase useCase
) {

    /** {@return a new builder requiring calls to {@code files, description, useCase}} */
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
        private Map<String, GitHubSecretGistFile> files;
        private String description;
        private GitHubSecretGistUseCase useCase;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code files}: File names mapped to their text content.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder files(Map<String, GitHubSecretGistFile> value) {
            this.files = value;
            return this;
        }

        /**
         * Required, non-null {@code description}: The description that GitHub stores with the gist.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder description(String value) {
            this.description = value;
            return this;
        }

        /**
         * Required, non-null {@code useCase}: The purpose that selects account restrictions and error messages.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder useCase(GitHubSecretGistUseCase value) {
            this.useCase = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionGithubCreateSecretGistParams build() {
            return new SessionGithubCreateSecretGistParams(sessionId, WireJson.required(files, "files"), WireJson.required(description, "description"), WireJson.required(useCase, "useCase"));
        }
    }
}
