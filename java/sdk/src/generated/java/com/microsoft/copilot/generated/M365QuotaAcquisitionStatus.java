/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: session-events.schema.json

package com.microsoft.copilot.generated;

/**
 * Outcome of the quota request, independent of the service's access and capacity decisions.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public enum M365QuotaAcquisitionStatus {
    /** The {@code succeeded} variant. */
    SUCCEEDED("succeeded"),
    /** The {@code unavailable} variant. */
    UNAVAILABLE("unavailable"),
    /** The {@code failed} variant. */
    FAILED("failed");

    private final String value;
    M365QuotaAcquisitionStatus(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static M365QuotaAcquisitionStatus fromValue(String value) {
        return WireJson.enumValue(values(), M365QuotaAcquisitionStatus::getValue, value, "M365QuotaAcquisitionStatus");
    }
}
