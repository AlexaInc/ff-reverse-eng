package M2;

import org.webrtc.PeerConnection;
import org.webrtc.RTCStatsCollectorCallback;
import org.webrtc.RTCStatsReport;

/* renamed from: M2.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0277l {

    /* renamed from: a, reason: collision with root package name */
    private final PeerConnection f1385a;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f1386b = false;

    /* renamed from: c, reason: collision with root package name */
    private volatile RTCStatsReport f1387c = null;

    /* renamed from: d, reason: collision with root package name */
    private volatile int f1388d = 0;

    /* renamed from: e, reason: collision with root package name */
    private final int f1389e;

    public C0277l(PeerConnection peerConnection, int i5) {
        this.f1385a = peerConnection;
        this.f1389e = i5;
    }

    public static /* synthetic */ void a(C0277l c0277l, long j5, RTCStatsCollectorCallback rTCStatsCollectorCallback, RTCStatsReport rTCStatsReport) {
        c0277l.f1386b = false;
        c0277l.f1387c = rTCStatsReport;
        long currentTimeMillis = System.currentTimeMillis() - j5;
        if (currentTimeMillis > 300) {
            O8.a.h("PeerConnection.getStats took %d ms", new Object[]{Long.valueOf(currentTimeMillis)});
        }
        rTCStatsCollectorCallback.onStatsDelivered(rTCStatsReport);
    }

    public void b(RTCStatsCollectorCallback rTCStatsCollectorCallback) {
        c(rTCStatsCollectorCallback, null);
    }

    public void c(final RTCStatsCollectorCallback rTCStatsCollectorCallback, Runnable runnable) {
        if (this.f1385a == null) {
            O8.a.h("PeerConnection is null in getStatsSafely", new Object[0]);
            return;
        }
        if (e()) {
            O8.a.a("Skipping getStats: memberCount %d, threshold %d", new Object[]{Integer.valueOf(this.f1388d), Integer.valueOf(this.f1389e)});
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        PeerConnection.IceConnectionState iceConnectionState = this.f1385a.iceConnectionState();
        if (iceConnectionState == PeerConnection.IceConnectionState.CLOSED || iceConnectionState == PeerConnection.IceConnectionState.DISCONNECTED || iceConnectionState == PeerConnection.IceConnectionState.FAILED) {
            O8.a.h("PeerConnection in bad state: %s, skipping getStats", new Object[]{iceConnectionState});
            return;
        }
        if (this.f1386b) {
            RTCStatsReport rTCStatsReport = this.f1387c;
            if (rTCStatsReport != null) {
                rTCStatsCollectorCallback.onStatsDelivered(rTCStatsReport);
                return;
            } else {
                O8.a.h("Stats collection in progress and no cached report available, skipping callback.", new Object[0]);
                return;
            }
        }
        this.f1386b = true;
        final long currentTimeMillis = System.currentTimeMillis();
        try {
            this.f1385a.getStats(new RTCStatsCollectorCallback() { // from class: M2.k
                public final void onStatsDelivered(RTCStatsReport rTCStatsReport2) {
                    C0277l.a(C0277l.this, currentTimeMillis, rTCStatsCollectorCallback, rTCStatsReport2);
                }
            });
        } catch (RuntimeException e5) {
            this.f1386b = false;
            O8.a.i(e5, "PeerConnection getStats failed", new Object[0]);
        }
    }

    public void d(int i5) {
        this.f1388d = i5;
    }

    public boolean e() {
        return this.f1389e == 0 || this.f1388d > this.f1389e;
    }
}
