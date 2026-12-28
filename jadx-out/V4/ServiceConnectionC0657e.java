package V4;

/* renamed from: V4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class ServiceConnectionC0657e implements android.content.ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ V4.C0658f f5083a;

    /* synthetic */ ServiceConnectionC0657e(V4.C0658f c0658f, V4.AbstractC0656d abstractC0656d) {
        this.f5083a = c0658f;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        V4.z zVar;
        zVar = this.f5083a.f5086b;
        zVar.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f5083a.c().post(new V4.C0654b(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName componentName) {
        V4.z zVar;
        zVar = this.f5083a.f5086b;
        zVar.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f5083a.c().post(new V4.C0655c(this));
    }
}
