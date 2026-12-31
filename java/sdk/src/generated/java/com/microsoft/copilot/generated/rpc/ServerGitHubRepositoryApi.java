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
 * API methods for the {@code gitHubRepository} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerGitHubRepositoryApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerGitHubRepositoryApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Resolves the GitHub repository that owns a working-tree path by reading the selected git remote configured for it, preferring `origin`. Returns a null `repository` when the path is inside a git working tree but that selected remote does not resolve to a GitHub host. Fails when the path is not inside a git working tree at all, so a caller can tell 'not a repository' apart from 'a repository with no GitHub remote'.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitHubRepositoryAtPathResult> atPath(GitHubRepositoryAtPathParams params) {
        return caller.invoke("gitHubRepository.atPath", params, GitHubRepositoryAtPathResult.class);
    }

    /**
     * Resolves the owner and name of a GitHub repository from its numeric repository id, by asking the GitHub API under the supplied credential. Returns a null `repository` when the id names nothing the credential can see, which the API reports as a 404, so a caller can tell 'no such visible repository' apart from a request that failed. The host queried is derived from `authInfo` rather than supplied separately, so the lookup always runs against the account's own GitHub host.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitHubRepositoryByIdResult> getById(GitHubRepositoryGetByIdParams params) {
        return caller.invoke("gitHubRepository.getById", params, GitHubRepositoryByIdResult.class);
    }

    /**
     * Finds the pull request a branch is open against, searching every repository in `baseRepositories` so a fork's branch finds the pull request it opened upstream. A candidate is discarded unless `headOwner` owns its head branch, because a branch name alone is ambiguous across forks. `status` separates 'not authenticated', 'no such pull request' and 'the search failed', so a caller can tell a conclusive absence apart from an unknown one. The host queried is derived from `authInfo` rather than supplied separately, so the lookup always runs against the account's own GitHub host.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitHubBranchPullRequestLookupResult> lookupBranchPullRequest(GitHubRepositoryLookupBranchPullRequestParams params) {
        return caller.invoke("gitHubRepository.lookupBranchPullRequest", params, GitHubBranchPullRequestLookupResult.class);
    }

}

/**
 * The pull request a branch is open against, with the review state a caller needs to summarize it without a second request.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubBranchPullRequest(
    /** Owner login of the repository the pull request was opened against. */
    @JsonProperty("owner") String owner,
    /** Name of the repository the pull request was opened against. */
    @JsonProperty("repo") String repo,
    /** Pull request title. */
    @JsonProperty("title") String title,
    /** Pull request state as GitHub reports it, such as `OPEN`, `CLOSED` or `MERGED`. */
    @JsonProperty("state") String state,
    /** Web URL of the pull request. */
    @JsonProperty("url") String url,
    /** Pull request number within its repository. */
    @JsonProperty("number") Long number,
    /** Pull request description body. Empty when the pull request has none. */
    @JsonProperty("body") String body,
    /** Label names applied to the pull request. */
    @JsonProperty("labels") List<String> labels,
    /** Number of comments on the pull request. */
    @JsonProperty("comments") Long comments,
    /** Logins of the requested reviewers. */
    @JsonProperty("reviewers") List<String> reviewers,
    /** Whether the pull request is a draft. */
    @JsonProperty("isDraft") Boolean isDraft,
    /** Head branch name the pull request was opened from. */
    @JsonProperty("headRefName") String headRefName,
    /** Lines added across the pull request. */
    @JsonProperty("additions") Long additions,
    /** Lines deleted across the pull request. */
    @JsonProperty("deletions") Long deletions,
    /** Number of files the pull request changes. */
    @JsonProperty("changedFiles") Long changedFiles,
    /** Checks reported against the pull request's head commit. */
    @JsonProperty("checks") List<GitHubPullRequestCheck> checks
) {

    /**
     * {@return a new builder requiring calls to {@code owner, repo, title, state, url, number, body, labels, comments,
     * reviewers, isDraft, headRefName, additions, deletions, changedFiles, checks}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String owner;
        private String repo;
        private String title;
        private String state;
        private String url;
        private Long number;
        private String body;
        private List<String> labels;
        private Long comments;
        private List<String> reviewers;
        private Boolean isDraft;
        private String headRefName;
        private Long additions;
        private Long deletions;
        private Long changedFiles;
        private List<GitHubPullRequestCheck> checks;

        /**
         * Required, non-null {@code owner}: Owner login of the repository the pull request was opened against.
         */
        public Builder owner(String value) {
            this.owner = value;
            return this;
        }

        /**
         * Required, non-null {@code repo}: Name of the repository the pull request was opened against.
         */
        public Builder repo(String value) {
            this.repo = value;
            return this;
        }

        /**
         * Required, non-null {@code title}: Pull request title.
         */
        public Builder title(String value) {
            this.title = value;
            return this;
        }

        /**
         * Required, non-null {@code state}: Pull request state as GitHub reports it, such as `OPEN`, `CLOSED` or
         * `MERGED`.
         */
        public Builder state(String value) {
            this.state = value;
            return this;
        }

        /**
         * Required, non-null {@code url}: Web URL of the pull request.
         */
        public Builder url(String value) {
            this.url = value;
            return this;
        }

        /**
         * Required, non-null {@code number}: Pull request number within its repository.
         */
        public Builder number(Long value) {
            this.number = value;
            return this;
        }

        /**
         * Required, non-null {@code body}: Pull request description body. Empty when the pull request has none.
         */
        public Builder body(String value) {
            this.body = value;
            return this;
        }

        /**
         * Required, non-null {@code labels}: Label names applied to the pull request.
         */
        public Builder labels(List<String> value) {
            this.labels = value;
            return this;
        }

        /**
         * Required, non-null {@code comments}: Number of comments on the pull request.
         */
        public Builder comments(Long value) {
            this.comments = value;
            return this;
        }

        /**
         * Required, non-null {@code reviewers}: Logins of the requested reviewers.
         */
        public Builder reviewers(List<String> value) {
            this.reviewers = value;
            return this;
        }

        /**
         * Required, non-null {@code isDraft}: Whether the pull request is a draft.
         */
        public Builder isDraft(Boolean value) {
            this.isDraft = value;
            return this;
        }

        /**
         * Required, non-null {@code headRefName}: Head branch name the pull request was opened from.
         */
        public Builder headRefName(String value) {
            this.headRefName = value;
            return this;
        }

        /**
         * Required, non-null {@code additions}: Lines added across the pull request.
         */
        public Builder additions(Long value) {
            this.additions = value;
            return this;
        }

        /**
         * Required, non-null {@code deletions}: Lines deleted across the pull request.
         */
        public Builder deletions(Long value) {
            this.deletions = value;
            return this;
        }

        /**
         * Required, non-null {@code changedFiles}: Number of files the pull request changes.
         */
        public Builder changedFiles(Long value) {
            this.changedFiles = value;
            return this;
        }

        /**
         * Required, non-null {@code checks}: Checks reported against the pull request's head commit.
         */
        public Builder checks(List<GitHubPullRequestCheck> value) {
            this.checks = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubBranchPullRequest build() {
            return new GitHubBranchPullRequest(WireJson.required(owner, "owner"), WireJson.required(repo, "repo"), WireJson.required(title, "title"), WireJson.required(state, "state"),
                    WireJson.required(url, "url"), WireJson.required(number, "number"), WireJson.required(body, "body"), WireJson.required(labels, "labels"), WireJson.required(comments, "comments"),
                    WireJson.required(reviewers, "reviewers"), WireJson.required(isDraft, "isDraft"), WireJson.required(headRefName, "headRefName"), WireJson.required(additions, "additions"),
                    WireJson.required(deletions, "deletions"), WireJson.required(changedFiles, "changedFiles"), WireJson.required(checks, "checks"));
        }
    }
}

