/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: session-events.schema.json

package com.microsoft.copilot.generated;

/**
 * Allowed values for the `ToolExecutionStartToolDescriptionMetaUIVisibility` enumeration.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public enum ToolExecutionStartToolDescriptionMetaUIVisibility {
    /** The {@code model} variant. */
    MODEL("model"),
    /** The {@code app} variant. */
    APP("app");

    private final String value;
    ToolExecutionStartToolDescriptionMetaUIVisibility(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static ToolExecutionStartToolDescriptionMetaUIVisibility fromValue(String value) {
        return WireJson.enumValue(values(), ToolExecutionStartToolDescriptionMetaUIVisibility::getValue, value, "ToolExecutionStartToolDescriptionMetaUIVisibility");
    }
}
