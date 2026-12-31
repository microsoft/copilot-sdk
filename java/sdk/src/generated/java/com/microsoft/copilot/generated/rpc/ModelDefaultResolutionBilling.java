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
 * Default resolution only needs the catalog billing multiplier.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelDefaultResolutionBilling(
    /** Cost multiplier used by the default ordering. */
    @JsonProperty("multiplier") Double multiplier
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Double multiplier;

        /**
         * Optional {@code multiplier}: Cost multiplier used by the default ordering.
         */
        public Builder multiplier(Double value) {
            this.multiplier = value;
            return this;
        }

        /** {@return a new record} */
        public ModelDefaultResolutionBilling build() {
            return new ModelDefaultResolutionBilling(multiplier);
        }
    }
}
