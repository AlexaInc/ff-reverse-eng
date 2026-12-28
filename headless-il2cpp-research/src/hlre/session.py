"""Session lifecycle state machine (offline; fixture-driven).

Models the *documented* session stages observed during earlier authorized
sessions as transitions only — no payloads, no credentials, no server
interaction. The machine exists so that ordering assumptions and error
handling can be tested against sanitized transcripts (fixtures/sessions).

States and legal transitions:

    OFFLINE        -> CONNECTING                 (connect)
    CONNECTING     -> HANDSHAKE | OFFLINE        (link_up | connect_fail)
    HANDSHAKE      -> AUTHORIZED | TERMINATED    (auth_granted | auth_denied)
    AUTHORIZED     -> QUEUED | OFFLINE           (queue_enter | logout)
    QUEUED         -> MATCH_ACTIVE | AUTHORIZED  (match_found | queue_leave)
    MATCH_ACTIVE   -> MATCH_ENDED | AUTHORIZED   (match_end | reconnect)
    MATCH_ENDED    -> AUTHORIZED | OFFLINE       (queue_enter | logout)
    TERMINATED     -> (terminal: banned/protocol_fatal)
    OFFLINE        -> (terminal-safe: machine may be re-connect()ed)

``auth_denied`` with verdict ``banned`` maps to TERMINATED and is sticky —
mirrors the documented server-side ban verdict behavior without reproducing
any protection mechanism.
"""

from __future__ import annotations

import json
from dataclasses import dataclass, field

STATES = (
    "OFFLINE", "CONNECTING", "HANDSHAKE", "AUTHORIZED",
    "QUEUED", "MATCH_ACTIVE", "MATCH_ENDED", "TERMINATED",
)

TRANSITIONS = {
    ("OFFLINE", "connect"): "CONNECTING",
    ("CONNECTING", "link_up"): "HANDSHAKE",
    ("CONNECTING", "connect_fail"): "OFFLINE",
    ("HANDSHAKE", "auth_granted"): "AUTHORIZED",
    ("HANDSHAKE", "auth_denied"): "TERMINATED",
    ("AUTHORIZED", "queue_enter"): "QUEUED",
    ("AUTHORIZED", "logout"): "OFFLINE",
    ("QUEUED", "match_found"): "MATCH_ACTIVE",
    ("QUEUED", "queue_leave"): "AUTHORIZED",
    ("MATCH_ACTIVE", "match_end"): "MATCH_ENDED",
    ("MATCH_ACTIVE", "reconnect"): "AUTHORIZED",
    ("MATCH_ENDED", "queue_enter"): "QUEUED",
    ("MATCH_ENDED", "logout"): "OFFLINE",
}

TERMINAL_STATE = "TERMINATED"


class SessionTransitionError(RuntimeError):
    """Raised for illegal transitions or events on a terminal state."""


@dataclass
class SessionMachine:
    state: str = "OFFLINE"
    history: list = field(default_factory=list)  # (event, from, to)
    verdict: str | None = None                   # e.g. 'banned' once terminated

    def _target(self, event: str) -> str:
        key = (self.state, event)
        if key not in TRANSITIONS:
            if self.state == TERMINAL_STATE:
                raise SessionTransitionError(
                    f"event {event!r} on terminal state")
            raise SessionTransitionError(
                f"illegal transition: {self.state!r} --{event!r}--> ?")
        return TRANSITIONS[key]

    def fire(self, event: str, *, verdict: str | None = None) -> str:
        if self.state == TERMINAL_STATE:
            raise SessionTransitionError(
                f"event {event!r} on terminal state")
        target = self._target(event)
        if event == "auth_denied":
            if verdict not in ("banned", "denied", "protocol_fatal"):
                raise SessionTransitionError(
                    f"auth_denied requires a known verdict, got {verdict!r}")
            self.verdict = verdict
        self.history.append((event, self.state, target))
        self.state = target
        return self.state

    @property
    def is_terminal(self) -> bool:
        return self.state == TERMINAL_STATE

    @property
    def in_match(self) -> bool:
        return self.state == "MATCH_ACTIVE"


def run_transcript(events) -> SessionMachine:
    """Drive a machine from a sanitized transcript.

    Transcript formats accepted:
      * list of event names (str), or
      * list of {"event": name, "verdict": optional} dicts, or
      * a JSON/JSONL string of either.
    """
    if isinstance(events, str):
        text = events.strip()
        if text.startswith("["):
            events = json.loads(text)
        else:
            events = [json.loads(line) for line in text.splitlines()
                      if line.strip()]
    m = SessionMachine()
    for item in events:
        if isinstance(item, str):
            m.fire(item)
        elif isinstance(item, dict) and "event" in item:
            m.fire(item["event"], verdict=item.get("verdict"))
        else:
            raise SessionTransitionError(f"bad transcript item: {item!r}")
    return m
