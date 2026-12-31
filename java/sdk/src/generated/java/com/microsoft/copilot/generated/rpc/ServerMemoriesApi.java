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
 * API methods for the {@code memories} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class ServerMemoriesApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerMemoriesApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Validates and imports semantic memory JSONL through original-owner credentials and scoped runtime sessions. Preserves account policy and conflicts. Dry runs perform no authentication, network calls, or writes.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<MemoriesImportSemanticResult> importSemantic(MemoriesImportSemanticParams params) {
        return caller.invoke("memories.importSemantic", params, MemoriesImportSemanticResult.class);
    }

    /**
     * Validates semantic memory JSONL and stores records under the server's account and repository policy. Dry runs submit no records.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<MemoriesImportResult> import_(MemoriesImportParams params) {
        return caller.invoke("memories.import", params, MemoriesImportResult.class);
    }

}

/**
 * Memory import input. Authentication remains bound to the calling runtime owner.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(using = MemoriesImportSemanticParams.$NullableDeserializer.class)
record MemoriesImportSemanticParams(
    /** Runtime settings overrides, with the original caller's configuration root. */
    @JsonProperty("settings") Object settings,
    /** Semantic memory JSONL. */
    @JsonProperty("jsonl") String jsonl,
    /** Working directory for temporary, scoped memory sessions. */
    @JsonProperty("workingDirectory") String workingDirectory,
    /** Validate without authentication, network access, or writes. */
    @JsonProperty("dryRun") Boolean dryRun,
    /** Conflict policy, defaulting to error. */
    @JsonProperty("onConflict") SemanticMemoryConflictPolicy onConflict,
    @com.fasterxml.jackson.annotation.JsonIgnore java.util.Set<String> $explicitNulls
) {

    /**
     * Creates a record positionally.
     * Use {@link #builder()} for named construction.
     */
    MemoriesImportSemanticParams { $explicitNulls = $explicitNulls == null ? java.util.Set.of() : java.util.Set.copyOf($explicitNulls); }

    /** {@return a new builder requiring calls to {@code jsonl, workingDirectory}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private final java.util.Set<String> $explicitNulls = new java.util.LinkedHashSet<>();
        private Object settings;
        private String jsonl;
        private String workingDirectory;
        private Boolean dryRun;
        private SemanticMemoryConflictPolicy onConflict;

        /**
         * Optional {@code settings}: Runtime settings overrides, with the original caller's configuration root.
         */
        public Builder settings(Object value) {
            this.settings = WireJson.trackNull(this.$explicitNulls, "settings", value);
            return this;
        }

        /**
         * Required, non-null {@code jsonl}: Semantic memory JSONL.
         */
        public Builder jsonl(String value) {
            this.jsonl = value;
            return this;
        }

        /**
         * Required, non-null {@code workingDirectory}: Working directory for temporary, scoped memory sessions.
         */
        public Builder workingDirectory(String value) {
            this.workingDirectory = value;
            return this;
        }

        /**
         * Optional {@code dryRun}: Validate without authentication, network access, or writes.
         */
        public Builder dryRun(Boolean value) {
            this.dryRun = value;
            return this;
        }

        /**
         * Optional {@code onConflict}: Conflict policy, defaulting to error.
         */
        public Builder onConflict(SemanticMemoryConflictPolicy value) {
            this.onConflict = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public MemoriesImportSemanticParams build() {
            return new MemoriesImportSemanticParams(settings, WireJson.required(jsonl, "jsonl"), WireJson.required(workingDirectory, "workingDirectory"), dryRun, onConflict, $explicitNulls);
        }
    }

    @com.fasterxml.jackson.annotation.JsonAnyGetter
    @JsonInclude(value = JsonInclude.Include.ALWAYS, content = JsonInclude.Include.ALWAYS)
    public java.util.Map<String, Object> $nullableProperties() {
        return WireJson.nullProperties($explicitNulls, settings == null ? "settings" : null);
    }

    public static final class $NullableDeserializer extends com.fasterxml.jackson.databind.JsonDeserializer<MemoriesImportSemanticParams> {
        @Override
        public MemoriesImportSemanticParams deserialize(com.fasterxml.jackson.core.JsonParser parser,
                com.fasterxml.jackson.databind.DeserializationContext context) throws java.io.IOException {
            var tree = WireJson.readObject(parser, context, MemoriesImportSemanticParams.class);
            var $explicitNulls = WireJson.explicitNulls(tree, "settings");
            return new MemoriesImportSemanticParams(WireJson.readProperty(context, tree, "settings", new com.fasterxml.jackson.core.type.TypeReference<Object>() {}), WireJson.readProperty(context, tree, "jsonl", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "workingDirectory", new com.fasterxml.jackson.core.type.TypeReference<String>() {}), WireJson.readProperty(context, tree, "dryRun", new com.fasterxml.jackson.core.type.TypeReference<Boolean>() {}), WireJson.readProperty(context, tree, "onConflict", new com.fasterxml.jackson.core.type.TypeReference<SemanticMemoryConflictPolicy>() {}), $explicitNulls);
        }
    }
}

