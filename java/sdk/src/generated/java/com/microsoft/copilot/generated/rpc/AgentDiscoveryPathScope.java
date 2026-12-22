/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

/**
 * Which tier this directory belongs to
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public enum AgentDiscoveryPathScope {
    /** The {@code user} variant. */
    USER("user"),
    /** The {@code project} variant. */
    PROJECT("project");

    private final String value;
    AgentDiscoveryPathScope(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static AgentDiscoveryPathScope fromValue(String value) {
        return WireJson.enumValue(values(), AgentDiscoveryPathScope::getValue, value, "AgentDiscoveryPathScope");
    }
}
