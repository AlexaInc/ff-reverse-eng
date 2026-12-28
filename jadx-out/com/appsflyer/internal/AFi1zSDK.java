package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1zSDK {
    public final com.appsflyer.internal.AFi1xSDK AFAdRevenueData;
    public final com.appsflyer.internal.AFh1aSDK getCurrencyIso4217Code;
    public com.appsflyer.internal.AFi1ySDK getMediationNetwork;

    public AFi1zSDK(@org.jetbrains.annotations.NotNull org.json.JSONObject jSONObject) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "");
        this.getMediationNetwork = getCurrencyIso4217Code(jSONObject);
        this.getCurrencyIso4217Code = getRevenue(jSONObject);
        this.AFAdRevenueData = getMediationNetwork(jSONObject);
    }

    private static org.json.JSONObject AFAdRevenueData(org.json.JSONObject jSONObject, java.lang.String str) throws org.json.JSONException, java.lang.NullPointerException {
        org.json.JSONObject optJSONObject;
        if (!jSONObject.has(str) || (optJSONObject = jSONObject.getJSONArray(str).optJSONObject(0).optJSONObject("data")) == null) {
            return null;
        }
        return optJSONObject.optJSONObject("v1");
    }

    private static com.appsflyer.internal.AFi1ySDK getCurrencyIso4217Code(org.json.JSONObject jSONObject) {
        java.lang.Object b9;
        com.appsflyer.internal.AFi1ySDK aFi1ySDK;
        java.util.List k9;
        try {
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            org.json.JSONObject AFAdRevenueData = AFAdRevenueData(jSONObject, "r_debugger");
            if (AFAdRevenueData != null) {
                long j9 = AFAdRevenueData.getLong("ttl");
                int i9 = AFAdRevenueData.getInt("counter");
                java.lang.String optString = AFAdRevenueData.optString("app_ver", "");
                java.lang.String optString2 = AFAdRevenueData.optString("sdk_ver", "");
                float optDouble = (float) AFAdRevenueData.optDouble("ratio", 1.0d);
                org.json.JSONArray optJSONArray = AFAdRevenueData.optJSONArray("tags");
                if (optJSONArray != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optJSONArray, "");
                    k9 = new java.util.ArrayList();
                    int length = optJSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        java.lang.String string = optJSONArray.getString(i10);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "");
                        k9.add(string);
                    }
                } else {
                    k9 = kotlin.collections.CollectionsKt.k();
                }
                java.util.List list = k9;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString, "");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString2, "");
                aFi1ySDK = new com.appsflyer.internal.AFi1ySDK(j9, optDouble, list, i9, optString, optString2);
            } else {
                aFi1ySDK = null;
            }
            b9 = s7.C3243p.b(aFi1ySDK);
        } catch (java.lang.Throwable th) {
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
        }
        return (com.appsflyer.internal.AFi1ySDK) (s7.C3243p.f(b9) ? null : b9);
    }

    private static com.appsflyer.internal.AFi1xSDK getMediationNetwork(org.json.JSONObject jSONObject) {
        java.lang.Object b9;
        try {
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            org.json.JSONObject AFAdRevenueData = AFAdRevenueData(jSONObject, "meta_data");
            b9 = s7.C3243p.b(AFAdRevenueData != null ? new com.appsflyer.internal.AFi1xSDK(AFAdRevenueData.optDouble("send_rate", 1.0d)) : null);
        } catch (java.lang.Throwable th) {
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
        }
        return (com.appsflyer.internal.AFi1xSDK) (s7.C3243p.f(b9) ? null : b9);
    }

    private static com.appsflyer.internal.AFh1aSDK getRevenue(org.json.JSONObject jSONObject) {
        java.lang.Object b9;
        try {
            s7.C3243p.a aVar = s7.C3243p.f30730b;
            org.json.JSONObject AFAdRevenueData = AFAdRevenueData(jSONObject, "exc_mngr");
            b9 = s7.C3243p.b(AFAdRevenueData != null ? new com.appsflyer.internal.AFh1aSDK(AFAdRevenueData.getString("sdk_ver"), AFAdRevenueData.optInt("min", -1), AFAdRevenueData.optInt("expire", -1), AFAdRevenueData.optLong("ttl", -1L)) : null);
        } catch (java.lang.Throwable th) {
            s7.C3243p.a aVar2 = s7.C3243p.f30730b;
            b9 = s7.C3243p.b(s7.AbstractC3244q.a(th));
        }
        return (com.appsflyer.internal.AFh1aSDK) (s7.C3243p.f(b9) ? null : b9);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.Intrinsics.a(com.appsflyer.internal.AFi1zSDK.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.Intrinsics.d(obj, "");
        com.appsflyer.internal.AFi1zSDK aFi1zSDK = (com.appsflyer.internal.AFi1zSDK) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.getCurrencyIso4217Code, aFi1zSDK.getCurrencyIso4217Code) && kotlin.jvm.internal.Intrinsics.a(this.AFAdRevenueData, aFi1zSDK.AFAdRevenueData) && kotlin.jvm.internal.Intrinsics.a(this.getMediationNetwork, aFi1zSDK.getMediationNetwork);
    }

    public final int hashCode() {
        com.appsflyer.internal.AFh1aSDK aFh1aSDK = this.getCurrencyIso4217Code;
        int hashCode = (aFh1aSDK != null ? aFh1aSDK.hashCode() : 0) * 31;
        com.appsflyer.internal.AFi1xSDK aFi1xSDK = this.AFAdRevenueData;
        int hashCode2 = (hashCode + (aFi1xSDK != null ? aFi1xSDK.hashCode() : 0)) * 31;
        com.appsflyer.internal.AFi1ySDK aFi1ySDK = this.getMediationNetwork;
        return hashCode2 + (aFi1ySDK != null ? aFi1ySDK.hashCode() : 0);
    }
}
