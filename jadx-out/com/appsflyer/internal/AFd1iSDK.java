package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFd1iSDK implements com.appsflyer.internal.AFe1vSDK<java.util.Map<java.lang.String, java.lang.Object>> {
    public static java.util.Map<java.lang.String, java.lang.Object> getRevenue(java.lang.String str) throws org.json.JSONException {
        try {
            java.util.HashMap hashMap = new java.util.HashMap();
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            java.util.Iterator<java.lang.String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                java.lang.String next = keys.next();
                hashMap.put(next, jSONObject.isNull(next) ? null : jSONObject.get(next));
            }
            hashMap.remove("is_cache");
            return hashMap;
        } catch (org.json.JSONException e9) {
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("error while paring GCD response", e9);
            java.util.HashMap hashMap2 = new java.util.HashMap();
            hashMap2.put("string_response", str);
            return hashMap2;
        }
    }

    @Override // com.appsflyer.internal.AFe1vSDK
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.Object> getMonetizationNetwork(java.lang.String str) throws org.json.JSONException {
        return getRevenue(str);
    }
}
