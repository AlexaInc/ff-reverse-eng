package c1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final c1.i f12329a = new c1.i();

    public c1.i a() {
        return this.f12329a;
    }

    public void b() {
        if (!e()) {
            throw new java.lang.IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public void c(java.lang.Exception exc) {
        if (!f(exc)) {
            throw new java.lang.IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public void d(java.lang.Object obj) {
        if (!g(obj)) {
            throw new java.lang.IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    public boolean e() {
        return this.f12329a.H();
    }

    public boolean f(java.lang.Exception exc) {
        return this.f12329a.I(exc);
    }

    public boolean g(java.lang.Object obj) {
        return this.f12329a.J(obj);
    }
}
