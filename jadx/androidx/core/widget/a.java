package androidx.core.widget;

import W.X;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: Y, reason: collision with root package name */
    private static final int f6310Y = ViewConfiguration.getTapTimeout();

    /* renamed from: X, reason: collision with root package name */
    private boolean f6311X;

    /* renamed from: c, reason: collision with root package name */
    final View f6314c;

    /* renamed from: d, reason: collision with root package name */
    private Runnable f6315d;

    /* renamed from: g, reason: collision with root package name */
    private int f6318g;

    /* renamed from: h, reason: collision with root package name */
    private int f6319h;

    /* renamed from: l, reason: collision with root package name */
    private boolean f6323l;

    /* renamed from: v, reason: collision with root package name */
    boolean f6324v;

    /* renamed from: w, reason: collision with root package name */
    boolean f6325w;

    /* renamed from: x, reason: collision with root package name */
    boolean f6326x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f6327y;

    /* renamed from: a, reason: collision with root package name */
    final C0096a f6312a = new C0096a();

    /* renamed from: b, reason: collision with root package name */
    private final Interpolator f6313b = new AccelerateInterpolator();

    /* renamed from: e, reason: collision with root package name */
    private float[] f6316e = {0.0f, 0.0f};

    /* renamed from: f, reason: collision with root package name */
    private float[] f6317f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: i, reason: collision with root package name */
    private float[] f6320i = {0.0f, 0.0f};

    /* renamed from: j, reason: collision with root package name */
    private float[] f6321j = {0.0f, 0.0f};

    /* renamed from: k, reason: collision with root package name */
    private float[] f6322k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0096a {

        /* renamed from: a, reason: collision with root package name */
        private int f6328a;

        /* renamed from: b, reason: collision with root package name */
        private int f6329b;

        /* renamed from: c, reason: collision with root package name */
        private float f6330c;

        /* renamed from: d, reason: collision with root package name */
        private float f6331d;

        /* renamed from: j, reason: collision with root package name */
        private float f6337j;

        /* renamed from: k, reason: collision with root package name */
        private int f6338k;

        /* renamed from: e, reason: collision with root package name */
        private long f6332e = Long.MIN_VALUE;

        /* renamed from: i, reason: collision with root package name */
        private long f6336i = -1;

        /* renamed from: f, reason: collision with root package name */
        private long f6333f = 0;

        /* renamed from: g, reason: collision with root package name */
        private int f6334g = 0;

        /* renamed from: h, reason: collision with root package name */
        private int f6335h = 0;

        C0096a() {
        }

        private float e(long j5) {
            if (j5 < this.f6332e) {
                return 0.0f;
            }
            long j6 = this.f6336i;
            if (j6 < 0 || j5 < j6) {
                return a.e((j5 - r0) / this.f6328a, 0.0f, 1.0f) * 0.5f;
            }
            float f5 = this.f6337j;
            return (1.0f - f5) + (f5 * a.e((j5 - j6) / this.f6338k, 0.0f, 1.0f));
        }

        private float g(float f5) {
            return ((-4.0f) * f5 * f5) + (f5 * 4.0f);
        }

        public void a() {
            if (this.f6333f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float g5 = g(e(currentAnimationTimeMillis));
            long j5 = currentAnimationTimeMillis - this.f6333f;
            this.f6333f = currentAnimationTimeMillis;
            float f5 = j5 * g5;
            this.f6334g = (int) (this.f6330c * f5);
            this.f6335h = (int) (f5 * this.f6331d);
        }

        public int b() {
            return this.f6334g;
        }

        public int c() {
            return this.f6335h;
        }

        public int d() {
            float f5 = this.f6330c;
            return (int) (f5 / Math.abs(f5));
        }

        public int f() {
            float f5 = this.f6331d;
            return (int) (f5 / Math.abs(f5));
        }

        public boolean h() {
            return this.f6336i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f6336i + ((long) this.f6338k);
        }

        public void i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f6338k = a.f((int) (currentAnimationTimeMillis - this.f6332e), 0, this.f6329b);
            this.f6337j = e(currentAnimationTimeMillis);
            this.f6336i = currentAnimationTimeMillis;
        }

        public void j(int i5) {
            this.f6329b = i5;
        }

        public void k(int i5) {
            this.f6328a = i5;
        }

        public void l(float f5, float f6) {
            this.f6330c = f5;
            this.f6331d = f6;
        }

        public void m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f6332e = currentAnimationTimeMillis;
            this.f6336i = -1L;
            this.f6333f = currentAnimationTimeMillis;
            this.f6337j = 0.5f;
            this.f6334g = 0;
            this.f6335h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f6326x) {
                if (aVar.f6324v) {
                    aVar.f6324v = false;
                    aVar.f6312a.m();
                }
                C0096a c0096a = a.this.f6312a;
                if (c0096a.h() || !a.this.u()) {
                    a.this.f6326x = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f6325w) {
                    aVar2.f6325w = false;
                    aVar2.c();
                }
                c0096a.a();
                a.this.j(c0096a.b(), c0096a.c());
                X.g0(a.this.f6314c, this);
            }
        }
    }

    public a(View view) {
        this.f6314c = view;
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        float f6 = (int) ((1575.0f * f5) + 0.5f);
        o(f6, f6);
        float f7 = (int) ((f5 * 315.0f) + 0.5f);
        p(f7, f7);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f6310Y);
        r(500);
        q(500);
    }

    private float d(int i5, float f5, float f6, float f7) {
        float h5 = h(this.f6316e[i5], f6, this.f6317f[i5], f5);
        if (h5 == 0.0f) {
            return 0.0f;
        }
        float f8 = this.f6320i[i5];
        float f9 = this.f6321j[i5];
        float f10 = this.f6322k[i5];
        float f11 = f8 * f7;
        return h5 > 0.0f ? e(h5 * f11, f9, f10) : -e((-h5) * f11, f9, f10);
    }

    static float e(float f5, float f6, float f7) {
        return f5 > f7 ? f7 : f5 < f6 ? f6 : f5;
    }

    static int f(int i5, int i6, int i7) {
        return i5 > i7 ? i7 : i5 < i6 ? i6 : i5;
    }

    private float g(float f5, float f6) {
        if (f6 == 0.0f) {
            return 0.0f;
        }
        int i5 = this.f6318g;
        if (i5 == 0 || i5 == 1) {
            if (f5 < f6) {
                if (f5 >= 0.0f) {
                    return 1.0f - (f5 / f6);
                }
                if (this.f6326x && i5 == 1) {
                    return 1.0f;
                }
            }
        } else if (i5 == 2 && f5 < 0.0f) {
            return f5 / (-f6);
        }
        return 0.0f;
    }

    private float h(float f5, float f6, float f7, float f8) {
        float interpolation;
        float e5 = e(f5 * f6, 0.0f, f7);
        float g5 = g(f6 - f8, e5) - g(f8, e5);
        if (g5 < 0.0f) {
            interpolation = -this.f6313b.getInterpolation(-g5);
        } else {
            if (g5 <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f6313b.getInterpolation(g5);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f6324v) {
            this.f6326x = false;
        } else {
            this.f6312a.i();
        }
    }

    private void v() {
        int i5;
        if (this.f6315d == null) {
            this.f6315d = new b();
        }
        this.f6326x = true;
        this.f6324v = true;
        if (this.f6323l || (i5 = this.f6319h) <= 0) {
            this.f6315d.run();
        } else {
            X.h0(this.f6314c, this.f6315d, i5);
        }
        this.f6323l = true;
    }

    public abstract boolean a(int i5);

    public abstract boolean b(int i5);

    void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f6314c.onTouchEvent(obtain);
        obtain.recycle();
    }

    public abstract void j(int i5, int i6);

    public a k(int i5) {
        this.f6319h = i5;
        return this;
    }

    public a l(int i5) {
        this.f6318g = i5;
        return this;
    }

    public a m(boolean z5) {
        if (this.f6327y && !z5) {
            i();
        }
        this.f6327y = z5;
        return this;
    }

    public a n(float f5, float f6) {
        float[] fArr = this.f6317f;
        fArr[0] = f5;
        fArr[1] = f6;
        return this;
    }

    public a o(float f5, float f6) {
        float[] fArr = this.f6322k;
        fArr[0] = f5 / 1000.0f;
        fArr[1] = f6 / 1000.0f;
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
            boolean r0 = r5.f6327y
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
            r5.f6325w = r2
            r5.f6323l = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f6314c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f6314c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f6312a
            r7.l(r0, r6)
            boolean r6 = r5.f6326x
            if (r6 != 0) goto L58
            boolean r6 = r5.u()
            if (r6 == 0) goto L58
            r5.v()
        L58:
            boolean r6 = r5.f6311X
            if (r6 == 0) goto L61
            boolean r6 = r5.f6326x
            if (r6 == 0) goto L61
            return r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public a p(float f5, float f6) {
        float[] fArr = this.f6321j;
        fArr[0] = f5 / 1000.0f;
        fArr[1] = f6 / 1000.0f;
        return this;
    }

    public a q(int i5) {
        this.f6312a.j(i5);
        return this;
    }

    public a r(int i5) {
        this.f6312a.k(i5);
        return this;
    }

    public a s(float f5, float f6) {
        float[] fArr = this.f6316e;
        fArr[0] = f5;
        fArr[1] = f6;
        return this;
    }

    public a t(float f5, float f6) {
        float[] fArr = this.f6320i;
        fArr[0] = f5 / 1000.0f;
        fArr[1] = f6 / 1000.0f;
        return this;
    }

    boolean u() {
        C0096a c0096a = this.f6312a;
        int f5 = c0096a.f();
        int d5 = c0096a.d();
        if (f5 == 0 || !b(f5)) {
            return d5 != 0 && a(d5);
        }
        return true;
    }
}
