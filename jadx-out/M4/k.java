package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class k {

    /* renamed from: m, reason: collision with root package name */
    public static final M4.c f2551m = new M4.i(0.5f);

    /* renamed from: a, reason: collision with root package name */
    M4.d f2552a;

    /* renamed from: b, reason: collision with root package name */
    M4.d f2553b;

    /* renamed from: c, reason: collision with root package name */
    M4.d f2554c;

    /* renamed from: d, reason: collision with root package name */
    M4.d f2555d;

    /* renamed from: e, reason: collision with root package name */
    M4.c f2556e;

    /* renamed from: f, reason: collision with root package name */
    M4.c f2557f;

    /* renamed from: g, reason: collision with root package name */
    M4.c f2558g;

    /* renamed from: h, reason: collision with root package name */
    M4.c f2559h;

    /* renamed from: i, reason: collision with root package name */
    M4.f f2560i;

    /* renamed from: j, reason: collision with root package name */
    M4.f f2561j;

    /* renamed from: k, reason: collision with root package name */
    M4.f f2562k;

    /* renamed from: l, reason: collision with root package name */
    M4.f f2563l;

    public interface c {
        M4.c a(M4.c cVar);
    }

    public static M4.k.b a() {
        return new M4.k.b();
    }

    public static M4.k.b b(android.content.Context context, int i9, int i10) {
        return c(context, i9, i10, 0);
    }

    private static M4.k.b c(android.content.Context context, int i9, int i10, int i11) {
        return d(context, i9, i10, new M4.a(i11));
    }

    private static M4.k.b d(android.content.Context context, int i9, int i10, M4.c cVar) {
        android.view.ContextThemeWrapper contextThemeWrapper = new android.view.ContextThemeWrapper(context, i9);
        if (i10 != 0) {
            contextThemeWrapper = new android.view.ContextThemeWrapper(contextThemeWrapper, i10);
        }
        android.content.res.TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(w4.j.f31849v4);
        try {
            int i11 = obtainStyledAttributes.getInt(w4.j.f31858w4, 0);
            int i12 = obtainStyledAttributes.getInt(w4.j.f31885z4, i11);
            int i13 = obtainStyledAttributes.getInt(w4.j.f31444A4, i11);
            int i14 = obtainStyledAttributes.getInt(w4.j.f31876y4, i11);
            int i15 = obtainStyledAttributes.getInt(w4.j.f31867x4, i11);
            M4.c m9 = m(obtainStyledAttributes, w4.j.f31453B4, cVar);
            M4.c m10 = m(obtainStyledAttributes, w4.j.f31480E4, m9);
            M4.c m11 = m(obtainStyledAttributes, w4.j.f31489F4, m9);
            M4.c m12 = m(obtainStyledAttributes, w4.j.f31471D4, m9);
            return new M4.k.b().y(i12, m10).C(i13, m11).u(i14, m12).q(i15, m(obtainStyledAttributes, w4.j.f31462C4, m9));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static M4.k.b e(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        return f(context, attributeSet, i9, i10, 0);
    }

    public static M4.k.b f(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10, int i11) {
        return g(context, attributeSet, i9, i10, new M4.a(i11));
    }

    public static M4.k.b g(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10, M4.c cVar) {
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w4.j.f31884z3, i9, i10);
        int resourceId = obtainStyledAttributes.getResourceId(w4.j.f31443A3, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(w4.j.f31452B3, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static M4.c m(android.content.res.TypedArray typedArray, int i9, M4.c cVar) {
        android.util.TypedValue peekValue = typedArray.peekValue(i9);
        if (peekValue != null) {
            int i10 = peekValue.type;
            if (i10 == 5) {
                return new M4.a(android.util.TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i10 == 6) {
                return new M4.i(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public M4.f h() {
        return this.f2562k;
    }

    public M4.d i() {
        return this.f2555d;
    }

    public M4.c j() {
        return this.f2559h;
    }

    public M4.d k() {
        return this.f2554c;
    }

    public M4.c l() {
        return this.f2558g;
    }

    public M4.f n() {
        return this.f2563l;
    }

    public M4.f o() {
        return this.f2561j;
    }

    public M4.f p() {
        return this.f2560i;
    }

    public M4.d q() {
        return this.f2552a;
    }

    public M4.c r() {
        return this.f2556e;
    }

    public M4.d s() {
        return this.f2553b;
    }

    public M4.c t() {
        return this.f2557f;
    }

    public boolean u(android.graphics.RectF rectF) {
        boolean z9 = this.f2563l.getClass().equals(M4.f.class) && this.f2561j.getClass().equals(M4.f.class) && this.f2560i.getClass().equals(M4.f.class) && this.f2562k.getClass().equals(M4.f.class);
        float a9 = this.f2556e.a(rectF);
        return z9 && ((this.f2557f.a(rectF) > a9 ? 1 : (this.f2557f.a(rectF) == a9 ? 0 : -1)) == 0 && (this.f2559h.a(rectF) > a9 ? 1 : (this.f2559h.a(rectF) == a9 ? 0 : -1)) == 0 && (this.f2558g.a(rectF) > a9 ? 1 : (this.f2558g.a(rectF) == a9 ? 0 : -1)) == 0) && ((this.f2553b instanceof M4.j) && (this.f2552a instanceof M4.j) && (this.f2554c instanceof M4.j) && (this.f2555d instanceof M4.j));
    }

    public M4.k.b v() {
        return new M4.k.b(this);
    }

    public M4.k w(float f9) {
        return v().o(f9).m();
    }

    public M4.k x(M4.c cVar) {
        return v().p(cVar).m();
    }

    public M4.k y(M4.k.c cVar) {
        return v().B(cVar.a(r())).F(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    private k(M4.k.b bVar) {
        this.f2552a = bVar.f2564a;
        this.f2553b = bVar.f2565b;
        this.f2554c = bVar.f2566c;
        this.f2555d = bVar.f2567d;
        this.f2556e = bVar.f2568e;
        this.f2557f = bVar.f2569f;
        this.f2558g = bVar.f2570g;
        this.f2559h = bVar.f2571h;
        this.f2560i = bVar.f2572i;
        this.f2561j = bVar.f2573j;
        this.f2562k = bVar.f2574k;
        this.f2563l = bVar.f2575l;
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private M4.d f2564a;

        /* renamed from: b, reason: collision with root package name */
        private M4.d f2565b;

        /* renamed from: c, reason: collision with root package name */
        private M4.d f2566c;

        /* renamed from: d, reason: collision with root package name */
        private M4.d f2567d;

        /* renamed from: e, reason: collision with root package name */
        private M4.c f2568e;

        /* renamed from: f, reason: collision with root package name */
        private M4.c f2569f;

        /* renamed from: g, reason: collision with root package name */
        private M4.c f2570g;

        /* renamed from: h, reason: collision with root package name */
        private M4.c f2571h;

        /* renamed from: i, reason: collision with root package name */
        private M4.f f2572i;

        /* renamed from: j, reason: collision with root package name */
        private M4.f f2573j;

        /* renamed from: k, reason: collision with root package name */
        private M4.f f2574k;

        /* renamed from: l, reason: collision with root package name */
        private M4.f f2575l;

        public b() {
            this.f2564a = M4.h.b();
            this.f2565b = M4.h.b();
            this.f2566c = M4.h.b();
            this.f2567d = M4.h.b();
            this.f2568e = new M4.a(0.0f);
            this.f2569f = new M4.a(0.0f);
            this.f2570g = new M4.a(0.0f);
            this.f2571h = new M4.a(0.0f);
            this.f2572i = M4.h.c();
            this.f2573j = M4.h.c();
            this.f2574k = M4.h.c();
            this.f2575l = M4.h.c();
        }

        private static float n(M4.d dVar) {
            if (dVar instanceof M4.j) {
                return ((M4.j) dVar).f2550a;
            }
            if (dVar instanceof M4.e) {
                return ((M4.e) dVar).f2498a;
            }
            return -1.0f;
        }

        public M4.k.b A(float f9) {
            this.f2568e = new M4.a(f9);
            return this;
        }

        public M4.k.b B(M4.c cVar) {
            this.f2568e = cVar;
            return this;
        }

        public M4.k.b C(int i9, M4.c cVar) {
            return D(M4.h.a(i9)).F(cVar);
        }

        public M4.k.b D(M4.d dVar) {
            this.f2565b = dVar;
            float n9 = n(dVar);
            if (n9 != -1.0f) {
                E(n9);
            }
            return this;
        }

        public M4.k.b E(float f9) {
            this.f2569f = new M4.a(f9);
            return this;
        }

        public M4.k.b F(M4.c cVar) {
            this.f2569f = cVar;
            return this;
        }

        public M4.k m() {
            return new M4.k(this);
        }

        public M4.k.b o(float f9) {
            return A(f9).E(f9).w(f9).s(f9);
        }

        public M4.k.b p(M4.c cVar) {
            return B(cVar).F(cVar).x(cVar).t(cVar);
        }

        public M4.k.b q(int i9, M4.c cVar) {
            return r(M4.h.a(i9)).t(cVar);
        }

        public M4.k.b r(M4.d dVar) {
            this.f2567d = dVar;
            float n9 = n(dVar);
            if (n9 != -1.0f) {
                s(n9);
            }
            return this;
        }

        public M4.k.b s(float f9) {
            this.f2571h = new M4.a(f9);
            return this;
        }

        public M4.k.b t(M4.c cVar) {
            this.f2571h = cVar;
            return this;
        }

        public M4.k.b u(int i9, M4.c cVar) {
            return v(M4.h.a(i9)).x(cVar);
        }

        public M4.k.b v(M4.d dVar) {
            this.f2566c = dVar;
            float n9 = n(dVar);
            if (n9 != -1.0f) {
                w(n9);
            }
            return this;
        }

        public M4.k.b w(float f9) {
            this.f2570g = new M4.a(f9);
            return this;
        }

        public M4.k.b x(M4.c cVar) {
            this.f2570g = cVar;
            return this;
        }

        public M4.k.b y(int i9, M4.c cVar) {
            return z(M4.h.a(i9)).B(cVar);
        }

        public M4.k.b z(M4.d dVar) {
            this.f2564a = dVar;
            float n9 = n(dVar);
            if (n9 != -1.0f) {
                A(n9);
            }
            return this;
        }

        public b(M4.k kVar) {
            this.f2564a = M4.h.b();
            this.f2565b = M4.h.b();
            this.f2566c = M4.h.b();
            this.f2567d = M4.h.b();
            this.f2568e = new M4.a(0.0f);
            this.f2569f = new M4.a(0.0f);
            this.f2570g = new M4.a(0.0f);
            this.f2571h = new M4.a(0.0f);
            this.f2572i = M4.h.c();
            this.f2573j = M4.h.c();
            this.f2574k = M4.h.c();
            this.f2575l = M4.h.c();
            this.f2564a = kVar.f2552a;
            this.f2565b = kVar.f2553b;
            this.f2566c = kVar.f2554c;
            this.f2567d = kVar.f2555d;
            this.f2568e = kVar.f2556e;
            this.f2569f = kVar.f2557f;
            this.f2570g = kVar.f2558g;
            this.f2571h = kVar.f2559h;
            this.f2572i = kVar.f2560i;
            this.f2573j = kVar.f2561j;
            this.f2574k = kVar.f2562k;
            this.f2575l = kVar.f2563l;
        }
    }

    public k() {
        this.f2552a = M4.h.b();
        this.f2553b = M4.h.b();
        this.f2554c = M4.h.b();
        this.f2555d = M4.h.b();
        this.f2556e = new M4.a(0.0f);
        this.f2557f = new M4.a(0.0f);
        this.f2558g = new M4.a(0.0f);
        this.f2559h = new M4.a(0.0f);
        this.f2560i = M4.h.c();
        this.f2561j = M4.h.c();
        this.f2562k = M4.h.c();
        this.f2563l = M4.h.c();
    }
}
