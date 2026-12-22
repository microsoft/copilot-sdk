/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

/**
 * Controls whether an account quota read can contact the provider.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public enum QuotaCachePolicy {
    /** The {@code default} variant. */
    DEFAULT("default"),
    /** The {@code cacheOnly} variant. */
    CACHEONLY("cacheOnly"),
    /** The {@code refresh} variant. */
    REFRESH("refresh");

    private final String value;
    QuotaCachePolicy(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static QuotaCachePolicy fromValue(String value) {
        return WireJson.enumValue(values(), QuotaCachePolicy::getValue, value, "QuotaCachePolicy");
    }
}
