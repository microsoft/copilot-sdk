package e2e

import (
	"testing"

	copilot "github.com/microsoft/copilot-sdk/go/v2"
	"github.com/microsoft/copilot-sdk/go/v2/internal/e2e/testharness"
)

func TestErrorResilienceE2E(t *testing.T) {
	t.Parallel()
	ctx, client := testharness.NewTestContextWithClient(t)

	ctx.RunReplay(t, "should throw when sending to disconnected session", func(t *testing.T) {
		session, err := client.CreateSession(t.Context(), &copilot.CreateSessionOptions{Permissions: copilot.SessionPermissionOptions{OnRequest: copilot.PermissionHandler.ApproveAll}})
		requireNoError(t, err, "Failed to create session")
		requireNoError(t, session.Disconnect(), "Disconnect failed")

		timeoutCtx := testDeadlineContext(t)
		if _, err := session.SendAndWait(timeoutCtx, copilot.MessageOptions{Prompt: "Hello"}); err == nil {
			t.Fatal("Expected SendAndWait on disconnected session to fail")
		} else if timeoutCtx.Err() != nil {
			t.Fatalf("SendAndWait failed after the test context ended: %v", err)
		}
	})
}
