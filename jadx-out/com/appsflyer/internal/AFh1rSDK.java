package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFh1rSDK {

    @org.jetbrains.annotations.NotNull
    public final java.lang.String AFAdRevenueData;
    public final android.content.Intent getMediationNetwork;
    public final java.lang.String getMonetizationNetwork;

    public AFh1rSDK(@org.jetbrains.annotations.NotNull android.app.Activity activity, @org.jetbrains.annotations.NotNull com.appsflyer.internal.AFi1kSDK aFi1kSDK) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aFi1kSDK, "");
        this.getMediationNetwork = activity.getIntent();
        this.AFAdRevenueData = aFi1kSDK.getCurrencyIso4217Code(activity);
        this.getMonetizationNetwork = aFi1kSDK.getMediationNetwork(activity);
    }
}
