/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: session-events.schema.json

package com.microsoft.copilot.generated;

/**
 * Model-facing role of an instruction supplied by the owning host.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public enum HostInstructionRole {
    /** The {@code system} variant. */
    SYSTEM("system"),
    /** The {@code developer} variant. */
    DEVELOPER("developer");

    private final String value;
    HostInstructionRole(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static HostInstructionRole fromValue(String value) {
        return WireJson.enumValue(values(), HostInstructionRole::getValue, value, "HostInstructionRole");
    }
}
