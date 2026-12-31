/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: session-events.schema.json

package com.microsoft.copilot.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.microsoft.copilot.CopilotExperimental;

/**
 * Session event "session.fusion_completed". Experimental durable aggregate outcome of a HydraFusion turn. Phase-free Single reports completed, degraded, failed, or cancelled; staged patterns emit this event only on successful or degraded completion.
 *
 * @apiNote This event type is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionFusionCompletedEvent extends SessionEvent {

    @Override
    public String getType() { return "session.fusion_completed"; }

    @JsonProperty("data")
    private SessionFusionCompletedEventData data;

    public SessionFusionCompletedEventData getData() { return data; }
    public void setData(SessionFusionCompletedEventData data) { this.data = data; }

    /** Data payload for {@link SessionFusionCompletedEvent}. */
    @CopilotExperimental
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record SessionFusionCompletedEventData(
        /** Stable identifier for the completed HydraFusion turn. */
        @JsonProperty("fusionId") String fusionId,
        /** Idempotency identifier for completion; a phase-free Single has no commit replay. */
        @JsonProperty("commitId") String commitId,
        /** Identifier of the session turn associated with the completion. */
        @JsonProperty("turnId") String turnId,
        /** Synthetic HydraFusion model selected for the session. */
        @JsonProperty("syntheticModel") String syntheticModel,
        /** HydraFusion orchestration pattern executed for the turn. */
        @JsonProperty("pattern") FusionPattern pattern,
        /** Stable aggregate outcome. Phase-free Single reports completed, degraded, failed, or cancelled; staged patterns emit this event only on successful or degraded completion. */
        @JsonProperty("outcome") String outcome,
        /** Phase whose output supplied the final content, or null for a phase-free Single. */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("finalSourcePhaseId") String finalSourcePhaseId,
        /** Concrete model that supplied the authoritative final content. */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("finalSourceModel") String finalSourceModel,
        /** Concrete model recommended for eligible follow-up turns. */
        @JsonProperty("followUpModel") String followUpModel,
        /** Reason the turn used a degraded route, when applicable. */
        @JsonInclude(JsonInclude.Include.ALWAYS)
        @JsonProperty("degradedReason") String degradedReason,
        /** Number of concrete phases attempted by the turn. */
        @JsonProperty("phaseCount") Long phaseCount,
        /** Total concrete model requests made by the turn. */
        @JsonProperty("requestCount") Long requestCount,
        /** Total input tokens consumed by the turn. */
        @JsonProperty("inputTokens") Long inputTokens,
        /** Total output tokens produced by the turn. */
        @JsonProperty("outputTokens") Long outputTokens,
        /** Total cached input tokens reported by the turn. */
        @JsonProperty("cachedTokens") Long cachedTokens,
        /** Total tokens written to prompt cache by the turn. */
        @JsonProperty("cacheWriteTokens") Long cacheWriteTokens,
        /** Total normalized AI-unit cost reported by the turn, in nano-AIU. */
        @JsonProperty("totalNanoAiu") Double totalNanoAiu,
        /** Total elapsed execution time for the HydraFusion turn in milliseconds. */
        @JsonProperty("durationMs") Double durationMs,
        /** True when the committed first pass ended with background work outstanding, so that work's completion notifications continue the conversation; absent otherwise. */
        @CopilotExperimental
        @JsonProperty("awaitingBackgroundWork") Boolean awaitingBackgroundWork,
        /** True when a person rejected a tool call and stopped the phase selected for this commit. This does not imply a degraded route. A permission reply labelled decisionContext.source "human_response", or carrying no label, counts. A reply labelled with another source, such as an unattended fallback, and a declined plan do not, so absence does not show the phase ran uninterrupted. */
        @CopilotExperimental
        @JsonProperty("haltedByUser") Boolean haltedByUser,
        /** Why the committed first pass was not reviewed, when the turn skipped its judge or critic: user_halted, awaiting_background_work, selection_changed or read_only_first_pass; absent when the turn ran its review or had none to run. */
        @CopilotExperimental
        @JsonProperty("reviewSkippedReason") String reviewSkippedReason,
        /** Planned reasoning effort of an ordinary Single turn, which has no phase record. */
        @CopilotExperimental
        @JsonProperty("reasoningEffort") String reasoningEffort,
        /** Failure category of an ordinary Single turn, which has no phase failure record. */
        @CopilotExperimental
        @JsonProperty("failureReason") String failureReason,
        /** Error reported by a failed ordinary Single turn, when available. */
        @CopilotExperimental
        @JsonProperty("errorMessage") String errorMessage
    ) {

        /**
         * Creates a record positionally.
         * Use {@link #builder()} for named construction.
         */
        public SessionFusionCompletedEventData {}

        /**
         * Returns a named builder.
         * @return a new builder
         * @since 2.0.0
         */
        @com.microsoft.copilot.CopilotExperimental
        public static Builder builder() { return new Builder(); }

        /**
         * Named construction for this record.
         * @since 2.0.0
         */
        @com.microsoft.copilot.CopilotExperimental
        public static final class Builder {
            private Builder() {}
            private String fusionId;
            private String commitId;
            private String turnId;
            private String syntheticModel;
            private FusionPattern pattern;
            private String outcome;
            private String finalSourcePhaseId;
            private boolean $presence6;
            private String finalSourceModel;
            private boolean $presence7;
            private String followUpModel;
            private String degradedReason;
            private boolean $presence9;
            private Long phaseCount;
            private Long requestCount;
            private Long inputTokens;
            private Long outputTokens;
            private Long cachedTokens;
            private Long cacheWriteTokens;
            private Double totalNanoAiu;
            private Double durationMs;
            private Boolean awaitingBackgroundWork;
            private Boolean haltedByUser;
            private String reviewSkippedReason;
            private String reasoningEffort;
            private String failureReason;
            private String errorMessage;

            /**
             * Sets the {@code fusionId} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder fusionId(String value) {
                this.fusionId = value;
                return this;
            }

            /**
             * Sets the {@code commitId} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder commitId(String value) {
                this.commitId = value;
                return this;
            }

            /**
             * Sets the {@code turnId} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder turnId(String value) {
                this.turnId = value;
                return this;
            }

            /**
             * Sets the {@code syntheticModel} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder syntheticModel(String value) {
                this.syntheticModel = value;
                return this;
            }

            /**
             * Sets the {@code pattern} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder pattern(FusionPattern value) {
                this.pattern = value;
                return this;
            }

            /**
             * Sets the {@code outcome} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder outcome(String value) {
                this.outcome = value;
                return this;
            }

            /**
             * Sets the {@code finalSourcePhaseId} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder finalSourcePhaseId(String value) {
                this.finalSourcePhaseId = value;
                this.$presence6 = true;
                return this;
            }

            /**
             * Sets the {@code finalSourceModel} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder finalSourceModel(String value) {
                this.finalSourceModel = value;
                this.$presence7 = true;
                return this;
            }

            /**
             * Sets the {@code followUpModel} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder followUpModel(String value) {
                this.followUpModel = value;
                return this;
            }

            /**
             * Sets the {@code degradedReason} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder degradedReason(String value) {
                this.degradedReason = value;
                this.$presence9 = true;
                return this;
            }

            /**
             * Sets the {@code phaseCount} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder phaseCount(Long value) {
                this.phaseCount = value;
                return this;
            }

            /**
             * Sets the {@code requestCount} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder requestCount(Long value) {
                this.requestCount = value;
                return this;
            }

            /**
             * Sets the {@code inputTokens} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder inputTokens(Long value) {
                this.inputTokens = value;
                return this;
            }

            /**
             * Sets the {@code outputTokens} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder outputTokens(Long value) {
                this.outputTokens = value;
                return this;
            }

            /**
             * Sets the {@code cachedTokens} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder cachedTokens(Long value) {
                this.cachedTokens = value;
                return this;
            }

            /**
             * Sets the {@code cacheWriteTokens} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder cacheWriteTokens(Long value) {
                this.cacheWriteTokens = value;
                return this;
            }

            /**
             * Sets the {@code totalNanoAiu} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder totalNanoAiu(Double value) {
                this.totalNanoAiu = value;
                return this;
            }

            /**
             * Sets the {@code durationMs} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder durationMs(Double value) {
                this.durationMs = value;
                return this;
            }

            /**
             * Sets the {@code awaitingBackgroundWork} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder awaitingBackgroundWork(Boolean value) {
                this.awaitingBackgroundWork = value;
                return this;
            }

            /**
             * Sets the {@code haltedByUser} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder haltedByUser(Boolean value) {
                this.haltedByUser = value;
                return this;
            }

            /**
             * Sets the {@code reviewSkippedReason} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder reviewSkippedReason(String value) {
                this.reviewSkippedReason = value;
                return this;
            }

            /**
             * Sets the {@code reasoningEffort} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder reasoningEffort(String value) {
                this.reasoningEffort = value;
                return this;
            }

            /**
             * Sets the {@code failureReason} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder failureReason(String value) {
                this.failureReason = value;
                return this;
            }

            /**
             * Sets the {@code errorMessage} property.
             * @param value the property value
             * @return this builder
             * @since 2.0.0
             */
            @com.microsoft.copilot.CopilotExperimental
            public Builder errorMessage(String value) {
                this.errorMessage = value;
                return this;
            }

            /**
             * Builds a record after checking required property presence.
             * @return a new record
             * @throws IllegalStateException if a required property is missing
             * @since 2.0.0
             */
            public SessionFusionCompletedEventData build() {
                return new SessionFusionCompletedEventData(WireJson.required(fusionId, "fusionId"), WireJson.required(commitId, "commitId"), WireJson.required(turnId, "turnId"),
                        WireJson.required(syntheticModel, "syntheticModel"), WireJson.required(pattern, "pattern"), WireJson.required(outcome, "outcome"),
                        WireJson.required(finalSourcePhaseId, "finalSourcePhaseId", $presence6), WireJson.required(finalSourceModel, "finalSourceModel", $presence7),
                        WireJson.required(followUpModel, "followUpModel"), WireJson.required(degradedReason, "degradedReason", $presence9), WireJson.required(phaseCount, "phaseCount"),
                        WireJson.required(requestCount, "requestCount"), WireJson.required(inputTokens, "inputTokens"), WireJson.required(outputTokens, "outputTokens"),
                        WireJson.required(cachedTokens, "cachedTokens"), cacheWriteTokens, WireJson.required(totalNanoAiu, "totalNanoAiu"), WireJson.required(durationMs, "durationMs"),
                        awaitingBackgroundWork, haltedByUser, reviewSkippedReason, reasoningEffort, failureReason, errorMessage);
            }
        }
    }
}
