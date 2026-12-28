package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class r extends C8.f.b {
    public r(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        F8.C0464q c0464q = (F8.C0464q) this.f514b;
        F8.C0464q c0464q2 = (F8.C0464q) this.f515c;
        F8.C0464q c0464q3 = (F8.C0464q) fVar.l();
        F8.C0464q c0464q4 = (F8.C0464q) fVar.m();
        F8.C0464q c0464q5 = (F8.C0464q) this.f516d[0];
        F8.C0464q c0464q6 = (F8.C0464q) fVar.n(0);
        int[] g10 = I8.e.g();
        int[] e9 = I8.e.e();
        int[] e10 = I8.e.e();
        int[] e11 = I8.e.e();
        boolean g11 = c0464q5.g();
        if (g11) {
            iArr = c0464q3.f841g;
            iArr2 = c0464q4.f841g;
        } else {
            F8.AbstractC0462p.i(c0464q5.f841g, e10);
            F8.AbstractC0462p.d(e10, c0464q3.f841g, e9);
            F8.AbstractC0462p.d(e10, c0464q5.f841g, e10);
            F8.AbstractC0462p.d(e10, c0464q4.f841g, e10);
            iArr = e9;
            iArr2 = e10;
        }
        boolean g12 = c0464q6.g();
        if (g12) {
            iArr3 = c0464q.f841g;
            iArr4 = c0464q2.f841g;
        } else {
            F8.AbstractC0462p.i(c0464q6.f841g, e11);
            F8.AbstractC0462p.d(e11, c0464q.f841g, g10);
            F8.AbstractC0462p.d(e11, c0464q6.f841g, e11);
            F8.AbstractC0462p.d(e11, c0464q2.f841g, e11);
            iArr3 = g10;
            iArr4 = e11;
        }
        int[] e12 = I8.e.e();
        F8.AbstractC0462p.k(iArr3, iArr, e12);
        F8.AbstractC0462p.k(iArr4, iArr2, e9);
        if (I8.e.s(e12)) {
            return I8.e.s(e9) ? w() : g9.q();
        }
        F8.AbstractC0462p.i(e12, e10);
        int[] e13 = I8.e.e();
        F8.AbstractC0462p.d(e10, e12, e13);
        F8.AbstractC0462p.d(e10, iArr3, e10);
        F8.AbstractC0462p.f(e13, e13);
        I8.e.v(iArr4, e13, g10);
        F8.AbstractC0462p.h(I8.e.b(e10, e10, e13), e13);
        F8.C0464q c0464q7 = new F8.C0464q(e11);
        F8.AbstractC0462p.i(e9, c0464q7.f841g);
        int[] iArr5 = c0464q7.f841g;
        F8.AbstractC0462p.k(iArr5, e13, iArr5);
        F8.C0464q c0464q8 = new F8.C0464q(e13);
        F8.AbstractC0462p.k(e10, c0464q7.f841g, c0464q8.f841g);
        F8.AbstractC0462p.e(c0464q8.f841g, e9, g10);
        F8.AbstractC0462p.g(g10, c0464q8.f841g);
        F8.C0464q c0464q9 = new F8.C0464q(e12);
        if (!g11) {
            int[] iArr6 = c0464q9.f841g;
            F8.AbstractC0462p.d(iArr6, c0464q5.f841g, iArr6);
        }
        if (!g12) {
            int[] iArr7 = c0464q9.f841g;
            F8.AbstractC0462p.d(iArr7, c0464q6.f841g, iArr7);
        }
        return new F8.r(g9, c0464q7, c0464q8, new C8.d[]{c0464q9}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.r(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.C0464q c0464q = (F8.C0464q) this.f515c;
        if (c0464q.h()) {
            return g9.q();
        }
        F8.C0464q c0464q2 = (F8.C0464q) this.f514b;
        F8.C0464q c0464q3 = (F8.C0464q) this.f516d[0];
        int[] e9 = I8.e.e();
        F8.AbstractC0462p.i(c0464q.f841g, e9);
        int[] e10 = I8.e.e();
        F8.AbstractC0462p.i(e9, e10);
        int[] e11 = I8.e.e();
        F8.AbstractC0462p.i(c0464q2.f841g, e11);
        F8.AbstractC0462p.h(I8.e.b(e11, e11, e11), e11);
        F8.AbstractC0462p.d(e9, c0464q2.f841g, e9);
        F8.AbstractC0462p.h(I8.m.F(6, e9, 2, 0), e9);
        int[] e12 = I8.e.e();
        F8.AbstractC0462p.h(I8.m.G(6, e10, 3, 0, e12), e12);
        F8.C0464q c0464q4 = new F8.C0464q(e10);
        F8.AbstractC0462p.i(e11, c0464q4.f841g);
        int[] iArr = c0464q4.f841g;
        F8.AbstractC0462p.k(iArr, e9, iArr);
        int[] iArr2 = c0464q4.f841g;
        F8.AbstractC0462p.k(iArr2, e9, iArr2);
        F8.C0464q c0464q5 = new F8.C0464q(e9);
        F8.AbstractC0462p.k(e9, c0464q4.f841g, c0464q5.f841g);
        int[] iArr3 = c0464q5.f841g;
        F8.AbstractC0462p.d(iArr3, e11, iArr3);
        int[] iArr4 = c0464q5.f841g;
        F8.AbstractC0462p.k(iArr4, e12, iArr4);
        F8.C0464q c0464q6 = new F8.C0464q(e11);
        F8.AbstractC0462p.l(c0464q.f841g, c0464q6.f841g);
        if (!c0464q3.g()) {
            int[] iArr5 = c0464q6.f841g;
            F8.AbstractC0462p.d(iArr5, c0464q3.f841g, iArr5);
        }
        return new F8.r(g9, c0464q4, c0464q5, new C8.d[]{c0464q6}, this.f517e);
    }

    public r(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    r(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
