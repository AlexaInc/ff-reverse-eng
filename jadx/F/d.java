package F;

import F.i;
import G.d;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: q, reason: collision with root package name */
    private static int f424q = 1000;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f425r = true;

    /* renamed from: s, reason: collision with root package name */
    public static long f426s;

    /* renamed from: t, reason: collision with root package name */
    public static long f427t;

    /* renamed from: c, reason: collision with root package name */
    private a f430c;

    /* renamed from: f, reason: collision with root package name */
    F.b[] f433f;

    /* renamed from: m, reason: collision with root package name */
    final c f440m;

    /* renamed from: p, reason: collision with root package name */
    private a f443p;

    /* renamed from: a, reason: collision with root package name */
    int f428a = 0;

    /* renamed from: b, reason: collision with root package name */
    private HashMap f429b = null;

    /* renamed from: d, reason: collision with root package name */
    private int f431d = 32;

    /* renamed from: e, reason: collision with root package name */
    private int f432e = 32;

    /* renamed from: g, reason: collision with root package name */
    public boolean f434g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f435h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean[] f436i = new boolean[32];

    /* renamed from: j, reason: collision with root package name */
    int f437j = 1;

    /* renamed from: k, reason: collision with root package name */
    int f438k = 0;

    /* renamed from: l, reason: collision with root package name */
    private int f439l = 32;

    /* renamed from: n, reason: collision with root package name */
    private i[] f441n = new i[f424q];

    /* renamed from: o, reason: collision with root package name */
    private int f442o = 0;

    interface a {
        void a(a aVar);

        void b(i iVar);

        i c(d dVar, boolean[] zArr);

        void clear();

        i getKey();
    }

    class b extends F.b {
        public b(c cVar) {
            this.f418e = new j(this, cVar);
        }
    }

    public d() {
        this.f433f = null;
        this.f433f = new F.b[32];
        C();
        c cVar = new c();
        this.f440m = cVar;
        this.f430c = new h(cVar);
        if (f425r) {
            this.f443p = new b(cVar);
        } else {
            this.f443p = new F.b(cVar);
        }
    }

    private final int B(a aVar, boolean z5) {
        for (int i5 = 0; i5 < this.f437j; i5++) {
            this.f436i[i5] = false;
        }
        boolean z6 = false;
        int i6 = 0;
        while (!z6) {
            i6++;
            if (i6 < this.f437j * 2) {
                if (aVar.getKey() != null) {
                    this.f436i[aVar.getKey().f460c] = true;
                }
                i c5 = aVar.c(this, this.f436i);
                if (c5 != null) {
                    boolean[] zArr = this.f436i;
                    int i7 = c5.f460c;
                    if (!zArr[i7]) {
                        zArr[i7] = true;
                    }
                }
                if (c5 != null) {
                    float f5 = Float.MAX_VALUE;
                    int i8 = -1;
                    for (int i9 = 0; i9 < this.f438k; i9++) {
                        F.b bVar = this.f433f[i9];
                        if (bVar.f414a.f467j != i.a.UNRESTRICTED && !bVar.f419f && bVar.t(c5)) {
                            float j5 = bVar.f418e.j(c5);
                            if (j5 < 0.0f) {
                                float f6 = (-bVar.f415b) / j5;
                                if (f6 < f5) {
                                    i8 = i9;
                                    f5 = f6;
                                }
                            }
                        }
                    }
                    if (i8 > -1) {
                        F.b bVar2 = this.f433f[i8];
                        bVar2.f414a.f461d = -1;
                        bVar2.y(c5);
                        i iVar = bVar2.f414a;
                        iVar.f461d = i8;
                        iVar.g(bVar2);
                    }
                } else {
                    z6 = true;
                }
            }
            return i6;
        }
        return i6;
    }

    private void C() {
        int i5 = 0;
        if (f425r) {
            while (true) {
                F.b[] bVarArr = this.f433f;
                if (i5 >= bVarArr.length) {
                    return;
                }
                F.b bVar = bVarArr[i5];
                if (bVar != null) {
                    this.f440m.f420a.a(bVar);
                }
                this.f433f[i5] = null;
                i5++;
            }
        } else {
            while (true) {
                F.b[] bVarArr2 = this.f433f;
                if (i5 >= bVarArr2.length) {
                    return;
                }
                F.b bVar2 = bVarArr2[i5];
                if (bVar2 != null) {
                    this.f440m.f421b.a(bVar2);
                }
                this.f433f[i5] = null;
                i5++;
            }
        }
    }

    private i a(i.a aVar, String str) {
        i iVar = (i) this.f440m.f422c.b();
        if (iVar == null) {
            iVar = new i(aVar, str);
            iVar.f(aVar, str);
        } else {
            iVar.d();
            iVar.f(aVar, str);
        }
        int i5 = this.f442o;
        int i6 = f424q;
        if (i5 >= i6) {
            int i7 = i6 * 2;
            f424q = i7;
            this.f441n = (i[]) Arrays.copyOf(this.f441n, i7);
        }
        i[] iVarArr = this.f441n;
        int i8 = this.f442o;
        this.f442o = i8 + 1;
        iVarArr[i8] = iVar;
        return iVar;
    }

    private final void l(F.b bVar) {
        if (f425r) {
            F.b bVar2 = this.f433f[this.f438k];
            if (bVar2 != null) {
                this.f440m.f420a.a(bVar2);
            }
        } else {
            F.b bVar3 = this.f433f[this.f438k];
            if (bVar3 != null) {
                this.f440m.f421b.a(bVar3);
            }
        }
        F.b[] bVarArr = this.f433f;
        int i5 = this.f438k;
        bVarArr[i5] = bVar;
        i iVar = bVar.f414a;
        iVar.f461d = i5;
        this.f438k = i5 + 1;
        iVar.g(bVar);
    }

    private void n() {
        for (int i5 = 0; i5 < this.f438k; i5++) {
            F.b bVar = this.f433f[i5];
            bVar.f414a.f463f = bVar.f415b;
        }
    }

    public static F.b s(d dVar, i iVar, i iVar2, float f5) {
        return dVar.r().j(iVar, iVar2, f5);
    }

    private int u(a aVar) {
        for (int i5 = 0; i5 < this.f438k; i5++) {
            F.b bVar = this.f433f[i5];
            if (bVar.f414a.f467j != i.a.UNRESTRICTED && bVar.f415b < 0.0f) {
                boolean z5 = false;
                int i6 = 0;
                while (!z5) {
                    i6++;
                    float f5 = Float.MAX_VALUE;
                    int i7 = 0;
                    int i8 = -1;
                    int i9 = -1;
                    int i10 = 0;
                    while (true) {
                        if (i7 >= this.f438k) {
                            break;
                        }
                        F.b bVar2 = this.f433f[i7];
                        if (bVar2.f414a.f467j != i.a.UNRESTRICTED && !bVar2.f419f && bVar2.f415b < 0.0f) {
                            for (int i11 = 1; i11 < this.f437j; i11++) {
                                i iVar = this.f440m.f423d[i11];
                                float j5 = bVar2.f418e.j(iVar);
                                if (j5 > 0.0f) {
                                    for (int i12 = 0; i12 < 9; i12++) {
                                        float f6 = iVar.f465h[i12] / j5;
                                        if ((f6 < f5 && i12 == i10) || i12 > i10) {
                                            f5 = f6;
                                            i8 = i7;
                                            i9 = i11;
                                            i10 = i12;
                                        }
                                    }
                                }
                            }
                        }
                        i7++;
                    }
                    if (i8 != -1) {
                        F.b bVar3 = this.f433f[i8];
                        bVar3.f414a.f461d = -1;
                        bVar3.y(this.f440m.f423d[i9]);
                        i iVar2 = bVar3.f414a;
                        iVar2.f461d = i8;
                        iVar2.g(bVar3);
                    } else {
                        z5 = true;
                    }
                    if (i6 > this.f437j / 2) {
                        z5 = true;
                    }
                }
                return i6;
            }
        }
        return 0;
    }

    public static e w() {
        return null;
    }

    private void y() {
        int i5 = this.f431d * 2;
        this.f431d = i5;
        this.f433f = (F.b[]) Arrays.copyOf(this.f433f, i5);
        c cVar = this.f440m;
        cVar.f423d = (i[]) Arrays.copyOf(cVar.f423d, this.f431d);
        int i6 = this.f431d;
        this.f436i = new boolean[i6];
        this.f432e = i6;
        this.f439l = i6;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i5 = 0;
        while (true) {
            cVar = this.f440m;
            i[] iVarArr = cVar.f423d;
            if (i5 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i5];
            if (iVar != null) {
                iVar.d();
            }
            i5++;
        }
        cVar.f422c.c(this.f441n, this.f442o);
        this.f442o = 0;
        Arrays.fill(this.f440m.f423d, (Object) null);
        HashMap hashMap = this.f429b;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f428a = 0;
        this.f430c.clear();
        this.f437j = 1;
        for (int i6 = 0; i6 < this.f438k; i6++) {
            this.f433f[i6].f416c = false;
        }
        C();
        this.f438k = 0;
        if (f425r) {
            this.f443p = new b(this.f440m);
        } else {
            this.f443p = new F.b(this.f440m);
        }
    }

    public void b(G.e eVar, G.e eVar2, float f5, int i5) {
        d.b bVar = d.b.LEFT;
        i q5 = q(eVar.m(bVar));
        d.b bVar2 = d.b.TOP;
        i q6 = q(eVar.m(bVar2));
        d.b bVar3 = d.b.RIGHT;
        i q7 = q(eVar.m(bVar3));
        d.b bVar4 = d.b.BOTTOM;
        i q8 = q(eVar.m(bVar4));
        i q9 = q(eVar2.m(bVar));
        i q10 = q(eVar2.m(bVar2));
        i q11 = q(eVar2.m(bVar3));
        i q12 = q(eVar2.m(bVar4));
        F.b r5 = r();
        double d5 = f5;
        double d6 = i5;
        r5.q(q6, q8, q10, q12, (float) (Math.sin(d5) * d6));
        d(r5);
        F.b r6 = r();
        r6.q(q5, q7, q9, q11, (float) (Math.cos(d5) * d6));
        d(r6);
    }

    public void c(i iVar, i iVar2, int i5, float f5, i iVar3, i iVar4, int i6, int i7) {
        F.b r5 = r();
        r5.h(iVar, iVar2, i5, f5, iVar3, iVar4, i6);
        if (i7 != 8) {
            r5.d(this, i7);
        }
        d(r5);
    }

    public void d(F.b bVar) {
        i w5;
        if (bVar == null) {
            return;
        }
        boolean z5 = true;
        if (this.f438k + 1 >= this.f439l || this.f437j + 1 >= this.f432e) {
            y();
        }
        boolean z6 = false;
        if (!bVar.f419f) {
            bVar.D(this);
            if (bVar.u()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i p5 = p();
                bVar.f414a = p5;
                l(bVar);
                this.f443p.a(bVar);
                B(this.f443p, true);
                if (p5.f461d == -1) {
                    if (bVar.f414a == p5 && (w5 = bVar.w(p5)) != null) {
                        bVar.y(w5);
                    }
                    if (!bVar.f419f) {
                        bVar.f414a.g(bVar);
                    }
                    this.f438k--;
                }
            } else {
                z5 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z6 = z5;
            }
        }
        if (z6) {
            return;
        }
        l(bVar);
    }

    public F.b e(i iVar, i iVar2, int i5, int i6) {
        if (i6 == 8 && iVar2.f464g && iVar.f461d == -1) {
            iVar.e(this, iVar2.f463f + i5);
            return null;
        }
        F.b r5 = r();
        r5.n(iVar, iVar2, i5);
        if (i6 != 8) {
            r5.d(this, i6);
        }
        d(r5);
        return r5;
    }

    public void f(i iVar, int i5) {
        int i6 = iVar.f461d;
        if (i6 == -1) {
            iVar.e(this, i5);
            return;
        }
        if (i6 == -1) {
            F.b r5 = r();
            r5.i(iVar, i5);
            d(r5);
            return;
        }
        F.b bVar = this.f433f[i6];
        if (bVar.f419f) {
            bVar.f415b = i5;
            return;
        }
        if (bVar.f418e.c() == 0) {
            bVar.f419f = true;
            bVar.f415b = i5;
        } else {
            F.b r6 = r();
            r6.m(iVar, i5);
            d(r6);
        }
    }

    public void g(i iVar, i iVar2, int i5, boolean z5) {
        F.b r5 = r();
        i t5 = t();
        t5.f462e = 0;
        r5.o(iVar, iVar2, t5, i5);
        d(r5);
    }

    public void h(i iVar, i iVar2, int i5, int i6) {
        F.b r5 = r();
        i t5 = t();
        t5.f462e = 0;
        r5.o(iVar, iVar2, t5, i5);
        if (i6 != 8) {
            m(r5, (int) (r5.f418e.j(t5) * (-1.0f)), i6);
        }
        d(r5);
    }

    public void i(i iVar, i iVar2, int i5, boolean z5) {
        F.b r5 = r();
        i t5 = t();
        t5.f462e = 0;
        r5.p(iVar, iVar2, t5, i5);
        d(r5);
    }

    public void j(i iVar, i iVar2, int i5, int i6) {
        F.b r5 = r();
        i t5 = t();
        t5.f462e = 0;
        r5.p(iVar, iVar2, t5, i5);
        if (i6 != 8) {
            m(r5, (int) (r5.f418e.j(t5) * (-1.0f)), i6);
        }
        d(r5);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f5, int i5) {
        F.b r5 = r();
        r5.k(iVar, iVar2, iVar3, iVar4, f5);
        if (i5 != 8) {
            r5.d(this, i5);
        }
        d(r5);
    }

    void m(F.b bVar, int i5, int i6) {
        bVar.e(o(i6, null), i5);
    }

    public i o(int i5, String str) {
        if (this.f437j + 1 >= this.f432e) {
            y();
        }
        i a5 = a(i.a.ERROR, str);
        int i6 = this.f428a + 1;
        this.f428a = i6;
        this.f437j++;
        a5.f460c = i6;
        a5.f462e = i5;
        this.f440m.f423d[i6] = a5;
        this.f430c.b(a5);
        return a5;
    }

    public i p() {
        if (this.f437j + 1 >= this.f432e) {
            y();
        }
        i a5 = a(i.a.SLACK, null);
        int i5 = this.f428a + 1;
        this.f428a = i5;
        this.f437j++;
        a5.f460c = i5;
        this.f440m.f423d[i5] = a5;
        return a5;
    }

    public i q(Object obj) {
        i iVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f437j + 1 >= this.f432e) {
            y();
        }
        if (obj instanceof G.d) {
            G.d dVar = (G.d) obj;
            iVar = dVar.f();
            if (iVar == null) {
                dVar.m(this.f440m);
                iVar = dVar.f();
            }
            int i5 = iVar.f460c;
            if (i5 != -1 && i5 <= this.f428a && this.f440m.f423d[i5] != null) {
                return iVar;
            }
            if (i5 != -1) {
                iVar.d();
            }
            int i6 = this.f428a + 1;
            this.f428a = i6;
            this.f437j++;
            iVar.f460c = i6;
            iVar.f467j = i.a.UNRESTRICTED;
            this.f440m.f423d[i6] = iVar;
        }
        return iVar;
    }

    public F.b r() {
        F.b bVar;
        if (f425r) {
            bVar = (F.b) this.f440m.f420a.b();
            if (bVar == null) {
                bVar = new b(this.f440m);
                f427t++;
            } else {
                bVar.z();
            }
        } else {
            bVar = (F.b) this.f440m.f421b.b();
            if (bVar == null) {
                bVar = new F.b(this.f440m);
                f426s++;
            } else {
                bVar.z();
            }
        }
        i.b();
        return bVar;
    }

    public i t() {
        if (this.f437j + 1 >= this.f432e) {
            y();
        }
        i a5 = a(i.a.SLACK, null);
        int i5 = this.f428a + 1;
        this.f428a = i5;
        this.f437j++;
        a5.f460c = i5;
        this.f440m.f423d[i5] = a5;
        return a5;
    }

    public c v() {
        return this.f440m;
    }

    public int x(Object obj) {
        i f5 = ((G.d) obj).f();
        if (f5 != null) {
            return (int) (f5.f463f + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (!this.f434g && !this.f435h) {
            A(this.f430c);
            return;
        }
        for (int i5 = 0; i5 < this.f438k; i5++) {
            if (!this.f433f[i5].f419f) {
                A(this.f430c);
                return;
            }
        }
        n();
    }
}
