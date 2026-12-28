package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFj1hSDK {
    public static java.util.Date getMediationNetwork(java.lang.String str, java.lang.String str2) {
        try {
            java.text.SimpleDateFormat simpleDateFormat = new java.text.SimpleDateFormat(str2, java.util.Locale.US);
            simpleDateFormat.setTimeZone(j$.util.DesugarTimeZone.getTimeZone("UTC"));
            return simpleDateFormat.parse(str);
        } catch (java.lang.Throwable unused) {
            return null;
        }
    }
}
