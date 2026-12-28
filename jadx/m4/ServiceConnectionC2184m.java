package m4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import j$.util.Objects;

/* renamed from: m4.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class ServiceConnectionC2184m implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f21890a;

    /* synthetic */ ServiceConnectionC2184m(o oVar, AbstractC2185n abstractC2185n) {
        Objects.requireNonNull(oVar);
        this.f21890a = oVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C2175d c2175d;
        o oVar = this.f21890a;
        c2175d = oVar.f21893b;
        c2175d.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        oVar.c().post(new C2182k(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C2175d c2175d;
        o oVar = this.f21890a;
        c2175d = oVar.f21893b;
        c2175d.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        oVar.c().post(new C2183l(this));
    }
}
