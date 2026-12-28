package x3;

/* renamed from: x3.P, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC3413P implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ x3.BinderC3416T f32180a;

    RunnableC3413P(x3.BinderC3416T binderC3416T) {
        this.f32180a = binderC3416T;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x3.InterfaceC3415S interfaceC3415S;
        interfaceC3415S = this.f32180a.f32190m;
        interfaceC3415S.b(new com.google.android.gms.common.ConnectionResult(4));
    }
}
