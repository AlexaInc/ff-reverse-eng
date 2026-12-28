package androidx.work;

import O7.E;
import O7.X;
import O7.j0;
import P0.AbstractC0282c;
import P0.AbstractC0292m;
import P0.C0286g;
import P0.G;
import P0.H;
import P0.I;
import P0.InterfaceC0281b;
import P0.P;
import P0.w;
import Q0.C0305e;
import android.os.Build;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: u, reason: collision with root package name */
    public static final b f8690u = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final Executor f8691a;

    /* renamed from: b, reason: collision with root package name */
    private final CoroutineContext f8692b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f8693c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC0281b f8694d;

    /* renamed from: e, reason: collision with root package name */
    private final P f8695e;

    /* renamed from: f, reason: collision with root package name */
    private final AbstractC0292m f8696f;

    /* renamed from: g, reason: collision with root package name */
    private final G f8697g;

    /* renamed from: h, reason: collision with root package name */
    private final V.a f8698h;

    /* renamed from: i, reason: collision with root package name */
    private final V.a f8699i;

    /* renamed from: j, reason: collision with root package name */
    private final V.a f8700j;

    /* renamed from: k, reason: collision with root package name */
    private final V.a f8701k;

    /* renamed from: l, reason: collision with root package name */
    private final String f8702l;

    /* renamed from: m, reason: collision with root package name */
    private final int f8703m;

    /* renamed from: n, reason: collision with root package name */
    private final int f8704n;

    /* renamed from: o, reason: collision with root package name */
    private final int f8705o;

    /* renamed from: p, reason: collision with root package name */
    private final int f8706p;

    /* renamed from: q, reason: collision with root package name */
    private final int f8707q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f8708r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f8709s;

    /* renamed from: t, reason: collision with root package name */
    private final I f8710t;

    /* renamed from: androidx.work.a$a, reason: collision with other inner class name */
    public static final class C0132a {

        /* renamed from: a, reason: collision with root package name */
        private Executor f8711a;

        /* renamed from: b, reason: collision with root package name */
        private CoroutineContext f8712b;

        /* renamed from: c, reason: collision with root package name */
        private P f8713c;

        /* renamed from: d, reason: collision with root package name */
        private AbstractC0292m f8714d;

        /* renamed from: e, reason: collision with root package name */
        private Executor f8715e;

        /* renamed from: f, reason: collision with root package name */
        private InterfaceC0281b f8716f;

        /* renamed from: g, reason: collision with root package name */
        private G f8717g;

        /* renamed from: h, reason: collision with root package name */
        private V.a f8718h;

        /* renamed from: i, reason: collision with root package name */
        private V.a f8719i;

        /* renamed from: j, reason: collision with root package name */
        private V.a f8720j;

        /* renamed from: k, reason: collision with root package name */
        private V.a f8721k;

        /* renamed from: l, reason: collision with root package name */
        private String f8722l;

        /* renamed from: n, reason: collision with root package name */
        private int f8724n;

        /* renamed from: s, reason: collision with root package name */
        private I f8729s;

        /* renamed from: m, reason: collision with root package name */
        private int f8723m = 4;

        /* renamed from: o, reason: collision with root package name */
        private int f8725o = Integer.MAX_VALUE;

        /* renamed from: p, reason: collision with root package name */
        private int f8726p = 20;

        /* renamed from: q, reason: collision with root package name */
        private int f8727q = 8;

        /* renamed from: r, reason: collision with root package name */
        private boolean f8728r = true;

        public final a a() {
            return new a(this);
        }

        public final InterfaceC0281b b() {
            return this.f8716f;
        }

        public final int c() {
            return this.f8727q;
        }

        public final String d() {
            return this.f8722l;
        }

        public final Executor e() {
            return this.f8711a;
        }

        public final V.a f() {
            return this.f8718h;
        }

        public final AbstractC0292m g() {
            return this.f8714d;
        }

        public final int h() {
            return this.f8723m;
        }

        public final boolean i() {
            return this.f8728r;
        }

        public final int j() {
            return this.f8725o;
        }

        public final int k() {
            return this.f8726p;
        }

        public final int l() {
            return this.f8724n;
        }

        public final G m() {
            return this.f8717g;
        }

        public final V.a n() {
            return this.f8719i;
        }

        public final Executor o() {
            return this.f8715e;
        }

        public final I p() {
            return this.f8729s;
        }

        public final CoroutineContext q() {
            return this.f8712b;
        }

        public final V.a r() {
            return this.f8721k;
        }

        public final P s() {
            return this.f8713c;
        }

        public final V.a t() {
            return this.f8720j;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public a(C0132a c0132a) {
        Intrinsics.checkNotNullParameter(c0132a, "builder");
        E q5 = c0132a.q();
        Executor e5 = c0132a.e();
        if (e5 == null) {
            e5 = q5 != null ? AbstractC0282c.d(q5) : null;
            if (e5 == null) {
                e5 = AbstractC0282c.e(false);
            }
        }
        this.f8691a = e5;
        this.f8692b = q5 == null ? c0132a.e() != null ? j0.b(e5) : X.a() : q5;
        this.f8708r = c0132a.o() == null;
        Executor o5 = c0132a.o();
        this.f8693c = o5 == null ? AbstractC0282c.e(true) : o5;
        InterfaceC0281b b5 = c0132a.b();
        this.f8694d = b5 == null ? new H() : b5;
        P s5 = c0132a.s();
        this.f8695e = s5 == null ? C0286g.f1861a : s5;
        AbstractC0292m g5 = c0132a.g();
        this.f8696f = g5 == null ? w.f1899a : g5;
        G m5 = c0132a.m();
        this.f8697g = m5 == null ? new C0305e() : m5;
        this.f8703m = c0132a.h();
        this.f8704n = c0132a.l();
        this.f8705o = c0132a.j();
        this.f8707q = Build.VERSION.SDK_INT == 23 ? c0132a.k() / 2 : c0132a.k();
        this.f8698h = c0132a.f();
        this.f8699i = c0132a.n();
        this.f8700j = c0132a.t();
        this.f8701k = c0132a.r();
        this.f8702l = c0132a.d();
        this.f8706p = c0132a.c();
        this.f8709s = c0132a.i();
        I p5 = c0132a.p();
        this.f8710t = p5 == null ? AbstractC0282c.f() : p5;
    }

    public final InterfaceC0281b a() {
        return this.f8694d;
    }

    public final int b() {
        return this.f8706p;
    }

    public final String c() {
        return this.f8702l;
    }

    public final Executor d() {
        return this.f8691a;
    }

    public final V.a e() {
        return this.f8698h;
    }

    public final AbstractC0292m f() {
        return this.f8696f;
    }

    public final int g() {
        return this.f8705o;
    }

    public final int h() {
        return this.f8707q;
    }

    public final int i() {
        return this.f8704n;
    }

    public final int j() {
        return this.f8703m;
    }

    public final G k() {
        return this.f8697g;
    }

    public final V.a l() {
        return this.f8699i;
    }

    public final Executor m() {
        return this.f8693c;
    }

    public final I n() {
        return this.f8710t;
    }

    public final CoroutineContext o() {
        return this.f8692b;
    }

    public final V.a p() {
        return this.f8701k;
    }

    public final P q() {
        return this.f8695e;
    }

    public final V.a r() {
        return this.f8700j;
    }

    public final boolean s() {
        return this.f8709s;
    }
}
