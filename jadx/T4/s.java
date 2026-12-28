package T4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class s implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f2601a;

    /* synthetic */ s(t tVar, r rVar) {
        this.f2601a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        i iVar;
        iVar = this.f2601a.f2604b;
        iVar.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f2601a.c().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        i iVar;
        iVar = this.f2601a.f2604b;
        iVar.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f2601a.c().post(new q(this));
    }
}
