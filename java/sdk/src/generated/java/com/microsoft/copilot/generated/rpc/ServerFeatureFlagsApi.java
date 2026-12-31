/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.microsoft.copilot.CopilotExperimental;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code featureFlags} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerFeatureFlagsApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerFeatureFlagsApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Resolves named gates against this installation's cached online-experiment assignment, for the account the runtime is already authenticated as. Unlike `featureFlags.resolve`, which layers static availability with the populations supplied, this reads the experiment assignment the runtime cached for its own current authentication, so a launch can honor a rollout before any session exists. The account is never taken from the request: naming one would read another account's cached assignments. The cached assignment answers immediately and any network refresh happens behind it, so this call does not wait on the network. Not available to an extension, which cannot carry the user's consent to read their assignment.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Map<String, Boolean>> resolveStartupGates(FeatureFlagsResolveStartupGatesParams params) {
        return caller.invoke("featureFlags.resolveStartupGates", params, RpcMapper.INSTANCE.getTypeFactory().constructMapType(Map.class, String.class, Boolean.class));
    }

    /**
     * Lists every feature flag this runtime declares, with the population each one is declared for, its experimental description, and the online-experiment flag it maps to. This is the static catalog: it describes how each flag is defined, not whether it is on for anyone. Use `featureFlags.resolve` for static values with caller overrides, not active runtime values or experiment assignments.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<FeatureFlagsMetadataResult> listMetadata() {
        return caller.invoke("featureFlags.listMetadata", java.util.Map.of(), FeatureFlagsMetadataResult.class);
    }

    /**
     * Computes static feature flags from the supplied population and overrides without changing runtime state or verifying audience membership. Starts from declared availability, then applies direct feature-flag environment values, user settings, and explicit `flagOverrides`. It does not apply `COPILOT_EXP_*` experiment assignments, authenticated startup gates, or active runtime state. Settings include `enabledFeatureFlags`, the legacy `feature_flags.enabled` list, and supported convenience settings. Supply `baseFlags` to use an existing flag set instead of declared availability. Omit `isStaffGitHub` or `isStaffMicrosoft` when membership was never recorded: a legacy staff account then counts as both populations.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Map<String, Boolean>> resolve(FeatureFlagsResolveParams params) {
        return caller.invoke("featureFlags.resolve", params, RpcMapper.INSTANCE.getTypeFactory().constructMapType(Map.class, String.class, Boolean.class));
    }

}

/**
 * The population a feature flag is declared for, before overrides.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum FeatureFlagAvailability {
    /** The {@code on} variant. */
    ON("on"),
    /** The {@code team} variant. */
    TEAM("team"),
    /** The {@code staff-and-experimental} variant. */
    STAFF_AND_EXPERIMENTAL("staff-and-experimental"),
    /** The {@code staff-or-experimental} variant. */
    STAFF_OR_EXPERIMENTAL("staff-or-experimental"),
    /** The {@code staff} variant. */
    STAFF("staff"),
    /** The {@code staff-github} variant. */
    STAFF_GITHUB("staff-github"),
    /** The {@code staff-microsoft} variant. */
    STAFF_MICROSOFT("staff-microsoft"),
    /** The {@code experimental} variant. */
    EXPERIMENTAL("experimental"),
    /** The {@code off} variant. */
    OFF("off");

    private final String value;
    FeatureFlagAvailability(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static FeatureFlagAvailability fromValue(String value) {
        return WireJson.enumValue(values(), FeatureFlagAvailability::getValue, value, "FeatureFlagAvailability");
    }
}

