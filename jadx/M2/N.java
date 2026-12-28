package M2;

import com.garena.android.vodka.engine.WebRTCEngine;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.webrtc.RTCStats;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RTCStatsReport;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class N {

    /* renamed from: m, reason: collision with root package name */
    private static final a f1330m = new a(null);

    /* renamed from: n, reason: collision with root package name */
    private static final String[] f1331n = {"unknown", "unknown"};

    /* renamed from: a, reason: collision with root package name */
    private final C0277l f1332a;

    /* renamed from: b, reason: collision with root package name */
    private final WebRTCEngine f1333b;

    /* renamed from: c, reason: collision with root package name */
    private final I2.d f1334c;

    /* renamed from: d, reason: collision with root package name */
    private ScheduledFuture f1335d;

    /* renamed from: e, reason: collision with root package name */
    private long f1336e;

    /* renamed from: f, reason: collision with root package name */
    private float f1337f;

    /* renamed from: g, reason: collision with root package name */
    private double f1338g;

    /* renamed from: i, reason: collision with root package name */
    private volatile int f1340i;

    /* renamed from: j, reason: collision with root package name */
    private volatile long f1341j;

    /* renamed from: k, reason: collision with root package name */
    private volatile long f1342k;

    /* renamed from: h, reason: collision with root package name */
    private volatile String f1339h = "";

    /* renamed from: l, reason: collision with root package name */
    private final RTCStatsCollectorCallback f1343l = new RTCStatsCollectorCallback() { // from class: M2.J
        public final void onStatsDelivered(RTCStatsReport rTCStatsReport) {
            N.w(N.this, rTCStatsReport);
        }
    };

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public N(C0277l c0277l, WebRTCEngine webRTCEngine, I2.d dVar) {
        this.f1332a = c0277l;
        this.f1333b = webRTCEngine;
        this.f1334c = dVar;
    }

    private final String e(long j5, long j6) {
        if (j6 <= 0) {
            return "n/a";
        }
        double d5 = j5 / j6;
        G7.G g5 = G7.G.a;
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d5)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String[] f() {
        String[] y5;
        String str;
        String str2;
        try {
            I2.d dVar = this.f1334c;
            if (dVar != null) {
                y5 = dVar.B();
                if (y5 == null) {
                }
                if (y5.length >= 2 && (str = y5[0]) != null && str.length() != 0 && (str2 = y5[1]) != null && str2.length() != 0) {
                    return y5;
                }
                return y();
            }
            y5 = y();
            if (y5.length >= 2) {
                return y5;
            }
            return y();
        } catch (Exception e5) {
            O8.a.i(e5, "Failed to query audio route info", new Object[0]);
            return y();
        }
    }

    private final double i(RTCStats rTCStats, String str) {
        Double o5;
        Object obj = rTCStats.getMembers().get(str);
        double doubleValue = obj instanceof Double ? ((Number) obj).doubleValue() : obj instanceof Float ? ((Number) obj).floatValue() : obj instanceof BigInteger ? ((BigInteger) obj).doubleValue() : obj instanceof Long ? ((Number) obj).longValue() : obj instanceof Integer ? ((Number) obj).intValue() : (!(obj instanceof String) || (o5 = StringsKt.o((String) obj)) == null) ? 0.0d : o5.doubleValue();
        if (doubleValue < 0.001d) {
            return 0.0d;
        }
        return doubleValue;
    }

    private final long k(RTCStats rTCStats, String str) {
        Long r5;
        Object obj = rTCStats.getMembers().get(str);
        if (obj instanceof BigInteger) {
            return ((BigInteger) obj).longValue();
        }
        if (obj instanceof Long) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String) || (r5 = StringsKt.r((String) obj)) == null) {
            return 0L;
        }
        return r5.longValue();
    }

    private final long l() {
        if (this.f1336e <= 0) {
            return 0L;
        }
        return (System.currentTimeMillis() - this.f1336e) / 1000;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void p(RTCStatsReport rTCStatsReport) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f1338g = 0.0d;
        long j5 = 0;
        double d5 = 0.0d;
        double d6 = 0.0d;
        double d7 = 0.0d;
        double d8 = 0.0d;
        double d9 = 0.0d;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        long j10 = 0;
        long j11 = 0;
        for (RTCStats rTCStats : rTCStatsReport.getStatsMap().values()) {
            String type = rTCStats.getType();
            if (type != null) {
                switch (type.hashCode()) {
                    case -994679270:
                        if (type.equals("inbound-rtp")) {
                            Intrinsics.c(rTCStats);
                            j7 = k(rTCStats, "packetsReceived");
                            j5 = k(rTCStats, "packetsLost");
                            this.f1338g = i(rTCStats, "jitter");
                            double i5 = i(rTCStats, "totalPlayoutDelay");
                            double i6 = i(rTCStats, "jitterBufferDelay");
                            j11 = k(rTCStats, "headerBytesReceived");
                            j6 += k(rTCStats, "bytesReceived");
                            d9 = i5;
                            d5 = i6;
                            break;
                        } else {
                            break;
                        }
                    case -960999236:
                        if (type.equals("remote-candidate")) {
                            Object obj = rTCStats.getMembers().get("address");
                            String str = obj instanceof String ? (String) obj : null;
                            if (str == null) {
                                str = "";
                            }
                            Object obj2 = rTCStats.getMembers().get("port");
                            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                            z(str, num != null ? num.intValue() : 0);
                            break;
                        } else {
                            break;
                        }
                    case -819060207:
                        if (type.equals("outbound-rtp")) {
                            Intrinsics.c(rTCStats);
                            j8 = k(rTCStats, "packetsSent");
                            j9 = k(rTCStats, "retransmittedPacketsSent");
                            double i7 = i(rTCStats, "totalPacketSendDelay");
                            j10 = k(rTCStats, "headerBytesSent");
                            d8 = i7;
                            this.f1341j = k(rTCStats, "bytesSent");
                            break;
                        } else {
                            break;
                        }
                    case -296012013:
                        if (type.equals("remote-inbound-rtp")) {
                            Intrinsics.c(rTCStats);
                            k(rTCStats, "packetsLost");
                            break;
                        } else {
                            break;
                        }
                    case 1352460516:
                        if (type.equals("candidate-pair")) {
                            Intrinsics.c(rTCStats);
                            d6 = i(rTCStats, "currentRoundTripTime");
                            d7 = i(rTCStats, "totalRoundTripTime");
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        this.f1342k = j6;
        long j12 = j7 + j5;
        this.f1337f = j12 > 0 ? (j5 / j12) * 100.0f : 0.0f;
        O8.a.a("[WebRTCQualityMonitor] Voice Quality - Sent: %d, Resent: %d, Received: %d, Lost: %d, Loss Rate: %s%%", new Object[]{Long.valueOf(j8), Long.valueOf(j9), Long.valueOf(j7), Long.valueOf(j5), Float.valueOf(this.f1337f)});
        long j13 = j8;
        O8.a.a("[RtpHdrBytes] Out: %dB / %d pkt = %s B/pkt   In: %dB / %d pkt = %s B/pkt", new Object[]{Long.valueOf(j10), Long.valueOf(j8), e(j10, j13), Long.valueOf(j11), Long.valueOf(j7), e(j11, j7)});
        q(j9, j13, this.f1337f, d8, this.f1338g, d9, d5, d6, d7);
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 300) {
            O8.a.h("WebRTC quality stats parse/report took %d ms", new Object[]{Long.valueOf(currentTimeMillis2)});
        }
    }

    private final void q(final long j5, final long j6, final float f5, final double d5, final double d6, final double d7, final double d8, final double d9, final double d10) {
        final String[] f6 = f();
        P2.o.g(new Runnable() { // from class: M2.K
            @Override // java.lang.Runnable
            public final void run() {
                N.r(N.this, j5, j6, f5, d5, d6, d7, d8, d9, d10, f6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(N n5, long j5, long j6, float f5, double d5, double d6, double d7, double d8, double d9, double d10, String[] strArr) {
        N2.b I02;
        WebRTCEngine webRTCEngine = n5.f1333b;
        if (webRTCEngine == null || (I02 = webRTCEngine.I0()) == null) {
            return;
        }
        String M02 = webRTCEngine.M0();
        if (M02 == null) {
            M02 = "";
        }
        I02.i(M02, n5.f1339h, n5.f1340i, j5, j6, f5, d5, d6, d7, d8, d9, d10, webRTCEngine.G0(), webRTCEngine.R0(), strArr[0], strArr[1]);
    }

    private final void s() {
        this.f1337f = 0.0f;
        this.f1338g = 0.0d;
        this.f1341j = 0L;
        this.f1342k = 0L;
        q(0L, 0L, 0.0f, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(final N n5) {
        C0277l c0277l = n5.f1332a;
        if (c0277l != null) {
            c0277l.c(n5.f1343l, new Runnable() { // from class: M2.M
                @Override // java.lang.Runnable
                public final void run() {
                    N.v(N.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(N n5) {
        O8.a.a("Reporting zero-valued stats because getStats was threshold-skipped", new Object[0]);
        n5.s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(N n5, RTCStatsReport rTCStatsReport) {
        Intrinsics.c(rTCStatsReport);
        n5.p(rTCStatsReport);
    }

    private final String[] y() {
        return f1331n;
    }

    public final long g() {
        long l5 = l();
        if (l5 <= 0) {
            return 0L;
        }
        return this.f1342k / l5;
    }

    public final long h() {
        long l5 = l();
        if (l5 <= 0) {
            return 0L;
        }
        return this.f1341j / l5;
    }

    public final float j() {
        return (float) this.f1338g;
    }

    public final float m() {
        return this.f1337f;
    }

    public final String n() {
        return this.f1339h;
    }

    public final int o() {
        return this.f1340i;
    }

    public final void t() {
        x();
        WebRTCEngine webRTCEngine = this.f1333b;
        if (webRTCEngine == null) {
            return;
        }
        if (!webRTCEngine.t2()) {
            O8.a.a("WebRTC quality monitor skipped because quality stats reporting is disabled", new Object[0]);
            return;
        }
        this.f1336e = System.currentTimeMillis();
        long D02 = webRTCEngine.D0();
        this.f1335d = P2.o.i(new Runnable() { // from class: M2.L
            @Override // java.lang.Runnable
            public final void run() {
                N.u(N.this);
            }
        }, D02, D02, TimeUnit.MILLISECONDS);
    }

    public final void x() {
        ScheduledFuture scheduledFuture = this.f1335d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.f1335d = null;
    }

    public final void z(String str, int i5) {
        if (str != null && !StringsKt.b0(str)) {
            this.f1339h = str;
        }
        if (i5 > 0) {
            this.f1340i = i5;
        }
    }
}
