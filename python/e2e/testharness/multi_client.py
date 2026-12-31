"""Loopback runtime shared by multiple Python SDK clients."""

import contextlib
import os
import re
import shutil
import tempfile
from pathlib import Path

from copilot import CopilotClient, RuntimeConnection
from copilot.session import PermissionHandler

from .context import DEFAULT_GITHUB_TOKEN, SNAPSHOTS_DIR, get_cli_path_for_tests
from .proxy import CapiProxy

SHARED_TCP_TOKEN = "py-tcp-shared-test-token"


def external_client(port: int) -> CopilotClient:
    return CopilotClient(
        mode="coding-agent",
        runtime=RuntimeConnection.for_tcp("127.0.0.1", port, connection_token=SHARED_TCP_TOKEN),
    )


class MultiClientServer:
    def __init__(self):
        self.cli_path = ""
        self.home_dir = ""
        self.work_dir = ""
        self.proxy_url = ""
        self._proxy: CapiProxy | None = None
        self._client1: CopilotClient | None = None
        self._client2: CopilotClient | None = None

    async def start_owner(self, prefix: str) -> int | None:
        self.cli_path = get_cli_path_for_tests()
        self.home_dir = os.path.realpath(tempfile.mkdtemp(prefix=f"copilot-{prefix}-config-"))
        self.work_dir = os.path.realpath(tempfile.mkdtemp(prefix=f"copilot-{prefix}-work-"))
        self._proxy = CapiProxy()
        self.proxy_url = await self._proxy.start()

        github_token = DEFAULT_GITHUB_TOKEN if os.environ.get("GITHUB_ACTIONS") == "true" else None
        self._client1 = CopilotClient(
            mode="coding-agent",
            runtime=RuntimeConnection.for_spawned_tcp(
                path=self.cli_path,
                connection_token=SHARED_TCP_TOKEN,
                working_directory=self.work_dir,
                env=self.get_env(),
            ),
            github={"token": github_token},
        )
        # The runtime announces its TCP port on the first connection.
        init_session = await self._client1.create_session(
            permissions={"on_request": PermissionHandler.approve_all}
        )
        await init_session.disconnect()
        return self._client1.runtime_port

    def get_env(self) -> dict:
        return {
            **os.environ,
            "COPILOT_API_URL": self.proxy_url,
            "COPILOT_HOME": self.home_dir,
            "XDG_CONFIG_HOME": self.home_dir,
            "XDG_STATE_HOME": self.home_dir,
        }

    async def configure_for_test(self, test_file: str, test_name: str):
        sanitized_name = re.sub(r"[^a-zA-Z0-9]", "_", test_name).lower()
        snapshot_path = SNAPSHOTS_DIR / test_file / f"{sanitized_name}.yaml"
        if self._proxy:
            await self._proxy.configure(str(snapshot_path.resolve()), self.work_dir)

        # Windows may still hold the session store open between tests.
        for directory in (self.home_dir, self.work_dir):
            for item in Path(directory).iterdir():
                if item.is_dir():
                    shutil.rmtree(item, ignore_errors=True)
                else:
                    with contextlib.suppress(OSError):
                        item.unlink(missing_ok=True)

    async def stop_proxy_and_clean_dirs(self, test_failed: bool):
        if self._proxy:
            await self._proxy.stop(skip_writing_cache=test_failed)
            self._proxy = None
        for directory in (self.home_dir, self.work_dir):
            if directory and os.path.exists(directory):
                shutil.rmtree(directory, ignore_errors=True)
