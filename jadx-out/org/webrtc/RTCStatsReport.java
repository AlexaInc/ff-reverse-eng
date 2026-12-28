package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RTCStatsReport {
    private final java.util.Map<java.lang.String, org.webrtc.RTCStats> stats;
    private final long timestampUs;

    public RTCStatsReport(long j9, java.util.Map<java.lang.String, org.webrtc.RTCStats> map) {
        this.timestampUs = j9;
        this.stats = map;
    }

    @org.webrtc.CalledByNative
    private static org.webrtc.RTCStatsReport create(long j9, java.util.Map map) {
        return new org.webrtc.RTCStatsReport(j9, map);
    }

    public java.util.Map<java.lang.String, org.webrtc.RTCStats> getStatsMap() {
        return this.stats;
    }

    public double getTimestampUs() {
        return this.timestampUs;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("{ timestampUs: ");
        sb.append(this.timestampUs);
        sb.append(", stats: [\n");
        boolean z9 = true;
        for (org.webrtc.RTCStats rTCStats : this.stats.values()) {
            if (!z9) {
                sb.append(",\n");
            }
            sb.append(rTCStats);
            z9 = false;
        }
        sb.append(" ] }");
        return sb.toString();
    }
}
