package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFb1tSDK {
    public static android.net.Uri k_(android.content.Intent intent) {
        if (intent == null) {
            return null;
        }
        com.appsflyer.internal.AFj1kSDK aFj1kSDK = new com.appsflyer.internal.AFj1kSDK(intent);
        android.net.Uri uri = (android.net.Uri) aFj1kSDK.H_("android.intent.extra.REFERRER");
        if (uri != null) {
            return uri;
        }
        java.lang.String currencyIso4217Code = aFj1kSDK.getCurrencyIso4217Code("android.intent.extra.REFERRER_NAME");
        if (currencyIso4217Code != null) {
            return android.net.Uri.parse(currencyIso4217Code);
        }
        return null;
    }
}
