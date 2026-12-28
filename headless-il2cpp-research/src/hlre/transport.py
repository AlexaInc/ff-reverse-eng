"""Asyncio TCP frame transport — LOCAL TEST SERVERS ONLY.

This module is deliberately host-agnostic: callers must pass an explicit
``host``/``port``; there are no default endpoints, no discovery, and no code
path that could reach a game server. The research report's rules require
that anything built here only ever talks to local fixtures.

Features under test (tests/test_transport.py):
  * length-prefixed framing over a stream socket (partial reads handled)
  * send ordering == wire ordering
  * integrity: payload bytes survive the round trip unchanged
  * reconnect with backoff + sequence tracking (no silent infinite loop)
"""

from __future__ import annotations

import asyncio
import struct
from typing import Optional

from .framing import Frame, FrameDecoder, CodecError

DEFAULT_RECONNECT_ATTEMPTS = 3
DEFAULT_RECONNECT_BACKOFF = 0.05  # seconds; tiny — local tests only


class TransportError(RuntimeError):
    pass


class FrameTransport:
    """Client-side frame transport over asyncio streams."""

    def __init__(self, host: str, port: int, *,
                 reconnect_attempts: int = DEFAULT_RECONNECT_ATTEMPTS,
                 reconnect_backoff: float = DEFAULT_RECONNECT_BACKOFF):
        if not host:
            raise TransportError("host required (no default endpoint)")
        self.host = host
        self.port = port
        self.reconnect_attempts = reconnect_attempts
        self.reconnect_backoff = reconnect_backoff
        self._reader: Optional[asyncio.StreamReader] = None
        self._writer: Optional[asyncio.StreamWriter] = None
        self._decoder = FrameDecoder()
        self._ready = []          # frames decoded but not yet consumed
        self._tx_seq = 0
        self._rx_seq = 0
        self.connects = 0         # successful connect() calls (all hosts)

    @property
    def reconnects(self) -> int:
        """Successful connects beyond the first (i.e. reconnect count)."""
        return max(0, self.connects - 1)

    @property
    def connected(self) -> bool:
        return self._writer is not None and not self._writer.is_closing()

    @property
    def tx_seq(self) -> int:
        return self._tx_seq

    @property
    def rx_seq(self) -> int:
        return self._rx_seq

    async def connect(self) -> None:
        self._reader, self._writer = await asyncio.open_connection(
            self.host, self.port)
        self._decoder = FrameDecoder()
        self._ready = []
        self.connects += 1

    async def close(self) -> None:
        if self._writer is not None:
            try:
                self._writer.close()
                await self._writer.wait_closed()
            except (ConnectionError, OSError):
                pass
            self._writer = None
            self._reader = None

    async def send(self, frame: Frame) -> None:
        if not self.connected:
            raise TransportError("send on closed transport")
        self._writer.write(frame.encode())
        await self._writer.drain()
        self._tx_seq += 1

    async def recv(self, timeout: float = 5.0) -> Frame:
        """Receive the next complete frame (handles partial TCP segments).

        Frames decoded from a single read are queued; subsequent recv()
        calls drain the queue before touching the socket, preserving
        wire order with no loss and no duplication.
        """
        if self._reader is None:
            raise TransportError("recv on closed transport")
        while True:
            if self._ready:
                self._rx_seq += 1
                return self._ready.pop(0)
            try:
                data = await asyncio.wait_for(
                    self._reader.read(65536), timeout=timeout)
            except asyncio.TimeoutError as e:
                raise TransportError("recv timeout") from e
            if not data:
                raise TransportError("connection closed by peer")
            self._ready.extend(self._decoder.feed(data))

    async def recv_drain(self) -> list:
        """Return (and clear) any frames already decoded and queued."""
        out, self._ready = self._ready, []
        return out

    async def send_recv(self, frame: Frame, timeout: float = 5.0) -> Frame:
        await self.send(frame)
        return await self.recv(timeout=timeout)

    async def ensure_connected(self) -> None:
        """Connect if needed; retry with bounded backoff (local tests)."""
        if self.connected:
            return
        last_err: Exception | None = None
        for attempt in range(self.reconnect_attempts):
            try:
                await self.connect()
                return
            except (ConnectionError, OSError) as e:
                last_err = e
                await asyncio.sleep(self.reconnect_backoff * (attempt + 1))
        raise TransportError(
            f"reconnect failed after {self.reconnect_attempts} attempts: "
            f"{last_err}")


async def start_echo_server() -> tuple:
    """Start a local asyncio echo server for frame round-trip tests.

    Returns (port, server, stop) — binds127.0.0.1 on an ephemeral port.
    """
    async def handle(reader: asyncio.StreamReader,
                     writer: asyncio.StreamWriter):
        decoder = FrameDecoder()
        try:
            while True:
                data = await reader.read(65536)
                if not data:
                    break
                for frame in decoder.feed(data):
                    writer.write(frame.encode())
                await writer.drain()
        except (ConnectionError, OSError, CodecError):
            pass
        finally:
            try:
                writer.close()
                await writer.wait_closed()
            except (ConnectionError, OSError):
                pass

    server = await asyncio.start_server(handle, "127.0.0.1", 0)
    port = server.sockets[0].getsockname()[1]

    async def stop():
        server.close()
        await server.wait_closed()

    return port, server, stop


async def start_drip_server(chunk_size: int = 1, *,
                            drop_after: Optional[int] = None) -> tuple:
    """Local server that writes reply bytes in tiny chunks (partial-read
    stress) and optionally drops the connection after N frames **on that
    connection** (per-connection counter — later connections start fresh)."""

    async def handle(reader: asyncio.StreamReader,
                     writer: asyncio.StreamWriter):
        decoder = FrameDecoder()
        count = 0
        try:
            while True:
                data = await reader.read(65536)
                if not data:
                    break
                for frame in decoder.feed(data):
                    count += 1
                    encoded = frame.encode()
                    for i in range(0, len(encoded), chunk_size):
                        writer.write(encoded[i:i + chunk_size])
                        await writer.drain()
                        await asyncio.sleep(0)
                    if (drop_after is not None and count >= drop_after):
                        writer.close()
                        await writer.wait_closed()
                        return
        except (ConnectionError, OSError, CodecError):
            pass
        finally:
            try:
                writer.close()
                await writer.wait_closed()
            except (ConnectionError, OSError):
                pass

    server = await asyncio.start_server(handle, "127.0.0.1", 0)
    port = server.sockets[0].getsockname()[1]

    async def stop():
        server.close()
        await server.wait_closed()

    return port, server, stop
