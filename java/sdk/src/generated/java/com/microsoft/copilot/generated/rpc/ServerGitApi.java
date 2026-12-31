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
 * API methods for the {@code git} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerGitApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerGitApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Reads the checked-out branch name, returning an empty string on detached HEAD.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitStringResult> branchName(GitBranchNameParams params) {
        return caller.invoke("git.branchName", params, GitStringResult.class);
    }

    /**
     * Lists configured remote names.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitRemotesResult> remotes(GitRemotesParams params) {
        return caller.invoke("git.remotes", params, GitRemotesResult.class);
    }

    /**
     * Reads a named remote's URL, defaulting to origin.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitStringResult> remoteUrl(GitRemoteUrlParams params) {
        return caller.invoke("git.remoteUrl", params, GitStringResult.class);
    }

    /**
     * Counts staged, unstaged, and untracked changes without submodule changes.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitChangeCountsResult> changeCounts(GitChangeCountsParams params) {
        return caller.invoke("git.changeCounts", params, GitChangeCountsResult.class);
    }

    /**
     * Checks whether a local branch exists.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitBooleanResult> branchExists(GitBranchExistsParams params) {
        return caller.invoke("git.branchExists", params, GitBooleanResult.class);
    }

    /**
     * Stages all checkout changes and creates a commit, with normal Git hooks enabled.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitCommitAllResult> commitAll(GitCommitAllParams params) {
        return caller.invoke("git.commitAll", params, GitCommitAllResult.class);
    }

    /**
     * Reads file content from HEAD with a five-megabyte output limit.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitStringResult> readHeadFile(GitReadHeadFileParams params) {
        return caller.invoke("git.readHeadFile", params, GitStringResult.class);
    }

    /**
     * Creates or reuses a named worktree without changing the source checkout.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitPreparedWorktree> createWorktree(GitCreateWorktreeParams params) {
        return caller.invoke("git.createWorktree", params, GitPreparedWorktree.class);
    }

    /**
     * Checks both branch and target-directory collisions using the worktree path template.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitBooleanResult> worktreeNameAvailable(GitWorktreeNameAvailableParams params) {
        return caller.invoke("git.worktreeNameAvailable", params, GitBooleanResult.class);
    }

    /**
     * Discovers a repository root, optionally resolving linked worktrees to the main checkout.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitRootResult> findRoot(GitFindRootParams params) {
        return caller.invoke("git.findRoot", params, GitRootResult.class);
    }

    /**
     * Discovers a root without masking Git access or policy errors; a non-repository returns null.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitOptionalStringResult> findRootChecked(GitFindRootCheckedParams params) {
        return caller.invoke("git.findRootChecked", params, GitOptionalStringResult.class);
    }

    /**
     * Reads the branch identity, including detached@ followed by the short commit hash on detached HEAD.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitOptionalStringResult> currentBranch(GitCurrentBranchParams params) {
        return caller.invoke("git.currentBranch", params, GitOptionalStringResult.class);
    }

    /**
     * Resolves the default branch of a repository remote.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitStringResult> defaultBranch(GitDefaultBranchParams params) {
        return caller.invoke("git.defaultBranch", params, GitStringResult.class);
    }

    /**
     * Classifies repository remotes as GitHub or Azure DevOps, with an explicit no-root fallback.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitRemoteHostDetection> detectRemoteHosts(GitDetectRemoteHostsParams params) {
        return caller.invoke("git.detectRemoteHosts", params, GitRemoteHostDetection.class);
    }

    /**
     * Reads the repository identifier and forge host for a checkout.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitRepoIdentifierResult> repositoryIdentifier(GitRepositoryIdentifierParams params) {
        return caller.invoke("git.repositoryIdentifier", params, GitRepoIdentifierResult.class);
    }

    /**
     * Reads checkout status, preserving failures unless clean fallback is explicitly requested.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitWorkingTreeStatus> workingTreeStatus(GitWorkingTreeStatusParams params) {
        return caller.invoke("git.workingTreeStatus", params, GitWorkingTreeStatus.class);
    }

    /**
     * Summarizes checkout changes with a caller-selected file limit.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitStringResult> worktreeChangeSummary(GitWorktreeChangeSummaryParams params) {
        return caller.invoke("git.worktreeChangeSummary", params, GitStringResult.class);
    }

    /**
     * Checks whether Git accepts a branch name.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitBooleanResult> isValidBranchName(GitIsValidBranchNameParams params) {
        return caller.invoke("git.isValidBranchName", params, GitBooleanResult.class);
    }

    /**
     * Creates a worktree and moves local changes, preserving stash recovery and submodule diagnostics.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitMoveWorktreeResult> moveWorktreeChanges(GitMoveWorktreeChangesParams params) {
        return caller.invoke("git.moveWorktreeChanges", params, GitMoveWorktreeResult.class);
    }

    /**
     * Creates a worktree with collision suffixes and default-branch fallback when requested.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitCreatedWorktree> createWorktreeFromBase(GitCreateWorktreeFromBaseParams params) {
        return caller.invoke("git.createWorktreeFromBase", params, GitCreatedWorktree.class);
    }

    /**
     * Creates or reuses a pull request worktree after fetching its ref.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitPreparedWorktree> createPullRequestWorktree(GitCreatePullRequestWorktreeParams params) {
        return caller.invoke("git.createPullRequestWorktree", params, GitPreparedWorktree.class);
    }

    /**
     * Creates or reuses an issue worktree.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitPreparedWorktree> createIssueWorktree(GitCreateIssueWorktreeParams params) {
        return caller.invoke("git.createIssueWorktree", params, GitPreparedWorktree.class);
    }

    /**
     * Collects bounded checkout diffs, optionally ignoring whitespace-only edits.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitDiffChangesResult> diffChanges(GitDiffChangesParams params) {
        return caller.invoke("git.diffChanges", params, GitDiffChangesResult.class);
    }

    /**
     * Carries persisted trust from a main repository root to a worktree. A trusted subdirectory never grants trust for the full repository.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> inheritWorktreeTrust(GitInheritWorktreeTrustParams params) {
        return caller.invoke("git.inheritWorktreeTrust", params, Void.class);
    }

    /**
     * Switches the checkout to an existing local branch.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> switchBranch(GitSwitchBranchParams params) {
        return caller.invoke("git.switchBranch", params, Void.class);
    }

    /**
     * Creates a branch at HEAD and pushes it with upstream tracking to the selected remote.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> createAndPushBranch(GitCreateAndPushBranchParams params) {
        return caller.invoke("git.createAndPushBranch", params, Void.class);
    }

    /**
     * Reads the remote that the branch checked out in a working tree tracks, as `branch.&lt;name>.remote` configures it. Reports `origin` rather than failing whenever there is no tracking configuration to read — on a detached HEAD, on a branch with no upstream, or when git itself fails — because a caller asking which remote to talk to needs an answer it can act on, not an error. Marked internal because it exists to carry a CLI call site off the napi boundary onto the SDK contract; it is migration plumbing, not a surface consumers are meant to depend on.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitCurrentBranchRemoteResult> currentBranchRemote(GitCurrentBranchRemoteParams params) {
        return caller.invoke("git.currentBranchRemote", params, GitCurrentBranchRemoteResult.class);
    }

    /**
     * Computes the unstaged diff of the entire Git working tree containing cwd, including untracked files. Uses the runtime's existing Git diff implementation without requiring a live model session. Repository-review SDK hosts and CLI frontends use this operation independently of the foreground session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<WorkspaceDiffResult> diff(GitDiffParams params) {
        return caller.invoke("git.diff", params, WorkspaceDiffResult.class);
    }

    /**
     * Collects the repository context of a working directory in one call: working tree root, repository identifier and host, current branch, and the HEAD and base commits. Every repository field is omitted when the path is not inside a git working tree, and the requested path is echoed back as `cwd`. The answer is the same `SessionWorkingDirectoryContext` that `session.metadata.recordContextChange` accepts, so a caller polling for a context change can forward the result unchanged. Marked internal because it exists to carry a CLI call site off the napi boundary onto the SDK contract; it is migration plumbing, not a surface consumers are meant to depend on. It can become public once an SDK consumer needs to derive session context from a directory itself.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<MetadataGetWorkingDirectoryContextResult> workingDirectoryContext(GitWorkingDirectoryContextParams params) {
        return caller.invoke("git.workingDirectoryContext", params, MetadataGetWorkingDirectoryContextResult.class);
    }

    /**
     * Lists the GitHub repositories a working tree's remotes point at, one entry per distinct repository, so a caller can resolve a base and head repository without parsing remote URLs itself. When several remotes name the same repository, only the first is listed, and the entry keeps that remote name. Remotes pointing at no GitHub host are left out, so an empty list means the tree reaches GitHub through no remote. Failing to read the remotes is reported as an error rather than as an empty list, because the two mean different things to a caller. Marked internal because it exists to carry a CLI call site off the napi boundary onto the SDK contract; it is migration plumbing, not a surface consumers are meant to depend on.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<GitReposFromRemotesResult> reposFromRemotes(GitReposFromRemotesParams params) {
        return caller.invoke("git.reposFromRemotes", params, GitReposFromRemotesResult.class);
    }

}

/**
 * The answer to a repository predicate.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitBooleanResult(
    /** Whether the predicate holds. */
    @JsonProperty("value") Boolean value
) {

    /** {@return a new builder requiring calls to {@code value}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean value;

        /**
         * Required, non-null {@code value}: Whether the predicate holds.
         */
        public Builder value(Boolean value) {
            this.value = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitBooleanResult build() {
            return new GitBooleanResult(WireJson.required(value, "value"));
        }
    }
}

