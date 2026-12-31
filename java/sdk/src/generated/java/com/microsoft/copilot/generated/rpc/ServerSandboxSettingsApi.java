/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.microsoft.copilot.CopilotExperimental;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code sandbox.settings} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerSandboxSettingsApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerSandboxSettingsApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Resolves a stored sandbox settings object into the effective one, filling every value the user left unset with its default. Read this to render or reason about the sandbox configuration a session would actually run under, rather than the sparse document the user wrote.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<JsonNode> applyDefaults(SandboxSettingsApplyDefaultsParams params) {
        return caller.invoke("sandbox.settings.applyDefaults", params, JsonNode.class);
    }

    /**
     * Resolves the settings file for an explicit host context. Editors can capture their file baseline before an asynchronous settings read.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<String> getPath(SandboxSettingsGetPathParams params) {
        return caller.invoke("sandbox.settings.getPath", params, String.class);
    }

    /**
     * Reads sandbox settings from the supplied host context and applies runtime defaults. Editors and other local hosts can inspect both the resolved settings and the sparse stored override.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<SandboxSettingsLoadResult> load(SandboxSettingsLoadParams params) {
        return caller.invoke("sandbox.settings.load", params, SandboxSettingsLoadResult.class);
    }

    /**
     * Merges and persists a sandbox settings patch under the runtime settings transaction. Filesystem, network, and seatbelt patches update userPolicy without replacing unrelated settings.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> update(SandboxSettingsUpdateParams params) {
        return caller.invoke("sandbox.settings.update", params, Void.class);
    }

    /**
     * Saves an accepted sandbox path grant for future sessions. Grants remain literal, duplicate entries are not added, and reported read-only entries are removed only by their exact stored spelling.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> persistPathGrant(SandboxSettingsPersistPathGrantParams params) {
        return caller.invoke("sandbox.settings.persistPathGrant", params, Void.class);
    }

}

/**
 * A sandbox filesystem policy edit that would let a blocked operation run inside the sandbox instead of outside it. Offered only on a sandbox escalation request whose denial adding this path lifts, and only when managed policy permits the grant. A host accepts it with session.sandbox.grantPathForRequest, which adds the path to the session's sandbox policy and re-runs the operation sandboxed. A host that persists sandbox settings must save the optional policy spelling when present; otherwise it must escape every literal `$` in the concrete path as `$$` before saving that path.
 *
 * @apiNote This type is experimental and may change in a future version.
 *
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record PermissionSandboxPathGrant(
    /** Absolute path to add to the sandbox filesystem policy */
    @JsonProperty("path") String path,
    /** The path the sandbox refused, present only when it differs from path. That happens when a write under a read-only folder moves the folder to the read-write paths, when a path that does not exist yet is granted through its nearest existing folder, because the OS sandbox cannot grant a path before it exists, and when either is spelled through a symlink, because a grant covers its path as written, so path is then the resolved location. Hosts should then name path in the offer, since the denial names this one. */
    @JsonProperty("deniedPath") String deniedPath,
    /** Which access the grant confers, and so which policy list the path is added to */
    @JsonProperty("access") PermissionSandboxPathGrantAccess access,
    /** readonlyPaths entries the grant removes, exactly as written in the policy, because a read-only entry for the same location would otherwise keep the path read-only. A host that persists the path must remove these entries from its stored readonlyPaths too. */
    @JsonProperty("removedReadonlyPaths") List<String> removedReadonlyPaths,
    /** Policy spelling to persist for the grant. This can differ from path when a managed allowlist names the same location through an environment expression. Hosts that persist sandbox settings must save this value when present. When it is absent, they must escape every literal `$` in path as `$$` before saving path so the policy grammar does not interpret it as an environment reference. */
    @JsonProperty("persistedPath") String persistedPath,
    /** True when the blocked operation is a shell command that is not proven read-only, so re-running it after the grant could repeat steps it already completed. Hosts can then also offer to accept the grant without re-running, with session.sandbox.grantPathWithoutRerunForRequest. Absent when re-running is safe or the operation is not a shell command. */
    @JsonProperty("rerunMayRepeatSideEffects") Boolean rerunMayRepeatSideEffects
) {

    /** {@return a new builder requiring calls to {@code path, access}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String path;
        private String deniedPath;
        private PermissionSandboxPathGrantAccess access;
        private List<String> removedReadonlyPaths;
        private String persistedPath;
        private Boolean rerunMayRepeatSideEffects;

        /**
         * Required, non-null {@code path}: Absolute path to add to the sandbox filesystem policy
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Optional {@code deniedPath}: The path the sandbox refused, present only when it differs from path. That
         * happens when a write under a read-only folder moves the folder to the read-write paths, when a path that does
         * not exist yet is granted through its nearest existing folder, because the OS sandbox cannot grant a path
         * before it exists, and when either is spelled through a symlink, because a grant covers its path as written,
         * so path is then the resolved location. Hosts should then name path in the offer, since the denial names this
         * one.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder deniedPath(String value) {
            this.deniedPath = value;
            return this;
        }

        /**
         * Required, non-null {@code access}: Which access the grant confers, and so which policy list the path is added
         * to
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder access(PermissionSandboxPathGrantAccess value) {
            this.access = value;
            return this;
        }

        /**
         * Optional {@code removedReadonlyPaths}: readonlyPaths entries the grant removes, exactly as written in the
         * policy, because a read-only entry for the same location would otherwise keep the path read-only. A host that
         * persists the path must remove these entries from its stored readonlyPaths too.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder removedReadonlyPaths(List<String> value) {
            this.removedReadonlyPaths = value;
            return this;
        }

        /**
         * Optional {@code persistedPath}: Policy spelling to persist for the grant. This can differ from path when a
         * managed allowlist names the same location through an environment expression. Hosts that persist sandbox
         * settings must save this value when present. When it is absent, they must escape every literal `$` in path as
         * `$$` before saving path so the policy grammar does not interpret it as an environment reference.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder persistedPath(String value) {
            this.persistedPath = value;
            return this;
        }

        /**
         * Optional {@code rerunMayRepeatSideEffects}: True when the blocked operation is a shell command that is not
         * proven read-only, so re-running it after the grant could repeat steps it already completed. Hosts can then
         * also offer to accept the grant without re-running, with session.sandbox.grantPathWithoutRerunForRequest.
         * Absent when re-running is safe or the operation is not a shell command.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder rerunMayRepeatSideEffects(Boolean value) {
            this.rerunMayRepeatSideEffects = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public PermissionSandboxPathGrant build() {
            return new PermissionSandboxPathGrant(WireJson.required(path, "path"), deniedPath, WireJson.required(access, "access"), removedReadonlyPaths, persistedPath, rerunMayRepeatSideEffects);
        }
    }
}

/**
 * Access a sandbox path grant confers
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum PermissionSandboxPathGrantAccess {
    /** The {@code read} variant. */
    READ("read"),
    /** The {@code readWrite} variant. */
    READWRITE("readWrite");

    private final String value;
    PermissionSandboxPathGrantAccess(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static PermissionSandboxPathGrantAccess fromValue(String value) {
        return WireJson.enumValue(values(), PermissionSandboxPathGrantAccess::getValue, value, "PermissionSandboxPathGrantAccess");
    }
}

/**
 * Verbatim authored userPolicy.filesystem projection preserving missing keys vs explicit empty arrays.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxAuthoredFilesystem(
    /** Authored shared read/write paths, if the key is present. */
    @JsonProperty("readwritePaths") List<String> readwritePaths,
    /** Authored shared read-only paths, if the key is present. */
    @JsonProperty("readonlyPaths") List<String> readonlyPaths,
    /** Authored shared denied paths, if the key is present. */
    @JsonProperty("deniedPaths") List<String> deniedPaths,
    /** Authored shared enumerate-only paths, if the key is present. */
    @JsonProperty("enumeratePaths") List<String> enumeratePaths,
    /** Authored per-OS filesystem overrides under userPolicy.filesystem.platforms, if present. */
    @JsonProperty("platforms") SandboxAuthoredFilesystemPlatforms platforms
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<String> readwritePaths;
        private List<String> readonlyPaths;
        private List<String> deniedPaths;
        private List<String> enumeratePaths;
        private SandboxAuthoredFilesystemPlatforms platforms;

        /**
         * Optional {@code readwritePaths}: Authored shared read/write paths, if the key is present.
         */
        public Builder readwritePaths(List<String> value) {
            this.readwritePaths = value;
            return this;
        }

        /**
         * Optional {@code readonlyPaths}: Authored shared read-only paths, if the key is present.
         */
        public Builder readonlyPaths(List<String> value) {
            this.readonlyPaths = value;
            return this;
        }

        /**
         * Optional {@code deniedPaths}: Authored shared denied paths, if the key is present.
         */
        public Builder deniedPaths(List<String> value) {
            this.deniedPaths = value;
            return this;
        }

        /**
         * Optional {@code enumeratePaths}: Authored shared enumerate-only paths, if the key is present.
         */
        public Builder enumeratePaths(List<String> value) {
            this.enumeratePaths = value;
            return this;
        }

        /**
         * Optional {@code platforms}: Authored per-OS filesystem overrides under userPolicy.filesystem.platforms, if
         * present.
         */
        public Builder platforms(SandboxAuthoredFilesystemPlatforms value) {
            this.platforms = value;
            return this;
        }

        /** {@return a new record} */
        public SandboxAuthoredFilesystem build() {
            return new SandboxAuthoredFilesystem(readwritePaths, readonlyPaths, deniedPaths, enumeratePaths, platforms);
        }
    }
}

