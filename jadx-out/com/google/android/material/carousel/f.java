package com.google.android.material.carousel;

/* loaded from: /home/user/ff_apk/classes.dex */
final class f {

    /* renamed from: a, reason: collision with root package name */
    private final float f20273a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f20274b;

    /* renamed from: c, reason: collision with root package name */
    private final int f20275c;

    /* renamed from: d, reason: collision with root package name */
    private final int f20276d;

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final float f20277a;

        /* renamed from: b, reason: collision with root package name */
        private final float f20278b;

        /* renamed from: d, reason: collision with root package name */
        private com.google.android.material.carousel.f.c f20280d;

        /* renamed from: e, reason: collision with root package name */
        private com.google.android.material.carousel.f.c f20281e;

        /* renamed from: c, reason: collision with root package name */
        private final java.util.List f20279c = new java.util.ArrayList();

        /* renamed from: f, reason: collision with root package name */
        private int f20282f = -1;

        /* renamed from: g, reason: collision with root package name */
        private int f20283g = -1;

        /* renamed from: h, reason: collision with root package name */
        private float f20284h = 0.0f;

        /* renamed from: i, reason: collision with root package name */
        private int f20285i = -1;

        b(float f9, float f10) {
            this.f20277a = f9;
            this.f20278b = f10;
        }

        private static float j(float f9, float f10, int i9, int i10) {
            return (f9 - (i9 * f10)) + (i10 * f10);
        }

        com.google.android.material.carousel.f.b a(float f9, float f10, float f11) {
            return d(f9, f10, f11, false, true);
        }

        com.google.android.material.carousel.f.b b(float f9, float f10, float f11) {
            return c(f9, f10, f11, false);
        }

        com.google.android.material.carousel.f.b c(float f9, float f10, float f11, boolean z9) {
            return d(f9, f10, f11, z9, false);
        }

        com.google.android.material.carousel.f.b d(float f9, float f10, float f11, boolean z9, boolean z10) {
            com.google.android.material.carousel.f.b bVar;
            float f12;
            float f13;
            float f14;
            boolean z11;
            boolean z12;
            float f15;
            float abs;
            float f16 = f11 / 2.0f;
            float f17 = f9 - f16;
            float f18 = f16 + f9;
            float f19 = this.f20278b;
            if (f18 > f19) {
                abs = java.lang.Math.abs(f18 - java.lang.Math.max(f18 - f11, f19));
            } else {
                if (f17 >= 0.0f) {
                    bVar = this;
                    f12 = f9;
                    f13 = f10;
                    f14 = f11;
                    z11 = z9;
                    z12 = z10;
                    f15 = 0.0f;
                    return bVar.e(f12, f13, f14, z11, z12, f15);
                }
                abs = java.lang.Math.abs(f17 - java.lang.Math.min(f17 + f11, 0.0f));
            }
            bVar = this;
            f12 = f9;
            f13 = f10;
            f14 = f11;
            z11 = z9;
            z12 = z10;
            f15 = abs;
            return bVar.e(f12, f13, f14, z11, z12, f15);
        }

        com.google.android.material.carousel.f.b e(float f9, float f10, float f11, boolean z9, boolean z10, float f12) {
            return f(f9, f10, f11, z9, z10, f12, 0.0f, 0.0f);
        }

