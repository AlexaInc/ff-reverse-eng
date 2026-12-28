package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFa1lSDK implements com.appsflyer.internal.AFa1hSDK {

    @org.jetbrains.annotations.NotNull
    private final com.appsflyer.internal.AFc1oSDK getCurrencyIso4217Code;

    public AFa1lSDK(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1oSDK aFc1oSDK) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFc1oSDK, "");
        this.getCurrencyIso4217Code = aFc1oSDK;
    }

    @Override // com.appsflyer.internal.AFa1hSDK
    public final void getMediationNetwork() {
        this.getCurrencyIso4217Code.getCurrencyIso4217Code("deeplink_data");
    }

    @Override // com.appsflyer.internal.AFa1hSDK
    @org.jetbrains.annotations.NotNull
    public final java.util.Map<java.lang.String, java.lang.Object> getMonetizationNetwork() {
        if (this.getCurrencyIso4217Code.getRevenue("deeplink_data")) {
            try {
                java.lang.String monetizationNetwork = this.getCurrencyIso4217Code.getMonetizationNetwork("deeplink_data", null);
                return monetizationNetwork == null ? kotlin.collections.F.i() : com.appsflyer.internal.AFj1cSDK.getRevenue(new org.json.JSONObject(monetizationNetwork));
            } catch (java.lang.Throwable th) {
                com.appsflyer.AFLogger.afErrorLog("Exception while parsing stored deeplink data", th, true, false);
            }
        }
        return kotlin.collections.F.i();
    }

    @Override // com.appsflyer.internal.AFa1hSDK
    public final void getMonetizationNetwork(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "");
        this.getCurrencyIso4217Code.AFAdRevenueData("deeplink_data", new org.json.JSONObject(map).toString());
    }
}
