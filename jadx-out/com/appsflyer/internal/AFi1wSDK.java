package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1wSDK {
    private final boolean AFAdRevenueData;

    @androidx.annotation.NonNull
    public final java.lang.String getCurrencyIso4217Code;

    @androidx.annotation.NonNull
    public final com.appsflyer.internal.AFh1cSDK getMediationNetwork;
    public final com.appsflyer.internal.AFi1zSDK getMonetizationNetwork;

    @androidx.annotation.NonNull
    public final java.lang.String getRevenue;

    public AFi1wSDK(@androidx.annotation.NonNull java.lang.String str) throws org.json.JSONException {
        if (str == null) {
            throw new org.json.JSONException("Failed to parse remote configuration JSON: originalJson is null");
        }
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            java.lang.String string = jSONObject.getString("ver");
            this.getCurrencyIso4217Code = string;
            this.AFAdRevenueData = jSONObject.optBoolean("test_mode");
            this.getRevenue = str;
            this.getMediationNetwork = string.startsWith("default") ? com.appsflyer.internal.AFh1cSDK.DEFAULT : com.appsflyer.internal.AFh1cSDK.CUSTOM;
            org.json.JSONObject optJSONObject = jSONObject.optJSONObject("features");
            this.getMonetizationNetwork = optJSONObject != null ? new com.appsflyer.internal.AFi1zSDK(optJSONObject) : null;
        } catch (org.json.JSONException e9) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("Error in RC config parsing", e9);
            throw new org.json.JSONException("Failed to parse remote configuration JSON");
        }
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || com.appsflyer.internal.AFi1wSDK.class != obj.getClass()) {
            return false;
        }
        com.appsflyer.internal.AFi1wSDK aFi1wSDK = (com.appsflyer.internal.AFi1wSDK) obj;
        if (this.AFAdRevenueData == aFi1wSDK.AFAdRevenueData && this.getCurrencyIso4217Code.equals(aFi1wSDK.getCurrencyIso4217Code)) {
            return this.getRevenue.equals(aFi1wSDK.getRevenue);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.AFAdRevenueData ? 1 : 0) * 31) + this.getCurrencyIso4217Code.hashCode()) * 31) + this.getRevenue.hashCode();
        com.appsflyer.internal.AFi1zSDK aFi1zSDK = this.getMonetizationNetwork;
        return aFi1zSDK != null ? (hashCode * 31) + aFi1zSDK.hashCode() : hashCode;
    }
}
