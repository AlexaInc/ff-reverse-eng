package p;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import com.appff.haptic.base.Utils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b extends Drawable implements Drawable.Callback {

    /* renamed from: a, reason: collision with root package name */
    private d f22733a;

    /* renamed from: b, reason: collision with root package name */
    private Rect f22734b;

    /* renamed from: c, reason: collision with root package name */
    private Drawable f22735c;

    /* renamed from: d, reason: collision with root package name */
    private Drawable f22736d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f22738f;

    /* renamed from: h, reason: collision with root package name */
    private boolean f22740h;

    /* renamed from: i, reason: collision with root package name */
    private Runnable f22741i;

    /* renamed from: j, reason: collision with root package name */
    private long f22742j;

    /* renamed from: k, reason: collision with root package name */
    private long f22743k;

    /* renamed from: l, reason: collision with root package name */
    private c f22744l;

    /* renamed from: e, reason: collision with root package name */
    private int f22737e = Utils.MAX_STRENGTH_VALUE;

    /* renamed from: g, reason: collision with root package name */
    private int f22739g = -1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* renamed from: p.b$b, reason: collision with other inner class name */
    private static class C0245b {
        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    static abstract class d extends Drawable.ConstantState {

        /* renamed from: A, reason: collision with root package name */
        int f22747A;

        /* renamed from: B, reason: collision with root package name */
        int f22748B;

        /* renamed from: C, reason: collision with root package name */
        boolean f22749C;

        /* renamed from: D, reason: collision with root package name */
        ColorFilter f22750D;

        /* renamed from: E, reason: collision with root package name */
        boolean f22751E;

        /* renamed from: F, reason: collision with root package name */
        ColorStateList f22752F;

        /* renamed from: G, reason: collision with root package name */
        PorterDuff.Mode f22753G;

        /* renamed from: H, reason: collision with root package name */
        boolean f22754H;

        /* renamed from: I, reason: collision with root package name */
        boolean f22755I;

        /* renamed from: a, reason: collision with root package name */
        final b f22756a;

        /* renamed from: b, reason: collision with root package name */
        Resources f22757b;

        /* renamed from: c, reason: collision with root package name */
        int f22758c;

        /* renamed from: d, reason: collision with root package name */
        int f22759d;

        /* renamed from: e, reason: collision with root package name */
        int f22760e;

        /* renamed from: f, reason: collision with root package name */
        SparseArray f22761f;

        /* renamed from: g, reason: collision with root package name */
        Drawable[] f22762g;

        /* renamed from: h, reason: collision with root package name */
        int f22763h;

        /* renamed from: i, reason: collision with root package name */
        boolean f22764i;

        /* renamed from: j, reason: collision with root package name */
        boolean f22765j;

        /* renamed from: k, reason: collision with root package name */
        Rect f22766k;

        /* renamed from: l, reason: collision with root package name */
        boolean f22767l;

        /* renamed from: m, reason: collision with root package name */
        boolean f22768m;

        /* renamed from: n, reason: collision with root package name */
        int f22769n;

        /* renamed from: o, reason: collision with root package name */
        int f22770o;

        /* renamed from: p, reason: collision with root package name */
        int f22771p;

        /* renamed from: q, reason: collision with root package name */
        int f22772q;

        /* renamed from: r, reason: collision with root package name */
        boolean f22773r;

        /* renamed from: s, reason: collision with root package name */
        int f22774s;

        /* renamed from: t, reason: collision with root package name */
        boolean f22775t;

        /* renamed from: u, reason: collision with root package name */
        boolean f22776u;

        /* renamed from: v, reason: collision with root package name */
        boolean f22777v;

        /* renamed from: w, reason: collision with root package name */
        boolean f22778w;

        /* renamed from: x, reason: collision with root package name */
        boolean f22779x;

        /* renamed from: y, reason: collision with root package name */
        boolean f22780y;

        /* renamed from: z, reason: collision with root package name */
        int f22781z;

        d(d dVar, b bVar, Resources resources) {
            this.f22764i = false;
            this.f22767l = false;
            this.f22779x = true;
            this.f22747A = 0;
            this.f22748B = 0;
            this.f22756a = bVar;
            this.f22757b = resources != null ? resources : dVar != null ? dVar.f22757b : null;
            int f5 = b.f(resources, dVar != null ? dVar.f22758c : 0);
            this.f22758c = f5;
            if (dVar == null) {
                this.f22762g = new Drawable[10];
                this.f22763h = 0;
                return;
            }
            this.f22759d = dVar.f22759d;
            this.f22760e = dVar.f22760e;
            this.f22777v = true;
            this.f22778w = true;
            this.f22764i = dVar.f22764i;
            this.f22767l = dVar.f22767l;
            this.f22779x = dVar.f22779x;
            this.f22780y = dVar.f22780y;
            this.f22781z = dVar.f22781z;
            this.f22747A = dVar.f22747A;
            this.f22748B = dVar.f22748B;
            this.f22749C = dVar.f22749C;
            this.f22750D = dVar.f22750D;
            this.f22751E = dVar.f22751E;
            this.f22752F = dVar.f22752F;
            this.f22753G = dVar.f22753G;
            this.f22754H = dVar.f22754H;
            this.f22755I = dVar.f22755I;
            if (dVar.f22758c == f5) {
                if (dVar.f22765j) {
                    this.f22766k = dVar.f22766k != null ? new Rect(dVar.f22766k) : null;
                    this.f22765j = true;
                }
                if (dVar.f22768m) {
                    this.f22769n = dVar.f22769n;
                    this.f22770o = dVar.f22770o;
                    this.f22771p = dVar.f22771p;
                    this.f22772q = dVar.f22772q;
                    this.f22768m = true;
                }
            }
            if (dVar.f22773r) {
                this.f22774s = dVar.f22774s;
                this.f22773r = true;
            }
            if (dVar.f22775t) {
                this.f22776u = dVar.f22776u;
                this.f22775t = true;
            }
            Drawable[] drawableArr = dVar.f22762g;
            this.f22762g = new Drawable[drawableArr.length];
            this.f22763h = dVar.f22763h;
            SparseArray sparseArray = dVar.f22761f;
            if (sparseArray != null) {
                this.f22761f = sparseArray.clone();
            } else {
                this.f22761f = new SparseArray(this.f22763h);
            }
            int i5 = this.f22763h;
            for (int i6 = 0; i6 < i5; i6++) {
                Drawable drawable = drawableArr[i6];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f22761f.put(i6, constantState);
                    } else {
                        this.f22762g[i6] = drawableArr[i6];
                    }
                }
            }
        }

        private void e() {
            SparseArray sparseArray = this.f22761f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i5 = 0; i5 < size; i5++) {
                    this.f22762g[this.f22761f.keyAt(i5)] = s(((Drawable.ConstantState) this.f22761f.valueAt(i5)).newDrawable(this.f22757b));
                }
                this.f22761f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                N.a.m(drawable, this.f22781z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f22756a);
            return mutate;
        }

        public final int a(Drawable drawable) {
            int i5 = this.f22763h;
            if (i5 >= this.f22762g.length) {
                o(i5, i5 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f22756a);
            this.f22762g[i5] = drawable;
            this.f22763h++;
            this.f22760e = drawable.getChangingConfigurations() | this.f22760e;
            p();
            this.f22766k = null;
            this.f22765j = false;
            this.f22768m = false;
            this.f22777v = false;
            return i5;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i5 = this.f22763h;
                Drawable[] drawableArr = this.f22762g;
                for (int i6 = 0; i6 < i5; i6++) {
                    Drawable drawable = drawableArr[i6];
                    if (drawable != null && N.a.b(drawable)) {
                        N.a.a(drawableArr[i6], theme);
                        this.f22760e |= drawableArr[i6].getChangingConfigurations();
                    }
                }
                y(C0245b.c(theme));
            }
        }

        public boolean c() {
            if (this.f22777v) {
                return this.f22778w;
            }
            e();
            this.f22777v = true;
            int i5 = this.f22763h;
            Drawable[] drawableArr = this.f22762g;
            for (int i6 = 0; i6 < i5; i6++) {
                if (drawableArr[i6].getConstantState() == null) {
                    this.f22778w = false;
                    return false;
                }
            }
            this.f22778w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i5 = this.f22763h;
            Drawable[] drawableArr = this.f22762g;
            for (int i6 = 0; i6 < i5; i6++) {
                Drawable drawable = drawableArr[i6];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f22761f.get(i6);
                    if (constantState != null && C0245b.a(constantState)) {
                        return true;
                    }
                } else if (N.a.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        protected void d() {
            this.f22768m = true;
            e();
            int i5 = this.f22763h;
            Drawable[] drawableArr = this.f22762g;
            this.f22770o = -1;
            this.f22769n = -1;
            this.f22772q = 0;
            this.f22771p = 0;
            for (int i6 = 0; i6 < i5; i6++) {
                Drawable drawable = drawableArr[i6];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f22769n) {
                    this.f22769n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f22770o) {
                    this.f22770o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f22771p) {
                    this.f22771p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f22772q) {
                    this.f22772q = minimumHeight;
                }
            }
        }

        final int f() {
            return this.f22762g.length;
        }

        public final Drawable g(int i5) {
            int indexOfKey;
            Drawable drawable = this.f22762g[i5];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f22761f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i5)) < 0) {
                return null;
            }
            Drawable s5 = s(((Drawable.ConstantState) this.f22761f.valueAt(indexOfKey)).newDrawable(this.f22757b));
            this.f22762g[i5] = s5;
            this.f22761f.removeAt(indexOfKey);
            if (this.f22761f.size() == 0) {
                this.f22761f = null;
            }
            return s5;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f22759d | this.f22760e;
        }

        public final int h() {
            return this.f22763h;
        }

        public final int i() {
            if (!this.f22768m) {
                d();
            }
            return this.f22770o;
        }

        public final int j() {
            if (!this.f22768m) {
                d();
            }
            return this.f22772q;
        }

        public final int k() {
            if (!this.f22768m) {
                d();
            }
            return this.f22771p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f22764i) {
                return null;
            }
            Rect rect2 = this.f22766k;
            if (rect2 != null || this.f22765j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i5 = this.f22763h;
            Drawable[] drawableArr = this.f22762g;
            for (int i6 = 0; i6 < i5; i6++) {
                if (drawableArr[i6].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i7 = rect3.left;
                    if (i7 > rect.left) {
                        rect.left = i7;
                    }
                    int i8 = rect3.top;
                    if (i8 > rect.top) {
                        rect.top = i8;
                    }
                    int i9 = rect3.right;
                    if (i9 > rect.right) {
                        rect.right = i9;
                    }
                    int i10 = rect3.bottom;
                    if (i10 > rect.bottom) {
                        rect.bottom = i10;
                    }
                }
            }
            this.f22765j = true;
            this.f22766k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f22768m) {
                d();
            }
            return this.f22769n;
        }

        public final int n() {
            if (this.f22773r) {
                return this.f22774s;
            }
            e();
            int i5 = this.f22763h;
            Drawable[] drawableArr = this.f22762g;
            int opacity = i5 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i6 = 1; i6 < i5; i6++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i6].getOpacity());
            }
            this.f22774s = opacity;
            this.f22773r = true;
            return opacity;
        }

        public void o(int i5, int i6) {
            Drawable[] drawableArr = new Drawable[i6];
            Drawable[] drawableArr2 = this.f22762g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i5);
            }
            this.f22762g = drawableArr;
        }

        void p() {
            this.f22773r = false;
            this.f22775t = false;
        }

        public final boolean q() {
            return this.f22767l;
        }

        abstract void r();

        public final void t(boolean z5) {
            this.f22767l = z5;
        }

        public final void u(int i5) {
            this.f22747A = i5;
        }

        public final void v(int i5) {
            this.f22748B = i5;
        }

        final boolean w(int i5, int i6) {
            int i7 = this.f22763h;
            Drawable[] drawableArr = this.f22762g;
            boolean z5 = false;
            for (int i8 = 0; i8 < i7; i8++) {
                Drawable drawable = drawableArr[i8];
                if (drawable != null) {
                    boolean m5 = Build.VERSION.SDK_INT >= 23 ? N.a.m(drawable, i5) : false;
                    if (i8 == i6) {
                        z5 = m5;
                    }
                }
            }
            this.f22781z = i5;
            return z5;
        }

        public final void x(boolean z5) {
            this.f22764i = z5;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f22757b = resources;
                int f5 = b.f(resources, this.f22758c);
                int i5 = this.f22758c;
                this.f22758c = f5;
                if (i5 != f5) {
                    this.f22768m = false;
                    this.f22765j = false;
                }
            }
        }
    }

    private void d(Drawable drawable) {
        if (this.f22744l == null) {
            this.f22744l = new c();
        }
        drawable.setCallback(this.f22744l.b(drawable.getCallback()));
        try {
            if (this.f22733a.f22747A <= 0 && this.f22738f) {
                drawable.setAlpha(this.f22737e);
            }
            d dVar = this.f22733a;
            if (dVar.f22751E) {
                drawable.setColorFilter(dVar.f22750D);
            } else {
                if (dVar.f22754H) {
                    N.a.o(drawable, dVar.f22752F);
                }
                d dVar2 = this.f22733a;
                if (dVar2.f22755I) {
                    N.a.p(drawable, dVar2.f22753G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f22733a.f22779x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                N.a.m(drawable, N.a.f(this));
            }
            N.a.j(drawable, this.f22733a.f22749C);
            Rect rect = this.f22734b;
            if (rect != null) {
                N.a.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f22744l.a());
        } catch (Throwable th) {
            drawable.setCallback(this.f22744l.a());
            throw th;
        }
    }

    private boolean e() {
        return isAutoMirrored() && N.a.f(this) == 1;
    }

    static int f(Resources resources, int i5) {
        if (resources != null) {
            i5 = resources.getDisplayMetrics().densityDpi;
        }
        if (i5 == 0) {
            return 160;
        }
        return i5;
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
            r13.f22738f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f22735c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L38
            long r9 = r13.f22742j
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L3a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L22
            int r9 = r13.f22737e
            r3.setAlpha(r9)
            r13.f22742j = r6
            goto L3a
        L22:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            p.b$d r9 = r13.f22733a
            int r9 = r9.f22747A
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f22737e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L3b
        L38:
            r13.f22742j = r6
        L3a:
            r3 = 0
        L3b:
            android.graphics.drawable.Drawable r9 = r13.f22736d
            if (r9 == 0) goto L65
            long r10 = r13.f22743k
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L67
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L52
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f22736d = r0
            r13.f22743k = r6
            goto L67
        L52:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            p.b$d r4 = r13.f22733a
            int r4 = r4.f22748B
            int r3 = r3 / r4
            int r4 = r13.f22737e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L68
        L65:
            r13.f22743k = r6
        L67:
            r0 = r3
        L68:
            if (r14 == 0) goto L74
            if (r0 == 0) goto L74
            java.lang.Runnable r14 = r13.f22741i
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p.b.a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f22733a.b(theme);
    }

    abstract d b();

    int c() {
        return this.f22739g;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f22733a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f22735c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f22736d;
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
            int r0 = r9.f22739g
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            p.b$d r0 = r9.f22733a
            int r0 = r0.f22748B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f22736d
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f22735c
            if (r0 == 0) goto L29
            r9.f22736d = r0
            p.b$d r0 = r9.f22733a
            int r0 = r0.f22748B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f22743k = r0
            goto L35
        L29:
            r9.f22736d = r4
            r9.f22743k = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f22735c
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            p.b$d r0 = r9.f22733a
            int r1 = r0.f22763h
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.g(r10)
            r9.f22735c = r0
            r9.f22739g = r10
            if (r0 == 0) goto L5a
            p.b$d r10 = r9.f22733a
            int r10 = r10.f22747A
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f22742j = r2
        L51:
            r9.d(r0)
            goto L5a
        L55:
            r9.f22735c = r4
            r10 = -1
            r9.f22739g = r10
        L5a:
            long r0 = r9.f22742j
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L67
            long r0 = r9.f22743k
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L79
        L67:
            java.lang.Runnable r0 = r9.f22741i
            if (r0 != 0) goto L73
            p.b$a r0 = new p.b$a
            r0.<init>()
            r9.f22741i = r0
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
        return this.f22737e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f22733a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f22733a.c()) {
            return null;
        }
        this.f22733a.f22759d = getChangingConfigurations();
        return this.f22733a;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f22735c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f22734b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f22733a.q()) {
            return this.f22733a.i();
        }
        Drawable drawable = this.f22735c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f22733a.q()) {
            return this.f22733a.m();
        }
        Drawable drawable = this.f22735c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f22733a.q()) {
            return this.f22733a.j();
        }
        Drawable drawable = this.f22735c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f22733a.q()) {
            return this.f22733a.k();
        }
        Drawable drawable = this.f22735c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f22735c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f22733a.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f22735c;
        if (drawable != null) {
            C0245b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect l5 = this.f22733a.l();
        if (l5 != null) {
            rect.set(l5);
            padding = (l5.right | ((l5.left | l5.top) | l5.bottom)) != 0;
        } else {
            Drawable drawable = this.f22735c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i5 = rect.left;
            rect.left = rect.right;
            rect.right = i5;
        }
        return padding;
    }

    void h(d dVar) {
        this.f22733a = dVar;
        int i5 = this.f22739g;
        if (i5 >= 0) {
            Drawable g5 = dVar.g(i5);
            this.f22735c = g5;
            if (g5 != null) {
                d(g5);
            }
        }
        this.f22736d = null;
    }

    final void i(Resources resources) {
        this.f22733a.y(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f22733a;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable != this.f22735c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f22733a.f22749C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z5;
        Drawable drawable = this.f22736d;
        boolean z6 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f22736d = null;
            z5 = true;
        } else {
            z5 = false;
        }
        Drawable drawable2 = this.f22735c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f22738f) {
                this.f22735c.setAlpha(this.f22737e);
            }
        }
        if (this.f22743k != 0) {
            this.f22743k = 0L;
            z5 = true;
        }
        if (this.f22742j != 0) {
            this.f22742j = 0L;
        } else {
            z6 = z5;
        }
        if (z6) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f22740h && super.mutate() == this) {
            d b5 = b();
            b5.r();
            h(b5);
            this.f22740h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f22736d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f22735c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i5) {
        return this.f22733a.w(i5, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i5) {
        Drawable drawable = this.f22736d;
        if (drawable != null) {
            return drawable.setLevel(i5);
        }
        Drawable drawable2 = this.f22735c;
        if (drawable2 != null) {
            return drawable2.setLevel(i5);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        if (drawable != this.f22735c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        if (this.f22738f && this.f22737e == i5) {
            return;
        }
        this.f22738f = true;
        this.f22737e = i5;
        Drawable drawable = this.f22735c;
        if (drawable != null) {
            if (this.f22742j == 0) {
                drawable.setAlpha(i5);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z5) {
        d dVar = this.f22733a;
        if (dVar.f22749C != z5) {
            dVar.f22749C = z5;
            Drawable drawable = this.f22735c;
            if (drawable != null) {
                N.a.j(drawable, z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f22733a;
        dVar.f22751E = true;
        if (dVar.f22750D != colorFilter) {
            dVar.f22750D = colorFilter;
            Drawable drawable = this.f22735c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z5) {
        d dVar = this.f22733a;
        if (dVar.f22779x != z5) {
            dVar.f22779x = z5;
            Drawable drawable = this.f22735c;
            if (drawable != null) {
                drawable.setDither(z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f5, float f6) {
        Drawable drawable = this.f22735c;
        if (drawable != null) {
            N.a.k(drawable, f5, f6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i5, int i6, int i7, int i8) {
        Rect rect = this.f22734b;
        if (rect == null) {
            this.f22734b = new Rect(i5, i6, i7, i8);
        } else {
            rect.set(i5, i6, i7, i8);
        }
        Drawable drawable = this.f22735c;
        if (drawable != null) {
            N.a.l(drawable, i5, i6, i7, i8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i5) {
        setTintList(ColorStateList.valueOf(i5));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f22733a;
        dVar.f22754H = true;
        if (dVar.f22752F != colorStateList) {
            dVar.f22752F = colorStateList;
            N.a.o(this.f22735c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f22733a;
        dVar.f22755I = true;
        if (dVar.f22753G != mode) {
            dVar.f22753G = mode;
            N.a.p(this.f22735c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        Drawable drawable = this.f22736d;
        if (drawable != null) {
            drawable.setVisible(z5, z6);
        }
        Drawable drawable2 = this.f22735c;
        if (drawable2 != null) {
            drawable2.setVisible(z5, z6);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f22735c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    static class c implements Drawable.Callback {

        /* renamed from: a, reason: collision with root package name */
        private Drawable.Callback f22746a;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f22746a;
            this.f22746a = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f22746a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
            Drawable.Callback callback = this.f22746a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j5);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f22746a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }
    }
}
