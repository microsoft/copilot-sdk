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
 * The persisted result of a skill source installation.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SkillResourceInstallResult(
    /** Source classification. */
    @JsonProperty("kind") SkillResourceInstallKind kind,
    /** Installed definition path or registered directory. */
    @JsonProperty("path") String path,
    /** Skill name, absent for a registered directory. */
    @JsonProperty("name") String name,
    /** Destination scope, absent for a registered directory. */
    @JsonProperty("scope") SkillResourceInstallScope scope
) {

    /** {@return a new builder requiring calls to {@code kind, path}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private SkillResourceInstallKind kind;
        private String path;
        private String name;
        private SkillResourceInstallScope scope;

        /**
         * Required, non-null {@code kind}: Source classification.
         */
        public Builder kind(SkillResourceInstallKind value) {
            this.kind = value;
            return this;
        }

        /**
         * Required, non-null {@code path}: Installed definition path or registered directory.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Optional {@code name}: Skill name, absent for a registered directory.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Optional {@code scope}: Destination scope, absent for a registered directory.
         */
        public Builder scope(SkillResourceInstallScope value) {
            this.scope = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SkillResourceInstallResult build() {
            return new SkillResourceInstallResult(WireJson.required(kind, "kind"), WireJson.required(path, "path"), name, scope);
        }
    }
}

/**
 * The source of an installed or registered skill.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SkillResourceInstallKind {
    /** The {@code file} variant. */
    FILE("file"),
    /** The {@code url} variant. */
    URL("url"),
    /** The {@code directory} variant. */
    DIRECTORY("directory");

    private final String value;
    SkillResourceInstallKind(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SkillResourceInstallKind fromValue(String value) {
        return WireJson.enumValue(values(), SkillResourceInstallKind::getValue, value, "SkillResourceInstallKind");
    }
}

/**
 * The personal or project destination of an installed skill.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SkillResourceInstallScope {
    /** The {@code personal} variant. */
    PERSONAL("personal"),
    /** The {@code project} variant. */
    PROJECT("project");

    private final String value;
    SkillResourceInstallScope(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SkillResourceInstallScope fromValue(String value) {
        return WireJson.enumValue(values(), SkillResourceInstallScope::getValue, value, "SkillResourceInstallScope");
    }
}
