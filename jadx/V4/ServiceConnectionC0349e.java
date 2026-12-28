package V4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: V4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class ServiceConnectionC0349e implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0350f f3002a;

    /* synthetic */ ServiceConnectionC0349e(C0350f c0350f, AbstractC0348d abstractC0348d) {
        this.f3002a = c0350f;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        z zVar;
        zVar = this.f3002a.f3005b;
        zVar.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f3002a.c().post(new C0346b(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        z zVar;
        zVar = this.f3002a.f3005b;
        zVar.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f3002a.c().post(new C0347c(this));
    }
}
