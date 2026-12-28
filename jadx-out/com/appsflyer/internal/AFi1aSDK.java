package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFi1aSDK extends com.appsflyer.internal.AFj1qSDK {
    private com.appsflyer.internal.AFc1pSDK getRevenue;

    public AFi1aSDK(java.lang.String str, java.lang.String str2, com.appsflyer.internal.AFc1pSDK aFc1pSDK, java.lang.Runnable runnable) {
        super(str, str2, runnable);
        this.getRevenue = aFc1pSDK;
    }

    protected final boolean getMediationNetwork() {
        if (this.getRevenue.getMonetizationNetwork.getMediationNetwork("appsFlyerCount", 0) <= 0) {
            return true;
        }
        com.appsflyer.AFLogger.afRDLog("Install referrer will not load, the counter > 1, ");
        return false;
    }
}
