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
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code telemetry} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
final class ServerTelemetryApi {

    private final RpcCaller caller;

    /** @param caller the RPC transport function */
    ServerTelemetryApi(RpcCaller caller) {
        this.caller = caller;
    }

    /**
     * Updates the trusted in-process CLI host's process-wide editor attribution after protocol negotiation. The runtime validates bounded editor names and versions before telemetry export. An omitted or unrecognized editor clears attribution. This method requires private CLI host admission; request metadata never establishes authority.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> setHostEditorAttribution(TelemetrySetHostEditorAttributionParams params) {
        return caller.invoke("telemetry.setHostEditorAttribution", params, Void.class);
    }

}

/**
 * Editor identity for the trusted host's process-wide usage attribution.
 *
 * @apiNote This method is experimental and may change in a future version.
 * @since 1.0.0
 */
@CopilotExperimental
@javax.annotation.processing.Generated("copilot-sdk-codegen")
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
record TelemetrySetHostEditorAttributionParams(
    /** Editor name from negotiated protocol metadata. Omission clears attribution. */
    @JsonProperty("editorName") String editorName,
    /** Editor version from negotiated protocol metadata. */
    @JsonProperty("editorVersion") String editorVersion
) {

    /** {@return a new builder with no required setters} */
    @com.microsoft.copilot.CopilotExperimental
    public static Builder builder() { return new Builder(); }

    /**
     * Named alternative to positional construction. Setters take wire values and return this builder.
     * @since 2.0.0
     */
    @com.microsoft.copilot.CopilotExperimental
    public static final class Builder {
        private Builder() {}
        private String editorName;
        private String editorVersion;

        /**
         * Optional {@code editorName}: Editor name from negotiated protocol metadata. Omission clears attribution.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder editorName(String value) {
            this.editorName = value;
            return this;
        }

        /**
         * Optional {@code editorVersion}: Editor version from negotiated protocol metadata.
         */
        @com.microsoft.copilot.CopilotExperimental
        public Builder editorVersion(String value) {
            this.editorVersion = value;
            return this;
        }

        /** {@return a new record} */
        public TelemetrySetHostEditorAttributionParams build() {
            return new TelemetrySetHostEditorAttributionParams(editorName, editorVersion);
        }
    }
}
