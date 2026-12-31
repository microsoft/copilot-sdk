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
 * Catalog facts used by default resolution, with the original catalog field names.
Other catalog fields do not affect resolution and are ignored on input.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record ModelDefaultResolutionCatalogEntry(
    /** Model identifier. */
    @JsonProperty("id") String id,
    /** Display name used in limitation warnings. */
    @JsonProperty("name") String name,
    /** Provider identity used to validate saved provider/model pairs. */
    @JsonProperty("modelProviderId") String modelProviderId,
    /** Preview models cannot satisfy a saved family alias. */
    @JsonProperty("preview") Boolean preview,
    /** Billing facts used to select an eligible default. */
    @JsonProperty("billing") ModelDefaultResolutionBilling billing,
    /** Catalog policy state. */
    @JsonProperty("policy") ModelDefaultResolutionPolicy policy,
    /** Issues used for availability, family aliases, and limitation warnings. */
    @JsonProperty("issues") List<ModelDefaultResolutionIssue> issues,
    /** False excludes a provider model from default fallback. */
    @JsonProperty("model_picker_enabled") Boolean modelPickerEnabled,
    /** Presence allows warn-only issues on a custom model. */
    @JsonProperty("custom_model") ModelDefaultResolutionCustomModel customModel
) {

    /** {@return a new builder requiring calls to {@code id, name}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String id;
        private String name;
        private String modelProviderId;
        private Boolean preview;
        private ModelDefaultResolutionBilling billing;
        private ModelDefaultResolutionPolicy policy;
        private List<ModelDefaultResolutionIssue> issues;
        private Boolean modelPickerEnabled;
        private ModelDefaultResolutionCustomModel customModel;

        /**
         * Required, non-null {@code id}: Model identifier.
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Display name used in limitation warnings.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Optional {@code modelProviderId}: Provider identity used to validate saved provider/model pairs.
         */
        public Builder modelProviderId(String value) {
            this.modelProviderId = value;
            return this;
        }

        /**
         * Optional {@code preview}: Preview models cannot satisfy a saved family alias.
         */
        public Builder preview(Boolean value) {
            this.preview = value;
            return this;
        }

        /**
         * Optional {@code billing}: Billing facts used to select an eligible default.
         */
        public Builder billing(ModelDefaultResolutionBilling value) {
            this.billing = value;
            return this;
        }

        /**
         * Optional {@code policy}: Catalog policy state.
         */
        public Builder policy(ModelDefaultResolutionPolicy value) {
            this.policy = value;
            return this;
        }

        /**
         * Optional {@code issues}: Issues used for availability, family aliases, and limitation warnings.
         */
        public Builder issues(List<ModelDefaultResolutionIssue> value) {
            this.issues = value;
            return this;
        }

        /**
         * Optional {@code model_picker_enabled}: False excludes a provider model from default fallback.
         */
        public Builder modelPickerEnabled(Boolean value) {
            this.modelPickerEnabled = value;
            return this;
        }

        /**
         * Optional {@code custom_model}: Presence allows warn-only issues on a custom model.
         */
        public Builder customModel(ModelDefaultResolutionCustomModel value) {
            this.customModel = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelDefaultResolutionCatalogEntry build() {
            return new ModelDefaultResolutionCatalogEntry(WireJson.required(id, "id"), WireJson.required(name, "name"), modelProviderId, preview, billing, policy, issues, modelPickerEnabled,
                    customModel);
        }
    }
}
