/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

/**
 * Copilot plan tier of the session account.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SessionQuotaPlanTier {
    /** The {@code free} variant. */
    FREE("free"),
    /** The {@code edu} variant. */
    EDU("edu"),
    /** The {@code pro} variant. */
    PRO("pro"),
    /** The {@code pro_plus} variant. */
    PRO_PLUS("pro_plus"),
    /** The {@code business} variant. */
    BUSINESS("business"),
    /** The {@code enterprise} variant. */
    ENTERPRISE("enterprise"),
    /** The {@code access} variant. */
    ACCESS("access"),
    /** The {@code max} variant. */
    MAX("max"),
    /** The {@code unknown} variant. */
    UNKNOWN("unknown");

    private final String value;
    SessionQuotaPlanTier(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SessionQuotaPlanTier fromValue(String value) {
        return WireJson.enumValue(values(), SessionQuotaPlanTier::getValue, value, "SessionQuotaPlanTier");
    }
}