/**
 * Verbatim authored path lists for one OS branch under userPolicy.filesystem.platforms.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxAuthoredFilesystemPlatform(
    /** Authored read/write paths for this OS branch, if the key is present. */
    @JsonProperty("readwritePaths") List<String> readwritePaths,
    /** Authored read-only paths for this OS branch, if the key is present. */
    @JsonProperty("readonlyPaths") List<String> readonlyPaths,
    /** Authored denied paths for this OS branch, if the key is present. */
    @JsonProperty("deniedPaths") List<String> deniedPaths,
    /** Authored enumerate-only paths for this OS branch, if the key is present. */
    @JsonProperty("enumeratePaths") List<String> enumeratePaths
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private List<String> readwritePaths;
        private List<String> readonlyPaths;
        private List<String> deniedPaths;
        private List<String> enumeratePaths;

        /**
         * Optional {@code readwritePaths}: Authored read/write paths for this OS branch, if the key is present.
         */
        public Builder readwritePaths(List<String> value) {
            this.readwritePaths = value;
            return this;
        }

        /**
         * Optional {@code readonlyPaths}: Authored read-only paths for this OS branch, if the key is present.
         */
        public Builder readonlyPaths(List<String> value) {
            this.readonlyPaths = value;
            return this;
        }

        /**
         * Optional {@code deniedPaths}: Authored denied paths for this OS branch, if the key is present.
         */
        public Builder deniedPaths(List<String> value) {
            this.deniedPaths = value;
            return this;
        }

        /**
         * Optional {@code enumeratePaths}: Authored enumerate-only paths for this OS branch, if the key is present.
         */
        public Builder enumeratePaths(List<String> value) {
            this.enumeratePaths = value;
            return this;
        }

        /** {@return a new record} */
        public SandboxAuthoredFilesystemPlatform build() {
            return new SandboxAuthoredFilesystemPlatform(readwritePaths, readonlyPaths, deniedPaths, enumeratePaths);
        }
    }
}