/**
 * The declared shape of one feature flag, independent of any caller population.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record FeatureFlagMetadata(
    /** The flag's name, matching the key it is listed under. */
    @JsonProperty("name") String name,
    /** The population the flag is declared for before any environment or user-settings override is applied. */
    @JsonProperty("availability") FeatureFlagAvailability availability,
    /** Whether the flag participates in the CAPI sanity suite. */
    @JsonProperty("capiSanity") Boolean capiSanity,
    /** Text shown to a user choosing whether to turn the flag on in experimental mode. Absent when the flag is not user-facing. */
    @JsonProperty("experimentalDescription") String experimentalDescription,
    /** The online-experiment (ExP) flag this maps to, when the flag is assigned by an experiment rather than declared statically. */
    @JsonProperty("expFlag") String expFlag,
    /** Environment variable that overrides this flag's experiment assignment locally in the experiment service, not in `featureFlags.resolve`. Present exactly when `expFlag` is, and derived from it, so a caller reads a local override without reproducing the naming rule. */
    @JsonProperty("expFlagEnvVar") String expFlagEnvVar
) {

    /** {@return a new builder requiring calls to {@code name, availability, capiSanity}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String name;
        private FeatureFlagAvailability availability;
        private Boolean capiSanity;
        private String experimentalDescription;
        private String expFlag;
        private String expFlagEnvVar;

        /**
         * Required, non-null {@code name}: The flag's name, matching the key it is listed under.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required, non-null {@code availability}: The population the flag is declared for before any environment or
         * user-settings override is applied.
         */
        public Builder availability(FeatureFlagAvailability value) {
            this.availability = value;
            return this;
        }

        /**
         * Required, non-null {@code capiSanity}: Whether the flag participates in the CAPI sanity suite.
         */
        public Builder capiSanity(Boolean value) {
            this.capiSanity = value;
            return this;
        }

        /**
         * Optional {@code experimentalDescription}: Text shown to a user choosing whether to turn the flag on in
         * experimental mode. Absent when the flag is not user-facing.
         */
        public Builder experimentalDescription(String value) {
            this.experimentalDescription = value;
            return this;
        }

        /**
         * Optional {@code expFlag}: The online-experiment (ExP) flag this maps to, when the flag is assigned by an
         * experiment rather than declared statically.
         */
        public Builder expFlag(String value) {
            this.expFlag = value;
            return this;
        }

        /**
         * Optional {@code expFlagEnvVar}: Environment variable that overrides this flag's experiment assignment locally
         * in the experiment service, not in `featureFlags.resolve`. Present exactly when `expFlag` is, and derived from
         * it, so a caller reads a local override without reproducing the naming rule.
         */
        public Builder expFlagEnvVar(String value) {
            this.expFlagEnvVar = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public FeatureFlagMetadata build() {
            return new FeatureFlagMetadata(WireJson.required(name, "name"), WireJson.required(availability, "availability"), WireJson.required(capiSanity, "capiSanity"), experimentalDescription,
                    expFlag, expFlagEnvVar);
        }
    }
}

/**
 * Every feature flag this runtime declares, with the shape each one was declared with.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record FeatureFlagsMetadataResult(
    /** Declared feature flags keyed by flag name. */
    @JsonProperty("flags") Map<String, FeatureFlagMetadata> flags
) {

    /** {@return a new builder requiring calls to {@code flags}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Map<String, FeatureFlagMetadata> flags;

        /**
         * Required, non-null {@code flags}: Declared feature flags keyed by flag name.
         */
        public Builder flags(Map<String, FeatureFlagMetadata> value) {
            this.flags = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public FeatureFlagsMetadataResult build() {
            return new FeatureFlagsMetadataResult(WireJson.required(flags, "flags"));
        }
    }
}

