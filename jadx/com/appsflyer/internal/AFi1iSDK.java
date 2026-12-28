package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFi1iSDK {
    public final long getCurrencyIso4217Code;
    public final String getMediationNetwork;
    public final String getMonetizationNetwork;
    public final long getRevenue;

    public AFi1iSDK(long j5, long j6, String str, String str2) {
        this.getRevenue = j5;
        this.getCurrencyIso4217Code = j6;
        this.getMonetizationNetwork = str;
        this.getMediationNetwork = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFi1iSDK)) {
            return false;
        }
        AFi1iSDK aFi1iSDK = (AFi1iSDK) obj;
        return this.getRevenue == aFi1iSDK.getRevenue && this.getCurrencyIso4217Code == aFi1iSDK.getCurrencyIso4217Code && Intrinsics.a(this.getMonetizationNetwork, aFi1iSDK.getMonetizationNetwork) && Intrinsics.a(this.getMediationNetwork, aFi1iSDK.getMediationNetwork);
    }

    public final int hashCode() {
        int a5 = ((Y0.u.a(this.getRevenue) * 31) + Y0.u.a(this.getCurrencyIso4217Code)) * 31;
        String str = this.getMonetizationNetwork;
        int hashCode = (a5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.getMediationNetwork;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "PlayIntegrityApiData(piaTimestamp=" + this.getRevenue + ", ttrMillis=" + this.getCurrencyIso4217Code + ", piaToken=" + this.getMonetizationNetwork + ", errorCode=" + this.getMediationNetwork + ")";
    }
}
