package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFc1vSDK {

    @org.jetbrains.annotations.NotNull
    final java.util.List<com.appsflyer.internal.AFe1mSDK> AFAdRevenueData;

    @org.jetbrains.annotations.NotNull
    final java.lang.String getCurrencyIso4217Code;
    final int getMediationNetwork;

    /* JADX WARN: Multi-variable type inference failed */
    public AFc1vSDK(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.util.List<? extends com.appsflyer.internal.AFe1mSDK> list, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "");
        this.getCurrencyIso4217Code = str;
        this.AFAdRevenueData = list;
        this.getMediationNetwork = i9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFc1vSDK)) {
            return false;
        }
        com.appsflyer.internal.AFc1vSDK aFc1vSDK = (com.appsflyer.internal.AFc1vSDK) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.getCurrencyIso4217Code, aFc1vSDK.getCurrencyIso4217Code) && kotlin.jvm.internal.Intrinsics.a(this.AFAdRevenueData, aFc1vSDK.AFAdRevenueData) && this.getMediationNetwork == aFc1vSDK.getMediationNetwork;
    }

    public final int hashCode() {
        return (((this.getCurrencyIso4217Code.hashCode() * 31) + this.AFAdRevenueData.hashCode()) * 31) + this.getMediationNetwork;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "StorageConfigTypeEntry(cacheDirName=" + this.getCurrencyIso4217Code + ", eventTypes=" + this.AFAdRevenueData + ", maxCapacity=" + this.getMediationNetwork + ")";
    }
}
