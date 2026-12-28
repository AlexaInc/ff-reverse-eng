package H6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class p {

    /* renamed from: h, reason: collision with root package name */
    public static final H6.p.a f1468h = new H6.p.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final H6.l f1469a;

    /* renamed from: b, reason: collision with root package name */
    private final s7.InterfaceC3236i f1470b;

    /* renamed from: c, reason: collision with root package name */
    private final I6.b f1471c;

    /* renamed from: d, reason: collision with root package name */
    private final H6.r.e f1472d;

    /* renamed from: e, reason: collision with root package name */
    private final H6.r f1473e;

    /* renamed from: f, reason: collision with root package name */
    private final s7.InterfaceC3236i f1474f;

    /* renamed from: g, reason: collision with root package name */
    private final s7.InterfaceC3236i f1475g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends G7.n implements kotlin.jvm.functions.Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Q6.a invoke() {
            return new Q6.a(H6.p.this);
        }
    }

    static final class c extends G7.n implements kotlin.jvm.functions.Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final N6.f invoke() {
            return new N6.f(new N6.g(H6.p.this.h()));
        }
    }

    static final class d extends G7.n implements kotlin.jvm.functions.Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final S6.i invoke() {
            return new S6.i(new S6.i.b(H6.p.this.h().d()), H6.p.this.h().p(), H6.p.this.h().o(), 0.0f, null, 24, null);
        }
    }

    public p(H6.l config) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        this.f1469a = config;
        this.f1470b = s7.AbstractC3237j.a(new H6.p.d());
        this.f1471c = new I6.b();
        this.f1472d = new H6.r.e();
        this.f1473e = config.t();
        this.f1474f = s7.AbstractC3237j.a(new H6.p.c());
        this.f1475g = s7.AbstractC3237j.a(new H6.p.b());
    }

    private final S6.i k() {
        return (S6.i) this.f1470b.getValue();
    }

    private final java.lang.String m(java.lang.String str) {
        return kotlin.text.StringsKt.K0(str, io.jsonwebtoken.JwtParser.SEPARATOR_CHAR, null, 2, null);
    }

    protected J6.c a(H6.x call, H6.o oVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(call, "call");
        return new J6.h(this, i(), new N6.h.a().h(call), (java.lang.String) this.f1469a.h().getValue(), this.f1469a.k(), oVar);
    }

    protected J6.e b(H6.v call, H6.q qVar, H6.o oVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(call, "call");
        return new J6.e(this, i(), call, qVar, oVar);
    }

    protected J6.l c(H6.x call, J6.c chainCall) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(call, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chainCall, "chainCall");
        return new J6.l(this, call.h(), U6.a.f4982a, chainCall);
    }

    protected J6.m d(int i9, J6.c chainCall) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chainCall, "chainCall");
        return new J6.m(this, i9, chainCall, this.f1472d);
    }

    public final java.lang.Object e(H6.v call, H6.q qVar, H6.o oVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(call, "call");
        return g(p(call, b(call, qVar, oVar)));
    }

    public final java.lang.Object f(H6.x call, H6.o oVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(call, "call");
        return g(q(call, a(call, oVar)));
    }

    public java.lang.Object g(J6.c cc) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cc, "cc");
        java.lang.Object a9 = cc.a(new J6.b());
        kotlin.jvm.internal.Intrinsics.c(a9);
        return a9;
    }

    public final H6.l h() {
        return this.f1469a;
    }

    public N6.f i() {
        return (N6.f) this.f1474f.getValue();
    }

    public final H6.n j() {
        return null;
    }

    public final H6.r l() {
        return this.f1473e;
    }

    public final void n(java.util.List credentials) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(credentials, "credentials");
        i().t(credentials);
    }

    public final void o(s7.InterfaceC3236i credentials) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(credentials, "credentials");
        i().u(credentials);
    }

    protected J6.c p(H6.v call, J6.c chainCall) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(call, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chainCall, "chainCall");
        J6.m d9 = d(call.b(), chainCall);
        return call.b() > 0 ? new J6.d(this, call.b(), d9) : d9;
    }

    protected J6.c q(H6.x call, J6.c chainCall) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(call, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chainCall, "chainCall");
        if (!call.i()) {
            chainCall = d(call.h(), chainCall);
        }
        J6.f fVar = new J6.f(this, call.f(), k(), new J6.k(this, m(call.f()), k(), new J6.i(this, call.f(), k(), c(call, new J6.g(this, new J6.a(this, chainCall, call, this.f1469a.b()), 1)))));
        return call.h() > 0 ? new J6.d(this, call.h(), fVar) : fVar;
    }
}
