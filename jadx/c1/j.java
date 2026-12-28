package c1;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final i f9337a = new i();

    public i a() {
        return this.f9337a;
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public void c(Exception exc) {
        if (!f(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public void d(Object obj) {
        if (!g(obj)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    public boolean e() {
        return this.f9337a.H();
    }

    public boolean f(Exception exc) {
        return this.f9337a.I(exc);
    }

    public boolean g(Object obj) {
        return this.f9337a.J(obj);
    }
}
