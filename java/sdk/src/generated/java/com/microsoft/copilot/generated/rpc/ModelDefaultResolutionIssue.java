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
 * A captured catalog advisory. Unknown fields do not affect model resolution.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelDefaultResolutionIssue(
    /** Advisory code. Missing or non-string input reads as an empty string. */
    @JsonProperty("code") String code,
    /** Advisory text. Missing or non-string input reads as an empty string. */
    @JsonProperty("message") String message
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String code;
        private String message;

        /**
         * Optional {@code code}: Advisory code. Missing or non-string input reads as an empty string.
         */
        public Builder code(String value) {
            this.code = value;
            return this;
        }

        /**
         * Optional {@code message}: Advisory text. Missing or non-string input reads as an empty string.
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /** {@return a new record} */
        public ModelDefaultResolutionIssue build() {
            return new ModelDefaultResolutionIssue(code, message);
        }
    }
}
