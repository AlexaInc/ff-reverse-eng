package c;

/* renamed from: c.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RunnableC0941k implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12224a;

    public RunnableC0941k(c.C0922a0 c0922a0) {
        this.f12224a = c0922a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f12224a.i()) {
            c.C0922a0.K(this.f12224a);
        }
        if (this.f12224a.l()) {
            c.C0922a0.L(this.f12224a);
        }
        c.C0922a0.N(this.f12224a);
    }
}
