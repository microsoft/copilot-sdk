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
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code settings} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerSettingsApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerSettingsApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Removes one key from a settings file addressed by path, leaving every other key untouched. Takes the key exactly as written rather than a canonical setting path, because its purpose is to delete a key the loader refused: a misspelling, or a setting that no longer exists. Refuses rather than overwrites when the file does not parse, so a malformed file is never replaced by a rewrite that drops everything it could not read.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SettingsRemoveRawKeyResult> removeRawKey(SettingsRemoveRawKeyParams params) {
        return caller.invoke("settings.removeRawKey", params, SettingsRemoveRawKeyResult.class);
    }

    /**
     * Replaces the secret-bearing parts of a settings value with a redacted placeholder, so the value can be shown to a user or written to a log. `basePath` is where the value sits in the settings tree, which is what decides whether a field is secret.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SettingsRedactValueForDisplayResult> redactValueForDisplay(SettingsRedactValueForDisplayParams params) {
        return caller.invoke("settings.redactValueForDisplay", params, SettingsRedactValueForDisplayResult.class);
    }

}

/**
 * A settings value to redact before showing it.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SettingsRedactValueForDisplayParams(
    /** The value to redact. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("value") Object value,
    /** Where the value sits in the settings tree, which decides which parts of it are secret. */
    @JsonProperty("basePath") List<String> basePath
) {

    /** {@return a new builder requiring calls to {@code value, basePath}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Object value;
        private boolean $presence0;
        private List<String> basePath;

        /**
         * Must call this setter for {@code value}, even if null: The value to redact.
         */
        public Builder value(Object value) {
            this.value = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Required, non-null {@code basePath}: Where the value sits in the settings tree, which decides which parts of
         * it are secret.
         */
        public Builder basePath(List<String> value) {
            this.basePath = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SettingsRedactValueForDisplayParams build() {
            return new SettingsRedactValueForDisplayParams(WireJson.required(value, "value", $presence0), WireJson.required(basePath, "basePath"));
        }
    }
}

/**
 * A settings value with its secret-bearing parts replaced.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SettingsRedactValueForDisplayResult(
    /** The value with every secret-bearing part replaced by a redacted placeholder. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("value") Object value
) {

    /** {@return a new builder requiring calls to {@code value}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Object value;
        private boolean $presence0;

        /**
         * Must call this setter for {@code value}, even if null: The value with every secret-bearing part replaced by a
         * redacted placeholder.
         */
        public Builder value(Object value) {
            this.value = value;
            this.$presence0 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public SettingsRedactValueForDisplayResult build() {
            return new SettingsRedactValueForDisplayResult(WireJson.required(value, "value", $presence0));
        }
    }
}

/**
 * One key to remove from a settings file, named exactly as it appears in the file.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SettingsRemoveRawKeyParams(
    /** Absolute path of the settings file to edit. */
    @JsonProperty("filePath") String filePath,
    /** The key to remove, spelled as it appears in the file. It need not be a recognized setting: this exists to remove keys the loader rejected. */
    @JsonProperty("rawKey") String rawKey
) {

    /** {@return a new builder requiring calls to {@code filePath, rawKey}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String filePath;
        private String rawKey;

        /**
         * Required, non-null {@code filePath}: Absolute path of the settings file to edit.
         */
        public Builder filePath(String value) {
            this.filePath = value;
            return this;
        }

        /**
         * Required, non-null {@code rawKey}: The key to remove, spelled as it appears in the file. It need not be a
         * recognized setting: this exists to remove keys the loader rejected.
         */
        public Builder rawKey(String value) {
            this.rawKey = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SettingsRemoveRawKeyParams build() {
            return new SettingsRemoveRawKeyParams(WireJson.required(filePath, "filePath"), WireJson.required(rawKey, "rawKey"));
        }
    }
}

/**
 * The outcome of the settings-file edit.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SettingsRemoveRawKeyResult(
    /** `ok` when the edit completed, including an absent key. `invalid` means the existing file could not be parsed and remained unchanged. */
    @JsonProperty("status") String status
) {

    /** {@return a new builder requiring calls to {@code status}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String status;

        /**
         * Required, non-null {@code status}: `ok` when the edit completed, including an absent key. `invalid` means the
         * existing file could not be parsed and remained unchanged.
         */
        public Builder status(String value) {
            this.status = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SettingsRemoveRawKeyResult build() {
            return new SettingsRemoveRawKeyResult(WireJson.required(status, "status"));
        }
    }
}
