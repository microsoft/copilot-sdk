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
 * The advisory repository disable list. A read failure returns no names and a diagnostic, rather than blocking a listing or mutation.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record RepositoryDisabledNamesResult(
    /** Repository-owned names, excluding the user contribution. */
    @JsonProperty("names") List<String> names,
    /** Debug diagnostic for a repository that could not be inspected. */
    @JsonProperty("warning") String warning
) {

    /** {@return a new builder requiring calls to {@code names}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<String> names;
        private String warning;

        /**
         * Required, non-null {@code names}: Repository-owned names, excluding the user contribution.
         */
        public Builder names(List<String> value) {
            this.names = value;
            return this;
        }

        /**
         * Optional {@code warning}: Debug diagnostic for a repository that could not be inspected.
         */
        public Builder warning(String value) {
            this.warning = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public RepositoryDisabledNamesResult build() {
            return new RepositoryDisabledNamesResult(WireJson.required(names, "names"), warning);
        }
    }
}