/**
 * Verbatim authored OS branches under userPolicy.filesystem.platforms.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxAuthoredFilesystemPlatforms(
    /** Authored Windows filesystem path overrides, if present. */
    @JsonProperty("windows") SandboxAuthoredFilesystemPlatform windows,
    /** Authored Linux filesystem path overrides, if present. */
    @JsonProperty("linux") SandboxAuthoredFilesystemPlatform linux,
    /** Authored macOS filesystem path overrides, if present. */
    @JsonProperty("macos") SandboxAuthoredFilesystemPlatform macos
) {

    /** {@return a new builder with no required setters} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private SandboxAuthoredFilesystemPlatform windows;
        private SandboxAuthoredFilesystemPlatform linux;
        private SandboxAuthoredFilesystemPlatform macos;

        /**
         * Optional {@code windows}: Authored Windows filesystem path overrides, if present.
         */
        public Builder windows(SandboxAuthoredFilesystemPlatform value) {
            this.windows = value;
            return this;
        }

        /**
         * Optional {@code linux}: Authored Linux filesystem path overrides, if present.
         */
        public Builder linux(SandboxAuthoredFilesystemPlatform value) {
            this.linux = value;
            return this;
        }

        /**
         * Optional {@code macos}: Authored macOS filesystem path overrides, if present.
         */
        public Builder macos(SandboxAuthoredFilesystemPlatform value) {
            this.macos = value;
            return this;
        }

        /** {@return a new record} */
        public SandboxAuthoredFilesystemPlatforms build() {
            return new SandboxAuthoredFilesystemPlatforms(windows, linux, macos);
        }
    }
}

