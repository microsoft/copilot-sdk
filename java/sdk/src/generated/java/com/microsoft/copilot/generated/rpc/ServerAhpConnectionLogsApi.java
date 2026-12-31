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
 * API methods for the {@code ahp.connectionLogs} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerAhpConnectionLogsApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerAhpConnectionLogsApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Opens a redacted diagnostic log owned by this admitted SDK connection, before any relay authentication starts.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AhpConnectionLogRequest> open(AhpConnectionLogsOpenParams params) {
        return caller.invoke("ahp.connectionLogs.open", params, AhpConnectionLogRequest.class);
    }

    /**
     * Appends diagnostic text through the runtime's live secret filter to an owned connection log.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> write(AhpConnectionLogsWriteParams params) {
        return caller.invoke("ahp.connectionLogs.write", params, Void.class);
    }

    /**
     * Waits for an owned connection log's admitted writes to reach its file.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> flush(AhpConnectionLogsFlushParams params) {
        return caller.invoke("ahp.connectionLogs.flush", params, Void.class);
    }

    /**
     * Flushes and closes an owned connection log. The log lifetime is independent of relay authentication and retries.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> close(AhpConnectionLogsCloseParams params) {
        return caller.invoke("ahp.connectionLogs.close", params, Void.class);
    }

}

/**
 * Identifies a diagnostic log owned by the originating SDK connection.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionLogRequest(
    /** Opaque identifier returned by ahp.connectionLogs.open. */
    @JsonProperty("logId") String logId
) {

    /** {@return a new builder requiring calls to {@code logId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String logId;

        /**
         * Required, non-null {@code logId}: Opaque identifier returned by ahp.connectionLogs.open.
         */
        public Builder logId(String value) {
            this.logId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionLogRequest build() {
            return new AhpConnectionLogRequest(WireJson.required(logId, "logId"));
        }
    }
}

/**
 * Identifies a diagnostic log owned by the originating SDK connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionLogsCloseParams(
    /** Opaque identifier returned by ahp.connectionLogs.open. */
    @JsonProperty("logId") String logId
) {

    /** {@return a new builder requiring calls to {@code logId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String logId;

        /**
         * Required, non-null {@code logId}: Opaque identifier returned by ahp.connectionLogs.open.
         */
        public Builder logId(String value) {
            this.logId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionLogsCloseParams build() {
            return new AhpConnectionLogsCloseParams(WireJson.required(logId, "logId"));
        }
    }
}

/**
 * Identifies a diagnostic log owned by the originating SDK connection.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionLogsFlushParams(
    /** Opaque identifier returned by ahp.connectionLogs.open. */
    @JsonProperty("logId") String logId
) {

    /** {@return a new builder requiring calls to {@code logId}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String logId;

        /**
         * Required, non-null {@code logId}: Opaque identifier returned by ahp.connectionLogs.open.
         */
        public Builder logId(String value) {
            this.logId = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionLogsFlushParams build() {
            return new AhpConnectionLogsFlushParams(WireJson.required(logId, "logId"));
        }
    }
}

/**
 * Opens a diagnostic log before outgoing authentication starts.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionLogsOpenParams(
    /** Absolute destination for the connection log. */
    @JsonProperty("path") String path,
    /** Serialized environment metadata for the log header. */
    @JsonProperty("environmentJson") String environmentJson,
    /** Initial values to redact, in addition to the runtime's live secret filter. */
    @JsonProperty("secretValues") List<String> secretValues
) {

    /** {@return a new builder requiring calls to {@code path, environmentJson, secretValues}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String path;
        private String environmentJson;
        private List<String> secretValues;

        /**
         * Required, non-null {@code path}: Absolute destination for the connection log.
         */
        public Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * Required, non-null {@code environmentJson}: Serialized environment metadata for the log header.
         */
        public Builder environmentJson(String value) {
            this.environmentJson = value;
            return this;
        }

        /**
         * Required, non-null {@code secretValues}: Initial values to redact, in addition to the runtime's live secret
         * filter.
         */
        public Builder secretValues(List<String> value) {
            this.secretValues = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionLogsOpenParams build() {
            return new AhpConnectionLogsOpenParams(WireJson.required(path, "path"), WireJson.required(environmentJson, "environmentJson"), WireJson.required(secretValues, "secretValues"));
        }
    }
}

/**
 * Appends a redacted diagnostic message to a connection log.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record AhpConnectionLogsWriteParams(
    /** Opaque connection-owned log identifier. */
    @JsonProperty("logId") String logId,
    /** Diagnostic text to redact and append. */
    @JsonProperty("message") String message
) {

    /** {@return a new builder requiring calls to {@code logId, message}} */
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    public static final class Builder {
        private Builder() {}
        private String logId;
        private String message;

        /**
         * Required, non-null {@code logId}: Opaque connection-owned log identifier.
         */
        public Builder logId(String value) {
            this.logId = value;
            return this;
        }

        /**
         * Required, non-null {@code message}: Diagnostic text to redact and append.
         */
        public Builder message(String value) {
            this.message = value;
            return this;
        }

        /** {@return a new record} Throws {@link IllegalStateException} for missing required inputs or invalid nulls. */
        public AhpConnectionLogsWriteParams build() {
            return new AhpConnectionLogsWriteParams(WireJson.required(logId, "logId"), WireJson.required(message, "message"));
        }
    }
}
