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
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code hooks} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerHooksApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerHooksApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Discovers hook actions enabled under server-side discovery settings from user, repository, plugin, and managed-policy sources.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<HooksDiscoverResult> discover(HooksDiscoverParams params) {
        return caller.invoke("hooks.discover", params, HooksDiscoverResult.class);
    }

    /**
     * Lists user and managed-policy hook actions from the server's configuration, including disabled user actions with their disable keys.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<HooksListResourcesResult> listResources(HooksListResourcesParams params) {
        return caller.invoke("hooks.listResources", params, HooksListResourcesResult.class);
    }

}

/**
 * One user or managed-policy hook action with its persisted enabled state.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HookResourceRow(
    /** Loader identity of the hook action. */
    @JsonProperty("id") String id,
    /** Hook event name. */
    @JsonProperty("event") String event,
    /** Source label. Absent when the loader supplies no source. */
    @JsonProperty("source") String source,
    /** Whether managed policy supplies the action. Policy actions cannot be disabled. */
    @JsonProperty("isPolicy") Boolean isPolicy,
    /** Index of the action within its source event. */
    @JsonProperty("index") Long index,
    /** Display name of the hook. */
    @JsonProperty("name") String name,
    /** Display description of the hook action. */
    @JsonProperty("description") String description,
    /** Durable content-hash key that user.settings.setHookDisabled accepts. */
    @JsonProperty("disableKey") String disableKey,
    /** False when the user disabledHooks setting contains the disable key. */
    @JsonProperty("enabled") Boolean enabled
) {

    /**
     * {@return a new builder requiring calls to {@code id, event, isPolicy, index, name, description, disableKey,
     * enabled}}
     */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String id;
        private String event;
        private String source;
        private Boolean isPolicy;
        private Long index;
        private String name;
        private String description;
        private String disableKey;
        private Boolean enabled;

        /**
         * Required, non-null {@code id}: Loader identity of the hook action.
         */
        public Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Required, non-null {@code event}: Hook event name.
         */
        public Builder event(String value) {
            this.event = value;
            return this;
        }

        /**
         * Optional {@code source}: Source label. Absent when the loader supplies no source.
         */
        public Builder source(String value) {
            this.source = value;
            return this;
        }

        /**
         * Required, non-null {@code isPolicy}: Whether managed policy supplies the action. Policy actions cannot be
         * disabled.
         */
        public Builder isPolicy(Boolean value) {
            this.isPolicy = value;
            return this;
        }

        /**
         * Required, non-null {@code index}: Index of the action within its source event.
         */
        public Builder index(Long value) {
            this.index = value;
            return this;
        }

        /**
         * Required, non-null {@code name}: Display name of the hook.
         */
        public Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required, non-null {@code description}: Display description of the hook action.
         */
        public Builder description(String value) {
            this.description = value;
            return this;
        }

        /**
         * Required, non-null {@code disableKey}: Durable content-hash key that user.settings.setHookDisabled accepts.
         */
        public Builder disableKey(String value) {
            this.disableKey = value;
            return this;
        }

        /**
         * Required, non-null {@code enabled}: False when the user disabledHooks setting contains the disable key.
         */
        public Builder enabled(Boolean value) {
            this.enabled = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HookResourceRow build() {
            return new HookResourceRow(WireJson.required(id, "id"), WireJson.required(event, "event"), source, WireJson.required(isPolicy, "isPolicy"), WireJson.required(index, "index"),
                    WireJson.required(name, "name"), WireJson.required(description, "description"), WireJson.required(disableKey, "disableKey"), WireJson.required(enabled, "enabled"));
        }
    }
}

/**
 * Working directory and optional configuration directory for listing user and managed-policy hook resources.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HooksListResourcesParams(
    /** Absolute working directory used as the hook source root and the repository root for managed-policy discovery. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Copilot configuration directory whose settings and `hooks` directory to read, taking precedence over the server's own `COPILOT_HOME` and default home. Omit it, or pass an empty string, to read the directory the server resolved for itself. */
    @JsonProperty("configDir") String configDir
) {

    /** {@return a new builder requiring calls to {@code workingDirectory}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String workingDirectory;
        private String configDir;

        /**
         * Required, non-null {@code workingDirectory}: Absolute working directory used as the hook source root and the
         * repository root for managed-policy discovery.
         */
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Optional {@code configDir}: Copilot configuration directory whose settings and `hooks` directory to read,
         * taking precedence over the server's own `COPILOT_HOME` and default home. Omit it, or pass an empty string, to
         * read the directory the server resolved for itself.
         */
        public Builder configDir(String value) {
            this.configDir = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HooksListResourcesParams build() {
            return new HooksListResourcesParams(WireJson.required(workingDirectory, "workingDirectory"), configDir);
        }
    }
}

/**
 * User and managed-policy hook actions from the server's configuration, including disabled user actions.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record HooksListResourcesResult(
    /** Hook actions in loader order. */
    @JsonProperty("hooks") List<HookResourceRow> hooks
) {

    /** {@return a new builder requiring calls to {@code hooks}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<HookResourceRow> hooks;

        /**
         * Required, non-null {@code hooks}: Hook actions in loader order.
         */
        public Builder hooks(List<HookResourceRow> value) {
            this.hooks = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public HooksListResourcesResult build() {
            return new HooksListResourcesResult(WireJson.required(hooks, "hooks"));
        }
    }
}
