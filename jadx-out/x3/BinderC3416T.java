package x3;

/* renamed from: x3.T, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class BinderC3416T extends t4.AbstractBinderC3287a implements com.google.android.gms.common.api.c.a, com.google.android.gms.common.api.c.b {

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0252a f32183n = s4.d.f30639c;

    /* renamed from: g, reason: collision with root package name */
    private final android.content.Context f32184g;

    /* renamed from: h, reason: collision with root package name */
    private final android.os.Handler f32185h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.AbstractC0252a f32186i;

    /* renamed from: j, reason: collision with root package name */
    private final java.util.Set f32187j;

    /* renamed from: k, reason: collision with root package name */
    private final z3.C3512d f32188k;

    /* renamed from: l, reason: collision with root package name */
    private s4.e f32189l;

    /* renamed from: m, reason: collision with root package name */
    private x3.InterfaceC3415S f32190m;

    public BinderC3416T(android.content.Context context, android.os.Handler handler, z3.C3512d c3512d) {
        com.google.android.gms.common.api.a.AbstractC0252a abstractC0252a = f32183n;
        this.f32184g = context;
        this.f32185h = handler;
        this.f32188k = (z3.C3512d) z3.AbstractC3519k.m(c3512d, "ClientSettings must not be null");
        this.f32187j = c3512d.h();
        this.f32186i = abstractC0252a;
    }

    static /* bridge */ /* synthetic */ void O1(x3.BinderC3416T binderC3416T, com.google.android.gms.signin.internal.zak zakVar) {
        com.google.android.gms.common.ConnectionResult I22 = zakVar.I2();
        if (I22.N2()) {
            com.google.android.gms.common.internal.zav zavVar = (com.google.android.gms.common.internal.zav) z3.AbstractC3519k.l(zakVar.J2());
            com.google.android.gms.common.ConnectionResult I23 = zavVar.I2();
            if (!I23.N2()) {
                java.lang.String valueOf = java.lang.String.valueOf(I23);
                android.util.Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new java.lang.Exception());
                binderC3416T.f32190m.b(I23);
                binderC3416T.f32189l.g();
                return;
            }
            binderC3416T.f32190m.c(zavVar.J2(), binderC3416T.f32187j);
        } else {
            binderC3416T.f32190m.b(I22);
        }
        binderC3416T.f32189l.g();
    }

    @Override // t4.InterfaceC3289c
    public final void M(com.google.android.gms.signin.internal.zak zakVar) {
        this.f32185h.post(new x3.RunnableC3414Q(this, zakVar));
    }

    public final void P1(x3.InterfaceC3415S interfaceC3415S) {
        s4.e eVar = this.f32189l;
        if (eVar != null) {
            eVar.g();
        }
        this.f32188k.m(java.lang.Integer.valueOf(java.lang.System.identityHashCode(this)));
        com.google.android.gms.common.api.a.AbstractC0252a abstractC0252a = this.f32186i;
        android.content.Context context = this.f32184g;
        android.os.Handler handler = this.f32185h;
        z3.C3512d c3512d = this.f32188k;
        this.f32189l = (s4.e) abstractC0252a.a(context, handler.getLooper(), c3512d, c3512d.j(), this, this);
        this.f32190m = interfaceC3415S;
        java.util.Set set = this.f32187j;
        if (set == null || set.isEmpty()) {
            this.f32185h.post(new x3.RunnableC3413P(this));
        } else {
            this.f32189l.p();
        }
    }

    public final void Q1() {
        s4.e eVar = this.f32189l;
        if (eVar != null) {
            eVar.g();
        }
    }

    @Override // x3.InterfaceC3422e
    public final void f(int i9) {
        this.f32190m.d(i9);
    }

    @Override // x3.InterfaceC3427j
    public final void g(com.google.android.gms.common.ConnectionResult connectionResult) {
        this.f32190m.b(connectionResult);
    }

    @Override // x3.InterfaceC3422e
    public final void k(android.os.Bundle bundle) {
        this.f32189l.o(this);
    }
}
