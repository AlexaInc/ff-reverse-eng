package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class NetworkConnectivityNougat extends com.unity3d.player.NetworkConnectivity {

    /* renamed from: b, reason: collision with root package name */
    private int f22847b;

    /* renamed from: c, reason: collision with root package name */
    private final com.unity3d.player.j f22848c;

    public NetworkConnectivityNougat(android.content.Context context) {
        super(context);
        this.f22847b = 0;
        com.unity3d.player.j jVar = new com.unity3d.player.j(this);
        this.f22848c = jVar;
        if (this.f22846a == null) {
            return;
        }
        this.f22847b = super.b();
        this.f22846a.registerDefaultNetworkCallback(jVar);
    }

    @Override // com.unity3d.player.NetworkConnectivity
    public final void a() {
        android.net.ConnectivityManager connectivityManager = this.f22846a;
        if (connectivityManager == null) {
            return;
        }
        connectivityManager.unregisterNetworkCallback(this.f22848c);
    }

    @Override // com.unity3d.player.NetworkConnectivity
    public final int b() {
        return this.f22847b;
    }
}
