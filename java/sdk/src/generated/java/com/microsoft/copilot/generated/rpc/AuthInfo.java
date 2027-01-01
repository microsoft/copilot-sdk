/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Authentication credentials accepted only at native protocol ingress. Runtime outputs use credential-free `AuthIdentity` metadata.
 *
 * @since 1.0.0
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "type", visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = HMACAuthInfo.class, name = "hmac"),
    @JsonSubTypes.Type(value = EnvAuthInfo.class, name = "env"),
    @JsonSubTypes.Type(value = TokenAuthInfo.class, name = "token"),
    @JsonSubTypes.Type(value = TokenProviderAuthInfo.class, name = "token-provider"),
    @JsonSubTypes.Type(value = CopilotApiTokenAuthInfo.class, name = "copilot-api-token"),
    @JsonSubTypes.Type(value = UserAuthInfo.class, name = "user"),
    @JsonSubTypes.Type(value = AccountAuthInfo.class, name = "account"),
    @JsonSubTypes.Type(value = GhCliAuthInfo.class, name = "gh-cli"),
    @JsonSubTypes.Type(value = ApiKeyAuthInfo.class, name = "api-key")
})
@JsonIgnoreProperties(ignoreUnknown = true)
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public abstract class AuthInfo {

    /**
     * Returns the discriminator value for this variant.
     *
     * @return the type discriminator
     */
    public abstract String getType();
}

/**
 * Credential-free authentication identity safe to expose to hosts and user interfaces.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AuthIdentity(
    /** Authentication type */
    @JsonProperty("type") AuthInfoType type,
    /** Authentication host */
    @JsonProperty("host") String host,
    /** Authenticated login, when available */
    @JsonProperty("login") String login,
    /** Name of the environment variable that supplied the credential, when applicable */
    @JsonProperty("envVar") String envVar,
    /** Opaque SDK GitHub credential registration backing this identity. Routing metadata only; never a credential. */
    @JsonProperty("registrationId") String registrationId,
    /** Snapshot of the authenticated user's Copilot subscription info, if known */
    @JsonProperty("copilotUser") CopilotUserResponse copilotUser
) {

    /** {@return a new builder requiring calls to {@code type, host}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private AuthInfoType type;
        private String host;
        private String login;
        private String envVar;
        private String registrationId;
        private CopilotUserResponse copilotUser;

        /**
         * Required, non-null {@code type}: Authentication type
         */
        public Builder type(AuthInfoType value) {
            this.type = value;
            return this;
        }

        /**
         * Required, non-null {@code host}: Authentication host
         */
        public Builder host(String value) {
            this.host = value;
            return this;
        }

        /**
         * Optional {@code login}: Authenticated login, when available
         */
        public Builder login(String value) {
            this.login = value;
            return this;
        }

        /**
         * Optional {@code envVar}: Name of the environment variable that supplied the credential, when applicable
         */
        public Builder envVar(String value) {
            this.envVar = value;
            return this;
        }

        /**
         * Optional {@code registrationId}: Opaque SDK GitHub credential registration backing this identity. Routing
         * metadata only; never a credential.
         */
        public Builder registrationId(String value) {
            this.registrationId = value;
            return this;
        }

        /**
         * Optional {@code copilotUser}: Snapshot of the authenticated user's Copilot subscription info, if known
         */
        public Builder copilotUser(CopilotUserResponse value) {
            this.copilotUser = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AuthIdentity build() {
            return new AuthIdentity(WireJson.required(type, "type"), WireJson.required(host, "host"), login, envVar, registrationId, copilotUser);
        }
    }
}
