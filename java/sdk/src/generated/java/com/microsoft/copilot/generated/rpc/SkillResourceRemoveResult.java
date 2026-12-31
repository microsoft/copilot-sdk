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
 * The completed skill removal, with conservative disabled-state cleanup.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SkillResourceRemoveResult(
    /** Removed storage tier. */
    @JsonProperty("kind") SkillResourceRemoveKind kind,
    /** Removed definition path or unregistered directory. */
    @JsonProperty("path") String path,
    /** Removed skill name, absent for a registered directory. */
    @JsonProperty("name") String name
) {

    /** {@return a new builder requiring calls to {@code kind, path}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private SkillResourceRemoveKind kind;
        private String path;
        private String name;

        /**
         * Required, non-null {@code kind}: Removed storage tier.
         */
        public Builder kind(SkillResourceRemoveKind value) {
            this.kind = value;
            return this;
        }

        /**
         * Required, non-null {@code path}: Removed definition path or unregistered directory.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Optional {@code name}: Removed skill name, absent for a registered directory.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SkillResourceRemoveResult build() {
            return new SkillResourceRemoveResult(WireJson.required(kind, "kind"), WireJson.required(path, "path"), name);
        }
    }
}

/**
 * The removed skill's storage tier.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SkillResourceRemoveKind {
    /** The {@code directory} variant. */
    DIRECTORY("directory"),
    /** The {@code personal} variant. */
    PERSONAL("personal"),
    /** The {@code project} variant. */
    PROJECT("project");

    private final String value;
    SkillResourceRemoveKind(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SkillResourceRemoveKind fromValue(String value) {
        return WireJson.enumValue(values(), SkillResourceRemoveKind::getValue, value, "SkillResourceRemoveKind");
    }
}
