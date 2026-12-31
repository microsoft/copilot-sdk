"""E2E Multi-Client Broadcast Tests

Tests that verify the protocol v3 broadcast model works correctly when
multiple clients are connected to the same CLI server session.
"""

import asyncio
import os

import pytest
import pytest_asyncio
from pydantic import BaseModel, Field

from copilot import CopilotClient, define_tool
from copilot.rpc import (
    PermissionDecisionApproveOnce,
    PermissionDecisionReject,
)
from copilot.session import PermissionHandler, PermissionNoResult
from copilot.tools import ToolInvocation

from .testharness import wait_for_event
from .testharness.multi_client import MultiClientServer, external_client

pytestmark = pytest.mark.asyncio(loop_scope="module")


class MultiClientContext(MultiClientServer):
    """Extended test context that manages two clients connected to the same CLI server."""

    async def setup(self):
        actual_port = await self.start_owner("multi")
        assert actual_port is not None, "Client 1 should have an actual port after connecting"
        self._client2 = external_client(actual_port)

    async def teardown(self, test_failed: bool = False):
        if self._client2:
            try:
                await self._client2.stop()
            except Exception:
                pass
            self._client2 = None

        if self._client1:
            try:
                await self._client1.stop()
            except Exception:
                pass
            self._client1 = None

        await self.stop_proxy_and_clean_dirs(test_failed)

    @property
    def client1(self) -> CopilotClient:
        if not self._client1:
            raise RuntimeError("Context not set up")
        return self._client1

    @property
    def client2(self) -> CopilotClient:
        if not self._client2:
            raise RuntimeError("Context not set up")
        return self._client2


@pytest_asyncio.fixture(scope="module", loop_scope="module")
async def mctx(request):
    """Multi-client test context fixture."""
    context = MultiClientContext()
    await context.setup()
    yield context
    any_failed = request.session.stash.get("any_test_failed", False)
    await context.teardown(test_failed=any_failed)


@pytest_asyncio.fixture(autouse=True, loop_scope="module")
async def configure_multi_test(request, mctx):
    """Automatically configure the proxy for each test."""
    module_name = request.module.__name__.split(".")[-1]
    test_file = module_name[5:] if module_name.startswith("test_") else module_name
    if test_file.endswith("_e2e"):
        test_file = test_file[:-4]  # Snapshot-folder compatibility with pre-rename layout
    test_name = request.node.name
    if test_name.startswith("test_"):
        test_name = test_name[5:]
    await mctx.configure_for_test(test_file, test_name)
    yield


