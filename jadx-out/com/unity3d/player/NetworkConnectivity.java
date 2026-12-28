package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class NetworkConnectivity extends android.app.Activity {

    /* renamed from: a, reason: collision with root package name */
    protected final android.net.ConnectivityManager f22846a;

    public NetworkConnectivity(android.content.Context context) {
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) context.getSystemService("connectivity");
        this.f22846a = connectivityManager;
        if (connectivityManager == null) {
            G6.w.a(6, "NetworkConnectivity: ConnectivityManager not found");
        }
    }

    public void a() {
    }

    public int b() {
        android.net.Network activeNetwork;
        android.net.NetworkCapabilities networkCapabilities;
        android.net.ConnectivityManager connectivityManager = this.f22846a;
        if (connectivityManager == null) {
            return 0;
        }
        if (com.unity3d.player.PlatformSupport.MARSHMALLOW_SUPPORT) {
            activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null && (networkCapabilities = this.f22846a.getNetworkCapabilities(activeNetwork)) != null) {
                return networkCapabilities.hasTransport(0) ? 1 : 2;
            }
        } else {
            android.net.NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                return activeNetworkInfo.getType() == 0 ? 1 : 2;
            }
        }
        return 0;
    }
}