/**
 * Runtime OS target used to resolve sandbox platform filesystem overrides.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SandboxExecutionTarget {
    /** The {@code windows} variant. */
    WINDOWS("windows"),
    /** The {@code linux} variant. */
    LINUX("linux"),
    /** The {@code macos} variant. */
    MACOS("macos");

    private final String value;
    SandboxExecutionTarget(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SandboxExecutionTarget fromValue(String value) {
        return WireJson.enumValue(values(), SandboxExecutionTarget::getValue, value, "SandboxExecutionTarget");
    }
}

/**
 * Authored filesystem branch targeted by a sparse sandbox path edit.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SandboxPathBranch {
    /** The {@code common} variant. */
    COMMON("common"),
    /** The {@code windows} variant. */
    WINDOWS("windows"),
    /** The {@code linux} variant. */
    LINUX("linux"),
    /** The {@code macos} variant. */
    MACOS("macos");

    private final String value;
    SandboxPathBranch(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SandboxPathBranch fromValue(String value) {
        return WireJson.enumValue(values(), SandboxPathBranch::getValue, value, "SandboxPathBranch");
    }
}

/**
 * Sparse entry-level add/remove delta for one authored sandbox filesystem path list.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxPathListEdit(
    /** Authored filesystem branch (`common`, `windows`, `linux`, or `macos`) to edit. */
    @JsonProperty("branch") SandboxPathBranch branch,
    /** Filesystem path list key to edit within the target branch. */
    @JsonProperty("list") SandboxPathListKey list,
    /** Literal path entries to remove from the target list. */
    @JsonProperty("remove") List<String> remove,
    /** Literal path entries to append to the target list. */
    @JsonProperty("add") List<String> add
) {

    /** {@return a new builder requiring calls to {@code branch, list}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private SandboxPathBranch branch;
        private SandboxPathListKey list;
        private List<String> remove;
        private List<String> add;

        /**
         * Required, non-null {@code branch}: Authored filesystem branch (`common`, `windows`, `linux`, or `macos`) to
         * edit.
         */
        public Builder branch(SandboxPathBranch value) {
            this.branch = value;
            return this;
        }

        /**
         * Required, non-null {@code list}: Filesystem path list key to edit within the target branch.
         */
        public Builder list(SandboxPathListKey value) {
            this.list = value;
            return this;
        }

        /**
         * Optional {@code remove}: Literal path entries to remove from the target list.
         */
        public Builder remove(List<String> value) {
            this.remove = value;
            return this;
        }

        /**
         * Optional {@code add}: Literal path entries to append to the target list.
         */
        public Builder add(List<String> value) {
            this.add = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SandboxPathListEdit build() {
            return new SandboxPathListEdit(WireJson.required(branch, "branch"), WireJson.required(list, "list"), remove, add);
        }
    }
}

/**
 * Filesystem path list targeted by a sparse sandbox path edit.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SandboxPathListKey {
    /** The {@code readwritePaths} variant. */
    READWRITEPATHS("readwritePaths"),
    /** The {@code readonlyPaths} variant. */
    READONLYPATHS("readonlyPaths"),
    /** The {@code deniedPaths} variant. */
    DENIEDPATHS("deniedPaths"),
    /** The {@code enumeratePaths} variant. */
    ENUMERATEPATHS("enumeratePaths");

    private final String value;
    SandboxPathListKey(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SandboxPathListKey fromValue(String value) {
        return WireJson.enumValue(values(), SandboxPathListKey::getValue, value, "SandboxPathListKey");
    }
}

/**
 * The stored sandbox settings to resolve against the defaults.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxSettingsApplyDefaultsParams(
    /** The sandbox settings as stored in the settings file. An empty object resolves to the defaults alone. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("stored") Object stored
) {

    /** {@return a new builder requiring calls to {@code stored}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Object stored;
        private boolean $presence0;

        /**
         * Must call this setter for {@code stored}, even if null: The sandbox settings as stored in the settings file.
         * An empty object resolves to the defaults alone.
         */
        public Builder stored(Object value) {
            this.stored = value;
            this.$presence0 = true;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} if a required setter is omitted. */
        public SandboxSettingsApplyDefaultsParams build() {
            return new SandboxSettingsApplyDefaultsParams(WireJson.required(stored, "stored", $presence0));
        }
    }
}

