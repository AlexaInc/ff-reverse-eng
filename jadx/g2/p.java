package g2;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final o f18913a = new o();

    public final o a() {
        return this.f18913a;
    }

    public final void b() {
        if (!e()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public final void c(Exception exc) {
        if (!f(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public final void d(Object obj) {
        if (!g(obj)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    public final boolean e() {
        return this.f18913a.A();
    }

    public final boolean f(Exception exc) {
        return this.f18913a.B(exc);
    }

    public final boolean g(Object obj) {
        return this.f18913a.C(obj);
    }
}
