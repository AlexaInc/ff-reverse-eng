package x3;

/* renamed from: x3.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3425h {

    /* renamed from: a, reason: collision with root package name */
    protected final com.google.android.gms.common.api.internal.LifecycleFragment f32244a;

    protected AbstractC3425h(com.google.android.gms.common.api.internal.LifecycleFragment lifecycleFragment) {
        this.f32244a = lifecycleFragment;
    }

    public static com.google.android.gms.common.api.internal.LifecycleFragment c(android.app.Activity activity) {
        return d(new x3.C3424g(activity));
    }

    protected static com.google.android.gms.common.api.internal.LifecycleFragment d(x3.C3424g c3424g) {
        if (c3424g.a()) {
            return x3.k0.J1(c3424g.d());
        }
        if (c3424g.b()) {
            return x3.h0.b(c3424g.c());
        }
        throw new java.lang.IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public android.app.Activity b() {
        android.app.Activity c9 = this.f32244a.c();
        z3.AbstractC3519k.l(c9);
        return c9;
    }

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(android.os.Bundle bundle) {
    }

    public void i(android.os.Bundle bundle) {
    }

    public void e(int i9, int i10, android.content.Intent intent) {
    }

    public void a(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
    }
}
