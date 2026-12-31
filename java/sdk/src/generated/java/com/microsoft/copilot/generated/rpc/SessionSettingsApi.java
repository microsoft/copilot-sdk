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
 * API methods for the {@code settings} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionSettingsApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionSettingsApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Returns a redacted snapshot of session runtime settings, with secrets and raw feature flags excluded. Internal: the runtime settings shape is a runtime-internal surface and is deliberately kept out of the public SDK, because consumers should not depend on the runtime's internal settings layout. It remains callable in-process and is expected to be reworked as the runtime internals are consolidated.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SessionSettingsSnapshot> snapshot() {
        return caller.invoke("session.settings.snapshot", java.util.Map.of("sessionId", this.sessionId), SessionSettingsSnapshot.class);
    }

    /**
     * Evaluates a named Rust-owned settings predicate without exposing raw feature flags. Internal: the raw feature-flag names and composition are runtime-internal, so this predicate-evaluation helper is kept out of the public SDK surface and is callable in-process only.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SessionSettingsEvaluatePredicateResult> evaluatePredicate(SessionSettingsEvaluatePredicateParams params) {
        return caller.invoke("session.settings.evaluatePredicate", RpcMapper.sessionParams(params, this.sessionId), SessionSettingsEvaluatePredicateResult.class);
    }

}

/**
 * Availability of built-in job tools surfaced to boundary consumers.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSettingsBuiltInToolAvailabilitySnapshot(
    /** Whether the report-progress tool is available. */
    @JsonProperty("reportProgress") Boolean reportProgress,
    /** Whether the create-pull-request tool is available. */
    @JsonProperty("createPullRequest") Boolean createPullRequest
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean reportProgress;
        private Boolean createPullRequest;

        /**
         * Optional {@code reportProgress}: Whether the report-progress tool is available.
         */
        public Builder reportProgress(Boolean value) {
            this.reportProgress = value;
            return this;
        }

        /**
         * Optional {@code createPullRequest}: Whether the create-pull-request tool is available.
         */
        public Builder createPullRequest(Boolean value) {
            this.createPullRequest = value;
            return this;
        }

        /** {@return a new record} */
        public SessionSettingsBuiltInToolAvailabilitySnapshot build() {
            return new SessionSettingsBuiltInToolAvailabilitySnapshot(reportProgress, createPullRequest);
        }
    }
}

/**
 * Named Rust-owned settings predicate to evaluate for this session.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSettingsEvaluatePredicateParams(
    /** Target session identifier */
    @JsonProperty("sessionId") String sessionId,
    /** Predicate name. The runtime owns the raw feature-flag names and composition logic. */
    @JsonProperty("name") SessionSettingsPredicateName name,
    /** Tool name for tool-scoped predicates such as trivial-change handling. */
    @JsonProperty("toolName") String toolName
) {

    /** {@return a new builder requiring calls to {@code name}} */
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
        private SessionSettingsPredicateName name;
        private String toolName;

        /**
         * Optional {@code sessionId}: Target session identifier
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Predicate name. The runtime owns the raw feature-flag names and composition
         * logic.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder name(SessionSettingsPredicateName value) {
            this.name = value;
            return this;
        }

        /**
         * Optional {@code toolName}: Tool name for tool-scoped predicates such as trivial-change handling.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder toolName(String value) {
            this.toolName = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionSettingsEvaluatePredicateParams build() {
            return new SessionSettingsEvaluatePredicateParams(sessionId, WireJson.required(name, "name"), toolName);
        }
    }
}

/**
 * Result of evaluating a Rust-owned settings predicate.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSettingsEvaluatePredicateResult(
    /** Whether the named settings predicate evaluated to enabled. */
    @JsonProperty("enabled") Boolean enabled
) {

    /** {@return a new builder requiring calls to {@code enabled}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean enabled;

        /**
         * Required, non-null {@code enabled}: Whether the named settings predicate evaluated to enabled.
         */
        public Builder enabled(Boolean value) {
            this.enabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionSettingsEvaluatePredicateResult build() {
            return new SessionSettingsEvaluatePredicateResult(WireJson.required(enabled, "enabled"));
        }
    }
}

