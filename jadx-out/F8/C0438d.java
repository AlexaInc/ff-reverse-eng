package F8;

/* renamed from: F8.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0438d extends C8.f.b {
    public C0438d(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        F8.C0436c c0436c = (F8.C0436c) this.f514b;
        F8.C0436c c0436c2 = (F8.C0436c) this.f515c;
        F8.C0436c c0436c3 = (F8.C0436c) fVar.l();
        F8.C0436c c0436c4 = (F8.C0436c) fVar.m();
        F8.C0436c c0436c5 = (F8.C0436c) this.f516d[0];
        F8.C0436c c0436c6 = (F8.C0436c) fVar.n(0);
        int[] e9 = I8.c.e();
        int[] c9 = I8.c.c();
        int[] c10 = I8.c.c();
        int[] c11 = I8.c.c();
        boolean g10 = c0436c5.g();
        if (g10) {
            iArr = c0436c3.f810g;
            iArr2 = c0436c4.f810g;
        } else {
            F8.AbstractC0434b.j(c0436c5.f810g, c10);
            F8.AbstractC0434b.e(c10, c0436c3.f810g, c9);
            F8.AbstractC0434b.e(c10, c0436c5.f810g, c10);
            F8.AbstractC0434b.e(c10, c0436c4.f810g, c10);
            iArr = c9;
            iArr2 = c10;
        }
        boolean g11 = c0436c6.g();
        if (g11) {
            iArr3 = c0436c.f810g;
            iArr4 = c0436c2.f810g;
        } else {
            F8.AbstractC0434b.j(c0436c6.f810g, c11);
            F8.AbstractC0434b.e(c11, c0436c.f810g, e9);
            F8.AbstractC0434b.e(c11, c0436c6.f810g, c11);
            F8.AbstractC0434b.e(c11, c0436c2.f810g, c11);
            iArr3 = e9;
            iArr4 = c11;
        }
        int[] c12 = I8.c.c();
        F8.AbstractC0434b.m(iArr3, iArr, c12);
        F8.AbstractC0434b.m(iArr4, iArr2, c9);
        if (I8.c.o(c12)) {
            return I8.c.o(c9) ? w() : g9.q();
        }
        F8.AbstractC0434b.j(c12, c10);
        int[] c13 = I8.c.c();
        F8.AbstractC0434b.e(c10, c12, c13);
        F8.AbstractC0434b.e(c10, iArr3, c10);
        F8.AbstractC0434b.g(c13, c13);
        I8.c.q(iArr4, c13, e9);
        F8.AbstractC0434b.i(I8.c.b(c10, c10, c13), c13);
        F8.C0436c c0436c7 = new F8.C0436c(c11);
        F8.AbstractC0434b.j(c9, c0436c7.f810g);
        int[] iArr5 = c0436c7.f810g;
        F8.AbstractC0434b.m(iArr5, c13, iArr5);
        F8.C0436c c0436c8 = new F8.C0436c(c13);
        F8.AbstractC0434b.m(c10, c0436c7.f810g, c0436c8.f810g);
        F8.AbstractC0434b.f(c0436c8.f810g, c9, e9);
        F8.AbstractC0434b.h(e9, c0436c8.f810g);
        F8.C0436c c0436c9 = new F8.C0436c(c12);
        if (!g10) {
            int[] iArr6 = c0436c9.f810g;
            F8.AbstractC0434b.e(iArr6, c0436c5.f810g, iArr6);
        }
        if (!g11) {
            int[] iArr7 = c0436c9.f810g;
            F8.AbstractC0434b.e(iArr7, c0436c6.f810g, iArr7);
        }
        return new F8.C0438d(g9, c0436c7, c0436c8, new C8.d[]{c0436c9}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.C0438d(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.C0436c c0436c = (F8.C0436c) this.f515c;
        if (c0436c.h()) {
            return g9.q();
        }
        F8.C0436c c0436c2 = (F8.C0436c) this.f514b;
        F8.C0436c c0436c3 = (F8.C0436c) this.f516d[0];
        int[] c9 = I8.c.c();
        int[] c10 = I8.c.c();
        int[] c11 = I8.c.c();
        F8.AbstractC0434b.j(c0436c.f810g, c11);
        int[] c12 = I8.c.c();
        F8.AbstractC0434b.j(c11, c12);
        boolean g10 = c0436c3.g();
        int[] iArr = c0436c3.f810g;
        if (!g10) {
            F8.AbstractC0434b.j(iArr, c10);
            iArr = c10;
        }
        F8.AbstractC0434b.m(c0436c2.f810g, iArr, c9);
        F8.AbstractC0434b.a(c0436c2.f810g, iArr, c10);
        F8.AbstractC0434b.e(c10, c9, c10);
        F8.AbstractC0434b.i(I8.c.b(c10, c10, c10), c10);
        F8.AbstractC0434b.e(c11, c0436c2.f810g, c11);
        F8.AbstractC0434b.i(I8.m.F(4, c11, 2, 0), c11);
        F8.AbstractC0434b.i(I8.m.G(4, c12, 3, 0, c9), c9);
        F8.C0436c c0436c4 = new F8.C0436c(c12);
        F8.AbstractC0434b.j(c10, c0436c4.f810g);
        int[] iArr2 = c0436c4.f810g;
        F8.AbstractC0434b.m(iArr2, c11, iArr2);
        int[] iArr3 = c0436c4.f810g;
        F8.AbstractC0434b.m(iArr3, c11, iArr3);
        F8.C0436c c0436c5 = new F8.C0436c(c11);
        F8.AbstractC0434b.m(c11, c0436c4.f810g, c0436c5.f810g);
        int[] iArr4 = c0436c5.f810g;
        F8.AbstractC0434b.e(iArr4, c10, iArr4);
        int[] iArr5 = c0436c5.f810g;
        F8.AbstractC0434b.m(iArr5, c9, iArr5);
        F8.C0436c c0436c6 = new F8.C0436c(c10);
        F8.AbstractC0434b.n(c0436c.f810g, c0436c6.f810g);
        if (!g10) {
            int[] iArr6 = c0436c6.f810g;
            F8.AbstractC0434b.e(iArr6, c0436c3.f810g, iArr6);
        }
        return new F8.C0438d(g9, c0436c4, c0436c5, new C8.d[]{c0436c6}, this.f517e);
    }

    public C0438d(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    C0438d(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
