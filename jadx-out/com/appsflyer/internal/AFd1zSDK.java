package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface AFd1zSDK {
    int AFAdRevenueData();

    boolean getCurrencyIso4217Code();

    boolean getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String... strArr);

    @org.jetbrains.annotations.NotNull
    java.util.List<com.appsflyer.internal.AFc1cSDK> getMediationNetwork();

    void getMediationNetwork(int i9, int i10);

    java.lang.String getRevenue(@org.jetbrains.annotations.NotNull java.lang.Throwable th, @org.jetbrains.annotations.NotNull java.lang.String str);
}