/**
 * Caller population and overrides for static feature-flag resolution, independent of experiment assignments and active runtime state.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = FeatureFlagsResolveParams.$NullableDeserializer.class)
record FeatureFlagsResolveParams(
    /** Resolve repository team membership in the runtime instead of accepting a host classification. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Whether the caller is GitHub or Microsoft staff. */
    @JsonProperty("isStaff") Boolean isStaff,
    /** Whether the caller is in an experimental population. */
    @JsonProperty("isExperimental") Boolean isExperimental,
    /** Whether the caller belongs to the team population used by feature availability. */
    @JsonProperty("isTeam") Boolean isTeam,
    /** GitHub-staff membership. Omit when it was never recorded: a legacy staff account then counts as both staff populations and keeps every staff feature. */
    @JsonProperty("isStaffGithub") Boolean isStaffGitHub,
    /** Microsoft-staff membership. Omitted the same way as `isStaffGitHub`. */
    @JsonProperty("isStaffMicrosoft") Boolean isStaffMicrosoft,
    /** Resolve against this already-computed flag set rather than each flag's declared availability. Keyed by flag name. */
    @JsonProperty("baseFlags") Map<String, Boolean> baseFlags,
    /** Environment for direct feature-flag overrides and `COPILOT_CLI_ENABLED_FEATURE_FLAGS`. Does not apply `COPILOT_EXP_*` experiment assignments. Defaults to this runtime process's own environment. */
    @JsonProperty("environment") Map<String, String> environment,
    /** User settings to apply, including `enabledFeatureFlags`, legacy `feature_flags.enabled`, and supported convenience settings. */
    @JsonProperty("config") Object config,
    /** Flags forced to a value after every other layer, keyed by flag name. */
    @JsonProperty("flagOverrides") Map<String, Boolean> flagOverrides,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    FeatureFlagsResolveParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code isStaff, isExperimental, isTeam}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String workingDirectory;
        private Boolean isStaff;
        private Boolean isExperimental;
        private Boolean isTeam;
        private Boolean isStaffGitHub;
        private Boolean isStaffMicrosoft;
        private Map<String, Boolean> baseFlags;
        private Map<String, String> environment;
        private Object config;
        private Map<String, Boolean> flagOverrides;

        /**
         * Optional {@code workingDirectory}: Resolve repository team membership in the runtime instead of accepting a
         * host classification.
         */
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Required, non-null {@code isStaff}: Whether the caller is GitHub or Microsoft staff.
         */
        public Builder isStaff(Boolean value) {
            this.isStaff = value;
            return this;
        }

        /**
         * Required, non-null {@code isExperimental}: Whether the caller is in an experimental population.
         */
        public Builder isExperimental(Boolean value) {
            this.isExperimental = value;
            return this;
        }

        /**
         * Required, non-null {@code isTeam}: Whether the caller belongs to the team population used by feature
         * availability.
         */
        public Builder isTeam(Boolean value) {
            this.isTeam = value;
            return this;
        }

        /**
         * Optional {@code isStaffGithub}: GitHub-staff membership. Omit when it was never recorded: a legacy staff
         * account then counts as both staff populations and keeps every staff feature.
         */
        public Builder isStaffGitHub(Boolean value) {
            this.isStaffGitHub = value;
            return this;
        }

        /**
         * Optional {@code isStaffMicrosoft}: Microsoft-staff membership. Omitted the same way as `isStaffGitHub`.
         */
        public Builder isStaffMicrosoft(Boolean value) {
            this.isStaffMicrosoft = value;
            return this;
        }

        /**
         * Optional {@code baseFlags}: Resolve against this already-computed flag set rather than each flag's declared
         * availability. Keyed by flag name.
         */
        public Builder baseFlags(Map<String, Boolean> value) {
            this.baseFlags = value;
            return this;
        }

        /**
         * Optional {@code environment}: Environment for direct feature-flag overrides and
         * `COPILOT_CLI_ENABLED_FEATURE_FLAGS`. Does not apply `COPILOT_EXP_*` experiment assignments. Defaults to this
         * runtime process's own environment.
         */
        public Builder environment(Map<String, String> value) {
            this.environment = value;
            return this;
        }

        /**
         * Optional {@code config}: User settings to apply, including `enabledFeatureFlags`, legacy
         * `feature_flags.enabled`, and supported convenience settings.
         */
        public Builder config(Object value) {
            this.config = WireJson.trackNull(this.$explicitNulls, "config", value);
            return this;
        }

        /**
         * Optional {@code flagOverrides}: Flags forced to a value after every other layer, keyed by flag name.
         */
        public Builder flagOverrides(Map<String, Boolean> value) {
            this.flagOverrides = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public FeatureFlagsResolveParams build() {
            return new FeatureFlagsResolveParams(workingDirectory, WireJson.required(isStaff, "isStaff"), WireJson.required(isExperimental, "isExperimental"), WireJson.required(isTeam, "isTeam"),
                    isStaffGitHub, isStaffMicrosoft, baseFlags, environment, config, flagOverrides, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, config == null ? "config" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<FeatureFlagsResolveParams> {
        @Override
        public FeatureFlagsResolveParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, FeatureFlagsResolveParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "config");
            return new FeatureFlagsResolveParams(WireJson.readProperty(context, tree, "workingDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "isStaff", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "isExperimental", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "isTeam", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "isStaffGithub", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "isStaffMicrosoft", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "baseFlags", new com.fasterxml.jackson.core.type.TypeReference<Map<String, Boolean>>() {}), WireJson.readProperty(context, tree, "environment", new com.fasterxml.jackson.core.type.TypeReference<Map<String, String>>() {}), WireJson.readProperty(context, tree, "config", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "flagOverrides", new com.fasterxml.jackson.core.type.TypeReference<Map<String, Boolean>>() {}), $explicitNulls);
        }
    }
}

/**
 * Caller population and startup inputs to resolve named online-experiment gates for. Carries no account: the runtime resolves the assignment for the authentication it already holds.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = FeatureFlagsResolveStartupGatesParams.$NullableDeserializer.class)
record FeatureFlagsResolveStartupGatesParams(
    /** Repository directory whose team membership the runtime resolves. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Explicit static overrides applied after environment and configuration. */
    @JsonProperty("flagOverrides") Map<String, Boolean> flagOverrides,
    /** Explicit experiment overrides applied after cached assignments. */
    @JsonProperty("expFlagOverrides") Object expFlagOverrides,
    /** The feature flags to resolve. A name this runtime does not declare is reported as an error rather than as a disabled flag. */
    @JsonProperty("flags") List<String> flags,
    /** Whether the caller is GitHub or Microsoft staff. */
    @JsonProperty("isStaff") Boolean isStaff,
    /** Whether the caller is in an experimental population. */
    @JsonProperty("isExperimental") Boolean isExperimental,
    /** Whether the caller belongs to a team plan. */
    @JsonProperty("isTeam") Boolean isTeam,
    /** GitHub-staff membership. Omit when it was never recorded: a legacy staff account then counts as both staff populations and keeps every staff feature. */
    @JsonProperty("isStaffGithub") Boolean isStaffGitHub,
    /** Microsoft-staff membership. Omitted the same way as `isStaffGitHub`. */
    @JsonProperty("isStaffMicrosoft") Boolean isStaffMicrosoft,
    /** Environment to read flag overrides from. Defaults to this runtime process's own environment. */
    @JsonProperty("environment") Map<String, String> environment,
    /** User settings document whose `featureFlags` block is layered on top of the resolved set. */
    @JsonProperty("config") Object config,
    /** Whether streamer mode is on, which withholds the populations an experiment would otherwise segment on. */
    @JsonProperty("streamerMode") Boolean streamerMode,
    /** When this installation first launched, in milliseconds since the Unix epoch. Experiments that segment on installation age read it. Omit when the first launch was never recorded. */
    @JsonProperty("firstLaunchAtMillis") Double firstLaunchAtMillis,
    /** Whether the runtime may refresh the cached assignment over the network without an active session. The refresh never blocks this call: the answer comes from the cache either way, so a refresh only affects a later launch. */
    @JsonProperty("refreshWithoutSession") Boolean refreshWithoutSession,
    /** Include isTeamRepository beside the requested gates. One launch can then share its fresh audience with static resolution. An empty flags list reads no authentication or experiment assignments. */
    @JsonProperty("includeTeamMembership") Boolean includeTeamMembership,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    FeatureFlagsResolveStartupGatesParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /**
     * {@return a new builder requiring calls to {@code flags, isStaff, isExperimental, isTeam, streamerMode,
     * refreshWithoutSession}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private String workingDirectory;
        private Map<String, Boolean> flagOverrides;
        private Object expFlagOverrides;
        private List<String> flags;
        private Boolean isStaff;
        private Boolean isExperimental;
        private Boolean isTeam;
        private Boolean isStaffGitHub;
        private Boolean isStaffMicrosoft;
        private Map<String, String> environment;
        private Object config;
        private Boolean streamerMode;
        private Double firstLaunchAtMillis;
        private Boolean refreshWithoutSession;
        private Boolean includeTeamMembership;

        /**
         * Optional {@code workingDirectory}: Repository directory whose team membership the runtime resolves.
         */
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Optional {@code flagOverrides}: Explicit static overrides applied after environment and configuration.
         */
        public Builder flagOverrides(Map<String, Boolean> value) {
            this.flagOverrides = value;
            return this;
        }

        /**
         * Optional {@code expFlagOverrides}: Explicit experiment overrides applied after cached assignments.
         */
        public Builder expFlagOverrides(Object value) {
            this.expFlagOverrides = WireJson.trackNull(this.$explicitNulls, "expFlagOverrides", value);
            return this;
        }

        /**
         * Required, non-null {@code flags}: The feature flags to resolve. A name this runtime does not declare is
         * reported as an error rather than as a disabled flag.
         */
        public Builder flags(List<String> value) {
            this.flags = value;
            return this;
        }

        /**
         * Required, non-null {@code isStaff}: Whether the caller is GitHub or Microsoft staff.
         */
        public Builder isStaff(Boolean value) {
            this.isStaff = value;
            return this;
        }

        /**
         * Required, non-null {@code isExperimental}: Whether the caller is in an experimental population.
         */
        public Builder isExperimental(Boolean value) {
            this.isExperimental = value;
            return this;
        }

        /**
         * Required, non-null {@code isTeam}: Whether the caller belongs to a team plan.
         */
        public Builder isTeam(Boolean value) {
            this.isTeam = value;
            return this;
        }

        /**
         * Optional {@code isStaffGithub}: GitHub-staff membership. Omit when it was never recorded: a legacy staff
         * account then counts as both staff populations and keeps every staff feature.
         */
        public Builder isStaffGitHub(Boolean value) {
            this.isStaffGitHub = value;
            return this;
        }

        /**
         * Optional {@code isStaffMicrosoft}: Microsoft-staff membership. Omitted the same way as `isStaffGitHub`.
         */
        public Builder isStaffMicrosoft(Boolean value) {
            this.isStaffMicrosoft = value;
            return this;
        }

        /**
         * Optional {@code environment}: Environment to read flag overrides from. Defaults to this runtime process's own
         * environment.
         */
        public Builder environment(Map<String, String> value) {
            this.environment = value;
            return this;
        }

        /**
         * Optional {@code config}: User settings document whose `featureFlags` block is layered on top of the resolved
         * set.
         */
        public Builder config(Object value) {
            this.config = WireJson.trackNull(this.$explicitNulls, "config", value);
            return this;
        }

        /**
         * Required, non-null {@code streamerMode}: Whether streamer mode is on, which withholds the populations an
         * experiment would otherwise segment on.
         */
        public Builder streamerMode(Boolean value) {
            this.streamerMode = value;
            return this;
        }

        /**
         * Optional {@code firstLaunchAtMillis}: When this installation first launched, in milliseconds since the Unix
         * epoch. Experiments that segment on installation age read it. Omit when the first launch was never recorded.
         */
        public Builder firstLaunchAtMillis(Double value) {
            this.firstLaunchAtMillis = value;
            return this;
        }

        /**
         * Required, non-null {@code refreshWithoutSession}: Whether the runtime may refresh the cached assignment over
         * the network without an active session. The refresh never blocks this call: the answer comes from the cache
         * either way, so a refresh only affects a later launch.
         */
        public Builder refreshWithoutSession(Boolean value) {
            this.refreshWithoutSession = value;
            return this;
        }

        /**
         * Optional {@code includeTeamMembership}: Include isTeamRepository beside the requested gates. One launch can
         * then share its fresh audience with static resolution. An empty flags list reads no authentication or
         * experiment assignments.
         */
        public Builder includeTeamMembership(Boolean value) {
            this.includeTeamMembership = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public FeatureFlagsResolveStartupGatesParams build() {
            return new FeatureFlagsResolveStartupGatesParams(workingDirectory, flagOverrides, expFlagOverrides, WireJson.required(flags, "flags"), WireJson.required(isStaff, "isStaff"),
                    WireJson.required(isExperimental, "isExperimental"), WireJson.required(isTeam, "isTeam"), isStaffGitHub, isStaffMicrosoft, environment, config,
                    WireJson.required(streamerMode, "streamerMode"), firstLaunchAtMillis, WireJson.required(refreshWithoutSession, "refreshWithoutSession"), includeTeamMembership,
                    WireJson.explicitNulls($explicitNulls::contains, "expFlagOverrides", "config"));
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, expFlagOverrides == null ? "expFlagOverrides" : null, config == null ? "config" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<FeatureFlagsResolveStartupGatesParams> {
        @Override
        public FeatureFlagsResolveStartupGatesParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, FeatureFlagsResolveStartupGatesParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "expFlagOverrides", "config");
            return new FeatureFlagsResolveStartupGatesParams(WireJson.readProperty(context, tree, "workingDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "flagOverrides", new com.fasterxml.jackson.core.type.TypeReference<Map<String, Boolean>>() {}), WireJson.readProperty(context, tree, "expFlagOverrides", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "flags", new com.fasterxml.jackson.core.type.TypeReference<List<String>>() {}), WireJson.readProperty(context, tree, "isStaff", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "isExperimental", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "isTeam", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "isStaffGithub", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "isStaffMicrosoft", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "environment", new com.fasterxml.jackson.core.type.TypeReference<Map<String, String>>() {}), WireJson.readProperty(context, tree, "config", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "streamerMode", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "firstLaunchAtMillis", new com.fasterxml.jackson.core.type.TypeReference<Double>() {}), WireJson.readProperty(context, tree, "refreshWithoutSession", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "includeTeamMembership", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), $explicitNulls);
        }
    }
}
