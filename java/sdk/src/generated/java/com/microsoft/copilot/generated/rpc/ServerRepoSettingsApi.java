/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code repo.settings} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerRepoSettingsApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerRepoSettingsApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Atomically edits one allowed top-level repository setting. Reads the raw file, preserves unrelated keys, applies one scalar or list edit, validates the result and writes under one file lock, so concurrent sibling or list edits are not lost. A malformed or unsafe existing file returns `invalid` without a write; rejected keys, invalid values and I/O errors reject the call.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SettingsEditResult> edit(RepoSettingsEditParams params) {
        return caller.invoke("repo.settings.edit", params, SettingsEditResult.class);
    }

    /**
     * Reads one repository settings file without settings normalization or layering. The existing JSONC parser accepts comments and trailing commas and applies its prototype-safety rules. Missing or blank files return an empty valid config. Invalid files return an empty config with invalid=true; other read failures reject.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<RepoSettingsReadRawResult> readRaw(RepoSettingsReadRawParams params) {
        return caller.invoke("repo.settings.readRaw", params, RepoSettingsReadRawResult.class);
    }

    /**
     * Writes or removes one allowed top-level repository setting through the existing validator and file lock. Preserves unrelated stored keys. Invalid keys, values, existing documents, and I/O errors reject without replacing the file. Deletion requires delete=true; otherwise value must be present.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> writeKey(RepoSettingsWriteKeyParams params) {
        return caller.invoke("repo.settings.writeKey", params, Void.class);
    }

    /**
     * Replaces the repository-overridable settings in one locked write. Allowed keys present in settings are validated and written; allowed keys absent from settings are removed. Other input keys are ignored, and unknown keys already stored in the file remain unchanged. Invalid values or an invalid existing file reject without a partial write.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> writeAll(RepoSettingsWriteAllParams params) {
        return caller.invoke("repo.settings.writeAll", params, Void.class);
    }

}

/**
 * One atomic edit of an allowed top-level repository setting.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = RepoSettingsEditParams.$NullableDeserializer.class)
record RepoSettingsEditParams(
    /** Absolute path of the repository root. */
    @JsonProperty("repoRoot") String repoRoot,
    /** Shared or local repository settings file. */
    @JsonProperty("scope") RepoSettingsEditScope scope,
    /** One canonical top-level repository setting that the allowlist permits. */
    @JsonProperty("key") String key,
    /** Set a scalar, add or remove a string list item, or remove the setting. The handler rejects a missing or incompatible value. */
    @JsonProperty("operation") SettingsEditOperation operation,
    /** Required boolean, string or number for set, required string for add-item and remove-item, and forbidden for remove. The runtime rejects all other JSON values. */
    @JsonProperty("value") Object value,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    RepoSettingsEditParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code repoRoot, scope, key, operation}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String repoRoot;
        private RepoSettingsEditScope scope;
        private String key;
        private SettingsEditOperation operation;
        private Object value;

        /**
         * Required, non-null {@code repoRoot}: Absolute path of the repository root.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder repoRoot(String value) {
            this.repoRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code scope}: Shared or local repository settings file.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder scope(RepoSettingsEditScope value) {
            this.scope = value;
            return this;
        }

        /**
         * Required, non-null {@code key}: One canonical top-level repository setting that the allowlist permits.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder key(String value) {
            this.key = value;
            return this;
        }

        /**
         * Required, non-null {@code operation}: Set a scalar, add or remove a string list item, or remove the setting.
         * The handler rejects a missing or incompatible value.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder operation(SettingsEditOperation value) {
            this.operation = value;
            return this;
        }

        /**
         * Optional {@code value}: Required boolean, string or number for set, required string for add-item and
         * remove-item, and forbidden for remove. The runtime rejects all other JSON values.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder value(Object value) {
            this.value = WireJson.trackNull(this.$explicitNulls, "value", value);
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RepoSettingsEditParams build() {
            return new RepoSettingsEditParams(WireJson.required(repoRoot, "repoRoot"), WireJson.required(scope, "scope"), WireJson.required(key, "key"), WireJson.required(operation, "operation"),
                    value, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, value == null ? "value" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<RepoSettingsEditParams> {
        @Override
        public RepoSettingsEditParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, RepoSettingsEditParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "value");
            return new RepoSettingsEditParams(WireJson.readProperty(context, tree, "repoRoot", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "scope", new com.fasterxml.jackson.core.type.TypeReference<RepoSettingsEditScope>() {}), WireJson.readProperty(context, tree, "key", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "operation", new com.fasterxml.jackson.core.type.TypeReference<SettingsEditOperation>() {}), WireJson.readProperty(context, tree, "value", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), $explicitNulls);
        }
    }
}

/**
 * Which repository settings file to edit.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum RepoSettingsEditScope {
    /** The {@code repo} variant. */
    REPO("repo"),
    /** The {@code local} variant. */
    LOCAL("local");

    private final String value;
    RepoSettingsEditScope(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static RepoSettingsEditScope fromValue(String value) {
        return WireJson.enumValue(values(), RepoSettingsEditScope::getValue, value, "RepoSettingsEditScope");
    }
}

/**
 * Which repository settings file to read.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RepoSettingsReadRawParams(
    /** Absolute path of the repository root. */
    @JsonProperty("repoRoot") String repoRoot,
    /** Use repo for shared settings or local for settings.local.json. Other scopes are rejected. */
    @JsonProperty("scope") String scope
) {

    /** {@return a new builder requiring calls to {@code repoRoot, scope}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String repoRoot;
        private String scope;

        /**
         * Required, non-null {@code repoRoot}: Absolute path of the repository root.
         */
        public Builder repoRoot(String value) {
            this.repoRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code scope}: Use repo for shared settings or local for settings.local.json. Other scopes
         * are rejected.
         */
        public Builder scope(String value) {
            this.scope = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RepoSettingsReadRawParams build() {
            return new RepoSettingsReadRawParams(WireJson.required(repoRoot, "repoRoot"), WireJson.required(scope, "scope"));
        }
    }
}

