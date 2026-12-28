package x3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class i0 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ x3.AbstractC3425h f32247a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ java.lang.String f32248b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ x3.j0 f32249c;

    i0(x3.j0 j0Var, x3.AbstractC3425h abstractC3425h, java.lang.String str) {
        this.f32247a = abstractC3425h;
        this.f32248b = str;
        j$.util.Objects.requireNonNull(j0Var);
        this.f32249c = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.os.Bundle bundle;
        x3.j0 j0Var = this.f32249c;
        if (j0Var.k() > 0) {
            x3.AbstractC3425h abstractC3425h = this.f32247a;
            if (j0Var.l() != null) {
                bundle = j0Var.l().getBundle(this.f32248b);
            } else {
                bundle = null;
            }
            abstractC3425h.f(bundle);
        }
        if (j0Var.k() >= 2) {
            this.f32247a.j();
        }
        if (j0Var.k() >= 3) {
            this.f32247a.h();
        }
        if (j0Var.k() >= 4) {
            this.f32247a.k();
        }
        if (j0Var.k() >= 5) {
            this.f32247a.g();
        }
    }
}
