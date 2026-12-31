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
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code sessions.forgeProposals} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerSessionsForgeProposalsApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerSessionsForgeProposalsApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Reads a Forge proposal's before-generation capture from the canonical store owned by the configured runtime host. The request cannot select a database.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ForgeProposalWorkspaceBeforeResult> workspaceBefore(SessionsForgeProposalsWorkspaceBeforeParams params) {
        return caller.invoke("sessions.forgeProposals.workspaceBefore", params, ForgeProposalWorkspaceBeforeResult.class);
    }

    /**
     * Reconciles a generated artifact with canonical Forge proposals. Reuses a ready or reviewing fingerprint, completes an eligible generation, or creates and completes an on-demand generation. Existing store transitions retain their transaction and persisted compatibility semantics. SDK skill-review clients can use the same canonical lifecycle without implementing another store.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ForgeProposalReconcileResult> reconcile(SessionsForgeProposalsReconcileParams params) {
        return caller.invoke("sessions.forgeProposals.reconcile", params, ForgeProposalReconcileResult.class);
    }

    /**
     * Marks stale generating proposals failed in the configured canonical store. The runtime clock and existing store transition own the cutoff and persisted update.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ForgeProposalFailStaleResult> failStale(SessionsForgeProposalsFailStaleParams params) {
        return caller.invoke("sessions.forgeProposals.failStale", params, ForgeProposalFailStaleResult.class);
    }

    /**
     * Reads a Forge proposal's exact binary before-generation capture from the canonical store owned by the configured runtime host. The request cannot select a database.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ForgeProposalBinaryBeforeResult> binaryBefore(SessionsForgeProposalsBinaryBeforeParams params) {
        return caller.invoke("sessions.forgeProposals.binaryBefore", params, ForgeProposalBinaryBeforeResult.class);
    }

    /**
     * Lists Forge proposals in one repository and branch scope from the configured canonical store, most recently updated first. The request cannot select a database.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ForgeProposalListResult> list(SessionsForgeProposalsListParams params) {
        return caller.invoke("sessions.forgeProposals.list", params, ForgeProposalListResult.class);
    }

    /**
     * Starts a Forge proposal generation in the configured canonical store. The runtime assigns the identifier and creation time, and supersedes generating, ready and reviewing proposals in the same scope in one transaction.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ForgeProposalBeginResult> begin(SessionsForgeProposalsBeginParams params) {
        return caller.invoke("sessions.forgeProposals.begin", params, ForgeProposalBeginResult.class);
    }

    /**
     * Moves a Forge proposal to another status in the configured canonical store when its current status is expected. The runtime clock sets the update time, and a terminal status clears the exact binary capture.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ForgeProposalTransitionResult> transition(SessionsForgeProposalsTransitionParams params) {
        return caller.invoke("sessions.forgeProposals.transition", params, ForgeProposalTransitionResult.class);
    }

}

/**
 * Generating proposal created by the runtime.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalBeginResult(
    /** New proposal in the generating state, with its runtime-assigned identifier. */
    @JsonProperty("proposal") ForgeProposalRecord proposal
) {

    /** {@return a new builder requiring calls to {@code proposal}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private ForgeProposalRecord proposal;

        /**
         * Required, non-null {@code proposal}: New proposal in the generating state, with its runtime-assigned
         * identifier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder proposal(ForgeProposalRecord value) {
            this.proposal = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ForgeProposalBeginResult build() {
            return new ForgeProposalBeginResult(WireJson.required(proposal, "proposal"));
        }
    }
}

/**
 * Exact binary before-generation capture of one proposal.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalBinaryBeforeResult(
    /** Path-to-base64 capture. Absent when the proposal has no exact capture; an empty map still
marks an exact capture. */
    @JsonProperty("contents") Map<String, String> contents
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
        private Map<String, String> contents;

        /**
         * Optional {@code contents}: Path-to-base64 capture. Absent when the proposal has no exact capture; an empty
         * map still marks an exact capture.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder contents(Map<String, String> value) {
            this.contents = value;
            return this;
        }

        /** {@return a new record} */
        public ForgeProposalBinaryBeforeResult build() {
            return new ForgeProposalBinaryBeforeResult(contents);
        }
    }
}

