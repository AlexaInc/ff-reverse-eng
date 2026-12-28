package U3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c extends com.google.android.gms.common.internal.AbstractC1177c {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ int f4923T = 0;

    /* renamed from: K, reason: collision with root package name */
    private final h4.AbstractC2041f f4924K;

    /* renamed from: L, reason: collision with root package name */
    private final java.lang.String f4925L;

    /* renamed from: M, reason: collision with root package name */
    private com.google.android.gms.games.PlayerEntity f4926M;

    /* renamed from: N, reason: collision with root package name */
    private com.google.android.gms.games.GameEntity f4927N;

    /* renamed from: O, reason: collision with root package name */
    private final U3.i f4928O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f4929P;

    /* renamed from: Q, reason: collision with root package name */
    private final long f4930Q;

    /* renamed from: R, reason: collision with root package name */
    private final T3.u f4931R;

    /* renamed from: S, reason: collision with root package name */
    private final U3.j f4932S;

    public c(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, T3.u uVar, x3.InterfaceC3422e interfaceC3422e, x3.InterfaceC3427j interfaceC3427j, U3.j jVar) {
        super(context, looper, 1, c3512d, interfaceC3422e, interfaceC3427j);
        this.f4924K = new U3.u(this);
        this.f4929P = false;
        this.f4925L = c3512d.g();
        this.f4932S = (U3.j) z3.AbstractC3519k.l(jVar);
        U3.i d9 = U3.i.d(this, c3512d.f());
        this.f4928O = d9;
        this.f4930Q = hashCode();
        this.f4931R = uVar;
        boolean z9 = uVar.f4369h;
        if (c3512d.i() != null || (context instanceof android.app.Activity)) {
            d9.f(c3512d.i());
        }
    }

    private static void u0(android.os.RemoteException remoteException) {
        h4.AbstractC2073v0.g("GamesGmsClientImpl", "service died", remoteException);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final android.os.Bundle A() {
        java.lang.String locale = y().getResources().getConfiguration().locale.toString();
        android.os.Bundle a9 = this.f4931R.a();
        a9.putString("com.google.android.gms.games.key.gamePackageName", this.f4925L);
        a9.putString("com.google.android.gms.games.key.desiredLocale", locale);
        a9.putParcelable("com.google.android.gms.games.key.popupWindowToken", new com.google.android.gms.common.internal.BinderWrapper(this.f4928O.c()));
        if (!a9.containsKey("com.google.android.gms.games.key.API_VERSION")) {
            a9.putInt("com.google.android.gms.games.key.API_VERSION", 9);
        }
        a9.putBundle("com.google.android.gms.games.key.signInOptions", com.google.android.gms.signin.internal.a.o0(k0()));
        return a9;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String E() {
        return "com.google.android.gms.games.internal.IGamesService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final java.lang.String F() {
        return "com.google.android.gms.games.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final /* bridge */ /* synthetic */ void K(android.os.IInterface iInterface) {
        U3.h hVar = (U3.h) iInterface;
        super.K(hVar);
        if (this.f4929P) {
            this.f4928O.g();
            this.f4929P = false;
        }
        boolean z9 = this.f4931R.f4362a;
        try {
            hVar.M1(new U3.v(new com.google.android.gms.internal.games_v2.zzan(this.f4928O.e())), this.f4930Q);
        } catch (android.os.RemoteException e9) {
            u0(e9);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final void L(com.google.android.gms.common.ConnectionResult connectionResult) {
        super.L(connectionResult);
        this.f4929P = false;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final void N(int i9, android.os.IBinder iBinder, android.os.Bundle bundle, int i10) {
        if (i9 == 0) {
            i9 = 0;
            if (bundle != null) {
                bundle.setClassLoader(U3.c.class.getClassLoader());
                this.f4929P = bundle.getBoolean("show_welcome_popup");
                this.f4926M = (com.google.android.gms.games.PlayerEntity) bundle.getParcelable("com.google.android.gms.games.current_player");
                this.f4927N = (com.google.android.gms.games.GameEntity) bundle.getParcelable("com.google.android.gms.games.current_game");
            }
        }
        super.N(i9, iBinder, bundle, i10);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final boolean O() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final boolean T() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1177c, com.google.android.gms.common.api.a.f
    public final java.util.Set a() {
        return C();
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final void f(com.google.android.gms.common.internal.AbstractC1176b.c cVar) {
        this.f4926M = null;
        this.f4927N = null;
        super.f(cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final void g() {
        this.f4929P = false;
        if (i()) {
            try {
                this.f4924K.a();
                ((U3.h) D()).W1(this.f4930Q);
            } catch (android.os.RemoteException unused) {
                h4.AbstractC2073v0.f("GamesGmsClientImpl", "Failed to notify client disconnect.");
            }
        }
        super.g();
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final void h(com.google.android.gms.common.internal.AbstractC1176b.e eVar) {
        try {
            U3.w wVar = new U3.w(eVar);
            this.f4924K.a();
            try {
                ((U3.h) D()).R1(new U3.x(wVar));
            } catch (java.lang.SecurityException unused) {
                wVar.a(T3.e.b(4));
            }
        } catch (android.os.RemoteException unused2) {
            eVar.a();
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final int k() {
        return com.google.android.gms.common.AbstractC1180j.f16027a;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b, com.google.android.gms.common.api.a.f
    public final boolean n() {
        if (this.f4931R.f4377y.b()) {
            return false;
        }
        java.lang.String str = this.f4931R.f4373l;
        return true;
    }

    public final void o0(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, java.lang.String str, boolean z9) {
        ((U3.h) D()).N1(new U3.B(taskCompletionSource), str, z9);
    }

    public final void p0(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, java.lang.String str) {
        try {
            ((U3.h) D()).O1(taskCompletionSource == null ? null : new U3.z(taskCompletionSource), str, this.f4928O.c(), this.f4928O.b());
        } catch (java.lang.SecurityException e9) {
            T3.g.b(taskCompletionSource, e9);
        }
    }

    public final void q0(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, java.lang.String str, int i9) {
        try {
            ((U3.h) D()).P1(taskCompletionSource == null ? null : new U3.y(taskCompletionSource), str, i9, this.f4928O.c(), this.f4928O.b());
        } catch (java.lang.SecurityException e9) {
            T3.g.b(taskCompletionSource, e9);
        }
    }

    final void r0(android.os.IBinder iBinder, android.os.Bundle bundle) {
        if (i()) {
            if (this.f4931R.f4377y.d() && this.f4932S.c()) {
                return;
            }
            try {
                ((U3.h) D()).Q1(iBinder, bundle);
                this.f4932S.b();
            } catch (android.os.RemoteException e9) {
                u0(e9);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    protected final /* synthetic */ android.os.IInterface s(android.os.IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.games.internal.IGamesService");
        return queryLocalInterface instanceof U3.h ? (U3.h) queryLocalInterface : new U3.h(iBinder);
    }

    public final void s0(U3.p pVar) {
        pVar.e(this.f4928O);
    }

    public final void t0(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, java.lang.String str) {
        try {
            ((U3.h) D()).S1(taskCompletionSource == null ? null : new U3.z(taskCompletionSource), str, this.f4928O.c(), this.f4928O.b());
        } catch (java.lang.SecurityException e9) {
            T3.g.b(taskCompletionSource, e9);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final com.google.android.gms.common.Feature[] v() {
        return T3.m.f4355h;
    }

    final void v0() {
        if (i()) {
            try {
                ((U3.h) D()).V1();
            } catch (android.os.RemoteException e9) {
                u0(e9);
            }
        }
    }

    public final void w0(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, java.lang.String str, int i9) {
        try {
            ((U3.h) D()).X1(taskCompletionSource == null ? null : new U3.y(taskCompletionSource), str, i9, this.f4928O.c(), this.f4928O.b());
        } catch (java.lang.SecurityException e9) {
            T3.g.b(taskCompletionSource, e9);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC1176b
    public final android.os.Bundle x() {
        return null;
    }

    public final void x0(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, boolean z9) {
        try {
            ((U3.h) D()).Y1(new U3.A(taskCompletionSource), z9);
        } catch (java.lang.SecurityException e9) {
            T3.g.b(taskCompletionSource, e9);
        }
    }
}
