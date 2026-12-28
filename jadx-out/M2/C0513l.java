package M2;

/* renamed from: M2.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0513l {

    /* renamed from: a, reason: collision with root package name */
    private final org.webrtc.PeerConnection f2433a;

    /* renamed from: b, reason: collision with root package name */
    private volatile boolean f2434b = false;

    /* renamed from: c, reason: collision with root package name */
    private volatile org.webrtc.RTCStatsReport f2435c = null;

    /* renamed from: d, reason: collision with root package name */
    private volatile int f2436d = 0;

    /* renamed from: e, reason: collision with root package name */
    private final int f2437e;

    public C0513l(org.webrtc.PeerConnection peerConnection, int i9) {
        this.f2433a = peerConnection;
        this.f2437e = i9;
    }

    public static /* synthetic */ void a(M2.C0513l c0513l, long j9, org.webrtc.RTCStatsCollectorCallback rTCStatsCollectorCallback, org.webrtc.RTCStatsReport rTCStatsReport) {
        c0513l.f2434b = false;
        c0513l.f2435c = rTCStatsReport;
        long currentTimeMillis = java.lang.System.currentTimeMillis() - j9;
        if (currentTimeMillis > 300) {
            O8.a.h("PeerConnection.getStats took %d ms", java.lang.Long.valueOf(currentTimeMillis));
        }
        rTCStatsCollectorCallback.onStatsDelivered(rTCStatsReport);
    }

    public void b(org.webrtc.RTCStatsCollectorCallback rTCStatsCollectorCallback) {
        c(rTCStatsCollectorCallback, null);
    }

    public void c(final org.webrtc.RTCStatsCollectorCallback rTCStatsCollectorCallback, java.lang.Runnable runnable) {
        if (this.f2433a == null) {
            O8.a.h("PeerConnection is null in getStatsSafely", new java.lang.Object[0]);
            return;
        }
        if (e()) {
            O8.a.a("Skipping getStats: memberCount %d, threshold %d", java.lang.Integer.valueOf(this.f2436d), java.lang.Integer.valueOf(this.f2437e));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        org.webrtc.PeerConnection.IceConnectionState iceConnectionState = this.f2433a.iceConnectionState();
        if (iceConnectionState == org.webrtc.PeerConnection.IceConnectionState.CLOSED || iceConnectionState == org.webrtc.PeerConnection.IceConnectionState.DISCONNECTED || iceConnectionState == org.webrtc.PeerConnection.IceConnectionState.FAILED) {
            O8.a.h("PeerConnection in bad state: %s, skipping getStats", iceConnectionState);
            return;
        }
        if (this.f2434b) {
            org.webrtc.RTCStatsReport rTCStatsReport = this.f2435c;
            if (rTCStatsReport != null) {
                rTCStatsCollectorCallback.onStatsDelivered(rTCStatsReport);
                return;
            } else {
                O8.a.h("Stats collection in progress and no cached report available, skipping callback.", new java.lang.Object[0]);
                return;
            }
        }
        this.f2434b = true;
        final long currentTimeMillis = java.lang.System.currentTimeMillis();
        try {
            this.f2433a.getStats(new org.webrtc.RTCStatsCollectorCallback() { // from class: M2.k
                @Override // org.webrtc.RTCStatsCollectorCallback
                public final void onStatsDelivered(org.webrtc.RTCStatsReport rTCStatsReport2) {
                    M2.C0513l.a(M2.C0513l.this, currentTimeMillis, rTCStatsCollectorCallback, rTCStatsReport2);
                }
            });
        } catch (java.lang.RuntimeException e9) {
            this.f2434b = false;
            O8.a.i(e9, "PeerConnection getStats failed", new java.lang.Object[0]);
        }
    }

    public void d(int i9) {
        this.f2436d = i9;
    }

    public boolean e() {
        return this.f2437e == 0 || this.f2436d > this.f2437e;
    }
}