/**
 * Existing persisted file-change classification.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum ForgeProposalChangeType {
    /** The {@code added} variant. */
    ADDED("added"),
    /** The {@code modified} variant. */
    MODIFIED("modified"),
    /** The {@code deleted} variant. */
    DELETED("deleted"),
    /** The {@code renamed} variant. */
    RENAMED("renamed");

    private final String value;
    ForgeProposalChangeType(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static ForgeProposalChangeType fromValue(String value) {
        return WireJson.enumValue(values(), ForgeProposalChangeType::getValue, value, "ForgeProposalChangeType");
    }
}

/**
 * Number of generations that the canonical store marked failed.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalFailStaleResult(
    /** Number of changed proposal rows. */
    @JsonProperty("count") Long count
) {

    /** {@return a new builder requiring calls to {@code count}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Long count;

        /**
         * Required, non-null {@code count}: Number of changed proposal rows.
         */
        public Builder count(Long value) {
            this.count = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ForgeProposalFailStaleResult build() {
            return new ForgeProposalFailStaleResult(WireJson.required(count, "count"));
        }
    }
}

/**
 * Canonical Forge proposals in one scope.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalListResult(
    /** Matching proposals, most recently updated first. */
    @JsonProperty("proposals") List<ForgeProposalRecord> proposals
) {

    /** {@return a new builder requiring calls to {@code proposals}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private List<ForgeProposalRecord> proposals;

        /**
         * Required, non-null {@code proposals}: Matching proposals, most recently updated first.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder proposals(List<ForgeProposalRecord> value) {
            this.proposals = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ForgeProposalListResult build() {
            return new ForgeProposalListResult(WireJson.required(proposals, "proposals"));
        }
    }
}

/**
 * Existing persisted restoration metadata for one proposal file.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = ForgeProposalManifestEntry.$NullableDeserializer.class)
record ForgeProposalManifestEntry(
    /** Path in the proposal's working tree. */
    @JsonProperty("path") String path,
    /** Original path of a renamed file. */
    @JsonProperty("old_path") String oldPath,
    /** File-change classification. */
    @JsonProperty("change_type") ForgeProposalChangeType changeType,
    /** Content hash before generation; null means that no file existed. */
    @JsonProperty("before_hash") String beforeHash,
    /** Expected content hash after generation; null means deletion. */
    @JsonProperty("after_hash") String afterHash,
    /** Captured content before generation. Absence remains distinct from explicit null. */
    @JsonProperty("before_content") String beforeContent,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    ForgeProposalManifestEntry { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code path, changeType}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String path;
        private String oldPath;
        private ForgeProposalChangeType changeType;
        private String beforeHash;
        private String afterHash;
        private String beforeContent;

        /**
         * Required, non-null {@code path}: Path in the proposal's working tree.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Optional {@code old_path}: Original path of a renamed file.
         */
        public Builder oldPath(String value) {
            this.oldPath = value;
            return this;
        }

        /**
         * Required, non-null {@code change_type}: File-change classification.
         */
        public Builder changeType(ForgeProposalChangeType value) {
            this.changeType = value;
            return this;
        }

        /**
         * Optional {@code before_hash}: Content hash before generation; null means that no file existed.
         */
        public Builder beforeHash(String value) {
            this.beforeHash = WireJson.trackNull(this.$explicitNulls, "before_hash", value);
            return this;
        }

        /**
         * Optional {@code after_hash}: Expected content hash after generation; null means deletion.
         */
        public Builder afterHash(String value) {
            this.afterHash = WireJson.trackNull(this.$explicitNulls, "after_hash", value);
            return this;
        }

        /**
         * Optional {@code before_content}: Captured content before generation. Absence remains distinct from explicit
         * null.
         */
        public Builder beforeContent(String value) {
            this.beforeContent = WireJson.trackNull(this.$explicitNulls, "before_content", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ForgeProposalManifestEntry build() {
            return new ForgeProposalManifestEntry(WireJson.required(path, "path"), oldPath, WireJson.required(changeType, "change_type"), beforeHash, afterHash, beforeContent,
                    WireJson.explicitNulls($explicitNulls::contains, "before_hash", "after_hash", "before_content"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, beforeHash == null ? "before_hash" : null, afterHash == null ? "after_hash" : null, beforeContent == null ? "before_content" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<ForgeProposalManifestEntry> {
        @Override
        public ForgeProposalManifestEntry deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, ForgeProposalManifestEntry.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "before_hash", "after_hash", "before_content");
            return new ForgeProposalManifestEntry(WireJson.readProperty(context, tree, "path", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "old_path", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "change_type", new com.fasterxml.jackson.core.type.TypeReference<ForgeProposalChangeType>() {}), WireJson.readProperty(context, tree, "before_hash", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "after_hash", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "before_content", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), $explicitNulls);
        }
    }
}

/**
 * Existing ready proposal or completed generation; null for an ineligible automatic generation.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalReconcileResult(
    /** Canonical proposal selected or completed by reconciliation. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("proposal") ForgeProposalRecord proposal
) {

    /** {@return a new builder requiring calls to {@code proposal}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private ForgeProposalRecord proposal;
        private boolean $presence0;

        /**
         * Must call this setter for {@code proposal}, even if null: Canonical proposal selected or completed by
         * reconciliation.
         */
        public Builder proposal(ForgeProposalRecord value) {
            this.proposal = value;
            this.$presence0 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public ForgeProposalReconcileResult build() {
            return new ForgeProposalReconcileResult(WireJson.required(proposal, "proposal", $presence0));
        }
    }
}

/**
 * Canonical Forge proposal with the unchanged persisted field names.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalRecord(
    /** Proposal identifier assigned at generation admission. */
    @JsonProperty("id") String id,
    /** Repository owner when known. */
    @JsonProperty("repo_owner") String repoOwner,
    /** Repository name when known. */
    @JsonProperty("repo_name") String repoName,
    /** Working tree root in persisted path format. */
    @JsonProperty("git_root_path") String gitRootPath,
    /** Proposal branch. */
    @JsonProperty("branch_name") String branchName,
    /** Original generation trigger. */
    @JsonProperty("trigger_mode") ForgeProposalTriggerMode triggerMode,
    /** Existing persisted proposal state. */
    @JsonProperty("status") ForgeProposalStatus status,
    /** Content-addressed proposal identity. */
    @JsonProperty("fingerprint") String fingerprint,
    /** Ordered restoration metadata. */
    @JsonProperty("manifest") List<ForgeProposalManifestEntry> manifest,
    /** File-change counts when generation produced them. */
    @JsonProperty("summary") ForgeProposalSummary summary,
    /** Replacement proposal identifier. */
    @JsonProperty("superseded_by") String supersededBy,
    /** Existing failure classification. */
    @JsonProperty("failure_reason") String failureReason,
    /** Creation time in ISO 8601 format. */
    @JsonProperty("created_at") String createdAt,
    /** Last transition time in ISO 8601 format. */
    @JsonProperty("updated_at") String updatedAt
) {

    /**
     * {@return a new builder requiring calls to {@code id, gitRootPath, branchName, triggerMode, status, manifest,
     * createdAt, updatedAt}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String id;
        private String repoOwner;
        private String repoName;
        private String gitRootPath;
        private String branchName;
        private ForgeProposalTriggerMode triggerMode;
        private ForgeProposalStatus status;
        private String fingerprint;
        private List<ForgeProposalManifestEntry> manifest;
        private ForgeProposalSummary summary;
        private String supersededBy;
        private String failureReason;
        private String createdAt;
        private String updatedAt;

        /**
         * Required, non-null {@code id}: Proposal identifier assigned at generation admission.
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Optional {@code repo_owner}: Repository owner when known.
         */
        public Builder repoOwner(String value) {
            this.repoOwner = value;
            return this;
        }

        /**
         * Optional {@code repo_name}: Repository name when known.
         */
        public Builder repoName(String value) {
            this.repoName = value;
            return this;
        }

        /**
         * Required, non-null {@code git_root_path}: Working tree root in persisted path format.
         */
        public Builder gitRootPath(String value) {
            this.gitRootPath = value;
            return this;
        }

        /**
         * Required, non-null {@code branch_name}: Proposal branch.
         */
        public Builder branchName(String value) {
            this.branchName = value;
            return this;
        }

        /**
         * Required, non-null {@code trigger_mode}: Original generation trigger.
         */
        public Builder triggerMode(ForgeProposalTriggerMode value) {
            this.triggerMode = value;
            return this;
        }

        /**
         * Required, non-null {@code status}: Existing persisted proposal state.
         */
        public Builder status(ForgeProposalStatus value) {
            this.status = value;
            return this;
        }

        /**
         * Optional {@code fingerprint}: Content-addressed proposal identity.
         */
        public Builder fingerprint(String value) {
            this.fingerprint = value;
            return this;
        }

        /**
         * Required, non-null {@code manifest}: Ordered restoration metadata.
         */
        public Builder manifest(List<ForgeProposalManifestEntry> value) {
            this.manifest = value;
            return this;
        }

        /**
         * Optional {@code summary}: File-change counts when generation produced them.
         */
        public Builder summary(ForgeProposalSummary value) {
            this.summary = value;
            return this;
        }

        /**
         * Optional {@code superseded_by}: Replacement proposal identifier.
         */
        public Builder supersededBy(String value) {
            this.supersededBy = value;
            return this;
        }

        /**
         * Optional {@code failure_reason}: Existing failure classification.
         */
        public Builder failureReason(String value) {
            this.failureReason = value;
            return this;
        }

        /**
         * Required, non-null {@code created_at}: Creation time in ISO 8601 format.
         */
        public Builder createdAt(String value) {
            this.createdAt = value;
            return this;
        }

        /**
         * Required, non-null {@code updated_at}: Last transition time in ISO 8601 format.
         */
        public Builder updatedAt(String value) {
            this.updatedAt = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ForgeProposalRecord build() {
            return new ForgeProposalRecord(WireJson.required(id, "id"), repoOwner, repoName, WireJson.required(gitRootPath, "git_root_path"), WireJson.required(branchName, "branch_name"),
                    WireJson.required(triggerMode, "trigger_mode"), WireJson.required(status, "status"), fingerprint, WireJson.required(manifest, "manifest"), summary, supersededBy, failureReason,
                    WireJson.required(createdAt, "created_at"), WireJson.required(updatedAt, "updated_at"));
        }
    }
}

/**
 * Repository and branch that own a canonical Forge proposal.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalScope(
    /** Repository owner, absent when the checkout has no known remote. */
    @JsonProperty("repo_owner") String repoOwner,
    /** Repository name, absent when the checkout has no known remote. */
    @JsonProperty("repo_name") String repoName,
    /** Working tree root, in the existing persisted path format. */
    @JsonProperty("git_root_path") String gitRootPath,
    /** Branch name, or the existing unknown sentinel. */
    @JsonProperty("branch_name") String branchName
) {

    /** {@return a new builder requiring calls to {@code gitRootPath, branchName}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String repoOwner;
        private String repoName;
        private String gitRootPath;
        private String branchName;

        /**
         * Optional {@code repo_owner}: Repository owner, absent when the checkout has no known remote.
         */
        public Builder repoOwner(String value) {
            this.repoOwner = value;
            return this;
        }

        /**
         * Optional {@code repo_name}: Repository name, absent when the checkout has no known remote.
         */
        public Builder repoName(String value) {
            this.repoName = value;
            return this;
        }

        /**
         * Required, non-null {@code git_root_path}: Working tree root, in the existing persisted path format.
         */
        public Builder gitRootPath(String value) {
            this.gitRootPath = value;
            return this;
        }

        /**
         * Required, non-null {@code branch_name}: Branch name, or the existing unknown sentinel.
         */
        public Builder branchName(String value) {
            this.branchName = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ForgeProposalScope build() {
            return new ForgeProposalScope(repoOwner, repoName, WireJson.required(gitRootPath, "git_root_path"), WireJson.required(branchName, "branch_name"));
        }
    }
}

