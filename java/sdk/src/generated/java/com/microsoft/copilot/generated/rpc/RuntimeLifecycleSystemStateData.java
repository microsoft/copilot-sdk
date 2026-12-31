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
 * Experimental, observational-only state of one runtime system after an operation transition. Observation and delivery never control runtime work. Process death, diagnostic projection loss, transport loss, or serialization failure can prevent external delivery.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RuntimeLifecycleSystemStateData(
    /** Session whose lifecycle owns this system. */
    @JsonProperty("sessionId") String sessionId,
    /** Opaque identity for one session registry generation. */
    @JsonProperty("incarnationId") String incarnationId,
    /** Stable subsystem identifier. */
    @JsonProperty("system") String system,
    /** Orders every observed change to this system in the incarnation. */
    @JsonProperty("systemRevision") Long systemRevision,
    /** Authoritative condition retained after this change. Initial shared values are `current`, `disabled`, `degraded`, and `quiescent`; integrations can add bounded values as the contract matures. */
    @JsonProperty("condition") String condition,
    /** Operation transition that produced this system revision. */
    @JsonProperty("changedOperation") RuntimeLifecycleOperation changedOperation,
    /** Complete active operation set after applying the change. */
    @JsonProperty("activeOperations") List<RuntimeLifecycleOperation> activeOperations
) {

    /**
     * {@return a new builder requiring calls to {@code sessionId, incarnationId, system, systemRevision,
     * changedOperation, activeOperations}}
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
        private String system;
        private Long systemRevision;
        private String condition;
        private RuntimeLifecycleOperation changedOperation;
        private List<RuntimeLifecycleOperation> activeOperations;

        /**
         * Required, non-null {@code sessionId}: Session whose lifecycle owns this system.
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
         * Required, non-null {@code system}: Stable subsystem identifier.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder system(String value) {
            this.system = value;
            return this;
        }

        /**
         * Required, non-null {@code systemRevision}: Orders every observed change to this system in the incarnation.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder systemRevision(Long value) {
            this.systemRevision = value;
            return this;
        }

        /**
         * Optional {@code condition}: Authoritative condition retained after this change. Initial shared values are
         * `current`, `disabled`, `degraded`, and `quiescent`; integrations can add bounded values as the contract
         * matures.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder condition(String value) {
            this.condition = value;
            return this;
        }

        /**
         * Required, non-null {@code changedOperation}: Operation transition that produced this system revision.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder changedOperation(RuntimeLifecycleOperation value) {
            this.changedOperation = value;
            return this;
        }

        /**
         * Required, non-null {@code activeOperations}: Complete active operation set after applying the change.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder activeOperations(List<RuntimeLifecycleOperation> value) {
            this.activeOperations = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RuntimeLifecycleSystemStateData build() {
            return new RuntimeLifecycleSystemStateData(WireJson.required(sessionId, "sessionId"), WireJson.required(incarnationId, "incarnationId"), WireJson.required(system, "system"),
                    WireJson.required(systemRevision, "systemRevision"), condition, WireJson.required(changedOperation, "changedOperation"), WireJson.required(activeOperations, "activeOperations"));
        }
    }
}

/**
 * Observed state of one readiness or convergence operation.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RuntimeLifecycleOperation(
    /** Opaque operation identifier, unique within the lifecycle incarnation and system. */
    @JsonProperty("operationId") String operationId,
    /** Orders transitions of this operation. */
    @JsonProperty("operationRevision") Long operationRevision,
    /** System-owned reason the operation started. */
    @JsonProperty("trigger") String trigger,
    /** System-owned lifecycle stage. */
    @JsonProperty("phase") String phase,
    /** System-owned production boundary within the phase. */
    @JsonProperty("step") String step,
    /** How the operation ended. Absent while the operation remains active. */
    @JsonProperty("disposition") RuntimeLifecycleDisposition disposition,
    /** Timestamps recorded by the lifecycle service for this operation revision. */
    @JsonProperty("timing") RuntimeLifecycleOperationTiming timing,
    /** Complete dependency blocker set after this operation change. */
    @JsonProperty("blockers") List<RuntimeLifecycleBlocker> blockers
) {

    /**
     * {@return a new builder requiring calls to {@code operationId, operationRevision, trigger, phase, step, timing,
     * blockers}}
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
        private String operationId;
        private Long operationRevision;
        private String trigger;
        private String phase;
        private String step;
        private RuntimeLifecycleDisposition disposition;
        private RuntimeLifecycleOperationTiming timing;
        private List<RuntimeLifecycleBlocker> blockers;

        /**
         * Required, non-null {@code operationId}: Opaque operation identifier, unique within the lifecycle incarnation
         * and system.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder operationId(String value) {
            this.operationId = value;
            return this;
        }

        /**
         * Required, non-null {@code operationRevision}: Orders transitions of this operation.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder operationRevision(Long value) {
            this.operationRevision = value;
            return this;
        }

        /**
         * Required, non-null {@code trigger}: System-owned reason the operation started.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder trigger(String value) {
            this.trigger = value;
            return this;
        }

        /**
         * Required, non-null {@code phase}: System-owned lifecycle stage.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder phase(String value) {
            this.phase = value;
            return this;
        }

        /**
         * Required, non-null {@code step}: System-owned production boundary within the phase.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder step(String value) {
            this.step = value;
            return this;
        }

        /**
         * Optional {@code disposition}: How the operation ended. Absent while the operation remains active.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder disposition(RuntimeLifecycleDisposition value) {
            this.disposition = value;
            return this;
        }

        /**
         * Required, non-null {@code timing}: Timestamps recorded by the lifecycle service for this operation revision.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder timing(RuntimeLifecycleOperationTiming value) {
            this.timing = value;
            return this;
        }

        /**
         * Required, non-null {@code blockers}: Complete dependency blocker set after this operation change.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder blockers(List<RuntimeLifecycleBlocker> value) {
            this.blockers = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RuntimeLifecycleOperation build() {
            return new RuntimeLifecycleOperation(WireJson.required(operationId, "operationId"), WireJson.required(operationRevision, "operationRevision"), WireJson.required(trigger, "trigger"),
                    WireJson.required(phase, "phase"), WireJson.required(step, "step"), disposition, WireJson.required(timing, "timing"), WireJson.required(blockers, "blockers"));
        }
    }
}

/**
 * Fixed timestamps for one observed operation revision.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RuntimeLifecycleOperationTiming(
    /** ISO 8601 timestamp when the operation began. */
    @JsonProperty("startedAt") OffsetDateTime startedAt,
    /** ISO 8601 timestamp when the current phase began. */
    @JsonProperty("phaseStartedAt") OffsetDateTime phaseStartedAt,
    /** ISO 8601 timestamp when this operation revision was recorded. */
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
         * Required, non-null {@code startedAt}: ISO 8601 timestamp when the operation began.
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
         * Required, non-null {@code transitionedAt}: ISO 8601 timestamp when this operation revision was recorded.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder transitionedAt(OffsetDateTime value) {
            this.transitionedAt = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RuntimeLifecycleOperationTiming build() {
            return new RuntimeLifecycleOperationTiming(WireJson.required(startedAt, "startedAt"), WireJson.required(phaseStartedAt, "phaseStartedAt"),
                    WireJson.required(transitionedAt, "transitionedAt"));
        }
    }
}