/**
 * Outcome of a branch pull-request lookup. `status` carries why, because 'not authenticated', 'no pull request' and 'the search failed' are three different answers and only the first two are conclusive.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitHubBranchPullRequestLookupResult.$NullableDeserializer.class)
record GitHubBranchPullRequestLookupResult(
    /** Why the lookup reported what it did. */
    @JsonProperty("status") GitHubBranchPullRequestLookupStatus status,
    /** The matching pull request, or null for every status other than `found`. */
    @JsonProperty("pullRequest") GitHubBranchPullRequest pullRequest,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitHubBranchPullRequestLookupResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code status}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private GitHubBranchPullRequestLookupStatus status;
        private GitHubBranchPullRequest pullRequest;

        /**
         * Required, non-null {@code status}: Why the lookup reported what it did.
         */
        public Builder status(GitHubBranchPullRequestLookupStatus value) {
            this.status = value;
            return this;
        }

        /**
         * Optional {@code pullRequest}: The matching pull request, or null for every status other than `found`.
         */
        public Builder pullRequest(GitHubBranchPullRequest value) {
            this.pullRequest = WireJson.trackNull(this.$explicitNulls, "pullRequest", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubBranchPullRequestLookupResult build() {
            return new GitHubBranchPullRequestLookupResult(WireJson.required(status, "status"), pullRequest, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, pullRequest == null ? "pullRequest" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitHubBranchPullRequestLookupResult> {
        @Override
        public GitHubBranchPullRequestLookupResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitHubBranchPullRequestLookupResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "pullRequest");
            return new GitHubBranchPullRequestLookupResult(WireJson.readProperty(context, tree, "status", new com.fasterxml.jackson.core.type.TypeReference<GitHubBranchPullRequestLookupStatus>() {}), WireJson.readProperty(context, tree, "pullRequest", new com.fasterxml.jackson.core.type.TypeReference<GitHubBranchPullRequest>() {}), $explicitNulls);
        }
    }
}

/**
 * Why a branch pull-request lookup reported what it did. The three unsuccessful outcomes are kept apart because each one asks the caller for something different.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum GitHubBranchPullRequestLookupStatus {
    /** The {@code found} variant. */
    FOUND("found"),
    /** The {@code no-token} variant. */
    NO_TOKEN("no-token"),
    /** The {@code no-pr} variant. */
    NO_PR("no-pr"),
    /** The {@code lookup-failed} variant. */
    LOOKUP_FAILED("lookup-failed");

    private final String value;
    GitHubBranchPullRequestLookupStatus(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static GitHubBranchPullRequestLookupStatus fromValue(String value) {
        return WireJson.enumValue(values(), GitHubBranchPullRequestLookupStatus::getValue, value, "GitHubBranchPullRequestLookupStatus");
    }
}

/**
 * One check reported against a pull request's head commit.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubPullRequestCheck(
    /** Name the check reports itself under. */
    @JsonProperty("name") String name,
    /** Rolled-up state of the check. */
    @JsonProperty("status") GitHubPullRequestCheckStatus status
) {

    /** {@return a new builder requiring calls to {@code name, status}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String name;
        private GitHubPullRequestCheckStatus status;

        /**
         * Required, non-null {@code name}: Name the check reports itself under.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required, non-null {@code status}: Rolled-up state of the check.
         */
        public Builder status(GitHubPullRequestCheckStatus value) {
            this.status = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubPullRequestCheck build() {
            return new GitHubPullRequestCheck(WireJson.required(name, "name"), WireJson.required(status, "status"));
        }
    }
}

