package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1iSDK {
    public final long getCurrencyIso4217Code;
    public final java.lang.String getMediationNetwork;
    public final java.lang.String getMonetizationNetwork;
    public final long getRevenue;

    public AFi1iSDK(long j9, long j10, java.lang.String str, java.lang.String str2) {
        this.getRevenue = j9;
        this.getCurrencyIso4217Code = j10;
        this.getMonetizationNetwork = str;
        this.getMediationNetwork = str2;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFi1iSDK)) {
            return false;
        }
        com.appsflyer.internal.AFi1iSDK aFi1iSDK = (com.appsflyer.internal.AFi1iSDK) obj;
        return this.getRevenue == aFi1iSDK.getRevenue && this.getCurrencyIso4217Code == aFi1iSDK.getCurrencyIso4217Code && kotlin.jvm.internal.Intrinsics.a(this.getMonetizationNetwork, aFi1iSDK.getMonetizationNetwork) && kotlin.jvm.internal.Intrinsics.a(this.getMediationNetwork, aFi1iSDK.getMediationNetwork);
    }

    public final int hashCode() {
        int a9 = ((Y0.u.a(this.getRevenue) * 31) + Y0.u.a(this.getCurrencyIso4217Code)) * 31;
        java.lang.String str = this.getMonetizationNetwork;
        int hashCode = (a9 + (str == null ? 0 : str.hashCode())) * 31;
        java.lang.String str2 = this.getMediationNetwork;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "PlayIntegrityApiData(piaTimestamp=" + this.getRevenue + ", ttrMillis=" + this.getCurrencyIso4217Code + ", piaToken=" + this.getMonetizationNetwork + ", errorCode=" + this.getMediationNetwork + ")";
    }
}
