package x3;

/* renamed from: x3.Q, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC3414Q implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.signin.internal.zak f32181a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ x3.BinderC3416T f32182b;

    RunnableC3414Q(x3.BinderC3416T binderC3416T, com.google.android.gms.signin.internal.zak zakVar) {
        this.f32181a = zakVar;
        this.f32182b = binderC3416T;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x3.BinderC3416T.O1(this.f32182b, this.f32181a);
    }
}
