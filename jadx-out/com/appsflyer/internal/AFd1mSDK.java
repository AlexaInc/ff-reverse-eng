package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface AFd1mSDK {
    void AFAdRevenueData();

    boolean areAllFieldsValid();

    void getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String... strArr);

    boolean getCurrencyIso4217Code();

    void getMediationNetwork();

    void getMonetizationNetwork();

    void getMonetizationNetwork(@org.jetbrains.annotations.NotNull java.lang.String str, int i9, @org.jetbrains.annotations.NotNull java.lang.String str2);

    void getMonetizationNetwork(java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2);

    void getMonetizationNetwork(@org.jetbrains.annotations.NotNull java.lang.Throwable th);

    void getRevenue();

    void getRevenue(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2);

    void q_(java.lang.String str, android.content.pm.PackageManager packageManager);
}
