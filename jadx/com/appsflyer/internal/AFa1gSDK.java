package com.appsflyer.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFa1gSDK {

    @NotNull
    public static final AFa1vSDK AFa1vSDK = new AFa1vSDK(null);

    @NotNull
    final Map<String, Object> AFAdRevenueData;
    final AFa1hSDK getMediationNetwork;

    @Metadata
    public static final class AFa1vSDK {
        private AFa1vSDK() {
        }

        @NotNull
        public static AFa1gSDK AFAdRevenueData(@NotNull AFa1hSDK aFa1hSDK) {
            Intrinsics.checkNotNullParameter(aFa1hSDK, "");
            return new AFa1gSDK(new LinkedHashMap(), aFa1hSDK, null);
        }

        @NotNull
        public static AFa1gSDK getMediationNetwork(@NotNull AFh1jSDK aFh1jSDK) {
            Intrinsics.checkNotNullParameter(aFh1jSDK, "");
            Map<String, Object> map = aFh1jSDK.getCurrencyIso4217Code;
            Intrinsics.checkNotNullExpressionValue(map, "");
            AFa1hSDK aFa1hSDK = null;
            return new AFa1gSDK(map, aFa1hSDK, 2, aFa1hSDK);
        }

        public /* synthetic */ AFa1vSDK(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private AFa1gSDK(Map<String, Object> map, AFa1hSDK aFa1hSDK) {
        this.AFAdRevenueData = map;
        this.getMediationNetwork = aFa1hSDK;
    }

    @NotNull
    public static final AFa1gSDK AFAdRevenueData(@NotNull AFh1jSDK aFh1jSDK) {
        return AFa1vSDK.getMediationNetwork(aFh1jSDK);
    }

    @NotNull
    public static final AFa1gSDK getMonetizationNetwork(@NotNull AFa1hSDK aFa1hSDK) {
        return AFa1vSDK.AFAdRevenueData(aFa1hSDK);
    }

    public final void getCurrencyIso4217Code(@NotNull String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "");
        this.AFAdRevenueData.put(str, obj);
        AFa1hSDK aFa1hSDK = this.getMediationNetwork;
        if (aFa1hSDK != null) {
            aFa1hSDK.getMonetizationNetwork(this.AFAdRevenueData);
        }
    }

    public final boolean getCurrencyIso4217Code(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return this.AFAdRevenueData.containsKey(str);
    }

    /* synthetic */ AFa1gSDK(Map map, AFa1hSDK aFa1hSDK, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i5 & 2) != 0 ? null : aFa1hSDK);
    }

    public /* synthetic */ AFa1gSDK(Map map, AFa1hSDK aFa1hSDK, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, aFa1hSDK);
    }
}
