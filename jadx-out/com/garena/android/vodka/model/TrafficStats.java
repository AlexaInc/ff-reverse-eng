package com.garena.android.vodka.model;

@androidx.annotation.Keep
/* loaded from: /home/user/ff_apk/classes.dex */
public class TrafficStats {
    private final long avgReceiveBytesPerSecond;
    private final long avgSendBytesPerSecond;

    public TrafficStats(long j9, long j10) {
        this.avgSendBytesPerSecond = j9;
        this.avgReceiveBytesPerSecond = j10;
    }

    public long getAvgReceiveBytesPerSecond() {
        return this.avgReceiveBytesPerSecond;
    }

    public long getAvgSendBytesPerSecond() {
        return this.avgSendBytesPerSecond;
    }

    public java.lang.String toString() {
        return "TrafficStats{avgSendBps=" + this.avgSendBytesPerSecond + ", avgRecvBps=" + this.avgReceiveBytesPerSecond + "}";
    }
}