/**
 * Redacted job settings for a session. The job nonce is excluded.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSettingsJobSnapshot(
    /** GitHub Actions event type for the job. */
    @JsonProperty("eventType") String eventType,
    /** Whether this is the workflow's trigger job. */
    @JsonProperty("isTriggerJob") Boolean isTriggerJob,
    /** Availability of job-specific built-in tools. */
    @JsonProperty("builtInToolAvailability") SessionSettingsBuiltInToolAvailabilitySnapshot builtInToolAvailability
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String eventType;
        private Boolean isTriggerJob;
        private SessionSettingsBuiltInToolAvailabilitySnapshot builtInToolAvailability;

        /**
         * Optional {@code eventType}: GitHub Actions event type for the job.
         */
        public Builder eventType(String value) {
            this.eventType = value;
            return this;
        }

        /**
         * Optional {@code isTriggerJob}: Whether this is the workflow's trigger job.
         */
        public Builder isTriggerJob(Boolean value) {
            this.isTriggerJob = value;
            return this;
        }

        /**
         * Optional {@code builtInToolAvailability}: Availability of job-specific built-in tools.
         */
        public Builder builtInToolAvailability(SessionSettingsBuiltInToolAvailabilitySnapshot value) {
            this.builtInToolAvailability = value;
            return this;
        }

        /** {@return a new record} */
        public SessionSettingsJobSnapshot build() {
            return new SessionSettingsJobSnapshot(eventType, isTriggerJob, builtInToolAvailability);
        }
    }
}

/**
 * Redacted model routing settings for a session.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSettingsModelSnapshot(
    /** Selected model identifier. */
    @JsonProperty("model") String model,
    /** Default reasoning effort for the selected model. */
    @JsonProperty("defaultReasoningEffort") String defaultReasoningEffort,
    /** Agent job identifier for the session. */
    @JsonProperty("instanceId") String instanceId,
    /** Agent service callback URL for job and progress updates. */
    @JsonProperty("callbackUrl") String callbackUrl
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String model;
        private String defaultReasoningEffort;
        private String instanceId;
        private String callbackUrl;

        /**
         * Optional {@code model}: Selected model identifier.
         */
        public Builder model(String value) {
            this.model = value;
            return this;
        }

        /**
         * Optional {@code defaultReasoningEffort}: Default reasoning effort for the selected model.
         */
        public Builder defaultReasoningEffort(String value) {
            this.defaultReasoningEffort = value;
            return this;
        }

        /**
         * Optional {@code instanceId}: Agent job identifier for the session.
         */
        public Builder instanceId(String value) {
            this.instanceId = value;
            return this;
        }

        /**
         * Optional {@code callbackUrl}: Agent service callback URL for job and progress updates.
         */
        public Builder callbackUrl(String value) {
            this.callbackUrl = value;
            return this;
        }

        /** {@return a new record} */
        public SessionSettingsModelSnapshot build() {
            return new SessionSettingsModelSnapshot(model, defaultReasoningEffort, instanceId, callbackUrl);
        }
    }
}

/**
 * Online-evaluation settings safe to expose across the SDK boundary.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSettingsOnlineEvaluationSnapshot(
    /** Whether online evaluation is disabled. */
    @JsonProperty("disableOnlineEvaluation") Boolean disableOnlineEvaluation,
    /** Whether online-evaluation output-file generation is enabled. */
    @JsonProperty("enableOnlineEvaluationOutputFile") Boolean enableOnlineEvaluationOutputFile
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean disableOnlineEvaluation;
        private Boolean enableOnlineEvaluationOutputFile;

        /**
         * Optional {@code disableOnlineEvaluation}: Whether online evaluation is disabled.
         */
        public Builder disableOnlineEvaluation(Boolean value) {
            this.disableOnlineEvaluation = value;
            return this;
        }

        /**
         * Optional {@code enableOnlineEvaluationOutputFile}: Whether online-evaluation output-file generation is
         * enabled.
         */
        public Builder enableOnlineEvaluationOutputFile(Boolean value) {
            this.enableOnlineEvaluationOutputFile = value;
            return this;
        }

        /** {@return a new record} */
        public SessionSettingsOnlineEvaluationSnapshot build() {
            return new SessionSettingsOnlineEvaluationSnapshot(disableOnlineEvaluation, enableOnlineEvaluationOutputFile);
        }
    }
}

