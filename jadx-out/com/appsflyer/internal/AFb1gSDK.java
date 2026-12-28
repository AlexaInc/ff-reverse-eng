package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFb1gSDK {

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCurrencyIso4217Code;
    public final int getRevenue;

    public AFb1gSDK(int i9, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.getRevenue = i9;
        this.getCurrencyIso4217Code = str;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFb1gSDK)) {
            return false;
        }
        com.appsflyer.internal.AFb1gSDK aFb1gSDK = (com.appsflyer.internal.AFb1gSDK) obj;
        return this.getRevenue == aFb1gSDK.getRevenue && kotlin.jvm.internal.Intrinsics.a(this.getCurrencyIso4217Code, aFb1gSDK.getCurrencyIso4217Code);
    }

    public final int hashCode() {
        return (this.getRevenue * 31) + this.getCurrencyIso4217Code.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "AppSetIdModel(scope=" + this.getRevenue + ", id=" + this.getCurrencyIso4217Code + ")";
    }
}
