package F;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b implements F.d.a {

    /* renamed from: e, reason: collision with root package name */
    public F.b.a f640e;

    /* renamed from: a, reason: collision with root package name */
    F.i f636a = null;

    /* renamed from: b, reason: collision with root package name */
    float f637b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    boolean f638c = false;

    /* renamed from: d, reason: collision with root package name */
    java.util.ArrayList f639d = new java.util.ArrayList();

    /* renamed from: f, reason: collision with root package name */
    boolean f641f = false;

    public interface a {
        float a(F.b bVar, boolean z9);

        float b(F.i iVar, boolean z9);

        int c();

        void clear();

        void d(F.i iVar, float f9);

        boolean e(F.i iVar);

        F.i f(int i9);

        void g();

        float h(int i9);

        void i(F.i iVar, float f9, boolean z9);

        float j(F.i iVar);

        void k(float f9);
    }

    public b() {
    }

    private boolean v(F.i iVar, F.d dVar) {
        return iVar.f692m <= 1;
    }

    private F.i x(boolean[] zArr, F.i iVar) {
        F.i.a aVar;
        int c9 = this.f640e.c();
        F.i iVar2 = null;
        float f9 = 0.0f;
        for (int i9 = 0; i9 < c9; i9++) {
            float h9 = this.f640e.h(i9);
            if (h9 < 0.0f) {
                F.i f10 = this.f640e.f(i9);
                if ((zArr == null || !zArr[f10.f682c]) && f10 != iVar && (((aVar = f10.f689j) == F.i.a.SLACK || aVar == F.i.a.ERROR) && h9 < f9)) {
                    f9 = h9;
                    iVar2 = f10;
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

    public void B(F.d dVar, F.i iVar, boolean z9) {
        if (iVar.f686g) {
            this.f637b += iVar.f685f * this.f640e.j(iVar);
            this.f640e.b(iVar, z9);
            if (z9) {
                iVar.c(this);
            }
        }
    }

    public void C(F.b bVar, boolean z9) {
        this.f637b += bVar.f637b * this.f640e.a(bVar, z9);
        if (z9) {
            bVar.f636a.c(this);
        }
    }

    public void D(F.d dVar) {
        if (dVar.f655f.length == 0) {
            return;
        }
        boolean z9 = false;
        while (!z9) {
            int c9 = this.f640e.c();
            for (int i9 = 0; i9 < c9; i9++) {
                F.i f9 = this.f640e.f(i9);
                if (f9.f683d != -1 || f9.f686g) {
                    this.f639d.add(f9);
                }
            }
            if (this.f639d.size() > 0) {
                java.util.ArrayList arrayList = this.f639d;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    java.lang.Object obj = arrayList.get(i10);
                    i10++;
                    F.i iVar = (F.i) obj;
                    if (iVar.f686g) {
                        B(dVar, iVar, true);
                    } else {
                        C(dVar.f655f[iVar.f683d], true);
                    }
                }
                this.f639d.clear();
            } else {
                z9 = true;
            }
        }
    }

    @Override // F.d.a
    public void a(F.d.a aVar) {
        if (aVar instanceof F.b) {
            F.b bVar = (F.b) aVar;
            this.f636a = null;
            this.f640e.clear();
            for (int i9 = 0; i9 < bVar.f640e.c(); i9++) {
                this.f640e.i(bVar.f640e.f(i9), bVar.f640e.h(i9), true);
            }
        }
    }

    @Override // F.d.a
    public void b(F.i iVar) {
        int i9 = iVar.f684e;
        float f9 = 1.0f;
        if (i9 != 1) {
            if (i9 == 2) {
                f9 = 1000.0f;
            } else if (i9 == 3) {
                f9 = 1000000.0f;
            } else if (i9 == 4) {
                f9 = 1.0E9f;
            } else if (i9 == 5) {
                f9 = 1.0E12f;
            }
        }
        this.f640e.d(iVar, f9);
    }

    @Override // F.d.a
    public F.i c(F.d dVar, boolean[] zArr) {
        return x(zArr, null);
    }

    @Override // F.d.a
    public void clear() {
        this.f640e.clear();
        this.f636a = null;
        this.f637b = 0.0f;
    }

    public F.b d(F.d dVar, int i9) {
        this.f640e.d(dVar.o(i9, "ep"), 1.0f);
        this.f640e.d(dVar.o(i9, "em"), -1.0f);
        return this;
    }

    F.b e(F.i iVar, int i9) {
        this.f640e.d(iVar, i9);
        return this;
    }

    boolean f(F.d dVar) {
        boolean z9;
        F.i g9 = g(dVar);
        if (g9 == null) {
            z9 = true;
        } else {
            y(g9);
            z9 = false;
        }
        if (this.f640e.c() == 0) {
            this.f641f = true;
        }
        return z9;
    }

    F.i g(F.d dVar) {
        boolean v9;
        boolean v10;
        int c9 = this.f640e.c();
        F.i iVar = null;
        F.i iVar2 = null;
        boolean z9 = false;
        boolean z10 = false;
        float f9 = 0.0f;
        float f10 = 0.0f;
        for (int i9 = 0; i9 < c9; i9++) {
            float h9 = this.f640e.h(i9);
            F.i f11 = this.f640e.f(i9);
            if (f11.f689j == F.i.a.UNRESTRICTED) {
                if (iVar == null) {
                    v10 = v(f11, dVar);
                } else if (f9 > h9) {
                    v10 = v(f11, dVar);
                } else if (!z9 && v(f11, dVar)) {
                    f9 = h9;
                    iVar = f11;
                    z9 = true;
                }
                z9 = v10;
                f9 = h9;
                iVar = f11;
            } else if (iVar == null && h9 < 0.0f) {
                if (iVar2 == null) {
                    v9 = v(f11, dVar);
                } else if (f10 > h9) {
                    v9 = v(f11, dVar);
                } else if (!z10 && v(f11, dVar)) {
                    f10 = h9;
                    iVar2 = f11;
                    z10 = true;
                }
                z10 = v9;
                f10 = h9;
                iVar2 = f11;
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // F.d.a
    public F.i getKey() {
        return this.f636a;
    }

    F.b h(F.i iVar, F.i iVar2, int i9, float f9, F.i iVar3, F.i iVar4, int i10) {
        if (iVar2 == iVar3) {
            this.f640e.d(iVar, 1.0f);
            this.f640e.d(iVar4, 1.0f);
            this.f640e.d(iVar2, -2.0f);
            return this;
        }
        if (f9 == 0.5f) {
            this.f640e.d(iVar, 1.0f);
            this.f640e.d(iVar2, -1.0f);
            this.f640e.d(iVar3, -1.0f);
            this.f640e.d(iVar4, 1.0f);
            if (i9 > 0 || i10 > 0) {
                this.f637b = (-i9) + i10;
                return this;
            }
        } else {
            if (f9 <= 0.0f) {
                this.f640e.d(iVar, -1.0f);
                this.f640e.d(iVar2, 1.0f);
                this.f637b = i9;
                return this;
            }
            if (f9 >= 1.0f) {
                this.f640e.d(iVar4, -1.0f);
                this.f640e.d(iVar3, 1.0f);
                this.f637b = -i10;
                return this;
            }
            float f10 = 1.0f - f9;
            this.f640e.d(iVar, f10 * 1.0f);
            this.f640e.d(iVar2, f10 * (-1.0f));
            this.f640e.d(iVar3, (-1.0f) * f9);
            this.f640e.d(iVar4, 1.0f * f9);
            if (i9 > 0 || i10 > 0) {
                this.f637b = ((-i9) * f10) + (i10 * f9);
                return this;
            }
        }
        return this;
    }

    F.b i(F.i iVar, int i9) {
        this.f636a = iVar;
        float f9 = i9;
        iVar.f685f = f9;
        this.f637b = f9;
        this.f641f = true;
        return this;
    }

    F.b j(F.i iVar, F.i iVar2, float f9) {
        this.f640e.d(iVar, -1.0f);
        this.f640e.d(iVar2, f9);
        return this;
    }

    public F.b k(F.i iVar, F.i iVar2, F.i iVar3, F.i iVar4, float f9) {
        this.f640e.d(iVar, -1.0f);
        this.f640e.d(iVar2, 1.0f);
        this.f640e.d(iVar3, f9);
        this.f640e.d(iVar4, -f9);
        return this;
    }

    public F.b l(float f9, float f10, float f11, F.i iVar, F.i iVar2, F.i iVar3, F.i iVar4) {
        this.f637b = 0.0f;
        if (f10 == 0.0f || f9 == f11) {
            this.f640e.d(iVar, 1.0f);
            this.f640e.d(iVar2, -1.0f);
            this.f640e.d(iVar4, 1.0f);
            this.f640e.d(iVar3, -1.0f);
            return this;
        }
        if (f9 == 0.0f) {
            this.f640e.d(iVar, 1.0f);
            this.f640e.d(iVar2, -1.0f);
            return this;
        }
        if (f11 == 0.0f) {
            this.f640e.d(iVar3, 1.0f);
            this.f640e.d(iVar4, -1.0f);
            return this;
        }
        float f12 = (f9 / f10) / (f11 / f10);
        this.f640e.d(iVar, 1.0f);
        this.f640e.d(iVar2, -1.0f);
        this.f640e.d(iVar4, f12);
        this.f640e.d(iVar3, -f12);
        return this;
    }

    public F.b m(F.i iVar, int i9) {
        if (i9 < 0) {
            this.f637b = i9 * (-1);
            this.f640e.d(iVar, 1.0f);
            return this;
        }
        this.f637b = i9;
        this.f640e.d(iVar, -1.0f);
        return this;
    }

    public F.b n(F.i iVar, F.i iVar2, int i9) {
        boolean z9 = false;
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z9 = true;
            }
            this.f637b = i9;
        }
        if (z9) {
            this.f640e.d(iVar, 1.0f);
            this.f640e.d(iVar2, -1.0f);
            return this;
        }
        this.f640e.d(iVar, -1.0f);
        this.f640e.d(iVar2, 1.0f);
        return this;
    }

    public F.b o(F.i iVar, F.i iVar2, F.i iVar3, int i9) {
        boolean z9 = false;
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z9 = true;
            }
            this.f637b = i9;
        }
        if (z9) {
            this.f640e.d(iVar, 1.0f);
            this.f640e.d(iVar2, -1.0f);
            this.f640e.d(iVar3, -1.0f);
            return this;
        }
        this.f640e.d(iVar, -1.0f);
        this.f640e.d(iVar2, 1.0f);
        this.f640e.d(iVar3, 1.0f);
        return this;
    }

    public F.b p(F.i iVar, F.i iVar2, F.i iVar3, int i9) {
        boolean z9 = false;
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z9 = true;
            }
            this.f637b = i9;
        }
        if (z9) {
            this.f640e.d(iVar, 1.0f);
            this.f640e.d(iVar2, -1.0f);
            this.f640e.d(iVar3, 1.0f);
            return this;
        }
        this.f640e.d(iVar, -1.0f);
        this.f640e.d(iVar2, 1.0f);
        this.f640e.d(iVar3, -1.0f);
        return this;
    }

    public F.b q(F.i iVar, F.i iVar2, F.i iVar3, F.i iVar4, float f9) {
        this.f640e.d(iVar3, 0.5f);
        this.f640e.d(iVar4, 0.5f);
        this.f640e.d(iVar, -0.5f);
        this.f640e.d(iVar2, -0.5f);
        this.f637b = -f9;
        return this;
    }

    void r() {
        float f9 = this.f637b;
        if (f9 < 0.0f) {
            this.f637b = f9 * (-1.0f);
            this.f640e.g();
        }
    }

    boolean s() {
        F.i iVar = this.f636a;
        if (iVar != null) {
            return iVar.f689j == F.i.a.UNRESTRICTED || this.f637b >= 0.0f;
        }
        return false;
    }

    boolean t(F.i iVar) {
        return this.f640e.e(iVar);
    }

    public java.lang.String toString() {
        return A();
    }

    public boolean u() {
        return this.f636a == null && this.f637b == 0.0f && this.f640e.c() == 0;
    }

    public F.i w(F.i iVar) {
        return x(null, iVar);
    }

    void y(F.i iVar) {
        F.i iVar2 = this.f636a;
        if (iVar2 != null) {
            this.f640e.d(iVar2, -1.0f);
            this.f636a = null;
        }
        float b9 = this.f640e.b(iVar, true) * (-1.0f);
        this.f636a = iVar;
        if (b9 == 1.0f) {
            return;
        }
        this.f637b /= b9;
        this.f640e.k(b9);
    }

    public void z() {
        this.f636a = null;
        this.f640e.clear();
        this.f637b = 0.0f;
        this.f641f = false;
    }

    public b(F.c cVar) {
        this.f640e = new F.a(this, cVar);
    }
}
