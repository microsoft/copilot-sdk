/*---------------------------------------------------------------------------------------------
 *  Copyright (c) Microsoft Corporation. All rights reserved.
 *--------------------------------------------------------------------------------------------*/

package copilot

import (
	"context"
	"errors"
	"fmt"

	"github.com/microsoft/copilot-sdk/go/v2/rpc"
)

// validateNewClientForMode checks the cross-cutting requirements that
// [ModeEmpty] places on [clientOptions]. Called from [NewClient].
func validateNewClientForMode(opts *clientOptions) {
	if opts == nil || opts.Mode != ModeEmpty {
		return
	}
	// Empty mode requires durable, app-owned storage. Either:
	//   - the app supplied a BaseDirectory the runtime can write to,
	//   - the app supplied a SessionFS implementation,
	//   - or the app is connecting to an externally-managed runtime via
	//     TCPConnection (in which case the host owns storage).
	if opts.BaseDirectory != "" {
		return
	}
	if opts.SessionFS != nil {
		return
	}
	if _, ok := opts.Connection.(TCPConnection); ok {
		return
	}
	panic("Client is in Mode=ModeEmpty but neither BaseDirectory, SessionFS, nor a TCPConnection was supplied. " +
		"Empty mode requires explicit, per-tenant storage; set clientOptions.BaseDirectory or .SessionFS, " +
		"or connect to an externally-managed runtime via TCPConnection.")
}

// validateToolFilterList rejects bare "*" entries with an actionable error
// pointing at the [ToolSet] builder. Called for both availableTools and
// excludedTools.
func validateToolFilterList(field string, list []string) error {
	for _, entry := range list {
		if entry == "*" {
			return fmt.Errorf(
				"invalid %s entry %q: there is no bare wildcard. "+
					"Use one or more of NewToolSet().AddBuiltIn(\"*\"), .AddMCP(\"*\"), or .AddCustom(\"*\") "+
					"to target a specific source",
				field, entry)
		}
	}
	return nil
}

// resolveToolFilterOptions validates the configured tool filters and applies
// empty-mode invariants. Returns the (possibly-mutated) request fields to set.
func (c *Client) resolveToolFilterOptions(availableTools, excludedTools []string) (
	[]string, []string, error,
) {
	if err := validateToolFilterList("availableTools", availableTools); err != nil {
		return nil, nil, err
	}
	if err := validateToolFilterList("excludedTools", excludedTools); err != nil {
		return nil, nil, err
	}
	if c.options.Mode == ModeEmpty && availableTools == nil {
		return nil, nil, errors.New(
			"Client is in Mode=ModeEmpty but the session config did not specify AvailableTools. " +
				"Empty mode requires every session to explicitly opt into the tools it wants — " +
				"e.g. NewToolSet().AddBuiltIn(BuiltInToolsIsolated...).ToSlice()")
	}
	return availableTools, excludedTools, nil
}

// systemMessageForMode applies empty-mode environment_context stripping to
// the caller-supplied system message config. App values win (we only inject
// when the app hasn't already specified an environment_context override).
func (c *Client) systemMessageForMode(supplied *SystemMessageConfig) *SystemMessageConfig {
	if c.options.Mode != ModeEmpty {
		return supplied
	}
	removeAction := SectionOverride{Action: SectionActionRemove}
	if supplied == nil {
		return &SystemMessageConfig{
			Mode:     "customize",
			Sections: map[string]SectionOverride{"environment_context": removeAction},
		}
	}
	switch supplied.Mode {
	case "replace":
		return supplied
	case "customize":
		if _, ok := supplied.Sections["environment_context"]; ok {
			return supplied
		}
		out := *supplied
		out.Sections = make(map[string]SectionOverride, len(supplied.Sections)+1)
		for k, v := range supplied.Sections {
			out.Sections[k] = v
		}
		out.Sections["environment_context"] = removeAction
		return &out
	case "append", "":
		// Promote append/unspecified to customize so we can also strip
		// environment_context. The runtime appends Content to additional
		// instructions in both modes, so caller text is preserved verbatim.
		return &SystemMessageConfig{
			Mode:     "customize",
			Content:  supplied.Content,
			Sections: map[string]SectionOverride{"environment_context": removeAction},
		}
	default:
		return supplied
	}
}

