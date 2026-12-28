package F8;

/* renamed from: F8.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0473v extends C8.f.b {
    public C0473v(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        F8.C0471u c0471u = (F8.C0471u) this.f514b;
        F8.C0471u c0471u2 = (F8.C0471u) this.f515c;
        F8.C0471u c0471u3 = (F8.C0471u) fVar.l();
        F8.C0471u c0471u4 = (F8.C0471u) fVar.m();
        F8.C0471u c0471u5 = (F8.C0471u) this.f516d[0];
        F8.C0471u c0471u6 = (F8.C0471u) fVar.n(0);
        int[] g10 = I8.e.g();
        int[] e9 = I8.e.e();
        int[] e10 = I8.e.e();
        int[] e11 = I8.e.e();
        boolean g11 = c0471u5.g();
        if (g11) {
            iArr = c0471u3.f851g;
            iArr2 = c0471u4.f851g;
        } else {
            F8.AbstractC0469t.j(c0471u5.f851g, e10);
            F8.AbstractC0469t.e(e10, c0471u3.f851g, e9);
            F8.AbstractC0469t.e(e10, c0471u5.f851g, e10);
            F8.AbstractC0469t.e(e10, c0471u4.f851g, e10);
            iArr = e9;
            iArr2 = e10;
        }
        boolean g12 = c0471u6.g();
        if (g12) {
            iArr3 = c0471u.f851g;
            iArr4 = c0471u2.f851g;
        } else {
            F8.AbstractC0469t.j(c0471u6.f851g, e11);
            F8.AbstractC0469t.e(e11, c0471u.f851g, g10);
            F8.AbstractC0469t.e(e11, c0471u6.f851g, e11);
            F8.AbstractC0469t.e(e11, c0471u2.f851g, e11);
            iArr3 = g10;
            iArr4 = e11;
        }
        int[] e12 = I8.e.e();
        F8.AbstractC0469t.m(iArr3, iArr, e12);
        F8.AbstractC0469t.m(iArr4, iArr2, e9);
        if (I8.e.s(e12)) {
            return I8.e.s(e9) ? w() : g9.q();
        }
        F8.AbstractC0469t.j(e12, e10);
        int[] e13 = I8.e.e();
        F8.AbstractC0469t.e(e10, e12, e13);
        F8.AbstractC0469t.e(e10, iArr3, e10);
        F8.AbstractC0469t.g(e13, e13);
        I8.e.v(iArr4, e13, g10);
        F8.AbstractC0469t.i(I8.e.b(e10, e10, e13), e13);
        F8.C0471u c0471u7 = new F8.C0471u(e11);
        F8.AbstractC0469t.j(e9, c0471u7.f851g);
        int[] iArr5 = c0471u7.f851g;
        F8.AbstractC0469t.m(iArr5, e13, iArr5);
        F8.C0471u c0471u8 = new F8.C0471u(e13);
        F8.AbstractC0469t.m(e10, c0471u7.f851g, c0471u8.f851g);
        F8.AbstractC0469t.f(c0471u8.f851g, e9, g10);
        F8.AbstractC0469t.h(g10, c0471u8.f851g);
        F8.C0471u c0471u9 = new F8.C0471u(e12);
        if (!g11) {
            int[] iArr6 = c0471u9.f851g;
            F8.AbstractC0469t.e(iArr6, c0471u5.f851g, iArr6);
        }
        if (!g12) {
            int[] iArr7 = c0471u9.f851g;
            F8.AbstractC0469t.e(iArr7, c0471u6.f851g, iArr7);
        }
        return new F8.C0473v(g9, c0471u7, c0471u8, new C8.d[]{c0471u9}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.C0473v(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.C0471u c0471u = (F8.C0471u) this.f515c;
        if (c0471u.h()) {
            return g9.q();
        }
        F8.C0471u c0471u2 = (F8.C0471u) this.f514b;
        F8.C0471u c0471u3 = (F8.C0471u) this.f516d[0];
        int[] e9 = I8.e.e();
        int[] e10 = I8.e.e();
        int[] e11 = I8.e.e();
        F8.AbstractC0469t.j(c0471u.f851g, e11);
        int[] e12 = I8.e.e();
        F8.AbstractC0469t.j(e11, e12);
        boolean g10 = c0471u3.g();
        int[] iArr = c0471u3.f851g;
        if (!g10) {
            F8.AbstractC0469t.j(iArr, e10);
            iArr = e10;
        }
        F8.AbstractC0469t.m(c0471u2.f851g, iArr, e9);
        F8.AbstractC0469t.a(c0471u2.f851g, iArr, e10);
        F8.AbstractC0469t.e(e10, e9, e10);
        F8.AbstractC0469t.i(I8.e.b(e10, e10, e10), e10);
        F8.AbstractC0469t.e(e11, c0471u2.f851g, e11);
        F8.AbstractC0469t.i(I8.m.F(6, e11, 2, 0), e11);
        F8.AbstractC0469t.i(I8.m.G(6, e12, 3, 0, e9), e9);
        F8.C0471u c0471u4 = new F8.C0471u(e12);
        F8.AbstractC0469t.j(e10, c0471u4.f851g);
        int[] iArr2 = c0471u4.f851g;
        F8.AbstractC0469t.m(iArr2, e11, iArr2);
        int[] iArr3 = c0471u4.f851g;
        F8.AbstractC0469t.m(iArr3, e11, iArr3);
        F8.C0471u c0471u5 = new F8.C0471u(e11);
        F8.AbstractC0469t.m(e11, c0471u4.f851g, c0471u5.f851g);
        int[] iArr4 = c0471u5.f851g;
        F8.AbstractC0469t.e(iArr4, e10, iArr4);
        int[] iArr5 = c0471u5.f851g;
        F8.AbstractC0469t.m(iArr5, e9, iArr5);
        F8.C0471u c0471u6 = new F8.C0471u(e10);
        F8.AbstractC0469t.n(c0471u.f851g, c0471u6.f851g);
        if (!g10) {
            int[] iArr6 = c0471u6.f851g;
            F8.AbstractC0469t.e(iArr6, c0471u3.f851g, iArr6);
        }
        return new F8.C0473v(g9, c0471u4, c0471u5, new C8.d[]{c0471u6}, this.f517e);
    }

    public C0473v(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    C0473v(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
