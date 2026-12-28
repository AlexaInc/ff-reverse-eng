package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFd1sSDK {
    public static boolean getCurrencyIso4217Code(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        int mediationNetwork = com.appsflyer.internal.AFk1zSDK.getMediationNetwork(str);
        int mediationNetwork2 = com.appsflyer.internal.AFk1zSDK.getMediationNetwork(str2);
        kotlin.Pair<java.lang.Integer, java.lang.Integer> currencyIso4217Code = com.appsflyer.internal.AFd1rSDK.getCurrencyIso4217Code(str2);
        kotlin.Pair<java.lang.Integer, java.lang.Integer> monetizationNetwork = com.appsflyer.internal.AFd1rSDK.getMonetizationNetwork(str2);
        return (mediationNetwork2 == -1 || currencyIso4217Code != null) ? monetizationNetwork != null ? ((java.lang.Number) monetizationNetwork.c()).intValue() <= mediationNetwork && mediationNetwork <= ((java.lang.Number) monetizationNetwork.d()).intValue() : currencyIso4217Code != null && ((java.lang.Number) currencyIso4217Code.c()).intValue() <= mediationNetwork && mediationNetwork <= ((java.lang.Number) currencyIso4217Code.d()).intValue() : mediationNetwork2 == mediationNetwork;
    }
}
