package com.google.android.material.carousel;

import com.google.android.material.carousel.f;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    private final f f17211a;

    /* renamed from: b, reason: collision with root package name */
    private final List f17212b;

    /* renamed from: c, reason: collision with root package name */
    private final List f17213c;

    /* renamed from: d, reason: collision with root package name */
    private final float[] f17214d;

    /* renamed from: e, reason: collision with root package name */
    private final float[] f17215e;

    /* renamed from: f, reason: collision with root package name */
    private final float f17216f;

    /* renamed from: g, reason: collision with root package name */
    private final float f17217g;

    private g(f fVar, List list, List list2) {
        this.f17211a = fVar;
        this.f17212b = DesugarCollections.unmodifiableList(list);
        this.f17213c = DesugarCollections.unmodifiableList(list2);
        float f5 = ((f) list.get(list.size() - 1)).c().f17203a - fVar.c().f17203a;
        this.f17216f = f5;
        float f6 = fVar.j().f17203a - ((f) list2.get(list2.size() - 1)).j().f17203a;
        this.f17217g = f6;
        this.f17214d = m(f5, list, true);
        this.f17215e = m(f6, list2, false);
    }

    private f a(List list, float f5, float[] fArr) {
        float[] o5 = o(list, f5, fArr);
        return o5[0] >= 0.5f ? (f) list.get((int) o5[2]) : (f) list.get((int) o5[1]);
    }

    private static int b(f fVar, float f5) {
        for (int i5 = fVar.i(); i5 < fVar.g().size(); i5++) {
            if (f5 == ((f.c) fVar.g().get(i5)).f17205c) {
                return i5;
            }
        }
        return fVar.g().size() - 1;
    }

    private static int c(f fVar) {
        for (int i5 = 0; i5 < fVar.g().size(); i5++) {
            if (!((f.c) fVar.g().get(i5)).f17207e) {
                return i5;
            }
        }
        return -1;
    }

    private static int d(f fVar, float f5) {
        for (int b5 = fVar.b() - 1; b5 >= 0; b5--) {
            if (f5 == ((f.c) fVar.g().get(b5)).f17205c) {
                return b5;
            }
        }
        return 0;
    }

    private static int e(f fVar) {
        for (int size = fVar.g().size() - 1; size >= 0; size--) {
            if (!((f.c) fVar.g().get(size)).f17207e) {
                return size;
            }
        }
        return -1;
    }

    static g f(b bVar, f fVar, float f5, float f6, float f7) {
        return new g(fVar, p(bVar, fVar, f5, f6), n(bVar, fVar, f5, f7));
    }

    private static float[] m(float f5, List list, boolean z5) {
        int size = list.size();
        float[] fArr = new float[size];
        int i5 = 1;
        while (i5 < size) {
            int i6 = i5 - 1;
            f fVar = (f) list.get(i6);
            f fVar2 = (f) list.get(i5);
            fArr[i5] = i5 == size + (-1) ? 1.0f : fArr[i6] + ((z5 ? fVar2.c().f17203a - fVar.c().f17203a : fVar.j().f17203a - fVar2.j().f17203a) / f5);
            i5++;
        }
        return fArr;
    }

    private static List n(b bVar, f fVar, float f5, float f6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(fVar);
        int e5 = e(fVar);
        float a5 = bVar.f() ? bVar.a() : bVar.b();
        if (!r(bVar, fVar) && e5 != -1) {
            int i5 = e5 - fVar.i();
            float f7 = fVar.c().f17204b - (fVar.c().f17206d / 2.0f);
            if (i5 <= 0 && fVar.h().f17208f > 0.0f) {
                arrayList.add(v(fVar, f7 - fVar.h().f17208f, a5));
                return arrayList;
            }
            float f8 = 0.0f;
            int i6 = 0;
            while (i6 < i5) {
                f fVar2 = (f) arrayList.get(arrayList.size() - 1);
                int i7 = e5 - i6;
                float f9 = f8 + ((f.c) fVar.g().get(i7)).f17208f;
                int i8 = i7 + 1;
                f t5 = t(fVar2, e5, i8 < fVar.g().size() ? d(fVar2, ((f.c) fVar.g().get(i8)).f17205c) + 1 : 0, f7 - f9, fVar.b() + i6 + 1, fVar.i() + i6 + 1, a5);
                if (i6 == i5 - 1 && f6 > 0.0f) {
                    t5 = u(t5, f6, a5, false, f5);
                }
                arrayList.add(t5);
                i6++;
                f8 = f9;
            }
        } else if (f6 > 0.0f) {
            arrayList.add(u(fVar, f6, a5, false, f5));
        }
        return arrayList;
    }

    private static float[] o(List list, float f5, float[] fArr) {
        int size = list.size();
        float f6 = fArr[0];
        int i5 = 1;
        while (i5 < size) {
            float f7 = fArr[i5];
            if (f5 <= f7) {
                return new float[]{AbstractC2500a.b(0.0f, 1.0f, f6, f7, f5), i5 - 1, i5};
            }
            i5++;
            f6 = f7;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    private static List p(b bVar, f fVar, float f5, float f6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(fVar);
        int c5 = c(fVar);
        float a5 = bVar.f() ? bVar.a() : bVar.b();
        if (!q(fVar) && c5 != -1) {
            int b5 = fVar.b() - c5;
            float f7 = fVar.c().f17204b - (fVar.c().f17206d / 2.0f);
            if (b5 <= 0 && fVar.a().f17208f > 0.0f) {
                arrayList.add(v(fVar, f7 + fVar.a().f17208f, a5));
                return arrayList;
            }
            float f8 = 0.0f;
            int i5 = 0;
            while (i5 < b5) {
                f fVar2 = (f) arrayList.get(arrayList.size() - 1);
                int i6 = c5 + i5;
                int size = fVar.g().size() - 1;
                float f9 = f8 + ((f.c) fVar.g().get(i6)).f17208f;
                int i7 = i6 - 1;
                if (i7 >= 0) {
                    size = b(fVar2, ((f.c) fVar.g().get(i7)).f17205c) - 1;
                }
                f t5 = t(fVar2, c5, size, f7 + f9, (fVar.b() - i5) - 1, (fVar.i() - i5) - 1, a5);
                if (i5 == b5 - 1 && f6 > 0.0f) {
                    t5 = u(t5, f6, a5, true, f5);
                }
                arrayList.add(t5);
                i5++;
                f8 = f9;
            }
        } else if (f6 > 0.0f) {
            arrayList.add(u(fVar, f6, a5, true, f5));
        }
        return arrayList;
    }

    private static boolean q(f fVar) {
        return fVar.a().f17204b - (fVar.a().f17206d / 2.0f) >= 0.0f && fVar.a() == fVar.d();
    }

    private static boolean r(b bVar, f fVar) {
        int b5 = bVar.b();
        if (bVar.f()) {
            b5 = bVar.a();
        }
        return fVar.h().f17204b + (fVar.h().f17206d / 2.0f) <= ((float) b5) && fVar.h() == fVar.k();
    }

    private static f s(List list, float f5, float[] fArr) {
        float[] o5 = o(list, f5, fArr);
        return f.m((f) list.get((int) o5[1]), (f) list.get((int) o5[2]), o5[0]);
    }

    private static f t(f fVar, int i5, int i6, float f5, int i7, int i8, float f6) {
        ArrayList arrayList = new ArrayList(fVar.g());
        arrayList.add(i6, (f.c) arrayList.remove(i5));
        f.b bVar = new f.b(fVar.f(), f6);
        int i9 = 0;
        while (i9 < arrayList.size()) {
            f.c cVar = (f.c) arrayList.get(i9);
            float f7 = cVar.f17206d;
            bVar.e(f5 + (f7 / 2.0f), cVar.f17205c, f7, i9 >= i7 && i9 <= i8, cVar.f17207e, cVar.f17208f);
            f5 += cVar.f17206d;
            i9++;
        }
        return bVar.i();
    }

    private static f u(f fVar, float f5, float f6, boolean z5, float f7) {
        ArrayList arrayList = new ArrayList(fVar.g());
        f.b bVar = new f.b(fVar.f(), f6);
        float l5 = f5 / fVar.l();
        float f8 = z5 ? f5 : 0.0f;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            f.c cVar = (f.c) arrayList.get(i5);
            if (cVar.f17207e) {
                bVar.e(cVar.f17204b, cVar.f17205c, cVar.f17206d, false, true, cVar.f17208f);
            } else {
                boolean z6 = i5 >= fVar.b() && i5 <= fVar.i();
                float f9 = cVar.f17206d - l5;
                float b5 = d.b(f9, fVar.f(), f7);
                float f10 = (f9 / 2.0f) + f8;
                float f11 = f10 - cVar.f17204b;
                bVar.f(f10, b5, f9, z6, false, cVar.f17208f, z5 ? f11 : 0.0f, z5 ? 0.0f : f11);
                f8 += f9;
            }
            i5++;
        }
        return bVar.i();
    }

    private static f v(f fVar, float f5, float f6) {
        return t(fVar, 0, 0, f5, fVar.b(), fVar.i(), f6);
    }

    f g() {
        return this.f17211a;
    }

    f h() {
        return (f) this.f17213c.get(r0.size() - 1);
    }

    Map i(int i5, int i6, int i7, boolean z5) {
        float f5 = this.f17211a.f();
        HashMap hashMap = new HashMap();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i8 >= i5) {
                break;
            }
            int i10 = z5 ? (i5 - i8) - 1 : i8;
            if (i10 * f5 * (z5 ? -1 : 1) > i7 - this.f17217g || i8 >= i5 - this.f17213c.size()) {
                Integer valueOf = Integer.valueOf(i10);
                List list = this.f17213c;
                hashMap.put(valueOf, (f) list.get(P.a.b(i9, 0, list.size() - 1)));
                i9++;
            }
            i8++;
        }
        int i11 = 0;
        for (int i12 = i5 - 1; i12 >= 0; i12--) {
            int i13 = z5 ? (i5 - i12) - 1 : i12;
            if (i13 * f5 * (z5 ? -1 : 1) < i6 + this.f17216f || i12 < this.f17212b.size()) {
                Integer valueOf2 = Integer.valueOf(i13);
                List list2 = this.f17212b;
                hashMap.put(valueOf2, (f) list2.get(P.a.b(i11, 0, list2.size() - 1)));
                i11++;
            }
        }
        return hashMap;
    }

    public f j(float f5, float f6, float f7) {
        return k(f5, f6, f7, false);
    }

    f k(float f5, float f6, float f7, boolean z5) {
        float b5;
        List list;
        float[] fArr;
        float f8 = this.f17216f + f6;
        float f9 = f7 - this.f17217g;
        float f10 = l().a().f17209g;
        float f11 = h().h().f17210h;
        if (this.f17216f == f10) {
            f8 += f10;
        }
        if (this.f17217g == f11) {
            f9 -= f11;
        }
        if (f5 < f8) {
            b5 = AbstractC2500a.b(1.0f, 0.0f, f6, f8, f5);
            list = this.f17212b;
            fArr = this.f17214d;
        } else {
            if (f5 <= f9) {
                return this.f17211a;
            }
            b5 = AbstractC2500a.b(0.0f, 1.0f, f9, f7, f5);
            list = this.f17213c;
            fArr = this.f17215e;
        }
        return z5 ? a(list, b5, fArr) : s(list, b5, fArr);
    }

    f l() {
        return (f) this.f17212b.get(r0.size() - 1);
    }
}
