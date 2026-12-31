/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SessionFeatureFlagConfiguration(
    /** Host defaults applied during construction, before live flag reads. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("initOptions") Object initOptions,
    /** Assignment source owned by the session lifecycle. */
    @JsonProperty("mode") SessionFeatureFlagsMode mode,
    /** Whether experiment requests suppress account segmentation. */
    @JsonProperty("streamerMode") Boolean streamerMode,
    /** Installation first-launch time for experiment segmentation. */
    @JsonProperty("firstLaunchAtMillis") Double firstLaunchAtMillis,
    /** Whether the defaults came from the live settings document. */
    @JsonProperty("settingsAreLive") Boolean settingsAreLive
) {

    /** {@return a new builder requiring calls to {@code initOptions, mode}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Object initOptions;
        private boolean $presence0;
        private SessionFeatureFlagsMode mode;
        private Boolean streamerMode;
        private Double firstLaunchAtMillis;
        private Boolean settingsAreLive;

        /**
         * Must call this setter for {@code initOptions}, even if null: Host defaults applied during construction,
         * before live flag reads.
         */
        public Builder initOptions(Object value) {
            this.initOptions = value;
            this.$presence0 = true;
            return this;
        }

        /**
         * Required, non-null {@code mode}: Assignment source owned by the session lifecycle.
         */
        public Builder mode(SessionFeatureFlagsMode value) {
            this.mode = value;
            return this;
        }

        /**
         * Optional {@code streamerMode}: Whether experiment requests suppress account segmentation.
         */
        public Builder streamerMode(Boolean value) {
            this.streamerMode = value;
            return this;
        }

        /**
         * Optional {@code firstLaunchAtMillis}: Installation first-launch time for experiment segmentation.
         */
        public Builder firstLaunchAtMillis(Double value) {
            this.firstLaunchAtMillis = value;
            return this;
        }

        /**
         * Optional {@code settingsAreLive}: Whether the defaults came from the live settings document.
         */
        public Builder settingsAreLive(Boolean value) {
            this.settingsAreLive = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SessionFeatureFlagConfiguration build() {
            return new SessionFeatureFlagConfiguration(WireJson.required(initOptions, "initOptions", $presence0), WireJson.required(mode, "mode"), streamerMode, firstLaunchAtMillis, settingsAreLive);
        }
    }
}

@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SessionFeatureFlagsMode {
    /** The {@code local} variant. */
    LOCAL("local"),
    /** The {@code cli} variant. */
    CLI("cli");

    private final String value;
    SessionFeatureFlagsMode(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SessionFeatureFlagsMode fromValue(String value) {
        return WireJson.enumValue(values(), SessionFeatureFlagsMode::getValue, value, "SessionFeatureFlagsMode");
    }
}
