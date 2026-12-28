package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface AFc1uSDK {
    void getCurrencyIso4217Code();

    boolean getCurrencyIso4217Code(java.lang.String str);

    @org.jetbrains.annotations.NotNull
    java.util.List<com.appsflyer.internal.AFc1tSDK> getMediationNetwork();

    java.lang.String getMonetizationNetwork(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFc1tSDK aFc1tSDK);

    void getMonetizationNetwork();
}
