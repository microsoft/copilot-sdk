"""E2E UI Elicitation Tests (multi-client)

Mirrors nodejs/test/e2e/ui_elicitation.test.ts â€” multi-client scenarios.

Tests:
  - capabilities.changed fires when second client joins with elicitation handler
  - capabilities.changed fires when elicitation provider disconnects
"""

import asyncio

import pytest
import pytest_asyncio

from copilot import CopilotClient
from copilot.session import (
    ElicitationContext,
    ElicitationResult,
    PermissionHandler,
)
from copilot.session_events import CapabilitiesChangedData

from .testharness.multi_client import MultiClientServer, external_client

pytestmark = pytest.mark.asyncio(loop_scope="module")


# ---------------------------------------------------------------------------
# Multi-client context (TCP mode) â€” same pattern as test_multi_client.py
# ---------------------------------------------------------------------------


class ElicitationMultiClientContext(MultiClientServer):
    """Test context managing multiple clients on one CLI server."""

    def __init__(self):
        super().__init__()
        self._actual_port: int | None = None

    async def setup(self):
        self._actual_port = await self.start_owner("elicit")
        assert self._actual_port is not None
        self._client2 = external_client(self._actual_port)

    async def teardown(self, test_failed: bool = False):
        for c in (self._client2, self._client1):
            if c:
                try:
                    await c.stop()
                except Exception:
                    pass  # Best-effort cleanup during teardown
        self._client1 = self._client2 = None

        await self.stop_proxy_and_clean_dirs(test_failed)

    def make_external_client(self) -> CopilotClient:
        """Create a new external client connected to the same CLI server."""
        assert self._actual_port is not None
        return external_client(self._actual_port)

    @property
    def client1(self) -> CopilotClient:
        assert self._client1 is not None
        return self._client1

    @property
    def client2(self) -> CopilotClient:
        assert self._client2 is not None
        return self._client2


# ---------------------------------------------------------------------------
# Fixtures
# ---------------------------------------------------------------------------


@pytest_asyncio.fixture(scope="module", loop_scope="module")
async def mctx(request):
    context = ElicitationMultiClientContext()
    await context.setup()
    yield context
    any_failed = request.session.stash.get("any_test_failed", False)
    await context.teardown(test_failed=any_failed)


@pytest_asyncio.fixture(autouse=True, loop_scope="module")
async def configure_elicit_multi_test(request, mctx):
    test_name = request.node.name
    if test_name.startswith("test_"):
        test_name = test_name[5:]
    await mctx.configure_for_test("multi_client", test_name)
    yield


# ---------------------------------------------------------------------------
# Tests
# ---------------------------------------------------------------------------


class TestUiElicitationMultiClient:
    async def test_client_receives_commands_changed_when_another_client_joins_with_commands(
        self, mctx: ElicitationMultiClientContext
    ):
        """Client 1 receives `commands.changed` when client 2 joins with commands."""
        from copilot.session import CommandDefinition
        from copilot.session_events import CommandsChangedData

        session1 = await mctx.client1.create_session(
            permissions={"on_request": PermissionHandler.approve_all}
        )

        commands_changed = asyncio.Event()
        captured: list = []

        def on_event(event):
            match event.data:
                case CommandsChangedData() as data:
                    captured.append(data)
                    commands_changed.set()

        session1.on(on_event)

        async def deploy_handler(_ctx):
            return None

        session2 = await mctx.client2.resume_session(
            session1.session_id,
            permissions={"on_request": PermissionHandler.approve_all},
            interaction={
                "commands": [
                    CommandDefinition(
                        name="deploy",
                        description="Deploy the app",
                        handler=deploy_handler,
                    ),
                ]
            },
        )

        try:
            await commands_changed.wait()
            assert captured
            commands = captured[-1].commands or []
            assert any(c.name == "deploy" and c.description == "Deploy the app" for c in commands)
        finally:
            await session2.disconnect()

    async def test_capabilities_changed_when_elicitation_provider_disconnects(
        self, mctx: ElicitationMultiClientContext
    ):
        """capabilities.changed fires when elicitation provider disconnects."""
        # Client 1 creates session without elicitation
        session1 = await mctx.client1.create_session(
            permissions={"on_request": PermissionHandler.approve_all}
        )
        assert session1.capabilities.get("ui", {}).get("elicitation") in (False, None)

        # Wait for elicitation to become available
        cap_enabled = asyncio.Event()

        def on_enabled(event):
            match event.data:
                case CapabilitiesChangedData() as data:
                    ui = data.ui
                    if ui and ui.elicitation is True:
                        cap_enabled.set()

        unsub_enabled = session1.on(on_enabled)

        # Use a dedicated client so we can stop it independently
        client3 = mctx.make_external_client()

        async def handler(
            context: ElicitationContext,
        ) -> ElicitationResult:
            return {"action": "accept", "content": {}}

        # Client 3 joins WITH elicitation handler
        await client3.resume_session(
            session1.session_id,
            permissions={"on_request": PermissionHandler.approve_all},
            interaction={"on_elicitation_request": handler},
        )

        await cap_enabled.wait()
        unsub_enabled()
        assert session1.capabilities.get("ui", {}).get("elicitation") is True

        # Now listen for the capability being removed
        cap_disabled = asyncio.Event()

        def on_disabled(event):
            match event.data:
                case CapabilitiesChangedData() as data:
                    ui = data.ui
                    if ui and ui.elicitation is False:
                        cap_disabled.set()

        unsub_disabled = session1.on(on_disabled)

        # Force-stop client 3 â€” destroys the socket, triggering server-side cleanup
        await client3.force_stop()

        await cap_disabled.wait()
        unsub_disabled()
        assert session1.capabilities.get("ui", {}).get("elicitation") is False
