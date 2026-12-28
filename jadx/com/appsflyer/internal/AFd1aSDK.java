package com.appsflyer.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AFd1aSDK {
    public final long getRevenue;

    public AFd1aSDK(long j5) {
        this.getRevenue = j5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.getRevenue == ((AFd1aSDK) obj).getRevenue;
    }

    public int hashCode() {
        long j5 = this.getRevenue;
        return (int) (j5 ^ (j5 >>> 32));
    }
}
