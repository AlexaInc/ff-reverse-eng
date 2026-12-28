package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AFd1dSDK {

    @androidx.annotation.NonNull
    final java.util.Map<java.lang.String, java.lang.String> AFAdRevenueData;
    private final boolean areAllFieldsValid;
    private boolean component1;
    private final boolean component2;
    public int component3;
    private final byte[] component4;
    public boolean getCurrencyIso4217Code;
    public boolean getMediationNetwork;

    @androidx.annotation.NonNull
    final java.lang.String getMonetizationNetwork;

    @androidx.annotation.NonNull
    public final java.lang.String getRevenue;

    public AFd1dSDK(@androidx.annotation.NonNull java.lang.String str, byte[] bArr, @androidx.annotation.NonNull java.lang.String str2, @androidx.annotation.NonNull java.util.Map<java.lang.String, java.lang.String> map, boolean z9) {
        this(str, bArr, str2, map, z9, (byte) 0);
    }

    public final boolean AFAdRevenueData() {
        return this.component2;
    }

    public final boolean component2() {
        return this.getCurrencyIso4217Code;
    }

    public final boolean getCurrencyIso4217Code() {
        return this.getMediationNetwork;
    }

    public final byte[] getMediationNetwork() {
        return this.component4;
    }

    public final boolean getMonetizationNetwork() {
        return this.component1;
    }

    public final boolean getRevenue() {
        return this.areAllFieldsValid;
    }

    private AFd1dSDK(@androidx.annotation.NonNull java.lang.String str, byte[] bArr, @androidx.annotation.NonNull java.lang.String str2, @androidx.annotation.NonNull java.util.Map<java.lang.String, java.lang.String> map, boolean z9, byte b9) {
        this.component1 = true;
        this.getMediationNetwork = false;
        this.getCurrencyIso4217Code = true;
        this.component3 = -1;
        this.getRevenue = str;
        this.component4 = bArr;
        this.getMonetizationNetwork = str2;
        this.AFAdRevenueData = map;
        this.areAllFieldsValid = z9;
        this.component2 = true;
    }

    public AFd1dSDK(@androidx.annotation.NonNull java.lang.String str, @androidx.annotation.NonNull java.lang.String str2) {
        this(str, null, str2, new java.util.HashMap(), false);
    }
}