/**
 * Rust-owned settings predicates exposed across the SDK boundary. Raw feature-flag names are intentionally not part of the contract.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SessionSettingsPredicateName {
    /** The {@code githubIqEnabled} variant. */
    GITHUBIQENABLED("githubIqEnabled"),
    /** The {@code securityToolsEnabled} variant. */
    SECURITYTOOLSENABLED("securityToolsEnabled"),
    /** The {@code thirdPartySecurityPromptEnabled} variant. */
    THIRDPARTYSECURITYPROMPTENABLED("thirdPartySecurityPromptEnabled"),
    /** The {@code parallelValidationEnabled} variant. */
    PARALLELVALIDATIONENABLED("parallelValidationEnabled"),
    /** The {@code runtimeTimingTelemetryEnabled} variant. */
    RUNTIMETIMINGTELEMETRYENABLED("runtimeTimingTelemetryEnabled"),
    /** The {@code coAuthorHookEnabled} variant. */
    COAUTHORHOOKENABLED("coAuthorHookEnabled"),
    /** The {@code chronicleEnabled} variant. */
    CHRONICLEENABLED("chronicleEnabled"),
    /** The {@code contentExclusionSelfFetchEnabled} variant. */
    CONTENTEXCLUSIONSELFFETCHENABLED("contentExclusionSelfFetchEnabled"),
    /** The {@code capClaudeOpusTokenLimitsEnabled} variant. */
    CAPCLAUDEOPUSTOKENLIMITSENABLED("capClaudeOpusTokenLimitsEnabled"),
    /** The {@code codeReviewFeatureEnabled} variant. */
    CODEREVIEWFEATUREENABLED("codeReviewFeatureEnabled"),
    /** The {@code ccaUseTsAutofindEnabled} variant. */
    CCAUSETSAUTOFINDENABLED("ccaUseTsAutofindEnabled"),
    /** The {@code dependencyCheckerEnabled} variant. */
    DEPENDENCYCHECKERENABLED("dependencyCheckerEnabled"),
    /** The {@code dependabotCheckerEnabled} variant. */
    DEPENDABOTCHECKERENABLED("dependabotCheckerEnabled"),
    /** The {@code codeqlCheckerEnabled} variant. */
    CODEQLCHECKERENABLED("codeqlCheckerEnabled"),
    /** The {@code trivialChangeEnabled} variant. */
    TRIVIALCHANGEENABLED("trivialChangeEnabled"),
    /** The {@code trivialChangeSkipEnabled} variant. */
    TRIVIALCHANGESKIPENABLED("trivialChangeSkipEnabled"),
    /** The {@code trivialChangeEnabledForCodeReview} variant. */
    TRIVIALCHANGEENABLEDFORCODEREVIEW("trivialChangeEnabledForCodeReview"),
    /** The {@code trivialChangeSkipEnabledForCodeReview} variant. */
    TRIVIALCHANGESKIPENABLEDFORCODEREVIEW("trivialChangeSkipEnabledForCodeReview"),
    /** The {@code trivialChangeEnabledForTool} variant. */
    TRIVIALCHANGEENABLEDFORTOOL("trivialChangeEnabledForTool"),
    /** The {@code trivialChangeSkipEnabledForTool} variant. */
    TRIVIALCHANGESKIPENABLEDFORTOOL("trivialChangeSkipEnabledForTool");

    private final String value;
    SessionSettingsPredicateName(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SessionSettingsPredicateName fromValue(String value) {
        return WireJson.enumValue(values(), SessionSettingsPredicateName::getValue, value, "SessionSettingsPredicateName");
    }
}

