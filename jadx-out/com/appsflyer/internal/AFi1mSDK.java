package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1mSDK extends com.appsflyer.internal.AFi1pSDK {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFi1mSDK(@org.jetbrains.annotations.NotNull android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    @org.jetbrains.annotations.NotNull
    protected final java.lang.String getCurrencyIso4217Code() {
        android.net.ConnectivityManager connectivityManager = this.AFAdRevenueData;
        if (connectivityManager != null) {
            if (com.appsflyer.internal.AFi1pSDK.v_(connectivityManager.getNetworkInfo(1))) {
                return "WIFI";
            }
            if (com.appsflyer.internal.AFi1pSDK.v_(connectivityManager.getNetworkInfo(0))) {
                return "MOBILE";
            }
            android.net.NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                int type = activeNetworkInfo.getType();
                return type != 0 ? type != 1 ? "unknown" : "WIFI" : "MOBILE";
            }
        }
        return "unknown";
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    public final boolean getRevenue() {
        try {
            java.util.Enumeration<java.net.NetworkInterface> networkInterfaces = java.net.NetworkInterface.getNetworkInterfaces();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(networkInterfaces, "");
            java.util.ArrayList list = java.util.Collections.list(networkInterfaces);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "");
            if (g.x.a(list)) {
                if (!list.isEmpty()) {
                }
                return false;
            }
            int size = list.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = list.get(i9);
                i9++;
                java.net.NetworkInterface networkInterface = (java.net.NetworkInterface) obj;
                if (networkInterface.isUp() && kotlin.jvm.internal.Intrinsics.a(networkInterface.getName(), "tun0")) {
                    return true;
                }
            }
            return false;
        } catch (java.lang.Exception e9) {
            com.appsflyer.AFLogger.afErrorLog("Failed collecting ivc data", e9);
            return false;
        }
    }
}
