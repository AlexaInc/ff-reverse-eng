package g2;

/* loaded from: /home/user/ff_apk/classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final g2.o f24113a = new g2.o();

    public final g2.o a() {
        return this.f24113a;
    }

    public final void b() {
        if (!e()) {
            throw new java.lang.IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public final void c(java.lang.Exception exc) {
        if (!f(exc)) {
            throw new java.lang.IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public final void d(java.lang.Object obj) {
        if (!g(obj)) {
            throw new java.lang.IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    public final boolean e() {
        return this.f24113a.A();
    }

    public final boolean f(java.lang.Exception exc) {
        return this.f24113a.B(exc);
    }

    public final boolean g(java.lang.Object obj) {
        return this.f24113a.C(obj);
    }
}
