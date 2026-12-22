/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

/**
 * Transport exposed by a locally launched package
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public enum McpPlanPackageTransport {
    /** The {@code stdio} variant. */
    STDIO("stdio");

    private final String value;
    McpPlanPackageTransport(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static McpPlanPackageTransport fromValue(String value) {
        return WireJson.enumValue(values(), McpPlanPackageTransport::getValue, value, "McpPlanPackageTransport");
    }
}
