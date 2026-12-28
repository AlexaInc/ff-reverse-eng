package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1ySDK {
    public final float AFAdRevenueData;

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component3;
    public final int getCurrencyIso4217Code;

    @org.jetbrains.annotations.NotNull
    public java.util.List<java.lang.String> getMediationNetwork;

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMonetizationNetwork;
    public long getRevenue;

    public AFi1ySDK(long j9, float f9, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> list, int i9, @org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        this.getRevenue = j9;
        this.AFAdRevenueData = f9;
        this.getMediationNetwork = list;
        this.getCurrencyIso4217Code = i9;
        this.getMonetizationNetwork = str;
        this.component3 = str2;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.Intrinsics.a(com.appsflyer.internal.AFi1ySDK.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.Intrinsics.d(obj, "");
        com.appsflyer.internal.AFi1ySDK aFi1ySDK = (com.appsflyer.internal.AFi1ySDK) obj;
        return this.getRevenue == aFi1ySDK.getRevenue && this.AFAdRevenueData == aFi1ySDK.AFAdRevenueData && kotlin.jvm.internal.Intrinsics.a(this.getMediationNetwork, aFi1ySDK.getMediationNetwork) && this.getCurrencyIso4217Code == aFi1ySDK.getCurrencyIso4217Code && kotlin.jvm.internal.Intrinsics.a(this.getMonetizationNetwork, aFi1ySDK.getMonetizationNetwork) && kotlin.jvm.internal.Intrinsics.a(this.component3, aFi1ySDK.component3);
    }

    public final boolean getMonetizationNetwork() {
        long millis = java.util.concurrent.TimeUnit.SECONDS.toMillis(this.getRevenue);
        com.appsflyer.internal.AFa1uSDK monetizationNetwork = com.appsflyer.internal.AFa1uSDK.getMonetizationNetwork();
        return millis > ((com.appsflyer.internal.AFc1bSDK) com.appsflyer.internal.AFa1uSDK.getRevenue(new java.lang.Object[]{monetizationNetwork}, 389316487, -389316474, java.lang.System.identityHashCode(monetizationNetwork))).component4().getCurrencyIso4217Code();
    }

    public final int hashCode() {
        return (((((((((Y0.u.a(this.getRevenue) * 31) + java.lang.Float.floatToIntBits(this.AFAdRevenueData)) * 31) + this.getMediationNetwork.hashCode()) * 31) + this.getCurrencyIso4217Code) * 31) + this.getMonetizationNetwork.hashCode()) * 31) + this.component3.hashCode();
    }
}
