# --------------------------------------------------------------------------------------------
#  Copyright (c) Microsoft Corporation. All rights reserved.
# --------------------------------------------------------------------------------------------

"""Unit tests for the session filesystem provider adapter."""

import datetime as dt
from types import SimpleNamespace
from unittest.mock import AsyncMock, Mock

import pytest

from copilot import SessionFsWriteFailure
from copilot.rpc import SessionFSSqliteExistsRequest, SessionFSStatRequest
from copilot.session_fs_provider import (
    SessionFsFileInfo,
    SessionFsProvider,
    SessionFsSqliteProvider,
    create_session_fs_adapter,
)


class _NoOffset(dt.tzinfo):
    def utcoffset(self, value: dt.datetime | None) -> None:
        return None

    def dst(self, value: dt.datetime | None) -> None:
        return None

    def tzname(self, value: dt.datetime | None) -> None:
        return None


@pytest.mark.parametrize("kind", ["aware", "naive", "no-offset"])
async def test_stat_serializes_provider_timestamps(kind: str):
    modified = dt.datetime(2025, 6, 12, 14, 30, 0, 123456, tzinfo=dt.UTC)
    created = dt.datetime(2024, 3, 10, 9, 15, tzinfo=dt.timezone(dt.timedelta(hours=5, minutes=30)))
    expected_modified, expected_created = modified, created
    if kind == "naive":
        expected_modified = modified.astimezone()
        modified = expected_modified.replace(tzinfo=None)
    elif kind == "no-offset":
        expected_created = created.astimezone()
        created = expected_created.replace(tzinfo=_NoOffset())

    provider = Mock(spec=SessionFsProvider)
    provider.stat = AsyncMock(return_value=SessionFsFileInfo(True, False, 7, modified, created))
    adapter = create_session_fs_adapter(provider)

    result = await adapter.stat(SessionFSStatRequest(session_id="test-session", path="/file"))

    assert result.error is None
    wire = result.to_dict()
    assert wire["mtime"] == expected_modified.isoformat()
    assert wire["birthtime"] == expected_created.isoformat()


@pytest.mark.parametrize("conversion_error", [OSError, OverflowError, ValueError])
async def test_stat_keeps_unconvertible_birthtime_and_valid_size(conversion_error: type[Exception]):
    class UnconvertibleDatetime(dt.datetime):
        def astimezone(self, tz: dt.tzinfo | None = None) -> dt.datetime:
            raise conversion_error("local time is out of range")

    modified = dt.datetime(2025, 6, 12, 14, 30, tzinfo=dt.UTC)
    created = UnconvertibleDatetime(1, 1, 1)
    provider = Mock(spec=SessionFsProvider)
    provider.stat = AsyncMock(return_value=SessionFsFileInfo(True, False, 7, modified, created))
    adapter = create_session_fs_adapter(provider)

    result = await adapter.stat(SessionFSStatRequest(session_id="test-session", path="/file"))

    assert result.error is None
    wire = result.to_dict()
    assert wire["isFile"] is True
    assert wire["size"] == 7
    assert wire["mtime"] == modified.isoformat()
    assert wire["birthtime"] == created.isoformat()


async def test_sqlite_exists_distinguishes_failure_from_absence():
    request = SessionFSSqliteExistsRequest(session_id="test-session")
    provider = Mock(spec=SessionFsSqliteProvider)
    provider.sqlite_exists = AsyncMock(side_effect=OSError("database unavailable"))
    adapter = create_session_fs_adapter(provider)

    with pytest.raises(OSError, match="database unavailable"):
        await adapter.sqlite_exists(request)

    provider.sqlite_exists = AsyncMock(return_value=False)
    assert not (await adapter.sqlite_exists(request)).exists


@pytest.mark.parametrize(
    ("failure", "changed"),
    [(RuntimeError("rejected"), None), (SessionFsWriteFailure("disk full"), True)],
)
async def test_failed_write_reports_only_known_changes(failure: Exception, changed: bool | None):
    provider = Mock(spec=SessionFsProvider)
    provider.write_file = AsyncMock(side_effect=failure)
    adapter = create_session_fs_adapter(provider)

    error = await adapter.write_file(SimpleNamespace(path="/file", content="data", mode=None))

    assert error is not None
    assert error.message == str(failure)
    assert error.write_changed is changed
    assert error.to_dict().get("writeChanged") is changed


async def test_write_marker_does_not_leak_into_other_methods():
    provider = Mock(spec=SessionFsProvider)
    provider.read_file = AsyncMock(side_effect=SessionFsWriteFailure("read failed"))
    adapter = create_session_fs_adapter(provider)

    result = await adapter.read_file(SimpleNamespace(path="/file"))

    assert result.error is not None
    assert result.error.write_changed is None
