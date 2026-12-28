package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFe1zSDK {

    @org.jetbrains.annotations.NotNull
    public final java.lang.String AFAdRevenueData;

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.internal.AFe1tSDK getCurrencyIso4217Code;
    public final java.lang.String getRevenue;

    public AFe1zSDK(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.String str2, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFe1tSDK aFe1tSDK) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFe1tSDK, "");
        this.AFAdRevenueData = str;
        this.getRevenue = str2;
        this.getCurrencyIso4217Code = aFe1tSDK;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFe1zSDK)) {
            return false;
        }
        com.appsflyer.internal.AFe1zSDK aFe1zSDK = (com.appsflyer.internal.AFe1zSDK) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.AFAdRevenueData, aFe1zSDK.AFAdRevenueData) && kotlin.jvm.internal.Intrinsics.a(this.getRevenue, aFe1zSDK.getRevenue) && this.getCurrencyIso4217Code == aFe1zSDK.getCurrencyIso4217Code;
    }

    public final int hashCode() {
        int hashCode = this.AFAdRevenueData.hashCode() * 31;
        java.lang.String str = this.getRevenue;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.getCurrencyIso4217Code.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "HostMeta(name=" + this.AFAdRevenueData + ", prefix=" + this.getRevenue + ", method=" + this.getCurrencyIso4217Code + ")";
    }
}
