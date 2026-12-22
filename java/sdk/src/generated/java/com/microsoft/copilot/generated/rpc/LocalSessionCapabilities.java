/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.microsoft.copilot.generated.CopilotQuotaSnapshot;
import java.util.List;
import java.util.Map;

/**
 * This runtime's current session capabilities, in the `SessionCapabilities` shape.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record LocalSessionCapabilities(
    /** Billing and feature entitlements for the active session. */
    @JsonProperty("entitlements") SessionEntitlements entitlements,
    /** Cached budgets for the same account as the entitlements, keyed by quota identifier. */
    @JsonProperty("snapshots") Map<String, CopilotQuotaSnapshot> snapshots,
    /** Original provider readings for the active account, including observation times. */
    @JsonProperty("providerQuotas") List<ProviderQuotaState> providerQuotas,
    /** UI capabilities of this runtime's session representation. */
    @JsonProperty("ui") LocalSessionUICapabilities ui
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    LocalSessionCapabilities {}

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
        private SessionEntitlements entitlements;
        private Map<String, CopilotQuotaSnapshot> snapshots;
        private List<ProviderQuotaState> providerQuotas;
        private LocalSessionUICapabilities ui;

        /**
         * Sets the {@code entitlements} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder entitlements(SessionEntitlements value) {
            this.entitlements = value;
            return this;
        }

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
         * Sets the {@code providerQuotas} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder providerQuotas(List<ProviderQuotaState> value) {
            this.providerQuotas = value;
            return this;
        }

        /**
         * Sets the {@code ui} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder ui(LocalSessionUICapabilities value) {
            this.ui = value;
            return this;
        }

        /**
         * Builds a record after checking required property presence.
         * @return a new record
         * @throws IllegalStateException if a required property is missing
         * @since 2.0.0
         */
        public LocalSessionCapabilities build() {
            if (entitlements == null) throw new IllegalStateException("Missing required property: entitlements");
            if (snapshots == null) throw new IllegalStateException("Missing required property: snapshots");
            if (ui == null) throw new IllegalStateException("Missing required property: ui");
            return new LocalSessionCapabilities(entitlements, snapshots, providerQuotas, ui);
        }
    }
}
