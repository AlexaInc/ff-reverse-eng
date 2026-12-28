package x3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class e0 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final x3.c0 f32217a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ x3.f0 f32218b;

    e0(x3.f0 f0Var, x3.c0 c0Var) {
        this.f32218b = f0Var;
        this.f32217a = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f32218b.f32239b) {
            com.google.android.gms.common.ConnectionResult b9 = this.f32217a.b();
            if (b9.M2()) {
                x3.f0 f0Var = this.f32218b;
                f0Var.f32244a.startActivityForResult(com.google.android.gms.common.api.GoogleApiActivity.a(f0Var.b(), (android.app.PendingIntent) z3.AbstractC3519k.l(b9.L2()), this.f32217a.a(), false), 1);
                return;
            }
            x3.f0 f0Var2 = this.f32218b;
            if (f0Var2.f32242e.getErrorResolutionIntent(f0Var2.b(), b9.J2(), null) != null) {
                x3.f0 f0Var3 = this.f32218b;
                f0Var3.f32242e.zag(f0Var3.b(), f0Var3.f32244a, b9.J2(), 2, this.f32218b);
                return;
            }
            if (b9.J2() != 18) {
                this.f32218b.l(b9, this.f32217a.a());
                return;
            }
            x3.f0 f0Var4 = this.f32218b;
            android.app.Dialog zab = f0Var4.f32242e.zab(f0Var4.b(), f0Var4);
            x3.f0 f0Var5 = this.f32218b;
            f0Var5.f32242e.zac(f0Var5.b().getApplicationContext(), new x3.d0(this, zab));
        }
    }
}
