package c;

/* renamed from: c.e0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0584e0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0588g0 f9206a;

    public RunnableC0584e0(C0588g0 c0588g0) {
        this.f9206a = c0588g0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        D0 d02;
        C0588g0 c0588g0 = this.f9206a;
        a.e1 a5 = c0588g0.f9217b.a(c0588g0.f9216a);
        if (a5 == null || (d02 = a5.f3713x) == null) {
            return;
        }
        d02.onHideCustomView();
    }
}