/**
 * Parsed repository settings without normalization or layering.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RepoSettingsReadRawResult(
    /** Stored JSON values after the existing JSONC parser and prototype-safety checks. Empty when the file is missing, blank, or invalid. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("config") Object config,
    /** True when the file exists but did not parse, so `config` is empty for that reason rather than because nothing is set. */
    @JsonProperty("invalid") Boolean invalid
) {

    /** {@return a new builder requiring calls to {@code config, invalid}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Object config;
        private boolean $presence0;
        private Boolean invalid;

        /**
         * Must call this setter for {@code config}, even if null: Stored JSON values after the existing JSONC parser
         * and prototype-safety checks. Empty when the file is missing, blank, or invalid.
         */
        public Builder config(Object value) {
            this.config = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Required, non-null {@code invalid}: True when the file exists but did not parse, so `config` is empty for
         * that reason rather than because nothing is set.
         */
        public Builder invalid(Boolean value) {
            this.invalid = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RepoSettingsReadRawResult build() {
            return new RepoSettingsReadRawResult(WireJson.required(config, "config", $presence0), WireJson.required(invalid, "invalid"));
        }
    }
}

/**
 * The complete set of repository-overridable settings to store.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RepoSettingsWriteAllParams(
    /** Absolute path of the repository root. */
    @JsonProperty("repoRoot") String repoRoot,
    /** Use repo for shared settings or local for settings.local.json. Other scopes are rejected. */
    @JsonProperty("scope") String scope,
    /** Object of allowed settings to store. Missing allowlisted keys are removed. Other input keys are ignored, while unknown stored keys are preserved. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("settings") Object settings
) {

    /** {@return a new builder requiring calls to {@code repoRoot, scope, settings}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String repoRoot;
        private String scope;
        private Object settings;
        private boolean $presence2;

        /**
         * Required, non-null {@code repoRoot}: Absolute path of the repository root.
         */
        public Builder repoRoot(String value) {
            this.repoRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code scope}: Use repo for shared settings or local for settings.local.json. Other scopes
         * are rejected.
         */
        public Builder scope(String value) {
            this.scope = value;
            return this;
        }

        /**
         * Must call this setter for {@code settings}, even if null: Object of allowed settings to store. Missing
         * allowlisted keys are removed. Other input keys are ignored, while unknown stored keys are preserved.
         */
        public Builder settings(Object value) {
            this.settings = value;
            this.$presence2 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RepoSettingsWriteAllParams build() {
            return new RepoSettingsWriteAllParams(WireJson.required(repoRoot, "repoRoot"), WireJson.required(scope, "scope"), WireJson.required(settings, "settings", $presence2));
        }
    }
}

/**
 * One key to write or remove in a repository settings file.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = RepoSettingsWriteKeyParams.$NullableDeserializer.class)
record RepoSettingsWriteKeyParams(
    /** Absolute path of the repository root. */
    @JsonProperty("repoRoot") String repoRoot,
    /** Use repo for shared settings or local for settings.local.json. Other scopes are rejected. */
    @JsonProperty("scope") String scope,
    /** Canonical top-level key permitted by the repository settings allowlist. */
    @JsonProperty("key") String key,
    /** Value to validate and write. Required unless delete is true; a null value is validated, not treated as deletion. */
    @JsonProperty("value") Object value,
    /** True to remove the key instead of writing it. */
    @JsonProperty("delete") Boolean delete,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    RepoSettingsWriteKeyParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code repoRoot, scope, key}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String repoRoot;
        private String scope;
        private String key;
        private Object value;
        private Boolean delete;

        /**
         * Required, non-null {@code repoRoot}: Absolute path of the repository root.
         */
        public Builder repoRoot(String value) {
            this.repoRoot = value;
            return this;
        }

        /**
         * Required, non-null {@code scope}: Use repo for shared settings or local for settings.local.json. Other scopes
         * are rejected.
         */
        public Builder scope(String value) {
            this.scope = value;
            return this;
        }

        /**
         * Required, non-null {@code key}: Canonical top-level key permitted by the repository settings allowlist.
         */
        public Builder key(String value) {
            this.key = value;
            return this;
        }

        /**
         * Optional {@code value}: Value to validate and write. Required unless delete is true; a null value is
         * validated, not treated as deletion.
         */
        public Builder value(Object value) {
            this.value = WireJson.trackNull(this.$explicitNulls, "value", value);
            return this;
        }

        /**
         * Optional {@code delete}: True to remove the key instead of writing it.
         */
        public Builder delete(Boolean value) {
            this.delete = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RepoSettingsWriteKeyParams build() {
            return new RepoSettingsWriteKeyParams(WireJson.required(repoRoot, "repoRoot"), WireJson.required(scope, "scope"), WireJson.required(key, "key"), value, delete, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, value == null ? "value" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<RepoSettingsWriteKeyParams> {
        @Override
        public RepoSettingsWriteKeyParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, RepoSettingsWriteKeyParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "value");
            return new RepoSettingsWriteKeyParams(WireJson.readProperty(context, tree, "repoRoot", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "scope", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "key", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "value", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "delete", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), $explicitNulls);
        }
    }
}
