package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class GoogleApi implements com.google.android.gms.common.api.HasApiKey {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f15782a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15783b;

    /* renamed from: c, reason: collision with root package name */
    private final I3.a f15784c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f15785d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.d f15786e;

    /* renamed from: f, reason: collision with root package name */
    private final x3.C3419b f15787f;

    /* renamed from: g, reason: collision with root package name */
    private final android.os.Looper f15788g;

    /* renamed from: h, reason: collision with root package name */
    private final int f15789h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.common.api.c f15790i;

    /* renamed from: j, reason: collision with root package name */
    private final x3.InterfaceC3431n f15791j;

    /* renamed from: k, reason: collision with root package name */
    protected final x3.C3423f f15792k;

    public static class a {

        /* renamed from: c, reason: collision with root package name */
        public static final com.google.android.gms.common.api.GoogleApi.a f15793c = new com.google.android.gms.common.api.GoogleApi.a.C0251a().a();

        /* renamed from: a, reason: collision with root package name */
        public final x3.InterfaceC3431n f15794a;

        /* renamed from: b, reason: collision with root package name */
        public final android.os.Looper f15795b;

        /* renamed from: com.google.android.gms.common.api.GoogleApi$a$a, reason: collision with other inner class name */
        public static class C0251a {

            /* renamed from: a, reason: collision with root package name */
            private x3.InterfaceC3431n f15796a;

            /* renamed from: b, reason: collision with root package name */
            private android.os.Looper f15797b;

            /* JADX WARN: Multi-variable type inference failed */
            public com.google.android.gms.common.api.GoogleApi.a a() {
                if (this.f15796a == null) {
                    this.f15796a = new x3.C3418a();
                }
                if (this.f15797b == null) {
                    this.f15797b = android.os.Looper.getMainLooper();
                }
                return new com.google.android.gms.common.api.GoogleApi.a(this.f15796a, this.f15797b);
            }

            public com.google.android.gms.common.api.GoogleApi.a.C0251a b(x3.InterfaceC3431n interfaceC3431n) {
                z3.AbstractC3519k.m(interfaceC3431n, "StatusExceptionMapper must not be null.");
                this.f15796a = interfaceC3431n;
                return this;
            }
        }

        private a(x3.InterfaceC3431n interfaceC3431n, android.accounts.Account account, android.os.Looper looper) {
            this.f15794a = interfaceC3431n;
            this.f15795b = looper;
        }
    }

    public GoogleApi(android.app.Activity activity, com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, com.google.android.gms.common.api.GoogleApi.a aVar2) {
        this(activity, activity, aVar, dVar, aVar2);
    }

    private final com.google.android.gms.common.api.internal.a u(int i9, com.google.android.gms.common.api.internal.a aVar) {
        aVar.l();
        this.f15792k.C(this, i9, aVar);
        return aVar;
    }

    private final com.google.android.gms.tasks.Task v(int i9, x3.AbstractC3433p abstractC3433p) {
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        this.f15792k.D(this, i9, abstractC3433p, taskCompletionSource, this.f15791j);
        return taskCompletionSource.a();
    }

    @Override // com.google.android.gms.common.api.HasApiKey
    public final x3.C3419b f() {
        return this.f15787f;
    }

    public com.google.android.gms.common.api.c g() {
        return this.f15790i;
    }

    protected z3.C3512d.a h() {
        java.util.Set set;
        com.google.android.gms.auth.api.signin.GoogleSignInAccount V02;
        z3.C3512d.a aVar = new z3.C3512d.a();
        com.google.android.gms.common.api.a.d dVar = this.f15786e;
        aVar.d((!(dVar instanceof com.google.android.gms.common.api.a.d.InterfaceC0253a) || (V02 = ((com.google.android.gms.common.api.a.d.InterfaceC0253a) dVar).V0()) == null) ? null : V02.J2());
        com.google.android.gms.common.api.a.d dVar2 = this.f15786e;
        if (dVar2 instanceof com.google.android.gms.common.api.a.d.InterfaceC0253a) {
            com.google.android.gms.auth.api.signin.GoogleSignInAccount V03 = ((com.google.android.gms.common.api.a.d.InterfaceC0253a) dVar2).V0();
            set = V03 == null ? java.util.Collections.EMPTY_SET : V03.Q2();
        } else {
            set = java.util.Collections.EMPTY_SET;
        }
        aVar.c(set);
        aVar.e(this.f15782a.getClass().getName());
        aVar.b(this.f15782a.getPackageName());
        return aVar;
    }

    public com.google.android.gms.tasks.Task i(x3.AbstractC3433p abstractC3433p) {
        return v(2, abstractC3433p);
    }

    public com.google.android.gms.tasks.Task j(x3.AbstractC3433p abstractC3433p) {
        return v(0, abstractC3433p);
    }

    public com.google.android.gms.common.api.internal.a k(com.google.android.gms.common.api.internal.a aVar) {
        u(1, aVar);
        return aVar;
    }

    public com.google.android.gms.tasks.Task l(x3.AbstractC3433p abstractC3433p) {
        return v(1, abstractC3433p);
    }

    protected java.lang.String m(android.content.Context context) {
        return null;
    }

    public com.google.android.gms.common.api.a.d n() {
        return this.f15786e;
    }

    public android.content.Context o() {
        return this.f15782a;
    }

    protected java.lang.String p() {
        return this.f15783b;
    }

    public android.os.Looper q() {
        return this.f15788g;
    }

    public final int r() {
        return this.f15789h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.gms.common.api.a.f s(android.os.Looper looper, x3.C3401D c3401d) {
        z3.C3512d a9 = h().a();
        com.google.android.gms.common.api.a.f a10 = ((com.google.android.gms.common.api.a.AbstractC0252a) z3.AbstractC3519k.l(this.f15785d.a())).a(this.f15782a, looper, a9, this.f15786e, c3401d, c3401d);
        I3.a aVar = this.f15784c;
        if (aVar != null && (a10 instanceof com.google.android.gms.common.internal.AbstractC1176b)) {
            ((com.google.android.gms.common.internal.AbstractC1176b) a10).P(aVar);
            return a10;
        }
        java.lang.String p9 = p();
        if (p9 != null && (a10 instanceof com.google.android.gms.common.internal.AbstractC1176b)) {
            ((com.google.android.gms.common.internal.AbstractC1176b) a10).Q(p9);
        }
        return a10;
    }

    public final x3.BinderC3416T t(android.content.Context context, android.os.Handler handler) {
        return new x3.BinderC3416T(context, handler, h().a());
    }

    private GoogleApi(android.content.Context context, android.app.Activity activity, com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, com.google.android.gms.common.api.GoogleApi.a aVar2) {
        I3.a aVar3;
        android.content.AttributionSource attributionSource;
        z3.AbstractC3519k.m(context, "Null context is not permitted.");
        z3.AbstractC3519k.m(aVar, "Api must not be null.");
        z3.AbstractC3519k.m(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        android.content.Context context2 = (android.content.Context) z3.AbstractC3519k.m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f15782a = context2;
        int i9 = android.os.Build.VERSION.SDK_INT;
        java.lang.String c9 = i9 >= 30 ? androidx.core.content.b.c(context) : m(context);
        this.f15783b = c9;
        if (i9 >= 31) {
            attributionSource = context.getAttributionSource();
            aVar3 = new I3.a(attributionSource);
        } else {
            aVar3 = null;
        }
        this.f15784c = aVar3;
        this.f15785d = aVar;
        this.f15786e = dVar;
        this.f15788g = aVar2.f15795b;
        x3.C3419b a9 = x3.C3419b.a(aVar, dVar, c9);
        this.f15787f = a9;
        this.f15790i = new x3.C3406I(this);
        x3.C3423f v9 = x3.C3423f.v(context2);
        this.f15792k = v9;
        this.f15789h = v9.l();
        this.f15791j = aVar2.f15794a;
        if (activity != null && !(activity instanceof com.google.android.gms.common.api.GoogleApiActivity) && android.os.Looper.myLooper() == android.os.Looper.getMainLooper()) {
            x3.C3439v.u(activity, v9, a9);
        }
        v9.H(this);
    }

    public GoogleApi(android.content.Context context, com.google.android.gms.common.api.a aVar, com.google.android.gms.common.api.a.d dVar, com.google.android.gms.common.api.GoogleApi.a aVar2) {
        this(context, null, aVar, dVar, aVar2);
    }
}
