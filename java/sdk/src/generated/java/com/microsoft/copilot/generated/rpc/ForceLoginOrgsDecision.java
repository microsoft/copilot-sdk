/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * The verdict of the `forceLoginOrgs` enterprise sign-in pin for one credential. A managed device may pin Copilot to an approved set of GitHub organizations so a developer cannot sign in with a personal — or another enterprise's — account and escape every control that keys off the signed-in identity. A host must refuse to proceed when `allowed` is false; the remaining fields explain the refusal rather than qualifying it.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ForceLoginOrgsDecision(
    /** Whether the client may proceed. True whenever no pin is in force, so an unmanaged host is never blocked. */
    @JsonProperty("allowed") Boolean allowed,
    /** Whether a pin applies at all. Distinguishes "allowed because unmanaged" from "allowed because the account is approved", which a diagnostics surface needs and which also decides whether a bring-your-own-key provider may serve inference. */
    @JsonProperty("enforced") Boolean enforced,
    /** The approved organization logins, as configured. Enterprise configuration rather than user data, so it is safe to name in a message or a log line. */
    @JsonProperty("requiredOrgs") List<String> requiredOrgs,
    /** The approved organization the account matched, when allowed under a pin. */
    @JsonProperty("matchedOrg") String matchedOrg,
    /** A stable kebab-case reason code when refused: `org-not-approved`, `unverifiable-credential`, `policy-undetermined`, `policy-invalid`, `not-signed-in`, or `membership-unknown`. Omitted when allowed. Treat an unrecognized code as a refusal rather than mapping it to an allow: a code this host has not been taught about still denied the credential. */
    @JsonProperty("denial") String denial,
    /** A developer-facing explanation of the refusal. Omitted when allowed. */
    @JsonProperty("message") String message,
    /** Error-level detail from managed-policy discovery — which file failed to load, which field failed validation. Carried on the decision rather than left to the log because a refusal can exit the process before a log sink exists, which would discard the only actionable diagnostic a misconfigured managed device produces. */
    @JsonProperty("policyDiagnostics") List<String> policyDiagnostics
) {

    /** {@return a new builder requiring calls to {@code allowed, enforced, requiredOrgs, policyDiagnostics}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean allowed;
        private Boolean enforced;
        private List<String> requiredOrgs;
        private String matchedOrg;
        private String denial;
        private String message;
        private List<String> policyDiagnostics;

        /**
         * Required, non-null {@code allowed}: Whether the client may proceed. True whenever no pin is in force, so an
         * unmanaged host is never blocked.
         */
        public Builder allowed(Boolean value) {
            this.allowed = value;
            return this;
        }

        /**
         * Required, non-null {@code enforced}: Whether a pin applies at all. Distinguishes "allowed because unmanaged"
         * from "allowed because the account is approved", which a diagnostics surface needs and which also decides
         * whether a bring-your-own-key provider may serve inference.
         */
        public Builder enforced(Boolean value) {
            this.enforced = value;
            return this;
        }

        /**
         * Required, non-null {@code requiredOrgs}: The approved organization logins, as configured. Enterprise
         * configuration rather than user data, so it is safe to name in a message or a log line.
         */
        public Builder requiredOrgs(List<String> value) {
            this.requiredOrgs = value;
            return this;
        }

        /**
         * Optional {@code matchedOrg}: The approved organization the account matched, when allowed under a pin.
         */
        public Builder matchedOrg(String value) {
            this.matchedOrg = value;
            return this;
        }

        /**
         * Optional {@code denial}: A stable kebab-case reason code when refused: `org-not-approved`,
         * `unverifiable-credential`, `policy-undetermined`, `policy-invalid`, `not-signed-in`, or `membership-unknown`.
         * Omitted when allowed. Treat an unrecognized code as a refusal rather than mapping it to an allow: a code this
         * host has not been taught about still denied the credential.
         */
        public Builder denial(String value) {
            this.denial = value;
            return this;
        }

        /**
         * Optional {@code message}: A developer-facing explanation of the refusal. Omitted when allowed.
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /**
         * Required, non-null {@code policyDiagnostics}: Error-level detail from managed-policy discovery — which file
         * failed to load, which field failed validation. Carried on the decision rather than left to the log because a
         * refusal can exit the process before a log sink exists, which would discard the only actionable diagnostic a
         * misconfigured managed device produces.
         */
        public Builder policyDiagnostics(List<String> value) {
            this.policyDiagnostics = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ForceLoginOrgsDecision build() {
            return new ForceLoginOrgsDecision(WireJson.required(allowed, "allowed"), WireJson.required(enforced, "enforced"), WireJson.required(requiredOrgs, "requiredOrgs"), matchedOrg, denial,
                    message, WireJson.required(policyDiagnostics, "policyDiagnostics"));
        }
    }
}