// applyConfigDefaultsForMode fills in empty-mode defaults on the session
// config in place. App-supplied values win.
func (c *Client) applyConfigDefaultsForMode(config *sessionSetup) {
	if c.options.Mode != ModeEmpty {
		return
	}
	if config.Experiments.EnableExperimentalMode == nil {
		config.Experiments.EnableExperimentalMode = Bool(false)
	}
	if config.GitHub.TelemetryEnabled == nil {
		config.GitHub.TelemetryEnabled = Bool(false)
	}
	if config.State.SkipEmbeddingRetrieval == nil {
		config.State.SkipEmbeddingRetrieval = Bool(true)
	}
	if config.State.EmbeddingCacheStorage == nil {
		config.State.EmbeddingCacheStorage = String("in-memory")
	}
	if config.Instructions.OnDemandDiscovery == nil {
		config.Instructions.OnDemandDiscovery = Bool(false)
	}
	if config.Hooks.EnableRepositoryHooks == nil {
		config.Hooks.EnableRepositoryHooks = Bool(false)
	}
	if config.Git.EnableHostGitOperations == nil {
		config.Git.EnableHostGitOperations = Bool(false)
	}
	if config.State.EnableCrossSessionStore == nil {
		config.State.EnableCrossSessionStore = Bool(false)
	}
	if config.Skills.Enabled == nil {
		config.Skills.Enabled = Bool(false)
	}
	if config.State.Memory == nil {
		config.State.Memory = &MemoryConfiguration{Enabled: false}
	}
	if config.MCP.OAuthTokenStorage == "" {
		config.MCP.OAuthTokenStorage = "in-memory"
	}
	if config.Agents.LocalDiscoveryOnly == nil {
		config.Agents.LocalDiscoveryOnly = Bool(true)
	}
}

// updateSessionOptionsForMode applies the per-mode safe-defaults patch via
// session.options.update after create/resume succeeds. In empty mode the
// four overridable feature flags default to safe values; caller values win.
// plugins.installed=[] is unconditional in empty mode. skills.includedBuiltinSkills
// defaults to [] but callers can explicitly allow selected runtime-bundled skills.
func (c *Client) updateSessionOptionsForMode(ctx context.Context, session *Session, config *sessionSetup, deleteOnFailure bool) (*rpc.SessionUpdateOptionsParams, error) {
	skipInstructions := config.Instructions.SkipCustomInstructions
	localOnly := config.Agents.LocalDiscoveryOnly
	coauthor := config.Git.CoauthorEnabled
	manageSchedule := config.Tools.ManageScheduleEnabled
	includedSkills := config.Skills.IncludedBuiltinSkills
	patch := &rpc.SessionUpdateOptionsParams{}
	hasAny := false
	if c.options.Mode == ModeEmpty {
		if skipInstructions == nil {
			skipInstructions = Bool(true)
		}
		if localOnly == nil {
			localOnly = Bool(true)
		}
		if coauthor == nil {
			coauthor = Bool(false)
		}
		if manageSchedule == nil {
			manageSchedule = Bool(false)
		}
		patch.Plugins = &rpc.SessionUpdatePluginOptions{Installed: []rpc.SessionInstalledPlugin{}}
		if includedSkills == nil {
			includedSkills = []string{}
		}
		hasAny = true
	}
	if skipInstructions != nil {
		patch.Instructions = &rpc.SessionUpdateInstructionOptions{SkipCustomInstructions: skipInstructions}
		hasAny = true
	}
	if localOnly != nil {
		patch.Agents = &rpc.SessionUpdateAgentOptions{LocalDiscoveryOnly: localOnly}
		hasAny = true
	}
	if coauthor != nil {
		patch.Git = &rpc.SessionUpdateGitOptions{CoauthorEnabled: coauthor}
		hasAny = true
	}
	if manageSchedule != nil {
		patch.Tools = &rpc.SessionUpdateToolOptions{ManageScheduleEnabled: manageSchedule}
		hasAny = true
	}
	if includedSkills != nil {
		patch.Skills = &rpc.SessionUpdateSkillOptions{IncludedBuiltinSkills: includedSkills}
		hasAny = true
	}
	if !hasAny {
		return nil, nil
	}
	if _, err := session.RPC.Options.Update(ctx, patch); err != nil {
		if deleteOnFailure {
			return nil, c.cleanupFailedSession(ctx, session,
				fmt.Errorf("failed to apply mode-specific session options: %w", err), true, true)
		}
		// The runtime session exists but the post-create options patch
		// failed — best-effort disconnect so we don't leak it (in empty
		// mode it would otherwise keep running with permissive defaults).
		_ = session.Disconnect()
		c.sessionsMux.Lock()
		delete(c.sessions, session.SessionID)
		c.sessionsMux.Unlock()
		return nil, fmt.Errorf("failed to apply mode-specific session options: %w", err)
	}
	return patch, nil
}
