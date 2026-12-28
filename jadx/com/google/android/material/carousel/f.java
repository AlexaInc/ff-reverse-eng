package com.google.android.material.carousel;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class f {

    /* renamed from: a, reason: collision with root package name */
    private final float f17190a;

    /* renamed from: b, reason: collision with root package name */
    private final List f17191b;

    /* renamed from: c, reason: collision with root package name */
    private final int f17192c;

    /* renamed from: d, reason: collision with root package name */
    private final int f17193d;

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final float f17194a;

        /* renamed from: b, reason: collision with root package name */
        private final float f17195b;

        /* renamed from: d, reason: collision with root package name */
        private c f17197d;

        /* renamed from: e, reason: collision with root package name */
        private c f17198e;

        /* renamed from: c, reason: collision with root package name */
        private final List f17196c = new ArrayList();

        /* renamed from: f, reason: collision with root package name */
        private int f17199f = -1;

        /* renamed from: g, reason: collision with root package name */
        private int f17200g = -1;

        /* renamed from: h, reason: collision with root package name */
        private float f17201h = 0.0f;

        /* renamed from: i, reason: collision with root package name */
        private int f17202i = -1;

        b(float f5, float f6) {
            this.f17194a = f5;
            this.f17195b = f6;
        }

        private static float j(float f5, float f6, int i5, int i6) {
            return (f5 - (i5 * f6)) + (i6 * f6);
        }

        b a(float f5, float f6, float f7) {
            return d(f5, f6, f7, false, true);
        }

        b b(float f5, float f6, float f7) {
            return c(f5, f6, f7, false);
        }

        b c(float f5, float f6, float f7, boolean z5) {
            return d(f5, f6, f7, z5, false);
        }

        b d(float f5, float f6, float f7, boolean z5, boolean z6) {
            b bVar;
            float f8;
            float f9;
            float f10;
            boolean z7;
            boolean z8;
            float f11;
            float abs;
            float f12 = f7 / 2.0f;
            float f13 = f5 - f12;
            float f14 = f12 + f5;
            float f15 = this.f17195b;
            if (f14 > f15) {
                abs = Math.abs(f14 - Math.max(f14 - f7, f15));
            } else {
                if (f13 >= 0.0f) {
                    bVar = this;
                    f8 = f5;
                    f9 = f6;
                    f10 = f7;
                    z7 = z5;
                    z8 = z6;
                    f11 = 0.0f;
                    return bVar.e(f8, f9, f10, z7, z8, f11);
                }
                abs = Math.abs(f13 - Math.min(f13 + f7, 0.0f));
            }
            bVar = this;
            f8 = f5;
            f9 = f6;
            f10 = f7;
            z7 = z5;
            z8 = z6;
            f11 = abs;
            return bVar.e(f8, f9, f10, z7, z8, f11);
        }

        b e(float f5, float f6, float f7, boolean z5, boolean z6, float f8) {
            return f(f5, f6, f7, z5, z6, f8, 0.0f, 0.0f);
        }

        b f(float f5, float f6, float f7, boolean z5, boolean z6, float f8, float f9, float f10) {
            if (f7 <= 0.0f) {
                return this;
            }
            if (z6) {
                if (z5) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i5 = this.f17202i;
                if (i5 != -1 && i5 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f17202i = this.f17196c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f5, f6, f7, z6, f8, f9, f10);
            if (z5) {
                if (this.f17197d == null) {
                    this.f17197d = cVar;
                    this.f17199f = this.f17196c.size();
                }
                if (this.f17200g != -1 && this.f17196c.size() - this.f17200g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f7 != this.f17197d.f17206d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f17198e = cVar;
                this.f17200g = this.f17196c.size();
            } else {
                if (this.f17197d == null && cVar.f17206d < this.f17201h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f17198e != null && cVar.f17206d > this.f17201h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f17201h = cVar.f17206d;
            this.f17196c.add(cVar);
            return this;
        }

        b g(float f5, float f6, float f7, int i5) {
            return h(f5, f6, f7, i5, false);
        }

        b h(float f5, float f6, float f7, int i5, boolean z5) {
            if (i5 > 0 && f7 > 0.0f) {
                for (int i6 = 0; i6 < i5; i6++) {
                    c((i6 * f7) + f5, f6, f7, z5);
                }
            }
            return this;
        }

        f i() {
            if (this.f17197d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < this.f17196c.size(); i5++) {
                c cVar = (c) this.f17196c.get(i5);
                arrayList.add(new c(j(this.f17197d.f17204b, this.f17194a, this.f17199f, i5), cVar.f17204b, cVar.f17205c, cVar.f17206d, cVar.f17207e, cVar.f17208f, cVar.f17209g, cVar.f17210h));
            }
            return new f(this.f17194a, arrayList, this.f17199f, this.f17200g);
        }
    }

    static final class c {

        /* renamed from: a, reason: collision with root package name */
        final float f17203a;

        /* renamed from: b, reason: collision with root package name */
        final float f17204b;

        /* renamed from: c, reason: collision with root package name */
        final float f17205c;

        /* renamed from: d, reason: collision with root package name */
        final float f17206d;

        /* renamed from: e, reason: collision with root package name */
        final boolean f17207e;

        /* renamed from: f, reason: collision with root package name */
        final float f17208f;

        /* renamed from: g, reason: collision with root package name */
        final float f17209g;

        /* renamed from: h, reason: collision with root package name */
        final float f17210h;

        c(float f5, float f6, float f7, float f8) {
            this(f5, f6, f7, f8, false, 0.0f, 0.0f, 0.0f);
        }

        static c a(c cVar, c cVar2, float f5) {
            return new c(AbstractC2500a.a(cVar.f17203a, cVar2.f17203a, f5), AbstractC2500a.a(cVar.f17204b, cVar2.f17204b, f5), AbstractC2500a.a(cVar.f17205c, cVar2.f17205c, f5), AbstractC2500a.a(cVar.f17206d, cVar2.f17206d, f5));
        }

        c(float f5, float f6, float f7, float f8, boolean z5, float f9, float f10, float f11) {
            this.f17203a = f5;
            this.f17204b = f6;
            this.f17205c = f7;
            this.f17206d = f8;
            this.f17207e = z5;
            this.f17208f = f9;
            this.f17209g = f10;
            this.f17210h = f11;
        }
    }

    static f m(f fVar, f fVar2, float f5) {
        if (fVar.f() != fVar2.f()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List g5 = fVar.g();
        List g6 = fVar2.g();
        if (g5.size() != g6.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < fVar.g().size(); i5++) {
            arrayList.add(c.a((c) g5.get(i5), (c) g6.get(i5), f5));
        }
        return new f(fVar.f(), arrayList, AbstractC2500a.c(fVar.b(), fVar2.b(), f5), AbstractC2500a.c(fVar.i(), fVar2.i(), f5));
    }

    static f n(f fVar, float f5) {
        b bVar = new b(fVar.f(), f5);
        float f6 = (f5 - fVar.j().f17204b) - (fVar.j().f17206d / 2.0f);
        int size = fVar.g().size() - 1;
        while (size >= 0) {
            c cVar = (c) fVar.g().get(size);
            bVar.d((cVar.f17206d / 2.0f) + f6, cVar.f17205c, cVar.f17206d, size >= fVar.b() && size <= fVar.i(), cVar.f17207e);
            f6 += cVar.f17206d;
            size--;
        }
        return bVar.i();
    }

    c a() {
        return (c) this.f17191b.get(this.f17192c);
    }

    int b() {
        return this.f17192c;
    }

    c c() {
        return (c) this.f17191b.get(0);
    }

    c d() {
        for (int i5 = 0; i5 < this.f17191b.size(); i5++) {
            c cVar = (c) this.f17191b.get(i5);
            if (!cVar.f17207e) {
                return cVar;
            }
        }
        return null;
    }

    List e() {
        return this.f17191b.subList(this.f17192c, this.f17193d + 1);
    }

    float f() {
        return this.f17190a;
    }

    List g() {
        return this.f17191b;
    }

    c h() {
        return (c) this.f17191b.get(this.f17193d);
    }

    int i() {
        return this.f17193d;
    }

    c j() {
        return (c) this.f17191b.get(r0.size() - 1);
    }

    c k() {
        for (int size = this.f17191b.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f17191b.get(size);
            if (!cVar.f17207e) {
                return cVar;
            }
        }
        return null;
    }

    int l() {
        Iterator it = this.f17191b.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            if (((c) it.next()).f17207e) {
                i5++;
            }
        }
        return this.f17191b.size() - i5;
    }

    private f(float f5, List list, int i5, int i6) {
        this.f17190a = f5;
        this.f17191b = DesugarCollections.unmodifiableList(list);
        this.f17192c = i5;
        this.f17193d = i6;
    }
}
