package com.google.android.material.carousel;

/* loaded from: /home/user/ff_apk/classes.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.material.carousel.f f20294a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f20295b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f20296c;

    /* renamed from: d, reason: collision with root package name */
    private final float[] f20297d;

    /* renamed from: e, reason: collision with root package name */
    private final float[] f20298e;

    /* renamed from: f, reason: collision with root package name */
    private final float f20299f;

    /* renamed from: g, reason: collision with root package name */
    private final float f20300g;

    private g(com.google.android.material.carousel.f fVar, java.util.List list, java.util.List list2) {
        this.f20294a = fVar;
        this.f20295b = j$.util.DesugarCollections.unmodifiableList(list);
        this.f20296c = j$.util.DesugarCollections.unmodifiableList(list2);
        float f9 = ((com.google.android.material.carousel.f) list.get(list.size() - 1)).c().f20286a - fVar.c().f20286a;
        this.f20299f = f9;
        float f10 = fVar.j().f20286a - ((com.google.android.material.carousel.f) list2.get(list2.size() - 1)).j().f20286a;
        this.f20300g = f10;
        this.f20297d = m(f9, list, true);
        this.f20298e = m(f10, list2, false);
    }

    private com.google.android.material.carousel.f a(java.util.List list, float f9, float[] fArr) {
        float[] o9 = o(list, f9, fArr);
        return o9[0] >= 0.5f ? (com.google.android.material.carousel.f) list.get((int) o9[2]) : (com.google.android.material.carousel.f) list.get((int) o9[1]);
    }

    private static int b(com.google.android.material.carousel.f fVar, float f9) {
        for (int i9 = fVar.i(); i9 < fVar.g().size(); i9++) {
            if (f9 == ((com.google.android.material.carousel.f.c) fVar.g().get(i9)).f20288c) {
                return i9;
            }
        }
        return fVar.g().size() - 1;
    }

    private static int c(com.google.android.material.carousel.f fVar) {
        for (int i9 = 0; i9 < fVar.g().size(); i9++) {
            if (!((com.google.android.material.carousel.f.c) fVar.g().get(i9)).f20290e) {
                return i9;
            }
        }
        return -1;
    }

    private static int d(com.google.android.material.carousel.f fVar, float f9) {
        for (int b9 = fVar.b() - 1; b9 >= 0; b9--) {
            if (f9 == ((com.google.android.material.carousel.f.c) fVar.g().get(b9)).f20288c) {
                return b9;
            }
        }
        return 0;
    }

    private static int e(com.google.android.material.carousel.f fVar) {
        for (int size = fVar.g().size() - 1; size >= 0; size--) {
            if (!((com.google.android.material.carousel.f.c) fVar.g().get(size)).f20290e) {
                return size;
            }
        }
        return -1;
    }

    static com.google.android.material.carousel.g f(com.google.android.material.carousel.b bVar, com.google.android.material.carousel.f fVar, float f9, float f10, float f11) {
        return new com.google.android.material.carousel.g(fVar, p(bVar, fVar, f9, f10), n(bVar, fVar, f9, f11));
    }

    private static float[] m(float f9, java.util.List list, boolean z9) {
        int size = list.size();
        float[] fArr = new float[size];
        int i9 = 1;
        while (i9 < size) {
            int i10 = i9 - 1;
            com.google.android.material.carousel.f fVar = (com.google.android.material.carousel.f) list.get(i10);
            com.google.android.material.carousel.f fVar2 = (com.google.android.material.carousel.f) list.get(i9);
            fArr[i9] = i9 == size + (-1) ? 1.0f : fArr[i10] + ((z9 ? fVar2.c().f20286a - fVar.c().f20286a : fVar.j().f20286a - fVar2.j().f20286a) / f9);
            i9++;
        }
        return fArr;
    }

    private static java.util.List n(com.google.android.material.carousel.b bVar, com.google.android.material.carousel.f fVar, float f9, float f10) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(fVar);
        int e9 = e(fVar);
        float a9 = bVar.f() ? bVar.a() : bVar.b();
        if (!r(bVar, fVar) && e9 != -1) {
            int i9 = e9 - fVar.i();
            float f11 = fVar.c().f20287b - (fVar.c().f20289d / 2.0f);
            if (i9 <= 0 && fVar.h().f20291f > 0.0f) {
                arrayList.add(v(fVar, f11 - fVar.h().f20291f, a9));
                return arrayList;
            }
            float f12 = 0.0f;
            int i10 = 0;
            while (i10 < i9) {
                com.google.android.material.carousel.f fVar2 = (com.google.android.material.carousel.f) arrayList.get(arrayList.size() - 1);
                int i11 = e9 - i10;
                float f13 = f12 + ((com.google.android.material.carousel.f.c) fVar.g().get(i11)).f20291f;
                int i12 = i11 + 1;
                com.google.android.material.carousel.f t9 = t(fVar2, e9, i12 < fVar.g().size() ? d(fVar2, ((com.google.android.material.carousel.f.c) fVar.g().get(i12)).f20288c) + 1 : 0, f11 - f13, fVar.b() + i10 + 1, fVar.i() + i10 + 1, a9);
                if (i10 == i9 - 1 && f10 > 0.0f) {
                    t9 = u(t9, f10, a9, false, f9);
                }
                arrayList.add(t9);
                i10++;
                f12 = f13;
            }
        } else if (f10 > 0.0f) {
            arrayList.add(u(fVar, f10, a9, false, f9));
        }
        return arrayList;
    }

    private static float[] o(java.util.List list, float f9, float[] fArr) {
        int size = list.size();
        float f10 = fArr[0];
        int i9 = 1;
        while (i9 < size) {
            float f11 = fArr[i9];
            if (f9 <= f11) {
                return new float[]{x4.AbstractC3444a.b(0.0f, 1.0f, f10, f11, f9), i9 - 1, i9};
            }
            i9++;
            f10 = f11;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    private static java.util.List p(com.google.android.material.carousel.b bVar, com.google.android.material.carousel.f fVar, float f9, float f10) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(fVar);
        int c9 = c(fVar);
        float a9 = bVar.f() ? bVar.a() : bVar.b();
        if (!q(fVar) && c9 != -1) {
            int b9 = fVar.b() - c9;
            float f11 = fVar.c().f20287b - (fVar.c().f20289d / 2.0f);
            if (b9 <= 0 && fVar.a().f20291f > 0.0f) {
                arrayList.add(v(fVar, f11 + fVar.a().f20291f, a9));
                return arrayList;
            }
            float f12 = 0.0f;
            int i9 = 0;
            while (i9 < b9) {
                com.google.android.material.carousel.f fVar2 = (com.google.android.material.carousel.f) arrayList.get(arrayList.size() - 1);
                int i10 = c9 + i9;
                int size = fVar.g().size() - 1;
                float f13 = f12 + ((com.google.android.material.carousel.f.c) fVar.g().get(i10)).f20291f;
                int i11 = i10 - 1;
                if (i11 >= 0) {
                    size = b(fVar2, ((com.google.android.material.carousel.f.c) fVar.g().get(i11)).f20288c) - 1;
                }
                com.google.android.material.carousel.f t9 = t(fVar2, c9, size, f11 + f13, (fVar.b() - i9) - 1, (fVar.i() - i9) - 1, a9);
                if (i9 == b9 - 1 && f10 > 0.0f) {
                    t9 = u(t9, f10, a9, true, f9);
                }
                arrayList.add(t9);
                i9++;
                f12 = f13;
            }
        } else if (f10 > 0.0f) {
            arrayList.add(u(fVar, f10, a9, true, f9));
        }
        return arrayList;
    }

    private static boolean q(com.google.android.material.carousel.f fVar) {
        return fVar.a().f20287b - (fVar.a().f20289d / 2.0f) >= 0.0f && fVar.a() == fVar.d();
    }

    private static boolean r(com.google.android.material.carousel.b bVar, com.google.android.material.carousel.f fVar) {
        int b9 = bVar.b();
        if (bVar.f()) {
            b9 = bVar.a();
        }
        return fVar.h().f20287b + (fVar.h().f20289d / 2.0f) <= ((float) b9) && fVar.h() == fVar.k();
    }

    private static com.google.android.material.carousel.f s(java.util.List list, float f9, float[] fArr) {
        float[] o9 = o(list, f9, fArr);
        return com.google.android.material.carousel.f.m((com.google.android.material.carousel.f) list.get((int) o9[1]), (com.google.android.material.carousel.f) list.get((int) o9[2]), o9[0]);
    }

    private static com.google.android.material.carousel.f t(com.google.android.material.carousel.f fVar, int i9, int i10, float f9, int i11, int i12, float f10) {
        java.util.ArrayList arrayList = new java.util.ArrayList(fVar.g());
        arrayList.add(i10, (com.google.android.material.carousel.f.c) arrayList.remove(i9));
        com.google.android.material.carousel.f.b bVar = new com.google.android.material.carousel.f.b(fVar.f(), f10);
        int i13 = 0;
        while (i13 < arrayList.size()) {
            com.google.android.material.carousel.f.c cVar = (com.google.android.material.carousel.f.c) arrayList.get(i13);
            float f11 = cVar.f20289d;
            bVar.e(f9 + (f11 / 2.0f), cVar.f20288c, f11, i13 >= i11 && i13 <= i12, cVar.f20290e, cVar.f20291f);
            f9 += cVar.f20289d;
            i13++;
        }
        return bVar.i();
    }

    private static com.google.android.material.carousel.f u(com.google.android.material.carousel.f fVar, float f9, float f10, boolean z9, float f11) {
        java.util.ArrayList arrayList = new java.util.ArrayList(fVar.g());
        com.google.android.material.carousel.f.b bVar = new com.google.android.material.carousel.f.b(fVar.f(), f10);
        float l9 = f9 / fVar.l();
        float f12 = z9 ? f9 : 0.0f;
        int i9 = 0;
        while (i9 < arrayList.size()) {
            com.google.android.material.carousel.f.c cVar = (com.google.android.material.carousel.f.c) arrayList.get(i9);
            if (cVar.f20290e) {
                bVar.e(cVar.f20287b, cVar.f20288c, cVar.f20289d, false, true, cVar.f20291f);
            } else {
                boolean z10 = i9 >= fVar.b() && i9 <= fVar.i();
                float f13 = cVar.f20289d - l9;
                float b9 = com.google.android.material.carousel.d.b(f13, fVar.f(), f11);
                float f14 = (f13 / 2.0f) + f12;
                float f15 = f14 - cVar.f20287b;
                bVar.f(f14, b9, f13, z10, false, cVar.f20291f, z9 ? f15 : 0.0f, z9 ? 0.0f : f15);
                f12 += f13;
            }
            i9++;
        }
        return bVar.i();
    }

    private static com.google.android.material.carousel.f v(com.google.android.material.carousel.f fVar, float f9, float f10) {
        return t(fVar, 0, 0, f9, fVar.b(), fVar.i(), f10);
    }

    com.google.android.material.carousel.f g() {
        return this.f20294a;
    }

    com.google.android.material.carousel.f h() {
        return (com.google.android.material.carousel.f) this.f20296c.get(r0.size() - 1);
    }

    java.util.Map i(int i9, int i10, int i11, boolean z9) {
        float f9 = this.f20294a.f();
        java.util.HashMap hashMap = new java.util.HashMap();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i12 >= i9) {
                break;
            }
            int i14 = z9 ? (i9 - i12) - 1 : i12;
            if (i14 * f9 * (z9 ? -1 : 1) > i11 - this.f20300g || i12 >= i9 - this.f20296c.size()) {
                java.lang.Integer valueOf = java.lang.Integer.valueOf(i14);
                java.util.List list = this.f20296c;
                hashMap.put(valueOf, (com.google.android.material.carousel.f) list.get(P.a.b(i13, 0, list.size() - 1)));
                i13++;
            }
            i12++;
        }
        int i15 = 0;
        for (int i16 = i9 - 1; i16 >= 0; i16--) {
            int i17 = z9 ? (i9 - i16) - 1 : i16;
            if (i17 * f9 * (z9 ? -1 : 1) < i10 + this.f20299f || i16 < this.f20295b.size()) {
                java.lang.Integer valueOf2 = java.lang.Integer.valueOf(i17);
                java.util.List list2 = this.f20295b;
                hashMap.put(valueOf2, (com.google.android.material.carousel.f) list2.get(P.a.b(i15, 0, list2.size() - 1)));
                i15++;
            }
        }
        return hashMap;
    }

    public com.google.android.material.carousel.f j(float f9, float f10, float f11) {
        return k(f9, f10, f11, false);
    }

    com.google.android.material.carousel.f k(float f9, float f10, float f11, boolean z9) {
        float b9;
        java.util.List list;
        float[] fArr;
        float f12 = this.f20299f + f10;
        float f13 = f11 - this.f20300g;
        float f14 = l().a().f20292g;
        float f15 = h().h().f20293h;
        if (this.f20299f == f14) {
            f12 += f14;
        }
        if (this.f20300g == f15) {
            f13 -= f15;
        }
        if (f9 < f12) {
            b9 = x4.AbstractC3444a.b(1.0f, 0.0f, f10, f12, f9);
            list = this.f20295b;
            fArr = this.f20297d;
        } else {
            if (f9 <= f13) {
                return this.f20294a;
            }
            b9 = x4.AbstractC3444a.b(0.0f, 1.0f, f13, f11, f9);
            list = this.f20296c;
            fArr = this.f20298e;
        }
        return z9 ? a(list, b9, fArr) : s(list, b9, fArr);
    }

    com.google.android.material.carousel.f l() {
        return (com.google.android.material.carousel.f) this.f20295b.get(r0.size() - 1);
    }
}
