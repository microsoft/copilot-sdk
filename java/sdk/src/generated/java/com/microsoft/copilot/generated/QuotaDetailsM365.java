/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Microsoft 365 Copilot AI credits.
 *
 * @since 1.0.0
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class QuotaDetailsM365 extends QuotaDetails {

    @JsonProperty("provider")
    private final String provider = "m365";

    @Override
    public String getProvider() { return provider; }

    /** Identifier of the Microsoft 365 model provider for this account. */
    @JsonProperty("providerId")
    private String providerId;

    /** Enterprise snapshot from the quota endpoint, when available. */
    @JsonProperty("snapshot")
    private M365QuotaSnapshot snapshot;

    /** Last inference admission header. Usage predates the request and no balance is reported. */
    @JsonProperty("admission")
    private M365QuotaSnapshot admission;

    /** Outcome of the last quota endpoint request, independent of the service's access decision. */
    @JsonProperty("acquisitionStatus")
    private M365QuotaAcquisitionStatus acquisitionStatus;

    /** HTTP status of the quota endpoint response. */
    @JsonProperty("httpStatus")
    private Long httpStatus;

    /** Service error code or reason the quota snapshot could not be retrieved. */
    @JsonProperty("acquisitionError")
    private String acquisitionError;

    public String getProviderId() { return providerId; }
    public void setProviderId(String providerId) { this.providerId = providerId; }

    public M365QuotaSnapshot getSnapshot() { return snapshot; }
    public void setSnapshot(M365QuotaSnapshot snapshot) { this.snapshot = snapshot; }

    public M365QuotaSnapshot getAdmission() { return admission; }
    public void setAdmission(M365QuotaSnapshot admission) { this.admission = admission; }

    public M365QuotaAcquisitionStatus getAcquisitionStatus() { return acquisitionStatus; }
    public void setAcquisitionStatus(M365QuotaAcquisitionStatus acquisitionStatus) { this.acquisitionStatus = acquisitionStatus; }

    public Long getHttpStatus() { return httpStatus; }
    public void setHttpStatus(Long httpStatus) { this.httpStatus = httpStatus; }

    public String getAcquisitionError() { return acquisitionError; }
    public void setAcquisitionError(String acquisitionError) { this.acquisitionError = acquisitionError; }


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
        private String providerId;
        private M365QuotaSnapshot snapshot;
        private M365QuotaSnapshot admission;
        private M365QuotaAcquisitionStatus acquisitionStatus;
        private Long httpStatus;
        private String acquisitionError;

        /**
         * Sets the {@code providerId} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder providerId(String value) {
            this.providerId = value;
            return this;
        }

        /**
         * Sets the {@code snapshot} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder snapshot(M365QuotaSnapshot value) {
            this.snapshot = value;
            return this;
        }

        /**
         * Sets the {@code admission} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder admission(M365QuotaSnapshot value) {
            this.admission = value;
            return this;
        }

        /**
         * Sets the {@code acquisitionStatus} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder acquisitionStatus(M365QuotaAcquisitionStatus value) {
            this.acquisitionStatus = value;
            return this;
        }

        /**
         * Sets the {@code httpStatus} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder httpStatus(Long value) {
            this.httpStatus = value;
            return this;
        }

        /**
         * Sets the {@code acquisitionError} property.
         * @param value the property value
         * @return this builder
         * @since 2.0.0
         */
        public Builder acquisitionError(String value) {
            this.acquisitionError = value;
            return this;
        }

        /**
         * Builds a variant after checking required property presence.
         * @return a new variant
         * @throws IllegalStateException if a required property is missing
         * @since 2.0.0
         */
        public QuotaDetailsM365 build() {
            if (providerId == null) throw new IllegalStateException("Missing required property: providerId");
            QuotaDetailsM365 instance = new QuotaDetailsM365();
            instance.setProviderId(providerId);
            instance.setSnapshot(snapshot);
            instance.setAdmission(admission);
            instance.setAcquisitionStatus(acquisitionStatus);
            instance.setHttpStatus(httpStatus);
            instance.setAcquisitionError(acquisitionError);
            return instance;
        }
    }
}
