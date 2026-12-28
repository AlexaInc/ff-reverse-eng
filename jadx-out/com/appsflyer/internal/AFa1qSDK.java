package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFa1qSDK implements com.appsflyer.internal.AFe1vSDK<com.appsflyer.internal.AFa1mSDK> {
    @Override // com.appsflyer.internal.AFe1vSDK
    public final /* synthetic */ com.appsflyer.internal.AFa1mSDK getMonetizationNetwork(java.lang.String str) {
        org.json.JSONObject optJSONObject;
        com.appsflyer.deeplink.DeepLink deepLink = null;
        if (str == null || str.length() == 0) {
            return new com.appsflyer.internal.AFa1mSDK(false, null, 3, null);
        }
        org.json.JSONObject jSONObject = new org.json.JSONObject(str);
        boolean optBoolean = jSONObject.optBoolean("found", false);
        boolean optBoolean2 = jSONObject.optBoolean("is_second_ping", true);
        if (optBoolean && (optJSONObject = jSONObject.optJSONObject("click_event")) != null) {
            deepLink = com.appsflyer.deeplink.DeepLink.getMonetizationNetwork(optJSONObject);
            deepLink.getCurrencyIso4217Code.put("is_deferred", true);
        }
        return new com.appsflyer.internal.AFa1mSDK(optBoolean2, deepLink);
    }
}
