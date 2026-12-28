package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class j extends android.net.ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.unity3d.player.NetworkConnectivityNougat f22937a;

    public j(com.unity3d.player.NetworkConnectivityNougat networkConnectivityNougat) {
        this.f22937a = networkConnectivityNougat;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(android.net.Network network, android.net.NetworkCapabilities networkCapabilities) {
        super.onCapabilitiesChanged(network, networkCapabilities);
        boolean hasTransport = networkCapabilities.hasTransport(0);
        com.unity3d.player.NetworkConnectivityNougat networkConnectivityNougat = this.f22937a;
        if (hasTransport) {
            networkConnectivityNougat.f22847b = 1;
        } else {
            networkConnectivityNougat.f22847b = 2;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(android.net.Network network) {
        super.onLost(network);
        this.f22937a.f22847b = 0;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        super.onUnavailable();
        this.f22937a.f22847b = 0;
    }
}