/**
 * Semantic memory import outcome.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record MemoriesImportSemanticResult(
    /** Whether every record succeeded or was skipped. */
    @JsonProperty("ok") Boolean ok,
    /** Stable aggregate result code. */
    @JsonProperty("code") String code,
    /** Human-readable aggregate result. */
    @JsonProperty("message") String message,
    /** Whether the call only validated input. */
    @JsonProperty("dryRun") Boolean dryRun,
    /** Record outcome counts. */
    @JsonProperty("imported") SemanticMemoryImportCounts imported,
    /** Input validation diagnostics. */
    @JsonProperty("diagnostics") List<SemanticImportDiagnostic> diagnostics,
    /** Individual record outcomes, in input order. */
    @JsonProperty("records") List<SemanticMemoryImportItemResult> records
) {

    /** {@return a new builder requiring calls to {@code ok, code, message, dryRun, imported, diagnostics, records}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Boolean ok;
        private String code;
        private String message;
        private Boolean dryRun;
        private SemanticMemoryImportCounts imported;
        private List<SemanticImportDiagnostic> diagnostics;
        private List<SemanticMemoryImportItemResult> records;

        /**
         * Required, non-null {@code ok}: Whether every record succeeded or was skipped.
         */
        public Builder ok(Boolean value) {
            this.ok = value;
            return this;
        }

        /**
         * Required, non-null {@code code}: Stable aggregate result code.
         */
        public Builder code(String value) {
            this.code = value;
            return this;
        }

        /**
         * Required, non-null {@code message}: Human-readable aggregate result.
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /**
         * Required, non-null {@code dryRun}: Whether the call only validated input.
         */
        public Builder dryRun(Boolean value) {
            this.dryRun = value;
            return this;
        }

        /**
         * Required, non-null {@code imported}: Record outcome counts.
         */
        public Builder imported(SemanticMemoryImportCounts value) {
            this.imported = value;
            return this;
        }

        /**
         * Required, non-null {@code diagnostics}: Input validation diagnostics.
         */
        public Builder diagnostics(List<SemanticImportDiagnostic> value) {
            this.diagnostics = value;
            return this;
        }

        /**
         * Required, non-null {@code records}: Individual record outcomes, in input order.
         */
        public Builder records(List<SemanticMemoryImportItemResult> value) {
            this.records = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public MemoriesImportSemanticResult build() {
            return new MemoriesImportSemanticResult(WireJson.required(ok, "ok"), WireJson.required(code, "code"), WireJson.required(message, "message"), WireJson.required(dryRun, "dryRun"),
                    WireJson.required(imported, "imported"), WireJson.required(diagnostics, "diagnostics"), WireJson.required(records, "records"));
        }
    }
}

/**
 * Conflict handling for a semantic memory import.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SemanticMemoryConflictPolicy {
    /** The {@code skip} variant. */
    SKIP("skip"),
    /** The {@code error} variant. */
    ERROR("error");

    private final String value;
    SemanticMemoryConflictPolicy(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SemanticMemoryConflictPolicy fromValue(String value) {
        return WireJson.enumValue(values(), SemanticMemoryConflictPolicy::getValue, value, "SemanticMemoryConflictPolicy");
    }
}

