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
 * One resolved credential owner's selection and credential-free identity.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionAuthState(
    /** Opaque credential-source identity, independent of Copilot user metadata. */
    @JsonProperty("selectionId") String selectionId,
    /** Public identity from the same resolved account. Contains no credential. */
    @JsonProperty("authInfo") AuthIdentity authInfo
) {

    /** {@return a new builder requiring calls to {@code selectionId, authInfo}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String selectionId;
        private AuthIdentity authInfo;

        /**
         * Required, non-null {@code selectionId}: Opaque credential-source identity, independent of Copilot user
         * metadata.
         */
        public Builder selectionId(String value) {
            this.selectionId = value;
            return this;
        }

        /**
         * Required, non-null {@code authInfo}: Public identity from the same resolved account. Contains no credential.
         */
        public Builder authInfo(AuthIdentity value) {
            this.authInfo = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionAuthState build() {
            return new SessionAuthState(WireJson.required(selectionId, "selectionId"), WireJson.required(authInfo, "authInfo"));
        }
    }
}