/**
 * Rolled-up state of one pull-request check. GitHub's own conclusions are collapsed to these three so a caller renders a check without enumerating every API conclusion.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum GitHubPullRequestCheckStatus {
    /** The {@code pass} variant. */
    PASS("pass"),
    /** The {@code fail} variant. */
    FAIL("fail"),
    /** The {@code pending} variant. */
    PENDING("pending");

    private final String value;
    GitHubPullRequestCheckStatus(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static GitHubPullRequestCheckStatus fromValue(String value) {
        return WireJson.enumValue(values(), GitHubPullRequestCheckStatus::getValue, value, "GitHubPullRequestCheckStatus");
    }
}

/**
 * Working-tree path whose owning GitHub repository should be resolved.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubRepositoryAtPathParams(
    /** Absolute path to a directory inside the git working tree to resolve. */
    @JsonProperty("path") String path
) {

    /** {@return a new builder requiring calls to {@code path}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String path;

        /**
         * Required, non-null {@code path}: Absolute path to a directory inside the git working tree to resolve.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubRepositoryAtPathParams build() {
            return new GitHubRepositoryAtPathParams(WireJson.required(path, "path"));
        }
    }
}

/**
 * The GitHub repository that owns the requested path, when the selected remote (`origin`, else the first) is on a GitHub host.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitHubRepositoryAtPathResult.$NullableDeserializer.class)
record GitHubRepositoryAtPathResult(
    /** Resolved repository identity, or null when the selected remote resolves to no GitHub host. */
    @JsonProperty("repository") GitHubRepositoryIdentity repository,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitHubRepositoryAtPathResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private GitHubRepositoryIdentity repository;

        /**
         * Optional {@code repository}: Resolved repository identity, or null when the selected remote resolves to no
         * GitHub host.
         */
        public Builder repository(GitHubRepositoryIdentity value) {
            this.repository = WireJson.trackNull(this.$explicitNulls, "repository", value);
            return this;
        }

        /** {@return a new record} */
        public GitHubRepositoryAtPathResult build() {
            return new GitHubRepositoryAtPathResult(repository, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, repository == null ? "repository" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitHubRepositoryAtPathResult> {
        @Override
        public GitHubRepositoryAtPathResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitHubRepositoryAtPathResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "repository");
            return new GitHubRepositoryAtPathResult(WireJson.readProperty(context, tree, "repository", new com.fasterxml.jackson.core.type.TypeReference<GitHubRepositoryIdentity>() {}), $explicitNulls);
        }
    }
}

