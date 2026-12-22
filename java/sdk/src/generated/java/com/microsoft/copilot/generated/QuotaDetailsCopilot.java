/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/**
 * GitHub Copilot budgets and usage limits.
 *
 * @since 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class QuotaDetailsCopilot extends QuotaDetails {

    @JsonProperty("provider")
    private final String provider = "copilot";

    @Override
    public String getProvider() { return provider; }

    /** Current budgets keyed by quota identifier. */
    @JsonProperty("snapshots")
    private Map<String, CopilotQuotaSnapshot> snapshots;

    public Map<String, CopilotQuotaSnapshot> getSnapshots() { return snapshots; }
    public void setSnapshots(Map<String, CopilotQuotaSnapshot> snapshots) { this.snapshots = snapshots; }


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
        private Map<String, CopilotQuotaSnapshot> snapshots;

        /**
         * Sets the {@code snapshots} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder snapshots(Map<String, CopilotQuotaSnapshot> value) {
            this.snapshots = value;
            return this;
        }

        /**
         * Builds a variant after checking required property presence.
         * @return a new variant
         * @throws IllegalStateException if a required property is missing
         * @since 2.0.0
         */
        public QuotaDetailsCopilot build() {
            if (snapshots == null) throw new IllegalStateException("Missing required property: snapshots");
            QuotaDetailsCopilot instance = new QuotaDetailsCopilot();
            instance.setSnapshots(snapshots);
            return instance;
        }
    }
}
