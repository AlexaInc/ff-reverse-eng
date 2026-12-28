package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AFd1aSDK {
    public final long getRevenue;

    public AFd1aSDK(long j9) {
        this.getRevenue = j9;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.getRevenue == ((com.appsflyer.internal.AFd1aSDK) obj).getRevenue;
    }

    public int hashCode() {
        long j9 = this.getRevenue;
        return (int) (j9 ^ (j9 >>> 32));
    }
}
