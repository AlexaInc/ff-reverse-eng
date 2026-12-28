package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AFi1oSDK extends com.appsflyer.internal.AFi1pSDK {
    private android.net.Network getCurrencyIso4217Code;

    @org.jetbrains.annotations.NotNull
    private java.lang.String getMediationNetwork;

    public static final class AFa1tSDK extends android.net.ConnectivityManager.NetworkCallback {
        AFa1tSDK() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(@org.jetbrains.annotations.NotNull android.net.Network network) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(network, "");
            com.appsflyer.internal.AFi1oSDK.this.getCurrencyIso4217Code = network;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@org.jetbrains.annotations.NotNull android.net.Network network) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(network, "");
            com.appsflyer.internal.AFi1oSDK.this.getCurrencyIso4217Code = network;
            com.appsflyer.internal.AFi1oSDK.this.getMediationNetwork = "NetworkLost";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFi1oSDK(@org.jetbrains.annotations.NotNull android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        this.getMediationNetwork = "unknown";
        com.appsflyer.internal.AFi1oSDK.AFa1tSDK aFa1tSDK = new com.appsflyer.internal.AFi1oSDK.AFa1tSDK();
        try {
            android.net.ConnectivityManager connectivityManager = this.AFAdRevenueData;
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(new android.net.NetworkRequest.Builder().build(), aFa1tSDK);
            }
        } catch (java.lang.Throwable th) {
            com.appsflyer.internal.AFh1ySDK.e$default(com.appsflyer.AFLogger.INSTANCE, com.appsflyer.internal.AFg1cSDK.DEVICE_DATA, "Error at attempt to register network callback with ConnectivityManager", th, true, false, false, false, 96, null);
        }
    }

    private static boolean y_(android.net.NetworkCapabilities networkCapabilities) {
        return (networkCapabilities == null || !networkCapabilities.hasTransport(4) || networkCapabilities.hasCapability(15)) ? false : true;
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    @org.jetbrains.annotations.NotNull
    protected final java.lang.String getCurrencyIso4217Code() {
        android.net.Network network = this.getCurrencyIso4217Code;
        if (network != null) {
            android.net.ConnectivityManager connectivityManager = this.AFAdRevenueData;
            android.net.NetworkCapabilities networkCapabilities = connectivityManager != null ? connectivityManager.getNetworkCapabilities(network) : null;
            if (networkCapabilities != null) {
                if (networkCapabilities.hasTransport(1)) {
                    return "WIFI";
                }
                if (networkCapabilities.hasTransport(0)) {
                    return "MOBILE";
                }
            }
        }
        return "unknown";
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    public final boolean getRevenue() {
        android.net.Network network = this.getCurrencyIso4217Code;
        if (network == null) {
            return false;
        }
        if (kotlin.jvm.internal.Intrinsics.a(this.getMediationNetwork, "NetworkLost")) {
            network = null;
        }
        if (network == null) {
            return false;
        }
        android.net.ConnectivityManager connectivityManager = this.AFAdRevenueData;
        android.net.NetworkCapabilities networkCapabilities = connectivityManager != null ? connectivityManager.getNetworkCapabilities(network) : null;
        if (networkCapabilities != null) {
            return y_(networkCapabilities);
        }
        return false;
    }
}
