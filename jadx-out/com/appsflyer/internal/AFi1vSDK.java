package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1vSDK {

    @androidx.annotation.NonNull
    public final java.lang.String AFAdRevenueData;
    public final java.lang.Throwable areAllFieldsValid;
    public final com.appsflyer.internal.AFi1uSDK component1;
    public final java.lang.String component3;
    public final long getCurrencyIso4217Code;
    public final java.lang.String getMediationNetwork;
    public final long getMonetizationNetwork;
    public final int getRevenue;

    public AFi1vSDK(java.lang.String str, @androidx.annotation.NonNull java.lang.String str2, long j9, long j10, int i9, com.appsflyer.internal.AFi1uSDK aFi1uSDK, java.lang.String str3, java.lang.Throwable th) {
        this.getMediationNetwork = str;
        this.AFAdRevenueData = str2;
        this.getMonetizationNetwork = j9;
        this.getCurrencyIso4217Code = j10;
        this.getRevenue = i9;
        this.component1 = aFi1uSDK;
        this.component3 = str3;
        this.areAllFieldsValid = th;
    }
}
