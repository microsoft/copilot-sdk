// Copyright (c) Microsoft Corporation. All rights reserved.

package e2e

import (
	"context"
	"crypto/rand"
	"encoding/hex"
	"encoding/json"
	"fmt"
	"testing"
	"time"

	copilot "github.com/microsoft/copilot-sdk/go/v2"
	"github.com/microsoft/copilot-sdk/go/v2/internal/e2e/testharness"
)

func requireNoError(t *testing.T, err error, context ...string) {
	if err == nil {
		return
	}
	t.Helper()
	if len(context) == 0 {
		t.Fatal(err)
	}
	t.Fatalf("%s: %v", context[0], err)
}

// SendAndWait otherwise installs a separate 60-second timeout, even for replayed turns.
func testDeadlineContext(t *testing.T) context.Context {
	t.Helper()
	deadline, ok := t.Deadline()
	if !ok {
		return t.Context()
	}
	ctx, cancel := context.WithDeadline(t.Context(), deadline)
	t.Cleanup(cancel)
	return ctx
}

func requireTurnSuccess(t *testing.T, session *copilot.Session, prompt, failure string) {
	t.Helper()
	_, err := session.SendAndWait(testDeadlineContext(t), copilot.MessageOptions{Prompt: prompt})
	requireNoError(t, err, failure)
}

func requireSingleExchange(t *testing.T, ctx *testharness.TestContext) testharness.ParsedHttpExchange {
	t.Helper()
	exchanges, err := ctx.GetExchanges()
	requireNoError(t, err, "GetExchanges failed")
	if len(exchanges) != 1 {
		t.Fatalf("Expected exactly 1 exchange, got %d", len(exchanges))
	}
	return exchanges[0]
}

func sendForFinalAssistantMessage(t *testing.T, session *copilot.Session, prompt string) *copilot.SessionEvent {
	t.Helper()
	finalMessage := testharness.SubscribeToFinalAssistantMessage(session)
	defer finalMessage.Close()
	_, err := session.Send(t.Context(), copilot.MessageOptions{Prompt: prompt})
	requireNoError(t, err, "Failed to send message")
	answer, err := finalMessage.Wait(t.Context())
	requireNoError(t, err, "Failed to get assistant message")
	return answer
}

func assistantContent(t *testing.T, event *copilot.SessionEvent) string {
	t.Helper()

	if event == nil {
		t.Fatal("Expected assistant message, got nil")
		return ""
	}
	data, ok := event.Data.(*copilot.AssistantMessageData)
	if !ok {
		t.Fatalf("Expected AssistantMessageData, got %T", event.Data)
	}
	return data.Content
}

func waitForMatchingEvent(session *copilot.Session, eventType copilot.SessionEventType, predicate func(copilot.SessionEvent) bool, description string) func() (*copilot.SessionEvent, error) {
	result := make(chan *copilot.SessionEvent, 1)
	errCh := make(chan error, 1)
	unsubscribe := session.On(func(event copilot.SessionEvent) {
		if event.Type() == eventType && predicate(event) {
			select {
			case result <- &event:
			default:
			}
		} else if event.Type() == copilot.SessionEventTypeSessionError {
			msg := "session error"
			if data, ok := event.Data.(*copilot.SessionErrorData); ok {
				msg = data.Message
			}
			select {
			case errCh <- fmt.Errorf("%s while waiting for %s", msg, description):
			default:
			}
		}
	})

	return func() (*copilot.SessionEvent, error) {
		defer unsubscribe()
		select {
		case event := <-result:
			return event, nil
		case err := <-errCh:
			return nil, err
		}
	}
}

func awaitEvent(t *testing.T, await func() (*copilot.SessionEvent, error)) *copilot.SessionEvent {
	t.Helper()
	event, err := await()
	requireNoError(t, err)
	return event
}

