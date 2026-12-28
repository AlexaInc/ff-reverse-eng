package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFc1sSDK {

    @org.jetbrains.annotations.NotNull
    final java.util.List<com.appsflyer.internal.AFc1vSDK> getCurrencyIso4217Code;

    public AFc1sSDK(@org.jetbrains.annotations.NotNull java.util.List<com.appsflyer.internal.AFc1vSDK> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "");
        this.getCurrencyIso4217Code = list;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.appsflyer.internal.AFc1sSDK) && kotlin.jvm.internal.Intrinsics.a(this.getCurrencyIso4217Code, ((com.appsflyer.internal.AFc1sSDK) obj).getCurrencyIso4217Code);
    }

    public final int hashCode() {
        return this.getCurrencyIso4217Code.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "StorageConfig(typeEntries=" + this.getCurrencyIso4217Code + ")";
    }
}