/**
 * Redacted repository and GitHub host settings for a session.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSettingsRepoSnapshot(
    /** Repository name. */
    @JsonProperty("name") String name,
    /** GitHub repository database ID. */
    @JsonProperty("id") Double id,
    /** Checked-out repository branch. */
    @JsonProperty("branch") String branch,
    /** Checked-out commit SHA. */
    @JsonProperty("commit") String commit,
    /** Whether the repository is writable. */
    @JsonProperty("readWrite") Boolean readWrite,
    /** Repository owner login. */
    @JsonProperty("ownerName") String ownerName,
    /** GitHub repository owner database ID. */
    @JsonProperty("ownerId") Double ownerId,
    /** GitHub server base URL. */
    @JsonProperty("serverUrl") String serverUrl,
    /** GitHub server host name. */
    @JsonProperty("host") String host,
    /** Protocol used to access the GitHub host. */
    @JsonProperty("hostProtocol") String hostProtocol,
    /** GitHub secret-scanning service URL. */
    @JsonProperty("secretScanningUrl") String secretScanningUrl,
    /** Number of commits in the pull request. */
    @JsonProperty("prCommitCount") Double prCommitCount
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String name;
        private Double id;
        private String branch;
        private String commit;
        private Boolean readWrite;
        private String ownerName;
        private Double ownerId;
        private String serverUrl;
        private String host;
        private String hostProtocol;
        private String secretScanningUrl;
        private Double prCommitCount;

        /**
         * Optional {@code name}: Repository name.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Optional {@code id}: GitHub repository database ID.
         */
        public Builder id(Double value) {
            this.id = value;
            return this;
        }

        /**
         * Optional {@code branch}: Checked-out repository branch.
         */
        public Builder branch(String value) {
            this.branch = value;
            return this;
        }

        /**
         * Optional {@code commit}: Checked-out commit SHA.
         */
        public Builder commit(String value) {
            this.commit = value;
            return this;
        }

        /**
         * Optional {@code readWrite}: Whether the repository is writable.
         */
        public Builder readWrite(Boolean value) {
            this.readWrite = value;
            return this;
        }

        /**
         * Optional {@code ownerName}: Repository owner login.
         */
        public Builder ownerName(String value) {
            this.ownerName = value;
            return this;
        }

        /**
         * Optional {@code ownerId}: GitHub repository owner database ID.
         */
        public Builder ownerId(Double value) {
            this.ownerId = value;
            return this;
        }

        /**
         * Optional {@code serverUrl}: GitHub server base URL.
         */
        public Builder serverUrl(String value) {
            this.serverUrl = value;
            return this;
        }

        /**
         * Optional {@code host}: GitHub server host name.
         */
        public Builder host(String value) {
            this.host = value;
            return this;
        }

        /**
         * Optional {@code hostProtocol}: Protocol used to access the GitHub host.
         */
        public Builder hostProtocol(String value) {
            this.hostProtocol = value;
            return this;
        }

        /**
         * Optional {@code secretScanningUrl}: GitHub secret-scanning service URL.
         */
        public Builder secretScanningUrl(String value) {
            this.secretScanningUrl = value;
            return this;
        }

        /**
         * Optional {@code prCommitCount}: Number of commits in the pull request.
         */
        public Builder prCommitCount(Double value) {
            this.prCommitCount = value;
            return this;
        }

        /** {@return a new record} */
        public SessionSettingsRepoSnapshot build() {
            return new SessionSettingsRepoSnapshot(name, id, branch, commit, readWrite, ownerName, ownerId, serverUrl, host, hostProtocol, secretScanningUrl, prCommitCount);
        }
    }
}

