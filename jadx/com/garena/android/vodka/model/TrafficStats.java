package com.garena.android.vodka.model;

import androidx.annotation.Keep;

@Keep
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TrafficStats {
    private final long avgReceiveBytesPerSecond;
    private final long avgSendBytesPerSecond;

    public TrafficStats(long j5, long j6) {
        this.avgSendBytesPerSecond = j5;
        this.avgReceiveBytesPerSecond = j6;
    }

    public long getAvgReceiveBytesPerSecond() {
        return this.avgReceiveBytesPerSecond;
    }

    public long getAvgSendBytesPerSecond() {
        return this.avgSendBytesPerSecond;
    }

    public String toString() {
        return "TrafficStats{avgSendBps=" + this.avgSendBytesPerSecond + ", avgRecvBps=" + this.avgReceiveBytesPerSecond + "}";
    }
}
