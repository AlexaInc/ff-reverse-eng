package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFj1dSDK {
    public static java.util.Map<java.lang.String, java.lang.String> getMediationNetwork(java.util.Map<java.lang.String, java.lang.String> map) {
        java.util.HashMap hashMap = new java.util.HashMap();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            try {
                hashMap.put(java.net.URLEncoder.encode(entry.getKey(), "utf-8"), java.net.URLEncoder.encode(entry.getValue(), "utf-8"));
            } catch (java.io.UnsupportedEncodingException e9) {
                com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("failed to encode map", e9);
            }
        }
        return hashMap;
    }
}
