"""Graphics-vs-network identifier classification (name-level static analysis).

WHAT THIS IS: a keyword classification over the metadata *string heap* —
i.e. over identifier NAMES the IL2CPP binary references. It shows which
namespaces/vocabularies exist and that message/network vocabulary is
distinct from rendering vocabulary at the NAME level.

WHAT THIS IS NOT: it is not a call graph, not a dependency solver, and it
cannot prove that gameplay/network code paths are free of renderer or
frame-timing coupling. Those remain UNKNOWN (report §6.3).
"""

from __future__ import annotations

import re
from dataclasses import dataclass

# Ordered categories; first match wins per string (categories are kept
# disjoint by construction for the report table).
CATEGORIES = [
    ("rendering_ui", re.compile(
        r"(^UnityEngine\.(Rendering|UI|ParticleSystems|Terrain|Shader|"
        r"Texture|Mesh|Render|Camera|Light|Animation|Playables|"
        r"SceneManagement|Events))|"
        r"(MeshRenderer|RenderTexture|ParticleSystem|CanvasRenderer|"
        r"Shader|Skybox)")),
    ("engine_core", re.compile(
        r"^(UnityEngine\.)?(Application|GameObject|Time|Transform|"
        r"Behaviour|ScriptableObject|MonoBehaviour)$")),
    ("transport_sockets", re.compile(
        r"(TcpClient|Socket|NetworkStream|UdpClient|WebSocket|"
        r"HttpClient|WebRequest|DnsEndPoint)")),
    # Deliberately excludes bare serialize/Deserialize (Unity-generic
    # ISerializationCallbackReceiver matches would over-count).
    ("protocol_messages", re.compile(
        r"(RUDP_|Protobuf|protobuf|ProtoBuf|Packet|packet|"
        r"MessageId|message_id|PacketHandler|MsgHandler)")),
    ("matchmaking_state", re.compile(
        r"(MatchMaker|Matchmaking|MatchStart|MatchEnd|RoomMatch|"
        r"GameMatch|JoinMatch|LeaveMatch|PlayerJoin|PlayerQuit)")),
    ("telemetry", re.compile(
        r"(NetworkLogEvent|LogEvent|EventLogger|HTTP_EventLog|"
        r"NetworkLog)")),
    ("auth_session", re.compile(
        r"(MajorLogin|LoginData|GuestLogin|AccessToken|RefreshToken|"
        r"oauth|OAuth|SessionId)")),
    ("platform_sdk", re.compile(r"(Garena|GGSDK|ggpl|GarenaSDK)")),
    ("protection_words", re.compile(
        r"(AntiCheat|HackProof|ProtectionBypass|XignCode|nProtect|"
        r"FairFight)")),
    ("namespace_unity", re.compile(r"^UnityEngine(\.|$)")),
    ("namespace_system_net", re.compile(r"^System\.Net(\.|$)")),
]


@dataclass
class ScanReport:
    total: int
    counts: dict          # category -> count
    samples: dict         # category -> up to N example names
    uncategorized: int

    def table_rows(self):
        for name, _ in CATEGORIES:
            yield (name, self.counts.get(name, 0),
                   ", ".join(self.samples.get(name, [])[:5]))
        yield ("(uncategorized)", self.uncategorized, "")


def classify(strings, sample_limit: int = 8) -> ScanReport:
    counts = {}
    samples = {}
    seen = set()
    for s in strings:
        for name, rx in CATEGORIES:
            if rx.search(s):
                counts[name] = counts.get(name, 0) + 1
                bucket = samples.setdefault(name, [])
                if len(bucket) < sample_limit:
                    bucket.append(s)
                seen.add(name)
                break
    categorized = sum(counts.values())
    return ScanReport(
        total=len(strings),
        counts=counts,
        samples=samples,
        uncategorized=len(strings) - categorized,
    )


def scan_file(path: str, limit: int | None = None) -> ScanReport:
    """Parse a metadata file's string heap and classify identifiers."""
    from . import metadata
    header = metadata.parse_header(path)
    strings = metadata.read_string_heap(path, header, limit=limit)
    return classify(strings)
