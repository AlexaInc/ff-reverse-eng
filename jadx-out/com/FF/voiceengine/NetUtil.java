package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public class NetUtil {
    public static final int NETWORK_TYPE_MOBILE = 2;
    public static final int NETWORK_TYPE_NO = -1;
    public static final int NETWORK_TYPE_WIFI = 1;

    public static int getNetworkState(android.content.Context context) {
        try {
            android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) context.getSystemService("connectivity");
            android.net.NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
            if (networkInfo != null && networkInfo.getState() == android.net.NetworkInfo.State.CONNECTED) {
                return 1;
            }
            android.net.NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
            if (networkInfo2 != null) {
                if (networkInfo2.getState() == android.net.NetworkInfo.State.CONNECTED) {
                    return 2;
                }
            }
            return -1;
        } catch (java.lang.Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }
}