/**
 * Persisted proposal lifecycle state.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum ForgeProposalStatus {
    /** The {@code generating} variant. */
    GENERATING("generating"),
    /** The {@code ready} variant. */
    READY("ready"),
    /** The {@code reviewing} variant. */
    REVIEWING("reviewing"),
    /** The {@code accepted} variant. */
    ACCEPTED("accepted"),
    /** The {@code rejected} variant. */
    REJECTED("rejected"),
    /** The {@code superseded} variant. */
    SUPERSEDED("superseded"),
    /** The {@code failed} variant. */
    FAILED("failed");

    private final String value;
    ForgeProposalStatus(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static ForgeProposalStatus fromValue(String value) {
        return WireJson.enumValue(values(), ForgeProposalStatus::getValue, value, "ForgeProposalStatus");
    }
}

/**
 * Existing persisted counts for a proposal.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalSummary(
    /** Total changed files. */
    @JsonProperty("file_count") Long fileCount,
    /** Added files. */
    @JsonProperty("added_count") Long addedCount,
    /** Modified files. */
    @JsonProperty("modified_count") Long modifiedCount,
    /** Deleted files. */
    @JsonProperty("deleted_count") Long deletedCount,
    /** Renamed files. */
    @JsonProperty("renamed_count") Long renamedCount
) {

    /**
     * {@return a new builder requiring calls to {@code fileCount, addedCount, modifiedCount, deletedCount,
     * renamedCount}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Long fileCount;
        private Long addedCount;
        private Long modifiedCount;
        private Long deletedCount;
        private Long renamedCount;

        /**
         * Required, non-null {@code file_count}: Total changed files.
         */
        public Builder fileCount(Long value) {
            this.fileCount = value;
            return this;
        }

        /**
         * Required, non-null {@code added_count}: Added files.
         */
        public Builder addedCount(Long value) {
            this.addedCount = value;
            return this;
        }

        /**
         * Required, non-null {@code modified_count}: Modified files.
         */
        public Builder modifiedCount(Long value) {
            this.modifiedCount = value;
            return this;
        }

        /**
         * Required, non-null {@code deleted_count}: Deleted files.
         */
        public Builder deletedCount(Long value) {
            this.deletedCount = value;
            return this;
        }

        /**
         * Required, non-null {@code renamed_count}: Renamed files.
         */
        public Builder renamedCount(Long value) {
            this.renamedCount = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ForgeProposalSummary build() {
            return new ForgeProposalSummary(WireJson.required(fileCount, "file_count"), WireJson.required(addedCount, "added_count"), WireJson.required(modifiedCount, "modified_count"),
                    WireJson.required(deletedCount, "deleted_count"), WireJson.required(renamedCount, "renamed_count"));
        }
    }
}

