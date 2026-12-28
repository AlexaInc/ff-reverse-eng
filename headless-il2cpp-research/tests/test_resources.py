"""Measurement: CPU and memory of THIS research harness without rendering.

Kind: MEASUREMENT (not a correctness proof). Runs the codec + transport
loop against a local echo server and records process CPU time and RSS.
It measures the Python research harness ONLY — it says nothing about the
original client's headless resource usage, which remains UNKNOWN
(report §6.4): the original binary is never executed by this repository.
"""

import asyncio
import os
import time
import unittest

import _bootstrap as B  # noqa: F401
from hlre import framing, transport

HAS_PROC = os.path.exists("/proc/self/status")


def rss_kb() -> int:
    with open("/proc/self/status", encoding="utf-8") as f:
        for line in f:
            if line.startswith("VmRSS:"):
                return int(line.split()[1])
    return -1


class ResourceMeasurementTests(unittest.IsolatedAsyncioTestCase):
    @unittest.skipUnless(HAS_PROC, "Linux /proc required for RSS measurement")
    async def test_codec_transport_workload_without_rendering(self):
        port, server, stop = await transport.start_echo_server()
        try:
            t = transport.FrameTransport("127.0.0.1", port)
            await t.connect()

            rss_before = rss_kb()
            cpu_before = time.process_time()
            wall_before = time.monotonic()

            iterations = 500
            payload = b"x" * 512
            for i in range(iterations):
                f = framing.Frame(i & 0xFFFF, payload)
                await t.send(f)
                got = await t.recv(timeout=5.0)
                assert got == f
            # also exercise event codec in the loop
            for i in range(100):
                blob = framing.encode_event(
                    {"event_type": "fixture.tick", "n": i})
                assert framing.decode_event(blob)["n"] == i

            cpu_s = time.process_time() - cpu_before
            wall_s = time.monotonic() - wall_before
            rss_after = rss_kb()
            await t.close()
        finally:
            await stop()

        # Soft resource bounds: generous, harness-only.
        self.assertLess(rss_after - rss_before, 100_000,  # <100 MB delta
                        f"RSS delta {rss_after - rss_before} kB")
        self.assertLess(cpu_s, 10.0, f"CPU {cpu_s}s")
        self.assertLess(wall_s, 15.0, f"wall {wall_s}s")
        print(f"\n[measurement] iterations={iterations} cpu={cpu_s:.3f}s "
              f"wall={wall_s:.3f}s rss_delta={rss_after - rss_before} kB "
              f"rss_total={rss_after} kB (harness only; original client "
              f"headless usage = UNKNOWN)")


if __name__ == "__main__":
    unittest.main(verbosity=2)
