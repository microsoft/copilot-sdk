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
import java.time.OffsetDateTime;
import java.util.List;

/**
 * Experimental, observational-only state of runtime progress and the lifecycle operations that block it. Observation and delivery never control runtime or model behavior. Process death, diagnostic projection loss, transport loss, or serialization failure can prevent external delivery.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RuntimeLifecycleProgressStateData(
    /** Session whose lifecycle owns this progress. */
    @JsonProperty("sessionId") String sessionId,
    /** Opaque identity for one session registry generation. */
    @JsonProperty("incarnationId") String incarnationId,
    /** Progress-owner-defined kind. */
    @JsonProperty("kind") String kind,
    /** Opaque progress identifier, unique within the incarnation and kind. */
    @JsonProperty("progressId") String progressId,
    /** Agent that owns this progress. Absent for the primary agent and progress without an agent owner. */
    @JsonProperty("agentId") String agentId,
    /** Orders changes to this progress record. */
    @JsonProperty("revision") Long revision,
    /** Progress-owner-defined phase. */
    @JsonProperty("phase") String phase,
    /** How the progress record ended. Absent while it remains active. */
    @JsonProperty("disposition") RuntimeLifecycleDisposition disposition,
    /** Immutable causal origin, when another lifecycle progress record caused this one. */
    @JsonProperty("origin") RuntimeLifecycleProgressOrigin origin,
    /** Timestamps recorded by the lifecycle service for this progress revision. */
    @JsonProperty("timing") RuntimeLifecycleProgressTiming timing,
    /** Complete dependency blocker set after this progress change. */
    @JsonProperty("blockers") List<RuntimeLifecycleBlocker> blockers
) {

    /**
     * {@return a new builder requiring calls to {@code sessionId, incarnationId, kind, progressId, revision, phase,
     * timing, blockers}}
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
        private String sessionId;
        private String incarnationId;
        private String kind;
        private String progressId;
        private String agentId;
        private Long revision;
        private String phase;
        private RuntimeLifecycleDisposition disposition;
        private RuntimeLifecycleProgressOrigin origin;
        private RuntimeLifecycleProgressTiming timing;
        private List<RuntimeLifecycleBlocker> blockers;

        /**
         * Required, non-null {@code sessionId}: Session whose lifecycle owns this progress.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder sessionId(String value) {
            this.sessionId = value;
            return this;
        }

        /**
         * Required, non-null {@code incarnationId}: Opaque identity for one session registry generation.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder incarnationId(String value) {
            this.incarnationId = value;
            return this;
        }

        /**
         * Required, non-null {@code kind}: Progress-owner-defined kind.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder kind(String value) {
            this.kind = value;
            return this;
        }

        /**
         * Required, non-null {@code progressId}: Opaque progress identifier, unique within the incarnation and kind.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder progressId(String value) {
            this.progressId = value;
            return this;
        }

        /**
         * Optional {@code agentId}: Agent that owns this progress. Absent for the primary agent and progress without an
         * agent owner.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder agentId(String value) {
            this.agentId = value;
            return this;
        }

        /**
         * Required, non-null {@code revision}: Orders changes to this progress record.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder revision(Long value) {
            this.revision = value;
            return this;
        }

        /**
         * Required, non-null {@code phase}: Progress-owner-defined phase.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder phase(String value) {
            this.phase = value;
            return this;
        }

        /**
         * Optional {@code disposition}: How the progress record ended. Absent while it remains active.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder disposition(RuntimeLifecycleDisposition value) {
            this.disposition = value;
            return this;
        }

        /**
         * Optional {@code origin}: Immutable causal origin, when another lifecycle progress record caused this one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder origin(RuntimeLifecycleProgressOrigin value) {
            this.origin = value;
            return this;
        }

        /**
         * Required, non-null {@code timing}: Timestamps recorded by the lifecycle service for this progress revision.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder timing(RuntimeLifecycleProgressTiming value) {
            this.timing = value;
            return this;
        }

        /**
         * Required, non-null {@code blockers}: Complete dependency blocker set after this progress change.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder blockers(List<RuntimeLifecycleBlocker> value) {
            this.blockers = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RuntimeLifecycleProgressStateData build() {
            return new RuntimeLifecycleProgressStateData(WireJson.required(sessionId, "sessionId"), WireJson.required(incarnationId, "incarnationId"), WireJson.required(kind, "kind"),
                    WireJson.required(progressId, "progressId"), agentId, WireJson.required(revision, "revision"), WireJson.required(phase, "phase"), disposition, origin,
                    WireJson.required(timing, "timing"), WireJson.required(blockers, "blockers"));
        }
    }
}

/**
 * Immutable causal origin of a progress record with independent identity and settlement.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RuntimeLifecycleProgressOrigin(
    /** Kind of the originating progress record. */
    @JsonProperty("kind") String kind,
    /** Identifier of the originating progress record. */
    @JsonProperty("progressId") String progressId
) {

    /** {@return a new builder requiring calls to {@code kind, progressId}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String kind;
        private String progressId;

        /**
         * Required, non-null {@code kind}: Kind of the originating progress record.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder kind(String value) {
            this.kind = value;
            return this;
        }

        /**
         * Required, non-null {@code progressId}: Identifier of the originating progress record.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder progressId(String value) {
            this.progressId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RuntimeLifecycleProgressOrigin build() {
            return new RuntimeLifecycleProgressOrigin(WireJson.required(kind, "kind"), WireJson.required(progressId, "progressId"));
        }
    }
}

/**
 * Fixed timestamps for one observed progress revision.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RuntimeLifecycleProgressTiming(
    /** ISO 8601 timestamp when the progress record began. */
    @JsonProperty("startedAt") OffsetDateTime startedAt,
    /** ISO 8601 timestamp when the current phase began. */
    @JsonProperty("phaseStartedAt") OffsetDateTime phaseStartedAt,
    /** ISO 8601 timestamp when this progress revision was recorded. */
    @JsonProperty("transitionedAt") OffsetDateTime transitionedAt
) {

    /** {@return a new builder requiring calls to {@code startedAt, phaseStartedAt, transitionedAt}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private OffsetDateTime startedAt;
        private OffsetDateTime phaseStartedAt;
        private OffsetDateTime transitionedAt;

        /**
         * Required, non-null {@code startedAt}: ISO 8601 timestamp when the progress record began.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder startedAt(OffsetDateTime value) {
            this.startedAt = value;
            return this;
        }

        /**
         * Required, non-null {@code phaseStartedAt}: ISO 8601 timestamp when the current phase began.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder phaseStartedAt(OffsetDateTime value) {
            this.phaseStartedAt = value;
            return this;
        }

        /**
         * Required, non-null {@code transitionedAt}: ISO 8601 timestamp when this progress revision was recorded.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder transitionedAt(OffsetDateTime value) {
            this.transitionedAt = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RuntimeLifecycleProgressTiming build() {
            return new RuntimeLifecycleProgressTiming(WireJson.required(startedAt, "startedAt"), WireJson.required(phaseStartedAt, "phaseStartedAt"),
                    WireJson.required(transitionedAt, "transitionedAt"));
        }
    }
}
