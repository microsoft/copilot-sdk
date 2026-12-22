/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * Quota information specific to the selected account's provider.
 *
 * @since 1.0.0
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "provider", visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = QuotaDetailsCopilot.class, name = "copilot"),
    @JsonSubTypes.Type(value = QuotaDetailsM365.class, name = "m365")
})
@JsonIgnoreProperties(ignoreUnknown = true)
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public abstract class QuotaDetails {

    /**
     * Returns the discriminator value for this variant.
     *
     * @return the provider discriminator
     */
    public abstract String getProvider();
}
