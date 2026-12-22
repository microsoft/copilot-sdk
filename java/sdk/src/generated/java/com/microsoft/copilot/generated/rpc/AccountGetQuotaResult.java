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
import com.microsoft.copilot.generated.QuotaDetails;
import com.microsoft.copilot.generated.QuotaMeter;
import java.util.List;
import java.util.Map;

/**
 * Quota for the current or selected account.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public record AccountGetQuotaResult(
    /** Known allowances. An empty list does not imply exhaustion. */
    @JsonProperty("meters") List<QuotaMeter> meters,
    /** Provider-specific information, omitted when no readings are available. */
    @JsonProperty("details") QuotaDetails details,
    /** Deprecated: use meters for allowances or details.snapshots for GitHub Copilot budgets. This map contains only monthly Copilot snapshots. */
    @Deprecated
    @JsonProperty("quotaSnapshots") Map<String, AccountQuotaSnapshot> quotaSnapshots
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    public AccountGetQuotaResult {}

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
        private Map<String, AccountQuotaSnapshot> quotaSnapshots;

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
         * Sets the {@code quotaSnapshots} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder quotaSnapshots(Map<String, AccountQuotaSnapshot> value) {
            this.quotaSnapshots = value;
            return this;
        }

        /**
         * Builds a record after checking required property presence.
         * @return a new record
         * @throws IllegalStateException if a required property is missing
         * @since 2.0.0
         */
        public AccountGetQuotaResult build() {
            if (meters == null) throw new IllegalStateException("Missing required property: meters");
            if (quotaSnapshots == null) throw new IllegalStateException("Missing required property: quotaSnapshots");
            return new AccountGetQuotaResult(meters, details, quotaSnapshots);
        }
    }
}