/**
 * A branch in a local repository.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitBranchExistsParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Branch name to check. */
    @JsonProperty("branch") String branch
) {

    /** {@return a new builder requiring calls to {@code gitRoot, branch}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String gitRoot;
        private String branch;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: Branch name to check.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitBranchExistsParams build() {
            return new GitBranchExistsParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(branch, "branch"));
        }
    }
}

/**
 * Working-tree path a git query applies to.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitBranchNameParams(
    /** Absolute path to a directory inside the git working tree to query. */
    @JsonProperty("cwd") String cwd
) {

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;

        /**
         * Required, non-null {@code cwd}: Absolute path to a directory inside the git working tree to query.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitBranchNameParams build() {
            return new GitBranchNameParams(WireJson.required(cwd, "cwd"));
        }
    }
}

/**
 * Working-tree path a git query applies to.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitChangeCountsParams(
    /** Absolute path to a directory inside the git working tree to query. */
    @JsonProperty("cwd") String cwd
) {

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;

        /**
         * Required, non-null {@code cwd}: Absolute path to a directory inside the git working tree to query.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitChangeCountsParams build() {
            return new GitChangeCountsParams(WireJson.required(cwd, "cwd"));
        }
    }
}

/**
 * Counts of index, checkout, and untracked changes.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitChangeCountsResult(
    /** Number of index changes. */
    @JsonProperty("staged") Long staged,
    /** Number of tracked checkout changes. */
    @JsonProperty("unstaged") Long unstaged,
    /** Number of untracked entries. */
    @JsonProperty("untracked") Long untracked,
    /** Whether any status entries exist. */
    @JsonProperty("hasChanges") Boolean hasChanges
) {

    /** {@return a new builder requiring calls to {@code staged, unstaged, untracked, hasChanges}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Long staged;
        private Long unstaged;
        private Long untracked;
        private Boolean hasChanges;

        /**
         * Required, non-null {@code staged}: Number of index changes.
         */
        public Builder staged(Long value) {
            this.staged = value;
            return this;
        }

        /**
         * Required, non-null {@code unstaged}: Number of tracked checkout changes.
         */
        public Builder unstaged(Long value) {
            this.unstaged = value;
            return this;
        }

        /**
         * Required, non-null {@code untracked}: Number of untracked entries.
         */
        public Builder untracked(Long value) {
            this.untracked = value;
            return this;
        }

        /**
         * Required, non-null {@code hasChanges}: Whether any status entries exist.
         */
        public Builder hasChanges(Boolean value) {
            this.hasChanges = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitChangeCountsResult build() {
            return new GitChangeCountsResult(WireJson.required(staged, "staged"), WireJson.required(unstaged, "unstaged"), WireJson.required(untracked, "untracked"),
                    WireJson.required(hasChanges, "hasChanges"));
        }
    }
}

/**
 * Stage and commit all changes in a checkout.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitCommitAllParams(
    /** Absolute checkout directory. */
    @JsonProperty("cwd") String cwd,
    /** Commit message, passed as one Git argument. */
    @JsonProperty("message") String message
) {

    /** {@return a new builder requiring calls to {@code cwd, message}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;
        private String message;

        /**
         * Required, non-null {@code cwd}: Absolute checkout directory.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Required, non-null {@code message}: Commit message, passed as one Git argument.
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCommitAllParams build() {
            return new GitCommitAllParams(WireJson.required(cwd, "cwd"), WireJson.required(message, "message"));
        }
    }
}

/**
 * The created commit.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitCommitAllResult(
    /** Short commit hash. */
    @JsonProperty("commitHash") String commitHash,
    /** Commit message. */
    @JsonProperty("commitMessage") String commitMessage
) {

    /** {@return a new builder requiring calls to {@code commitHash, commitMessage}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String commitHash;
        private String commitMessage;

        /**
         * Required, non-null {@code commitHash}: Short commit hash.
         */
        public Builder commitHash(String value) {
            this.commitHash = value;
            return this;
        }

        /**
         * Required, non-null {@code commitMessage}: Commit message.
         */
        public Builder commitMessage(String value) {
            this.commitMessage = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCommitAllResult build() {
            return new GitCommitAllResult(WireJson.required(commitHash, "commitHash"), WireJson.required(commitMessage, "commitMessage"));
        }
    }
}