/**
 * Whether the canonical store changed the proposal.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalTransitionResult(
    /** False when the proposal does not exist or its status was not expected. */
    @JsonProperty("transitioned") Boolean transitioned
) {

    /** {@return a new builder requiring calls to {@code transitioned}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private Boolean transitioned;

        /**
         * Required, non-null {@code transitioned}: False when the proposal does not exist or its status was not
         * expected.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder transitioned(Boolean value) {
            this.transitioned = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ForgeProposalTransitionResult build() {
            return new ForgeProposalTransitionResult(WireJson.required(transitioned, "transitioned"));
        }
    }
}

/**
 * Original proposal generation trigger.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum ForgeProposalTriggerMode {
    /** The {@code auto_close} variant. */
    AUTO_CLOSE("auto_close"),
    /** The {@code on_demand} variant. */
    ON_DEMAND("on_demand");

    private final String value;
    ForgeProposalTriggerMode(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static ForgeProposalTriggerMode fromValue(String value) {
        return WireJson.enumValue(values(), ForgeProposalTriggerMode::getValue, value, "ForgeProposalTriggerMode");
    }
}

/**
 * Stored before-generation capture, or null when no capture exists.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForgeProposalWorkspaceBeforeResult(
    /** Original path-to-content mapping; an empty map remains distinct from no capture. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("contents") Map<String, String> contents
) {

    /** {@return a new builder requiring calls to {@code contents}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Map<String, String> contents;
        private boolean $presence0;

        /**
         * Must call this setter for {@code contents}, even if null: Original path-to-content mapping; an empty map
         * remains distinct from no capture.
         */
        public Builder contents(Map<String, String> value) {
            this.contents = value;
            this.$presence0 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public ForgeProposalWorkspaceBeforeResult build() {
            return new ForgeProposalWorkspaceBeforeResult(WireJson.required(contents, "contents", $presence0));
        }
    }
}

