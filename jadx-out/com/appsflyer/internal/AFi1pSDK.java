package com.appsflyer.internal;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFi1pSDK {

    @org.jetbrains.annotations.NotNull
    public static final com.appsflyer.internal.AFi1pSDK.AFa1ySDK AFa1ySDK = new com.appsflyer.internal.AFi1pSDK.AFa1ySDK(null);
    android.net.ConnectivityManager AFAdRevenueData;
    private final android.telephony.TelephonyManager getCurrencyIso4217Code;

    @kotlin.Metadata
    public static final class AFa1ySDK {
        private AFa1ySDK() {
        }

        public /* synthetic */ AFa1ySDK(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AFi1pSDK(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        java.lang.Object systemService = context.getSystemService("connectivity");
        this.AFAdRevenueData = systemService instanceof android.net.ConnectivityManager ? (android.net.ConnectivityManager) systemService : null;
        java.lang.Object systemService2 = context.getSystemService("phone");
        this.getCurrencyIso4217Code = systemService2 instanceof android.telephony.TelephonyManager ? (android.telephony.TelephonyManager) systemService2 : null;
    }

    protected static boolean v_(android.net.NetworkInfo networkInfo) {
        if (networkInfo != null) {
            return networkInfo.isConnectedOrConnecting();
        }
        return false;
    }

    @org.jetbrains.annotations.NotNull
    public final com.appsflyer.internal.AFi1tSDK AFAdRevenueData() {
        java.lang.Throwable th;
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3 = null;
        try {
            android.telephony.TelephonyManager telephonyManager = this.getCurrencyIso4217Code;
            if (telephonyManager != null) {
                str2 = telephonyManager.getSimOperatorName();
                try {
                    str3 = telephonyManager.getNetworkOperatorName();
                    if (str3 != null) {
                        if (str3.length() == 0) {
                        }
                    }
                    if (telephonyManager.getPhoneType() == 2) {
                        str3 = "CDMA";
                    }
                } catch (java.lang.Throwable th2) {
                    str = str3;
                    str3 = str2;
                    th = th2;
                    com.appsflyer.AFLogger.afErrorLog("Exception while collecting network info. ", th);
                    str2 = str3;
                    str3 = str;
                    return new com.appsflyer.internal.AFi1tSDK(getCurrencyIso4217Code(), str3, str2, getRevenue());
                }
            } else {
                str2 = null;
            }
        } catch (java.lang.Throwable th3) {
            th = th3;
            str = null;
        }
        return new com.appsflyer.internal.AFi1tSDK(getCurrencyIso4217Code(), str3, str2, getRevenue());
    }

    @org.jetbrains.annotations.NotNull
    protected abstract java.lang.String getCurrencyIso4217Code();

    public abstract boolean getRevenue();
}
