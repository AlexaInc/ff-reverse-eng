package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class D extends C8.f.b {
    public D(C8.c cVar, C8.d dVar, C8.d dVar2) {
        this(cVar, dVar, dVar2, false);
    }

    @Override // C8.f
    public C8.f a(C8.f fVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (o()) {
            return fVar;
        }
        if (fVar.o()) {
            return this;
        }
        if (this == fVar) {
            return w();
        }
        C8.c g9 = g();
        F8.C c9 = (F8.C) this.f514b;
        F8.C c10 = (F8.C) this.f515c;
        F8.C c11 = (F8.C) fVar.l();
        F8.C c12 = (F8.C) fVar.m();
        F8.C c13 = (F8.C) this.f516d[0];
        F8.C c14 = (F8.C) fVar.n(0);
        int[] e9 = I8.f.e();
        int[] d9 = I8.f.d();
        int[] d10 = I8.f.d();
        int[] d11 = I8.f.d();
        boolean g10 = c13.g();
        if (g10) {
            iArr = c11.f759g;
            iArr2 = c12.f759g;
        } else {
            F8.B.j(c13.f759g, d10);
            F8.B.e(d10, c11.f759g, d9);
            F8.B.e(d10, c13.f759g, d10);
            F8.B.e(d10, c12.f759g, d10);
            iArr = d9;
            iArr2 = d10;
        }
        boolean g11 = c14.g();
        if (g11) {
            iArr3 = c9.f759g;
            iArr4 = c10.f759g;
        } else {
            F8.B.j(c14.f759g, d11);
            F8.B.e(d11, c9.f759g, e9);
            F8.B.e(d11, c14.f759g, d11);
            F8.B.e(d11, c10.f759g, d11);
            iArr3 = e9;
            iArr4 = d11;
        }
        int[] d12 = I8.f.d();
        F8.B.m(iArr3, iArr, d12);
        F8.B.m(iArr4, iArr2, d9);
        if (I8.f.k(d12)) {
            return I8.f.k(d9) ? w() : g9.q();
        }
        F8.B.j(d12, d10);
        int[] d13 = I8.f.d();
        F8.B.e(d10, d12, d13);
        F8.B.e(d10, iArr3, d10);
        F8.B.g(d13, d13);
        I8.f.l(iArr4, d13, e9);
        F8.B.i(I8.f.b(d10, d10, d13), d13);
        F8.C c15 = new F8.C(d11);
        F8.B.j(d9, c15.f759g);
        int[] iArr5 = c15.f759g;
        F8.B.m(iArr5, d13, iArr5);
        F8.C c16 = new F8.C(d13);
        F8.B.m(d10, c15.f759g, c16.f759g);
        F8.B.f(c16.f759g, d9, e9);
        F8.B.h(e9, c16.f759g);
        F8.C c17 = new F8.C(d12);
        if (!g10) {
            int[] iArr6 = c17.f759g;
            F8.B.e(iArr6, c13.f759g, iArr6);
        }
        if (!g11) {
            int[] iArr7 = c17.f759g;
            F8.B.e(iArr7, c14.f759g, iArr7);
        }
        return new F8.D(g9, c15, c16, new C8.d[]{c17}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.D(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.C c9 = (F8.C) this.f515c;
        if (c9.h()) {
            return g9.q();
        }
        F8.C c10 = (F8.C) this.f514b;
        F8.C c11 = (F8.C) this.f516d[0];
        int[] d9 = I8.f.d();
        int[] d10 = I8.f.d();
        int[] d11 = I8.f.d();
        F8.B.j(c9.f759g, d11);
        int[] d12 = I8.f.d();
        F8.B.j(d11, d12);
        boolean g10 = c11.g();
        int[] iArr = c11.f759g;
        if (!g10) {
            F8.B.j(iArr, d10);
            iArr = d10;
        }
        F8.B.m(c10.f759g, iArr, d9);
        F8.B.a(c10.f759g, iArr, d10);
        F8.B.e(d10, d9, d10);
        F8.B.i(I8.f.b(d10, d10, d10), d10);
        F8.B.e(d11, c10.f759g, d11);
        F8.B.i(I8.m.F(7, d11, 2, 0), d11);
        F8.B.i(I8.m.G(7, d12, 3, 0, d9), d9);
        F8.C c12 = new F8.C(d12);
        F8.B.j(d10, c12.f759g);
        int[] iArr2 = c12.f759g;
        F8.B.m(iArr2, d11, iArr2);
        int[] iArr3 = c12.f759g;
        F8.B.m(iArr3, d11, iArr3);
        F8.C c13 = new F8.C(d11);
        F8.B.m(d11, c12.f759g, c13.f759g);
        int[] iArr4 = c13.f759g;
        F8.B.e(iArr4, d10, iArr4);
        int[] iArr5 = c13.f759g;
        F8.B.m(iArr5, d9, iArr5);
        F8.C c14 = new F8.C(d10);
        F8.B.n(c9.f759g, c14.f759g);
        if (!g10) {
            int[] iArr6 = c14.f759g;
            F8.B.e(iArr6, c11.f759g, iArr6);
        }
        return new F8.D(g9, c12, c13, new C8.d[]{c14}, this.f517e);
    }

    public D(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    D(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