/**
 * Starts an on-demand or automatic Forge proposal generation.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionsForgeProposalsBeginParams(
    /** Repository and branch that own the new generation. */
    @JsonProperty("scope") ForgeProposalScope scope,
    /** Generation trigger. */
    @JsonProperty("triggerMode") ForgeProposalTriggerMode triggerMode,
    /** Original path-to-content workspace capture. */
    @JsonProperty("workspaceBeforeByPath") Map<String, String> workspaceBeforeByPath,
    /** Exact path-to-base64 workspace capture. An empty map still marks an exact capture. */
    @JsonProperty("workspaceBinaryBeforeByPath") Map<String, String> workspaceBinaryBeforeByPath
) {

    /** {@return a new builder requiring calls to {@code scope, triggerMode}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private ForgeProposalScope scope;
        private ForgeProposalTriggerMode triggerMode;
        private Map<String, String> workspaceBeforeByPath;
        private Map<String, String> workspaceBinaryBeforeByPath;

        /**
         * Required, non-null {@code scope}: Repository and branch that own the new generation.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder scope(ForgeProposalScope value) {
            this.scope = value;
            return this;
        }

        /**
         * Required, non-null {@code triggerMode}: Generation trigger.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder triggerMode(ForgeProposalTriggerMode value) {
            this.triggerMode = value;
            return this;
        }

        /**
         * Optional {@code workspaceBeforeByPath}: Original path-to-content workspace capture.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder workspaceBeforeByPath(Map<String, String> value) {
            this.workspaceBeforeByPath = value;
            return this;
        }

        /**
         * Optional {@code workspaceBinaryBeforeByPath}: Exact path-to-base64 workspace capture. An empty map still
         * marks an exact capture.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder workspaceBinaryBeforeByPath(Map<String, String> value) {
            this.workspaceBinaryBeforeByPath = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionsForgeProposalsBeginParams build() {
            return new SessionsForgeProposalsBeginParams(WireJson.required(scope, "scope"), WireJson.required(triggerMode, "triggerMode"), workspaceBeforeByPath, workspaceBinaryBeforeByPath);
        }
    }
}

/**
 * Proposal identifier whose exact binary before-generation capture is requested.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionsForgeProposalsBinaryBeforeParams(
    /** Canonical proposal identifier. */
    @JsonProperty("id") String id
) {

    /** {@return a new builder requiring calls to {@code id}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String id;

        /**
         * Required, non-null {@code id}: Canonical proposal identifier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionsForgeProposalsBinaryBeforeParams build() {
            return new SessionsForgeProposalsBinaryBeforeParams(WireJson.required(id, "id"));
        }
    }
}

/**
 * Fails stale generations in one canonical proposal scope.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionsForgeProposalsFailStaleParams(
    /** Repository and branch to inspect. */
    @JsonProperty("scope") ForgeProposalScope scope,
    /** Generation age in milliseconds. Defaults to fifteen minutes. */
    @JsonProperty("timeoutMs") Double timeoutMs
) {

    /** {@return a new builder requiring calls to {@code scope}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private ForgeProposalScope scope;
        private Double timeoutMs;

        /**
         * Required, non-null {@code scope}: Repository and branch to inspect.
         */
        public Builder scope(ForgeProposalScope value) {
            this.scope = value;
            return this;
        }

        /**
         * Optional {@code timeoutMs}: Generation age in milliseconds. Defaults to fifteen minutes.
         */
        public Builder timeoutMs(Double value) {
            this.timeoutMs = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionsForgeProposalsFailStaleParams build() {
            return new SessionsForgeProposalsFailStaleParams(WireJson.required(scope, "scope"), timeoutMs);
        }
    }
}

