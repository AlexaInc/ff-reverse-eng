package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1nSDK implements com.appsflyer.internal.AFi1kSDK {
    private java.lang.String getMonetizationNetwork;

    private static java.lang.String getRevenue(android.app.Activity activity) {
        android.net.Uri k_ = com.appsflyer.internal.AFb1tSDK.k_(activity != null ? activity.getIntent() : null);
        java.lang.String obj = k_ != null ? k_.toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (getRevenue(obj)) {
            return null;
        }
        return obj;
    }

    @Override // com.appsflyer.internal.AFi1kSDK
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCurrencyIso4217Code(android.app.Activity activity) {
        android.net.Uri referrer = (activity == null || activity.getIntent() == null) ? null : android.os.Build.VERSION.SDK_INT >= 22 ? activity.getReferrer() : com.appsflyer.internal.AFb1tSDK.k_(activity.getIntent());
        java.lang.String obj = referrer != null ? referrer.toString() : null;
        return obj == null ? "" : obj;
    }

    @Override // com.appsflyer.internal.AFi1kSDK
    public final java.lang.String getMediationNetwork(android.app.Activity activity) {
        java.lang.String str = this.getMonetizationNetwork;
        this.getMonetizationNetwork = null;
        return (str == null || str.length() == 0) ? getRevenue(activity) : str;
    }

    @Override // com.appsflyer.internal.AFi1kSDK
    public final void getMonetizationNetwork(@org.jetbrains.annotations.NotNull android.app.Activity activity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "");
        java.lang.String str = this.getMonetizationNetwork;
        if (str == null || str.length() == 0) {
            this.getMonetizationNetwork = getRevenue(activity);
        }
    }

    private static boolean getRevenue(java.lang.String str) {
        return kotlin.text.StringsKt.J(str, "android-app://", false, 2, null);
    }
}