func randomHex(t *testing.T) string {
	t.Helper()
	var buf [8]byte
	if _, err := rand.Read(buf[:]); err != nil {
		t.Fatalf("Failed to generate random bytes: %v", err)
	}
	return hex.EncodeToString(buf[:])
}

func rpcPtr[T any](value T) *T {
	return &value
}

func useTCP(options *copilot.ClientOptions, port int, token string) {
	stdio := options.Runtime.(copilot.SpawnedStdioConnection)
	options.Runtime = copilot.SpawnedTCPConnection{
		Path:                      stdio.Path,
		Args:                      stdio.Args,
		Env:                       stdio.Env,
		WorkingDirectory:          stdio.WorkingDirectory,
		BaseDirectory:             stdio.BaseDirectory,
		SessionIdleTimeoutSeconds: stdio.SessionIdleTimeoutSeconds,
		Port:                      port,
		ConnectionToken:           token,
	}
}

// Peers need a known token because they cannot read the owner's generated one.
const sharedTCPToken = "tcp-shared-test-token"

func startTCPServerClient(t *testing.T, ctx *testharness.TestContext, initFailure string) *testharness.Client {
	t.Helper()
	server := ctx.NewClient(func(opts *copilot.ClientOptions) {
		useTCP(opts, 0, sharedTCPToken)
	})
	t.Cleanup(func() { server.ForceStop() })
	// A first connection populates RuntimePort.
	initSession, err := server.CreateSession(t.Context(), &copilot.CreateSessionOptions{
		Permissions: copilot.SessionPermissionOptions{OnRequest: copilot.PermissionHandler.ApproveAll},
	})
	requireNoError(t, err, initFailure)
	initSession.Disconnect()
	return server
}

func startMultiClientRuntime(t *testing.T) (*testharness.TestContext, *testharness.Client, int) {
	t.Helper()
	ctx := testharness.NewTestContext(t)
	server := startTCPServerClient(t, ctx, "Failed to create init session")
	port := server.RuntimePort()
	if port == 0 {
		t.Fatal("Expected non-zero port from TCP mode client")
	}
	return ctx, server, port
}

func sharedTCPConnection(port int) copilot.TCPConnection {
	return copilot.TCPConnection{Host: "127.0.0.1", Port: port, ConnectionToken: sharedTCPToken}
}

func waitForListedSessions(t *testing.T, client interface {
	ListSessions(context.Context, *copilot.SessionListFilter) ([]copilot.SessionMetadata, error)
}, ids ...string) []copilot.SessionMetadata {
	t.Helper()
	return waitForPersistedValue(t, "persisted sessions to appear in list", func(ctx context.Context) ([]copilot.SessionMetadata, error) {
		return client.ListSessions(ctx, nil)
	}, func(sessions []copilot.SessionMetadata) bool {
		for _, id := range ids {
			found := false
			for _, session := range sessions {
				found = found || session.SessionID == id
			}
			if !found {
				return false
			}
		}
		return true
	})
}

func waitForPersistedValue[T any](t *testing.T, description string, load func(context.Context) (T, error), ready func(T) bool) T {
	t.Helper()
	ctx := testDeadlineContext(t)
	ticker := time.NewTicker(100 * time.Millisecond)
	defer ticker.Stop()
	for {
		value, err := load(ctx)
		if err != nil {
			observed, _ := json.Marshal(value)
			t.Fatalf("Failed waiting for %s: %v; last value: %s", description, err, observed)
		}
		if ready(value) {
			return value
		}
		select {
		case <-ctx.Done():
			observed, _ := json.Marshal(value)
			t.Fatalf("Timed out waiting for %s; last value: %s", description, observed)
		case <-ticker.C:
		}
	}
}

func waitForRPCCondition(t *testing.T, description string, condition func() (bool, error)) {
	t.Helper()
	for {
		ok, err := condition()
		if err != nil {
			t.Fatalf("Waiting for %s: %v", description, err)
		}
		if ok {
			return
		}
		time.Sleep(100 * time.Millisecond)
	}
}
