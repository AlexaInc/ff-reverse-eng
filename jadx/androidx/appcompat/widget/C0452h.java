package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.M;
import n.AbstractC2186a;
import n.AbstractC2188c;
import n.AbstractC2189d;
import n.AbstractC2190e;
import o.AbstractC2242a;

/* renamed from: androidx.appcompat.widget.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0452h {

    /* renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f5267b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    private static C0452h f5268c;

    /* renamed from: a, reason: collision with root package name */
    private M f5269a;

    /* renamed from: androidx.appcompat.widget.h$a */
    class a implements M.f {

        /* renamed from: a, reason: collision with root package name */
        private final int[] f5270a = {AbstractC2190e.f21983R, AbstractC2190e.f21981P, AbstractC2190e.f21985a};

        /* renamed from: b, reason: collision with root package name */
        private final int[] f5271b = {AbstractC2190e.f21999o, AbstractC2190e.f21967B, AbstractC2190e.f22004t, AbstractC2190e.f22000p, AbstractC2190e.f22001q, AbstractC2190e.f22003s, AbstractC2190e.f22002r};

        /* renamed from: c, reason: collision with root package name */
        private final int[] f5272c = {AbstractC2190e.f21980O, AbstractC2190e.f21982Q, AbstractC2190e.f21995k, AbstractC2190e.f21976K, AbstractC2190e.f21977L, AbstractC2190e.f21978M, AbstractC2190e.f21979N};

        /* renamed from: d, reason: collision with root package name */
        private final int[] f5273d = {AbstractC2190e.f22007w, AbstractC2190e.f21993i, AbstractC2190e.f22006v};

        /* renamed from: e, reason: collision with root package name */
        private final int[] f5274e = {AbstractC2190e.f21975J, AbstractC2190e.f21984S};

        /* renamed from: f, reason: collision with root package name */
        private final int[] f5275f = {AbstractC2190e.f21987c, AbstractC2190e.f21991g, AbstractC2190e.f21988d, AbstractC2190e.f21992h};

        a() {
        }

        private boolean f(int[] iArr, int i5) {
            for (int i6 : iArr) {
                if (i6 == i5) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i5) {
            int c5 = S.c(context, AbstractC2186a.f21937t);
            return new ColorStateList(new int[][]{S.f4983b, S.f4986e, S.f4984c, S.f4990i}, new int[]{S.b(context, AbstractC2186a.f21935r), M.a.g(c5, i5), M.a.g(c5, i5), i5});
        }

        private ColorStateList i(Context context) {
            return h(context, S.c(context, AbstractC2186a.f21934q));
        }

        private ColorStateList j(Context context) {
            return h(context, S.c(context, AbstractC2186a.f21935r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList e5 = S.e(context, AbstractC2186a.f21939v);
            if (e5 == null || !e5.isStateful()) {
                iArr[0] = S.f4983b;
                iArr2[0] = S.b(context, AbstractC2186a.f21939v);
                iArr[1] = S.f4987f;
                iArr2[1] = S.c(context, AbstractC2186a.f21936s);
                iArr[2] = S.f4990i;
                iArr2[2] = S.c(context, AbstractC2186a.f21939v);
            } else {
                int[] iArr3 = S.f4983b;
                iArr[0] = iArr3;
                iArr2[0] = e5.getColorForState(iArr3, 0);
                iArr[1] = S.f4987f;
                iArr2[1] = S.c(context, AbstractC2186a.f21936s);
                iArr[2] = S.f4990i;
                iArr2[2] = e5.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(M m5, Context context, int i5) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i5);
            Drawable j5 = m5.j(context, AbstractC2190e.f21971F);
            Drawable j6 = m5.j(context, AbstractC2190e.f21972G);
            if ((j5 instanceof BitmapDrawable) && j5.getIntrinsicWidth() == dimensionPixelSize && j5.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) j5;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j5.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j5.draw(canvas);
                bitmapDrawable = new BitmapDrawable(createBitmap);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((j6 instanceof BitmapDrawable) && j6.getIntrinsicWidth() == dimensionPixelSize && j6.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j6;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j6.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j6.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i5, PorterDuff.Mode mode) {
            Drawable mutate = drawable.mutate();
            if (mode == null) {
                mode = C0452h.f5267b;
            }
            mutate.setColorFilter(C0452h.e(i5, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0067 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0052  */
        @Override // androidx.appcompat.widget.M.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean a(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.C0452h.a()
                int[] r1 = r6.f5270a
                boolean r1 = r6.f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = n.AbstractC2186a.f21938u
            L11:
                r1 = r0
            L12:
                r0 = -1
                r5 = 1
                goto L50
            L15:
                int[] r1 = r6.f5272c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = n.AbstractC2186a.f21936s
                goto L11
            L20:
                int[] r1 = r6.f5273d
                boolean r1 = r6.f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r8 = 16842801(0x1010031, float:2.3693695E-38)
                goto L12
            L32:
                int r1 = n.AbstractC2190e.f22005u
                if (r8 != r1) goto L47
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r1 = r0
                r5 = 1
                r0 = r8
                r8 = 16842800(0x1010030, float:2.3693693E-38)
                goto L50
            L47:
                int r1 = n.AbstractC2190e.f21996l
                if (r8 != r1) goto L4c
                goto L2d
            L4c:
                r1 = r0
                r8 = 0
                r0 = -1
                r5 = 0
            L50:
                if (r5 == 0) goto L67
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r7 = androidx.appcompat.widget.S.c(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.C0452h.e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L66
                r9.setAlpha(r0)
            L66:
                return r2
            L67:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0452h.a.a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.M.f
        public PorterDuff.Mode b(int i5) {
            if (i5 == AbstractC2190e.f21973H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.M.f
        public Drawable c(M m5, Context context, int i5) {
            if (i5 == AbstractC2190e.f21994j) {
                return new LayerDrawable(new Drawable[]{m5.j(context, AbstractC2190e.f21993i), m5.j(context, AbstractC2190e.f21995k)});
            }
            if (i5 == AbstractC2190e.f22009y) {
                return l(m5, context, AbstractC2189d.f21959g);
            }
            if (i5 == AbstractC2190e.f22008x) {
                return l(m5, context, AbstractC2189d.f21960h);
            }
            if (i5 == AbstractC2190e.f22010z) {
                return l(m5, context, AbstractC2189d.f21961i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.M.f
        public ColorStateList d(Context context, int i5) {
            if (i5 == AbstractC2190e.f21997m) {
                return AbstractC2242a.a(context, AbstractC2188c.f21949e);
            }
            if (i5 == AbstractC2190e.f21974I) {
                return AbstractC2242a.a(context, AbstractC2188c.f21952h);
            }
            if (i5 == AbstractC2190e.f21973H) {
                return k(context);
            }
            if (i5 == AbstractC2190e.f21990f) {
                return j(context);
            }
            if (i5 == AbstractC2190e.f21986b) {
                return g(context);
            }
            if (i5 == AbstractC2190e.f21989e) {
                return i(context);
            }
            if (i5 == AbstractC2190e.f21969D || i5 == AbstractC2190e.f21970E) {
                return AbstractC2242a.a(context, AbstractC2188c.f21951g);
            }
            if (f(this.f5271b, i5)) {
                return S.e(context, AbstractC2186a.f21938u);
            }
            if (f(this.f5274e, i5)) {
                return AbstractC2242a.a(context, AbstractC2188c.f21948d);
            }
            if (f(this.f5275f, i5)) {
                return AbstractC2242a.a(context, AbstractC2188c.f21947c);
            }
            if (i5 == AbstractC2190e.f21966A) {
                return AbstractC2242a.a(context, AbstractC2188c.f21950f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.M.f
        public boolean e(Context context, int i5, Drawable drawable) {
            if (i5 == AbstractC2190e.f21968C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), S.c(context, AbstractC2186a.f21938u), C0452h.f5267b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), S.c(context, AbstractC2186a.f21938u), C0452h.f5267b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), S.c(context, AbstractC2186a.f21936s), C0452h.f5267b);
                return true;
            }
            if (i5 != AbstractC2190e.f22009y && i5 != AbstractC2190e.f22008x && i5 != AbstractC2190e.f22010z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), S.b(context, AbstractC2186a.f21938u), C0452h.f5267b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), S.c(context, AbstractC2186a.f21936s), C0452h.f5267b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), S.c(context, AbstractC2186a.f21936s), C0452h.f5267b);
            return true;
        }
    }

    public static synchronized C0452h b() {
        C0452h c0452h;
        synchronized (C0452h.class) {
            try {
                if (f5268c == null) {
                    h();
                }
                c0452h = f5268c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0452h;
    }

    public static synchronized PorterDuffColorFilter e(int i5, PorterDuff.Mode mode) {
        PorterDuffColorFilter l5;
        synchronized (C0452h.class) {
            l5 = M.l(i5, mode);
        }
        return l5;
    }

    public static synchronized void h() {
        synchronized (C0452h.class) {
            if (f5268c == null) {
                C0452h c0452h = new C0452h();
                f5268c = c0452h;
                c0452h.f5269a = M.h();
                f5268c.f5269a.u(new a());
            }
        }
    }

    static void i(Drawable drawable, U u5, int[] iArr) {
        M.w(drawable, u5, iArr);
    }

    public synchronized Drawable c(Context context, int i5) {
        return this.f5269a.j(context, i5);
    }

    synchronized Drawable d(Context context, int i5, boolean z5) {
        return this.f5269a.k(context, i5, z5);
    }

    synchronized ColorStateList f(Context context, int i5) {
        return this.f5269a.m(context, i5);
    }

    public synchronized void g(Context context) {
        this.f5269a.s(context);
    }
}
