package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFe1wSDK {

    @org.jetbrains.annotations.NotNull
    final java.lang.String AFAdRevenueData;

    @org.jetbrains.annotations.NotNull
    final java.lang.String getRevenue;

    public AFe1wSDK(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        this.AFAdRevenueData = str;
        this.getRevenue = str2;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFe1wSDK)) {
            return false;
        }
        com.appsflyer.internal.AFe1wSDK aFe1wSDK = (com.appsflyer.internal.AFe1wSDK) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.AFAdRevenueData, aFe1wSDK.AFAdRevenueData) && kotlin.jvm.internal.Intrinsics.a(this.getRevenue, aFe1wSDK.getRevenue);
    }

    public final int hashCode() {
        return (this.AFAdRevenueData.hashCode() * 31) + this.getRevenue.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "HostConfig(prefix=" + this.AFAdRevenueData + ", host=" + this.getRevenue + ")";
    }
}
