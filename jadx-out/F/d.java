package F;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: q, reason: collision with root package name */
    private static int f646q = 1000;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f647r = true;

    /* renamed from: s, reason: collision with root package name */
    public static long f648s;

    /* renamed from: t, reason: collision with root package name */
    public static long f649t;

    /* renamed from: c, reason: collision with root package name */
    private F.d.a f652c;

    /* renamed from: f, reason: collision with root package name */
    F.b[] f655f;

    /* renamed from: m, reason: collision with root package name */
    final F.c f662m;

    /* renamed from: p, reason: collision with root package name */
    private F.d.a f665p;

    /* renamed from: a, reason: collision with root package name */
    int f650a = 0;

    /* renamed from: b, reason: collision with root package name */
    private java.util.HashMap f651b = null;

    /* renamed from: d, reason: collision with root package name */
    private int f653d = 32;

    /* renamed from: e, reason: collision with root package name */
    private int f654e = 32;

    /* renamed from: g, reason: collision with root package name */
    public boolean f656g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f657h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean[] f658i = new boolean[32];

    /* renamed from: j, reason: collision with root package name */
    int f659j = 1;

    /* renamed from: k, reason: collision with root package name */
    int f660k = 0;

    /* renamed from: l, reason: collision with root package name */
    private int f661l = 32;

    /* renamed from: n, reason: collision with root package name */
    private F.i[] f663n = new F.i[f646q];

    /* renamed from: o, reason: collision with root package name */
    private int f664o = 0;

    interface a {
        void a(F.d.a aVar);

        void b(F.i iVar);

        F.i c(F.d dVar, boolean[] zArr);

        void clear();

        F.i getKey();
    }

    class b extends F.b {
        public b(F.c cVar) {
            this.f640e = new F.j(this, cVar);
        }
    }

    public d() {
        this.f655f = null;
        this.f655f = new F.b[32];
        C();
        F.c cVar = new F.c();
        this.f662m = cVar;
        this.f652c = new F.h(cVar);
        if (f647r) {
            this.f665p = new F.d.b(cVar);
        } else {
            this.f665p = new F.b(cVar);
        }
    }

    private final int B(F.d.a aVar, boolean z9) {
        for (int i9 = 0; i9 < this.f659j; i9++) {
            this.f658i[i9] = false;
        }
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            i10++;
            if (i10 < this.f659j * 2) {
                if (aVar.getKey() != null) {
                    this.f658i[aVar.getKey().f682c] = true;
                }
                F.i c9 = aVar.c(this, this.f658i);
                if (c9 != null) {
                    boolean[] zArr = this.f658i;
                    int i11 = c9.f682c;
                    if (!zArr[i11]) {
                        zArr[i11] = true;
                    }
                }
                if (c9 != null) {
                    float f9 = Float.MAX_VALUE;
                    int i12 = -1;
                    for (int i13 = 0; i13 < this.f660k; i13++) {
                        F.b bVar = this.f655f[i13];
                        if (bVar.f636a.f689j != F.i.a.UNRESTRICTED && !bVar.f641f && bVar.t(c9)) {
                            float j9 = bVar.f640e.j(c9);
                            if (j9 < 0.0f) {
                                float f10 = (-bVar.f637b) / j9;
                                if (f10 < f9) {
                                    i12 = i13;
                                    f9 = f10;
                                }
                            }
                        }
                    }
                    if (i12 > -1) {
                        F.b bVar2 = this.f655f[i12];
                        bVar2.f636a.f683d = -1;
                        bVar2.y(c9);
                        F.i iVar = bVar2.f636a;
                        iVar.f683d = i12;
                        iVar.g(bVar2);
                    }
                } else {
                    z10 = true;
                }
            }
            return i10;
        }
        return i10;
    }

    private void C() {
        int i9 = 0;
        if (f647r) {
            while (true) {
                F.b[] bVarArr = this.f655f;
                if (i9 >= bVarArr.length) {
                    return;
                }
                F.b bVar = bVarArr[i9];
                if (bVar != null) {
                    this.f662m.f642a.a(bVar);
                }
                this.f655f[i9] = null;
                i9++;
            }
        } else {
            while (true) {
                F.b[] bVarArr2 = this.f655f;
                if (i9 >= bVarArr2.length) {
                    return;
                }
                F.b bVar2 = bVarArr2[i9];
                if (bVar2 != null) {
                    this.f662m.f643b.a(bVar2);
                }
                this.f655f[i9] = null;
                i9++;
            }
        }
    }

    private F.i a(F.i.a aVar, java.lang.String str) {
        F.i iVar = (F.i) this.f662m.f644c.b();
        if (iVar == null) {
            iVar = new F.i(aVar, str);
            iVar.f(aVar, str);
        } else {
            iVar.d();
            iVar.f(aVar, str);
        }
        int i9 = this.f664o;
        int i10 = f646q;
        if (i9 >= i10) {
            int i11 = i10 * 2;
            f646q = i11;
            this.f663n = (F.i[]) java.util.Arrays.copyOf(this.f663n, i11);
        }
        F.i[] iVarArr = this.f663n;
        int i12 = this.f664o;
        this.f664o = i12 + 1;
        iVarArr[i12] = iVar;
        return iVar;
    }

    private final void l(F.b bVar) {
        if (f647r) {
            F.b bVar2 = this.f655f[this.f660k];
            if (bVar2 != null) {
                this.f662m.f642a.a(bVar2);
            }
        } else {
            F.b bVar3 = this.f655f[this.f660k];
            if (bVar3 != null) {
                this.f662m.f643b.a(bVar3);
            }
        }
        F.b[] bVarArr = this.f655f;
        int i9 = this.f660k;
        bVarArr[i9] = bVar;
        F.i iVar = bVar.f636a;
        iVar.f683d = i9;
        this.f660k = i9 + 1;
        iVar.g(bVar);
    }

    private void n() {
        for (int i9 = 0; i9 < this.f660k; i9++) {
            F.b bVar = this.f655f[i9];
            bVar.f636a.f685f = bVar.f637b;
        }
    }

    public static F.b s(F.d dVar, F.i iVar, F.i iVar2, float f9) {
        return dVar.r().j(iVar, iVar2, f9);
    }

    private int u(F.d.a aVar) {
        for (int i9 = 0; i9 < this.f660k; i9++) {
            F.b bVar = this.f655f[i9];
            if (bVar.f636a.f689j != F.i.a.UNRESTRICTED && bVar.f637b < 0.0f) {
                boolean z9 = false;
                int i10 = 0;
                while (!z9) {
                    i10++;
                    float f9 = Float.MAX_VALUE;
                    int i11 = 0;
                    int i12 = -1;
                    int i13 = -1;
                    int i14 = 0;
                    while (true) {
                        if (i11 >= this.f660k) {
                            break;
                        }
                        F.b bVar2 = this.f655f[i11];
                        if (bVar2.f636a.f689j != F.i.a.UNRESTRICTED && !bVar2.f641f && bVar2.f637b < 0.0f) {
                            for (int i15 = 1; i15 < this.f659j; i15++) {
                                F.i iVar = this.f662m.f645d[i15];
                                float j9 = bVar2.f640e.j(iVar);
                                if (j9 > 0.0f) {
                                    for (int i16 = 0; i16 < 9; i16++) {
                                        float f10 = iVar.f687h[i16] / j9;
                                        if ((f10 < f9 && i16 == i14) || i16 > i14) {
                                            f9 = f10;
                                            i12 = i11;
                                            i13 = i15;
                                            i14 = i16;
                                        }
                                    }
                                }
                            }
                        }
                        i11++;
                    }
                    if (i12 != -1) {
                        F.b bVar3 = this.f655f[i12];
                        bVar3.f636a.f683d = -1;
                        bVar3.y(this.f662m.f645d[i13]);
                        F.i iVar2 = bVar3.f636a;
                        iVar2.f683d = i12;
                        iVar2.g(bVar3);
                    } else {
                        z9 = true;
                    }
                    if (i10 > this.f659j / 2) {
                        z9 = true;
                    }
                }
                return i10;
            }
        }
        return 0;
    }

    public static F.e w() {
        return null;
    }

    private void y() {
        int i9 = this.f653d * 2;
        this.f653d = i9;
        this.f655f = (F.b[]) java.util.Arrays.copyOf(this.f655f, i9);
        F.c cVar = this.f662m;
        cVar.f645d = (F.i[]) java.util.Arrays.copyOf(cVar.f645d, this.f653d);
        int i10 = this.f653d;
        this.f658i = new boolean[i10];
        this.f654e = i10;
        this.f661l = i10;
    }

    void A(F.d.a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        F.c cVar;
        int i9 = 0;
        while (true) {
            cVar = this.f662m;
            F.i[] iVarArr = cVar.f645d;
            if (i9 >= iVarArr.length) {
                break;
            }
            F.i iVar = iVarArr[i9];
            if (iVar != null) {
                iVar.d();
            }
            i9++;
        }
        cVar.f644c.c(this.f663n, this.f664o);
        this.f664o = 0;
        java.util.Arrays.fill(this.f662m.f645d, (java.lang.Object) null);
        java.util.HashMap hashMap = this.f651b;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f650a = 0;
        this.f652c.clear();
        this.f659j = 1;
        for (int i10 = 0; i10 < this.f660k; i10++) {
            this.f655f[i10].f638c = false;
        }
        C();
        this.f660k = 0;
        if (f647r) {
            this.f665p = new F.d.b(this.f662m);
        } else {
            this.f665p = new F.b(this.f662m);
        }
    }

    public void b(G.e eVar, G.e eVar2, float f9, int i9) {
        G.d.b bVar = G.d.b.LEFT;
        F.i q9 = q(eVar.m(bVar));
        G.d.b bVar2 = G.d.b.TOP;
        F.i q10 = q(eVar.m(bVar2));
        G.d.b bVar3 = G.d.b.RIGHT;
        F.i q11 = q(eVar.m(bVar3));
        G.d.b bVar4 = G.d.b.BOTTOM;
        F.i q12 = q(eVar.m(bVar4));
        F.i q13 = q(eVar2.m(bVar));
        F.i q14 = q(eVar2.m(bVar2));
        F.i q15 = q(eVar2.m(bVar3));
        F.i q16 = q(eVar2.m(bVar4));
        F.b r9 = r();
        double d9 = f9;
        double d10 = i9;
        r9.q(q10, q12, q14, q16, (float) (java.lang.Math.sin(d9) * d10));
        d(r9);
        F.b r10 = r();
        r10.q(q9, q11, q13, q15, (float) (java.lang.Math.cos(d9) * d10));
        d(r10);
    }

    public void c(F.i iVar, F.i iVar2, int i9, float f9, F.i iVar3, F.i iVar4, int i10, int i11) {
        F.b r9 = r();
        r9.h(iVar, iVar2, i9, f9, iVar3, iVar4, i10);
        if (i11 != 8) {
            r9.d(this, i11);
        }
        d(r9);
    }

    public void d(F.b bVar) {
        F.i w9;
        if (bVar == null) {
            return;
        }
        boolean z9 = true;
        if (this.f660k + 1 >= this.f661l || this.f659j + 1 >= this.f654e) {
            y();
        }
        boolean z10 = false;
        if (!bVar.f641f) {
            bVar.D(this);
            if (bVar.u()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                F.i p9 = p();
                bVar.f636a = p9;
                l(bVar);
                this.f665p.a(bVar);
                B(this.f665p, true);
                if (p9.f683d == -1) {
                    if (bVar.f636a == p9 && (w9 = bVar.w(p9)) != null) {
                        bVar.y(w9);
                    }
                    if (!bVar.f641f) {
                        bVar.f636a.g(bVar);
                    }
                    this.f660k--;
                }
            } else {
                z9 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z10 = z9;
            }
        }
        if (z10) {
            return;
        }
        l(bVar);
    }

    public F.b e(F.i iVar, F.i iVar2, int i9, int i10) {
        if (i10 == 8 && iVar2.f686g && iVar.f683d == -1) {
            iVar.e(this, iVar2.f685f + i9);
            return null;
        }
        F.b r9 = r();
        r9.n(iVar, iVar2, i9);
        if (i10 != 8) {
            r9.d(this, i10);
        }
        d(r9);
        return r9;
    }

    public void f(F.i iVar, int i9) {
        int i10 = iVar.f683d;
        if (i10 == -1) {
            iVar.e(this, i9);
            return;
        }
        if (i10 == -1) {
            F.b r9 = r();
            r9.i(iVar, i9);
            d(r9);
            return;
        }
        F.b bVar = this.f655f[i10];
        if (bVar.f641f) {
            bVar.f637b = i9;
            return;
        }
        if (bVar.f640e.c() == 0) {
            bVar.f641f = true;
            bVar.f637b = i9;
        } else {
            F.b r10 = r();
            r10.m(iVar, i9);
            d(r10);
        }
    }

    public void g(F.i iVar, F.i iVar2, int i9, boolean z9) {
        F.b r9 = r();
        F.i t9 = t();
        t9.f684e = 0;
        r9.o(iVar, iVar2, t9, i9);
        d(r9);
    }

    public void h(F.i iVar, F.i iVar2, int i9, int i10) {
        F.b r9 = r();
        F.i t9 = t();
        t9.f684e = 0;
        r9.o(iVar, iVar2, t9, i9);
        if (i10 != 8) {
            m(r9, (int) (r9.f640e.j(t9) * (-1.0f)), i10);
        }
        d(r9);
    }

    public void i(F.i iVar, F.i iVar2, int i9, boolean z9) {
        F.b r9 = r();
        F.i t9 = t();
        t9.f684e = 0;
        r9.p(iVar, iVar2, t9, i9);
        d(r9);
    }

    public void j(F.i iVar, F.i iVar2, int i9, int i10) {
        F.b r9 = r();
        F.i t9 = t();
        t9.f684e = 0;
        r9.p(iVar, iVar2, t9, i9);
        if (i10 != 8) {
            m(r9, (int) (r9.f640e.j(t9) * (-1.0f)), i10);
        }
        d(r9);
    }

    public void k(F.i iVar, F.i iVar2, F.i iVar3, F.i iVar4, float f9, int i9) {
        F.b r9 = r();
        r9.k(iVar, iVar2, iVar3, iVar4, f9);
        if (i9 != 8) {
            r9.d(this, i9);
        }
        d(r9);
    }

    void m(F.b bVar, int i9, int i10) {
        bVar.e(o(i10, null), i9);
    }

    public F.i o(int i9, java.lang.String str) {
        if (this.f659j + 1 >= this.f654e) {
            y();
        }
        F.i a9 = a(F.i.a.ERROR, str);
        int i10 = this.f650a + 1;
        this.f650a = i10;
        this.f659j++;
        a9.f682c = i10;
        a9.f684e = i9;
        this.f662m.f645d[i10] = a9;
        this.f652c.b(a9);
        return a9;
    }

    public F.i p() {
        if (this.f659j + 1 >= this.f654e) {
            y();
        }
        F.i a9 = a(F.i.a.SLACK, null);
        int i9 = this.f650a + 1;
        this.f650a = i9;
        this.f659j++;
        a9.f682c = i9;
        this.f662m.f645d[i9] = a9;
        return a9;
    }

    public F.i q(java.lang.Object obj) {
        F.i iVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f659j + 1 >= this.f654e) {
            y();
        }
        if (obj instanceof G.d) {
            G.d dVar = (G.d) obj;
            iVar = dVar.f();
            if (iVar == null) {
                dVar.m(this.f662m);
                iVar = dVar.f();
            }
            int i9 = iVar.f682c;
            if (i9 != -1 && i9 <= this.f650a && this.f662m.f645d[i9] != null) {
                return iVar;
            }
            if (i9 != -1) {
                iVar.d();
            }
            int i10 = this.f650a + 1;
            this.f650a = i10;
            this.f659j++;
            iVar.f682c = i10;
            iVar.f689j = F.i.a.UNRESTRICTED;
            this.f662m.f645d[i10] = iVar;
        }
        return iVar;
    }

    public F.b r() {
        F.b bVar;
        if (f647r) {
            bVar = (F.b) this.f662m.f642a.b();
            if (bVar == null) {
                bVar = new F.d.b(this.f662m);
                f649t++;
            } else {
                bVar.z();
            }
        } else {
            bVar = (F.b) this.f662m.f643b.b();
            if (bVar == null) {
                bVar = new F.b(this.f662m);
                f648s++;
            } else {
                bVar.z();
            }
        }
        F.i.b();
        return bVar;
    }

    public F.i t() {
        if (this.f659j + 1 >= this.f654e) {
            y();
        }
        F.i a9 = a(F.i.a.SLACK, null);
        int i9 = this.f650a + 1;
        this.f650a = i9;
        this.f659j++;
        a9.f682c = i9;
        this.f662m.f645d[i9] = a9;
        return a9;
    }

    public F.c v() {
        return this.f662m;
    }

    public int x(java.lang.Object obj) {
        F.i f9 = ((G.d) obj).f();
        if (f9 != null) {
            return (int) (f9.f685f + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (!this.f656g && !this.f657h) {
            A(this.f652c);
            return;
        }
        for (int i9 = 0; i9 < this.f660k; i9++) {
            if (!this.f655f[i9].f641f) {
                A(this.f652c);
                return;
            }
        }
        n();
    }
}
