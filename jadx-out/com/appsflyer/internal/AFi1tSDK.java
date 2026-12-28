package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1tSDK {
    public final java.lang.String getCurrencyIso4217Code;
    public final java.lang.String getMediationNetwork;
    private final boolean getMonetizationNetwork;

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRevenue;

    public AFi1tSDK(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.String str2, java.lang.String str3, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.getRevenue = str;
        this.getMediationNetwork = str2;
        this.getCurrencyIso4217Code = str3;
        this.getMonetizationNetwork = z9;
    }

    public final boolean getCurrencyIso4217Code() {
        return this.getMonetizationNetwork;
    }
}