/**
 * Redacted, serializable view of session runtime settings for SDK boundary consumers. Secrets and raw feature flags are intentionally excluded.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSettingsSnapshot(
    /** Agent runtime version selector copied from the session settings, such as `latest` or a runtime release identifier. */
    @JsonProperty("version") String version,
    /** Name of the SDK client that created the session. */
    @JsonProperty("clientName") String clientName,
    /** Session timeout in milliseconds. */
    @JsonProperty("timeoutMs") Double timeoutMs,
    /** Session start time as Unix epoch milliseconds. */
    @JsonProperty("startTimeMs") Double startTimeMs,
    /** Redacted repository and host settings. */
    @JsonProperty("repo") SessionSettingsRepoSnapshot repo,
    /** Redacted model routing settings. */
    @JsonProperty("model") SessionSettingsModelSnapshot model,
    /** Redacted validation and memory-tool settings. */
    @JsonProperty("validation") SessionSettingsValidationSnapshot validation,
    /** Redacted job settings. */
    @JsonProperty("job") SessionSettingsJobSnapshot job,
    /** Online-evaluation settings safe for SDK consumers. */
    @JsonProperty("onlineEvaluation") SessionSettingsOnlineEvaluationSnapshot onlineEvaluation,
    /** Copilot API endpoint URL the session is pinned to, when one is set. Userinfo, query and fragment are removed because they can carry secrets. */
    @JsonProperty("copilotUrl") String copilotUrl,
    /** Whether the session's events log also records events from its subagents. */
    @JsonProperty("eventsLogIncludesSubagents") Boolean eventsLogIncludesSubagents
) {

    /** {@return a new builder requiring calls to {@code repo, model, validation, job, onlineEvaluation}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String version;
        private String clientName;
        private Double timeoutMs;
        private Double startTimeMs;
        private SessionSettingsRepoSnapshot repo;
        private SessionSettingsModelSnapshot model;
        private SessionSettingsValidationSnapshot validation;
        private SessionSettingsJobSnapshot job;
        private SessionSettingsOnlineEvaluationSnapshot onlineEvaluation;
        private String copilotUrl;
        private Boolean eventsLogIncludesSubagents;

        /**
         * Optional {@code version}: Agent runtime version selector copied from the session settings, such as `latest`
         * or a runtime release identifier.
         */
        public Builder version(String value) {
            this.version = value;
            return this;
        }

        /**
         * Optional {@code clientName}: Name of the SDK client that created the session.
         */
        public Builder clientName(String value) {
            this.clientName = value;
            return this;
        }

        /**
         * Optional {@code timeoutMs}: Session timeout in milliseconds.
         */
        public Builder timeoutMs(Double value) {
            this.timeoutMs = value;
            return this;
        }

        /**
         * Optional {@code startTimeMs}: Session start time as Unix epoch milliseconds.
         */
        public Builder startTimeMs(Double value) {
            this.startTimeMs = value;
            return this;
        }

        /**
         * Required, non-null {@code repo}: Redacted repository and host settings.
         */
        public Builder repo(SessionSettingsRepoSnapshot value) {
            this.repo = value;
            return this;
        }

        /**
         * Required, non-null {@code model}: Redacted model routing settings.
         */
        public Builder model(SessionSettingsModelSnapshot value) {
            this.model = value;
            return this;
        }

        /**
         * Required, non-null {@code validation}: Redacted validation and memory-tool settings.
         */
        public Builder validation(SessionSettingsValidationSnapshot value) {
            this.validation = value;
            return this;
        }

        /**
         * Required, non-null {@code job}: Redacted job settings.
         */
        public Builder job(SessionSettingsJobSnapshot value) {
            this.job = value;
            return this;
        }

        /**
         * Required, non-null {@code onlineEvaluation}: Online-evaluation settings safe for SDK consumers.
         */
        public Builder onlineEvaluation(SessionSettingsOnlineEvaluationSnapshot value) {
            this.onlineEvaluation = value;
            return this;
        }

        /**
         * Optional {@code copilotUrl}: Copilot API endpoint URL the session is pinned to, when one is set. Userinfo,
         * query and fragment are removed because they can carry secrets.
         */
        public Builder copilotUrl(String value) {
            this.copilotUrl = value;
            return this;
        }

        /**
         * Optional {@code eventsLogIncludesSubagents}: Whether the session's events log also records events from its
         * subagents.
         */
        public Builder eventsLogIncludesSubagents(Boolean value) {
            this.eventsLogIncludesSubagents = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionSettingsSnapshot build() {
            return new SessionSettingsSnapshot(version, clientName, timeoutMs, startTimeMs, WireJson.required(repo, "repo"), WireJson.required(model, "model"),
                    WireJson.required(validation, "validation"), WireJson.required(job, "job"), WireJson.required(onlineEvaluation, "onlineEvaluation"), copilotUrl, eventsLogIncludesSubagents);
        }
    }
}

