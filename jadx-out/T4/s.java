package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class s implements android.content.ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ T4.t f4392a;

    /* synthetic */ s(T4.t tVar, T4.r rVar) {
        this.f4392a = tVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        T4.i iVar;
        iVar = this.f4392a.f4395b;
        iVar.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f4392a.c().post(new T4.p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName componentName) {
        T4.i iVar;
        iVar = this.f4392a.f4395b;
        iVar.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f4392a.c().post(new T4.q(this));
    }
}
