package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFf1aSDK {
    public final long getCurrencyIso4217Code;
    public final boolean getMediationNetwork;

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMonetizationNetwork;

    public AFf1aSDK(@org.jetbrains.annotations.NotNull java.lang.String str, long j9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.getMonetizationNetwork = str;
        this.getCurrencyIso4217Code = j9;
        this.getMediationNetwork = z9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.appsflyer.internal.AFf1aSDK)) {
            return false;
        }
        com.appsflyer.internal.AFf1aSDK aFf1aSDK = (com.appsflyer.internal.AFf1aSDK) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.getMonetizationNetwork, aFf1aSDK.getMonetizationNetwork) && this.getCurrencyIso4217Code == aFf1aSDK.getCurrencyIso4217Code && this.getMediationNetwork == aFf1aSDK.getMediationNetwork;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = ((this.getMonetizationNetwork.hashCode() * 31) + Y0.u.a(this.getCurrencyIso4217Code)) * 31;
        boolean z9 = this.getMediationNetwork;
        int i9 = z9;
        if (z9 != 0) {
            i9 = 1;
        }
        return hashCode + i9;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String toString() {
        return "AFUninstallToken(token=" + this.getMonetizationNetwork + ", receivedTime=" + this.getCurrencyIso4217Code + ", isQueued=" + this.getMediationNetwork + ")";
    }
}
