package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1bSDK {
    private static java.lang.String getCurrencyIso4217Code(java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i9 = 0; i9 < str.length(); i9++) {
            if (i9 == 0 || i9 == str.length() - 1) {
                sb.append(str.charAt(i9));
            } else {
                sb.append("*");
            }
        }
        return sb.toString();
    }

    public static void getMediationNetwork(java.lang.String str, org.json.JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("appsflyerKey")) {
                    jSONObject.put("appsflyerKey", getCurrencyIso4217Code(jSONObject.getString("appsflyerKey")));
                }
                if (jSONObject.has("tcstring")) {
                    jSONObject.put("tcstring", getMonetizationNetwork("tcstring"));
                }
                if (jSONObject.has("referrer")) {
                    jSONObject.put("referrer", getMonetizationNetwork("referrer"));
                }
                com.appsflyer.AFLogger aFLogger = com.appsflyer.AFLogger.INSTANCE;
                com.appsflyer.internal.AFg1cSDK aFg1cSDK = com.appsflyer.internal.AFg1cSDK.OTHER;
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append(str);
                sb.append(jSONObject);
                aFLogger.i(aFg1cSDK, sb.toString());
            } catch (org.json.JSONException e9) {
                com.appsflyer.AFLogger.INSTANCE.e(com.appsflyer.internal.AFg1cSDK.OTHER, "Not able to log the payload", e9);
            }
        }
    }

    public static java.lang.String getMonetizationNetwork(java.lang.String str) {
        if (str.length() <= 20) {
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str.substring(0, 10));
        sb.append("...");
        return sb.toString();
    }
}
