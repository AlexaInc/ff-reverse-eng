package com.garena.android.vodka.engine;

import I2.d;
import M2.AbstractC0266a;
import M2.AbstractC0278m;
import M2.C0268c;
import M2.C0270e;
import M2.C0274i;
import M2.C0277l;
import M2.I;
import M2.InterfaceC0272g;
import M2.N;
import M2.s;
import M2.t;
import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.SystemClock;
import com.garena.android.vodka.InterfaceC0788d;
import com.garena.android.vodka.diagnostics.VodkaNativeDiagnostics;
import com.garena.android.vodka.engine.WebRTCEngine;
import com.garena.android.vodka.engine.c;
import com.garena.android.vodka.model.ErrorCode;
import com.garena.android.vodka.model.VodkaConnectState;
import com.garena.android.vodka.model.VodkaLogLevel;
import com.garena.android.vodka.model.VodkaNetConfigs;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.CandidatePairChangeEvent;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.IceCandidateErrorEvent;
import org.webrtc.Loggable;
import org.webrtc.Logging;
import org.webrtc.MediaConstraints;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NetEqConfig;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RTCStats;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RTCStatsReport;
import org.webrtc.RtcError;
import org.webrtc.RtpCapabilities;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.SessionDescription;
import org.webrtc.audio.JavaAudioDeviceModule;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class WebRTCEngine {

    /* renamed from: N, reason: collision with root package name */
    private static boolean f11671N = false;

    /* renamed from: O, reason: collision with root package name */
    private static String f11672O = "";

    /* renamed from: P, reason: collision with root package name */
    private static Logging.Severity f11673P = Logging.Severity.LS_WARNING;

    /* renamed from: B, reason: collision with root package name */
    private I2.d f11675B;

    /* renamed from: G, reason: collision with root package name */
    private volatile n f11680G;

    /* renamed from: H, reason: collision with root package name */
    private j f11681H;

    /* renamed from: J, reason: collision with root package name */
    private volatile long f11683J;

    /* renamed from: K, reason: collision with root package name */
    private volatile int f11684K;

    /* renamed from: L, reason: collision with root package name */
    private volatile boolean f11685L;

    /* renamed from: M, reason: collision with root package name */
    private volatile boolean f11686M;

    /* renamed from: a, reason: collision with root package name */
    private PeerConnectionFactory f11687a;

    /* renamed from: b, reason: collision with root package name */
    private volatile PeerConnection f11688b;

    /* renamed from: d, reason: collision with root package name */
    private JavaAudioDeviceModule f11690d;

    /* renamed from: e, reason: collision with root package name */
    private AudioSource f11691e;

    /* renamed from: f, reason: collision with root package name */
    private AudioTrack f11692f;

    /* renamed from: g, reason: collision with root package name */
    private RtpTransceiver f11693g;

    /* renamed from: h, reason: collision with root package name */
    private VodkaNetConfigs f11694h;

    /* renamed from: l, reason: collision with root package name */
    private I f11698l;

    /* renamed from: p, reason: collision with root package name */
    private C0268c f11702p;

    /* renamed from: q, reason: collision with root package name */
    private C0277l f11703q;

    /* renamed from: r, reason: collision with root package name */
    private N f11704r;

    /* renamed from: s, reason: collision with root package name */
    private final Context f11705s;

    /* renamed from: t, reason: collision with root package name */
    private l f11706t;

    /* renamed from: u, reason: collision with root package name */
    private volatile N2.b f11707u;

    /* renamed from: v, reason: collision with root package name */
    private InterfaceC0272g f11708v;

    /* renamed from: x, reason: collision with root package name */
    private s f11710x;

    /* renamed from: y, reason: collision with root package name */
    private com.garena.android.vodka.engine.c f11711y;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicInteger f11689c = new AtomicInteger(0);

    /* renamed from: i, reason: collision with root package name */
    private volatile float f11695i = 1.0f;

    /* renamed from: j, reason: collision with root package name */
    private volatile boolean f11696j = false;

    /* renamed from: k, reason: collision with root package name */
    private final ConcurrentMap f11697k = new ConcurrentHashMap(4);

    /* renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f11699m = new AtomicBoolean(false);

    /* renamed from: n, reason: collision with root package name */
    private volatile boolean f11700n = false;

    /* renamed from: o, reason: collision with root package name */
    private volatile boolean f11701o = false;

    /* renamed from: w, reason: collision with root package name */
    private final ConcurrentMap f11709w = new ConcurrentHashMap();

    /* renamed from: A, reason: collision with root package name */
    private final L2.a f11674A = new L2.a();

    /* renamed from: C, reason: collision with root package name */
    private final Object f11676C = new Object();

    /* renamed from: D, reason: collision with root package name */
    private volatile boolean f11677D = false;

    /* renamed from: E, reason: collision with root package name */
    private boolean f11678E = false;

    /* renamed from: F, reason: collision with root package name */
    private final AtomicLong f11679F = new AtomicLong(0);

    /* renamed from: I, reason: collision with root package name */
    private volatile m f11682I = m.DEFAULT;

    /* renamed from: z, reason: collision with root package name */
    private final C0274i f11712z = new C0274i();

    class a implements JavaAudioDeviceModule.AudioRecordStateCallback {
        a() {
        }

        public void onWebRtcAudioRecordStart() {
            O8.a.f("WebRTCEngine").a("Audio record started", new Object[0]);
        }

        public void onWebRtcAudioRecordStop() {
            O8.a.f("WebRTCEngine").a("Audio record stopped", new Object[0]);
            WebRTCEngine.this.y2();
        }
    }

    class b implements JavaAudioDeviceModule.AudioRecordErrorCallback {
        b() {
        }

        public void onWebRtcAudioRecordError(String str) {
            O8.a.f("WebRTCEngine").b("Audio record error: %s", new Object[]{str});
        }

        public void onWebRtcAudioRecordInitError(String str) {
            O8.a.f("WebRTCEngine").b("Audio record initialization error: %s", new Object[]{str});
        }

        public void onWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode audioRecordStartErrorCode, String str) {
            O8.a.f("WebRTCEngine").b("Audio record start error: %s, code: %s", new Object[]{str, audioRecordStartErrorCode});
        }
    }

    class c implements c.a {
        c() {
        }

        @Override // com.garena.android.vodka.engine.c.a
        public void onSignalingSpeakingStart() {
            if (WebRTCEngine.this.f11698l != null) {
                WebRTCEngine.this.f11698l.onSignalingSpeakingStart();
            }
        }

        @Override // com.garena.android.vodka.engine.c.a
        public void onSignalingSpeakingStop() {
            if (WebRTCEngine.this.f11698l != null) {
                WebRTCEngine.this.f11698l.onSignalingSpeakingStop();
            }
        }

        @Override // com.garena.android.vodka.engine.c.a
        public void onSpeakingStart() {
            if (WebRTCEngine.this.f11698l != null) {
                WebRTCEngine.this.f11698l.onSpeakingStart();
            }
        }

        @Override // com.garena.android.vodka.engine.c.a
        public void onSpeakingStop() {
            if (WebRTCEngine.this.f11698l != null) {
                WebRTCEngine.this.f11698l.onSpeakingStop();
            }
        }
    }

    class d implements SdpObserver {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PeerConnection f11716a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f11717b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f11718c;

        d(PeerConnection peerConnection, int i5, m mVar) {
            this.f11716a = peerConnection;
            this.f11717b = i5;
            this.f11718c = mVar;
        }

        public void onCreateFailure(String str) {
            if (WebRTCEngine.this.f1(this.f11716a, this.f11717b, "createOffer.onCreateFailure")) {
                O8.a.f("WebRTCEngine").b("Create offer failed: %s", new Object[]{P2.f.q(str)});
                if (WebRTCEngine.this.f11698l != null) {
                    WebRTCEngine.this.f11698l.onLocalSdpCreateFailure(str);
                }
            }
        }

        public void onCreateSuccess(SessionDescription sessionDescription) {
            if (WebRTCEngine.this.f1(this.f11716a, this.f11717b, "createOffer.onCreateSuccess")) {
                O8.a.f("WebRTCEngine").h("%s stage=%s event=offer_created ts_ms=%d", new Object[]{"[JoinTiming]", WebRTCEngine.this.f11682I, Long.valueOf(WebRTCEngine.w0())});
                WebRTCEngine.this.j2(sessionDescription, this.f11716a, this.f11717b, this.f11718c);
            }
        }

        public void onSetFailure(String str) {
        }

        public void onSetSuccess() {
        }
    }

    class e extends AbstractC0278m {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PeerConnection f11720a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f11721b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f11722c;

        e(PeerConnection peerConnection, int i5, r rVar) {
            this.f11720a = peerConnection;
            this.f11721b = i5;
            this.f11722c = rVar;
        }

        @Override // M2.AbstractC0278m
        public void onSetFailure(String str) {
            if (WebRTCEngine.this.f1(this.f11720a, this.f11721b, "handleRemoteAnswer.onSetFailure")) {
                O8.a.f("WebRTCEngine").b("Set remote answer failed: %s", new Object[]{P2.f.q(str)});
                r rVar = this.f11722c;
                if (rVar != null) {
                    rVar.a(str);
                }
            }
        }

        @Override // M2.AbstractC0278m
        public void onSetSuccess() {
            if (WebRTCEngine.this.f1(this.f11720a, this.f11721b, "handleRemoteAnswer.onSetSuccess")) {
                O8.a.f("WebRTCEngine").a("Remote answer set successfully", new Object[0]);
                O8.a.f("WebRTCEngine").h("%s stage=%s event=remote_answer_applied ts_ms=%d", new Object[]{"[JoinTiming]", WebRTCEngine.this.f11682I, Long.valueOf(WebRTCEngine.w0())});
                r rVar = this.f11722c;
                if (rVar != null) {
                    rVar.b("");
                }
            }
        }
    }

    class f extends AbstractC0278m {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PeerConnection f11724a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f11725b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f11726c;

        f(PeerConnection peerConnection, int i5, r rVar) {
            this.f11724a = peerConnection;
            this.f11725b = i5;
            this.f11726c = rVar;
        }

        @Override // M2.AbstractC0278m
        public void onSetFailure(String str) {
            if (WebRTCEngine.this.f1(this.f11724a, this.f11725b, "handleServerOffer.onSetFailure")) {
                String format = String.format("Set remote offer failed: %s", str);
                O8.a.f("WebRTCEngine").b("Set remote offer failed: %s", new Object[]{P2.f.q(str)});
                r rVar = this.f11726c;
                if (rVar != null) {
                    rVar.a(format);
                }
            }
        }

        @Override // M2.AbstractC0278m
        public void onSetSuccess() {
            if (WebRTCEngine.this.f1(this.f11724a, this.f11725b, "handleServerOffer.onSetSuccess")) {
                O8.a.f("WebRTCEngine").a("Remote offer set successfully", new Object[0]);
                WebRTCEngine.this.o0(this.f11724a, this.f11725b, this.f11726c);
            }
        }
    }

    class g extends AbstractC0278m {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PeerConnection f11728a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f11729b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ m f11730c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ SessionDescription f11731d;

        g(PeerConnection peerConnection, int i5, m mVar, SessionDescription sessionDescription) {
            this.f11728a = peerConnection;
            this.f11729b = i5;
            this.f11730c = mVar;
            this.f11731d = sessionDescription;
        }

        @Override // M2.AbstractC0278m
        public void onSetFailure(String str) {
            if (WebRTCEngine.this.f1(this.f11728a, this.f11729b, "setLocalSdp.onSetFailure")) {
                O8.a.f("WebRTCEngine").b("Set local description failed: %s", new Object[]{P2.f.q(str)});
                if (WebRTCEngine.this.f11698l != null) {
                    WebRTCEngine.this.f11698l.onLocalSdpSetFailure(str);
                }
            }
        }

        @Override // M2.AbstractC0278m
        public void onSetSuccess() {
            if (WebRTCEngine.this.f1(this.f11728a, this.f11729b, "setLocalSdp.onSetSuccess")) {
                O8.a.f("WebRTCEngine").a("Local description set successfully", new Object[0]);
                O8.a.f("WebRTCEngine").h("%s stage=%s event=local_sdp_set ts_ms=%d", new Object[]{"[JoinTiming]", this.f11730c, Long.valueOf(WebRTCEngine.w0())});
                if (WebRTCEngine.this.f11698l != null) {
                    if (this.f11730c == m.ICE_RESTART) {
                        WebRTCEngine.this.f11698l.onIceRestartSdpSetSuccess(this.f11731d);
                    } else {
                        WebRTCEngine.this.f11698l.onLocalSdpSetSuccess(this.f11731d);
                    }
                }
            }
        }
    }

    class h extends AbstractC0278m {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PeerConnection f11733a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f11734b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f11735c;

        class a extends AbstractC0278m {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ SessionDescription f11737a;

            a(SessionDescription sessionDescription) {
                this.f11737a = sessionDescription;
            }

            @Override // M2.AbstractC0278m
            public void onSetFailure(String str) {
                h hVar = h.this;
                if (WebRTCEngine.this.f1(hVar.f11733a, hVar.f11734b, "createServerAnswer.setLocalDescription.onSetFailure")) {
                    O8.a.f("WebRTCEngine").b("Set local description (answer) failed: %s", new Object[]{P2.f.q(str)});
                    r rVar = h.this.f11735c;
                    if (rVar != null) {
                        rVar.a(str);
                    }
                }
            }

            @Override // M2.AbstractC0278m
            public void onSetSuccess() {
                h hVar = h.this;
                if (WebRTCEngine.this.f1(hVar.f11733a, hVar.f11734b, "createServerAnswer.setLocalDescription.onSetSuccess")) {
                    if (WebRTCEngine.this.g1()) {
                        O8.a.f("WebRTCEngine").a("Local description (answer) set successfully: %s", new Object[]{P2.f.q(this.f11737a.description)});
                    }
                    r rVar = h.this.f11735c;
                    if (rVar != null) {
                        rVar.b(this.f11737a.description);
                    }
                }
            }
        }

        h(PeerConnection peerConnection, int i5, r rVar) {
            this.f11733a = peerConnection;
            this.f11734b = i5;
            this.f11735c = rVar;
        }

        @Override // M2.AbstractC0278m
        public void onCreateFailure(String str) {
            if (WebRTCEngine.this.f1(this.f11733a, this.f11734b, "createServerAnswer.onCreateFailure")) {
                O8.a.f("WebRTCEngine").b("Create answer failed: %s", new Object[]{P2.f.q(str)});
                r rVar = this.f11735c;
                if (rVar != null) {
                    rVar.a(str);
                }
            }
        }

        @Override // M2.AbstractC0278m
        public void onCreateSuccess(SessionDescription sessionDescription) {
            String str;
            String str2;
            if (WebRTCEngine.this.f1(this.f11733a, this.f11734b, "createServerAnswer.onCreateSuccess")) {
                if (sessionDescription == null || (str = sessionDescription.description) == null || str.isEmpty()) {
                    O8.a.f("WebRTCEngine").b("Created answer SDP is empty", new Object[0]);
                    r rVar = this.f11735c;
                    if (rVar != null) {
                        rVar.a("Created answer SDP is empty");
                        return;
                    }
                    return;
                }
                O8.a.f("WebRTCEngine").n("Local answer created successfully: %s", new Object[]{P2.f.q(sessionDescription.description)});
                SessionDescription M5 = WebRTCEngine.this.M(sessionDescription);
                if (M5 == null || (str2 = M5.description) == null || str2.isEmpty()) {
                    O8.a.f("WebRTCEngine").b("Fixed answer SDP is empty", new Object[0]);
                    r rVar2 = this.f11735c;
                    if (rVar2 != null) {
                        rVar2.a("Fixed answer SDP is empty");
                        return;
                    }
                    return;
                }
                try {
                    this.f11733a.setLocalDescription(new a(M5), M5);
                } catch (RuntimeException e5) {
                    O8.a.f("WebRTCEngine").d(e5, "setLocalDescription(answer) crashed", new Object[0]);
                    r rVar3 = this.f11735c;
                    if (rVar3 != null) {
                        rVar3.a(e5.getMessage());
                    }
                }
            }
        }
    }

    static /* synthetic */ class i {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11739a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f11740b;

        static {
            int[] iArr = new int[PeerConnection.IceGatheringState.values().length];
            f11740b = iArr;
            try {
                iArr[PeerConnection.IceGatheringState.GATHERING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11740b[PeerConnection.IceGatheringState.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[PeerConnection.IceConnectionState.values().length];
            f11739a = iArr2;
            try {
                iArr2[PeerConnection.IceConnectionState.CHECKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11739a[PeerConnection.IceConnectionState.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11739a[PeerConnection.IceConnectionState.DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11739a[PeerConnection.IceConnectionState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11739a[PeerConnection.IceConnectionState.CLOSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface j {
        String get();
    }

    private static class k {

        /* renamed from: a, reason: collision with root package name */
        final int f11741a;

        /* renamed from: b, reason: collision with root package name */
        final int f11742b;

        /* renamed from: c, reason: collision with root package name */
        final String f11743c;

        k(int i5, int i6, String str) {
            this.f11741a = i5;
            this.f11742b = i6;
            this.f11743c = str;
        }
    }

    public interface l {
        String get();
    }

    private enum m {
        DEFAULT,
        ICE_RESTART
    }

    public interface n {
        void a(o oVar);
    }

    public static final class o {

        /* renamed from: a, reason: collision with root package name */
        private final int f11747a;

        /* renamed from: b, reason: collision with root package name */
        private final String f11748b;

        private o(int i5, String str) {
            this.f11747a = i5;
            this.f11748b = str == null ? "" : str;
        }

        public static o a(ErrorCode errorCode, String str) {
            return new o(errorCode.getCode(), str);
        }

        public static o e() {
            return new o(ErrorCode.SUCCESS.getCode(), "");
        }

        public int b() {
            return this.f11747a;
        }

        public String c() {
            return this.f11748b;
        }

        public boolean d() {
            return this.f11747a == ErrorCode.SUCCESS.getCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class p implements PeerConnection.Observer {

        /* renamed from: a, reason: collision with root package name */
        private final int f11749a;

        p(int i5) {
            this.f11749a = i5;
        }

        public static /* synthetic */ void a(p pVar, I i5, PeerConnection.IceConnectionState iceConnectionState) {
            if (pVar.b("onIceConnectionChange.notifyListener")) {
                i5.onStatusChanged(iceConnectionState);
            }
        }

        private boolean b(String str) {
            int i5 = WebRTCEngine.this.f11689c.get();
            if (this.f11749a == i5) {
                return true;
            }
            O8.a.f("WebRTCEngine").a("Ignore %s from stale PeerConnection version=%d, activeVersion=%d", new Object[]{str, Integer.valueOf(this.f11749a), Integer.valueOf(i5)});
            return false;
        }

        private void c(final PeerConnection.IceConnectionState iceConnectionState) {
            final I i5 = WebRTCEngine.this.f11698l;
            if (i5 == null) {
                return;
            }
            P2.o.g(new Runnable() { // from class: com.garena.android.vodka.engine.f
                @Override // java.lang.Runnable
                public final void run() {
                    WebRTCEngine.p.a(WebRTCEngine.p.this, i5, iceConnectionState);
                }
            });
        }

        public void onAddStream(MediaStream mediaStream) {
            if (b("onAddStream")) {
                if (mediaStream == null) {
                    O8.a.f("WebRTCEngine").o("onAddStream with null MediaStream", new Object[0]);
                    return;
                }
                O8.a.f("WebRTCEngine").a("onAddStream %s", new Object[]{mediaStream.getId()});
                String W12 = WebRTCEngine.this.W1(mediaStream.getId());
                if (WebRTCEngine.this.u1(W12)) {
                    O8.a.f("WebRTCEngine").a("Ignore self stream for remote audio volume: %s", new Object[]{mediaStream.getId()});
                    return;
                }
                List list = mediaStream.audioTracks;
                if (list == null || list.isEmpty()) {
                    O8.a.f("WebRTCEngine").o("No audio tracks found in the remote stream", new Object[0]);
                } else {
                    AudioTrack audioTrack = (AudioTrack) mediaStream.audioTracks.get(0);
                    WebRTCEngine.this.J(W12, audioTrack);
                    O8.a.f("WebRTCEngine").a("Remote audio track received: %s", new Object[]{audioTrack.id()});
                }
                if (WebRTCEngine.this.f11698l != null) {
                    WebRTCEngine.this.f11698l.onAddRemoteStream(mediaStream);
                }
            }
        }

        public /* synthetic */ void onAddTrack(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr) {
            org.webrtc.h.a(this, rtpReceiver, mediaStreamArr);
        }

        public /* synthetic */ void onConnectionChange(PeerConnection.PeerConnectionState peerConnectionState) {
            org.webrtc.h.b(this, peerConnectionState);
        }

        public void onDataChannel(DataChannel dataChannel) {
            if (b("onDataChannel")) {
                if (dataChannel == null) {
                    O8.a.f("WebRTCEngine").o("onDataChannel with null DataChannel", new Object[0]);
                } else {
                    O8.a.f("WebRTCEngine").a("onDataChannel Add %s", new Object[]{dataChannel.state()});
                }
            }
        }

        public void onIceCandidate(IceCandidate iceCandidate) {
            if (b("onIceCandidate")) {
                if (iceCandidate == null || iceCandidate.sdp == null) {
                    O8.a.f("WebRTCEngine").o("Ignore null ICE candidate callback", new Object[0]);
                    return;
                }
                O8.a.f("WebRTCEngine").h("%s stage=%s event=local_ice_candidate ts_ms=%d", new Object[]{"[JoinTiming]", WebRTCEngine.this.f11682I, Long.valueOf(WebRTCEngine.w0())});
                if (WebRTCEngine.this.g1()) {
                    O8.a.f("WebRTCEngine").a("onIceCandidate %s", new Object[]{P2.f.q(iceCandidate.sdp)});
                }
                if (WebRTCEngine.this.f11698l != null) {
                    WebRTCEngine.this.f11698l.onIceCandidate(iceCandidate);
                }
            }
        }

        public /* synthetic */ void onIceCandidateError(IceCandidateErrorEvent iceCandidateErrorEvent) {
            org.webrtc.h.c(this, iceCandidateErrorEvent);
        }

        public void onIceCandidatesRemoved(IceCandidate[] iceCandidateArr) {
            O8.a.f("WebRTCEngine").a("onIceCandidatesRemoved called", new Object[0]);
        }

        public void onIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
            if (b("onIceConnectionChange")) {
                if (iceConnectionState == null) {
                    O8.a.f("WebRTCEngine").o("Ignore null IceConnectionState", new Object[0]);
                    return;
                }
                O8.a.f("WebRTCEngine").h("Ice State, version=%d, %s => %s", new Object[]{Integer.valueOf(this.f11749a), WebRTCEngine.this.f11688b, iceConnectionState});
                c(iceConnectionState);
                int i5 = i.f11739a[iceConnectionState.ordinal()];
                if (i5 == 1) {
                    WebRTCEngine.this.f11699m.set(true);
                    if (!WebRTCEngine.this.f11685L) {
                        WebRTCEngine.this.A0();
                    }
                    O8.a.f("WebRTCEngine").h("%s stage=%s event=ice_checking ts_ms=%d", new Object[]{"[JoinTiming]", WebRTCEngine.this.f11682I, Long.valueOf(WebRTCEngine.w0())});
                    return;
                }
                if (i5 == 2) {
                    O8.a.f("WebRTCEngine").h("%s stage=%s event=ice_connected ts_ms=%d", new Object[]{"[JoinTiming]", WebRTCEngine.this.f11682I, Long.valueOf(WebRTCEngine.w0())});
                    WebRTCEngine.this.P1();
                    if (WebRTCEngine.this.f11704r != null) {
                        try {
                            WebRTCEngine.this.f11704r.t();
                        } catch (RuntimeException e5) {
                            O8.a.f("WebRTCEngine").p(e5, "Failed to start WebRTC quality monitor", new Object[0]);
                        }
                    }
                    WebRTCEngine.this.W();
                    return;
                }
                if (i5 == 3) {
                    O8.a.f("WebRTCEngine").o("ICE DISCONNECTED - transient state, not closing connection. Connection may recover automatically.", new Object[0]);
                } else if (i5 == 4) {
                    O8.a.f("WebRTCEngine").o("ICE FAILED - defer recovery to WebRTC listener.", new Object[0]);
                } else {
                    if (i5 != 5) {
                        return;
                    }
                    O8.a.f("WebRTCEngine").a("ICE CLOSED - defer cleanup to WebRTC listener.", new Object[0]);
                }
            }
        }

        public void onIceConnectionReceivingChange(boolean z5) {
        }

        public void onIceGatheringChange(PeerConnection.IceGatheringState iceGatheringState) {
            if (b("onIceGatheringChange")) {
                if (iceGatheringState == null) {
                    O8.a.f("WebRTCEngine").o("Ignore null IceGatheringState", new Object[0]);
                    return;
                }
                int i5 = i.f11740b[iceGatheringState.ordinal()];
                if (i5 == 1) {
                    O8.a.f("WebRTCEngine").h("%s stage=%s event=ice_gathering_started ts_ms=%d", new Object[]{"[JoinTiming]", WebRTCEngine.this.f11682I, Long.valueOf(WebRTCEngine.w0())});
                } else {
                    if (i5 != 2) {
                        return;
                    }
                    O8.a.f("WebRTCEngine").h("%s stage=%s event=ice_gathering_completed ts_ms=%d", new Object[]{"[JoinTiming]", WebRTCEngine.this.f11682I, Long.valueOf(WebRTCEngine.w0())});
                }
            }
        }

        public void onRemoveStream(MediaStream mediaStream) {
            if (b("onRemoveStream")) {
                if (mediaStream == null) {
                    O8.a.f("WebRTCEngine").o("onRemoveStream with null MediaStream", new Object[0]);
                    return;
                }
                O8.a.f("WebRTCEngine").a("onRemoveStream %s", new Object[]{mediaStream.getId()});
                String W12 = WebRTCEngine.this.W1(mediaStream.getId());
                if (WebRTCEngine.this.u1(W12)) {
                    O8.a.f("WebRTCEngine").a("Ignore self stream removal for remote audio volume: %s", new Object[]{mediaStream.getId()});
                    return;
                }
                List list = mediaStream.audioTracks;
                if (list == null || list.isEmpty()) {
                    O8.a.f("WebRTCEngine").o("No audio tracks found in the remote stream", new Object[0]);
                } else {
                    AudioTrack audioTrack = (AudioTrack) mediaStream.audioTracks.get(0);
                    if (audioTrack != null) {
                        WebRTCEngine.this.N1(W12, audioTrack);
                        O8.a.f("WebRTCEngine").a("Remote audio track removed: %s", new Object[]{audioTrack.id()});
                    }
                }
                if (WebRTCEngine.this.f11698l != null) {
                    WebRTCEngine.this.f11698l.onRemoveRemoteStream();
                }
            }
        }

        public /* synthetic */ void onRemoveTrack(RtpReceiver rtpReceiver) {
            org.webrtc.h.d(this, rtpReceiver);
        }

        public void onRenegotiationNeeded() {
            if (b("onRenegotiationNeeded")) {
                O8.a.f("WebRTCEngine").a("onRenegotiationNeeded called", new Object[0]);
            }
        }

        public /* synthetic */ void onSelectedCandidatePairChanged(CandidatePairChangeEvent candidatePairChangeEvent) {
            org.webrtc.h.e(this, candidatePairChangeEvent);
        }

        public void onSignalingChange(PeerConnection.SignalingState signalingState) {
        }

        public /* synthetic */ void onStandardizedIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
            org.webrtc.h.f(this, iceConnectionState);
        }

        public /* synthetic */ void onTrack(RtpTransceiver rtpTransceiver) {
            org.webrtc.h.g(this, rtpTransceiver);
        }
    }

    private static class q {

        /* renamed from: a, reason: collision with root package name */
        final CopyOnWriteArrayList f11751a;

        /* renamed from: b, reason: collision with root package name */
        volatile float f11752b;

        /* renamed from: c, reason: collision with root package name */
        volatile boolean f11753c;

        private q() {
            this.f11751a = new CopyOnWriteArrayList();
            this.f11752b = 1.0f;
            this.f11753c = false;
        }
    }

    public interface r {
        void a(String str);

        void b(String str);
    }

    public WebRTCEngine(Context context) {
        this.f11705s = context;
        c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0() {
        if (this.f11683J <= 0) {
            this.f11683J = System.currentTimeMillis();
            this.f11684K = 0;
        }
    }

    private boolean A1(boolean z5, final n nVar) {
        if (z5) {
            if (!I()) {
                O8.a.f("WebRTCEngine").a("micControl(true) capture start failed", new Object[0]);
                b2(nVar, o.a(ErrorCode.INTERNAL_ERROR, "Failed to create or attach local audio track"));
                return false;
            }
            if (this.f11690d == null) {
                O8.a.f("WebRTCEngine").b("AudioDeviceModule is null, cannot start recording", new Object[0]);
                Z();
                b2(nVar, o.a(ErrorCode.INTERNAL_ERROR, "AudioDeviceModule is null, cannot start recording"));
                return false;
            }
            if (!i1(true)) {
                O8.a.f("WebRTCEngine").a("micControl(true) cancelled before startRecording: desired flipped to false", new Object[0]);
                Z();
                b2(nVar, o.a(ErrorCode.INVALID_STATE, "Microphone start was superseded before recording began"));
                return false;
            }
        }
        final AtomicInteger atomicInteger = nVar == null ? null : new AtomicInteger(2);
        Runnable runnable = nVar != null ? new Runnable() { // from class: M2.y
            @Override // java.lang.Runnable
            public final void run() {
                WebRTCEngine.j(WebRTCEngine.this, atomicInteger, nVar);
            }
        } : null;
        d2(z5, "micControl-parallel", runnable);
        if (z5) {
            try {
                this.f11690d.selfStartRecording(this.f11694h.getAudioOpusSampleRate(), this.f11694h.getAudioChannelCount());
                O8.a.f("WebRTCEngine").a("micControl(true) capture start", new Object[0]);
                c2(runnable);
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").d(e5, "Failed to start audio recording", new Object[0]);
                Z();
                b2(nVar, o.a(ErrorCode.INTERNAL_ERROR, "AudioDeviceModule failed to start recording: " + e5.getMessage()));
                return false;
            }
        } else {
            Z();
            c2(runnable);
        }
        return true;
    }

    private boolean A2(boolean z5, final n nVar) {
        synchronized (this.f11676C) {
            try {
                this.f11677D = z5;
                if (nVar != null) {
                    final long incrementAndGet = this.f11679F.incrementAndGet();
                    this.f11680G = new n() { // from class: M2.v
                        @Override // com.garena.android.vodka.engine.WebRTCEngine.n
                        public final void a(WebRTCEngine.o oVar) {
                            WebRTCEngine.d(WebRTCEngine.this, incrementAndGet, nVar, oVar);
                        }
                    };
                } else {
                    this.f11680G = null;
                }
                if (this.f11678E) {
                    return false;
                }
                this.f11678E = true;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static RtpCapabilities.CodecCapability B0(List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RtpCapabilities.CodecCapability codecCapability = (RtpCapabilities.CodecCapability) it.next();
            if (codecCapability != null && "opus".equalsIgnoreCase(codecCapability.name)) {
                return codecCapability;
            }
        }
        return null;
    }

    private void B1(VodkaNetConfigs vodkaNetConfigs) {
        if (vodkaNetConfigs != null) {
            this.f11694h = vodkaNetConfigs;
        }
        i2(false);
        I2.d dVar = this.f11675B;
        if (dVar != null) {
            try {
                dVar.b0(vodkaNetConfigs);
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").p(e5, "Failed to update channel audio mode state", new Object[0]);
            }
        }
        L(this.f11696j);
    }

    private void D2(VodkaNetConfigs vodkaNetConfigs) {
        String str;
        String S5 = S(vodkaNetConfigs);
        synchronized (WebRTCEngine.class) {
            try {
                if (f11671N && (str = f11672O) != null && !str.equals(S5)) {
                    O8.a.f("WebRTCEngine").o("Field trials changed in config but are LOCKED at process init; they will NOT take effect until the app restarts. requested=%s, active=%s", new Object[]{S5, f11672O});
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private float H0(q qVar) {
        return this.f11695i * qVar.f11752b;
    }

    private synchronized boolean I() {
        s sVar;
        if (!this.f11700n && this.f11687a != null && this.f11688b != null && (sVar = this.f11710x) != null) {
            try {
                AudioSource createAudioSource = this.f11687a.createAudioSource(sVar.g(this.f11712z));
                this.f11691e = createAudioSource;
                if (createAudioSource == null) {
                    O8.a.f("WebRTCEngine").b("Failed to create local audio source", new Object[0]);
                    return false;
                }
                AudioTrack createAudioTrack = this.f11687a.createAudioTrack("local_audio_track", createAudioSource);
                this.f11692f = createAudioTrack;
                if (this.f11691e != null && createAudioTrack != null) {
                    if (this.f11693g == null) {
                        try {
                            RtpTransceiver addTransceiver = this.f11688b.addTransceiver(MediaStreamTrack.MediaType.MEDIA_TYPE_AUDIO);
                            this.f11693g = addTransceiver;
                            if (addTransceiver == null) {
                                O8.a.f("WebRTCEngine").b("Failed to create audio transceiver", new Object[0]);
                                t0();
                                s0();
                                return false;
                            }
                            try {
                                addTransceiver.setDirection(RtpTransceiver.RtpTransceiverDirection.SEND_ONLY);
                            } catch (RuntimeException e5) {
                                O8.a.f("WebRTCEngine").p(e5, "Failed to set transceiver direction", new Object[0]);
                            }
                        } catch (RuntimeException e6) {
                            O8.a.f("WebRTCEngine").d(e6, "Failed to add audio transceiver", new Object[0]);
                            t0();
                            s0();
                            return false;
                        }
                    }
                    if (this.f11693g.getSender() == null) {
                        O8.a.f("WebRTCEngine").b("Audio transceiver sender is null", new Object[0]);
                        t0();
                        s0();
                        return false;
                    }
                    try {
                        if (this.f11693g.getSender().setTrack(this.f11692f, false)) {
                            O8.a.f("WebRTCEngine").a("Local audio track added: %s", new Object[]{this.f11692f.id()});
                            return true;
                        }
                        O8.a.f("WebRTCEngine").b("Failed to attach local audio track to sender", new Object[0]);
                        t0();
                        s0();
                        return false;
                    } catch (RuntimeException e7) {
                        O8.a.f("WebRTCEngine").d(e7, "Failed to attach local audio track to sender", new Object[0]);
                        t0();
                        s0();
                        return false;
                    }
                }
                O8.a.f("WebRTCEngine").b("Failed to create local audio source or track", new Object[0]);
                t0();
                s0();
                return false;
            } catch (RuntimeException e8) {
                O8.a.f("WebRTCEngine").d(e8, "Failed to create local audio source or track", new Object[0]);
                t0();
                s0();
                return false;
            }
        }
        O8.a.f("WebRTCEngine").b("Cannot add local audio track, closing=%s, factory=%s, peerConnection=%s, algs=%s", new Object[]{Boolean.valueOf(this.f11700n), this.f11687a, this.f11688b, this.f11710x});
        return false;
    }

    private static String I1(int i5) {
        return new BigDecimal(i5).divide(new BigDecimal(100)).toPlainString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(String str, AudioTrack audioTrack) {
        if (audioTrack == null) {
            return;
        }
        q O02 = O0(S0(str, audioTrack));
        O02.f11751a.addIfAbsent(audioTrack);
        l2(audioTrack, H0(O02), "remote audio volume on add");
    }

    private PeerConnection.IceConnectionState J0() {
        try {
            PeerConnection peerConnection = this.f11688b;
            if (peerConnection == null) {
                return null;
            }
            return peerConnection.iceConnectionState();
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to query PeerConnection state", new Object[0]);
            return null;
        }
    }

    private void J1() {
        try {
            s sVar = new s(this.f11694h, S1());
            JavaAudioDeviceModule.Builder builder = JavaAudioDeviceModule.builder(this.f11705s);
            sVar.j(builder);
            K(sVar);
            e0(builder, sVar);
            this.f11710x = sVar;
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to rebuild algs for reuse diagnostics; keeping previous algs", new Object[0]);
        }
    }

    private void K(s sVar) {
        if (sVar == null || !this.f11694h.isAudioAec3LocalDelayCacheEnable()) {
            return;
        }
        String c5 = AbstractC0266a.c(this.f11675B);
        Integer a5 = AbstractC0266a.a(this.f11705s, c5);
        sVar.P(a5);
        if (a5 != null) {
            O8.a.f("WebRTCEngine").a("AEC3 delay.default_delay=%d from cache route=%s", new Object[]{a5, c5});
        } else {
            O8.a.f("WebRTCEngine").a("AEC3 local delay cache miss for route=%s", new Object[]{c5});
        }
    }

    private void L(boolean z5) {
        JavaAudioDeviceModule javaAudioDeviceModule = this.f11690d;
        if (javaAudioDeviceModule != null) {
            try {
                javaAudioDeviceModule.setSpeakerMute(z5);
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").p(e5, "Failed to set speaker mute", new Object[0]);
            }
        }
    }

    private String L0() {
        j jVar = this.f11681H;
        String str = jVar != null ? jVar.get() : "";
        return str != null ? str : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SessionDescription M(SessionDescription sessionDescription) {
        String str;
        if (sessionDescription != null && (str = sessionDescription.description) != null && !str.isEmpty()) {
            try {
                String h5 = P2.j.h(P2.j.f(sessionDescription.description, this.f11694h.getAudioPayloadType(), P2.j.a(this.f11694h)), this.f11694h);
                if (g1()) {
                    O8.a.f("WebRTCEngine").a("[SdpExtmap Local %s] %s", new Object[]{sessionDescription.type, P2.j.j(h5)});
                }
                return new SessionDescription(sessionDescription.type, h5);
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").p(e5, "Failed to apply FMTP config, keep original SDP", new Object[0]);
            }
        }
        return sessionDescription;
    }

    private void M1() {
        VodkaNetConfigs.AudioAecAlg S12;
        if (this.f11687a == null || this.f11710x == null || this.f11710x.o() == (S12 = S1())) {
            return;
        }
        O8.a.f("WebRTCEngine").a("Headset route AEC policy changed, recreating PeerConnectionFactory. old=%s, new=%s", new Object[]{this.f11710x.o(), S12});
        d1(this.f11694h);
    }

    private void N(PeerConnection.RTCConfiguration rTCConfiguration, VodkaNetConfigs vodkaNetConfigs) {
        int audioIceConnectionReceivingTimeoutMs = vodkaNetConfigs.getAudioIceConnectionReceivingTimeoutMs();
        if (audioIceConnectionReceivingTimeoutMs > 0) {
            rTCConfiguration.iceConnectionReceivingTimeout = audioIceConnectionReceivingTimeoutMs;
        }
        Integer audioIceUnwritableTimeoutMs = vodkaNetConfigs.getAudioIceUnwritableTimeoutMs();
        if (audioIceUnwritableTimeoutMs != null) {
            rTCConfiguration.iceUnwritableTimeMs = audioIceUnwritableTimeoutMs;
        }
        Integer audioIceUnwritableMinChecks = vodkaNetConfigs.getAudioIceUnwritableMinChecks();
        if (audioIceUnwritableMinChecks != null) {
            rTCConfiguration.iceUnwritableMinChecks = audioIceUnwritableMinChecks;
        }
        Integer audioIceCheckMinIntervalMs = vodkaNetConfigs.getAudioIceCheckMinIntervalMs();
        if (audioIceCheckMinIntervalMs != null) {
            rTCConfiguration.iceCheckMinInterval = audioIceCheckMinIntervalMs;
        }
        Integer audioIceStunCandidateKeepaliveIntervalMs = vodkaNetConfigs.getAudioIceStunCandidateKeepaliveIntervalMs();
        if (audioIceStunCandidateKeepaliveIntervalMs != null) {
            rTCConfiguration.stunCandidateKeepaliveIntervalMs = audioIceStunCandidateKeepaliveIntervalMs;
        }
        Integer audioIceStableWritableConnectionPingIntervalMs = vodkaNetConfigs.getAudioIceStableWritableConnectionPingIntervalMs();
        if (audioIceStableWritableConnectionPingIntervalMs != null) {
            rTCConfiguration.stableWritableConnectionPingIntervalMs = audioIceStableWritableConnectionPingIntervalMs;
        }
        O8.a.f("WebRTCEngine").a("ICE connectivity config: receivingTimeoutMs=%d, unwritableTimeoutMs=%s, unwritableMinChecks=%s, checkMinIntervalMs=%s, stunKeepaliveIntervalMs=%s, stableWritablePingIntervalMs=%s, candidateNetworkPolicy=%s(%d), continualGatheringPolicy=%s(%d)", new Object[]{Integer.valueOf(audioIceConnectionReceivingTimeoutMs), audioIceUnwritableTimeoutMs, audioIceUnwritableMinChecks, audioIceCheckMinIntervalMs, audioIceStunCandidateKeepaliveIntervalMs, audioIceStableWritableConnectionPingIntervalMs, vodkaNetConfigs.getAudioIceCandidateNetworkPolicyName(), Integer.valueOf(vodkaNetConfigs.getAudioIceCandidateNetworkPolicy()), vodkaNetConfigs.getAudioIceContinualGatheringPolicyName(), Integer.valueOf(vodkaNetConfigs.getAudioIceContinualGatheringPolicy())});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N1(String str, AudioTrack audioTrack) {
        if (audioTrack == null) {
            return;
        }
        String S02 = S0(str, audioTrack);
        q qVar = (q) this.f11697k.get(S02);
        if (qVar != null) {
            qVar.f11751a.remove(audioTrack);
            if (qVar.f11751a.isEmpty() && u2(S02, qVar)) {
                this.f11697k.remove(S02, qVar);
            }
        }
    }

    private void O(boolean z5, final n nVar) {
        boolean Z02 = Z0();
        PeerConnection.IceConnectionState J02 = J0();
        if (!t1(J02)) {
            O8.a.f("WebRTCEngine").o("Cannot change microphone state to %s, iceState=%s.", new Object[]{z5 ? "enabled" : "disabled", J02});
            O8.a.f("WebRTCEngine").a("micControl(%s) rejected:%s: capture=%s->%s", new Object[]{Boolean.valueOf(z5), J02, Boolean.valueOf(Z02), Boolean.valueOf(Z0())});
            b2(nVar, o.a(ErrorCode.INVALID_STATE, "PeerConnection is not connected, iceState=" + J02));
            return;
        }
        if (z5 == Z0()) {
            e2(z5, "already-state", nVar != null ? new Runnable() { // from class: M2.x
                @Override // java.lang.Runnable
                public final void run() {
                    WebRTCEngine.l(WebRTCEngine.this, nVar);
                }
            } : null);
            O8.a.f("WebRTCEngine").a("micControl(%s) already-state: capture=%s->%s", new Object[]{Boolean.valueOf(z5), Boolean.valueOf(Z02), Boolean.valueOf(Z0())});
            return;
        }
        R1();
        if (A1(z5, nVar)) {
            O8.a.f("WebRTCEngine").a("micControl(%s) success: capture=%s->%s", new Object[]{Boolean.valueOf(z5), Boolean.valueOf(Z02), Boolean.valueOf(Z0())});
            return;
        }
        if (z5 && i1(z5)) {
            i2(false);
            d2(false, "micControl-rollback", null);
        }
        O8.a.f("WebRTCEngine").a("micControl(%s) failed: capture=%s->%s", new Object[]{Boolean.valueOf(z5), Boolean.valueOf(Z02), Boolean.valueOf(Z0())});
    }

    private q O0(String str) {
        q qVar = (q) this.f11697k.get(str);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q();
        q qVar3 = (q) this.f11697k.putIfAbsent(str, qVar2);
        return qVar3 == null ? qVar2 : qVar3;
    }

    private void P(VodkaNetConfigs vodkaNetConfigs) {
        boolean isRtpPacketLogEnable = vodkaNetConfigs.isRtpPacketLogEnable();
        n2(isRtpPacketLogEnable);
        O8.a.f("WebRTCEngine").h("RTP packet diagnostic logging enabled=%s, interval=1000ms per direction", new Object[]{Boolean.valueOf(isRtpPacketLogEnable)});
        boolean isThreadWatchdogEnable = vodkaNetConfigs.isThreadWatchdogEnable();
        int threadWatchdogHeartbeatMs = vodkaNetConfigs.getThreadWatchdogHeartbeatMs();
        int threadWatchdogStallThresholdMs = vodkaNetConfigs.getThreadWatchdogStallThresholdMs();
        int threadWatchdogReDumpIntervalMs = vodkaNetConfigs.getThreadWatchdogReDumpIntervalMs();
        VodkaNativeDiagnostics.h(threadWatchdogHeartbeatMs, threadWatchdogStallThresholdMs, threadWatchdogReDumpIntervalMs);
        VodkaNativeDiagnostics.g(isThreadWatchdogEnable);
        O8.a.f("WebRTCEngine").h("Thread-stall watchdog enabled=%s, heartbeat=%dms, stall=%dms, reDump=%dms", new Object[]{Boolean.valueOf(isThreadWatchdogEnable), Integer.valueOf(threadWatchdogHeartbeatMs), Integer.valueOf(threadWatchdogStallThresholdMs), Integer.valueOf(threadWatchdogReDumpIntervalMs)});
        boolean isAudioHeapTrimEnable = vodkaNetConfigs.isAudioHeapTrimEnable();
        int audioHeapTrimIntervalMs = vodkaNetConfigs.getAudioHeapTrimIntervalMs();
        this.f11674A.g(isAudioHeapTrimEnable, audioHeapTrimIntervalMs, h1(vodkaNetConfigs));
        O8.a.f("WebRTCEngine").h("Audio heap trim enabled=%s intervalMs=%d", new Object[]{Boolean.valueOf(isAudioHeapTrimEnable), Integer.valueOf(audioHeapTrimIntervalMs)});
        this.f11712z.h(vodkaNetConfigs, Q0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P1() {
        N2.b bVar = this.f11707u;
        if (bVar != null) {
            bVar.h(M0(), U0(), V0(), this.f11684K, T0(), this.f11686M, VodkaConnectState.CONNECTED);
        }
        this.f11685L = true;
        this.f11683J = 0L;
        this.f11684K = 0;
    }

    private String Q(int i5) {
        return i5 == 2 ? "VOICE_COMMUNICATION" : i5 == 1 ? "MEDIA" : String.valueOf(i5);
    }

    private String Q0() {
        File cacheDir = this.f11705s.getCacheDir();
        if (cacheDir == null) {
            cacheDir = this.f11705s.getFilesDir();
        }
        if (cacheDir != null) {
            return new File(cacheDir, "vodka_pcm_dump").getAbsolutePath();
        }
        O8.a.f("WebRTCEngine").o("No cache/files dir available for PCM dump", new Object[0]);
        return "";
    }

    private void Q1(m mVar) {
        this.f11682I = mVar;
    }

    private static String R(VodkaNetConfigs vodkaNetConfigs) {
        if (!vodkaNetConfigs.isAudioDynamicFecEnabled()) {
            return "";
        }
        return "WebRTC-Audio-DynamicFec/Enabled,loss_on:" + I1(vodkaNetConfigs.getAudioDynamicFecLossOnPercent()) + ",loss_off:" + I1(vodkaNetConfigs.getAudioDynamicFecLossOffPercent()) + ",rtt_ms:" + vodkaNetConfigs.getAudioDynamicFecRttThresholdMs() + "/";
    }

    private void R1() {
        com.garena.android.vodka.engine.c cVar = this.f11711y;
        if (cVar != null) {
            cVar.o();
        }
    }

    private String S(VodkaNetConfigs vodkaNetConfigs) {
        if (vodkaNetConfigs == null) {
            vodkaNetConfigs = new VodkaNetConfigs();
        }
        return "WebRTC-AudioDevicePlayoutBufferSizeFactor/" + t.a(new BigDecimal(Float.toString(vodkaNetConfigs.getAudioPlayoutBufferSizeFactor()))).toPlainString() + "/WebRTC-AudioDevicePeriodicStats/" + (vodkaNetConfigs.isAudioDevicePeriodicStatsEnable() ? "Enabled" : "Disabled") + "/WebRTC-VodkaDtlsConfig/" + vodkaNetConfigs.getAudioDtlsParams() + "/" + R(vodkaNetConfigs) + T(vodkaNetConfigs);
    }

    private String S0(String str, AudioTrack audioTrack) {
        if (!p1(str)) {
            return str;
        }
        return "track:" + System.identityHashCode(audioTrack);
    }

    private VodkaNetConfigs.AudioAecAlg S1() {
        return l1() ? VodkaNetConfigs.AudioAecAlg.NONE : this.f11694h.getAudioAecAlg();
    }

    private static String T(VodkaNetConfigs vodkaNetConfigs) {
        if (!vodkaNetConfigs.isAudioUplinkLossSimEnabled()) {
            return "";
        }
        return "WebRTC-Vodka-UplinkLossSim/Enabled,loss:" + I1(vodkaNetConfigs.getAudioUplinkLossSimLossPercent()) + ",burst:" + vodkaNetConfigs.getAudioUplinkLossSimBurstLength() + "/";
    }

    private long T0() {
        A0();
        return System.currentTimeMillis() - this.f11683J;
    }

    private k T1() {
        return V1(this.f11694h.getAudioRecordSource());
    }

    private PeerConnection.BundlePolicy U1(VodkaNetConfigs vodkaNetConfigs) {
        int audioIceBundlePolicy = vodkaNetConfigs != null ? vodkaNetConfigs.getAudioIceBundlePolicy() : 1;
        return audioIceBundlePolicy != 0 ? audioIceBundlePolicy != 2 ? PeerConnection.BundlePolicy.MAXBUNDLE : PeerConnection.BundlePolicy.MAXCOMPAT : PeerConnection.BundlePolicy.BALANCED;
    }

    private void V() {
        I2.d dVar = this.f11675B;
        if (dVar != null) {
            dVar.s();
        }
    }

    private k V1(int i5) {
        return !VodkaNetConfigs.isValidAudioRecordSource(i5) ? new k(i5, q0(), "invalid AUDIO_RECORD_SOURCE, fallback to software default") : (i5 != 9 || Build.VERSION.SDK_INT >= 24) ? (i5 != 10 || Build.VERSION.SDK_INT >= 29) ? new k(i5, i5, "explicit net config") : new k(i5, 6, "VOICE_PERFORMANCE requires Android 10+, fallback to VOICE_RECOGNITION") : new k(i5, 6, "UNPROCESSED requires Android 7.0+, fallback to VOICE_RECOGNITION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String W1(String str) {
        return p1(str) ? str : str.startsWith("server-sfu-sid-") ? str.substring(15) : str.startsWith("mcu-sid-") ? str.substring(8) : str;
    }

    private void X() {
        Y(true);
    }

    private static Logging.Severity X1(VodkaNetConfigs vodkaNetConfigs) {
        int audioWebRtcLogSeverity = vodkaNetConfigs == null ? 2 : vodkaNetConfigs.getAudioWebRtcLogSeverity();
        Logging.Severity[] values = Logging.Severity.values();
        return (audioWebRtcLogSeverity < 0 || audioWebRtcLogSeverity >= values.length) ? Logging.Severity.LS_WARNING : values[audioWebRtcLogSeverity];
    }

    private void Y(boolean z5) {
        PeerConnectionFactory peerConnectionFactory;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        i2(false);
        I2.d dVar = this.f11675B;
        if (dVar != null) {
            dVar.s();
        }
        this.f11689c.incrementAndGet();
        d0();
        O8.a.f("WebRTCEngine").h("[CleanupTiming] qualityMonitor+audioRoute took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime)});
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        try {
            try {
                if (Z0()) {
                    A1(false, null);
                }
            } catch (Exception e5) {
                O8.a.f("WebRTCEngine").p(e5, "Failed to disable microphone while cleaning up", new Object[0]);
            }
            O8.a.f("WebRTCEngine").h("[CleanupTiming] micControlSetEnabled took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime2)});
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            u0();
            C0268c c0268c = this.f11702p;
            if (c0268c != null) {
                if (z5) {
                    c0268c.g();
                    this.f11702p = null;
                } else {
                    c0268c.f();
                }
            }
            O8.a.f("WebRTCEngine").h("[CleanupTiming] speakerDetector+audioStreamProcessor took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime3)});
            long elapsedRealtime4 = SystemClock.elapsedRealtime();
            t0();
            s0();
            O8.a.f("WebRTCEngine").h("[CleanupTiming] disposeLocalTrack+source took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime4)});
            long elapsedRealtime5 = SystemClock.elapsedRealtime();
            for (Map.Entry entry : this.f11697k.entrySet()) {
                ((q) entry.getValue()).f11751a.clear();
                if (u2((String) entry.getKey(), (q) entry.getValue())) {
                    this.f11697k.remove(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = this.f11709w.values().iterator();
            while (it.hasNext()) {
                try {
                    ((C0270e) it.next()).o();
                } catch (Exception e6) {
                    O8.a.f("WebRTCEngine").p(e6, "Failed to stop data channel", new Object[0]);
                }
            }
            this.f11709w.clear();
            O8.a.f("WebRTCEngine").h("[CleanupTiming] remoteTracks+dataChannels took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime5)});
            try {
                if (this.f11688b != null) {
                    try {
                        long elapsedRealtime6 = SystemClock.elapsedRealtime();
                        this.f11688b.close();
                        O8.a.f("WebRTCEngine").h("[CleanupTiming] peerConnection.close took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime6)});
                        long elapsedRealtime7 = SystemClock.elapsedRealtime();
                        this.f11688b.dispose();
                        O8.a.f("WebRTCEngine").h("[CleanupTiming] peerConnection.dispose took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime7)});
                    } catch (Exception e7) {
                        O8.a.f("WebRTCEngine").p(e7, "Failed to dispose peerConnection", new Object[0]);
                    }
                }
                this.f11703q = null;
                if (z5) {
                    long elapsedRealtime8 = SystemClock.elapsedRealtime();
                    y2();
                    JavaAudioDeviceModule javaAudioDeviceModule = this.f11690d;
                    if (javaAudioDeviceModule != null) {
                        try {
                            javaAudioDeviceModule.release();
                        } catch (Exception e8) {
                            O8.a.f("WebRTCEngine").p(e8, "Failed to release audioDeviceModule", new Object[0]);
                        }
                        this.f11690d = null;
                    }
                    O8.a.f("WebRTCEngine").h("[CleanupTiming] audioDeviceModule.release took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime8)});
                    long elapsedRealtime9 = SystemClock.elapsedRealtime();
                    PeerConnectionFactory peerConnectionFactory2 = this.f11687a;
                    if (peerConnectionFactory2 != null) {
                        try {
                            peerConnectionFactory2.dispose();
                        } catch (Exception e9) {
                            O8.a.f("WebRTCEngine").p(e9, "Failed to dispose peerConnectionFactory", new Object[0]);
                        }
                        this.f11687a = null;
                    }
                    O8.a.f("WebRTCEngine").h("[CleanupTiming] peerConnectionFactory.dispose took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime9)});
                    this.f11710x = null;
                } else if (this.f11712z.j() && (peerConnectionFactory = this.f11687a) != null) {
                    try {
                        peerConnectionFactory.stopAecDump();
                    } catch (Exception e10) {
                        O8.a.f("WebRTCEngine").p(e10, "Failed to stop AEC dump", new Object[0]);
                    }
                }
                this.f11674A.l(z5 ? "cleanup:teardown" : "cleanup:leaveChannel");
                if (z5) {
                    this.f11674A.j();
                }
                O8.a.f("WebRTCEngine").h("[CleanupTiming] cleanupEngineResources total took %d ms (releaseFactory=%b)", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime), Boolean.valueOf(z5)});
            } finally {
                this.f11688b = null;
            }
        } finally {
            this.f11693g = null;
            this.f11699m.set(false);
        }
    }

    private boolean Y0(boolean z5) {
        boolean z6 = (this.f11688b == null && !a1() && this.f11709w.isEmpty() && this.f11692f == null && this.f11691e == null && this.f11693g == null && this.f11704r == null) ? false : true;
        return (z6 || !z5) ? z6 : (this.f11687a == null && this.f11690d == null && this.f11702p == null && this.f11703q == null && this.f11710x == null) ? false : true;
    }

    private void Z() {
        JavaAudioDeviceModule javaAudioDeviceModule = this.f11690d;
        if (javaAudioDeviceModule != null) {
            try {
                javaAudioDeviceModule.selfStopRecording();
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").p(e5, "Failed to stop audio recording", new Object[0]);
            }
        }
        RtpTransceiver rtpTransceiver = this.f11693g;
        if (rtpTransceiver != null && rtpTransceiver.getSender() != null) {
            try {
                this.f11693g.getSender().setTrack((MediaStreamTrack) null, false);
            } catch (RuntimeException e6) {
                O8.a.f("WebRTCEngine").p(e6, "Failed to clear sender track", new Object[0]);
            }
        }
        t0();
        s0();
        O8.a.f("WebRTCEngine").a("micControl(false) capture stop", new Object[0]);
    }

    private boolean Z0() {
        return (this.f11692f == null && this.f11691e == null) ? false : true;
    }

    private void Z1(RtpTransceiver rtpTransceiver, boolean z5) {
        PeerConnectionFactory peerConnectionFactory;
        List list;
        if (rtpTransceiver == null || (peerConnectionFactory = this.f11687a) == null) {
            return;
        }
        try {
            RtpCapabilities rtpSenderCapabilities = z5 ? peerConnectionFactory.getRtpSenderCapabilities(MediaStreamTrack.MediaType.MEDIA_TYPE_AUDIO) : peerConnectionFactory.getRtpReceiverCapabilities(MediaStreamTrack.MediaType.MEDIA_TYPE_AUDIO);
            if (rtpSenderCapabilities != null && (list = rtpSenderCapabilities.codecs) != null) {
                RtpCapabilities.CodecCapability B02 = B0(list);
                if (B02 == null) {
                    O8.a.f("WebRTCEngine").o("Opus capability unavailable; keep default codec list", new Object[0]);
                    return;
                }
                RtcError codecPreferences = rtpTransceiver.setCodecPreferences(Collections.singletonList(B02));
                if (codecPreferences == null || codecPreferences.isError()) {
                    O8.a.f("WebRTCEngine").p(codecPreferences == null ? null : codecPreferences.error(), "Failed to restrict audio codec preferences to Opus", new Object[0]);
                    return;
                }
                return;
            }
            O8.a.f("WebRTCEngine").o("Audio codec capabilities unavailable; keep default codec list", new Object[0]);
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to restrict audio codec preferences to Opus", new Object[0]);
        }
    }

    private boolean a1() {
        Iterator it = this.f11697k.values().iterator();
        while (it.hasNext()) {
            if (!((q) it.next()).f11751a.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a2(o oVar) {
        n nVar;
        synchronized (this.f11676C) {
            try {
                nVar = null;
                if (this.f11680G != null) {
                    n nVar2 = this.f11680G;
                    this.f11680G = null;
                    nVar = nVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        b2(nVar, oVar);
    }

    public static /* synthetic */ void b(WebRTCEngine webRTCEngine, boolean z5, Runnable runnable) {
        webRTCEngine.x2(z5);
        webRTCEngine.c2(runnable);
    }

    private synchronized void b0(boolean z5) {
        this.f11700n = true;
        i2(false);
        if (this.f11699m.compareAndSet(true, false) || Y0(z5)) {
            Y(z5);
        }
    }

    private void b1(VodkaNetConfigs vodkaNetConfigs, String str, String str2, String str3, String str4, String str5, String str6) {
        this.f11707u = new N2.b(this.f11705s, vodkaNetConfigs, str, str2, str3, str4, str5, str6);
    }

    private void b2(n nVar, o oVar) {
        if (nVar == null) {
            return;
        }
        try {
            nVar.a(oVar);
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to run microphone control completion", new Object[0]);
        }
    }

    private void c1() {
        try {
            g2(new I2.d(this.f11705s));
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").d(e5, "Failed to initialize AudioManager", new Object[0]);
            g2(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c2(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            runnable.run();
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to run microphone control completion", new Object[0]);
        }
    }

    public static /* synthetic */ void d(WebRTCEngine webRTCEngine, long j5, n nVar, o oVar) {
        if (webRTCEngine.f11679F.get() == j5) {
            webRTCEngine.b2(nVar, oVar);
        }
    }

    private void d0() {
        N n5 = this.f11704r;
        if (n5 != null) {
            n5.x();
            this.f11704r = null;
        }
    }

    private void d2(final boolean z5, String str, final Runnable runnable) {
        I2.d dVar = this.f11675B;
        if (dVar == null) {
            P2.o.g(new Runnable() { // from class: M2.D
                @Override // java.lang.Runnable
                public final void run() {
                    WebRTCEngine.b(WebRTCEngine.this, z5, runnable);
                }
            });
        } else {
            dVar.q(z5, str, new Runnable() { // from class: M2.E
                @Override // java.lang.Runnable
                public final void run() {
                    WebRTCEngine.this.x2(z5);
                }
            }, runnable == null ? null : new Runnable() { // from class: M2.F
                @Override // java.lang.Runnable
                public final void run() {
                    WebRTCEngine.this.c2(runnable);
                }
            });
        }
    }

    public static /* synthetic */ void e(String str, Logging.Severity severity, String str2) {
        String str3 = "Call webRtcLog: " + severity + " " + str2 + " " + P2.f.q(str);
        if (severity == Logging.Severity.LS_ERROR) {
            O8.a.f("WebRTCEngine").b(str3, new Object[0]);
        } else if (severity == Logging.Severity.LS_WARNING) {
            O8.a.f("WebRTCEngine").o(str3, new Object[0]);
        } else {
            O8.a.f("WebRTCEngine").a(str3, new Object[0]);
        }
    }

    private void e0(JavaAudioDeviceModule.Builder builder, s sVar) {
        k T12 = T1();
        builder.setAudioSource(T12.f11742b);
        sVar.Q(T12.f11741a, T12.f11742b, T12.f11743c);
        O8.a.f("WebRTCEngine").o("AudioRecord source=%s, configured=%s, reason=%s, hardwareAEC=%s, hardwareNS=%s, AGC=%s", new Object[]{VodkaNetConfigs.formatAudioRecordSource(T12.f11742b), VodkaNetConfigs.formatAudioRecordSource(T12.f11741a), T12.f11743c, Boolean.valueOf(sVar.u()), Boolean.valueOf(sVar.v()), sVar.m()});
    }

    private void e2(boolean z5, String str, Runnable runnable) {
        if (i1(z5)) {
            d2(z5, str, runnable);
        } else {
            O8.a.f("WebRTCEngine").a("Skip stale mic route update: enabled=%s, reason=%s", new Object[]{Boolean.valueOf(z5), str});
            c2(runnable);
        }
    }

    public static /* synthetic */ void f(RTCStatsReport rTCStatsReport) {
        if (rTCStatsReport == null) {
            return;
        }
        O8.a.f("WebRTCEngine").n("RTCStatsReport: %s", new Object[]{P2.f.q(rTCStatsReport.toString())});
        for (RTCStats rTCStats : rTCStatsReport.getStatsMap().values()) {
            if ("candidate-pair".equals(rTCStats.getType())) {
                Map members = rTCStats.getMembers();
                if ("succeeded".equals(members.get("state"))) {
                    O8.a.f("WebRTCEngine").a("Connected ICE Candidate Pair Stats - Current RTT: %s, Total RTT: %s, Requests Sent: %s, Responses Received: %s", new Object[]{members.get("currentRoundTripTime"), members.get("totalRoundTripTime"), members.get("requestsSent"), members.get("responsesReceived")});
                }
            }
            if ("remote-candidate".equals(rTCStats.getType())) {
                Map members2 = rTCStats.getMembers();
                Object obj = members2.get("ip");
                O8.a.f("WebRTCEngine").a("Remote ICE Candidate - IP: %s, Port: %s, Protocol: %s, Type: %s", new Object[]{P2.f.q(String.valueOf(obj)), members2.get("port"), members2.get("protocol"), members2.get("candidateType")});
            }
        }
    }

    private void f0() {
        u0();
        if (this.f11690d == null) {
            O8.a.f("WebRTCEngine").o("configureSpeakerDetector skipped: audioDeviceModule is null", new Object[0]);
            return;
        }
        int audioFrameSizeMs = this.f11694h.getAudioFrameSizeMs();
        try {
            com.garena.android.vodka.engine.c cVar = new com.garena.android.vodka.engine.c(this.f11690d, this.f11694h.getAudioOpusSampleRate(), this.f11694h.getAudioVadFrameMs(), audioFrameSizeMs, new c());
            this.f11711y = cVar;
            cVar.d(this.f11694h);
        } catch (RuntimeException | UnsatisfiedLinkError e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to configure speaker detector", new Object[0]);
            com.garena.android.vodka.engine.c cVar2 = this.f11711y;
            if (cVar2 != null) {
                cVar2.f();
            }
            this.f11711y = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f1(PeerConnection peerConnection, int i5, String str) {
        int i6 = this.f11689c.get();
        if (peerConnection == this.f11688b && i5 == i6) {
            return true;
        }
        O8.a.f("WebRTCEngine").a("Ignore %s from stale PeerConnection version=%d, activeVersion=%d", new Object[]{str, Integer.valueOf(i5), Integer.valueOf(i6)});
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g1() {
        return h1(this.f11694h);
    }

    public static /* synthetic */ void h(WebRTCEngine webRTCEngine, String str) {
        boolean o12 = webRTCEngine.o1();
        O8.a.f("WebRTCEngine").h("[Route] headset route callback: mic=%s previousRoute=%s", new Object[]{Boolean.valueOf(o12), str});
        webRTCEngine.z2(str);
        webRTCEngine.L1();
        webRTCEngine.K1();
        webRTCEngine.x2(o12);
    }

    private AudioAttributes h0() {
        return new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
    }

    private static boolean h1(VodkaNetConfigs vodkaNetConfigs) {
        return vodkaNetConfigs != null && vodkaNetConfigs.getLogLevel() <= VodkaLogLevel.Debug.getValue();
    }

    private boolean i1(boolean z5) {
        boolean z6;
        synchronized (this.f11676C) {
            z6 = this.f11677D == z5;
        }
        return z6;
    }

    private void i2(boolean z5) {
        synchronized (this.f11676C) {
            this.f11677D = z5;
        }
    }

    public static /* synthetic */ void j(WebRTCEngine webRTCEngine, AtomicInteger atomicInteger, n nVar) {
        webRTCEngine.getClass();
        if (atomicInteger.decrementAndGet() == 0) {
            webRTCEngine.b2(nVar, o.e());
        }
    }

    private void j0(m mVar) {
        Q1(mVar);
        PeerConnection peerConnection = this.f11688b;
        int i5 = this.f11689c.get();
        if (peerConnection == null) {
            O8.a.f("WebRTCEngine").b("PeerConnection is null, cannot create offer", new Object[0]);
            return;
        }
        O8.a.f("WebRTCEngine").a("Creating offer, purpose: %s", new Object[]{mVar});
        try {
            peerConnection.setAudioPlayout(true);
            peerConnection.setAudioRecording(false);
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to set audio playout/recording before offer", new Object[0]);
        }
        MediaConstraints mediaConstraints = new MediaConstraints();
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("IceRestart", "true"));
        try {
            peerConnection.createOffer(new d(peerConnection, i5, mVar), mediaConstraints);
        } catch (RuntimeException e6) {
            O8.a.f("WebRTCEngine").d(e6, "createOffer crashed", new Object[0]);
            I i6 = this.f11698l;
            if (i6 != null) {
                i6.onLocalSdpCreateFailure(e6.getMessage());
            }
        }
    }

    private static synchronized boolean j1() {
        boolean z5;
        String str;
        synchronized (WebRTCEngine.class) {
            if (f11671N && (str = f11672O) != null) {
                z5 = str.contains("WebRTC-Audio-DynamicFec/Enabled");
            }
        }
        return z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j2(SessionDescription sessionDescription, PeerConnection peerConnection, int i5, m mVar) {
        String str;
        WebRTCEngine webRTCEngine;
        if (peerConnection == null) {
            O8.a.f("WebRTCEngine").b("PeerConnection is null, cannot set local SDP", new Object[0]);
            I i6 = this.f11698l;
            if (i6 != null) {
                i6.onLocalSdpSetFailure("PeerConnection is null");
            }
        } else if (f1(peerConnection, i5, "setLocalSdp")) {
            SessionDescription M5 = M(sessionDescription);
            if (M5 == null || (str = M5.description) == null || str.isEmpty()) {
                O8.a.f("WebRTCEngine").b("Local SDP is empty, cannot set local description", new Object[0]);
                I i7 = this.f11698l;
                if (i7 != null) {
                    i7.onLocalSdpSetFailure("Local SDP is empty");
                    return;
                }
                return;
            }
            if (g1()) {
                O8.a.f("WebRTCEngine").a("setLocalSdp after modifyFMTP = : %s", new Object[]{P2.f.q(M5.description)});
            }
            try {
                webRTCEngine = this;
            } catch (RuntimeException e5) {
                e = e5;
                webRTCEngine = this;
            }
            try {
                peerConnection.setLocalDescription(webRTCEngine.new g(peerConnection, i5, mVar, M5), M5);
            } catch (RuntimeException e6) {
                e = e6;
                RuntimeException runtimeException = e;
                O8.a.f("WebRTCEngine").d(runtimeException, "setLocalDescription crashed", new Object[0]);
                I i8 = webRTCEngine.f11698l;
                if (i8 != null) {
                    i8.onLocalSdpSetFailure(runtimeException.getMessage());
                }
            }
        }
    }

    private boolean k1(VodkaNetConfigs vodkaNetConfigs, VodkaNetConfigs vodkaNetConfigs2) {
        return vodkaNetConfigs != null && vodkaNetConfigs2 != null && vodkaNetConfigs.getAudioAecAlg() == vodkaNetConfigs2.getAudioAecAlg() && vodkaNetConfigs.getAudioOpusSampleRate() == vodkaNetConfigs2.getAudioOpusSampleRate() && vodkaNetConfigs.getAudioOpenSLESMode() == vodkaNetConfigs2.getAudioOpenSLESMode() && vodkaNetConfigs.getAudioOpenSLESPerformanceMode() == vodkaNetConfigs2.getAudioOpenSLESPerformanceMode() && vodkaNetConfigs.isAudioTrackAttributeCacheEnable() == vodkaNetConfigs2.isAudioTrackAttributeCacheEnable() && vodkaNetConfigs.getAudioInitialCaptureMuteMs() == vodkaNetConfigs2.getAudioInitialCaptureMuteMs() && vodkaNetConfigs.getAudioRecordSource() == vodkaNetConfigs2.getAudioRecordSource();
    }

    public static /* synthetic */ void l(WebRTCEngine webRTCEngine, n nVar) {
        webRTCEngine.getClass();
        webRTCEngine.b2(nVar, o.e());
    }

    private AudioAttributes l0() {
        return m0(o1());
    }

    private boolean l1() {
        I2.d dVar = this.f11675B;
        if (dVar == null) {
            return false;
        }
        try {
            return dVar.P();
        } catch (Exception e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to query headset route state, keep AEC enabled", new Object[0]);
            return false;
        }
    }

    private void l2(AudioTrack audioTrack, float f5, String str) {
        if (audioTrack == null || audioTrack.isDisposed()) {
            return;
        }
        try {
            audioTrack.setVolume(f5);
        } catch (Exception e5) {
            O8.a.f("WebRTCEngine").d(e5, "Error setting %s", new Object[]{str});
        }
    }

    private AudioAttributes m0(boolean z5) {
        return w2(z5) ? h0() : p0();
    }

    private static boolean m1(float f5) {
        return Float.isNaN(f5) || Float.isInfinite(f5) || f5 < 0.0f || f5 > 10.0f;
    }

    private s n0(VodkaNetConfigs.AudioAecAlg audioAecAlg) {
        s sVar = new s(this.f11694h, audioAecAlg);
        sVar.j(JavaAudioDeviceModule.builder(this.f11705s));
        K(sVar);
        return sVar;
    }

    private static void n2(boolean z5) {
        try {
            nativeSetRtpPacketLoggingEnabled(z5);
        } catch (UnsatisfiedLinkError unused) {
            O8.a.f("WebRTCEngine").o("RTP packet diagnostic logging is unsupported by the native library", new Object[0]);
        }
    }

    private static native void nativeSetRtpPacketLoggingEnabled(boolean z5);

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(PeerConnection peerConnection, int i5, r rVar) {
        if (peerConnection == null) {
            O8.a.f("WebRTCEngine").b("PeerConnection is null, cannot create server answer", new Object[0]);
            if (rVar != null) {
                rVar.a("PeerConnection is null");
                return;
            }
            return;
        }
        if (f1(peerConnection, i5, "createServerAnswer")) {
            try {
                peerConnection.createAnswer(new h(peerConnection, i5, rVar), new MediaConstraints());
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").d(e5, "createAnswer crashed", new Object[0]);
                if (rVar != null) {
                    rVar.a(e5.getMessage());
                }
            }
        }
    }

    private boolean o1() {
        I2.d dVar = this.f11675B;
        return dVar != null && dVar.U();
    }

    private AudioAttributes p0() {
        return new AudioAttributes.Builder().setUsage(2).setContentType(1).build();
    }

    private static boolean p1(String str) {
        return str == null || str.isEmpty();
    }

    private int q0() {
        return Build.VERSION.SDK_INT >= 24 ? 9 : 6;
    }

    private synchronized void s0() {
        AudioSource audioSource = this.f11691e;
        this.f11691e = null;
        if (audioSource == null) {
            return;
        }
        try {
            if (!audioSource.isDisposed()) {
                audioSource.dispose();
            }
        } catch (Exception e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to dispose audioSource", new Object[0]);
        }
    }

    private void s2(I2.d dVar) {
        if (dVar == null) {
            return;
        }
        dVar.q0(new d.InterfaceC0026d() { // from class: M2.C
            @Override // I2.d.InterfaceC0026d
            public final void a(String str) {
                WebRTCEngine.h(WebRTCEngine.this, str);
            }
        });
    }

    private synchronized void t0() {
        AudioTrack audioTrack = this.f11692f;
        this.f11692f = null;
        if (audioTrack == null) {
            return;
        }
        try {
            if (!audioTrack.isDisposed()) {
                audioTrack.setEnabled(false);
                audioTrack.dispose();
            }
        } catch (Exception e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to dispose localAudioTrack", new Object[0]);
        }
    }

    private static boolean t1(PeerConnection.IceConnectionState iceConnectionState) {
        return iceConnectionState == PeerConnection.IceConnectionState.CONNECTED || iceConnectionState == PeerConnection.IceConnectionState.COMPLETED;
    }

    private void u0() {
        com.garena.android.vodka.engine.c cVar = this.f11711y;
        if (cVar != null && !cVar.g()) {
            this.f11711y.f();
        }
        this.f11711y = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean u1(String str) {
        String L02 = L0();
        return !p1(L02) && L02.equals(str);
    }

    private boolean u2(String str, q qVar) {
        return !qVar.f11753c || str.startsWith("track:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        boolean z5;
        while (true) {
            synchronized (this.f11676C) {
                z5 = this.f11677D;
            }
            O(z5, new n() { // from class: M2.w
                @Override // com.garena.android.vodka.engine.WebRTCEngine.n
                public final void a(WebRTCEngine.o oVar) {
                    WebRTCEngine.this.a2(oVar);
                }
            });
            synchronized (this.f11676C) {
                try {
                    if (this.f11677D == z5) {
                        this.f11678E = false;
                        return;
                    }
                    O8.a.f("WebRTCEngine").a("Drain coalesced micControl target: %s -> %s", new Object[]{Boolean.valueOf(z5), Boolean.valueOf(this.f11677D)});
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long w0() {
        try {
            return SystemClock.elapsedRealtime();
        } catch (RuntimeException unused) {
            return System.nanoTime() / 1000000;
        }
    }

    private boolean w2(boolean z5) {
        return !z5;
    }

    private void x0() {
        if (this.f11687a != null) {
            return;
        }
        O8.a.f("WebRTCEngine").a("PeerConnectionFactory was released, recreating it from cached net configs.", new Object[0]);
        d1(this.f11694h);
    }

    private void x1(String str) {
        if (g1()) {
            s sVar = this.f11710x;
            if (sVar == null) {
                O8.a.f("WebRTCEngine").o("Algorithm info (%s): <not initialized>", new Object[]{str});
                return;
            }
            try {
                sVar.R(j1());
                y1(str, this.f11710x.n());
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").p(e5, "Failed to build algorithm info for log, reason=%s", new Object[]{str});
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x2(boolean z5) {
        JavaAudioDeviceModule javaAudioDeviceModule = this.f11690d;
        if (javaAudioDeviceModule == null) {
            return;
        }
        boolean w22 = w2(z5);
        int i5 = w22 ? 1 : 2;
        try {
            O8.a.f("WebRTCEngine").h("[Playout] switchPlayout: mic=%s, isMusic=%s, usage=%s(%d), result=%s", new Object[]{Boolean.valueOf(z5), Boolean.valueOf(w22), Q(i5), Integer.valueOf(i5), Boolean.valueOf(javaAudioDeviceModule.switchPlayout(w22))});
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").p(e5, "Failed to switch playout", new Object[0]);
        }
    }

    private void y0(VodkaNetConfigs vodkaNetConfigs) {
        String S5 = S(vodkaNetConfigs);
        synchronized (WebRTCEngine.class) {
            try {
                if (f11671N) {
                    Logging.Severity X12 = X1(vodkaNetConfigs);
                    if (X12 != f11673P) {
                        O8.a.f("WebRTCEngine").o("PeerConnectionFactory already initialized. Requested AUDIO_WEBRTC_LOG_SEVERITY ignored until process restart. requested=%s, active=%s", new Object[]{X12, f11673P});
                    }
                    if (!f11672O.equals(S5)) {
                        O8.a.f("WebRTCEngine").o("PeerConnectionFactory already initialized. Requested fieldTrials ignored. requested=%s, active=%s", new Object[]{S5, f11672O});
                    }
                    return;
                }
                Loggable loggable = new Loggable() { // from class: M2.z
                    public final void onLogMessage(String str, Logging.Severity severity, String str2) {
                        WebRTCEngine.e(str, severity, str2);
                    }
                };
                Logging.Severity X13 = X1(vodkaNetConfigs);
                PeerConnectionFactory.initialize(PeerConnectionFactory.InitializationOptions.builder(this.f11705s).setEnableInternalTracer(false).setFieldTrials(S5).setInjectableLogger(loggable, X13).createInitializationOptions());
                f11671N = true;
                f11672O = S5;
                f11673P = X13;
                O8.a.f("WebRTCEngine").a("PeerConnectionFactory initialized, fieldTrials=%s, webRtcLogSeverity=%s", new Object[]{S5, X13});
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void y1(String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            O8.a.f("WebRTCEngine").o("Algorithm info (%s): <empty>", new Object[]{str});
            return;
        }
        O8.a.f("WebRTCEngine").a("Algorithm info (%s) begin", new Object[]{str});
        for (String str3 : str2.split("\\r?\\n")) {
            O8.a.f("WebRTCEngine").a("Algorithm info | %s", new Object[]{str3});
        }
        O8.a.f("WebRTCEngine").a("Algorithm info (%s) end", new Object[]{str});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y2() {
        z2(AbstractC0266a.c(this.f11675B));
    }

    private void z0(PeerConnection peerConnection) {
        VodkaNetConfigs vodkaNetConfigs;
        int audioInitialRemoteSpeakingCount;
        if (peerConnection == null || (vodkaNetConfigs = this.f11694h) == null) {
            return;
        }
        audioInitialRemoteSpeakingCount = vodkaNetConfigs.getAudioInitialRemoteSpeakingCount();
        int i5 = 0;
        while (true) {
            if (i5 >= audioInitialRemoteSpeakingCount) {
                break;
            }
            if (this.f11701o || this.f11700n || this.f11688b != peerConnection) {
                break;
            }
            try {
                RtpTransceiver addTransceiver = peerConnection.addTransceiver(MediaStreamTrack.MediaType.MEDIA_TYPE_AUDIO, new RtpTransceiver.RtpTransceiverInit(RtpTransceiver.RtpTransceiverDirection.RECV_ONLY));
                if (addTransceiver == null) {
                    O8.a.f("WebRTCEngine").o("Failed to create downlink audio track %d/%d", new Object[]{Integer.valueOf(i5 + 1), Integer.valueOf(audioInitialRemoteSpeakingCount)});
                    break;
                } else {
                    Z1(addTransceiver, false);
                    i5++;
                }
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").p(e5, "Failed to add downlink audio track %d/%d", new Object[]{Integer.valueOf(i5 + 1), Integer.valueOf(audioInitialRemoteSpeakingCount)});
            }
        }
        O8.a.f("WebRTCEngine").o("Abort downlink track setup at %d/%d: connection no longer current", new Object[]{Integer.valueOf(i5 + 1), Integer.valueOf(audioInitialRemoteSpeakingCount)});
        return;
        O8.a.f("WebRTCEngine").a("Configured %d downlink audio track(s)", new Object[]{Integer.valueOf(audioInitialRemoteSpeakingCount)});
    }

    private void z2(String str) {
        s sVar;
        JavaAudioDeviceModule javaAudioDeviceModule;
        VodkaNetConfigs vodkaNetConfigs = this.f11694h;
        if (vodkaNetConfigs == null || !vodkaNetConfigs.isAudioAec3LocalDelayCacheEnable() || (sVar = this.f11710x) == null || !sVar.x() || str == null || str.isEmpty() || (javaAudioDeviceModule = this.f11690d) == null) {
            return;
        }
        try {
            int aec3StableDelayBlocks = javaAudioDeviceModule.getAec3StableDelayBlocks();
            if (aec3StableDelayBlocks < 0) {
                return;
            }
            AbstractC0266a.d(this.f11705s, str, aec3StableDelayBlocks);
            O8.a.f("WebRTCEngine").a("AEC3 stable delay %d blocks cached for route=%s", new Object[]{Integer.valueOf(aec3StableDelayBlocks), str});
        } catch (RuntimeException | UnsatisfiedLinkError e5) {
            O8.a.f("WebRTCEngine").p(e5, "getAec3StableDelayBlocks failed", new Object[0]);
        }
    }

    public void B2(int i5) {
        C0277l c0277l = this.f11703q;
        if (c0277l != null) {
            c0277l.d(i5);
        }
    }

    public String C0() {
        s sVar = this.f11710x;
        if (sVar == null) {
            O8.a.f("WebRTCEngine").o("Algorithm info (getAlgorithmInfo): <not initialized>", new Object[0]);
            return "Algorithm info is not initialized.";
        }
        String n5 = sVar.n();
        y1("getAlgorithmInfo", n5);
        return n5;
    }

    public void C1(VodkaNetConfigs vodkaNetConfigs) {
        this.f11695i = 1.0f;
        B1(vodkaNetConfigs);
    }

    public boolean C2(String str, String str2, String str3, final InterfaceC0788d interfaceC0788d) {
        return this.f11712z.p(str, str2, str3, interfaceC0788d == null ? null : new InterfaceC0788d() { // from class: M2.A
            @Override // com.garena.android.vodka.InterfaceC0788d
            public final void a(InterfaceC0788d.a aVar, String str4) {
                P2.o.f(new Runnable() { // from class: M2.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC0788d.this.a(aVar, str4);
                    }
                });
            }
        });
    }

    public long D0() {
        VodkaNetConfigs vodkaNetConfigs = this.f11694h;
        int eventReportInternal = (vodkaNetConfigs == null || vodkaNetConfigs.getEventReportInternal() <= 0) ? 8000 : this.f11694h.getEventReportInternal();
        O8.a.f("WebRTCEngine").a("Audio quality upload interval: %d ms", new Object[]{Integer.valueOf(eventReportInternal)});
        return eventReportInternal;
    }

    public void D1() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f11685L = false;
        this.f11686M = false;
        this.f11683J = 0L;
        this.f11684K = 0;
        I2.d dVar = this.f11675B;
        if (dVar != null) {
            try {
                dVar.c0();
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").p(e5, "Failed to cleanup channel audio route", new Object[0]);
            }
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        O8.a.f("WebRTCEngine").h("[CleanupTiming] audioManager.onChannelLeft took %d ms", new Object[]{Long.valueOf(elapsedRealtime2 - elapsedRealtime)});
        c0();
        O8.a.f("WebRTCEngine").h("[CleanupTiming] closePeerConnectionOnly(incl lock wait) took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime2)});
        this.f11697k.clear();
        O8.a.f("WebRTCEngine").h("[CleanupTiming] onChannelLeft total took %d ms", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime)});
    }

    public long E0() {
        N n5 = this.f11704r;
        if (n5 != null) {
            return n5.g();
        }
        return 0L;
    }

    public void E1(VodkaNetConfigs vodkaNetConfigs, boolean z5, n nVar) {
        B1(vodkaNetConfigs);
        if (z5) {
            z1(true, nVar);
        }
    }

    public long F0() {
        N n5 = this.f11704r;
        if (n5 != null) {
            return n5.h();
        }
        return 0L;
    }

    public void F1() {
        if (this.f11683J <= 0) {
            this.f11683J = System.currentTimeMillis();
        }
        this.f11686M = true;
        this.f11684K++;
    }

    public double G0() {
        double d5 = 0.0d;
        if (this.f11709w.isEmpty()) {
            return 0.0d;
        }
        Iterator it = this.f11709w.values().iterator();
        while (it.hasNext()) {
            d5 += ((C0270e) it.next()).h();
        }
        return d5 / this.f11709w.size();
    }

    public void G1(VodkaNetConfigs vodkaNetConfigs, String str, String str2, String str3, String str4, String str5, String str6) {
        b1(vodkaNetConfigs, str, str2, str3, str4, str5, str6);
    }

    public void H(IceCandidate iceCandidate) {
        String str;
        int i5 = 0;
        if (this.f11700n) {
            O8.a.f("WebRTCEngine").o("Channel is leaving, drop ICE candidate to avoid teardown deadlock", new Object[0]);
            return;
        }
        if (iceCandidate == null || (str = iceCandidate.sdp) == null || str.isEmpty()) {
            O8.a.f("WebRTCEngine").o("Invalid ICE candidate, skip add", new Object[0]);
            return;
        }
        if (this.f11688b == null) {
            O8.a.f("WebRTCEngine").b("PeerConnection is null, cannot add ICE candidate", new Object[0]);
            return;
        }
        try {
            this.f11688b.addIceCandidate(iceCandidate);
            Matcher matcher = Pattern.compile("candidate:\\d+ \\d+ \\w+ \\d+ (\\d+\\.\\d+\\.\\d+\\.\\d+) (\\d+) typ (\\w+)").matcher(iceCandidate.sdp);
            if (matcher.find()) {
                String group = matcher.group(1);
                String group2 = matcher.group(2);
                O8.a.f("WebRTCEngine").a("Parsed ICE Candidate - IP: %s, Port: %s, Type: %s", new Object[]{P2.f.q(group), group2, matcher.group(3)});
                if (group2 != null) {
                    try {
                        i5 = Integer.parseInt(group2);
                    } catch (NumberFormatException e5) {
                        O8.a.f("WebRTCEngine").d(e5, "Failed to parse port number: %s", new Object[]{group2});
                    }
                }
                N n5 = this.f11704r;
                if (n5 != null) {
                    n5.z(group, i5);
                }
            }
        } catch (RuntimeException e6) {
            O8.a.f("WebRTCEngine").p(e6, "Failed to add ICE candidate", new Object[0]);
        }
    }

    public void H1(O2.a aVar) {
        C0268c c0268c = this.f11702p;
        if (c0268c != null) {
            c0268c.b(aVar);
        }
    }

    public N2.b I0() {
        return this.f11707u;
    }

    public float K0() {
        N n5 = this.f11704r;
        if (n5 == null) {
            return 0.0f;
        }
        return n5.j();
    }

    public synchronized void K1() {
        s sVar;
        AudioSource audioSource;
        VodkaNetConfigs vodkaNetConfigs = this.f11694h;
        if (vodkaNetConfigs != null && vodkaNetConfigs.isAudioAec3LocalDelayCacheEnable() && (sVar = this.f11710x) != null && this.f11687a != null) {
            if (sVar.x()) {
                String p5 = this.f11710x.p();
                K(this.f11710x);
                if (Objects.equals(p5, this.f11710x.p())) {
                    return;
                }
                if (!o1() || (audioSource = this.f11691e) == null) {
                    O8.a.f("WebRTCEngine").a("AEC3 delay.default_delay updated for route; AudioSource not active yet", new Object[0]);
                    return;
                }
                try {
                    audioSource.updateConstraints(this.f11710x.g(this.f11712z));
                    O8.a.f("WebRTCEngine").a("AudioSource constraints updated for AEC3 local delay cache", new Object[0]);
                } catch (RuntimeException e5) {
                    O8.a.f("WebRTCEngine").p(e5, "Failed to update AudioSource constraints for AEC3 delay cache", new Object[0]);
                }
            }
        }
    }

    public synchronized void L1() {
        if (this.f11687a != null && this.f11710x != null) {
            VodkaNetConfigs.AudioAecAlg S12 = S1();
            if (this.f11710x.o() == S12) {
                return;
            }
            try {
                s n02 = n0(S12);
                boolean o12 = o1();
                MediaConstraints g5 = n02.g(this.f11712z);
                O8.a.f("WebRTCEngine").a("Headset route AEC policy changed at runtime. old=%s, new=%s, micEnabled=%s, connected=%s", new Object[]{this.f11710x.o(), S12, Boolean.valueOf(o12), Boolean.valueOf(s1())});
                if (o12) {
                    AudioSource audioSource = this.f11691e;
                    if (audioSource != null) {
                        try {
                            audioSource.updateConstraints(g5);
                            O8.a.f("WebRTCEngine").a("AudioSource constraints updated for current route", new Object[0]);
                        } catch (RuntimeException e5) {
                            O8.a.f("WebRTCEngine").p(e5, "Failed to update AudioSource constraints", new Object[0]);
                        }
                    } else {
                        O8.a.f("WebRTCEngine").o("AudioSource is null while microphone is enabled; skip route-based AEC refresh", new Object[0]);
                    }
                }
                this.f11710x = n02;
                x1("refreshAudioProcessingForCurrentRoute");
                f0();
                R1();
            } catch (RuntimeException | UnsatisfiedLinkError e6) {
                O8.a.f("WebRTCEngine").p(e6, "Failed to refresh audio processing for current route", new Object[0]);
            }
        }
    }

    public String M0() {
        l lVar = this.f11706t;
        String str = lVar != null ? lVar.get() : "";
        return str != null ? str : "";
    }

    public VodkaNetConfigs N0() {
        return this.f11694h;
    }

    public boolean O1() {
        N2.b bVar = this.f11707u;
        if (bVar == null || !bVar.d()) {
            return false;
        }
        bVar.h(M0(), U0(), V0(), this.f11684K, this.f11683J > 0 ? System.currentTimeMillis() - this.f11683J : 0L, this.f11686M, VodkaConnectState.FAILED);
        return true;
    }

    public float P0() {
        N n5 = this.f11704r;
        if (n5 == null) {
            return 0.0f;
        }
        return n5.m();
    }

    public double R0() {
        double d5 = 0.0d;
        if (this.f11709w.isEmpty()) {
            return 0.0d;
        }
        Iterator it = this.f11709w.values().iterator();
        while (it.hasNext()) {
            d5 += ((C0270e) it.next()).i();
        }
        return d5 / this.f11709w.size();
    }

    public boolean U() {
        return this.f11712z.e();
    }

    public String U0() {
        N n5 = this.f11704r;
        return n5 != null ? n5.n() : "";
    }

    public int V0() {
        N n5 = this.f11704r;
        if (n5 != null) {
            return n5.o();
        }
        return 0;
    }

    public void W() {
        C0277l c0277l = this.f11703q;
        if (c0277l == null) {
            return;
        }
        c0277l.b(new RTCStatsCollectorCallback() { // from class: M2.G
            public final void onStatsDelivered(RTCStatsReport rTCStatsReport) {
                WebRTCEngine.f(rTCStatsReport);
            }
        });
    }

    public void W0(String str, r rVar) {
        if (this.f11700n) {
            O8.a.f("WebRTCEngine").o("Channel is leaving, drop remote answer to avoid teardown deadlock", new Object[0]);
            if (rVar != null) {
                rVar.a("Channel is leaving");
                return;
            }
            return;
        }
        PeerConnection peerConnection = this.f11688b;
        int i5 = this.f11689c.get();
        if (peerConnection == null) {
            O8.a.f("WebRTCEngine").b("PeerConnection is null, cannot handle remote answer", new Object[0]);
            if (rVar != null) {
                rVar.a("PeerConnection is null");
                return;
            }
            return;
        }
        if (str == null || str.isEmpty()) {
            O8.a.f("WebRTCEngine").b("Remote answer SDP is empty", new Object[0]);
            if (rVar != null) {
                rVar.a("Remote answer SDP is empty");
                return;
            }
            return;
        }
        if (g1()) {
            O8.a.f("WebRTCEngine").a("[SdpExtmap Remote ANSWER] %s", new Object[]{P2.j.j(str)});
        }
        try {
            peerConnection.setRemoteDescription(new e(peerConnection, i5, rVar), new SessionDescription(SessionDescription.Type.ANSWER, str));
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").d(e5, "setRemoteDescription(answer) crashed", new Object[0]);
            if (rVar != null) {
                rVar.a(e5.getMessage());
            }
        }
    }

    public void X0(String str, r rVar) {
        if (this.f11700n) {
            O8.a.f("WebRTCEngine").o("Channel is leaving, drop server offer to avoid teardown deadlock", new Object[0]);
            if (rVar != null) {
                rVar.a("Channel is leaving");
                return;
            }
            return;
        }
        PeerConnection peerConnection = this.f11688b;
        int i5 = this.f11689c.get();
        if (peerConnection == null) {
            O8.a.f("WebRTCEngine").b("PeerConnection is null, cannot handle server offer", new Object[0]);
            if (rVar != null) {
                rVar.a("PeerConnection is null");
                return;
            }
            return;
        }
        if (str == null || str.isEmpty()) {
            O8.a.f("WebRTCEngine").b("Server offer SDP is empty", new Object[0]);
            if (rVar != null) {
                rVar.a("Server offer SDP is empty");
                return;
            }
            return;
        }
        if (g1()) {
            O8.a.f("WebRTCEngine").a("[SdpExtmap Remote OFFER] %s", new Object[]{P2.j.j(str)});
        }
        try {
            peerConnection.setRemoteDescription(new f(peerConnection, i5, rVar), new SessionDescription(SessionDescription.Type.OFFER, str));
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").d(e5, "setRemoteDescription(offer) crashed", new Object[0]);
            if (rVar != null) {
                rVar.a(e5.getMessage());
            }
        }
    }

    public void Y1() {
        j0(m.ICE_RESTART);
    }

    public void a0(String str) {
        q qVar;
        if (p1(str) || (qVar = (q) this.f11697k.remove(str)) == null) {
            return;
        }
        qVar.f11751a.clear();
    }

    public void c0() {
        this.f11701o = true;
        b0(false);
    }

    public synchronized void d1(VodkaNetConfigs vodkaNetConfigs) {
        try {
            if (h1(vodkaNetConfigs)) {
                O8.a.a("initializePeerConnectionFactory %s", new Object[]{P2.f.q(vodkaNetConfigs.toString())});
            }
            if (this.f11687a != null && k1(this.f11694h, vodkaNetConfigs)) {
                O8.a.f("WebRTCEngine").h("initializePeerConnectionFactory: factory reused (audio configs unchanged)", new Object[0]);
                this.f11694h = vodkaNetConfigs;
                P(vodkaNetConfigs);
                J1();
                D2(vodkaNetConfigs);
                x1("initializePeerConnectionFactory[reuse]");
                return;
            }
            X();
            this.f11694h = vodkaNetConfigs;
            try {
                y0(vodkaNetConfigs);
                P(vodkaNetConfigs);
                JavaAudioDeviceModule.Builder builder = JavaAudioDeviceModule.builder(this.f11705s);
                AudioAttributes l02 = l0();
                builder.setAudioAttributes(l02);
                boolean isAudioTrackAttributeCacheEnable = this.f11694h.isAudioTrackAttributeCacheEnable();
                builder.setAudioTrackAttributeCacheEnabled(isAudioTrackAttributeCacheEnable);
                O8.a.f("WebRTCEngine").a("Dual WebRtcAudioTrack output enable=%s", new Object[]{Boolean.valueOf(isAudioTrackAttributeCacheEnable)});
                O8.a.f("WebRTCEngine").o("AudioTrack usage=%s(%d)", new Object[]{Q(l02.getUsage()), Integer.valueOf(l02.getUsage())});
                builder.setAudioRecordStateCallback(new a());
                builder.setAudioRecordErrorCallback(new b());
                builder.setSampleRate(this.f11694h.getAudioOpusSampleRate()).setUseStereoOutput(false).setUseStereoInput(false);
                int audioOpenSLESMode = this.f11694h.getAudioOpenSLESMode();
                if (audioOpenSLESMode > 0) {
                    int audioOpenSLESPerformanceMode = this.f11694h.getAudioOpenSLESPerformanceMode();
                    builder.setOpenSLESMode(audioOpenSLESMode).setOpenSLESPerformanceMode(audioOpenSLESPerformanceMode);
                    O8.a.f("WebRTCEngine").a("OpenSL ES mode=%d, performanceMode=%s", new Object[]{Integer.valueOf(audioOpenSLESMode), VodkaNetConfigs.formatAudioOpenSLESPerformanceMode(audioOpenSLESPerformanceMode)});
                }
                VodkaNetConfigs.AudioAecAlg S12 = S1();
                O8.a.f("WebRTCEngine").o("Initialize audio processing, configuredAecAlg=%s, resolvedAecAlg=%s", new Object[]{this.f11694h.getAudioAecAlg(), S12});
                s sVar = new s(vodkaNetConfigs, S12);
                this.f11710x = sVar;
                try {
                    sVar.j(builder);
                    K(this.f11710x);
                    e0(builder, this.f11710x);
                    int audioInitialCaptureMuteMs = vodkaNetConfigs.getAudioInitialCaptureMuteMs();
                    builder.setInitialCaptureMuteMs(audioInitialCaptureMuteMs);
                    if (audioInitialCaptureMuteMs > 0) {
                        O8.a.f("WebRTCEngine").o("Initial capture mute enabled: silence first %d ms to mask mic-on pop", new Object[]{Integer.valueOf(audioInitialCaptureMuteMs)});
                    }
                    try {
                        this.f11690d = builder.createAudioDeviceModule();
                        this.f11687a = PeerConnectionFactory.builder().setAudioDeviceModule(this.f11690d).createPeerConnectionFactory();
                        this.f11702p = new C0268c(this.f11705s, this.f11690d, vodkaNetConfigs);
                        x1("initializePeerConnectionFactory");
                    } catch (RuntimeException | UnsatisfiedLinkError e5) {
                        O8.a.f("WebRTCEngine").d(e5, "Failed to create PeerConnectionFactory", new Object[0]);
                        this.f11690d = null;
                        this.f11687a = null;
                    }
                } catch (RuntimeException | UnsatisfiedLinkError e6) {
                    O8.a.f("WebRTCEngine").d(e6, "Failed to configure audio processing", new Object[0]);
                    this.f11710x = null;
                }
            } catch (RuntimeException | UnsatisfiedLinkError e7) {
                O8.a.f("WebRTCEngine").d(e7, "Failed to initialize PeerConnectionFactory globals", new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean e1() {
        return this.f11675B != null;
    }

    public void f2(j jVar) {
        this.f11681H = jVar;
    }

    public void g0() {
        if (this.f11688b == null) {
            O8.a.f("WebRTCEngine").b("PeerConnection is null, cannot create offer", new Object[0]);
            return;
        }
        DataChannel.Init init = new DataChannel.Init();
        init.ordered = false;
        init.maxRetransmits = 0;
        try {
            DataChannel createDataChannel = this.f11688b.createDataChannel("dataChannel", init);
            if (createDataChannel == null) {
                O8.a.f("WebRTCEngine").b("Failed to create data channel", new Object[0]);
                return;
            }
            C0270e c0270e = new C0270e(createDataChannel, this, this.f11708v, this.f11694h.getAudioDataChannelPingIntervalMs());
            c0270e.n();
            this.f11709w.put("dataChannel", c0270e);
        } catch (RuntimeException e5) {
            O8.a.f("WebRTCEngine").d(e5, "Failed to create data channel", new Object[0]);
        }
    }

    void g2(I2.d dVar) {
        this.f11675B = dVar;
        s2(dVar);
    }

    public void h2(l lVar) {
        this.f11706t = lVar;
    }

    public void i0() {
        j0(m.DEFAULT);
    }

    public synchronized void k0() {
        synchronized (this) {
            Q1(m.DEFAULT);
            M1();
            x0();
            if (this.f11687a == null) {
                O8.a.f("WebRTCEngine").b("PeerConnectionFactory is null, cannot create PeerConnection", new Object[0]);
                return;
            }
            if (this.f11702p != null) {
                InterfaceC0272g interfaceC0272g = this.f11708v;
                if (interfaceC0272g == null || !interfaceC0272g.isReportEnabled()) {
                    O8.a.f("WebRTCEngine").a("Audio reporting is disabled.", new Object[0]);
                } else {
                    O8.a.f("WebRTCEngine").a("Audio reporting is enabled. Initializing AudioStreamProcessor.", new Object[0]);
                    this.f11702p.d();
                }
            } else {
                O8.a.f("WebRTCEngine").o("AudioStreamProcessor is null, cannot initialize.", new Object[0]);
            }
            PeerConnection.RTCConfiguration rTCConfiguration = new PeerConnection.RTCConfiguration(new ArrayList());
            rTCConfiguration.sdpSemantics = PeerConnection.SdpSemantics.UNIFIED_PLAN;
            rTCConfiguration.bundlePolicy = U1(this.f11694h);
            rTCConfiguration.continualGatheringPolicy = this.f11694h.getAudioIceContinualGatheringPolicy() == 0 ? PeerConnection.ContinualGatheringPolicy.GATHER_ONCE : PeerConnection.ContinualGatheringPolicy.GATHER_CONTINUALLY;
            rTCConfiguration.audioJitterBufferFastAccelerate = this.f11694h.isAudioJitterBufferFastAccelerate();
            rTCConfiguration.enableDscp = true;
            rTCConfiguration.iceTransportsType = PeerConnection.IceTransportsType.ALL;
            rTCConfiguration.audioJitterBufferMaxPackets = this.f11694h.getAudioJitterBufferMaxPackets();
            rTCConfiguration.audioJitterBufferMinDelayMs = this.f11694h.getAudioJitterBufferMinDelayMs();
            rTCConfiguration.audioJitterBufferMaxDelayMs = this.f11694h.getAudioJitterBufferMaxDelayMs();
            rTCConfiguration.tcpCandidatePolicy = PeerConnection.TcpCandidatePolicy.DISABLED;
            rTCConfiguration.candidateNetworkPolicy = this.f11694h.getAudioIceCandidateNetworkPolicy() == 1 ? PeerConnection.CandidateNetworkPolicy.LOW_COST : PeerConnection.CandidateNetworkPolicy.ALL;
            N(rTCConfiguration, this.f11694h);
            NetEqConfig.setPostponeDecodingLevel(this.f11694h.getAudioJitterBufferPostponeDecodeLevel());
            this.f11700n = false;
            this.f11701o = false;
            try {
                this.f11688b = this.f11687a.createPeerConnection(rTCConfiguration, new p(this.f11689c.incrementAndGet()));
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").d(e5, "PeerConnection create crashed", new Object[0]);
                this.f11688b = null;
            }
            if (this.f11688b == null) {
                O8.a.f("WebRTCEngine").b("Failed to create PeerConnection", new Object[0]);
                I i5 = this.f11698l;
                if (i5 != null) {
                    i5.onLocalSdpCreateFailure("PeerConnection create failed");
                }
                return;
            }
            O8.a.f("WebRTCEngine").a("PeerConnection created: %s", new Object[]{this.f11688b});
            O8.a.f("WebRTCEngine").h("%s stage=%s event=peer_connection_created ts_ms=%d", new Object[]{"[JoinTiming]", this.f11682I, Long.valueOf(w0())});
            try {
                RtpTransceiver addTransceiver = this.f11688b.addTransceiver(MediaStreamTrack.MediaType.MEDIA_TYPE_AUDIO, new RtpTransceiver.RtpTransceiverInit(RtpTransceiver.RtpTransceiverDirection.SEND_ONLY));
                this.f11693g = addTransceiver;
                Z1(addTransceiver, true);
            } catch (RuntimeException e6) {
                O8.a.f("WebRTCEngine").p(e6, "Failed to add initial audio transceiver", new Object[0]);
                this.f11693g = null;
            }
            z0(this.f11688b);
            VodkaNetConfigs vodkaNetConfigs = this.f11694h;
            this.f11703q = new C0277l(this.f11688b, vodkaNetConfigs != null ? vodkaNetConfigs.getStatsSkipMemberThreshold() : 0);
            this.f11704r = new N(this.f11703q, this, this.f11675B);
            f0();
        }
    }

    public void k2(InterfaceC0272g interfaceC0272g) {
        this.f11708v = interfaceC0272g;
    }

    public void m2(I i5) {
        this.f11698l = i5;
    }

    public boolean n1() {
        return s1() && o1();
    }

    public void o2(boolean z5) {
        this.f11696j = z5;
        L(z5);
    }

    public void p2(String str, float f5) {
        if (p1(str)) {
            O8.a.f("WebRTCEngine").o("Cannot set user volume because userId is empty", new Object[0]);
            return;
        }
        if (m1(f5)) {
            O8.a.f("WebRTCEngine").o("Invalid user volume for %s: %s", new Object[]{str, Float.valueOf(f5)});
            return;
        }
        q O02 = O0(str);
        O02.f11752b = f5;
        O02.f11753c = true;
        if (O02.f11751a.isEmpty()) {
            O8.a.f("WebRTCEngine").a("No remote audio track found for userId: %s", new Object[]{str});
            return;
        }
        Iterator it = O02.f11751a.iterator();
        while (it.hasNext()) {
            l2((AudioTrack) it.next(), H0(O02), "user audio volume");
        }
    }

    public boolean q1() {
        return this.f11712z.j();
    }

    public void q2(boolean z5) {
        this.f11686M = z5;
    }

    public boolean r0() {
        return this.f11712z.g();
    }

    public boolean r1() {
        return this.f11712z.k();
    }

    public void r2(float f5) {
        if (m1(f5)) {
            O8.a.f("WebRTCEngine").o("Invalid remote audio volume: %s", new Object[]{Float.valueOf(f5)});
            return;
        }
        O8.a.f("WebRTCEngine").a("Setting remote audio volume to: %f", new Object[]{Float.valueOf(f5)});
        this.f11695i = f5;
        for (q qVar : this.f11697k.values()) {
            Iterator it = qVar.f11751a.iterator();
            while (it.hasNext()) {
                l2((AudioTrack) it.next(), H0(qVar), "remote audio volume");
            }
        }
    }

    public boolean s1() {
        return t1(J0());
    }

    public boolean t2() {
        VodkaNetConfigs vodkaNetConfigs = this.f11694h;
        if (vodkaNetConfigs != null && !vodkaNetConfigs.isEventReportEnable()) {
            return false;
        }
        if (v2()) {
            return true;
        }
        InterfaceC0272g interfaceC0272g = this.f11708v;
        return interfaceC0272g != null && interfaceC0272g.isEventReportEnabled();
    }

    public boolean v1() {
        com.garena.android.vodka.engine.c cVar = this.f11711y;
        return cVar != null && cVar.h();
    }

    public boolean v2() {
        N2.b bVar = this.f11707u;
        return bVar != null && bVar.d();
    }

    public boolean w1() {
        return this.f11696j;
    }

    public void z1(boolean z5, n nVar) {
        boolean A22 = A2(z5, nVar);
        V();
        I2.d dVar = this.f11675B;
        if (dVar != null) {
            try {
                dVar.r0(z5);
            } catch (RuntimeException e5) {
                O8.a.f("WebRTCEngine").p(e5, "Failed to update microphone flag", new Object[0]);
            }
        }
        if (A22) {
            P2.o.g(new Runnable() { // from class: M2.B
                @Override // java.lang.Runnable
                public final void run() {
                    WebRTCEngine.this.v0();
                }
            });
        } else {
            O8.a.f("WebRTCEngine").a("micControl(%s) coalesced while previous update is running", new Object[]{Boolean.valueOf(z5)});
        }
    }
}