/**
 * Number of submitted memories and their outcomes.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SemanticMemoryImportCounts(
    /** Total validated input records. */
    @JsonProperty("total") Long total,
    /** Successfully stored records. */
    @JsonProperty("imported") Long imported,
    /** Duplicate or conflicting records skipped by policy. */
    @JsonProperty("skipped") Long skipped,
    /** Failed records. */
    @JsonProperty("failed") Long failed
) {

    /** {@return a new builder requiring calls to {@code total, imported, skipped, failed}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Long total;
        private Long imported;
        private Long skipped;
        private Long failed;

        /**
         * Required, non-null {@code total}: Total validated input records.
         */
        public Builder total(Long value) {
            this.total = value;
            return this;
        }

        /**
         * Required, non-null {@code imported}: Successfully stored records.
         */
        public Builder imported(Long value) {
            this.imported = value;
            return this;
        }

        /**
         * Required, non-null {@code skipped}: Duplicate or conflicting records skipped by policy.
         */
        public Builder skipped(Long value) {
            this.skipped = value;
            return this;
        }

        /**
         * Required, non-null {@code failed}: Failed records.
         */
        public Builder failed(Long value) {
            this.failed = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SemanticMemoryImportCounts build() {
            return new SemanticMemoryImportCounts(WireJson.required(total, "total"), WireJson.required(imported, "imported"), WireJson.required(skipped, "skipped"),
                    WireJson.required(failed, "failed"));
        }
    }
}

/**
 * One semantic memory record outcome.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record SemanticMemoryImportItemResult(
    /** One-based input line. */
    @JsonProperty("line") Long line,
    /** External record identifier, when present. */
    @JsonProperty("externalId") String externalId,
    /** Outcome: imported, skipped, failed, or validated. */
    @JsonProperty("status") SemanticMemoryImportItemStatus status,
    /** Stable operation code. */
    @JsonProperty("code") String code,
    /** Human-readable operation result. */
    @JsonProperty("message") String message
) {

    /** {@return a new builder requiring calls to {@code line, status, code, message}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private Long line;
        private String externalId;
        private SemanticMemoryImportItemStatus status;
        private String code;
        private String message;

        /**
         * Required, non-null {@code line}: One-based input line.
         */
        public Builder line(Long value) {
            this.line = value;
            return this;
        }

        /**
         * Optional {@code externalId}: External record identifier, when present.
         */
        public Builder externalId(String value) {
            this.externalId = value;
            return this;
        }

        /**
         * Required, non-null {@code status}: Outcome: imported, skipped, failed, or validated.
         */
        public Builder status(SemanticMemoryImportItemStatus value) {
            this.status = value;
            return this;
        }

        /**
         * Required, non-null {@code code}: Stable operation code.
         */
        public Builder code(String value) {
            this.code = value;
            return this;
        }

        /**
         * Required, non-null {@code message}: Human-readable operation result.
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public SemanticMemoryImportItemResult build() {
            return new SemanticMemoryImportItemResult(WireJson.required(line, "line"), externalId, WireJson.required(status, "status"), WireJson.required(code, "code"),
                    WireJson.required(message, "message"));
        }
    }
}

/**
 * Outcome for one validated semantic memory record.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
enum SemanticMemoryImportItemStatus {
    /** The {@code validated} variant. */
    VALIDATED("validated"),
    /** The {@code imported} variant. */
    IMPORTED("imported"),
    /** The {@code skipped} variant. */
    SKIPPED("skipped"),
    /** The {@code failed} variant. */
    FAILED("failed");

    private final String value;
    SemanticMemoryImportItemStatus(String value) { this.value = value; }
    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() { return value; }
    @com.fasterxml.jackson.annotation.JsonCreator
    public static SemanticMemoryImportItemStatus fromValue(String value) {
        return WireJson.enumValue(values(), SemanticMemoryImportItemStatus::getValue, value, "SemanticMemoryImportItemStatus");
    }
}
