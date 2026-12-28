"""Offline tests: session-state transitions from sanitized fixtures.

Kind: OFFLINE. Drives the state machine with fixture transcripts only.
"""

import unittest

import _bootstrap as B  # noqa: F401
from hlre import session


class TranscriptTests(unittest.TestCase):
    def test_happy_path(self):
        m = session.run_transcript(open(B.fixture("sessions",
                                                  "happy_path.jsonl"),
                                        encoding="utf-8").read())
        self.assertEqual(m.state, "QUEUED")
        self.assertFalse(m.is_terminal)
        states = [t[2] for t in m.history]
        self.assertIn("MATCH_ACTIVE", states)
        self.assertIn("MATCH_ENDED", states)
        # ordering: AUTHORIZED strictly before QUEUED strictly before MATCH
        self.assertLess(states.index("AUTHORIZED"), states.index("QUEUED"))
        self.assertLess(states.index("QUEUED"), states.index("MATCH_ACTIVE"))

    def test_banned_at_auth_is_terminal_and_sticky(self):
        m = session.run_transcript(open(B.fixture("sessions",
                                                  "banned_at_auth.jsonl"),
                                        encoding="utf-8").read())
        self.assertTrue(m.is_terminal)
        self.assertEqual(m.verdict, "banned")
        for event in ("connect", "queue_enter", "match_found"):
            with self.assertRaises(session.SessionTransitionError):
                m.fire(event)

    def test_reconnect_after_match(self):
        m = session.run_transcript(open(B.fixture("sessions",
                                                  "reconnect_after_match.jsonl"),
                                        encoding="utf-8").read())
        self.assertEqual(m.state, "OFFLINE")
        self.assertFalse(m.is_terminal)
        # two match cycles occurred
        matches = [h for h in m.history if h[0] == "match_found"]
        self.assertEqual(len(matches), 2)

    def test_json_list_form(self):
        m = session.run_transcript(
            '[{"event": "connect"}, {"event": "link_up"},'
            ' {"event": "auth_granted"}]')
        self.assertEqual(m.state, "AUTHORIZED")

    def test_plain_name_list_form(self):
        m = session.run_transcript(["connect", "link_up", "auth_granted",
                                    "logout"])
        self.assertEqual(m.state, "OFFLINE")


class LegalityTests(unittest.TestCase):
    def test_illegal_transition_raises(self):
        m = session.SessionMachine()
        with self.assertRaises(session.SessionTransitionError):
            m.fire("match_found")  # OFFLINE cannot enter a match directly

    def test_auth_denied_requires_verdict(self):
        m = session.SessionMachine(state="HANDSHAKE")
        with self.assertRaises(session.SessionTransitionError):
            m.fire("auth_denied")  # missing verdict
        m.fire("auth_denied", verdict="denied")
        self.assertTrue(m.is_terminal)
        self.assertEqual(m.verdict, "denied")

    def test_all_transition_targets_are_valid_states(self):
        for (state, event), target in session.TRANSITIONS.items():
            self.assertIn(state, session.STATES)
            self.assertIn(target, session.STATES)

    def test_reachable_states_cover_all_documented(self):
        # every non-OFFLINE state must be reachable from OFFLINE
        seen = {"OFFLINE"}
        changed = True
        while changed:
            changed = False
            for (s, _e), t in session.TRANSITIONS.items():
                if s in seen and t not in seen:
                    seen.add(t)
                    changed = True
        self.assertEqual(seen, set(session.STATES))


if __name__ == "__main__":
    unittest.main(verbosity=2)
