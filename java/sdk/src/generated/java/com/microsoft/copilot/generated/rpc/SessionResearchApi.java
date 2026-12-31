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
 * API methods for the {@code research} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class SessionResearchApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionResearchApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Lists stored Markdown research reports from the bound session's authoritative state path. Preserves missing-directory, file-stat, timestamp, and stable ordering behavior without accepting a caller path or configuration.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<ResearchListReportsResult> listReports() {
        return caller.invoke("session.research.listReports", java.util.Map.of("sessionId", this.sessionId), ResearchListReportsResult.class);
    }

}

/**
 * Stored Markdown reports, newest first, from the selected session.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ResearchListReportsResult(
    /** Reports sorted by descending modification time with stable ties. */
    @JsonProperty("reports") List<ResearchStoredReport> reports
) {

    /** {@return a new builder requiring calls to {@code reports}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private List<ResearchStoredReport> reports;

        /**
         * Required, non-null {@code reports}: Reports sorted by descending modification time with stable ties.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder reports(List<ResearchStoredReport> value) {
            this.reports = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ResearchListReportsResult build() {
            return new ResearchListReportsResult(WireJson.required(reports, "reports"));
        }
    }
}

/**
 * A stored Markdown research report in the bound session's authoritative state directory.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ResearchStoredReport(
    /** The file name without its final .md extension. */
    @JsonProperty("id") String id,
    /** The identifier with hyphens replaced by spaces. */
    @JsonProperty("topic") String topic,
    /** The file modification time as a UTC ISO timestamp. */
    @JsonProperty("timestamp") String timestamp,
    /** The full report path on the runtime host. */
    @JsonProperty("filePath") String filePath
) {

    /** {@return a new builder requiring calls to {@code id, topic, timestamp, filePath}} */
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
        private String topic;
        private String timestamp;
        private String filePath;

        /**
         * Required, non-null {@code id}: The file name without its final .md extension.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Required, non-null {@code topic}: The identifier with hyphens replaced by spaces.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder topic(String value) {
            this.topic = value;
            return this;
        }

        /**
         * Required, non-null {@code timestamp}: The file modification time as a UTC ISO timestamp.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder timestamp(String value) {
            this.timestamp = value;
            return this;
        }

        /**
         * Required, non-null {@code filePath}: The full report path on the runtime host.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder filePath(String value) {
            this.filePath = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ResearchStoredReport build() {
            return new ResearchStoredReport(WireJson.required(id, "id"), WireJson.required(topic, "topic"), WireJson.required(timestamp, "timestamp"), WireJson.required(filePath, "filePath"));
        }
    }
}