class TestMultiClientBroadcast:
    async def test_both_clients_see_tool_request_and_completion_events(
        self, mctx: MultiClientContext
    ):
        """Both clients see tool request and completion events."""

        class SeedParams(BaseModel):
            seed: str = Field(description="A seed value")

        @define_tool("magic_number", description="Returns a magic number")
        def magic_number(params: SeedParams, invocation: ToolInvocation) -> str:
            return f"MAGIC_{params.seed}_42"

        # Client 1 creates a session with a custom tool
        session1 = await mctx.client1.create_session(
            permissions={"on_request": PermissionHandler.approve_all},
            tools={"definitions": [magic_number]},
        )

        # Client 2 resumes with NO tools â€” should not overwrite client 1's tools
        session2 = await mctx.client2.resume_session(
            session1.session_id, permissions={"on_request": PermissionHandler.approve_all}
        )
        waiters = []
        try:
            client1_requested = wait_for_event(
                session1, lambda event: event.type.value == "external_tool.requested"
            )
            client2_requested = wait_for_event(
                session2, lambda event: event.type.value == "external_tool.requested"
            )
            client1_completed = wait_for_event(
                session1, lambda event: event.type.value == "external_tool.completed"
            )
            client2_completed = wait_for_event(
                session2, lambda event: event.type.value == "external_tool.completed"
            )
            waiters = [client1_requested, client2_requested, client1_completed, client2_completed]

            # Send a prompt that triggers the custom tool
            # Use a longer timeout: first multi-client TCP test on Windows CI needs extra time
            response = await session1.send_and_wait(
                "Use the magic_number tool with seed 'hello' and tell me the result",
                timeout=float("inf"),
            )
            assert response is not None
            assert "MAGIC_hello_42" in (response.data.content or "")

            # Both clients should have seen the external_tool.requested and completed events
            await asyncio.gather(*waiters)
        finally:
            for waiter in waiters:
                if not waiter.done():
                    waiter.cancel()
            await asyncio.gather(*waiters, return_exceptions=True)
            await session2.disconnect()

    async def test_one_client_approves_permission_and_both_see_the_result(
        self, mctx: MultiClientContext
    ):
        """One client approves a permission request and both see the result."""
        permission_requests = []

        # Client 1 creates a session and manually approves permission requests
        session1 = await mctx.client1.create_session(
            permissions={
                "on_request": lambda request, invocation: (
                    permission_requests.append(request) or PermissionDecisionApproveOnce()
                )
            }
        )

        # Client 2 observes the permission request but leaves the decision to client 1.
        session2 = await mctx.client2.resume_session(
            session1.session_id,
            permissions={"on_request": lambda request, invocation: PermissionNoResult()},
        )
        waiters = []
        try:
            client1_requested = wait_for_event(
                session1, lambda event: event.type.value == "permission.requested"
            )
            client2_requested = wait_for_event(
                session2, lambda event: event.type.value == "permission.requested"
            )
            client1_completed = wait_for_event(
                session1, lambda event: event.type.value == "permission.completed"
            )
            client2_completed = wait_for_event(
                session2, lambda event: event.type.value == "permission.completed"
            )
            waiters = [client1_requested, client2_requested, client1_completed, client2_completed]

            # Send a prompt that triggers a write operation (requires permission)
            response = await session1.send_and_wait(
                "Create a file called hello.txt containing the text 'hello world'",
                timeout=float("inf"),
            )
            assert response is not None
            assert response.data.content

            # Client 1 should have handled permission requests
            assert len(permission_requests) > 0

            # Both clients should have seen permission.requested events
            await asyncio.gather(client1_requested, client2_requested)

            # Both clients should have seen permission.completed events with approved result
            completed_events = await asyncio.gather(client1_completed, client2_completed)
            for event in completed_events:
                assert event.data.result.kind == "approved"
        finally:
            for waiter in waiters:
                if not waiter.done():
                    waiter.cancel()
            await asyncio.gather(*waiters, return_exceptions=True)
            await session2.disconnect()

    async def test_one_client_rejects_permission_and_both_see_the_result(
        self, mctx: MultiClientContext
    ):
        """One client rejects a permission request and both see the result."""
        # Client 1 creates a session and denies all permission requests
        session1 = await mctx.client1.create_session(
            permissions={"on_request": lambda request, invocation: PermissionDecisionReject()}
        )

        # Client 2 observes the permission request but leaves the decision to client 1.
        session2 = await mctx.client2.resume_session(
            session1.session_id,
            permissions={"on_request": lambda request, invocation: PermissionNoResult()},
        )
        waiters = []
        try:
            client1_requested = wait_for_event(
                session1, lambda event: event.type.value == "permission.requested"
            )
            client2_requested = wait_for_event(
                session2, lambda event: event.type.value == "permission.requested"
            )
            client1_completed = wait_for_event(
                session1, lambda event: event.type.value == "permission.completed"
            )
            client2_completed = wait_for_event(
                session2, lambda event: event.type.value == "permission.completed"
            )
            session1_idle = wait_for_event(
                session1, lambda event: event.type.value == "session.idle"
            )
            waiters = [
                client1_requested,
                client2_requested,
                client1_completed,
                client2_completed,
                session1_idle,
            ]

            # Create a file that the agent will try to edit
            test_file = os.path.join(mctx.work_dir, "protected.txt")
            with open(test_file, "w") as f:
                f.write("protected content")

            await session1.send("Edit protected.txt and replace 'protected' with 'hacked'.")

            # Both clients should have seen permission.requested and permission.completed
            await asyncio.gather(client1_requested, client2_requested)

            # Both clients should see the denial
            completed_events = await asyncio.gather(client1_completed, client2_completed)
            for event in completed_events:
                assert event.data.result.kind == "denied-interactively-by-user"

            assert (await session1_idle).type.value == "session.idle"

            # Verify the file was NOT modified (permission was denied)
            with open(test_file) as f:
                content = f.read()
            assert content == "protected content"
        finally:
            for waiter in waiters:
                if not waiter.done():
                    waiter.cancel()
            await asyncio.gather(*waiters, return_exceptions=True)
            await session2.disconnect()

    @pytest.mark.timeout(90)
    async def test_two_clients_register_different_tools_and_agent_uses_both(
        self, mctx: MultiClientContext
    ):
        """Two clients register different tools and agent uses both."""

        class CountryCodeParams(BaseModel):
            model_config = {"populate_by_name": True}
            country_code: str = Field(alias="countryCode", description="A two-letter country code")

        @define_tool("city_lookup", description="Returns a city name for a given country code")
        def city_lookup(params: CountryCodeParams, invocation: ToolInvocation) -> str:
            return f"CITY_FOR_{params.country_code}"

        @define_tool("currency_lookup", description="Returns a currency for a given country code")
        def currency_lookup(params: CountryCodeParams, invocation: ToolInvocation) -> str:
            return f"CURRENCY_FOR_{params.country_code}"

        # Client 1 creates a session with tool A
        session1 = await mctx.client1.create_session(
            permissions={"on_request": PermissionHandler.approve_all},
            tools={"definitions": [city_lookup]},
        )

        # Client 2 resumes with tool B (different tool, union should have both)
        session2 = await mctx.client2.resume_session(
            session1.session_id,
            permissions={"on_request": PermissionHandler.approve_all},
            tools={"definitions": [currency_lookup]},
        )

        # Send prompts sequentially to avoid nondeterministic tool_call ordering
        response1 = await session1.send_and_wait(
            "Use the city_lookup tool with countryCode 'US' and tell me the result.",
            timeout=float("inf"),
        )
        assert response1 is not None
        assert "CITY_FOR_US" in (response1.data.content or "")

        response2 = await session1.send_and_wait(
            "Now use the currency_lookup tool with countryCode 'US' and tell me the result.",
            timeout=float("inf"),
        )
        assert response2 is not None
        assert "CURRENCY_FOR_US" in (response2.data.content or "")

        await session2.disconnect()
