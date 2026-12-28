package androidx.work;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: u, reason: collision with root package name */
    public static final androidx.work.a.b f11656u = new androidx.work.a.b(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f11657a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext f11658b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.Executor f11659c;

    /* renamed from: d, reason: collision with root package name */
    private final P0.InterfaceC0563b f11660d;

    /* renamed from: e, reason: collision with root package name */
    private final P0.P f11661e;

    /* renamed from: f, reason: collision with root package name */
    private final P0.AbstractC0574m f11662f;

    /* renamed from: g, reason: collision with root package name */
    private final P0.G f11663g;

    /* renamed from: h, reason: collision with root package name */
    private final V.a f11664h;

    /* renamed from: i, reason: collision with root package name */
    private final V.a f11665i;

    /* renamed from: j, reason: collision with root package name */
    private final V.a f11666j;

    /* renamed from: k, reason: collision with root package name */
    private final V.a f11667k;

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.String f11668l;

    /* renamed from: m, reason: collision with root package name */
    private final int f11669m;

    /* renamed from: n, reason: collision with root package name */
    private final int f11670n;

    /* renamed from: o, reason: collision with root package name */
    private final int f11671o;

    /* renamed from: p, reason: collision with root package name */
    private final int f11672p;

    /* renamed from: q, reason: collision with root package name */
    private final int f11673q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f11674r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f11675s;

    /* renamed from: t, reason: collision with root package name */
    private final P0.I f11676t;

    /* renamed from: androidx.work.a$a, reason: collision with other inner class name */
    public static final class C0196a {

        /* renamed from: a, reason: collision with root package name */
        private java.util.concurrent.Executor f11677a;

        /* renamed from: b, reason: collision with root package name */
        private kotlin.coroutines.CoroutineContext f11678b;

        /* renamed from: c, reason: collision with root package name */
        private P0.P f11679c;

        /* renamed from: d, reason: collision with root package name */
        private P0.AbstractC0574m f11680d;

        /* renamed from: e, reason: collision with root package name */
        private java.util.concurrent.Executor f11681e;

        /* renamed from: f, reason: collision with root package name */
        private P0.InterfaceC0563b f11682f;

        /* renamed from: g, reason: collision with root package name */
        private P0.G f11683g;

        /* renamed from: h, reason: collision with root package name */
        private V.a f11684h;

        /* renamed from: i, reason: collision with root package name */
        private V.a f11685i;

        /* renamed from: j, reason: collision with root package name */
        private V.a f11686j;

        /* renamed from: k, reason: collision with root package name */
        private V.a f11687k;

        /* renamed from: l, reason: collision with root package name */
        private java.lang.String f11688l;

        /* renamed from: n, reason: collision with root package name */
        private int f11690n;

        /* renamed from: s, reason: collision with root package name */
        private P0.I f11695s;

        /* renamed from: m, reason: collision with root package name */
        private int f11689m = 4;

        /* renamed from: o, reason: collision with root package name */
        private int f11691o = com.google.protobuf.Reader.READ_DONE;

        /* renamed from: p, reason: collision with root package name */
        private int f11692p = 20;

        /* renamed from: q, reason: collision with root package name */
        private int f11693q = 8;

        /* renamed from: r, reason: collision with root package name */
        private boolean f11694r = true;

        public final androidx.work.a a() {
            return new androidx.work.a(this);
        }

        public final P0.InterfaceC0563b b() {
            return this.f11682f;
        }

        public final int c() {
            return this.f11693q;
        }

        public final java.lang.String d() {
            return this.f11688l;
        }

        public final java.util.concurrent.Executor e() {
            return this.f11677a;
        }

        public final V.a f() {
            return this.f11684h;
        }

        public final P0.AbstractC0574m g() {
            return this.f11680d;
        }

        public final int h() {
            return this.f11689m;
        }

        public final boolean i() {
            return this.f11694r;
        }

        public final int j() {
            return this.f11691o;
        }

        public final int k() {
            return this.f11692p;
        }

        public final int l() {
            return this.f11690n;
        }

        public final P0.G m() {
            return this.f11683g;
        }

        public final V.a n() {
            return this.f11685i;
        }

        public final java.util.concurrent.Executor o() {
            return this.f11681e;
        }

        public final P0.I p() {
            return this.f11695s;
        }

        public final kotlin.coroutines.CoroutineContext q() {
            return this.f11678b;
        }

        public final V.a r() {
            return this.f11687k;
        }

        public final P0.P s() {
            return this.f11679c;
        }

        public final V.a t() {
            return this.f11686j;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public a(androidx.work.a.C0196a builder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(builder, "builder");
        kotlin.coroutines.CoroutineContext q9 = builder.q();
        java.util.concurrent.Executor e9 = builder.e();
        if (e9 == null) {
            e9 = q9 != null ? P0.AbstractC0564c.d(q9) : null;
            if (e9 == null) {
                e9 = P0.AbstractC0564c.e(false);
            }
        }
        this.f11657a = e9;
        this.f11658b = q9 == null ? builder.e() != null ? O7.AbstractC0535j0.b(e9) : O7.X.a() : q9;
        this.f11674r = builder.o() == null;
        java.util.concurrent.Executor o9 = builder.o();
        this.f11659c = o9 == null ? P0.AbstractC0564c.e(true) : o9;
        P0.InterfaceC0563b b9 = builder.b();
        this.f11660d = b9 == null ? new P0.H() : b9;
        P0.P s9 = builder.s();
        this.f11661e = s9 == null ? P0.C0568g.f3249a : s9;
        P0.AbstractC0574m g9 = builder.g();
        this.f11662f = g9 == null ? P0.w.f3287a : g9;
        P0.G m9 = builder.m();
        this.f11663g = m9 == null ? new Q0.C0587e() : m9;
        this.f11669m = builder.h();
        this.f11670n = builder.l();
        this.f11671o = builder.j();
        this.f11673q = android.os.Build.VERSION.SDK_INT == 23 ? builder.k() / 2 : builder.k();
        this.f11664h = builder.f();
        this.f11665i = builder.n();
        this.f11666j = builder.t();
        this.f11667k = builder.r();
        this.f11668l = builder.d();
        this.f11672p = builder.c();
        this.f11675s = builder.i();
        P0.I p9 = builder.p();
        this.f11676t = p9 == null ? P0.AbstractC0564c.f() : p9;
    }

    public final P0.InterfaceC0563b a() {
        return this.f11660d;
    }

    public final int b() {
        return this.f11672p;
    }

    public final java.lang.String c() {
        return this.f11668l;
    }

    public final java.util.concurrent.Executor d() {
        return this.f11657a;
    }

    public final V.a e() {
        return this.f11664h;
    }

    public final P0.AbstractC0574m f() {
        return this.f11662f;
    }

    public final int g() {
        return this.f11671o;
    }

    public final int h() {
        return this.f11673q;
    }

    public final int i() {
        return this.f11670n;
    }

    public final int j() {
        return this.f11669m;
    }

    public final P0.G k() {
        return this.f11663g;
    }

    public final V.a l() {
        return this.f11665i;
    }

    public final java.util.concurrent.Executor m() {
        return this.f11659c;
    }

    public final P0.I n() {
        return this.f11676t;
    }

    public final kotlin.coroutines.CoroutineContext o() {
        return this.f11658b;
    }

    public final V.a p() {
        return this.f11667k;
    }

    public final P0.P q() {
        return this.f11661e;
    }

    public final V.a r() {
        return this.f11666j;
    }

    public final boolean s() {
        return this.f11675s;
    }
}
