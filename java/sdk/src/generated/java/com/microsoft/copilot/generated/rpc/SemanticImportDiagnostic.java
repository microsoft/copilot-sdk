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
 * One actionable semantic import diagnostic.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SemanticImportDiagnostic(
    /** One-based input line. */
    @JsonProperty("line") Long line,
    /** Stable diagnostic code. */
    @JsonProperty("code") String code,
    /** Explanation of the invalid input or failed operation. */
    @JsonProperty("message") String message,
    /** External record identifier, when present. */
    @JsonProperty("externalId") String externalId
) {

    /** {@return a new builder requiring calls to {@code line, code, message}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Long line;
        private String code;
        private String message;
        private String externalId;

        /**
         * Required, non-null {@code line}: One-based input line.
         */
        public Builder line(Long value) {
            this.line = value;
            return this;
        }

        /**
         * Required, non-null {@code code}: Stable diagnostic code.
         */
        public Builder code(String value) {
            this.code = value;
            return this;
        }

        /**
         * Required, non-null {@code message}: Explanation of the invalid input or failed operation.
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /**
         * Optional {@code externalId}: External record identifier, when present.
         */
        public Builder externalId(String value) {
            this.externalId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SemanticImportDiagnostic build() {
            return new SemanticImportDiagnostic(WireJson.required(line, "line"), WireJson.required(code, "code"), WireJson.required(message, "message"), externalId);
        }
    }
}
