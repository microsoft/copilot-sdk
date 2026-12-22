/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: session-events.schema.json

package com.microsoft.copilot.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Current account quota, including the latest available readings from the provider.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public record Quota(
    /** Known allowances. An empty list does not imply exhaustion. */
    @JsonProperty("meters") List<QuotaMeter> meters,
    /** Provider-specific information, omitted when no readings are available. */
    @JsonProperty("details") QuotaDetails details
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    public Quota {}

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
        private List<QuotaMeter> meters;
        private QuotaDetails details;

        /**
         * Sets the {@code meters} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder meters(List<QuotaMeter> value) {
            this.meters = value;
            return this;
        }

        /**
         * Sets the {@code details} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder details(QuotaDetails value) {
            this.details = value;
            return this;
        }

        /**
         * Builds a record after checking required property presence.
         * @return a new record
         * @throws IllegalStateException if a required property is missing
         * @since 2.0.0
         */
        public Quota build() {
            if (meters == null) throw new IllegalStateException("Missing required property: meters");
            return new Quota(meters, details);
        }
    }
}
