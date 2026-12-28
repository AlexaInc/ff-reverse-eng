package F8;

/* renamed from: F8.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0458n extends C8.f.b {
    public C0458n(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        F8.C0456m c0456m = (F8.C0456m) this.f514b;
        F8.C0456m c0456m2 = (F8.C0456m) this.f515c;
        F8.C0456m c0456m3 = (F8.C0456m) fVar.l();
        F8.C0456m c0456m4 = (F8.C0456m) fVar.m();
        F8.C0456m c0456m5 = (F8.C0456m) this.f516d[0];
        F8.C0456m c0456m6 = (F8.C0456m) fVar.n(0);
        int[] d9 = I8.d.d();
        int[] c9 = I8.d.c();
        int[] c10 = I8.d.c();
        int[] c11 = I8.d.c();
        boolean g10 = c0456m5.g();
        if (g10) {
            iArr = c0456m3.f833g;
            iArr2 = c0456m4.f833g;
        } else {
            F8.AbstractC0454l.i(c0456m5.f833g, c10);
            F8.AbstractC0454l.d(c10, c0456m3.f833g, c9);
            F8.AbstractC0454l.d(c10, c0456m5.f833g, c10);
            F8.AbstractC0454l.d(c10, c0456m4.f833g, c10);
            iArr = c9;
            iArr2 = c10;
        }
        boolean g11 = c0456m6.g();
        if (g11) {
            iArr3 = c0456m.f833g;
            iArr4 = c0456m2.f833g;
        } else {
            F8.AbstractC0454l.i(c0456m6.f833g, c11);
            F8.AbstractC0454l.d(c11, c0456m.f833g, d9);
            F8.AbstractC0454l.d(c11, c0456m6.f833g, c11);
            F8.AbstractC0454l.d(c11, c0456m2.f833g, c11);
            iArr3 = d9;
            iArr4 = c11;
        }
        int[] c12 = I8.d.c();
        F8.AbstractC0454l.k(iArr3, iArr, c12);
        F8.AbstractC0454l.k(iArr4, iArr2, c9);
        if (I8.d.j(c12)) {
            return I8.d.j(c9) ? w() : g9.q();
        }
        F8.AbstractC0454l.i(c12, c10);
        int[] c13 = I8.d.c();
        F8.AbstractC0454l.d(c10, c12, c13);
        F8.AbstractC0454l.d(c10, iArr3, c10);
        F8.AbstractC0454l.f(c13, c13);
        I8.d.k(iArr4, c13, d9);
        F8.AbstractC0454l.h(I8.d.b(c10, c10, c13), c13);
        F8.C0456m c0456m7 = new F8.C0456m(c11);
        F8.AbstractC0454l.i(c9, c0456m7.f833g);
        int[] iArr5 = c0456m7.f833g;
        F8.AbstractC0454l.k(iArr5, c13, iArr5);
        F8.C0456m c0456m8 = new F8.C0456m(c13);
        F8.AbstractC0454l.k(c10, c0456m7.f833g, c0456m8.f833g);
        F8.AbstractC0454l.e(c0456m8.f833g, c9, d9);
        F8.AbstractC0454l.g(d9, c0456m8.f833g);
        F8.C0456m c0456m9 = new F8.C0456m(c12);
        if (!g10) {
            int[] iArr6 = c0456m9.f833g;
            F8.AbstractC0454l.d(iArr6, c0456m5.f833g, iArr6);
        }
        if (!g11) {
            int[] iArr7 = c0456m9.f833g;
            F8.AbstractC0454l.d(iArr7, c0456m6.f833g, iArr7);
        }
        return new F8.C0458n(g9, c0456m7, c0456m8, new C8.d[]{c0456m9}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.C0458n(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.C0456m c0456m = (F8.C0456m) this.f515c;
        if (c0456m.h()) {
            return g9.q();
        }
        F8.C0456m c0456m2 = (F8.C0456m) this.f514b;
        F8.C0456m c0456m3 = (F8.C0456m) this.f516d[0];
        int[] c9 = I8.d.c();
        int[] c10 = I8.d.c();
        int[] c11 = I8.d.c();
        F8.AbstractC0454l.i(c0456m.f833g, c11);
        int[] c12 = I8.d.c();
        F8.AbstractC0454l.i(c11, c12);
        boolean g10 = c0456m3.g();
        int[] iArr = c0456m3.f833g;
        if (!g10) {
            F8.AbstractC0454l.i(iArr, c10);
            iArr = c10;
        }
        F8.AbstractC0454l.k(c0456m2.f833g, iArr, c9);
        F8.AbstractC0454l.a(c0456m2.f833g, iArr, c10);
        F8.AbstractC0454l.d(c10, c9, c10);
        F8.AbstractC0454l.h(I8.d.b(c10, c10, c10), c10);
        F8.AbstractC0454l.d(c11, c0456m2.f833g, c11);
        F8.AbstractC0454l.h(I8.m.F(5, c11, 2, 0), c11);
        F8.AbstractC0454l.h(I8.m.G(5, c12, 3, 0, c9), c9);
        F8.C0456m c0456m4 = new F8.C0456m(c12);
        F8.AbstractC0454l.i(c10, c0456m4.f833g);
        int[] iArr2 = c0456m4.f833g;
        F8.AbstractC0454l.k(iArr2, c11, iArr2);
        int[] iArr3 = c0456m4.f833g;
        F8.AbstractC0454l.k(iArr3, c11, iArr3);
        F8.C0456m c0456m5 = new F8.C0456m(c11);
        F8.AbstractC0454l.k(c11, c0456m4.f833g, c0456m5.f833g);
        int[] iArr4 = c0456m5.f833g;
        F8.AbstractC0454l.d(iArr4, c10, iArr4);
        int[] iArr5 = c0456m5.f833g;
        F8.AbstractC0454l.k(iArr5, c9, iArr5);
        F8.C0456m c0456m6 = new F8.C0456m(c10);
        F8.AbstractC0454l.l(c0456m.f833g, c0456m6.f833g);
        if (!g10) {
            int[] iArr6 = c0456m6.f833g;
            F8.AbstractC0454l.d(iArr6, c0456m3.f833g, iArr6);
        }
        return new F8.C0458n(g9, c0456m4, c0456m5, new C8.d[]{c0456m6}, this.f517e);
    }

    public C0458n(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    C0458n(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
