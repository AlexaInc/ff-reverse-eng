package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface AFd1xSDK {

    public interface AFa1ySDK {
        void onConfigurationChanged(boolean z9);
    }

    void getCurrencyIso4217Code();

    void getMediationNetwork(com.appsflyer.internal.AFd1xSDK.AFa1ySDK aFa1ySDK);

    void getRevenue();

    void getRevenue(@androidx.annotation.NonNull java.lang.Throwable th, @androidx.annotation.NonNull java.lang.String str);
}