/**
 * Create a branch at HEAD and push it with upstream tracking.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitCreateAndPushBranchParams.$NullableDeserializer.class)
record GitCreateAndPushBranchParams(
    /** Absolute checkout directory. */
    @JsonProperty("cwd") String cwd,
    /** New branch name. */
    @JsonProperty("branch") String branch,
    /** Remote name. Omission selects origin. */
    @JsonProperty("remote") String remote,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitCreateAndPushBranchParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code cwd, branch}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String cwd;
        private String branch;
        private String remote;

        /**
         * Required, non-null {@code cwd}: Absolute checkout directory.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: New branch name.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /**
         * Optional {@code remote}: Remote name. Omission selects origin.
         */
        public Builder remote(String value) {
            this.remote = WireJson.trackNull(this.$explicitNulls, "remote", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCreateAndPushBranchParams build() {
            return new GitCreateAndPushBranchParams(WireJson.required(cwd, "cwd"), WireJson.required(branch, "branch"), remote, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, remote == null ? "remote" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitCreateAndPushBranchParams> {
        @Override
        public GitCreateAndPushBranchParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitCreateAndPushBranchParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "remote");
            return new GitCreateAndPushBranchParams(WireJson.readProperty(context, tree, "cwd", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "branch", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "remote", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A worktree for an issue or pull request.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitCreateIssueWorktreeParams.$NullableDeserializer.class)
record GitCreateIssueWorktreeParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Issue or pull request number. */
    @JsonProperty("number") Long number,
    /** Resource title used in the branch name. */
    @JsonProperty("title") String title,
    /** Remote to fetch. Omission uses the normal remote. */
    @JsonProperty("remote") String remote,
    /** Worktree path template. */
    @JsonProperty("pathTemplate") String pathTemplate,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitCreateIssueWorktreeParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code gitRoot, number, title}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String gitRoot;
        private Long number;
        private String title;
        private String remote;
        private String pathTemplate;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code number}: Issue or pull request number.
         */
        public Builder number(Long value) {
            this.number = value;
            return this;
        }

        /**
         * Required, non-null {@code title}: Resource title used in the branch name.
         */
        public Builder title(String value) {
            this.title = value;
            return this;
        }

        /**
         * Optional {@code remote}: Remote to fetch. Omission uses the normal remote.
         */
        public Builder remote(String value) {
            this.remote = WireJson.trackNull(this.$explicitNulls, "remote", value);
            return this;
        }

        /**
         * Optional {@code pathTemplate}: Worktree path template.
         */
        public Builder pathTemplate(String value) {
            this.pathTemplate = WireJson.trackNull(this.$explicitNulls, "pathTemplate", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCreateIssueWorktreeParams build() {
            return new GitCreateIssueWorktreeParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(number, "number"), WireJson.required(title, "title"), remote, pathTemplate,
                    WireJson.explicitNulls($explicitNulls::contains, "remote", "pathTemplate"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, remote == null ? "remote" : null, pathTemplate == null ? "pathTemplate" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitCreateIssueWorktreeParams> {
        @Override
        public GitCreateIssueWorktreeParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitCreateIssueWorktreeParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "remote", "pathTemplate");
            return new GitCreateIssueWorktreeParams(WireJson.readProperty(context, tree, "gitRoot", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "number", new com.fasterxml.jackson.core.type.TypeReference<Long>() {}), WireJson.readProperty(context, tree, "title", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "remote", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "pathTemplate", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A worktree for an issue or pull request.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitCreatePullRequestWorktreeParams.$NullableDeserializer.class)
record GitCreatePullRequestWorktreeParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Issue or pull request number. */
    @JsonProperty("number") Long number,
    /** Resource title used in the branch name. */
    @JsonProperty("title") String title,
    /** Remote to fetch. Omission uses the normal remote. */
    @JsonProperty("remote") String remote,
    /** Worktree path template. */
    @JsonProperty("pathTemplate") String pathTemplate,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitCreatePullRequestWorktreeParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code gitRoot, number, title}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String gitRoot;
        private Long number;
        private String title;
        private String remote;
        private String pathTemplate;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code number}: Issue or pull request number.
         */
        public Builder number(Long value) {
            this.number = value;
            return this;
        }

        /**
         * Required, non-null {@code title}: Resource title used in the branch name.
         */
        public Builder title(String value) {
            this.title = value;
            return this;
        }

        /**
         * Optional {@code remote}: Remote to fetch. Omission uses the normal remote.
         */
        public Builder remote(String value) {
            this.remote = WireJson.trackNull(this.$explicitNulls, "remote", value);
            return this;
        }

        /**
         * Optional {@code pathTemplate}: Worktree path template.
         */
        public Builder pathTemplate(String value) {
            this.pathTemplate = WireJson.trackNull(this.$explicitNulls, "pathTemplate", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCreatePullRequestWorktreeParams build() {
            return new GitCreatePullRequestWorktreeParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(number, "number"), WireJson.required(title, "title"), remote, pathTemplate,
                    WireJson.explicitNulls($explicitNulls::contains, "remote", "pathTemplate"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, remote == null ? "remote" : null, pathTemplate == null ? "pathTemplate" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitCreatePullRequestWorktreeParams> {
        @Override
        public GitCreatePullRequestWorktreeParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitCreatePullRequestWorktreeParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "remote", "pathTemplate");
            return new GitCreatePullRequestWorktreeParams(WireJson.readProperty(context, tree, "gitRoot", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "number", new com.fasterxml.jackson.core.type.TypeReference<Long>() {}), WireJson.readProperty(context, tree, "title", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "remote", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "pathTemplate", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A worktree to create from a selected base.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitCreateWorktreeFromBaseParams.$NullableDeserializer.class)
record GitCreateWorktreeFromBaseParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Requested branch name. */
    @JsonProperty("branch") String branch,
    /** Permit a numeric suffix on branch collisions. */
    @JsonProperty("allowSuffix") Boolean allowSuffix,
    /** Base ref. Omission resolves the default branch, with a HEAD fallback. */
    @JsonProperty("baseRef") String baseRef,
    /** Worktree path template. Omission uses the normal sibling layout. */
    @JsonProperty("pathTemplate") String pathTemplate,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitCreateWorktreeFromBaseParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code gitRoot, branch, allowSuffix}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String gitRoot;
        private String branch;
        private Boolean allowSuffix;
        private String baseRef;
        private String pathTemplate;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: Requested branch name.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /**
         * Required, non-null {@code allowSuffix}: Permit a numeric suffix on branch collisions.
         */
        public Builder allowSuffix(Boolean value) {
            this.allowSuffix = value;
            return this;
        }

        /**
         * Optional {@code baseRef}: Base ref. Omission resolves the default branch, with a HEAD fallback.
         */
        public Builder baseRef(String value) {
            this.baseRef = WireJson.trackNull(this.$explicitNulls, "baseRef", value);
            return this;
        }

        /**
         * Optional {@code pathTemplate}: Worktree path template. Omission uses the normal sibling layout.
         */
        public Builder pathTemplate(String value) {
            this.pathTemplate = WireJson.trackNull(this.$explicitNulls, "pathTemplate", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCreateWorktreeFromBaseParams build() {
            return new GitCreateWorktreeFromBaseParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(branch, "branch"), WireJson.required(allowSuffix, "allowSuffix"), baseRef,
                    pathTemplate, WireJson.explicitNulls($explicitNulls::contains, "baseRef", "pathTemplate"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, baseRef == null ? "baseRef" : null, pathTemplate == null ? "pathTemplate" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitCreateWorktreeFromBaseParams> {
        @Override
        public GitCreateWorktreeFromBaseParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitCreateWorktreeFromBaseParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "baseRef", "pathTemplate");
            return new GitCreateWorktreeFromBaseParams(WireJson.readProperty(context, tree, "gitRoot", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "branch", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "allowSuffix", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "baseRef", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "pathTemplate", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A named worktree to create, reuse, or check for collisions.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitCreateWorktreeParams.$NullableDeserializer.class)
record GitCreateWorktreeParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Worktree branch name. */
    @JsonProperty("name") String name,
    /** Base ref. Omission resolves the default branch with a HEAD fallback. */
    @JsonProperty("baseRef") String baseRef,
    /** Worktree path template. */
    @JsonProperty("pathTemplate") String pathTemplate,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitCreateWorktreeParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code gitRoot, name}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String gitRoot;
        private String name;
        private String baseRef;
        private String pathTemplate;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Worktree branch name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Optional {@code baseRef}: Base ref. Omission resolves the default branch with a HEAD fallback.
         */
        public Builder baseRef(String value) {
            this.baseRef = WireJson.trackNull(this.$explicitNulls, "baseRef", value);
            return this;
        }

        /**
         * Optional {@code pathTemplate}: Worktree path template.
         */
        public Builder pathTemplate(String value) {
            this.pathTemplate = WireJson.trackNull(this.$explicitNulls, "pathTemplate", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCreateWorktreeParams build() {
            return new GitCreateWorktreeParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(name, "name"), baseRef, pathTemplate,
                    WireJson.explicitNulls($explicitNulls::contains, "baseRef", "pathTemplate"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, baseRef == null ? "baseRef" : null, pathTemplate == null ? "pathTemplate" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitCreateWorktreeParams> {
        @Override
        public GitCreateWorktreeParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitCreateWorktreeParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "baseRef", "pathTemplate");
            return new GitCreateWorktreeParams(WireJson.readProperty(context, tree, "gitRoot", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "name", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "baseRef", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "pathTemplate", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A new worktree and the base ref actually used.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitCreatedWorktree(
    /** Worktree directory. */
    @JsonProperty("path") String path,
    /** Actual branch name, including any collision suffix. */
    @JsonProperty("branch") String branch,
    /** Actual base ref, including the HEAD fallback. */
    @JsonProperty("baseRef") String baseRef
) {

    /** {@return a new builder requiring calls to {@code path, branch, baseRef}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String path;
        private String branch;
        private String baseRef;

        /**
         * Required, non-null {@code path}: Worktree directory.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: Actual branch name, including any collision suffix.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /**
         * Required, non-null {@code baseRef}: Actual base ref, including the HEAD fallback.
         */
        public Builder baseRef(String value) {
            this.baseRef = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCreatedWorktree build() {
            return new GitCreatedWorktree(WireJson.required(path, "path"), WireJson.required(branch, "branch"), WireJson.required(baseRef, "baseRef"));
        }
    }
}

/**
 * Working-tree path a git query applies to.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitCurrentBranchParams(
    /** Absolute path to a directory inside the git working tree to query. */
    @JsonProperty("cwd") String cwd
) {

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;

        /**
         * Required, non-null {@code cwd}: Absolute path to a directory inside the git working tree to query.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCurrentBranchParams build() {
            return new GitCurrentBranchParams(WireJson.required(cwd, "cwd"));
        }
    }
}

/**
 * Working-tree path a git query applies to.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitCurrentBranchRemoteParams(
    /** Absolute path to a directory inside the git working tree to query. */
    @JsonProperty("cwd") String cwd
) {

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;

        /**
         * Required, non-null {@code cwd}: Absolute path to a directory inside the git working tree to query.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCurrentBranchRemoteParams build() {
            return new GitCurrentBranchRemoteParams(WireJson.required(cwd, "cwd"));
        }
    }
}

/**
 * The remote the checked-out branch tracks.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitCurrentBranchRemoteResult(
    /** Name of the tracked remote. Reports `origin` whenever the working tree has no tracking configuration to read, including on a detached HEAD, so this is never null and never empty. */
    @JsonProperty("remote") String remote
) {

    /** {@return a new builder requiring calls to {@code remote}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String remote;

        /**
         * Required, non-null {@code remote}: Name of the tracked remote. Reports `origin` whenever the working tree has
         * no tracking configuration to read, including on a detached HEAD, so this is never null and never empty.
         */
        public Builder remote(String value) {
            this.remote = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitCurrentBranchRemoteResult build() {
            return new GitCurrentBranchRemoteResult(WireJson.required(remote, "remote"));
        }
    }
}

/**
 * Repository and optional remote whose default branch to resolve.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitDefaultBranchParams.$NullableDeserializer.class)
record GitDefaultBranchParams(
    /** Absolute working-tree directory. */
    @JsonProperty("cwd") String cwd,
    /** Remote name. Omission selects the helper's normal remote. */
    @JsonProperty("remote") String remote,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitDefaultBranchParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String cwd;
        private String remote;

        /**
         * Required, non-null {@code cwd}: Absolute working-tree directory.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Optional {@code remote}: Remote name. Omission selects the helper's normal remote.
         */
        public Builder remote(String value) {
            this.remote = WireJson.trackNull(this.$explicitNulls, "remote", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitDefaultBranchParams build() {
            return new GitDefaultBranchParams(WireJson.required(cwd, "cwd"), remote, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, remote == null ? "remote" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitDefaultBranchParams> {
        @Override
        public GitDefaultBranchParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitDefaultBranchParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "remote");
            return new GitDefaultBranchParams(WireJson.readProperty(context, tree, "cwd", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "remote", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Directory or already-discovered root whose remotes to classify.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitDetectRemoteHostsParams.$NullableDeserializer.class)
record GitDetectRemoteHostsParams(
    /** Absolute directory, or the discovered root when fromRoot is true. */
    @JsonProperty("cwd") String cwd,
    /** Skip root discovery. Defaults to false. */
    @JsonProperty("fromRoot") Boolean fromRoot,
    /** Whether prior discovery found a root. False returns no known hosts. */
    @JsonProperty("found") Boolean found,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitDetectRemoteHostsParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String cwd;
        private Boolean fromRoot;
        private Boolean found;

        /**
         * Required, non-null {@code cwd}: Absolute directory, or the discovered root when fromRoot is true.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Optional {@code fromRoot}: Skip root discovery. Defaults to false.
         */
        public Builder fromRoot(Boolean value) {
            this.fromRoot = WireJson.trackNull(this.$explicitNulls, "fromRoot", value);
            return this;
        }

        /**
         * Optional {@code found}: Whether prior discovery found a root. False returns no known hosts.
         */
        public Builder found(Boolean value) {
            this.found = WireJson.trackNull(this.$explicitNulls, "found", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitDetectRemoteHostsParams build() {
            return new GitDetectRemoteHostsParams(WireJson.required(cwd, "cwd"), fromRoot, found, WireJson.explicitNulls($explicitNulls::contains, "fromRoot", "found"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, fromRoot == null ? "fromRoot" : null, found == null ? "found" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitDetectRemoteHostsParams> {
        @Override
        public GitDetectRemoteHostsParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitDetectRemoteHostsParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "fromRoot", "found");
            return new GitDetectRemoteHostsParams(WireJson.readProperty(context, tree, "cwd", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "fromRoot", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "found", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), $explicitNulls);
        }
    }
}

/**
 * The change made to a checkout file.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum GitDiffChangeType {
    /** The {@code added} variant. */
    ADDED("added"),
    /** The {@code modified} variant. */
    MODIFIED("modified"),
    /** The {@code deleted} variant. */
    DELETED("deleted"),
    /** The {@code renamed} variant. */
    RENAMED("renamed");

    private final String value;
    GitDiffChangeType(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static GitDiffChangeType fromValue(String value) {
        return WireJson.enumValue(values(), GitDiffChangeType::getValue, value, "GitDiffChangeType");
    }
}

/**
 * Working-tree changes to collect.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitDiffChangesParams.$NullableDeserializer.class)
record GitDiffChangesParams(
    /** Absolute working-tree directory. */
    @JsonProperty("cwd") String cwd,
    /** Omit whitespace-only changes. Defaults to false. */
    @JsonProperty("ignoreWhitespace") Boolean ignoreWhitespace,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitDiffChangesParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String cwd;
        private Boolean ignoreWhitespace;

        /**
         * Required, non-null {@code cwd}: Absolute working-tree directory.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Optional {@code ignoreWhitespace}: Omit whitespace-only changes. Defaults to false.
         */
        public Builder ignoreWhitespace(Boolean value) {
            this.ignoreWhitespace = WireJson.trackNull(this.$explicitNulls, "ignoreWhitespace", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitDiffChangesParams build() {
            return new GitDiffChangesParams(WireJson.required(cwd, "cwd"), ignoreWhitespace, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, ignoreWhitespace == null ? "ignoreWhitespace" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitDiffChangesParams> {
        @Override
        public GitDiffChangesParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitDiffChangesParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "ignoreWhitespace");
            return new GitDiffChangesParams(WireJson.readProperty(context, tree, "cwd", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "ignoreWhitespace", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), $explicitNulls);
        }
    }
}

/**
 * Changed files in a checkout.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitDiffChangesResult(
    /** Changes in repository order. */
    @JsonProperty("changes") List<GitDiffFileChange> changes
) {

    /** {@return a new builder requiring calls to {@code changes}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<GitDiffFileChange> changes;

        /**
         * Required, non-null {@code changes}: Changes in repository order.
         */
        public Builder changes(List<GitDiffFileChange> value) {
            this.changes = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitDiffChangesResult build() {
            return new GitDiffChangesResult(WireJson.required(changes, "changes"));
        }
    }
}

/**
 * One changed file and its bounded diff.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitDiffFileChange(
    /** Repository-relative file path. */
    @JsonProperty("path") String path,
    /** Unified diff. */
    @JsonProperty("diff") String diff,
    /** Change kind: added, modified, deleted, or renamed. */
    @JsonProperty("changeType") GitDiffChangeType changeType,
    /** Previous path for a rename. */
    @JsonProperty("oldPath") String oldPath,
    /** Whether the diff exceeds its size budget. */
    @JsonProperty("isTruncated") Boolean isTruncated
) {

    /** {@return a new builder requiring calls to {@code path, diff, changeType}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String path;
        private String diff;
        private GitDiffChangeType changeType;
        private String oldPath;
        private Boolean isTruncated;

        /**
         * Required, non-null {@code path}: Repository-relative file path.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Required, non-null {@code diff}: Unified diff.
         */
        public Builder diff(String value) {
            this.diff = value;
            return this;
        }

        /**
         * Required, non-null {@code changeType}: Change kind: added, modified, deleted, or renamed.
         */
        public Builder changeType(GitDiffChangeType value) {
            this.changeType = value;
            return this;
        }

        /**
         * Optional {@code oldPath}: Previous path for a rename.
         */
        public Builder oldPath(String value) {
            this.oldPath = value;
            return this;
        }

        /**
         * Optional {@code isTruncated}: Whether the diff exceeds its size budget.
         */
        public Builder isTruncated(Boolean value) {
            this.isTruncated = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitDiffFileChange build() {
            return new GitDiffFileChange(WireJson.required(path, "path"), WireJson.required(diff, "diff"), WireJson.required(changeType, "changeType"), oldPath, isTruncated);
        }
    }
}

/**
 * Parameters for an unstaged repository diff without a live model session.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitDiffParams(
    /** Absolute working directory. Changes cover its entire Git working tree. */
    @JsonProperty("cwd") String cwd,
    /** Ignore whitespace-only changes. Defaults to false. */
    @JsonProperty("ignoreWhitespace") Boolean ignoreWhitespace
) {

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;
        private Boolean ignoreWhitespace;

        /**
         * Required, non-null {@code cwd}: Absolute working directory. Changes cover its entire Git working tree.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Optional {@code ignoreWhitespace}: Ignore whitespace-only changes. Defaults to false.
         */
        public Builder ignoreWhitespace(Boolean value) {
            this.ignoreWhitespace = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitDiffParams build() {
            return new GitDiffParams(WireJson.required(cwd, "cwd"), ignoreWhitespace);
        }
    }
}

/**
 * Working-tree path a git query applies to.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitFindRootCheckedParams(
    /** Absolute path to a directory inside the git working tree to query. */
    @JsonProperty("cwd") String cwd
) {

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;

        /**
         * Required, non-null {@code cwd}: Absolute path to a directory inside the git working tree to query.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitFindRootCheckedParams build() {
            return new GitFindRootCheckedParams(WireJson.required(cwd, "cwd"));
        }
    }
}

/**
 * The directory and root-resolution policy for repository discovery.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitFindRootParams.$NullableDeserializer.class)
record GitFindRootParams(
    /** Absolute directory from which to discover the repository. */
    @JsonProperty("cwd") String cwd,
    /** Resolve a linked worktree to its main repository. Defaults to false. */
    @JsonProperty("resolveWorktrees") Boolean resolveWorktrees,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitFindRootParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String cwd;
        private Boolean resolveWorktrees;

        /**
         * Required, non-null {@code cwd}: Absolute directory from which to discover the repository.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Optional {@code resolveWorktrees}: Resolve a linked worktree to its main repository. Defaults to false.
         */
        public Builder resolveWorktrees(Boolean value) {
            this.resolveWorktrees = WireJson.trackNull(this.$explicitNulls, "resolveWorktrees", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitFindRootParams build() {
            return new GitFindRootParams(WireJson.required(cwd, "cwd"), resolveWorktrees, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, resolveWorktrees == null ? "resolveWorktrees" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitFindRootParams> {
        @Override
        public GitFindRootParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitFindRootParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "resolveWorktrees");
            return new GitFindRootParams(WireJson.readProperty(context, tree, "cwd", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "resolveWorktrees", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), $explicitNulls);
        }
    }
}

/**
 * Carry persisted trust from a repository root to a new worktree, without granting trust from a narrower subdirectory.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitInheritWorktreeTrustParams.$NullableDeserializer.class)
record GitInheritWorktreeTrustParams(
    /** Source checkout directory; resolved to the main repository root before the trust check. */
    @JsonProperty("source") String source,
    /** Destination worktree directory. */
    @JsonProperty("destination") String destination,
    /** Host configuration directory. Omission uses the normal configuration root. */
    @JsonProperty("configDir") String configDir,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitInheritWorktreeTrustParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code source, destination}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String source;
        private String destination;
        private String configDir;

        /**
         * Required, non-null {@code source}: Source checkout directory; resolved to the main repository root before the
         * trust check.
         */
        public Builder source(String value) {
            this.source = value;
            return this;
        }

        /**
         * Required, non-null {@code destination}: Destination worktree directory.
         */
        public Builder destination(String value) {
            this.destination = value;
            return this;
        }

        /**
         * Optional {@code configDir}: Host configuration directory. Omission uses the normal configuration root.
         */
        public Builder configDir(String value) {
            this.configDir = WireJson.trackNull(this.$explicitNulls, "configDir", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitInheritWorktreeTrustParams build() {
            return new GitInheritWorktreeTrustParams(WireJson.required(source, "source"), WireJson.required(destination, "destination"), configDir, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, configDir == null ? "configDir" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitInheritWorktreeTrustParams> {
        @Override
        public GitInheritWorktreeTrustParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitInheritWorktreeTrustParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "configDir");
            return new GitInheritWorktreeTrustParams(WireJson.readProperty(context, tree, "source", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "destination", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "configDir", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A branch in a local repository.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitIsValidBranchNameParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Branch name to check. */
    @JsonProperty("branch") String branch
) {

    /** {@return a new builder requiring calls to {@code gitRoot, branch}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String gitRoot;
        private String branch;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: Branch name to check.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitIsValidBranchNameParams build() {
            return new GitIsValidBranchNameParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(branch, "branch"));
        }
    }
}

/**
 * A worktree to receive checkout changes from the current HEAD.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitMoveWorktreeChangesParams.$NullableDeserializer.class)
record GitMoveWorktreeChangesParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Requested branch name. */
    @JsonProperty("branch") String branch,
    /** Permit a numeric suffix on branch collisions. */
    @JsonProperty("allowSuffix") Boolean allowSuffix,
    /** Worktree path template. Omission uses the normal sibling layout. */
    @JsonProperty("pathTemplate") String pathTemplate,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitMoveWorktreeChangesParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code gitRoot, branch, allowSuffix}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String gitRoot;
        private String branch;
        private Boolean allowSuffix;
        private String pathTemplate;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: Requested branch name.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /**
         * Required, non-null {@code allowSuffix}: Permit a numeric suffix on branch collisions.
         */
        public Builder allowSuffix(Boolean value) {
            this.allowSuffix = value;
            return this;
        }

        /**
         * Optional {@code pathTemplate}: Worktree path template. Omission uses the normal sibling layout.
         */
        public Builder pathTemplate(String value) {
            this.pathTemplate = WireJson.trackNull(this.$explicitNulls, "pathTemplate", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitMoveWorktreeChangesParams build() {
            return new GitMoveWorktreeChangesParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(branch, "branch"), WireJson.required(allowSuffix, "allowSuffix"), pathTemplate,
                    $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, pathTemplate == null ? "pathTemplate" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitMoveWorktreeChangesParams> {
        @Override
        public GitMoveWorktreeChangesParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitMoveWorktreeChangesParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "pathTemplate");
            return new GitMoveWorktreeChangesParams(WireJson.readProperty(context, tree, "gitRoot", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "branch", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "allowSuffix", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "pathTemplate", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A completed move or an actionable recovery message.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitMoveWorktreeResult.$NullableDeserializer.class)
record GitMoveWorktreeResult(
    /** Successful move, when present. */
    @JsonProperty("moved") GitMovedWorktree moved,
    /** Recovery instructions when the move failed. */
    @JsonProperty("failureMessage") String failureMessage,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitMoveWorktreeResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private GitMovedWorktree moved;
        private String failureMessage;

        /**
         * Optional {@code moved}: Successful move, when present.
         */
        public Builder moved(GitMovedWorktree value) {
            this.moved = WireJson.trackNull(this.$explicitNulls, "moved", value);
            return this;
        }

        /**
         * Optional {@code failureMessage}: Recovery instructions when the move failed.
         */
        public Builder failureMessage(String value) {
            this.failureMessage = WireJson.trackNull(this.$explicitNulls, "failureMessage", value);
            return this;
        }

        /** {@return a new record} */
        public GitMoveWorktreeResult build() {
            return new GitMoveWorktreeResult(moved, failureMessage, WireJson.explicitNulls($explicitNulls::contains, "moved", "failureMessage"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, moved == null ? "moved" : null, failureMessage == null ? "failureMessage" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitMoveWorktreeResult> {
        @Override
        public GitMoveWorktreeResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitMoveWorktreeResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "moved", "failureMessage");
            return new GitMoveWorktreeResult(WireJson.readProperty(context, tree, "moved", new com.fasterxml.jackson.core.type.TypeReference<GitMovedWorktree>() {}), WireJson.readProperty(context, tree, "failureMessage", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A worktree with restored local changes.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitMovedWorktree(
    /** Destination directory. */
    @JsonProperty("path") String path,
    /** Actual branch name. */
    @JsonProperty("branch") String branch,
    /** Whether changes moved. */
    @JsonProperty("movedChanges") Boolean movedChanges,
    /** Submodules whose local changes remain in the source checkout. */
    @JsonProperty("leftBehindSubmodules") List<String> leftBehindSubmodules,
    /** Untracked nested repositories that remain in the source checkout. */
    @JsonProperty("leftBehindRepositories") List<String> leftBehindRepositories
) {

    /**
     * {@return a new builder requiring calls to {@code path, branch, movedChanges, leftBehindSubmodules,
     * leftBehindRepositories}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String path;
        private String branch;
        private Boolean movedChanges;
        private List<String> leftBehindSubmodules;
        private List<String> leftBehindRepositories;

        /**
         * Required, non-null {@code path}: Destination directory.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: Actual branch name.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /**
         * Required, non-null {@code movedChanges}: Whether changes moved.
         */
        public Builder movedChanges(Boolean value) {
            this.movedChanges = value;
            return this;
        }

        /**
         * Required, non-null {@code leftBehindSubmodules}: Submodules whose local changes remain in the source
         * checkout.
         */
        public Builder leftBehindSubmodules(List<String> value) {
            this.leftBehindSubmodules = value;
            return this;
        }

        /**
         * Required, non-null {@code leftBehindRepositories}: Untracked nested repositories that remain in the source
         * checkout.
         */
        public Builder leftBehindRepositories(List<String> value) {
            this.leftBehindRepositories = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitMovedWorktree build() {
            return new GitMovedWorktree(WireJson.required(path, "path"), WireJson.required(branch, "branch"), WireJson.required(movedChanges, "movedChanges"),
                    WireJson.required(leftBehindSubmodules, "leftBehindSubmodules"), WireJson.required(leftBehindRepositories, "leftBehindRepositories"));
        }
    }
}

/**
 * A Git value, or null when the requested identity does not exist.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitOptionalStringResult.$NullableDeserializer.class)
record GitOptionalStringResult(
    /** The resolved value. Null represents an absent root or branch identity. */
    @JsonProperty("value") String value,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitOptionalStringResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String value;

        /**
         * Optional {@code value}: The resolved value. Null represents an absent root or branch identity.
         */
        public Builder value(String value) {
            this.value = WireJson.trackNull(this.$explicitNulls, "value", value);
            return this;
        }

        /** {@return a new record} */
        public GitOptionalStringResult build() {
            return new GitOptionalStringResult(value, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, value == null ? "value" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitOptionalStringResult> {
        @Override
        public GitOptionalStringResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitOptionalStringResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "value");
            return new GitOptionalStringResult(WireJson.readProperty(context, tree, "value", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * A created or reused worktree.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitPreparedWorktree(
    /** Worktree directory. */
    @JsonProperty("path") String path,
    /** Actual branch name. */
    @JsonProperty("branch") String branch,
    /** Whether an existing worktree was reused. */
    @JsonProperty("reused") Boolean reused
) {

    /** {@return a new builder requiring calls to {@code path, branch, reused}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String path;
        private String branch;
        private Boolean reused;

        /**
         * Required, non-null {@code path}: Worktree directory.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: Actual branch name.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /**
         * Required, non-null {@code reused}: Whether an existing worktree was reused.
         */
        public Builder reused(Boolean value) {
            this.reused = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitPreparedWorktree build() {
            return new GitPreparedWorktree(WireJson.required(path, "path"), WireJson.required(branch, "branch"), WireJson.required(reused, "reused"));
        }
    }
}

/**
 * Read a file from the HEAD tree, without changing the checkout.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitReadHeadFileParams(
    /** Absolute checkout directory. */
    @JsonProperty("cwd") String cwd,
    /** Repository-relative file path. */
    @JsonProperty("path") String path
) {

    /** {@return a new builder requiring calls to {@code cwd, path}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;
        private String path;

        /**
         * Required, non-null {@code cwd}: Absolute checkout directory.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Required, non-null {@code path}: Repository-relative file path.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitReadHeadFileParams build() {
            return new GitReadHeadFileParams(WireJson.required(cwd, "cwd"), WireJson.required(path, "path"));
        }
    }
}

/**
 * Known forge hosts reachable through repository remotes.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitRemoteHostDetection.$NullableDeserializer.class)
record GitRemoteHostDetection(
    /** Whether a remote points to Azure DevOps. */
    @JsonProperty("hasAzureDevOps") Boolean hasAzureDevOps,
    /** The Azure DevOps URL, when present. */
    @JsonProperty("azureDevOpsUrl") String azureDevOpsUrl,
    /** Whether a remote points to GitHub. */
    @JsonProperty("hasGitHub") Boolean hasGitHub,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitRemoteHostDetection { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code hasAzureDevOps, hasGitHub}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private Boolean hasAzureDevOps;
        private String azureDevOpsUrl;
        private Boolean hasGitHub;

        /**
         * Required, non-null {@code hasAzureDevOps}: Whether a remote points to Azure DevOps.
         */
        public Builder hasAzureDevOps(Boolean value) {
            this.hasAzureDevOps = value;
            return this;
        }

        /**
         * Optional {@code azureDevOpsUrl}: The Azure DevOps URL, when present.
         */
        public Builder azureDevOpsUrl(String value) {
            this.azureDevOpsUrl = WireJson.trackNull(this.$explicitNulls, "azureDevOpsUrl", value);
            return this;
        }

        /**
         * Required, non-null {@code hasGitHub}: Whether a remote points to GitHub.
         */
        public Builder hasGitHub(Boolean value) {
            this.hasGitHub = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitRemoteHostDetection build() {
            return new GitRemoteHostDetection(WireJson.required(hasAzureDevOps, "hasAzureDevOps"), azureDevOpsUrl, WireJson.required(hasGitHub, "hasGitHub"), $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, azureDevOpsUrl == null ? "azureDevOpsUrl" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitRemoteHostDetection> {
        @Override
        public GitRemoteHostDetection deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitRemoteHostDetection.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "azureDevOpsUrl");
            return new GitRemoteHostDetection(WireJson.readProperty(context, tree, "hasAzureDevOps", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "azureDevOpsUrl", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "hasGitHub", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), $explicitNulls);
        }
    }
}

/**
 * A GitHub repository one of a working tree's remotes points at.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitRemoteRepository(
    /** Account or organization owning the repository. */
    @JsonProperty("owner") String owner,
    /** Repository name, without the owner. */
    @JsonProperty("name") String name,
    /** GitHub host serving the repository, which is not `github.com` for a GitHub Enterprise remote. */
    @JsonProperty("host") String host,
    /** Name of the first remote that produced this distinct repository entry, such as `origin` or `upstream`. */
    @JsonProperty("remoteName") String remoteName
) {

    /** {@return a new builder requiring calls to {@code owner, name, host, remoteName}} */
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
        private String remoteName;

        /**
         * Required, non-null {@code owner}: Account or organization owning the repository.
         */
        public Builder owner(String value) {
            this.owner = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Repository name, without the owner.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required, non-null {@code host}: GitHub host serving the repository, which is not `github.com` for a GitHub
         * Enterprise remote.
         */
        public Builder host(String value) {
            this.host = value;
            return this;
        }

        /**
         * Required, non-null {@code remoteName}: Name of the first remote that produced this distinct repository entry,
         * such as `origin` or `upstream`.
         */
        public Builder remoteName(String value) {
            this.remoteName = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitRemoteRepository build() {
            return new GitRemoteRepository(WireJson.required(owner, "owner"), WireJson.required(name, "name"), WireJson.required(host, "host"), WireJson.required(remoteName, "remoteName"));
        }
    }
}

/**
 * Repository and optional remote whose default branch to resolve.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitRemoteUrlParams.$NullableDeserializer.class)
record GitRemoteUrlParams(
    /** Absolute working-tree directory. */
    @JsonProperty("cwd") String cwd,
    /** Remote name. Omission selects the helper's normal remote. */
    @JsonProperty("remote") String remote,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitRemoteUrlParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String cwd;
        private String remote;

        /**
         * Required, non-null {@code cwd}: Absolute working-tree directory.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Optional {@code remote}: Remote name. Omission selects the helper's normal remote.
         */
        public Builder remote(String value) {
            this.remote = WireJson.trackNull(this.$explicitNulls, "remote", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitRemoteUrlParams build() {
            return new GitRemoteUrlParams(WireJson.required(cwd, "cwd"), remote, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, remote == null ? "remote" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitRemoteUrlParams> {
        @Override
        public GitRemoteUrlParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitRemoteUrlParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "remote");
            return new GitRemoteUrlParams(WireJson.readProperty(context, tree, "cwd", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "remote", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Working-tree path a git query applies to.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitRemotesParams(
    /** Absolute path to a directory inside the git working tree to query. */
    @JsonProperty("cwd") String cwd
) {

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;

        /**
         * Required, non-null {@code cwd}: Absolute path to a directory inside the git working tree to query.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitRemotesParams build() {
            return new GitRemotesParams(WireJson.required(cwd, "cwd"));
        }
    }
}

/**
 * The remote names configured in a checkout.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitRemotesResult(
    /** Remote names in Git's order. */
    @JsonProperty("remotes") List<String> remotes
) {

    /** {@return a new builder requiring calls to {@code remotes}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<String> remotes;

        /**
         * Required, non-null {@code remotes}: Remote names in Git's order.
         */
        public Builder remotes(List<String> value) {
            this.remotes = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitRemotesResult build() {
            return new GitRemotesResult(WireJson.required(remotes, "remotes"));
        }
    }
}

/**
 * Repository identity and forge host.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitRepoIdentifierInfo(
    /** Repository identifier. */
    @JsonProperty("identifier") String identifier,
    /** Forge type: github or ado. */
    @JsonProperty("hostType") SessionWorkingDirectoryContextHostType hostType,
    /** Forge host. */
    @JsonProperty("host") String host
) {

    /** {@return a new builder requiring calls to {@code identifier, hostType, host}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String identifier;
        private SessionWorkingDirectoryContextHostType hostType;
        private String host;

        /**
         * Required, non-null {@code identifier}: Repository identifier.
         */
        public Builder identifier(String value) {
            this.identifier = value;
            return this;
        }

        /**
         * Required, non-null {@code hostType}: Forge type: github or ado.
         */
        public Builder hostType(SessionWorkingDirectoryContextHostType value) {
            this.hostType = value;
            return this;
        }

        /**
         * Required, non-null {@code host}: Forge host.
         */
        public Builder host(String value) {
            this.host = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitRepoIdentifierInfo build() {
            return new GitRepoIdentifierInfo(WireJson.required(identifier, "identifier"), WireJson.required(hostType, "hostType"), WireJson.required(host, "host"));
        }
    }
}

/**
 * Repository identity, or null when no supported forge is configured.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitRepoIdentifierResult.$NullableDeserializer.class)
record GitRepoIdentifierResult(
    /** The detected repository. */
    @JsonProperty("repository") GitRepoIdentifierInfo repository,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitRepoIdentifierResult { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private GitRepoIdentifierInfo repository;

        /**
         * Optional {@code repository}: The detected repository.
         */
        public Builder repository(GitRepoIdentifierInfo value) {
            this.repository = WireJson.trackNull(this.$explicitNulls, "repository", value);
            return this;
        }

        /** {@return a new record} */
        public GitRepoIdentifierResult build() {
            return new GitRepoIdentifierResult(repository, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, repository == null ? "repository" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitRepoIdentifierResult> {
        @Override
        public GitRepoIdentifierResult deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitRepoIdentifierResult.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "repository");
            return new GitRepoIdentifierResult(WireJson.readProperty(context, tree, "repository", new com.fasterxml.jackson.core.type.TypeReference<GitRepoIdentifierInfo>() {}), $explicitNulls);
        }
    }
}

/**
 * Git working tree whose GitHub remotes should be listed.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitReposFromRemotesParams(
    /** Absolute path to the root of the git working tree. */
    @JsonProperty("gitRoot") String gitRoot
) {

    /** {@return a new builder requiring calls to {@code gitRoot}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String gitRoot;

        /**
         * Required, non-null {@code gitRoot}: Absolute path to the root of the git working tree.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitReposFromRemotesParams build() {
            return new GitReposFromRemotesParams(WireJson.required(gitRoot, "gitRoot"));
        }
    }
}

/**
 * The GitHub repositories a working tree's remotes point at.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitReposFromRemotesResult(
    /** One entry per distinct GitHub repository, in the order git reports the first remote for each repository. Empty when no remote points at a GitHub host, which a caller should read as `not connected to GitHub`. Failing to read the remotes is an error, not an empty list. */
    @JsonProperty("repositories") List<GitRemoteRepository> repositories
) {

    /** {@return a new builder requiring calls to {@code repositories}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<GitRemoteRepository> repositories;

        /**
         * Required, non-null {@code repositories}: One entry per distinct GitHub repository, in the order git reports
         * the first remote for each repository. Empty when no remote points at a GitHub host, which a caller should
         * read as `not connected to GitHub`. Failing to read the remotes is an error, not an empty list.
         */
        public Builder repositories(List<GitRemoteRepository> value) {
            this.repositories = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitReposFromRemotesResult build() {
            return new GitReposFromRemotesResult(WireJson.required(repositories, "repositories"));
        }
    }
}

/**
 * Working-tree path a git query applies to.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitRepositoryIdentifierParams(
    /** Absolute path to a directory inside the git working tree to query. */
    @JsonProperty("cwd") String cwd
) {

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String cwd;

        /**
         * Required, non-null {@code cwd}: Absolute path to a directory inside the git working tree to query.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitRepositoryIdentifierParams build() {
            return new GitRepositoryIdentifierParams(WireJson.required(cwd, "cwd"));
        }
    }
}

/**
 * Repository discovery, including the explicit not-found result.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitRootResult(
    /** Root path, or the resolver's empty path when no repository exists. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Whether the directory belongs to a repository. */
    @JsonProperty("found") Boolean found
) {

    /** {@return a new builder requiring calls to {@code gitRoot, found}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String gitRoot;
        private Boolean found;

        /**
         * Required, non-null {@code gitRoot}: Root path, or the resolver's empty path when no repository exists.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code found}: Whether the directory belongs to a repository.
         */
        public Builder found(Boolean value) {
            this.found = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitRootResult build() {
            return new GitRootResult(WireJson.required(gitRoot, "gitRoot"), WireJson.required(found, "found"));
        }
    }
}

/**
 * A textual result of a Git operation.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitStringResult(
    /** The operation's text. */
    @JsonProperty("value") String value
) {

    /** {@return a new builder requiring calls to {@code value}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String value;

        /**
         * Required, non-null {@code value}: The operation's text.
         */
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitStringResult build() {
            return new GitStringResult(WireJson.required(value, "value"));
        }
    }
}

/**
 * A branch in a local repository.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitSwitchBranchParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Branch name to check. */
    @JsonProperty("branch") String branch
) {

    /** {@return a new builder requiring calls to {@code gitRoot, branch}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String gitRoot;
        private String branch;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code branch}: Branch name to check.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitSwitchBranchParams build() {
            return new GitSwitchBranchParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(branch, "branch"));
        }
    }
}

/**
 * Directory context with optional expensive branch and base probes.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitWorkingDirectoryContextParams.$NullableDeserializer.class)
record GitWorkingDirectoryContextParams(
    /** Absolute working-tree directory. */
    @JsonProperty("cwd") String cwd,
    /** Include the default branch. Defaults to false. */
    @JsonProperty("includeDefaultBranch") Boolean includeDefaultBranch,
    /** Include merge-base probes. Defaults to true; false supports fast startup. */
    @JsonProperty("includeBaseCommit") Boolean includeBaseCommit,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitWorkingDirectoryContextParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String cwd;
        private Boolean includeDefaultBranch;
        private Boolean includeBaseCommit;

        /**
         * Required, non-null {@code cwd}: Absolute working-tree directory.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Optional {@code includeDefaultBranch}: Include the default branch. Defaults to false.
         */
        public Builder includeDefaultBranch(Boolean value) {
            this.includeDefaultBranch = WireJson.trackNull(this.$explicitNulls, "includeDefaultBranch", value);
            return this;
        }

        /**
         * Optional {@code includeBaseCommit}: Include merge-base probes. Defaults to true; false supports fast startup.
         */
        public Builder includeBaseCommit(Boolean value) {
            this.includeBaseCommit = WireJson.trackNull(this.$explicitNulls, "includeBaseCommit", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitWorkingDirectoryContextParams build() {
            return new GitWorkingDirectoryContextParams(WireJson.required(cwd, "cwd"), includeDefaultBranch, includeBaseCommit,
                    WireJson.explicitNulls($explicitNulls::contains, "includeDefaultBranch", "includeBaseCommit"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, includeDefaultBranch == null ? "includeDefaultBranch" : null, includeBaseCommit == null ? "includeBaseCommit" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitWorkingDirectoryContextParams> {
        @Override
        public GitWorkingDirectoryContextParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitWorkingDirectoryContextParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "includeDefaultBranch", "includeBaseCommit");
            return new GitWorkingDirectoryContextParams(WireJson.readProperty(context, tree, "cwd", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "includeDefaultBranch", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "includeBaseCommit", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), $explicitNulls);
        }
    }
}

/**
 * Tracked and untracked changes in a checkout.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitWorkingTreeStatus(
    /** Whether tracked files have unstaged changes. */
    @JsonProperty("hasUnstagedChanges") Boolean hasUnstagedChanges,
    /** Whether the index has staged changes. */
    @JsonProperty("hasStagedChanges") Boolean hasStagedChanges,
    /** Whether untracked files exist. */
    @JsonProperty("hasUntrackedFiles") Boolean hasUntrackedFiles
) {

    /** {@return a new builder requiring calls to {@code hasUnstagedChanges, hasStagedChanges, hasUntrackedFiles}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean hasUnstagedChanges;
        private Boolean hasStagedChanges;
        private Boolean hasUntrackedFiles;

        /**
         * Required, non-null {@code hasUnstagedChanges}: Whether tracked files have unstaged changes.
         */
        public Builder hasUnstagedChanges(Boolean value) {
            this.hasUnstagedChanges = value;
            return this;
        }

        /**
         * Required, non-null {@code hasStagedChanges}: Whether the index has staged changes.
         */
        public Builder hasStagedChanges(Boolean value) {
            this.hasStagedChanges = value;
            return this;
        }

        /**
         * Required, non-null {@code hasUntrackedFiles}: Whether untracked files exist.
         */
        public Builder hasUntrackedFiles(Boolean value) {
            this.hasUntrackedFiles = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitWorkingTreeStatus build() {
            return new GitWorkingTreeStatus(WireJson.required(hasUnstagedChanges, "hasUnstagedChanges"), WireJson.required(hasStagedChanges, "hasStagedChanges"),
                    WireJson.required(hasUntrackedFiles, "hasUntrackedFiles"));
        }
    }
}

/**
 * Working-tree status and explicit failure policy.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitWorkingTreeStatusParams.$NullableDeserializer.class)
record GitWorkingTreeStatusParams(
    /** Absolute working-tree directory. */
    @JsonProperty("cwd") String cwd,
    /** Return a clean status on failure. Defaults to false, which propagates errors. */
    @JsonProperty("fallbackToClean") Boolean fallbackToClean,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitWorkingTreeStatusParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code cwd}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String cwd;
        private Boolean fallbackToClean;

        /**
         * Required, non-null {@code cwd}: Absolute working-tree directory.
         */
        public Builder cwd(String value) {
            this.cwd = value;
            return this;
        }

        /**
         * Optional {@code fallbackToClean}: Return a clean status on failure. Defaults to false, which propagates
         * errors.
         */
        public Builder fallbackToClean(Boolean value) {
            this.fallbackToClean = WireJson.trackNull(this.$explicitNulls, "fallbackToClean", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitWorkingTreeStatusParams build() {
            return new GitWorkingTreeStatusParams(WireJson.required(cwd, "cwd"), fallbackToClean, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, fallbackToClean == null ? "fallbackToClean" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitWorkingTreeStatusParams> {
        @Override
        public GitWorkingTreeStatusParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitWorkingTreeStatusParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "fallbackToClean");
            return new GitWorkingTreeStatusParams(WireJson.readProperty(context, tree, "cwd", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "fallbackToClean", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), $explicitNulls);
        }
    }
}

/**
 * Checkout changes to summarize.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record GitWorktreeChangeSummaryParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Maximum number of files to include. */
    @JsonProperty("maxFiles") Long maxFiles
) {

    /** {@return a new builder requiring calls to {@code gitRoot, maxFiles}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String gitRoot;
        private Long maxFiles;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code maxFiles}: Maximum number of files to include.
         */
        public Builder maxFiles(Long value) {
            this.maxFiles = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitWorktreeChangeSummaryParams build() {
            return new GitWorktreeChangeSummaryParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(maxFiles, "maxFiles"));
        }
    }
}

/**
 * A named worktree to create, reuse, or check for collisions.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = GitWorktreeNameAvailableParams.$NullableDeserializer.class)
record GitWorktreeNameAvailableParams(
    /** Absolute repository root. */
    @JsonProperty("gitRoot") String gitRoot,
    /** Worktree branch name. */
    @JsonProperty("name") String name,
    /** Base ref. Omission resolves the default branch with a HEAD fallback. */
    @JsonProperty("baseRef") String baseRef,
    /** Worktree path template. */
    @JsonProperty("pathTemplate") String pathTemplate,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    GitWorktreeNameAvailableParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code gitRoot, name}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String gitRoot;
        private String name;
        private String baseRef;
        private String pathTemplate;

        /**
         * Required, non-null {@code gitRoot}: Absolute repository root.
         */
        public Builder gitRoot(String value) {
            this.gitRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Worktree branch name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Optional {@code baseRef}: Base ref. Omission resolves the default branch with a HEAD fallback.
         */
        public Builder baseRef(String value) {
            this.baseRef = WireJson.trackNull(this.$explicitNulls, "baseRef", value);
            return this;
        }

        /**
         * Optional {@code pathTemplate}: Worktree path template.
         */
        public Builder pathTemplate(String value) {
            this.pathTemplate = WireJson.trackNull(this.$explicitNulls, "pathTemplate", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public GitWorktreeNameAvailableParams build() {
            return new GitWorktreeNameAvailableParams(WireJson.required(gitRoot, "gitRoot"), WireJson.required(name, "name"), baseRef, pathTemplate,
                    WireJson.explicitNulls($explicitNulls::contains, "baseRef", "pathTemplate"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, baseRef == null ? "baseRef" : null, pathTemplate == null ? "pathTemplate" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<GitWorktreeNameAvailableParams> {
        @Override
        public GitWorktreeNameAvailableParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, GitWorktreeNameAvailableParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "baseRef", "pathTemplate");
            return new GitWorktreeNameAvailableParams(WireJson.readProperty(context, tree, "gitRoot", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "name", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "baseRef", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "pathTemplate", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}
