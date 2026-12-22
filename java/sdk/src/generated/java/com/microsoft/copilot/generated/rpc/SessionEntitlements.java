/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Billing and feature entitlements evaluated for this session's credentials and providers.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionEntitlements(
    /** Whether the account uses the free limited Copilot plan. */
    @JsonProperty("isFreeUser") Boolean isFreeUser,
    /** Whether the account uses token-based billing. */
    @JsonProperty("isTbbUser") Boolean isTbbUser,
    /** Resolved Copilot plan tier. */
    @JsonProperty("planTier") SessionQuotaPlanTier planTier,
    /** Whether the account can sign up for Copilot Free. */
    @JsonProperty("canSignupForCopilotFree") Boolean canSignupForCopilotFree,
    /** Whether dynamic workflows are enabled for the active account. */
    @JsonProperty("dynamicWorkflowsEnabled") Boolean dynamicWorkflowsEnabled,
    /** Whether dynamic workflows are visible under the session's feature flags. */
    @JsonProperty("dynamicWorkflowsUiVisible") Boolean dynamicWorkflowsUiVisible,
    /** Upgrade link for a free account. */
    @JsonProperty("upgradeUrl") String upgradeUrl
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    SessionEntitlements {}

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
        private Boolean isFreeUser;
        private Boolean isTbbUser;
        private SessionQuotaPlanTier planTier;
        private Boolean canSignupForCopilotFree;
        private Boolean dynamicWorkflowsEnabled;
        private Boolean dynamicWorkflowsUiVisible;
        private String upgradeUrl;

        /**
         * Sets the {@code isFreeUser} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder isFreeUser(Boolean value) {
            this.isFreeUser = value;
            return this;
        }

        /**
         * Sets the {@code isTbbUser} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder isTbbUser(Boolean value) {
            this.isTbbUser = value;
            return this;
        }

        /**
         * Sets the {@code planTier} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder planTier(SessionQuotaPlanTier value) {
            this.planTier = value;
            return this;
        }

        /**
         * Sets the {@code canSignupForCopilotFree} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder canSignupForCopilotFree(Boolean value) {
            this.canSignupForCopilotFree = value;
            return this;
        }

        /**
         * Sets the {@code dynamicWorkflowsEnabled} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder dynamicWorkflowsEnabled(Boolean value) {
            this.dynamicWorkflowsEnabled = value;
            return this;
        }

        /**
         * Sets the {@code dynamicWorkflowsUiVisible} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder dynamicWorkflowsUiVisible(Boolean value) {
            this.dynamicWorkflowsUiVisible = value;
            return this;
        }

        /**
         * Sets the {@code upgradeUrl} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder upgradeUrl(String value) {
            this.upgradeUrl = value;
            return this;
        }

        /**
         * Builds a record after checking required property presence.
         * @return a new record
         * @throws IllegalStateException if a required property is missing
         * @since 2.0.0
         */
        public SessionEntitlements build() {
            if (isFreeUser == null) throw new IllegalStateException("Missing required property: isFreeUser");
            if (isTbbUser == null) throw new IllegalStateException("Missing required property: isTbbUser");
            if (planTier == null) throw new IllegalStateException("Missing required property: planTier");
            if (canSignupForCopilotFree == null) throw new IllegalStateException("Missing required property: canSignupForCopilotFree");
            if (dynamicWorkflowsEnabled == null) throw new IllegalStateException("Missing required property: dynamicWorkflowsEnabled");
            if (dynamicWorkflowsUiVisible == null) throw new IllegalStateException("Missing required property: dynamicWorkflowsUiVisible");
            return new SessionEntitlements(isFreeUser, isTbbUser, planTier, canSignupForCopilotFree, dynamicWorkflowsEnabled, dynamicWorkflowsUiVisible, upgradeUrl);
        }
    }
}
