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
 * API methods for the {@code sandbox.proxySecret} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerSandboxProxySecretApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerSandboxProxySecretApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Reports where this runtime keeps the sandbox proxy password: the credential store directory and the entry identifier within it. Both are derived from the configuration directory this runtime was started with, so a host does not resolve them itself. Read this to recognize a `${secret:…}` value in stored sandbox settings as this runtime's own proxy password rather than a reference the user wrote by hand. Marked internal because it exists to carry a CLI call site off the napi boundary onto the SDK contract.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SandboxProxySecretLocation> getLocation() {
        return caller.invoke("sandbox.proxySecret.getLocation", java.util.Map.of(), SandboxProxySecretLocation.class);
    }

    /**
     * Reads the stored sandbox proxy password from the credential store `sandbox.proxySecret.getLocation` names, preferring the OS keychain and falling back to the on-disk store. Reports an absent value rather than failing when no entry exists. Marked internal because it exists to carry a CLI call site off the napi boundary onto the SDK contract.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SandboxProxySecretGetResult> get() {
        return caller.invoke("sandbox.proxySecret.get", java.util.Map.of(), SandboxProxySecretGetResult.class);
    }

    /**
     * Stores the sandbox proxy password in the credential store `sandbox.proxySecret.getLocation` names, replacing any existing entry. Reports whether the OS keychain accepted it or it fell back to the on-disk store. Marked internal because it exists to carry a CLI call site off the napi boundary onto the SDK contract.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SandboxProxySecretSaveResult> save(SandboxProxySecretSaveParams params) {
        return caller.invoke("sandbox.proxySecret.save", params, SandboxProxySecretSaveResult.class);
    }

    /**
     * Removes the stored sandbox proxy password from the credential store `sandbox.proxySecret.getLocation` names. Succeeds when no entry exists, so it is safe to call while clearing a proxy password whose origin is unknown. Marked internal because it exists to carry a CLI call site off the napi boundary onto the SDK contract.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> delete() {
        return caller.invoke("sandbox.proxySecret.delete", java.util.Map.of(), Void.class);
    }

}

/**
 * The stored sandbox proxy password, if one is present.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxProxySecretGetResult(
    /** The stored password. Absent when no entry exists in either the keychain or the on-disk fallback store. */
    @JsonProperty("value") String value
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String value;

        /**
         * Optional {@code value}: The stored password. Absent when no entry exists in either the keychain or the
         * on-disk fallback store.
         */
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        /** {@return a new record} */
        public SandboxProxySecretGetResult build() {
            return new SandboxProxySecretGetResult(value);
        }
    }
}

/**
 * Where this runtime keeps the sandbox proxy password.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxProxySecretLocation(
    /** Absolute path of the credential store holding the sandbox proxy password. The proxy password belongs to no MCP server, so it is kept in its own directory rather than in the MCP secret store. */
    @JsonProperty("configDir") String configDir,
    /** Identifier of the proxy password entry within that store. Derived from the configuration directory, so two Copilot homes on one machine never share an entry. Use it to recognize a `${secret:…}` reference in stored settings as this runtime's own proxy password. */
    @JsonProperty("secretId") String secretId
) {

    /** {@return a new builder requiring calls to {@code configDir, secretId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String configDir;
        private String secretId;

        /**
         * Required, non-null {@code configDir}: Absolute path of the credential store holding the sandbox proxy
         * password. The proxy password belongs to no MCP server, so it is kept in its own directory rather than in the
         * MCP secret store.
         */
        public Builder configDir(String value) {
            this.configDir = value;
            return this;
        }

        /**
         * Required, non-null {@code secretId}: Identifier of the proxy password entry within that store. Derived from
         * the configuration directory, so two Copilot homes on one machine never share an entry. Use it to recognize a
         * `${secret:…}` reference in stored settings as this runtime's own proxy password.
         */
        public Builder secretId(String value) {
            this.secretId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SandboxProxySecretLocation build() {
            return new SandboxProxySecretLocation(WireJson.required(configDir, "configDir"), WireJson.required(secretId, "secretId"));
        }
    }
}

/**
 * The sandbox proxy password to store.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxProxySecretSaveParams(
    /** The password to store for the sandbox proxy. */
    @JsonProperty("value") String value
) {

    /** {@return a new builder requiring calls to {@code value}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String value;

        /**
         * Required, non-null {@code value}: The password to store for the sandbox proxy.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SandboxProxySecretSaveParams build() {
            return new SandboxProxySecretSaveParams(WireJson.required(value, "value"));
        }
    }
}

/**
 * Where the sandbox proxy password was stored.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxProxySecretSaveResult(
    /** Whether the OS keychain accepted the value. False means it was written to the on-disk fallback store instead, which is still readable by `sandbox.proxySecret.get`. */
    @JsonProperty("storedInKeychain") Boolean storedInKeychain
) {

    /** {@return a new builder requiring calls to {@code storedInKeychain}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean storedInKeychain;

        /**
         * Required, non-null {@code storedInKeychain}: Whether the OS keychain accepted the value. False means it was
         * written to the on-disk fallback store instead, which is still readable by `sandbox.proxySecret.get`.
         */
        public Builder storedInKeychain(Boolean value) {
            this.storedInKeychain = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SandboxProxySecretSaveResult build() {
            return new SandboxProxySecretSaveResult(WireJson.required(storedInKeychain, "storedInKeychain"));
        }
    }
}
