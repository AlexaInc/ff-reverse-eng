"""Shared test bootstrap: puts src/ on sys.path and exposes fixture paths."""

import os
import sys

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SRC = os.path.join(ROOT, "src")
FIXTURES = os.path.join(ROOT, "fixtures")

if SRC not in sys.path:
    sys.path.insert(0, SRC)


def fixture(*parts: str) -> str:
    return os.path.join(FIXTURES, *parts)
