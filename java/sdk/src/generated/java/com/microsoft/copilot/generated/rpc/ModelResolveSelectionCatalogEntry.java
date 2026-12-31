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
 * Catalog facts used to resolve the selected model.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = ModelResolveSelectionCatalogEntry.$NullableDeserializer.class)
record ModelResolveSelectionCatalogEntry(
    /** Model identifier. */
    @JsonProperty("id") String id,
    /** Display name for diagnostic messages. */
    @JsonProperty("name") String name,
    /** Provider identity attached to this model. */
    @JsonProperty("modelProviderId") String modelProviderId,
    /** Provider metadata, including a fallback provider identity. */
    @JsonProperty("provider") Object provider,
    /** Preview state used for family aliases. */
    @JsonProperty("preview") Boolean preview,
    /** Billing facts used for default selection. */
    @JsonProperty("billing") ModelDefaultResolutionBilling billing,
    /** Catalog policy state. */
    @JsonProperty("policy") ModelDefaultResolutionPolicy policy,
    /** Availability and limitation advisories. */
    @JsonProperty("issues") List<ModelDefaultResolutionIssue> issues,
    /** Whether this model is eligible for picker fallback. */
    @JsonProperty("model_picker_enabled") Boolean modelPickerEnabled,
    /** Presence identifies a custom model. */
    @JsonProperty("custom_model") ModelDefaultResolutionCustomModel customModel,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    ModelResolveSelectionCatalogEntry { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code id}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String id;
        private String name;
        private String modelProviderId;
        private Object provider;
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
         * Optional {@code name}: Display name for diagnostic messages.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Optional {@code modelProviderId}: Provider identity attached to this model.
         */
        public Builder modelProviderId(String value) {
            this.modelProviderId = value;
            return this;
        }

        /**
         * Optional {@code provider}: Provider metadata, including a fallback provider identity.
         */
        public Builder provider(Object value) {
            this.provider = WireJson.trackNull(this.$explicitNulls, "provider", value);
            return this;
        }

        /**
         * Optional {@code preview}: Preview state used for family aliases.
         */
        public Builder preview(Boolean value) {
            this.preview = value;
            return this;
        }

        /**
         * Optional {@code billing}: Billing facts used for default selection.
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
         * Optional {@code issues}: Availability and limitation advisories.
         */
        public Builder issues(List<ModelDefaultResolutionIssue> value) {
            this.issues = value;
            return this;
        }

        /**
         * Optional {@code model_picker_enabled}: Whether this model is eligible for picker fallback.
         */
        public Builder modelPickerEnabled(Boolean value) {
            this.modelPickerEnabled = value;
            return this;
        }

        /**
         * Optional {@code custom_model}: Presence identifies a custom model.
         */
        public Builder customModel(ModelDefaultResolutionCustomModel value) {
            this.customModel = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public ModelResolveSelectionCatalogEntry build() {
            return new ModelResolveSelectionCatalogEntry(WireJson.required(id, "id"), name, modelProviderId, provider, preview, billing, policy, issues, modelPickerEnabled, customModel,
                    $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, provider == null ? "provider" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<ModelResolveSelectionCatalogEntry> {
        @Override
        public ModelResolveSelectionCatalogEntry deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, ModelResolveSelectionCatalogEntry.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "provider");
            return new ModelResolveSelectionCatalogEntry(WireJson.readProperty(context, tree, "id", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "name", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "modelProviderId", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "provider", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "preview", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "billing", new com.fasterxml.jackson.core.type.TypeReference<ModelDefaultResolutionBilling>() {}), WireJson.readProperty(context, tree, "policy", new com.fasterxml.jackson.core.type.TypeReference<ModelDefaultResolutionPolicy>() {}), WireJson.readProperty(context, tree, "issues", new com.fasterxml.jackson.core.type.TypeReference<List<ModelDefaultResolutionIssue>>() {}), WireJson.readProperty(context, tree, "model_picker_enabled", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "custom_model", new com.fasterxml.jackson.core.type.TypeReference<ModelDefaultResolutionCustomModel>() {}), $explicitNulls);
        }
    }
}
