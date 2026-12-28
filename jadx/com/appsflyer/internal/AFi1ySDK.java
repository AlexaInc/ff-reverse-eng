package com.appsflyer.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFi1ySDK {
    public final float AFAdRevenueData;

    @NotNull
    public final String component3;
    public final int getCurrencyIso4217Code;

    @NotNull
    public List<String> getMediationNetwork;

    @NotNull
    public final String getMonetizationNetwork;
    public long getRevenue;

    public AFi1ySDK(long j5, float f5, @NotNull List<String> list, int i5, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.getRevenue = j5;
        this.AFAdRevenueData = f5;
        this.getMediationNetwork = list;
        this.getCurrencyIso4217Code = i5;
        this.getMonetizationNetwork = str;
        this.component3 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.a(AFi1ySDK.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.d(obj, "");
        AFi1ySDK aFi1ySDK = (AFi1ySDK) obj;
        return this.getRevenue == aFi1ySDK.getRevenue && this.AFAdRevenueData == aFi1ySDK.AFAdRevenueData && Intrinsics.a(this.getMediationNetwork, aFi1ySDK.getMediationNetwork) && this.getCurrencyIso4217Code == aFi1ySDK.getCurrencyIso4217Code && Intrinsics.a(this.getMonetizationNetwork, aFi1ySDK.getMonetizationNetwork) && Intrinsics.a(this.component3, aFi1ySDK.component3);
    }

    public final boolean getMonetizationNetwork() {
        long millis = TimeUnit.SECONDS.toMillis(this.getRevenue);
        AFa1uSDK monetizationNetwork = AFa1uSDK.getMonetizationNetwork();
        return millis > ((AFc1bSDK) AFa1uSDK.getRevenue(new Object[]{monetizationNetwork}, 389316487, -389316474, System.identityHashCode(monetizationNetwork))).component4().getCurrencyIso4217Code();
    }

    public final int hashCode() {
        return (((((((((Y0.u.a(this.getRevenue) * 31) + Float.floatToIntBits(this.AFAdRevenueData)) * 31) + this.getMediationNetwork.hashCode()) * 31) + this.getCurrencyIso4217Code) * 31) + this.getMonetizationNetwork.hashCode()) * 31) + this.component3.hashCode();
    }
}
