/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: session-events.schema.json

package com.microsoft.copilot.generated;

/**
 * The session mode the agent is operating in
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public enum SessionMode {
    /** The {@code interactive} variant. */
    INTERACTIVE("interactive"),
    /** The {@code plan} variant. */
    PLAN("plan"),
    /** The {@code autopilot} variant. */
    AUTOPILOT("autopilot");

    private final String value;
    SessionMode(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SessionMode fromValue(String value) {
        return WireJson.enumValue(values(), SessionMode::getValue, value, "SessionMode");
    }
}
