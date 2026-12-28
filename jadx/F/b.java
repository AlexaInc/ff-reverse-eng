package F;

import F.d;
import F.i;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b implements d.a {

    /* renamed from: e, reason: collision with root package name */
    public a f418e;

    /* renamed from: a, reason: collision with root package name */
    i f414a = null;

    /* renamed from: b, reason: collision with root package name */
    float f415b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    boolean f416c = false;

    /* renamed from: d, reason: collision with root package name */
    ArrayList f417d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    boolean f419f = false;

    public interface a {
        float a(b bVar, boolean z5);

        float b(i iVar, boolean z5);

        int c();

        void clear();

        void d(i iVar, float f5);

        boolean e(i iVar);

        i f(int i5);

        void g();

        float h(int i5);

        void i(i iVar, float f5, boolean z5);

        float j(i iVar);

        void k(float f5);
    }

    public b() {
    }

    private boolean v(i iVar, d dVar) {
        return iVar.f470m <= 1;
    }

    private i x(boolean[] zArr, i iVar) {
        i.a aVar;
        int c5 = this.f418e.c();
        i iVar2 = null;
        float f5 = 0.0f;
        for (int i5 = 0; i5 < c5; i5++) {
            float h5 = this.f418e.h(i5);
            if (h5 < 0.0f) {
                i f6 = this.f418e.f(i5);
                if ((zArr == null || !zArr[f6.f460c]) && f6 != iVar && (((aVar = f6.f467j) == i.a.SLACK || aVar == i.a.ERROR) && h5 < f5)) {
                    f5 = h5;
                    iVar2 = f6;
                }
            }
        }
        return iVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.String A() {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.b.A():java.lang.String");
    }

    public void B(d dVar, i iVar, boolean z5) {
        if (iVar.f464g) {
            this.f415b += iVar.f463f * this.f418e.j(iVar);
            this.f418e.b(iVar, z5);
            if (z5) {
                iVar.c(this);
            }
        }
    }

    public void C(b bVar, boolean z5) {
        this.f415b += bVar.f415b * this.f418e.a(bVar, z5);
        if (z5) {
            bVar.f414a.c(this);
        }
    }

    public void D(d dVar) {
        if (dVar.f433f.length == 0) {
            return;
        }
        boolean z5 = false;
        while (!z5) {
            int c5 = this.f418e.c();
            for (int i5 = 0; i5 < c5; i5++) {
                i f5 = this.f418e.f(i5);
                if (f5.f461d != -1 || f5.f464g) {
                    this.f417d.add(f5);
                }
            }
            if (this.f417d.size() > 0) {
                ArrayList arrayList = this.f417d;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    i iVar = (i) obj;
                    if (iVar.f464g) {
                        B(dVar, iVar, true);
                    } else {
                        C(dVar.f433f[iVar.f461d], true);
                    }
                }
                this.f417d.clear();
            } else {
                z5 = true;
            }
        }
    }

    @Override // F.d.a
    public void a(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f414a = null;
            this.f418e.clear();
            for (int i5 = 0; i5 < bVar.f418e.c(); i5++) {
                this.f418e.i(bVar.f418e.f(i5), bVar.f418e.h(i5), true);
            }
        }
    }

    @Override // F.d.a
    public void b(i iVar) {
        int i5 = iVar.f462e;
        float f5 = 1.0f;
        if (i5 != 1) {
            if (i5 == 2) {
                f5 = 1000.0f;
            } else if (i5 == 3) {
                f5 = 1000000.0f;
            } else if (i5 == 4) {
                f5 = 1.0E9f;
            } else if (i5 == 5) {
                f5 = 1.0E12f;
            }
        }
        this.f418e.d(iVar, f5);
    }

    @Override // F.d.a
    public i c(d dVar, boolean[] zArr) {
        return x(zArr, null);
    }

    @Override // F.d.a
    public void clear() {
        this.f418e.clear();
        this.f414a = null;
        this.f415b = 0.0f;
    }

    public b d(d dVar, int i5) {
        this.f418e.d(dVar.o(i5, "ep"), 1.0f);
        this.f418e.d(dVar.o(i5, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i5) {
        this.f418e.d(iVar, i5);
        return this;
    }

    boolean f(d dVar) {
        boolean z5;
        i g5 = g(dVar);
        if (g5 == null) {
            z5 = true;
        } else {
            y(g5);
            z5 = false;
        }
        if (this.f418e.c() == 0) {
            this.f419f = true;
        }
        return z5;
    }

    i g(d dVar) {
        boolean v5;
        boolean v6;
        int c5 = this.f418e.c();
        i iVar = null;
        i iVar2 = null;
        boolean z5 = false;
        boolean z6 = false;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i5 = 0; i5 < c5; i5++) {
            float h5 = this.f418e.h(i5);
            i f7 = this.f418e.f(i5);
            if (f7.f467j == i.a.UNRESTRICTED) {
                if (iVar == null) {
                    v6 = v(f7, dVar);
                } else if (f5 > h5) {
                    v6 = v(f7, dVar);
                } else if (!z5 && v(f7, dVar)) {
                    f5 = h5;
                    iVar = f7;
                    z5 = true;
                }
                z5 = v6;
                f5 = h5;
                iVar = f7;
            } else if (iVar == null && h5 < 0.0f) {
                if (iVar2 == null) {
                    v5 = v(f7, dVar);
                } else if (f6 > h5) {
                    v5 = v(f7, dVar);
                } else if (!z6 && v(f7, dVar)) {
                    f6 = h5;
                    iVar2 = f7;
                    z6 = true;
                }
                z6 = v5;
                f6 = h5;
                iVar2 = f7;
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // F.d.a
    public i getKey() {
        return this.f414a;
    }

    b h(i iVar, i iVar2, int i5, float f5, i iVar3, i iVar4, int i6) {
        if (iVar2 == iVar3) {
            this.f418e.d(iVar, 1.0f);
            this.f418e.d(iVar4, 1.0f);
            this.f418e.d(iVar2, -2.0f);
            return this;
        }
        if (f5 == 0.5f) {
            this.f418e.d(iVar, 1.0f);
            this.f418e.d(iVar2, -1.0f);
            this.f418e.d(iVar3, -1.0f);
            this.f418e.d(iVar4, 1.0f);
            if (i5 > 0 || i6 > 0) {
                this.f415b = (-i5) + i6;
                return this;
            }
        } else {
            if (f5 <= 0.0f) {
                this.f418e.d(iVar, -1.0f);
                this.f418e.d(iVar2, 1.0f);
                this.f415b = i5;
                return this;
            }
            if (f5 >= 1.0f) {
                this.f418e.d(iVar4, -1.0f);
                this.f418e.d(iVar3, 1.0f);
                this.f415b = -i6;
                return this;
            }
            float f6 = 1.0f - f5;
            this.f418e.d(iVar, f6 * 1.0f);
            this.f418e.d(iVar2, f6 * (-1.0f));
            this.f418e.d(iVar3, (-1.0f) * f5);
            this.f418e.d(iVar4, 1.0f * f5);
            if (i5 > 0 || i6 > 0) {
                this.f415b = ((-i5) * f6) + (i6 * f5);
                return this;
            }
        }
        return this;
    }

    b i(i iVar, int i5) {
        this.f414a = iVar;
        float f5 = i5;
        iVar.f463f = f5;
        this.f415b = f5;
        this.f419f = true;
        return this;
    }

    b j(i iVar, i iVar2, float f5) {
        this.f418e.d(iVar, -1.0f);
        this.f418e.d(iVar2, f5);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f5) {
        this.f418e.d(iVar, -1.0f);
        this.f418e.d(iVar2, 1.0f);
        this.f418e.d(iVar3, f5);
        this.f418e.d(iVar4, -f5);
        return this;
    }

    public b l(float f5, float f6, float f7, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f415b = 0.0f;
        if (f6 == 0.0f || f5 == f7) {
            this.f418e.d(iVar, 1.0f);
            this.f418e.d(iVar2, -1.0f);
            this.f418e.d(iVar4, 1.0f);
            this.f418e.d(iVar3, -1.0f);
            return this;
        }
        if (f5 == 0.0f) {
            this.f418e.d(iVar, 1.0f);
            this.f418e.d(iVar2, -1.0f);
            return this;
        }
        if (f7 == 0.0f) {
            this.f418e.d(iVar3, 1.0f);
            this.f418e.d(iVar4, -1.0f);
            return this;
        }
        float f8 = (f5 / f6) / (f7 / f6);
        this.f418e.d(iVar, 1.0f);
        this.f418e.d(iVar2, -1.0f);
        this.f418e.d(iVar4, f8);
        this.f418e.d(iVar3, -f8);
        return this;
    }

    public b m(i iVar, int i5) {
        if (i5 < 0) {
            this.f415b = i5 * (-1);
            this.f418e.d(iVar, 1.0f);
            return this;
        }
        this.f415b = i5;
        this.f418e.d(iVar, -1.0f);
        return this;
    }

    public b n(i iVar, i iVar2, int i5) {
        boolean z5 = false;
        if (i5 != 0) {
            if (i5 < 0) {
                i5 *= -1;
                z5 = true;
            }
            this.f415b = i5;
        }
        if (z5) {
            this.f418e.d(iVar, 1.0f);
            this.f418e.d(iVar2, -1.0f);
            return this;
        }
        this.f418e.d(iVar, -1.0f);
        this.f418e.d(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i5) {
        boolean z5 = false;
        if (i5 != 0) {
            if (i5 < 0) {
                i5 *= -1;
                z5 = true;
            }
            this.f415b = i5;
        }
        if (z5) {
            this.f418e.d(iVar, 1.0f);
            this.f418e.d(iVar2, -1.0f);
            this.f418e.d(iVar3, -1.0f);
            return this;
        }
        this.f418e.d(iVar, -1.0f);
        this.f418e.d(iVar2, 1.0f);
        this.f418e.d(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i5) {
        boolean z5 = false;
        if (i5 != 0) {
            if (i5 < 0) {
                i5 *= -1;
                z5 = true;
            }
            this.f415b = i5;
        }
        if (z5) {
            this.f418e.d(iVar, 1.0f);
            this.f418e.d(iVar2, -1.0f);
            this.f418e.d(iVar3, 1.0f);
            return this;
        }
        this.f418e.d(iVar, -1.0f);
        this.f418e.d(iVar2, 1.0f);
        this.f418e.d(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f5) {
        this.f418e.d(iVar3, 0.5f);
        this.f418e.d(iVar4, 0.5f);
        this.f418e.d(iVar, -0.5f);
        this.f418e.d(iVar2, -0.5f);
        this.f415b = -f5;
        return this;
    }

    void r() {
        float f5 = this.f415b;
        if (f5 < 0.0f) {
            this.f415b = f5 * (-1.0f);
            this.f418e.g();
        }
    }

    boolean s() {
        i iVar = this.f414a;
        if (iVar != null) {
            return iVar.f467j == i.a.UNRESTRICTED || this.f415b >= 0.0f;
        }
        return false;
    }

    boolean t(i iVar) {
        return this.f418e.e(iVar);
    }

    public String toString() {
        return A();
    }

    public boolean u() {
        return this.f414a == null && this.f415b == 0.0f && this.f418e.c() == 0;
    }

    public i w(i iVar) {
        return x(null, iVar);
    }

    void y(i iVar) {
        i iVar2 = this.f414a;
        if (iVar2 != null) {
            this.f418e.d(iVar2, -1.0f);
            this.f414a = null;
        }
        float b5 = this.f418e.b(iVar, true) * (-1.0f);
        this.f414a = iVar;
        if (b5 == 1.0f) {
            return;
        }
        this.f415b /= b5;
        this.f418e.k(b5);
    }

    public void z() {
        this.f414a = null;
        this.f418e.clear();
        this.f415b = 0.0f;
        this.f419f = false;
    }

    public b(c cVar) {
        this.f418e = new F.a(this, cVar);
    }
}