        com.google.android.material.carousel.f.b f(float f9, float f10, float f11, boolean z9, boolean z10, float f12, float f13, float f14) {
            if (f11 <= 0.0f) {
                return this;
            }
            if (z10) {
                if (z9) {
                    throw new java.lang.IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i9 = this.f20285i;
                if (i9 != -1 && i9 != 0) {
                    throw new java.lang.IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f20285i = this.f20279c.size();
            }
            com.google.android.material.carousel.f.c cVar = new com.google.android.material.carousel.f.c(Float.MIN_VALUE, f9, f10, f11, z10, f12, f13, f14);
            if (z9) {
                if (this.f20280d == null) {
                    this.f20280d = cVar;
                    this.f20282f = this.f20279c.size();
                }
                if (this.f20283g != -1 && this.f20279c.size() - this.f20283g > 1) {
                    throw new java.lang.IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f11 != this.f20280d.f20289d) {
                    throw new java.lang.IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f20281e = cVar;
                this.f20283g = this.f20279c.size();
            } else {
                if (this.f20280d == null && cVar.f20289d < this.f20284h) {
                    throw new java.lang.IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f20281e != null && cVar.f20289d > this.f20284h) {
                    throw new java.lang.IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f20284h = cVar.f20289d;
            this.f20279c.add(cVar);
            return this;
        }

        com.google.android.material.carousel.f.b g(float f9, float f10, float f11, int i9) {
            return h(f9, f10, f11, i9, false);
        }

        com.google.android.material.carousel.f.b h(float f9, float f10, float f11, int i9, boolean z9) {
            if (i9 > 0 && f11 > 0.0f) {
                for (int i10 = 0; i10 < i9; i10++) {
                    c((i10 * f11) + f9, f10, f11, z9);
                }
            }
            return this;
        }

        com.google.android.material.carousel.f i() {
            if (this.f20280d == null) {
                throw new java.lang.IllegalStateException("There must be a keyline marked as focal.");
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (int i9 = 0; i9 < this.f20279c.size(); i9++) {
                com.google.android.material.carousel.f.c cVar = (com.google.android.material.carousel.f.c) this.f20279c.get(i9);
                arrayList.add(new com.google.android.material.carousel.f.c(j(this.f20280d.f20287b, this.f20277a, this.f20282f, i9), cVar.f20287b, cVar.f20288c, cVar.f20289d, cVar.f20290e, cVar.f20291f, cVar.f20292g, cVar.f20293h));
            }
            return new com.google.android.material.carousel.f(this.f20277a, arrayList, this.f20282f, this.f20283g);
        }
    }

    static final class c {

        /* renamed from: a, reason: collision with root package name */
        final float f20286a;

        /* renamed from: b, reason: collision with root package name */
        final float f20287b;

        /* renamed from: c, reason: collision with root package name */
        final float f20288c;

        /* renamed from: d, reason: collision with root package name */
        final float f20289d;

        /* renamed from: e, reason: collision with root package name */
        final boolean f20290e;

        /* renamed from: f, reason: collision with root package name */
        final float f20291f;

        /* renamed from: g, reason: collision with root package name */
        final float f20292g;

        /* renamed from: h, reason: collision with root package name */
        final float f20293h;

        c(float f9, float f10, float f11, float f12) {
            this(f9, f10, f11, f12, false, 0.0f, 0.0f, 0.0f);
        }

        static com.google.android.material.carousel.f.c a(com.google.android.material.carousel.f.c cVar, com.google.android.material.carousel.f.c cVar2, float f9) {
            return new com.google.android.material.carousel.f.c(x4.AbstractC3444a.a(cVar.f20286a, cVar2.f20286a, f9), x4.AbstractC3444a.a(cVar.f20287b, cVar2.f20287b, f9), x4.AbstractC3444a.a(cVar.f20288c, cVar2.f20288c, f9), x4.AbstractC3444a.a(cVar.f20289d, cVar2.f20289d, f9));
        }

        c(float f9, float f10, float f11, float f12, boolean z9, float f13, float f14, float f15) {
            this.f20286a = f9;
            this.f20287b = f10;
            this.f20288c = f11;
            this.f20289d = f12;
            this.f20290e = z9;
            this.f20291f = f13;
            this.f20292g = f14;
            this.f20293h = f15;
        }
    }

    static com.google.android.material.carousel.f m(com.google.android.material.carousel.f fVar, com.google.android.material.carousel.f fVar2, float f9) {
        if (fVar.f() != fVar2.f()) {
            throw new java.lang.IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        java.util.List g9 = fVar.g();
        java.util.List g10 = fVar2.g();
        if (g9.size() != g10.size()) {
            throw new java.lang.IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (int i9 = 0; i9 < fVar.g().size(); i9++) {
            arrayList.add(com.google.android.material.carousel.f.c.a((com.google.android.material.carousel.f.c) g9.get(i9), (com.google.android.material.carousel.f.c) g10.get(i9), f9));
        }
        return new com.google.android.material.carousel.f(fVar.f(), arrayList, x4.AbstractC3444a.c(fVar.b(), fVar2.b(), f9), x4.AbstractC3444a.c(fVar.i(), fVar2.i(), f9));
    }

    static com.google.android.material.carousel.f n(com.google.android.material.carousel.f fVar, float f9) {
        com.google.android.material.carousel.f.b bVar = new com.google.android.material.carousel.f.b(fVar.f(), f9);
        float f10 = (f9 - fVar.j().f20287b) - (fVar.j().f20289d / 2.0f);
        int size = fVar.g().size() - 1;
        while (size >= 0) {
            com.google.android.material.carousel.f.c cVar = (com.google.android.material.carousel.f.c) fVar.g().get(size);
            bVar.d((cVar.f20289d / 2.0f) + f10, cVar.f20288c, cVar.f20289d, size >= fVar.b() && size <= fVar.i(), cVar.f20290e);
            f10 += cVar.f20289d;
            size--;
        }
        return bVar.i();
    }

    com.google.android.material.carousel.f.c a() {
        return (com.google.android.material.carousel.f.c) this.f20274b.get(this.f20275c);
    }

    int b() {
        return this.f20275c;
    }

    com.google.android.material.carousel.f.c c() {
        return (com.google.android.material.carousel.f.c) this.f20274b.get(0);
    }

    com.google.android.material.carousel.f.c d() {
        for (int i9 = 0; i9 < this.f20274b.size(); i9++) {
            com.google.android.material.carousel.f.c cVar = (com.google.android.material.carousel.f.c) this.f20274b.get(i9);
            if (!cVar.f20290e) {
                return cVar;
            }
        }
        return null;
    }

    java.util.List e() {
        return this.f20274b.subList(this.f20275c, this.f20276d + 1);
    }

    float f() {
        return this.f20273a;
    }

    java.util.List g() {
        return this.f20274b;
    }

    com.google.android.material.carousel.f.c h() {
        return (com.google.android.material.carousel.f.c) this.f20274b.get(this.f20276d);
    }

    int i() {
        return this.f20276d;
    }

    com.google.android.material.carousel.f.c j() {
        return (com.google.android.material.carousel.f.c) this.f20274b.get(r0.size() - 1);
    }

    com.google.android.material.carousel.f.c k() {
        for (int size = this.f20274b.size() - 1; size >= 0; size--) {
            com.google.android.material.carousel.f.c cVar = (com.google.android.material.carousel.f.c) this.f20274b.get(size);
            if (!cVar.f20290e) {
                return cVar;
            }
        }
        return null;
    }

    int l() {
        java.util.Iterator it = this.f20274b.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            if (((com.google.android.material.carousel.f.c) it.next()).f20290e) {
                i9++;
            }
        }
        return this.f20274b.size() - i9;
    }

    private f(float f9, java.util.List list, int i9, int i10) {
        this.f20273a = f9;
        this.f20274b = j$.util.DesugarCollections.unmodifiableList(list);
        this.f20275c = i9;
        this.f20276d = i10;
    }
}
