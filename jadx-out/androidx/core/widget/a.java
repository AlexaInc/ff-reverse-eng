package androidx.core.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a implements android.view.View.OnTouchListener {

    /* renamed from: Y, reason: collision with root package name */
    private static final int f9276Y = android.view.ViewConfiguration.getTapTimeout();

    /* renamed from: X, reason: collision with root package name */
    private boolean f9277X;

    /* renamed from: c, reason: collision with root package name */
    final android.view.View f9280c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.Runnable f9281d;

    /* renamed from: g, reason: collision with root package name */
    private int f9284g;

    /* renamed from: h, reason: collision with root package name */
    private int f9285h;

    /* renamed from: l, reason: collision with root package name */
    private boolean f9289l;

    /* renamed from: v, reason: collision with root package name */
    boolean f9290v;

    /* renamed from: w, reason: collision with root package name */
    boolean f9291w;

    /* renamed from: x, reason: collision with root package name */
    boolean f9292x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f9293y;

    /* renamed from: a, reason: collision with root package name */
    final androidx.core.widget.a.C0160a f9278a = new androidx.core.widget.a.C0160a();

    /* renamed from: b, reason: collision with root package name */
    private final android.view.animation.Interpolator f9279b = new android.view.animation.AccelerateInterpolator();

    /* renamed from: e, reason: collision with root package name */
    private float[] f9282e = {0.0f, 0.0f};

    /* renamed from: f, reason: collision with root package name */
    private float[] f9283f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: i, reason: collision with root package name */
    private float[] f9286i = {0.0f, 0.0f};

    /* renamed from: j, reason: collision with root package name */
    private float[] f9287j = {0.0f, 0.0f};

    /* renamed from: k, reason: collision with root package name */
    private float[] f9288k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0160a {

        /* renamed from: a, reason: collision with root package name */
        private int f9294a;

        /* renamed from: b, reason: collision with root package name */
        private int f9295b;

        /* renamed from: c, reason: collision with root package name */
        private float f9296c;

        /* renamed from: d, reason: collision with root package name */
        private float f9297d;

        /* renamed from: j, reason: collision with root package name */
        private float f9303j;

        /* renamed from: k, reason: collision with root package name */
        private int f9304k;

        /* renamed from: e, reason: collision with root package name */
        private long f9298e = Long.MIN_VALUE;

        /* renamed from: i, reason: collision with root package name */
        private long f9302i = -1;

        /* renamed from: f, reason: collision with root package name */
        private long f9299f = 0;

        /* renamed from: g, reason: collision with root package name */
        private int f9300g = 0;

        /* renamed from: h, reason: collision with root package name */
        private int f9301h = 0;

        C0160a() {
        }

        private float e(long j9) {
            if (j9 < this.f9298e) {
                return 0.0f;
            }
            long j10 = this.f9302i;
            if (j10 < 0 || j9 < j10) {
                return androidx.core.widget.a.e((j9 - r0) / this.f9294a, 0.0f, 1.0f) * 0.5f;
            }
            float f9 = this.f9303j;
            return (1.0f - f9) + (f9 * androidx.core.widget.a.e((j9 - j10) / this.f9304k, 0.0f, 1.0f));
        }

        private float g(float f9) {
            return ((-4.0f) * f9 * f9) + (f9 * 4.0f);
        }

        public void a() {
            if (this.f9299f == 0) {
                throw new java.lang.RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long currentAnimationTimeMillis = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
            float g9 = g(e(currentAnimationTimeMillis));
            long j9 = currentAnimationTimeMillis - this.f9299f;
            this.f9299f = currentAnimationTimeMillis;
            float f9 = j9 * g9;
            this.f9300g = (int) (this.f9296c * f9);
            this.f9301h = (int) (f9 * this.f9297d);
        }

        public int b() {
            return this.f9300g;
        }

        public int c() {
            return this.f9301h;
        }

        public int d() {
            float f9 = this.f9296c;
            return (int) (f9 / java.lang.Math.abs(f9));
        }

        public int f() {
            float f9 = this.f9297d;
            return (int) (f9 / java.lang.Math.abs(f9));
        }

        public boolean h() {
            return this.f9302i > 0 && android.view.animation.AnimationUtils.currentAnimationTimeMillis() > this.f9302i + ((long) this.f9304k);
        }

        public void i() {
            long currentAnimationTimeMillis = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
            this.f9304k = androidx.core.widget.a.f((int) (currentAnimationTimeMillis - this.f9298e), 0, this.f9295b);
            this.f9303j = e(currentAnimationTimeMillis);
            this.f9302i = currentAnimationTimeMillis;
        }

        public void j(int i9) {
            this.f9295b = i9;
        }

        public void k(int i9) {
            this.f9294a = i9;
        }

        public void l(float f9, float f10) {
            this.f9296c = f9;
            this.f9297d = f10;
        }

        public void m() {
            long currentAnimationTimeMillis = android.view.animation.AnimationUtils.currentAnimationTimeMillis();
            this.f9298e = currentAnimationTimeMillis;
            this.f9302i = -1L;
            this.f9299f = currentAnimationTimeMillis;
            this.f9303j = 0.5f;
            this.f9300g = 0;
            this.f9301h = 0;
        }
    }

    private class b implements java.lang.Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.core.widget.a aVar = androidx.core.widget.a.this;
            if (aVar.f9292x) {
                if (aVar.f9290v) {
                    aVar.f9290v = false;
                    aVar.f9278a.m();
                }
                androidx.core.widget.a.C0160a c0160a = androidx.core.widget.a.this.f9278a;
                if (c0160a.h() || !androidx.core.widget.a.this.u()) {
                    androidx.core.widget.a.this.f9292x = false;
                    return;
                }
                androidx.core.widget.a aVar2 = androidx.core.widget.a.this;
                if (aVar2.f9291w) {
                    aVar2.f9291w = false;
                    aVar2.c();
                }
                c0160a.a();
                androidx.core.widget.a.this.j(c0160a.b(), c0160a.c());
                W.X.g0(androidx.core.widget.a.this.f9280c, this);
            }
        }
    }

    public a(android.view.View view) {
        this.f9280c = view;
        float f9 = android.content.res.Resources.getSystem().getDisplayMetrics().density;
        float f10 = (int) ((1575.0f * f9) + 0.5f);
        o(f10, f10);
        float f11 = (int) ((f9 * 315.0f) + 0.5f);
        p(f11, f11);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f9276Y);
        r(500);
        q(500);
    }

    private float d(int i9, float f9, float f10, float f11) {
        float h9 = h(this.f9282e[i9], f10, this.f9283f[i9], f9);
        if (h9 == 0.0f) {
            return 0.0f;
        }
        float f12 = this.f9286i[i9];
        float f13 = this.f9287j[i9];
        float f14 = this.f9288k[i9];
        float f15 = f12 * f11;
        return h9 > 0.0f ? e(h9 * f15, f13, f14) : -e((-h9) * f15, f13, f14);
    }

    static float e(float f9, float f10, float f11) {
        return f9 > f11 ? f11 : f9 < f10 ? f10 : f9;
    }

    static int f(int i9, int i10, int i11) {
        return i9 > i11 ? i11 : i9 < i10 ? i10 : i9;
    }

    private float g(float f9, float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        int i9 = this.f9284g;
        if (i9 == 0 || i9 == 1) {
            if (f9 < f10) {
                if (f9 >= 0.0f) {
                    return 1.0f - (f9 / f10);
                }
                if (this.f9292x && i9 == 1) {
                    return 1.0f;
                }
            }
        } else if (i9 == 2 && f9 < 0.0f) {
            return f9 / (-f10);
        }
        return 0.0f;
    }

    private float h(float f9, float f10, float f11, float f12) {
        float interpolation;
        float e9 = e(f9 * f10, 0.0f, f11);
        float g9 = g(f10 - f12, e9) - g(f12, e9);
        if (g9 < 0.0f) {
            interpolation = -this.f9279b.getInterpolation(-g9);
        } else {
            if (g9 <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f9279b.getInterpolation(g9);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f9290v) {
            this.f9292x = false;
        } else {
            this.f9278a.i();
        }
    }

    private void v() {
        int i9;
        if (this.f9281d == null) {
            this.f9281d = new androidx.core.widget.a.b();
        }
        this.f9292x = true;
        this.f9290v = true;
        if (this.f9289l || (i9 = this.f9285h) <= 0) {
            this.f9281d.run();
        } else {
            W.X.h0(this.f9280c, this.f9281d, i9);
        }
        this.f9289l = true;
    }

    public abstract boolean a(int i9);

    public abstract boolean b(int i9);

    void c() {
        long uptimeMillis = android.os.SystemClock.uptimeMillis();
        android.view.MotionEvent obtain = android.view.MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f9280c.onTouchEvent(obtain);
        obtain.recycle();
    }

    public abstract void j(int i9, int i10);

    public androidx.core.widget.a k(int i9) {
        this.f9285h = i9;
        return this;
    }

    public androidx.core.widget.a l(int i9) {
        this.f9284g = i9;
        return this;
    }

    public androidx.core.widget.a m(boolean z9) {
        if (this.f9293y && !z9) {
            i();
        }
        this.f9293y = z9;
        return this;
    }

    public androidx.core.widget.a n(float f9, float f10) {
        float[] fArr = this.f9283f;
        fArr[0] = f9;
        fArr[1] = f10;
        return this;
    }

    public androidx.core.widget.a o(float f9, float f10) {
        float[] fArr = this.f9288k;
        fArr[0] = f9 / 1000.0f;
        fArr[1] = f10 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r0 != 3) goto L20;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f9293y
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.i()
            goto L58
        L1a:
            r5.f9291w = r2
            r5.f9289l = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f9280c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f9280c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f9278a
            r7.l(r0, r6)
            boolean r6 = r5.f9292x
            if (r6 != 0) goto L58
            boolean r6 = r5.u()
            if (r6 == 0) goto L58
            r5.v()
        L58:
            boolean r6 = r5.f9277X
            if (r6 == 0) goto L61
            boolean r6 = r5.f9292x
            if (r6 == 0) goto L61
            return r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public androidx.core.widget.a p(float f9, float f10) {
        float[] fArr = this.f9287j;
        fArr[0] = f9 / 1000.0f;
        fArr[1] = f10 / 1000.0f;
        return this;
    }

    public androidx.core.widget.a q(int i9) {
        this.f9278a.j(i9);
        return this;
    }

    public androidx.core.widget.a r(int i9) {
        this.f9278a.k(i9);
        return this;
    }

    public androidx.core.widget.a s(float f9, float f10) {
        float[] fArr = this.f9282e;
        fArr[0] = f9;
        fArr[1] = f10;
        return this;
    }

    public androidx.core.widget.a t(float f9, float f10) {
        float[] fArr = this.f9286i;
        fArr[0] = f9 / 1000.0f;
        fArr[1] = f10 / 1000.0f;
        return this;
    }

    boolean u() {
        androidx.core.widget.a.C0160a c0160a = this.f9278a;
        int f9 = c0160a.f();
        int d9 = c0160a.d();
        if (f9 == 0 || !b(f9)) {
            return d9 != 0 && a(d9);
        }
        return true;
    }
}