/**
 * Lists canonical Forge proposals in one scope.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionsForgeProposalsListParams(
    /** Repository and branch to list. */
    @JsonProperty("scope") ForgeProposalScope scope,
    /** Statuses to include. Absent or empty includes every status. */
    @JsonProperty("statuses") List<ForgeProposalStatus> statuses
) {

    /** {@return a new builder requiring calls to {@code scope}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private ForgeProposalScope scope;
        private List<ForgeProposalStatus> statuses;

        /**
         * Required, non-null {@code scope}: Repository and branch to list.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder scope(ForgeProposalScope value) {
            this.scope = value;
            return this;
        }

        /**
         * Optional {@code statuses}: Statuses to include. Absent or empty includes every status.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder statuses(List<ForgeProposalStatus> value) {
            this.statuses = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionsForgeProposalsListParams build() {
            return new SessionsForgeProposalsListParams(WireJson.required(scope, "scope"), statuses);
        }
    }
}

/**
 * Reconciles a generated artifact with the configured canonical store.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionsForgeProposalsReconcileParams(
    /** Repository and branch that own the proposal. */
    @JsonProperty("scope") ForgeProposalScope scope,
    /** Existing generation identifier, when generation started earlier. */
    @JsonProperty("proposalId") String proposalId,
    /** Whether a new generation may start when no existing generation completes. */
    @JsonProperty("triggerMode") ForgeProposalTriggerMode triggerMode,
    /** Content-addressed artifact identity. */
    @JsonProperty("fingerprint") String fingerprint,
    /** Ordered restoration metadata. */
    @JsonProperty("manifest") List<ForgeProposalManifestEntry> manifest,
    /** File-change counts. */
    @JsonProperty("summary") ForgeProposalSummary summary,
    /** Original workspace capture for an on-demand generation. */
    @JsonProperty("workspaceBeforeByPath") Map<String, String> workspaceBeforeByPath
) {

    /** {@return a new builder requiring calls to {@code scope, triggerMode, fingerprint, manifest, summary}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private ForgeProposalScope scope;
        private String proposalId;
        private ForgeProposalTriggerMode triggerMode;
        private String fingerprint;
        private List<ForgeProposalManifestEntry> manifest;
        private ForgeProposalSummary summary;
        private Map<String, String> workspaceBeforeByPath;

        /**
         * Required, non-null {@code scope}: Repository and branch that own the proposal.
         */
        public Builder scope(ForgeProposalScope value) {
            this.scope = value;
            return this;
        }

        /**
         * Optional {@code proposalId}: Existing generation identifier, when generation started earlier.
         */
        public Builder proposalId(String value) {
            this.proposalId = value;
            return this;
        }

        /**
         * Required, non-null {@code triggerMode}: Whether a new generation may start when no existing generation
         * completes.
         */
        public Builder triggerMode(ForgeProposalTriggerMode value) {
            this.triggerMode = value;
            return this;
        }

        /**
         * Required, non-null {@code fingerprint}: Content-addressed artifact identity.
         */
        public Builder fingerprint(String value) {
            this.fingerprint = value;
            return this;
        }

        /**
         * Required, non-null {@code manifest}: Ordered restoration metadata.
         */
        public Builder manifest(List<ForgeProposalManifestEntry> value) {
            this.manifest = value;
            return this;
        }

        /**
         * Required, non-null {@code summary}: File-change counts.
         */
        public Builder summary(ForgeProposalSummary value) {
            this.summary = value;
            return this;
        }

        /**
         * Optional {@code workspaceBeforeByPath}: Original workspace capture for an on-demand generation.
         */
        public Builder workspaceBeforeByPath(Map<String, String> value) {
            this.workspaceBeforeByPath = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionsForgeProposalsReconcileParams build() {
            return new SessionsForgeProposalsReconcileParams(WireJson.required(scope, "scope"), proposalId, WireJson.required(triggerMode, "triggerMode"),
                    WireJson.required(fingerprint, "fingerprint"), WireJson.required(manifest, "manifest"), WireJson.required(summary, "summary"), workspaceBeforeByPath);
        }
    }
}

