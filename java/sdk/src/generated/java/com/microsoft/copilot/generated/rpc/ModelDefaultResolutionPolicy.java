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
 * Policy state from the caller's catalog.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelDefaultResolutionPolicy(
    /** Model policy state, when supplied. */
    @JsonProperty("state") String state
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String state;

        /**
         * Optional {@code state}: Model policy state, when supplied.
         */
        public Builder state(String value) {
            this.state = value;
            return this;
        }

        /** {@return a new record} */
        public ModelDefaultResolutionPolicy build() {
            return new ModelDefaultResolutionPolicy(state);
        }
    }
}
