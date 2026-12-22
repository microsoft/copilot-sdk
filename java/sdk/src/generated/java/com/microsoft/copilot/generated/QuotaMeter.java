/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: session-events.schema.json

package com.microsoft.copilot.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * One provider-reported allowance, independent of whether the service permits access.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public record QuotaMeter(
    /** Provider quota identifier, for example premium_interactions. */
    @JsonProperty("id") String id,
    /** Length of the quota window as an ISO 8601 duration, such as P1W or P1M. Does not imply a reset time. */
    @JsonProperty("windowDuration") String windowDuration,
    /** Display label for the window, such as "Weekly" or "Monthly". */
    @JsonProperty("windowDisplayName") String windowDisplayName,
    /** Percentage remaining, or null if unknown or unlimited. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("percentRemaining") Double percentRemaining,
    /** Whether the configured entitlement is uncapped. Shared limits may still constrain the balance. */
    @JsonProperty("unlimited") Boolean unlimited,
    /** Reset time in ISO 8601 format, when reported. */
    @JsonProperty("resetsAt") String resetsAt
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    public QuotaMeter {}

    /**
     * Returns a named builder.
     * @return a new builder
     * @since 2.0.0
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named construction for this record.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String id;
        private String windowDuration;
        private String windowDisplayName;
        private Double percentRemaining;
        private boolean $presence3;
        private Boolean unlimited;
        private String resetsAt;

        /**
         * Sets the {@code id} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Sets the {@code windowDuration} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder windowDuration(String value) {
            this.windowDuration = value;
            return this;
        }

        /**
         * Sets the {@code windowDisplayName} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder windowDisplayName(String value) {
            this.windowDisplayName = value;
            return this;
        }

        /**
         * Sets the {@code percentRemaining} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder percentRemaining(Double value) {
            this.percentRemaining = value;
            this.$presence3 = true;
            return this;
        }

        /**
         * Sets the {@code unlimited} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder unlimited(Boolean value) {
            this.unlimited = value;
            return this;
        }

        /**
         * Sets the {@code resetsAt} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder resetsAt(String value) {
            this.resetsAt = value;
            return this;
        }

        /**
         * Builds a record after checking required property presence.
         * @return a new record
         * @throws IllegalStateException if a required property is missing
         * @since 2.0.0
         */
        public QuotaMeter build() {
            if (id == null) throw new IllegalStateException("Missing required property: id");
            if (!$presence3) throw new IllegalStateException("Missing required property: percentRemaining");
            if (unlimited == null) throw new IllegalStateException("Missing required property: unlimited");
            return new QuotaMeter(id, windowDuration, windowDisplayName, percentRemaining, unlimited, resetsAt);
        }
    }
}
