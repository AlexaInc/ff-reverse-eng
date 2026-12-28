package x3;

/* renamed from: x3.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC2454A implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f23871a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2457D f23872b;

    RunnableC2454A(C2457D c2457d, int i5) {
        this.f23871a = i5;
        this.f23872b = c2457d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23872b.l(this.f23871a);
    }
}
