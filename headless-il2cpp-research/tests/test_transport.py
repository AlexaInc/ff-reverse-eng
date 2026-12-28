"""Local-network tests: TCP transport reliability against LOCAL servers.

Kind: LOCAL-NETWORK. Binds127.0.0.1 ephemeral ports only. No external host
is ever contacted; FrameTransport requires an explicit host and no module
default points anywhere.
"""

import asyncio
import unittest

import _bootstrap as B  # noqa: F401
from hlre import framing, transport


def batch_frames(n: int):
    return [framing.Frame(i & 0xFFFF, bytes([i & 0xFF]) * (i % 37 + 1))
            for i in range(n)]


class TransportTests(unittest.IsolatedAsyncioTestCase):
    async def test_echo_roundtrip_integrity_and_order(self):
        port, server, stop = await transport.start_echo_server()
        try:
            t = transport.FrameTransport("127.0.0.1", port)
            await t.connect()
            frames = batch_frames(200)
            for f in frames:
                await t.send(f)
            got = [await t.recv(timeout=5.0) for _ in frames]
            self.assertEqual(got, frames)
            self.assertEqual(t.tx_seq, 200)
            self.assertEqual(t.rx_seq, 200)
            await t.close()
        finally:
            await stop()

    async def test_drip_feed_partial_segments(self):
        # server replies byte-by-byte → client must reassemble frames
        port, server, stop = await transport.start_drip_server(chunk_size=1)
        try:
            t = transport.FrameTransport("127.0.0.1", port)
            await t.connect()
            for f in batch_frames(5):
                await t.send(f)
                got = await t.recv(timeout=10.0)
                self.assertEqual(got, f)
            await t.close()
        finally:
            await stop()

    async def test_multi_frame_single_read_drains_in_order(self):
        # server replies many frames; client may decode several per read —
        # queue must preserve order with no loss/duplication
        port, server, stop = await transport.start_echo_server()
        try:
            t = transport.FrameTransport("127.0.0.1", port)
            await t.connect()
            frames = batch_frames(50)
            for f in frames:
                await t.send(f)
            got = []
            while len(got) < len(frames):
                got.append(await t.recv(timeout=5.0))
            self.assertEqual(got, frames)
            self.assertEqual(await t.recv_drain(), [])
            await t.close()
        finally:
            await stop()

    async def test_reconnect_after_server_drop(self):
        # Server drops the connection after3 frames. The client must
        # OBSERVE the drop (I/O failure), then reconnect explicitly and
        # continue with correct sequencing — bounded retries, observable
        # connect/reconnect counters.
        port, server, stop = await transport.start_drip_server(
            chunk_size=8, drop_after=3)
        t = transport.FrameTransport("127.0.0.1", port,
                                     reconnect_attempts=5,
                                     reconnect_backoff=0.01)
        try:
            await t.ensure_connected()
            self.assertEqual(t.connects, 1)
            self.assertEqual(t.reconnects, 0)

            observed_drop = False
            for i in range(3):
                await t.send(framing.Frame(1000 + i, b"probe"))
                try:
                    await t.recv(timeout=1.0)
                except (transport.TransportError, ConnectionError, OSError):
                    observed_drop = True
                    break
            if not observed_drop:
                # server closed after replying to frame3 — the next
                # exchange must surface the dead connection
                try:
                    await t.send(framing.Frame(1999, b"post-drop"))
                    await t.recv(timeout=1.0)
                except (transport.TransportError, ConnectionError, OSError):
                    observed_drop = True
            self.assertTrue(observed_drop, "server drop not observed")

            # explicit close, then bounded reconnect, then verify traffic
            await t.close()
            await t.ensure_connected()
            self.assertEqual(t.connects, 2)
            self.assertEqual(t.reconnects, 1)
            for i in range(3):
                f = framing.Frame(2000 + i, b"after-reconnect")
                await t.send(f)
                got = await t.recv(timeout=5.0)
                self.assertEqual(got, f)
            await t.close()
        finally:
            await stop()

    async def test_no_default_endpoint(self):
        with self.assertRaises(transport.TransportError):
            transport.FrameTransport("", 0)

    async def test_send_on_closed_transport_raises(self):
        t = transport.FrameTransport("127.0.0.1", 1)
        with self.assertRaises(transport.TransportError):
            await t.send(framing.Frame(1))

    async def test_reconnect_gives_up_after_attempts(self):
        t = transport.FrameTransport("127.0.0.1", 1,  # nothing listens on :1
                                     reconnect_attempts=2,
                                     reconnect_backoff=0.01)
        with self.assertRaises(transport.TransportError):
            await t.ensure_connected()


if __name__ == "__main__":
    unittest.main(verbosity=2)
