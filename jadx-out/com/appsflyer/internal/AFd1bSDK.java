package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFd1bSDK implements com.appsflyer.internal.AFe1vSDK<java.util.Map<java.lang.String, java.lang.String>> {
    @Override // com.appsflyer.internal.AFe1vSDK
    public final /* synthetic */ java.util.Map<java.lang.String, java.lang.String> getMonetizationNetwork(java.lang.String str) throws org.json.JSONException {
        java.util.HashMap hashMap = new java.util.HashMap();
        if (!str.trim().isEmpty()) {
            org.json.JSONObject jSONObject = new org.json.JSONObject(str);
            java.util.Iterator<java.lang.String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                java.lang.String next = keys.next();
                hashMap.put(next, jSONObject.optString(next));
            }
        }
        return hashMap;
    }
}