/**
 * The repository the requested id names, when the credential can see one.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitHubRepositoryByIdResult.$NullableDeserializer.class)
record GitHubRepositoryByIdResult(
    /** Owner and name of the repository, or null when the id names no repository visible to the credential. */
    @JsonProperty("repository") GitHubRepositoryOwnerName repository,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitHubRepositoryByIdResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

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
        private GitHubRepositoryOwnerName repository;

        /**
         * Optional {@code repository}: Owner and name of the repository, or null when the id names no repository
         * visible to the credential.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repository(GitHubRepositoryOwnerName value) {
            this.repository = WireJson.trackNull(this.$explicitNulls, "repository", value);
            return this;
        }

        /** {@return a new record} */
        public GitHubRepositoryByIdResult build() {
            return new GitHubRepositoryByIdResult(repository, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, repository == null ? "repository" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitHubRepositoryByIdResult> {
        @Override
        public GitHubRepositoryByIdResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitHubRepositoryByIdResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "repository");
            return new GitHubRepositoryByIdResult(WireJson.readProperty(context, tree, "repository", new com.fasterxml.jackson.core.type.TypeReference<GitHubRepositoryOwnerName>() {}), $explicitNulls);
        }
    }
}

/**
 * Selects a GitHub repository by its numeric repository id, and the credential to look it up under.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubRepositoryGetByIdParams(
    /** The credential the lookup runs under, carried opaquely because its shape is the host's own and the runtime only resolves a token and a GitHub host from it. Required: the endpoint answers per-account, so a repository invisible to this credential is reported as absent rather than refused. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Selects which stored credential to resolve when the host holds more than one. Omit it to resolve the default for the supplied `authInfo`. */
    @JsonProperty("authContextId") String authContextId,
    /** GitHub's own numeric identifier for the repository, as carried by API payloads that reference a repository by id rather than by owner and name. */
    @JsonProperty("repositoryId") Long repositoryId
) {

    /** {@return a new builder requiring calls to {@code authInfo, repositoryId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Object authInfo;
        private boolean $presence0;
        private String authContextId;
        private Long repositoryId;

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the lookup runs under, carried
         * opaquely because its shape is the host's own and the runtime only resolves a token and a GitHub host from it.
         * Required: the endpoint answers per-account, so a repository invisible to this credential is reported as
         * absent rather than refused.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Optional {@code authContextId}: Selects which stored credential to resolve when the host holds more than one.
         * Omit it to resolve the default for the supplied `authInfo`.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authContextId(String value) {
            this.authContextId = value;
            return this;
        }

        /**
         * Required, non-null {@code repositoryId}: GitHub's own numeric identifier for the repository, as carried by
         * API payloads that reference a repository by id rather than by owner and name.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repositoryId(Long value) {
            this.repositoryId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubRepositoryGetByIdParams build() {
            return new GitHubRepositoryGetByIdParams(WireJson.required(authInfo, "authInfo", $presence0), authContextId, WireJson.required(repositoryId, "repositoryId"));
        }
    }
}

/**
 * Owner, name, and host of a GitHub repository, as resolved from a git remote URL.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubRepositoryIdentity(
    /** Repository owner login (user or organization). */
    @JsonProperty("owner") String owner,
    /** Repository name, without the owner prefix or the `.git` suffix. */
    @JsonProperty("name") String name,
    /** Host the remote points at, for example `github.com` or a GitHub Enterprise hostname. */
    @JsonProperty("host") String host
) {

    /** {@return a new builder requiring calls to {@code owner, name, host}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String owner;
        private String name;
        private String host;

        /**
         * Required, non-null {@code owner}: Repository owner login (user or organization).
         */
        public Builder owner(String value) {
            this.owner = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Repository name, without the owner prefix or the `.git` suffix.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required, non-null {@code host}: Host the remote points at, for example `github.com` or a GitHub Enterprise
         * hostname.
         */
        public Builder host(String value) {
            this.host = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubRepositoryIdentity build() {
            return new GitHubRepositoryIdentity(WireJson.required(owner, "owner"), WireJson.required(name, "name"), WireJson.required(host, "host"));
        }
    }
}

/**
 * Selects the pull request a branch is open against, and the credential to look it up under. The branch is searched across every repository in `baseRepositories`, which lets a fork's branch find the pull request it opened against upstream.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubRepositoryLookupBranchPullRequestParams(
    /** The credential the lookup runs under, carried opaquely because its shape is the host's own and the runtime only resolves a token and a GitHub host from it. Required: the search answers per-account, so a pull request invisible to this credential is reported as absent rather than refused. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("authInfo") Object authInfo,
    /** Login that must own the pull request's head branch. A branch name alone is ambiguous across forks, so a candidate whose head is owned by anyone else is discarded. */
    @JsonProperty("headOwner") String headOwner,
    /** Repositories to search for the pull request, in preference order. A fork supplies both its own repository and its upstream, because the branch may have opened the pull request against either. */
    @JsonProperty("baseRepositories") List<GitHubRepositoryOwnerName> baseRepositories,
    /** Head branch name to find the pull request for, without a `refs/heads/` prefix. */
    @JsonProperty("branch") String branch,
    /** Whether a closed or merged pull request counts as a match. False considers only open ones, so a caller acting on the branch's current pull request does not resurface a merged one. */
    @JsonProperty("includeClosed") Boolean includeClosed
) {

    /**
     * {@return a new builder requiring calls to {@code authInfo, headOwner, baseRepositories, branch, includeClosed}}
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
        private Object authInfo;
        private boolean $presence0;
        private String headOwner;
        private List<GitHubRepositoryOwnerName> baseRepositories;
        private String branch;
        private Boolean includeClosed;

        /**
         * Must call this setter for {@code authInfo}, even if null: The credential the lookup runs under, carried
         * opaquely because its shape is the host's own and the runtime only resolves a token and a GitHub host from it.
         * Required: the search answers per-account, so a pull request invisible to this credential is reported as
         * absent rather than refused.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder authInfo(Object value) {
            this.authInfo = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Required, non-null {@code headOwner}: Login that must own the pull request's head branch. A branch name alone
         * is ambiguous across forks, so a candidate whose head is owned by anyone else is discarded.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder headOwner(String value) {
            this.headOwner = value;
            return this;
        }

        /**
         * Required, non-null {@code baseRepositories}: Repositories to search for the pull request, in preference
         * order. A fork supplies both its own repository and its upstream, because the branch may have opened the pull
         * request against either.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder baseRepositories(List<GitHubRepositoryOwnerName> value) {
            this.baseRepositories = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: Head branch name to find the pull request for, without a `refs/heads/`
         * prefix.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /**
         * Required, non-null {@code includeClosed}: Whether a closed or merged pull request counts as a match. False
         * considers only open ones, so a caller acting on the branch's current pull request does not resurface a merged
         * one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder includeClosed(Boolean value) {
            this.includeClosed = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubRepositoryLookupBranchPullRequestParams build() {
            return new GitHubRepositoryLookupBranchPullRequestParams(WireJson.required(authInfo, "authInfo", $presence0), WireJson.required(headOwner, "headOwner"),
                    WireJson.required(baseRepositories, "baseRepositories"), WireJson.required(branch, "branch"), WireJson.required(includeClosed, "includeClosed"));
        }
    }
}

/**
 * Owner and name of a GitHub repository. Deliberately distinct from `GitHubRepositoryIdentity`, which also carries a host: a by-id lookup takes the host as an input and the API's answer reports none, so there is no host here to report faithfully.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitHubRepositoryOwnerName(
    /** Repository owner login (user or organization). */
    @JsonProperty("owner") String owner,
    /** Repository name, without the owner prefix or the `.git` suffix. */
    @JsonProperty("name") String name
) {

    /** {@return a new builder requiring calls to {@code owner, name}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String owner;
        private String name;

        /**
         * Required, non-null {@code owner}: Repository owner login (user or organization).
         */
        public Builder owner(String value) {
            this.owner = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Repository name, without the owner prefix or the `.git` suffix.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitHubRepositoryOwnerName build() {
            return new GitHubRepositoryOwnerName(WireJson.required(owner, "owner"), WireJson.required(name, "name"));
        }
    }
}
