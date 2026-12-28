package m4;

/* renamed from: m4.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class ServiceConnectionC2946m implements android.content.ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ m4.o f28808a;

    /* synthetic */ ServiceConnectionC2946m(m4.o oVar, m4.AbstractC2947n abstractC2947n) {
        j$.util.Objects.requireNonNull(oVar);
        this.f28808a = oVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        m4.C2937d c2937d;
        m4.o oVar = this.f28808a;
        c2937d = oVar.f28811b;
        c2937d.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        oVar.c().post(new m4.C2944k(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName componentName) {
        m4.C2937d c2937d;
        m4.o oVar = this.f28808a;
        c2937d = oVar.f28811b;
        c2937d.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        oVar.c().post(new m4.C2945l(this));
    }
}