/**
 * The filesystem and environment facts a user-settings file is resolved from. Passed explicitly rather than read from the runtime's own process, so a host whose configuration directory differs from its process environment resolves the file it means.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxSettingsGetPathParams(
    /** The Copilot configuration directory, when the host set one. Takes precedence over `COPILOT_HOME` and the home directory. */
    @JsonProperty("configDir") String configDir,
    /** The user's home directory, used when neither a configuration directory nor `COPILOT_HOME` is set. */
    @JsonProperty("homeDirectory") String homeDirectory,
    /** The host's environment variables. `COPILOT_HOME` is read from here, as are the variables a settings hook may expand. */
    @JsonProperty("environment") Map<String, Object> environment
) {

    /** {@return a new builder requiring calls to {@code homeDirectory, environment}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String configDir;
        private String homeDirectory;
        private Map<String, Object> environment;

        /**
         * Optional {@code configDir}: The Copilot configuration directory, when the host set one. Takes precedence over
         * `COPILOT_HOME` and the home directory.
         */
        public Builder configDir(String value) {
            this.configDir = value;
            return this;
        }

        /**
         * Required, non-null {@code homeDirectory}: The user's home directory, used when neither a configuration
         * directory nor `COPILOT_HOME` is set.
         */
        public Builder homeDirectory(String value) {
            this.homeDirectory = value;
            return this;
        }

        /**
         * Required, non-null {@code environment}: The host's environment variables. `COPILOT_HOME` is read from here,
         * as are the variables a settings hook may expand.
         */
        public Builder environment(Map<String, Object> value) {
            this.environment = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SandboxSettingsGetPathParams build() {
            return new SandboxSettingsGetPathParams(configDir, WireJson.required(homeDirectory, "homeDirectory"), WireJson.required(environment, "environment"));
        }
    }
}

/**
 * The host context to read sandbox settings from.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxSettingsLoadParams(
    /** The configuration directory, home directory, and environment used to resolve settings.json. */
    @JsonProperty("context") UserSettingsHostContext context,
    /** Reject a settings warning instead of returning recovered settings, for a caller about to edit the document. */
    @JsonProperty("rejectWarnings") Boolean rejectWarnings
) {

    /** {@return a new builder requiring calls to {@code context}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private UserSettingsHostContext context;
        private Boolean rejectWarnings;

        /**
         * Required, non-null {@code context}: The configuration directory, home directory, and environment used to
         * resolve settings.json.
         */
        public Builder context(UserSettingsHostContext value) {
            this.context = value;
            return this;
        }

        /**
         * Optional {@code rejectWarnings}: Reject a settings warning instead of returning recovered settings, for a
         * caller about to edit the document.
         */
        public Builder rejectWarnings(Boolean value) {
            this.rejectWarnings = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SandboxSettingsLoadParams build() {
            return new SandboxSettingsLoadParams(WireJson.required(context, "context"), rejectWarnings);
        }
    }
}

