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
 * API methods for the {@code gitHubOwners} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerGitHubOwnersApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerGitHubOwnersApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Registers a cancellable owner listing and returns its request id. Separate from `gitHubOwners.list` so the id exists before the listing starts: a caller that abandons the listing the moment it begins would otherwise have nothing to name in `gitHubOwners.cancel`. The id serves one listing only. Long-abandoned unused ids can be released by later allocations.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitHubOwnersRequestIdResult> nextRequestId() {
        return caller.invoke("gitHubOwners.nextRequestId", java.util.Map.of(), GitHubOwnersRequestIdResult.class);
    }

    /**
     * Lists the logins the authenticated user may act as — their own account first, then the organizations they belong to — by asking the GitHub API under the supplied credential. No credential travels in the request: `authInfo` selects one the runtime already holds, and the runtime resolves the token and the GitHub host from it. A failure the caller should render arrives as `message`; one it should raise arrives as `throwError`.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitHubOwnersListResult> list(GitHubOwnersListParams params) {
        return caller.invoke("gitHubOwners.list", params, GitHubOwnersListResult.class);
    }

    /**
     * Abandons an owner listing started with the given request id. Answers `canceled: true` while a listing with that id is running. Answers `canceled: false` when the id was never registered, was registered but not used, was released after being abandoned, or its listing has ended. Canceling an unused id releases it, and a later `list` with that id is refused. The cancel acts only on owner listings and never reaches another request of the host.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitHubOwnersCancelResult> cancel(GitHubOwnersCancelParams params) {
        return caller.invoke("gitHubOwners.cancel", params, GitHubOwnersCancelResult.class);
    }

}

/**
 * A GitHub login the authenticated user may act as: their own account, or an organization they belong to.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubOwnerOption(
    /** The owner's GitHub login. */
    @JsonProperty("login") String login,
    /** Which kind of owner this is. The authenticated user's own account is always reported as `user`. */
    @JsonProperty("type") String type
) {

    /** {@return a new builder requiring calls to {@code login, type}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String login;
        private String type;

        /**
         * Required, non-null {@code login}: The owner's GitHub login.
         */
        public Builder login(String value) {
            this.login = value;
            return this;
        }

        /**
         * Required, non-null {@code type}: Which kind of owner this is. The authenticated user's own account is always
         * reported as `user`.
         */
        public Builder type(String value) {
            this.type = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubOwnerOption build() {
            return new GitHubOwnerOption(WireJson.required(login, "login"), WireJson.required(type, "type"));
        }
    }
}

/**
 * The owner listing to abandon.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubOwnersCancelParams(
    /** Request id the listing was started with. */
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
         * Required, non-null {@code requestId}: Request id the listing was started with.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requestId(Long value) {
            this.requestId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubOwnersCancelParams build() {
            return new GitHubOwnersCancelParams(WireJson.required(requestId, "requestId"));
        }
    }
}

/**
 * Whether the id named a running owner listing.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubOwnersCancelResult(
    /** True when a listing with the id was running and the cancel stopped it. False when the id was never registered, was registered but unused, was released after being abandoned, or its listing had ended. An unused id is released and cannot start a later listing. */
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
         * Required, non-null {@code canceled}: True when a listing with the id was running and the cancel stopped it.
         * False when the id was never registered, was registered but unused, was released after being abandoned, or its
         * listing had ended. An unused id is released and cannot start a later listing.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder canceled(Boolean value) {
            this.canceled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubOwnersCancelResult build() {
            return new GitHubOwnersCancelResult(WireJson.required(canceled, "canceled"));
        }
    }
}

/**
 * Credential to list owners under, and the request id that makes the listing cancellable.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubOwnersListParams(
    /** Request id from `gitHubOwners.nextRequestId`. An id that was never registered, canceled before use, released after being abandoned, or already used is refused rather than silently running uncancellable. */
    @JsonProperty("requestId") Long requestId,
    /** The credential the listing runs under, carried opaquely because its shape is the host's own and the runtime only resolves a token and a GitHub host from it. No credential travels: this selects one the runtime already holds. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo
) {

    /** {@return a new builder requiring calls to {@code requestId, authInfo}} */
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

        /**
         * Required, non-null {@code requestId}: Request id from `gitHubOwners.nextRequestId`. An id that was never
         * registered, canceled before use, released after being abandoned, or already used is refused rather than
         * silently running uncancellable.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requestId(Long value) {
            this.requestId = value;
            return this;
        }

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the listing runs under, carried
         * opaquely because its shape is the host's own and the runtime only resolves a token and a GitHub host from it.
         * No credential travels: this selects one the runtime already holds.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence1 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubOwnersListParams build() {
            return new GitHubOwnersListParams(WireJson.required(requestId, "requestId"), WireJson.required(authInfo, "authInfo", $presence1));
        }
    }
}

/**
 * Outcome of an owner listing. Exactly one of `owners` and `message` is present, except that `throwError` reports a failure the caller is expected to raise rather than render.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubOwnersListResult(
    /** The owners, on success: the authenticated user first, then the organizations they belong to. */
    @JsonProperty("owners") List<GitHubOwnerOption> owners,
    /** Why no owners could be listed, phrased for a user. Present when the listing failed in a way the caller should render rather than raise. */
    @JsonProperty("message") String message,
    /** A line the caller should log. Present only alongside `message`, and only for failures worth recording. */
    @JsonProperty("warning") String warning,
    /** A malformed request or an unreadable credential, which the caller raises instead of rendering. Kept a field rather than a dispatch error so it stays distinct from `message`, which the caller renders. */
    @JsonProperty("throwError") String throwError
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
        private List<GitHubOwnerOption> owners;
        private String message;
        private String warning;
        private String throwError;

        /**
         * Optional {@code owners}: The owners, on success: the authenticated user first, then the organizations they
         * belong to.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder owners(List<GitHubOwnerOption> value) {
            this.owners = value;
            return this;
        }

        /**
         * Optional {@code message}: Why no owners could be listed, phrased for a user. Present when the listing failed
         * in a way the caller should render rather than raise.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /**
         * Optional {@code warning}: A line the caller should log. Present only alongside `message`, and only for
         * failures worth recording.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder warning(String value) {
            this.warning = value;
            return this;
        }

        /**
         * Optional {@code throwError}: A malformed request or an unreadable credential, which the caller raises instead
         * of rendering. Kept a field rather than a dispatch error so it stays distinct from `message`, which the caller
         * renders.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder throwError(String value) {
            this.throwError = value;
            return this;
        }

        /** {@return a new record} */
        public GitHubOwnersListResult build() {
            return new GitHubOwnersListResult(owners, message, warning, throwError);
        }
    }
}

/**
 * A freshly registered request id. Registering it before the listing starts is what lets a cancel that races the request still find the owner listing slot. The id serves one listing only. Long-abandoned unused ids can be released by later allocations.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubOwnersRequestIdResult(
    /** Request id to pass to `gitHubOwners.list` and, to abandon it, `gitHubOwners.cancel`. */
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
         * Required, non-null {@code requestId}: Request id to pass to `gitHubOwners.list` and, to abandon it,
         * `gitHubOwners.cancel`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder requestId(Long value) {
            this.requestId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubOwnersRequestIdResult build() {
            return new GitHubOwnersRequestIdResult(WireJson.required(requestId, "requestId"));
        }
    }
}
