package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFg1ySDK {
    final int AFAdRevenueData;
    final int getCurrencyIso4217Code;

    @org.jetbrains.annotations.NotNull
    final java.lang.String getMediationNetwork;
    final int getMonetizationNetwork;
    final int getRevenue;

    public AFg1ySDK(int i9, int i10, int i11, int i12, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.getCurrencyIso4217Code = i9;
        this.AFAdRevenueData = i10;
        this.getMonetizationNetwork = i11;
        this.getRevenue = i12;
        this.getMediationNetwork = str;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFg1ySDK)) {
            return false;
        }
        com.appsflyer.internal.AFg1ySDK aFg1ySDK = (com.appsflyer.internal.AFg1ySDK) obj;
        return this.getCurrencyIso4217Code == aFg1ySDK.getCurrencyIso4217Code && this.AFAdRevenueData == aFg1ySDK.AFAdRevenueData && this.getMonetizationNetwork == aFg1ySDK.getMonetizationNetwork && this.getRevenue == aFg1ySDK.getRevenue && kotlin.jvm.internal.Intrinsics.a(this.getMediationNetwork, aFg1ySDK.getMediationNetwork);
    }

    public final int hashCode() {
        return (((((((this.getCurrencyIso4217Code * 31) + this.AFAdRevenueData) * 31) + this.getMonetizationNetwork) * 31) + this.getRevenue) * 31) + this.getMediationNetwork.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "CmpTcfData(policyVersion=" + this.getCurrencyIso4217Code + ", gdprApplies=" + this.AFAdRevenueData + ", cmpSdkId=" + this.getMonetizationNetwork + ", cmpSdkVersion=" + this.getRevenue + ", tcString=" + this.getMediationNetwork + ")";
    }
}