/**
 * Redacted validation and memory-tool settings for a session.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionSettingsValidationSnapshot(
    /** General validation timeout budget in seconds. */
    @JsonProperty("timeout") Double timeout,
    /** Dependabot validation timeout budget in seconds. */
    @JsonProperty("dependabotTimeout") Double dependabotTimeout,
    /** Whether CodeQL validation is enabled. */
    @JsonProperty("codeqlEnabled") Boolean codeqlEnabled,
    /** Whether code-review validation is enabled. */
    @JsonProperty("codeReviewEnabled") Boolean codeReviewEnabled,
    /** Model used for code-review validation. */
    @JsonProperty("codeReviewModel") String codeReviewModel,
    /** Whether advisory validation is enabled. */
    @JsonProperty("advisoryEnabled") Boolean advisoryEnabled,
    /** Whether secret-scanning validation is enabled. */
    @JsonProperty("secretScanningEnabled") Boolean secretScanningEnabled,
    /** Whether the memory-store tool is enabled. */
    @JsonProperty("memoryStoreEnabled") Boolean memoryStoreEnabled,
    /** Whether the memory-vote tool is enabled. */
    @JsonProperty("memoryVoteEnabled") Boolean memoryVoteEnabled
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Double timeout;
        private Double dependabotTimeout;
        private Boolean codeqlEnabled;
        private Boolean codeReviewEnabled;
        private String codeReviewModel;
        private Boolean advisoryEnabled;
        private Boolean secretScanningEnabled;
        private Boolean memoryStoreEnabled;
        private Boolean memoryVoteEnabled;

        /**
         * Optional {@code timeout}: General validation timeout budget in seconds.
         */
        public Builder timeout(Double value) {
            this.timeout = value;
            return this;
        }

        /**
         * Optional {@code dependabotTimeout}: Dependabot validation timeout budget in seconds.
         */
        public Builder dependabotTimeout(Double value) {
            this.dependabotTimeout = value;
            return this;
        }

        /**
         * Optional {@code codeqlEnabled}: Whether CodeQL validation is enabled.
         */
        public Builder codeqlEnabled(Boolean value) {
            this.codeqlEnabled = value;
            return this;
        }

        /**
         * Optional {@code codeReviewEnabled}: Whether code-review validation is enabled.
         */
        public Builder codeReviewEnabled(Boolean value) {
            this.codeReviewEnabled = value;
            return this;
        }

        /**
         * Optional {@code codeReviewModel}: Model used for code-review validation.
         */
        public Builder codeReviewModel(String value) {
            this.codeReviewModel = value;
            return this;
        }

        /**
         * Optional {@code advisoryEnabled}: Whether advisory validation is enabled.
         */
        public Builder advisoryEnabled(Boolean value) {
            this.advisoryEnabled = value;
            return this;
        }

        /**
         * Optional {@code secretScanningEnabled}: Whether secret-scanning validation is enabled.
         */
        public Builder secretScanningEnabled(Boolean value) {
            this.secretScanningEnabled = value;
            return this;
        }

        /**
         * Optional {@code memoryStoreEnabled}: Whether the memory-store tool is enabled.
         */
        public Builder memoryStoreEnabled(Boolean value) {
            this.memoryStoreEnabled = value;
            return this;
        }

        /**
         * Optional {@code memoryVoteEnabled}: Whether the memory-vote tool is enabled.
         */
        public Builder memoryVoteEnabled(Boolean value) {
            this.memoryVoteEnabled = value;
            return this;
        }

        /** {@return a new record} */
        public SessionSettingsValidationSnapshot build() {
            return new SessionSettingsValidationSnapshot(timeout, dependabotTimeout, codeqlEnabled, codeReviewEnabled, codeReviewModel, advisoryEnabled, secretScanningEnabled, memoryStoreEnabled,
                    memoryVoteEnabled);
        }
    }
}