/**
 * The resolved sandbox settings and the user's sparse stored override.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxSettingsLoadResult(
    /** The resolved path to the user's settings.json file. */
    @JsonProperty("settingsPath") String settingsPath,
    /** Sandbox settings with all runtime defaults applied. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("resolved") Object resolved,
    /** The stored sandbox object, or an empty object when the user has no override. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("stored") Object stored,
    /** Runtime execution OS target when supported, omitted when unknown. */
    @JsonProperty("executionTarget") SandboxExecutionTarget executionTarget,
    /** Verbatim authored userPolicy.filesystem projection preserving absent keys and explicit empty arrays. */
    @JsonProperty("authoredFilesystem") SandboxAuthoredFilesystem authoredFilesystem
) {

    /** {@return a new builder requiring calls to {@code settingsPath, resolved, stored}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String settingsPath;
        private Object resolved;
        private boolean $presence1;
        private Object stored;
        private boolean $presence2;
        private SandboxExecutionTarget executionTarget;
        private SandboxAuthoredFilesystem authoredFilesystem;

        /**
         * Required, non-null {@code settingsPath}: The resolved path to the user's settings.json file.
         */
        public Builder settingsPath(String value) {
            this.settingsPath = value;
            return this;
        }

        /**
         * Must call this setter for {@code resolved}, even if null: Sandbox settings with all runtime defaults applied.
         */
        public Builder resolved(Object value) {
            this.resolved = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Must call this setter for {@code stored}, even if null: The stored sandbox object, or an empty object when
         * the user has no override.
         */
        public Builder stored(Object value) {
            this.stored = value;
            this.$presence2 = true;
            return this;
        }

        /**
         * Optional {@code executionTarget}: Runtime execution OS target when supported, omitted when unknown.
         */
        public Builder executionTarget(SandboxExecutionTarget value) {
            this.executionTarget = value;
            return this;
        }

        /**
         * Optional {@code authoredFilesystem}: Verbatim authored userPolicy.filesystem projection preserving absent
         * keys and explicit empty arrays.
         */
        public Builder authoredFilesystem(SandboxAuthoredFilesystem value) {
            this.authoredFilesystem = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SandboxSettingsLoadResult build() {
            return new SandboxSettingsLoadResult(WireJson.required(settingsPath, "settingsPath"), WireJson.required(resolved, "resolved", $presence1), WireJson.required(stored, "stored", $presence2),
                    executionTarget, authoredFilesystem);
        }
    }
}

/**
 * A literal sandbox path grant to save in the user's settings.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxSettingsPersistPathGrantParams(
    /** The configuration directory, home directory, and environment used to resolve settings.json. */
    @JsonProperty("context") UserSettingsHostContext context,
    /** The path grant to persist, including read-only entries to remove by their exact stored spelling. */
    @JsonProperty("grant") PermissionSandboxPathGrant grant
) {

    /** {@return a new builder requiring calls to {@code context, grant}} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private UserSettingsHostContext context;
        private PermissionSandboxPathGrant grant;

        /**
         * Required, non-null {@code context}: The configuration directory, home directory, and environment used to
         * resolve settings.json.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder context(UserSettingsHostContext value) {
            this.context = value;
            return this;
        }

        /**
         * Required, non-null {@code grant}: The path grant to persist, including read-only entries to remove by their
         * exact stored spelling.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder grant(PermissionSandboxPathGrant value) {
            this.grant = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SandboxSettingsPersistPathGrantParams build() {
            return new SandboxSettingsPersistPathGrantParams(WireJson.required(context, "context"), WireJson.required(grant, "grant"));
        }
    }
}

/**
 * A sandbox settings patch and the host context that selects its settings file.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SandboxSettingsUpdateParams(
    /** The configuration directory, home directory, and environment used to resolve settings.json. */
    @JsonProperty("context") UserSettingsHostContext context,
    /** Sandbox settings changes. Filesystem, network, and seatbelt fields merge into userPolicy; other supported fields merge at the sandbox root. */
    @JsonInclude(JsonInclude.Include.ALWAYS)
    @JsonProperty("patch") Object patch,
    /** Optional sparse entry-level deltas for authored filesystem path lists. */
    @JsonProperty("filesystemEdits") List<SandboxPathListEdit> filesystemEdits,
    /** Optional local session ID used to validate newly introduced Windows Enumerate overlaps against the session's effective policy before saving. */
    @JsonProperty("validationSessionId") String validationSessionId
) {

    /** {@return a new builder requiring calls to {@code context, patch}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private UserSettingsHostContext context;
        private Object patch;
        private boolean $presence1;
        private List<SandboxPathListEdit> filesystemEdits;
        private String validationSessionId;

        /**
         * Required, non-null {@code context}: The configuration directory, home directory, and environment used to
         * resolve settings.json.
         */
        public Builder context(UserSettingsHostContext value) {
            this.context = value;
            return this;
        }

        /**
         * Must call this setter for {@code patch}, even if null: Sandbox settings changes. Filesystem, network, and
         * seatbelt fields merge into userPolicy; other supported fields merge at the sandbox root.
         */
        public Builder patch(Object value) {
            this.patch = value;
            this.$presence1 = true;
            return this;
        }

        /**
         * Optional {@code filesystemEdits}: Optional sparse entry-level deltas for authored filesystem path lists.
         */
        public Builder filesystemEdits(List<SandboxPathListEdit> value) {
            this.filesystemEdits = value;
            return this;
        }

        /**
         * Optional {@code validationSessionId}: Optional local session ID used to validate newly introduced Windows
         * Enumerate overlaps against the session's effective policy before saving.
         */
        public Builder validationSessionId(String value) {
            this.validationSessionId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SandboxSettingsUpdateParams build() {
            return new SandboxSettingsUpdateParams(WireJson.required(context, "context"), WireJson.required(patch, "patch", $presence1), filesystemEdits, validationSessionId);
        }
    }
}
