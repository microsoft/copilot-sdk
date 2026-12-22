/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

// AUTO-GENERATED FILE - DO NOT EDIT
// Generated from: api.schema.json

package com.microsoft.copilot.generated.rpc;

import com.microsoft.copilot.CopilotExperimental;
import java.util.concurrent.CompletableFuture;

/**
 * API methods for the {@code agent} namespace.
 *
 * @since 1.0.0
 */
@javax.annotation.processing.Generated("copilot-sdk-codegen")
public final class SessionAgentApi {

    private final RpcCaller caller;
    private final String sessionId;

    /** @param caller the RPC transport function */
    SessionAgentApi(RpcCaller caller, String sessionId) {
        this.caller = caller;
        this.sessionId = sessionId;
    }

    /**
     * Lists agents available to the session. Defaults to custom agents only; pass includeBuiltInAgents to include the effective built-in agents.
     * <p>
     * Invokes the method with no params, applying the runtime defaults.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionAgentListResult> list() {
        return list(null);
    }

    /**
     * Lists agents available to the session. Defaults to custom agents only; pass includeBuiltInAgents to include the effective built-in agents.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionAgentListResult> list(SessionAgentListParams params) {
        return caller.invoke("session.agent.list", RpcMapper.optionalSessionParams(params, this.sessionId), SessionAgentListResult.class);
    }

    /**
     * Reads the session's already loaded custom-agent definitions and its selected custom-agent definition without running discovery, plugin admission, or publishing events. Applies the agents lockdown filter to both and preserves session order. Returns session-provided agents while the discovery cache is empty.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AgentAvailableSnapshotResult> getAvailableSnapshot() {
        return caller.invoke("session.agent.getAvailableSnapshot", java.util.Map.of("sessionId", this.sessionId), AgentAvailableSnapshotResult.class);
    }

    /**
     * Sets an in-memory authored prompt override for an available agent. For built-in agents, this replaces only the static base prompt while preserving runtime-owned dynamic prompt composition and behavior. The special `general-purpose` agent is not overrideable. Overrides are not persisted; resumed and forked sessions start without them, so the host must re-apply them.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> setPrompt(SessionAgentSetPromptParams params) {
        return caller.invoke("session.agent.setPrompt", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

    /**
     * Fetches the authored prompt of a remote custom agent with the session's credentials. Session prompt overrides do not apply. The result omits the prompt when the service does not find the agent.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AgentFetchRemotePromptResult> fetchRemotePrompt(SessionAgentFetchRemotePromptParams params) {
        return caller.invoke("session.agent.fetchRemotePrompt", RpcMapper.sessionParams(params, this.sessionId), AgentFetchRemotePromptResult.class);
    }

    /**
     * Gets the currently selected custom agent for the session.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionAgentGetCurrentResult> getCurrent() {
        return caller.invoke("session.agent.getCurrent", java.util.Map.of("sessionId", this.sessionId), SessionAgentGetCurrentResult.class);
    }

    /**
     * Selects a custom agent for subsequent turns in the session.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionAgentSelectResult> select(SessionAgentSelectParams params) {
        return caller.invoke("session.agent.select", RpcMapper.sessionParams(params, this.sessionId), SessionAgentSelectResult.class);
    }

    /**
     * Clears the selected custom agent and returns the session to the default agent.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<Void> deselect() {
        return caller.invoke("session.agent.deselect", java.util.Map.of("sessionId", this.sessionId), Void.class);
    }

    /**
     * Reloads custom agent definitions and returns the refreshed list.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    public CompletableFuture<SessionAgentReloadResult> reload() {
        return caller.invoke("session.agent.reload", java.util.Map.of("sessionId", this.sessionId), SessionAgentReloadResult.class);
    }

    /**
     * Accepts one custom-agent metadata attempt using an ephemeral child of the bound session. Preserves its provider and renewable credential owner, selects the existing generation model, suppresses tools and subagent hooks, and limits generation to one turn. The accepting connection owns the attempt until result consumption, cancellation, or session closure.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AgentMetadataGeneration> startMetadataGeneration(SessionAgentStartMetadataGenerationParams params) {
        return caller.invoke("session.agent.startMetadataGeneration", RpcMapper.sessionParams(params, this.sessionId), AgentMetadataGeneration.class);
    }

    /**
     * Waits for the accepted metadata execution, then consumes its result. The existing child owner retains asynchronous teardown. Only the accepting connection and session incarnation may consume the result, once.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<AgentMetadataGenerationResult> getMetadataGenerationResult(SessionAgentGetMetadataGenerationResultParams params) {
        return caller.invoke("session.agent.getMetadataGenerationResult", RpcMapper.sessionParams(params, this.sessionId), AgentMetadataGenerationResult.class);
    }

    /**
     * Cancels an accepted metadata attempt and joins its execution worker. The existing child owner retains asynchronous teardown. Cancellation works before or after a result wait starts, and releases a completed but unconsumed result. Only the accepting connection and session incarnation may cancel the attempt.
     * <p>
     * Note: the {@code sessionId} field in the params record is overridden
     * by the session-scoped wrapper; any value provided is ignored.
     *
     * @apiNote This method is experimental and may change in a future version.
     * @since 1.0.0
     */
    @CopilotExperimental
    CompletableFuture<Void> cancelMetadataGeneration(SessionAgentCancelMetadataGenerationParams params) {
        return caller.invoke("session.agent.cancelMetadataGeneration", RpcMapper.sessionParams(params, this.sessionId), Void.class);
    }

}
