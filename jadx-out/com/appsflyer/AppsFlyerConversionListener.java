package com.appsflyer;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface AppsFlyerConversionListener {
    void onAppOpenAttribution(java.util.Map<java.lang.String, java.lang.String> map);

    void onAttributionFailure(java.lang.String str);

    void onConversionDataFail(java.lang.String str);

    void onConversionDataSuccess(java.util.Map<java.lang.String, java.lang.Object> map);
}
