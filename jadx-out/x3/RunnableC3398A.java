package x3;

/* renamed from: x3.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC3398A implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f32136a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ x3.C3401D f32137b;

    RunnableC3398A(x3.C3401D c3401d, int i9) {
        this.f32136a = i9;
        this.f32137b = c3401d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32137b.l(this.f32136a);
    }
}
