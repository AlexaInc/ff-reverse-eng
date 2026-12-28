package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFf1iSDK {
    public long getCurrencyIso4217Code;
    public final com.appsflyer.internal.AFc1oSDK getMonetizationNetwork;
    public long getRevenue;
    public com.appsflyer.internal.AFi1wSDK getMediationNetwork = null;
    public com.appsflyer.internal.AFi1wSDK AFAdRevenueData = getCurrencyIso4217Code();

    public AFf1iSDK(com.appsflyer.internal.AFc1oSDK aFc1oSDK) {
        this.getMonetizationNetwork = aFc1oSDK;
        this.getCurrencyIso4217Code = aFc1oSDK.getCurrencyIso4217Code("af_rc_timestamp", 0L);
        this.getRevenue = aFc1oSDK.getCurrencyIso4217Code("af_rc_max_age", 0L);
    }

    private com.appsflyer.internal.AFi1wSDK getCurrencyIso4217Code() {
        java.lang.String monetizationNetwork = this.getMonetizationNetwork.getMonetizationNetwork("af_remote_config", null);
        if (monetizationNetwork == null) {
            com.appsflyer.AFLogger.INSTANCE.d(com.appsflyer.internal.AFg1cSDK.REMOTE_CONTROL, "No configuration found in cache");
            return null;
        }
        try {
            return new com.appsflyer.internal.AFi1wSDK(new java.lang.String(android.util.Base64.decode(monetizationNetwork, 2), java.nio.charset.Charset.defaultCharset()));
        } catch (java.lang.Exception e9) {
            com.appsflyer.AFLogger.INSTANCE.e(com.appsflyer.internal.AFg1cSDK.REMOTE_CONTROL, "Error reading malformed configuration from cache, requires fetching from remote again", e9, true);
            return null;
        }
    }
}
