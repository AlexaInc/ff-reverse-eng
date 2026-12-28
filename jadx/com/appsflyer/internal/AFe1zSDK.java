package com.appsflyer.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFe1zSDK {

    @NotNull
    public final String AFAdRevenueData;

    @NotNull
    public final AFe1tSDK getCurrencyIso4217Code;
    public final String getRevenue;

    public AFe1zSDK(@NotNull String str, String str2, @NotNull AFe1tSDK aFe1tSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(aFe1tSDK, "");
        this.AFAdRevenueData = str;
        this.getRevenue = str2;
        this.getCurrencyIso4217Code = aFe1tSDK;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFe1zSDK)) {
            return false;
        }
        AFe1zSDK aFe1zSDK = (AFe1zSDK) obj;
        return Intrinsics.a(this.AFAdRevenueData, aFe1zSDK.AFAdRevenueData) && Intrinsics.a(this.getRevenue, aFe1zSDK.getRevenue) && this.getCurrencyIso4217Code == aFe1zSDK.getCurrencyIso4217Code;
    }

    public final int hashCode() {
        int hashCode = this.AFAdRevenueData.hashCode() * 31;
        String str = this.getRevenue;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.getCurrencyIso4217Code.hashCode();
    }

    @NotNull
    public final String toString() {
        return "HostMeta(name=" + this.AFAdRevenueData + ", prefix=" + this.getRevenue + ", method=" + this.getCurrencyIso4217Code + ")";
    }
}
