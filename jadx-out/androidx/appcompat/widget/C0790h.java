package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0790h {

    /* renamed from: b, reason: collision with root package name */
    private static final android.graphics.PorterDuff.Mode f8210b = android.graphics.PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    private static androidx.appcompat.widget.C0790h f8211c;

    /* renamed from: a, reason: collision with root package name */
    private androidx.appcompat.widget.M f8212a;

    /* renamed from: androidx.appcompat.widget.h$a */
    class a implements androidx.appcompat.widget.M.f {

        /* renamed from: a, reason: collision with root package name */
        private final int[] f8213a = {n.AbstractC2964e.f28991R, n.AbstractC2964e.f28989P, n.AbstractC2964e.f28993a};

        /* renamed from: b, reason: collision with root package name */
        private final int[] f8214b = {n.AbstractC2964e.f29007o, n.AbstractC2964e.f28975B, n.AbstractC2964e.f29012t, n.AbstractC2964e.f29008p, n.AbstractC2964e.f29009q, n.AbstractC2964e.f29011s, n.AbstractC2964e.f29010r};

        /* renamed from: c, reason: collision with root package name */
        private final int[] f8215c = {n.AbstractC2964e.f28988O, n.AbstractC2964e.f28990Q, n.AbstractC2964e.f29003k, n.AbstractC2964e.f28984K, n.AbstractC2964e.f28985L, n.AbstractC2964e.f28986M, n.AbstractC2964e.f28987N};

        /* renamed from: d, reason: collision with root package name */
        private final int[] f8216d = {n.AbstractC2964e.f29015w, n.AbstractC2964e.f29001i, n.AbstractC2964e.f29014v};

        /* renamed from: e, reason: collision with root package name */
        private final int[] f8217e = {n.AbstractC2964e.f28983J, n.AbstractC2964e.f28992S};

        /* renamed from: f, reason: collision with root package name */
        private final int[] f8218f = {n.AbstractC2964e.f28995c, n.AbstractC2964e.f28999g, n.AbstractC2964e.f28996d, n.AbstractC2964e.f29000h};

        a() {
        }

        private boolean f(int[] iArr, int i9) {
            for (int i10 : iArr) {
                if (i10 == i9) {
                    return true;
                }
            }
            return false;
        }

        private android.content.res.ColorStateList g(android.content.Context context) {
            return h(context, 0);
        }

        private android.content.res.ColorStateList h(android.content.Context context, int i9) {
            int c9 = androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28945t);
            return new android.content.res.ColorStateList(new int[][]{androidx.appcompat.widget.S.f7926b, androidx.appcompat.widget.S.f7929e, androidx.appcompat.widget.S.f7927c, androidx.appcompat.widget.S.f7933i}, new int[]{androidx.appcompat.widget.S.b(context, n.AbstractC2960a.f28943r), M.a.g(c9, i9), M.a.g(c9, i9), i9});
        }

        private android.content.res.ColorStateList i(android.content.Context context) {
            return h(context, androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28942q));
        }

        private android.content.res.ColorStateList j(android.content.Context context) {
            return h(context, androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28943r));
        }

        private android.content.res.ColorStateList k(android.content.Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            android.content.res.ColorStateList e9 = androidx.appcompat.widget.S.e(context, n.AbstractC2960a.f28947v);
            if (e9 == null || !e9.isStateful()) {
                iArr[0] = androidx.appcompat.widget.S.f7926b;
                iArr2[0] = androidx.appcompat.widget.S.b(context, n.AbstractC2960a.f28947v);
                iArr[1] = androidx.appcompat.widget.S.f7930f;
                iArr2[1] = androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28944s);
                iArr[2] = androidx.appcompat.widget.S.f7933i;
                iArr2[2] = androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28947v);
            } else {
                int[] iArr3 = androidx.appcompat.widget.S.f7926b;
                iArr[0] = iArr3;
                iArr2[0] = e9.getColorForState(iArr3, 0);
                iArr[1] = androidx.appcompat.widget.S.f7930f;
                iArr2[1] = androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28944s);
                iArr[2] = androidx.appcompat.widget.S.f7933i;
                iArr2[2] = e9.getDefaultColor();
            }
            return new android.content.res.ColorStateList(iArr, iArr2);
        }

        private android.graphics.drawable.LayerDrawable l(androidx.appcompat.widget.M m9, android.content.Context context, int i9) {
            android.graphics.drawable.BitmapDrawable bitmapDrawable;
            android.graphics.drawable.BitmapDrawable bitmapDrawable2;
            android.graphics.drawable.BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i9);
            android.graphics.drawable.Drawable j9 = m9.j(context, n.AbstractC2964e.f28979F);
            android.graphics.drawable.Drawable j10 = m9.j(context, n.AbstractC2964e.f28980G);
            if ((j9 instanceof android.graphics.drawable.BitmapDrawable) && j9.getIntrinsicWidth() == dimensionPixelSize && j9.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (android.graphics.drawable.BitmapDrawable) j9;
                bitmapDrawable2 = new android.graphics.drawable.BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                android.graphics.Bitmap createBitmap = android.graphics.Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, android.graphics.Bitmap.Config.ARGB_8888);
                android.graphics.Canvas canvas = new android.graphics.Canvas(createBitmap);
                j9.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j9.draw(canvas);
                bitmapDrawable = new android.graphics.drawable.BitmapDrawable(createBitmap);
                bitmapDrawable2 = new android.graphics.drawable.BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(android.graphics.Shader.TileMode.REPEAT);
            if ((j10 instanceof android.graphics.drawable.BitmapDrawable) && j10.getIntrinsicWidth() == dimensionPixelSize && j10.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (android.graphics.drawable.BitmapDrawable) j10;
            } else {
                android.graphics.Bitmap createBitmap2 = android.graphics.Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, android.graphics.Bitmap.Config.ARGB_8888);
                android.graphics.Canvas canvas2 = new android.graphics.Canvas(createBitmap2);
                j10.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j10.draw(canvas2);
                bitmapDrawable3 = new android.graphics.drawable.BitmapDrawable(createBitmap2);
            }
            android.graphics.drawable.LayerDrawable layerDrawable = new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        private void m(android.graphics.drawable.Drawable drawable, int i9, android.graphics.PorterDuff.Mode mode) {
            android.graphics.drawable.Drawable mutate = drawable.mutate();
            if (mode == null) {
                mode = androidx.appcompat.widget.C0790h.f8210b;
            }
            mutate.setColorFilter(androidx.appcompat.widget.C0790h.e(i9, mode));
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
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.C0790h.a()
                int[] r1 = r6.f8213a
                boolean r1 = r6.f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = n.AbstractC2960a.f28946u
            L11:
                r1 = r0
            L12:
                r0 = -1
                r5 = 1
                goto L50
            L15:
                int[] r1 = r6.f8215c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = n.AbstractC2960a.f28944s
                goto L11
            L20:
                int[] r1 = r6.f8216d
                boolean r1 = r6.f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r8 = 16842801(0x1010031, float:2.3693695E-38)
                goto L12
            L32:
                int r1 = n.AbstractC2964e.f29013u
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
                int r1 = n.AbstractC2964e.f29004l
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
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.C0790h.e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L66
                r9.setAlpha(r0)
            L66:
                return r2
            L67:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0790h.a.a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.M.f
        public android.graphics.PorterDuff.Mode b(int i9) {
            if (i9 == n.AbstractC2964e.f28981H) {
                return android.graphics.PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.M.f
        public android.graphics.drawable.Drawable c(androidx.appcompat.widget.M m9, android.content.Context context, int i9) {
            if (i9 == n.AbstractC2964e.f29002j) {
                return new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{m9.j(context, n.AbstractC2964e.f29001i), m9.j(context, n.AbstractC2964e.f29003k)});
            }
            if (i9 == n.AbstractC2964e.f29017y) {
                return l(m9, context, n.AbstractC2963d.f28967g);
            }
            if (i9 == n.AbstractC2964e.f29016x) {
                return l(m9, context, n.AbstractC2963d.f28968h);
            }
            if (i9 == n.AbstractC2964e.f29018z) {
                return l(m9, context, n.AbstractC2963d.f28969i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.M.f
        public android.content.res.ColorStateList d(android.content.Context context, int i9) {
            if (i9 == n.AbstractC2964e.f29005m) {
                return o.AbstractC3024a.a(context, n.AbstractC2962c.f28957e);
            }
            if (i9 == n.AbstractC2964e.f28982I) {
                return o.AbstractC3024a.a(context, n.AbstractC2962c.f28960h);
            }
            if (i9 == n.AbstractC2964e.f28981H) {
                return k(context);
            }
            if (i9 == n.AbstractC2964e.f28998f) {
                return j(context);
            }
            if (i9 == n.AbstractC2964e.f28994b) {
                return g(context);
            }
            if (i9 == n.AbstractC2964e.f28997e) {
                return i(context);
            }
            if (i9 == n.AbstractC2964e.f28977D || i9 == n.AbstractC2964e.f28978E) {
                return o.AbstractC3024a.a(context, n.AbstractC2962c.f28959g);
            }
            if (f(this.f8214b, i9)) {
                return androidx.appcompat.widget.S.e(context, n.AbstractC2960a.f28946u);
            }
            if (f(this.f8217e, i9)) {
                return o.AbstractC3024a.a(context, n.AbstractC2962c.f28956d);
            }
            if (f(this.f8218f, i9)) {
                return o.AbstractC3024a.a(context, n.AbstractC2962c.f28955c);
            }
            if (i9 == n.AbstractC2964e.f28974A) {
                return o.AbstractC3024a.a(context, n.AbstractC2962c.f28958f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.M.f
        public boolean e(android.content.Context context, int i9, android.graphics.drawable.Drawable drawable) {
            if (i9 == n.AbstractC2964e.f28976C) {
                android.graphics.drawable.LayerDrawable layerDrawable = (android.graphics.drawable.LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(android.R.id.background), androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28946u), androidx.appcompat.widget.C0790h.f8210b);
                m(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28946u), androidx.appcompat.widget.C0790h.f8210b);
                m(layerDrawable.findDrawableByLayerId(android.R.id.progress), androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28944s), androidx.appcompat.widget.C0790h.f8210b);
                return true;
            }
            if (i9 != n.AbstractC2964e.f29017y && i9 != n.AbstractC2964e.f29016x && i9 != n.AbstractC2964e.f29018z) {
                return false;
            }
            android.graphics.drawable.LayerDrawable layerDrawable2 = (android.graphics.drawable.LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(android.R.id.background), androidx.appcompat.widget.S.b(context, n.AbstractC2960a.f28946u), androidx.appcompat.widget.C0790h.f8210b);
            m(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28944s), androidx.appcompat.widget.C0790h.f8210b);
            m(layerDrawable2.findDrawableByLayerId(android.R.id.progress), androidx.appcompat.widget.S.c(context, n.AbstractC2960a.f28944s), androidx.appcompat.widget.C0790h.f8210b);
            return true;
        }
    }

    public static synchronized androidx.appcompat.widget.C0790h b() {
        androidx.appcompat.widget.C0790h c0790h;
        synchronized (androidx.appcompat.widget.C0790h.class) {
            try {
                if (f8211c == null) {
                    h();
                }
                c0790h = f8211c;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c0790h;
    }

    public static synchronized android.graphics.PorterDuffColorFilter e(int i9, android.graphics.PorterDuff.Mode mode) {
        android.graphics.PorterDuffColorFilter l9;
        synchronized (androidx.appcompat.widget.C0790h.class) {
            l9 = androidx.appcompat.widget.M.l(i9, mode);
        }
        return l9;
    }

    public static synchronized void h() {
        synchronized (androidx.appcompat.widget.C0790h.class) {
            if (f8211c == null) {
                androidx.appcompat.widget.C0790h c0790h = new androidx.appcompat.widget.C0790h();
                f8211c = c0790h;
                c0790h.f8212a = androidx.appcompat.widget.M.h();
                f8211c.f8212a.u(new androidx.appcompat.widget.C0790h.a());
            }
        }
    }

    static void i(android.graphics.drawable.Drawable drawable, androidx.appcompat.widget.U u9, int[] iArr) {
        androidx.appcompat.widget.M.w(drawable, u9, iArr);
    }

    public synchronized android.graphics.drawable.Drawable c(android.content.Context context, int i9) {
        return this.f8212a.j(context, i9);
    }

    synchronized android.graphics.drawable.Drawable d(android.content.Context context, int i9, boolean z9) {
        return this.f8212a.k(context, i9, z9);
    }

    synchronized android.content.res.ColorStateList f(android.content.Context context, int i9) {
        return this.f8212a.m(context, i9);
    }

    public synchronized void g(android.content.Context context) {
        this.f8212a.s(context);
    }
}
