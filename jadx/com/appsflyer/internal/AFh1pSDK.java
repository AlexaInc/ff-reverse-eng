package com.appsflyer.internal;

import com.appff.haptic.base.Utils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFh1pSDK {
    public Boolean AFAdRevenueData;
    public String component1;
    public Boolean component2;

    @NotNull
    public Map<String, Object> component4;
    public Boolean getCurrencyIso4217Code;
    public Boolean getMediationNetwork;
    public Boolean getMonetizationNetwork;
    public String getRevenue;

    private AFh1pSDK(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str2, Boolean bool5, @NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.getRevenue = str;
        this.getMonetizationNetwork = bool;
        this.getMediationNetwork = bool2;
        this.getCurrencyIso4217Code = bool3;
        this.AFAdRevenueData = bool4;
        this.component1 = str2;
        this.component2 = bool5;
        this.component4 = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AFh1pSDK)) {
            return false;
        }
        AFh1pSDK aFh1pSDK = (AFh1pSDK) obj;
        return Intrinsics.a(this.getRevenue, aFh1pSDK.getRevenue) && Intrinsics.a(this.getMonetizationNetwork, aFh1pSDK.getMonetizationNetwork) && Intrinsics.a(this.getMediationNetwork, aFh1pSDK.getMediationNetwork) && Intrinsics.a(this.getCurrencyIso4217Code, aFh1pSDK.getCurrencyIso4217Code) && Intrinsics.a(this.AFAdRevenueData, aFh1pSDK.AFAdRevenueData) && Intrinsics.a(this.component1, aFh1pSDK.component1) && Intrinsics.a(this.component2, aFh1pSDK.component2) && Intrinsics.a(this.component4, aFh1pSDK.component4);
    }

    public final int hashCode() {
        String str = this.getRevenue;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.getMonetizationNetwork;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.getMediationNetwork;
        int hashCode3 = (hashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.getCurrencyIso4217Code;
        int hashCode4 = (hashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.AFAdRevenueData;
        int hashCode5 = (hashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str2 = this.component1;
        int hashCode6 = (hashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool5 = this.component2;
        return ((hashCode6 + (bool5 != null ? bool5.hashCode() : 0)) * 31) + this.component4.hashCode();
    }

    @NotNull
    public final String toString() {
        return "AdvertisingIdData(advertisingId=" + this.getRevenue + ", isLimited=" + this.getMonetizationNetwork + ", isEnabled=" + this.getMediationNetwork + ", isGaidWithGps=" + this.getCurrencyIso4217Code + ", isGaidWithSamsungCloudDev=" + this.AFAdRevenueData + ", gaidError=" + this.component1 + ", retry=" + this.component2 + ", metadata=" + this.component4 + ")";
    }

    public /* synthetic */ AFh1pSDK(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str2, Boolean bool5, Map map, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : str, (i5 & 2) != 0 ? null : bool, (i5 & 4) != 0 ? null : bool2, (i5 & 8) != 0 ? null : bool3, (i5 & 16) != 0 ? null : bool4, (i5 & 32) != 0 ? null : str2, (i5 & 64) != 0 ? null : bool5, (i5 & 128) != 0 ? new HashMap() : map);
    }

    public AFh1pSDK() {
        this(null, null, null, null, null, null, null, null, Utils.MAX_STRENGTH_VALUE, null);
    }
}