/**
 * Moves one canonical Forge proposal to another status.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionsForgeProposalsTransitionParams(
    /** Canonical proposal identifier. */
    @JsonProperty("id") String id,
    /** New status. */
    @JsonProperty("status") ForgeProposalStatus status,
    /** Current statuses that permit the transition. Absent or empty permits any status. */
    @JsonProperty("expectedStatuses") List<ForgeProposalStatus> expectedStatuses,
    /** Failure classification to store with the new status. */
    @JsonProperty("failureReason") String failureReason
) {

    /** {@return a new builder requiring calls to {@code id, status}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String id;
        private ForgeProposalStatus status;
        private List<ForgeProposalStatus> expectedStatuses;
        private String failureReason;

        /**
         * Required, non-null {@code id}: Canonical proposal identifier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Required, non-null {@code status}: New status.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder status(ForgeProposalStatus value) {
            this.status = value;
            return this;
        }

        /**
         * Optional {@code expectedStatuses}: Current statuses that permit the transition. Absent or empty permits any
         * status.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder expectedStatuses(List<ForgeProposalStatus> value) {
            this.expectedStatuses = value;
            return this;
        }

        /**
         * Optional {@code failureReason}: Failure classification to store with the new status.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder failureReason(String value) {
            this.failureReason = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionsForgeProposalsTransitionParams build() {
            return new SessionsForgeProposalsTransitionParams(WireJson.required(id, "id"), WireJson.required(status, "status"), expectedStatuses, failureReason);
        }
    }
}

/**
 * Proposal identifier whose before-generation capture is requested.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionsForgeProposalsWorkspaceBeforeParams(
    /** Canonical proposal identifier. */
    @JsonProperty("id") String id
) {

    /** {@return a new builder requiring calls to {@code id}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String id;

        /**
         * Required, non-null {@code id}: Canonical proposal identifier.
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionsForgeProposalsWorkspaceBeforeParams build() {
            return new SessionsForgeProposalsWorkspaceBeforeParams(WireJson.required(id, "id"));
        }
    }
}
