package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFh1aSDK {
    public final java.lang.String AFAdRevenueData;
    public final int getCurrencyIso4217Code;
    public final long getMediationNetwork;
    public final int getRevenue;

    public AFh1aSDK(java.lang.String str, int i9, int i10, long j9) {
        this.AFAdRevenueData = str;
        this.getCurrencyIso4217Code = i9;
        this.getRevenue = i10;
        this.getMediationNetwork = j9;
    }

    public final boolean equals(java.lang.Object obj) {
        java.lang.String str;
        if (this == obj) {
            return true;
        }
        if (obj != null && com.appsflyer.internal.AFh1aSDK.class == obj.getClass()) {
            com.appsflyer.internal.AFh1aSDK aFh1aSDK = (com.appsflyer.internal.AFh1aSDK) obj;
            if (this.getCurrencyIso4217Code == aFh1aSDK.getCurrencyIso4217Code && this.getRevenue == aFh1aSDK.getRevenue && this.getMediationNetwork == aFh1aSDK.getMediationNetwork && (str = this.AFAdRevenueData) != null && str.equals(aFh1aSDK.AFAdRevenueData)) {
                return true;
            }
        }
        return false;
    }

    public final java.lang.String getMonetizationNetwork() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        try {
            jSONObject.put("sdk_ver", this.AFAdRevenueData);
            jSONObject.put("min", this.getCurrencyIso4217Code);
            jSONObject.put("expire", this.getRevenue);
            jSONObject.put("ttl", this.getMediationNetwork);
        } catch (org.json.JSONException unused) {
        }
        return jSONObject.toString();
    }

    public final int hashCode() {
        java.lang.String str = this.AFAdRevenueData;
        return ((((((str != null ? str.hashCode() : 0) * 31) + this.getCurrencyIso4217Code) * 31) + this.getRevenue) * 31) + ((int) this.getMediationNetwork);
    }
}
