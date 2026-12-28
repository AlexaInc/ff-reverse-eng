package p;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b extends android.graphics.drawable.Drawable implements android.graphics.drawable.Drawable.Callback {

    /* renamed from: a, reason: collision with root package name */
    private p.b.d f30061a;

    /* renamed from: b, reason: collision with root package name */
    private android.graphics.Rect f30062b;

    /* renamed from: c, reason: collision with root package name */
    private android.graphics.drawable.Drawable f30063c;

    /* renamed from: d, reason: collision with root package name */
    private android.graphics.drawable.Drawable f30064d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f30066f;

    /* renamed from: h, reason: collision with root package name */
    private boolean f30068h;

    /* renamed from: i, reason: collision with root package name */
    private java.lang.Runnable f30069i;

    /* renamed from: j, reason: collision with root package name */
    private long f30070j;

    /* renamed from: k, reason: collision with root package name */
    private long f30071k;

    /* renamed from: l, reason: collision with root package name */
    private p.b.c f30072l;

    /* renamed from: e, reason: collision with root package name */
    private int f30065e = com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;

    /* renamed from: g, reason: collision with root package name */
    private int f30067g = -1;

    class a implements java.lang.Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.b.this.a(true);
            p.b.this.invalidateSelf();
        }
    }

    /* renamed from: p.b$b, reason: collision with other inner class name */
    private static class C0373b {
        public static boolean a(android.graphics.drawable.Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(android.graphics.drawable.Drawable drawable, android.graphics.Outline outline) {
            drawable.getOutline(outline);
        }

        public static android.content.res.Resources c(android.content.res.Resources.Theme theme) {
            return theme.getResources();
        }
    }

    static abstract class d extends android.graphics.drawable.Drawable.ConstantState {

        /* renamed from: A, reason: collision with root package name */
        int f30075A;

        /* renamed from: B, reason: collision with root package name */
        int f30076B;

        /* renamed from: C, reason: collision with root package name */
        boolean f30077C;

        /* renamed from: D, reason: collision with root package name */
        android.graphics.ColorFilter f30078D;

        /* renamed from: E, reason: collision with root package name */
        boolean f30079E;

        /* renamed from: F, reason: collision with root package name */
        android.content.res.ColorStateList f30080F;

        /* renamed from: G, reason: collision with root package name */
        android.graphics.PorterDuff.Mode f30081G;

        /* renamed from: H, reason: collision with root package name */
        boolean f30082H;

        /* renamed from: I, reason: collision with root package name */
        boolean f30083I;

        /* renamed from: a, reason: collision with root package name */
        final p.b f30084a;

        /* renamed from: b, reason: collision with root package name */
        android.content.res.Resources f30085b;

        /* renamed from: c, reason: collision with root package name */
        int f30086c;

        /* renamed from: d, reason: collision with root package name */
        int f30087d;

        /* renamed from: e, reason: collision with root package name */
        int f30088e;

        /* renamed from: f, reason: collision with root package name */
        android.util.SparseArray f30089f;

        /* renamed from: g, reason: collision with root package name */
        android.graphics.drawable.Drawable[] f30090g;

        /* renamed from: h, reason: collision with root package name */
        int f30091h;

        /* renamed from: i, reason: collision with root package name */
        boolean f30092i;

        /* renamed from: j, reason: collision with root package name */
        boolean f30093j;

        /* renamed from: k, reason: collision with root package name */
        android.graphics.Rect f30094k;

        /* renamed from: l, reason: collision with root package name */
        boolean f30095l;

        /* renamed from: m, reason: collision with root package name */
        boolean f30096m;

        /* renamed from: n, reason: collision with root package name */
        int f30097n;

        /* renamed from: o, reason: collision with root package name */
        int f30098o;

        /* renamed from: p, reason: collision with root package name */
        int f30099p;

        /* renamed from: q, reason: collision with root package name */
        int f30100q;

        /* renamed from: r, reason: collision with root package name */
        boolean f30101r;

        /* renamed from: s, reason: collision with root package name */
        int f30102s;

        /* renamed from: t, reason: collision with root package name */
        boolean f30103t;

        /* renamed from: u, reason: collision with root package name */
        boolean f30104u;

        /* renamed from: v, reason: collision with root package name */
        boolean f30105v;

        /* renamed from: w, reason: collision with root package name */
        boolean f30106w;

        /* renamed from: x, reason: collision with root package name */
        boolean f30107x;

        /* renamed from: y, reason: collision with root package name */
        boolean f30108y;

        /* renamed from: z, reason: collision with root package name */
        int f30109z;

        d(p.b.d dVar, p.b bVar, android.content.res.Resources resources) {
            this.f30092i = false;
            this.f30095l = false;
            this.f30107x = true;
            this.f30075A = 0;
            this.f30076B = 0;
            this.f30084a = bVar;
            this.f30085b = resources != null ? resources : dVar != null ? dVar.f30085b : null;
            int f9 = p.b.f(resources, dVar != null ? dVar.f30086c : 0);
            this.f30086c = f9;
            if (dVar == null) {
                this.f30090g = new android.graphics.drawable.Drawable[10];
                this.f30091h = 0;
                return;
            }
            this.f30087d = dVar.f30087d;
            this.f30088e = dVar.f30088e;
            this.f30105v = true;
            this.f30106w = true;
            this.f30092i = dVar.f30092i;
            this.f30095l = dVar.f30095l;
            this.f30107x = dVar.f30107x;
            this.f30108y = dVar.f30108y;
            this.f30109z = dVar.f30109z;
            this.f30075A = dVar.f30075A;
            this.f30076B = dVar.f30076B;
            this.f30077C = dVar.f30077C;
            this.f30078D = dVar.f30078D;
            this.f30079E = dVar.f30079E;
            this.f30080F = dVar.f30080F;
            this.f30081G = dVar.f30081G;
            this.f30082H = dVar.f30082H;
            this.f30083I = dVar.f30083I;
            if (dVar.f30086c == f9) {
                if (dVar.f30093j) {
                    this.f30094k = dVar.f30094k != null ? new android.graphics.Rect(dVar.f30094k) : null;
                    this.f30093j = true;
                }
                if (dVar.f30096m) {
                    this.f30097n = dVar.f30097n;
                    this.f30098o = dVar.f30098o;
                    this.f30099p = dVar.f30099p;
                    this.f30100q = dVar.f30100q;
                    this.f30096m = true;
                }
            }
            if (dVar.f30101r) {
                this.f30102s = dVar.f30102s;
                this.f30101r = true;
            }
            if (dVar.f30103t) {
                this.f30104u = dVar.f30104u;
                this.f30103t = true;
            }
            android.graphics.drawable.Drawable[] drawableArr = dVar.f30090g;
            this.f30090g = new android.graphics.drawable.Drawable[drawableArr.length];
            this.f30091h = dVar.f30091h;
            android.util.SparseArray sparseArray = dVar.f30089f;
            if (sparseArray != null) {
                this.f30089f = sparseArray.clone();
            } else {
                this.f30089f = new android.util.SparseArray(this.f30091h);
            }
            int i9 = this.f30091h;
            for (int i10 = 0; i10 < i9; i10++) {
                android.graphics.drawable.Drawable drawable = drawableArr[i10];
                if (drawable != null) {
                    android.graphics.drawable.Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f30089f.put(i10, constantState);
                    } else {
                        this.f30090g[i10] = drawableArr[i10];
                    }
                }
            }
        }

        private void e() {
            android.util.SparseArray sparseArray = this.f30089f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i9 = 0; i9 < size; i9++) {
                    this.f30090g[this.f30089f.keyAt(i9)] = s(((android.graphics.drawable.Drawable.ConstantState) this.f30089f.valueAt(i9)).newDrawable(this.f30085b));
                }
                this.f30089f = null;
            }
        }

        private android.graphics.drawable.Drawable s(android.graphics.drawable.Drawable drawable) {
            if (android.os.Build.VERSION.SDK_INT >= 23) {
                N.a.m(drawable, this.f30109z);
            }
            android.graphics.drawable.Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f30084a);
            return mutate;
        }

        public final int a(android.graphics.drawable.Drawable drawable) {
            int i9 = this.f30091h;
            if (i9 >= this.f30090g.length) {
                o(i9, i9 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f30084a);
            this.f30090g[i9] = drawable;
            this.f30091h++;
            this.f30088e = drawable.getChangingConfigurations() | this.f30088e;
            p();
            this.f30094k = null;
            this.f30093j = false;
            this.f30096m = false;
            this.f30105v = false;
            return i9;
        }

        final void b(android.content.res.Resources.Theme theme) {
            if (theme != null) {
                e();
                int i9 = this.f30091h;
                android.graphics.drawable.Drawable[] drawableArr = this.f30090g;
                for (int i10 = 0; i10 < i9; i10++) {
                    android.graphics.drawable.Drawable drawable = drawableArr[i10];
                    if (drawable != null && N.a.b(drawable)) {
                        N.a.a(drawableArr[i10], theme);
                        this.f30088e |= drawableArr[i10].getChangingConfigurations();
                    }
                }
                y(p.b.C0373b.c(theme));
            }
        }

        public boolean c() {
            if (this.f30105v) {
                return this.f30106w;
            }
            e();
            this.f30105v = true;
            int i9 = this.f30091h;
            android.graphics.drawable.Drawable[] drawableArr = this.f30090g;
            for (int i10 = 0; i10 < i9; i10++) {
                if (drawableArr[i10].getConstantState() == null) {
                    this.f30106w = false;
                    return false;
                }
            }
            this.f30106w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i9 = this.f30091h;
            android.graphics.drawable.Drawable[] drawableArr = this.f30090g;
            for (int i10 = 0; i10 < i9; i10++) {
                android.graphics.drawable.Drawable drawable = drawableArr[i10];
                if (drawable == null) {
                    android.graphics.drawable.Drawable.ConstantState constantState = (android.graphics.drawable.Drawable.ConstantState) this.f30089f.get(i10);
                    if (constantState != null && p.b.C0373b.a(constantState)) {
                        return true;
                    }
                } else if (N.a.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        protected void d() {
            this.f30096m = true;
            e();
            int i9 = this.f30091h;
            android.graphics.drawable.Drawable[] drawableArr = this.f30090g;
            this.f30098o = -1;
            this.f30097n = -1;
            this.f30100q = 0;
            this.f30099p = 0;
            for (int i10 = 0; i10 < i9; i10++) {
                android.graphics.drawable.Drawable drawable = drawableArr[i10];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f30097n) {
                    this.f30097n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f30098o) {
                    this.f30098o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f30099p) {
                    this.f30099p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f30100q) {
                    this.f30100q = minimumHeight;
                }
            }
        }

        final int f() {
            return this.f30090g.length;
        }

        public final android.graphics.drawable.Drawable g(int i9) {
            int indexOfKey;
            android.graphics.drawable.Drawable drawable = this.f30090g[i9];
            if (drawable != null) {
                return drawable;
            }
            android.util.SparseArray sparseArray = this.f30089f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i9)) < 0) {
                return null;
            }
            android.graphics.drawable.Drawable s9 = s(((android.graphics.drawable.Drawable.ConstantState) this.f30089f.valueAt(indexOfKey)).newDrawable(this.f30085b));
            this.f30090g[i9] = s9;
            this.f30089f.removeAt(indexOfKey);
            if (this.f30089f.size() == 0) {
                this.f30089f = null;
            }
            return s9;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f30087d | this.f30088e;
        }

        public final int h() {
            return this.f30091h;
        }

        public final int i() {
            if (!this.f30096m) {
                d();
            }
            return this.f30098o;
        }

        public final int j() {
            if (!this.f30096m) {
                d();
            }
            return this.f30100q;
        }

        public final int k() {
            if (!this.f30096m) {
                d();
            }
            return this.f30099p;
        }

        public final android.graphics.Rect l() {
            android.graphics.Rect rect = null;
            if (this.f30092i) {
                return null;
            }
            android.graphics.Rect rect2 = this.f30094k;
            if (rect2 != null || this.f30093j) {
                return rect2;
            }
            e();
            android.graphics.Rect rect3 = new android.graphics.Rect();
            int i9 = this.f30091h;
            android.graphics.drawable.Drawable[] drawableArr = this.f30090g;
            for (int i10 = 0; i10 < i9; i10++) {
                if (drawableArr[i10].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new android.graphics.Rect(0, 0, 0, 0);
                    }
                    int i11 = rect3.left;
                    if (i11 > rect.left) {
                        rect.left = i11;
                    }
                    int i12 = rect3.top;
                    if (i12 > rect.top) {
                        rect.top = i12;
                    }
                    int i13 = rect3.right;
                    if (i13 > rect.right) {
                        rect.right = i13;
                    }
                    int i14 = rect3.bottom;
                    if (i14 > rect.bottom) {
                        rect.bottom = i14;
                    }
                }
            }
            this.f30093j = true;
            this.f30094k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f30096m) {
                d();
            }
            return this.f30097n;
        }

        public final int n() {
            if (this.f30101r) {
                return this.f30102s;
            }
            e();
            int i9 = this.f30091h;
            android.graphics.drawable.Drawable[] drawableArr = this.f30090g;
            int opacity = i9 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i10 = 1; i10 < i9; i10++) {
                opacity = android.graphics.drawable.Drawable.resolveOpacity(opacity, drawableArr[i10].getOpacity());
            }
            this.f30102s = opacity;
            this.f30101r = true;
            return opacity;
        }

        public void o(int i9, int i10) {
            android.graphics.drawable.Drawable[] drawableArr = new android.graphics.drawable.Drawable[i10];
            android.graphics.drawable.Drawable[] drawableArr2 = this.f30090g;
            if (drawableArr2 != null) {
                java.lang.System.arraycopy(drawableArr2, 0, drawableArr, 0, i9);
            }
            this.f30090g = drawableArr;
        }

        void p() {
            this.f30101r = false;
            this.f30103t = false;
        }

        public final boolean q() {
            return this.f30095l;
        }

        abstract void r();

        public final void t(boolean z9) {
            this.f30095l = z9;
        }

        public final void u(int i9) {
            this.f30075A = i9;
        }

        public final void v(int i9) {
            this.f30076B = i9;
        }

        final boolean w(int i9, int i10) {
            int i11 = this.f30091h;
            android.graphics.drawable.Drawable[] drawableArr = this.f30090g;
            boolean z9 = false;
            for (int i12 = 0; i12 < i11; i12++) {
                android.graphics.drawable.Drawable drawable = drawableArr[i12];
                if (drawable != null) {
                    boolean m9 = android.os.Build.VERSION.SDK_INT >= 23 ? N.a.m(drawable, i9) : false;
                    if (i12 == i10) {
                        z9 = m9;
                    }
                }
            }
            this.f30109z = i9;
            return z9;
        }

        public final void x(boolean z9) {
            this.f30092i = z9;
        }

        final void y(android.content.res.Resources resources) {
            if (resources != null) {
                this.f30085b = resources;
                int f9 = p.b.f(resources, this.f30086c);
                int i9 = this.f30086c;
                this.f30086c = f9;
                if (i9 != f9) {
                    this.f30096m = false;
                    this.f30093j = false;
                }
            }
        }
    }

    private void d(android.graphics.drawable.Drawable drawable) {
        if (this.f30072l == null) {
            this.f30072l = new p.b.c();
        }
        drawable.setCallback(this.f30072l.b(drawable.getCallback()));
        try {
            if (this.f30061a.f30075A <= 0 && this.f30066f) {
                drawable.setAlpha(this.f30065e);
            }
            p.b.d dVar = this.f30061a;
            if (dVar.f30079E) {
                drawable.setColorFilter(dVar.f30078D);
            } else {
                if (dVar.f30082H) {
                    N.a.o(drawable, dVar.f30080F);
                }
                p.b.d dVar2 = this.f30061a;
                if (dVar2.f30083I) {
                    N.a.p(drawable, dVar2.f30081G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f30061a.f30107x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (android.os.Build.VERSION.SDK_INT >= 23) {
                N.a.m(drawable, N.a.f(this));
            }
            N.a.j(drawable, this.f30061a.f30077C);
            android.graphics.Rect rect = this.f30062b;
            if (rect != null) {
                N.a.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f30072l.a());
        } catch (java.lang.Throwable th) {
            drawable.setCallback(this.f30072l.a());
            throw th;
        }
    }

    private boolean e() {
        return isAutoMirrored() && N.a.f(this) == 1;
    }

    static int f(android.content.res.Resources resources, int i9) {
        if (resources != null) {
            i9 = resources.getDisplayMetrics().densityDpi;
        }
        if (i9 == 0) {
            return 160;
        }
        return i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f30066f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f30063c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L38
            long r9 = r13.f30070j
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L3a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L22
            int r9 = r13.f30065e
            r3.setAlpha(r9)
            r13.f30070j = r6
            goto L3a
        L22:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            p.b$d r9 = r13.f30061a
            int r9 = r9.f30075A
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f30065e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L3b
        L38:
            r13.f30070j = r6
        L3a:
            r3 = 0
        L3b:
            android.graphics.drawable.Drawable r9 = r13.f30064d
            if (r9 == 0) goto L65
            long r10 = r13.f30071k
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L67
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L52
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f30064d = r0
            r13.f30071k = r6
            goto L67
        L52:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            p.b$d r4 = r13.f30061a
            int r4 = r4.f30076B
            int r3 = r3 / r4
            int r4 = r13.f30065e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L68
        L65:
            r13.f30071k = r6
        L67:
            r0 = r3
        L68:
            if (r14 == 0) goto L74
            if (r0 == 0) goto L74
            java.lang.Runnable r14 = r13.f30069i
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p.b.a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(android.content.res.Resources.Theme theme) {
        this.f30061a.b(theme);
    }

    abstract p.b.d b();

    int c() {
        return this.f30067g;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f30061a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        android.graphics.drawable.Drawable drawable2 = this.f30064d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean g(int r10) {
        /*
            r9 = this;
            int r0 = r9.f30067g
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            p.b$d r0 = r9.f30061a
            int r0 = r0.f30076B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f30064d
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f30063c
            if (r0 == 0) goto L29
            r9.f30064d = r0
            p.b$d r0 = r9.f30061a
            int r0 = r0.f30076B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f30071k = r0
            goto L35
        L29:
            r9.f30064d = r4
            r9.f30071k = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f30063c
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            p.b$d r0 = r9.f30061a
            int r1 = r0.f30091h
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.g(r10)
            r9.f30063c = r0
            r9.f30067g = r10
            if (r0 == 0) goto L5a
            p.b$d r10 = r9.f30061a
            int r10 = r10.f30075A
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f30070j = r2
        L51:
            r9.d(r0)
            goto L5a
        L55:
            r9.f30063c = r4
            r10 = -1
            r9.f30067g = r10
        L5a:
            long r0 = r9.f30070j
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L67
            long r0 = r9.f30071k
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L79
        L67:
            java.lang.Runnable r0 = r9.f30069i
            if (r0 != 0) goto L73
            p.b$a r0 = new p.b$a
            r0.<init>()
            r9.f30069i = r0
            goto L76
        L73:
            r9.unscheduleSelf(r0)
        L76:
            r9.a(r10)
        L79:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p.b.g(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f30065e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f30061a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.drawable.Drawable.ConstantState getConstantState() {
        if (!this.f30061a.c()) {
            return null;
        }
        this.f30061a.f30087d = getChangingConfigurations();
        return this.f30061a;
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable getCurrent() {
        return this.f30063c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(android.graphics.Rect rect) {
        android.graphics.Rect rect2 = this.f30062b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f30061a.q()) {
            return this.f30061a.i();
        }
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f30061a.q()) {
            return this.f30061a.m();
        }
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f30061a.q()) {
            return this.f30061a.j();
        }
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f30061a.q()) {
            return this.f30061a.k();
        }
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f30061a.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(android.graphics.Outline outline) {
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable != null) {
            p.b.C0373b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(android.graphics.Rect rect) {
        boolean padding;
        android.graphics.Rect l9 = this.f30061a.l();
        if (l9 != null) {
            rect.set(l9);
            padding = (l9.right | ((l9.left | l9.top) | l9.bottom)) != 0;
        } else {
            android.graphics.drawable.Drawable drawable = this.f30063c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i9 = rect.left;
            rect.left = rect.right;
            rect.right = i9;
        }
        return padding;
    }

    void h(p.b.d dVar) {
        this.f30061a = dVar;
        int i9 = this.f30067g;
        if (i9 >= 0) {
            android.graphics.drawable.Drawable g9 = dVar.g(i9);
            this.f30063c = g9;
            if (g9 != null) {
                d(g9);
            }
        }
        this.f30064d = null;
    }

    final void i(android.content.res.Resources resources) {
        this.f30061a.y(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(android.graphics.drawable.Drawable drawable) {
        p.b.d dVar = this.f30061a;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable != this.f30063c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f30061a.f30077C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z9;
        android.graphics.drawable.Drawable drawable = this.f30064d;
        boolean z10 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f30064d = null;
            z9 = true;
        } else {
            z9 = false;
        }
        android.graphics.drawable.Drawable drawable2 = this.f30063c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f30066f) {
                this.f30063c.setAlpha(this.f30065e);
            }
        }
        if (this.f30071k != 0) {
            this.f30071k = 0L;
            z9 = true;
        }
        if (this.f30070j != 0) {
            this.f30070j = 0L;
        } else {
            z10 = z9;
        }
        if (z10) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable mutate() {
        if (!this.f30068h && super.mutate() == this) {
            p.b.d b9 = b();
            b9.r();
            h(b9);
            this.f30068h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(android.graphics.Rect rect) {
        android.graphics.drawable.Drawable drawable = this.f30064d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        android.graphics.drawable.Drawable drawable2 = this.f30063c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i9) {
        return this.f30061a.w(i9, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i9) {
        android.graphics.drawable.Drawable drawable = this.f30064d;
        if (drawable != null) {
            return drawable.setLevel(i9);
        }
        android.graphics.drawable.Drawable drawable2 = this.f30063c;
        if (drawable2 != null) {
            return drawable2.setLevel(i9);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(android.graphics.drawable.Drawable drawable, java.lang.Runnable runnable, long j9) {
        if (drawable != this.f30063c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j9);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        if (this.f30066f && this.f30065e == i9) {
            return;
        }
        this.f30066f = true;
        this.f30065e = i9;
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable != null) {
            if (this.f30070j == 0) {
                drawable.setAlpha(i9);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z9) {
        p.b.d dVar = this.f30061a;
        if (dVar.f30077C != z9) {
            dVar.f30077C = z9;
            android.graphics.drawable.Drawable drawable = this.f30063c;
            if (drawable != null) {
                N.a.j(drawable, z9);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        p.b.d dVar = this.f30061a;
        dVar.f30079E = true;
        if (dVar.f30078D != colorFilter) {
            dVar.f30078D = colorFilter;
            android.graphics.drawable.Drawable drawable = this.f30063c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z9) {
        p.b.d dVar = this.f30061a;
        if (dVar.f30107x != z9) {
            dVar.f30107x = z9;
            android.graphics.drawable.Drawable drawable = this.f30063c;
            if (drawable != null) {
                drawable.setDither(z9);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f9, float f10) {
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable != null) {
            N.a.k(drawable, f9, f10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i9, int i10, int i11, int i12) {
        android.graphics.Rect rect = this.f30062b;
        if (rect == null) {
            this.f30062b = new android.graphics.Rect(i9, i10, i11, i12);
        } else {
            rect.set(i9, i10, i11, i12);
        }
        android.graphics.drawable.Drawable drawable = this.f30063c;
        if (drawable != null) {
            N.a.l(drawable, i9, i10, i11, i12);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i9) {
        setTintList(android.content.res.ColorStateList.valueOf(i9));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(android.content.res.ColorStateList colorStateList) {
        p.b.d dVar = this.f30061a;
        dVar.f30082H = true;
        if (dVar.f30080F != colorStateList) {
            dVar.f30080F = colorStateList;
            N.a.o(this.f30063c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(android.graphics.PorterDuff.Mode mode) {
        p.b.d dVar = this.f30061a;
        dVar.f30083I = true;
        if (dVar.f30081G != mode) {
            dVar.f30081G = mode;
            N.a.p(this.f30063c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        boolean visible = super.setVisible(z9, z10);
        android.graphics.drawable.Drawable drawable = this.f30064d;
        if (drawable != null) {
            drawable.setVisible(z9, z10);
        }
        android.graphics.drawable.Drawable drawable2 = this.f30063c;
        if (drawable2 != null) {
            drawable2.setVisible(z9, z10);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(android.graphics.drawable.Drawable drawable, java.lang.Runnable runnable) {
        if (drawable != this.f30063c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    static class c implements android.graphics.drawable.Drawable.Callback {

        /* renamed from: a, reason: collision with root package name */
        private android.graphics.drawable.Drawable.Callback f30074a;

        c() {
        }

        public android.graphics.drawable.Drawable.Callback a() {
            android.graphics.drawable.Drawable.Callback callback = this.f30074a;
            this.f30074a = null;
            return callback;
        }

        public p.b.c b(android.graphics.drawable.Drawable.Callback callback) {
            this.f30074a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(android.graphics.drawable.Drawable drawable, java.lang.Runnable runnable, long j9) {
            android.graphics.drawable.Drawable.Callback callback = this.f30074a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j9);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(android.graphics.drawable.Drawable drawable, java.lang.Runnable runnable) {
            android.graphics.drawable.Drawable.Callback callback = this.f30074a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(android.graphics.drawable.Drawable drawable) {
        }
    }
}
