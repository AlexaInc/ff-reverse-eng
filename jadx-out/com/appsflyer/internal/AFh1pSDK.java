package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFh1pSDK {
    public java.lang.Boolean AFAdRevenueData;
    public java.lang.String component1;
    public java.lang.Boolean component2;

    @org.jetbrains.annotations.NotNull
    public java.util.Map<java.lang.String, java.lang.Object> component4;
    public java.lang.Boolean getCurrencyIso4217Code;
    public java.lang.Boolean getMediationNetwork;
    public java.lang.Boolean getMonetizationNetwork;
    public java.lang.String getRevenue;

    private AFh1pSDK(java.lang.String str, java.lang.Boolean bool, java.lang.Boolean bool2, java.lang.Boolean bool3, java.lang.Boolean bool4, java.lang.String str2, java.lang.Boolean bool5, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "");
        this.getRevenue = str;
        this.getMonetizationNetwork = bool;
        this.getMediationNetwork = bool2;
        this.getCurrencyIso4217Code = bool3;
        this.AFAdRevenueData = bool4;
        this.component1 = str2;
        this.component2 = bool5;
        this.component4 = map;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFh1pSDK)) {
            return false;
        }
        com.appsflyer.internal.AFh1pSDK aFh1pSDK = (com.appsflyer.internal.AFh1pSDK) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.getRevenue, aFh1pSDK.getRevenue) && kotlin.jvm.internal.Intrinsics.a(this.getMonetizationNetwork, aFh1pSDK.getMonetizationNetwork) && kotlin.jvm.internal.Intrinsics.a(this.getMediationNetwork, aFh1pSDK.getMediationNetwork) && kotlin.jvm.internal.Intrinsics.a(this.getCurrencyIso4217Code, aFh1pSDK.getCurrencyIso4217Code) && kotlin.jvm.internal.Intrinsics.a(this.AFAdRevenueData, aFh1pSDK.AFAdRevenueData) && kotlin.jvm.internal.Intrinsics.a(this.component1, aFh1pSDK.component1) && kotlin.jvm.internal.Intrinsics.a(this.component2, aFh1pSDK.component2) && kotlin.jvm.internal.Intrinsics.a(this.component4, aFh1pSDK.component4);
    }

    public final int hashCode() {
        java.lang.String str = this.getRevenue;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.Boolean bool = this.getMonetizationNetwork;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        java.lang.Boolean bool2 = this.getMediationNetwork;
        int hashCode3 = (hashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        java.lang.Boolean bool3 = this.getCurrencyIso4217Code;
        int hashCode4 = (hashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        java.lang.Boolean bool4 = this.AFAdRevenueData;
        int hashCode5 = (hashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        java.lang.String str2 = this.component1;
        int hashCode6 = (hashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        java.lang.Boolean bool5 = this.component2;
        return ((hashCode6 + (bool5 != null ? bool5.hashCode() : 0)) * 31) + this.component4.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "AdvertisingIdData(advertisingId=" + this.getRevenue + ", isLimited=" + this.getMonetizationNetwork + ", isEnabled=" + this.getMediationNetwork + ", isGaidWithGps=" + this.getCurrencyIso4217Code + ", isGaidWithSamsungCloudDev=" + this.AFAdRevenueData + ", gaidError=" + this.component1 + ", retry=" + this.component2 + ", metadata=" + this.component4 + ")";
    }

    public /* synthetic */ AFh1pSDK(java.lang.String str, java.lang.Boolean bool, java.lang.Boolean bool2, java.lang.Boolean bool3, java.lang.Boolean bool4, java.lang.String str2, java.lang.Boolean bool5, java.util.Map map, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : str, (i9 & 2) != 0 ? null : bool, (i9 & 4) != 0 ? null : bool2, (i9 & 8) != 0 ? null : bool3, (i9 & 16) != 0 ? null : bool4, (i9 & 32) != 0 ? null : str2, (i9 & 64) != 0 ? null : bool5, (i9 & 128) != 0 ? new java.util.HashMap() : map);
    }

    public AFh1pSDK() {
        this(null, null, null, null, null, null, null, null, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE, null);
    }
}
