package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class L extends C8.f.b {
    public L(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        F8.K k9 = (F8.K) this.f514b;
        F8.K k10 = (F8.K) this.f515c;
        F8.K k11 = (F8.K) fVar.l();
        F8.K k12 = (F8.K) fVar.m();
        F8.K k13 = (F8.K) this.f516d[0];
        F8.K k14 = (F8.K) fVar.n(0);
        int[] h9 = I8.g.h();
        int[] f9 = I8.g.f();
        int[] f10 = I8.g.f();
        int[] f11 = I8.g.f();
        boolean g10 = k13.g();
        if (g10) {
            iArr = k11.f778g;
            iArr2 = k12.f778g;
        } else {
            F8.J.j(k13.f778g, f10);
            F8.J.e(f10, k11.f778g, f9);
            F8.J.e(f10, k13.f778g, f10);
            F8.J.e(f10, k12.f778g, f10);
            iArr = f9;
            iArr2 = f10;
        }
        boolean g11 = k14.g();
        if (g11) {
            iArr3 = k9.f778g;
            iArr4 = k10.f778g;
        } else {
            F8.J.j(k14.f778g, f11);
            F8.J.e(f11, k9.f778g, h9);
            F8.J.e(f11, k14.f778g, f11);
            F8.J.e(f11, k10.f778g, f11);
            iArr3 = h9;
            iArr4 = f11;
        }
        int[] f12 = I8.g.f();
        F8.J.m(iArr3, iArr, f12);
        F8.J.m(iArr4, iArr2, f9);
        if (I8.g.t(f12)) {
            return I8.g.t(f9) ? w() : g9.q();
        }
        F8.J.j(f12, f10);
        int[] f13 = I8.g.f();
        F8.J.e(f10, f12, f13);
        F8.J.e(f10, iArr3, f10);
        F8.J.g(f13, f13);
        I8.g.w(iArr4, f13, h9);
        F8.J.i(I8.g.b(f10, f10, f13), f13);
        F8.K k15 = new F8.K(f11);
        F8.J.j(f9, k15.f778g);
        int[] iArr5 = k15.f778g;
        F8.J.m(iArr5, f13, iArr5);
        F8.K k16 = new F8.K(f13);
        F8.J.m(f10, k15.f778g, k16.f778g);
        F8.J.f(k16.f778g, f9, h9);
        F8.J.h(h9, k16.f778g);
        F8.K k17 = new F8.K(f12);
        if (!g10) {
            int[] iArr6 = k17.f778g;
            F8.J.e(iArr6, k13.f778g, iArr6);
        }
        if (!g11) {
            int[] iArr7 = k17.f778g;
            F8.J.e(iArr7, k14.f778g, iArr7);
        }
        return new F8.L(g9, k15, k16, new C8.d[]{k17}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.L(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.K k9 = (F8.K) this.f515c;
        if (k9.h()) {
            return g9.q();
        }
        F8.K k10 = (F8.K) this.f514b;
        F8.K k11 = (F8.K) this.f516d[0];
        int[] f9 = I8.g.f();
        int[] f10 = I8.g.f();
        int[] f11 = I8.g.f();
        F8.J.j(k9.f778g, f11);
        int[] f12 = I8.g.f();
        F8.J.j(f11, f12);
        boolean g10 = k11.g();
        int[] iArr = k11.f778g;
        if (!g10) {
            F8.J.j(iArr, f10);
            iArr = f10;
        }
        F8.J.m(k10.f778g, iArr, f9);
        F8.J.a(k10.f778g, iArr, f10);
        F8.J.e(f10, f9, f10);
        F8.J.i(I8.g.b(f10, f10, f10), f10);
        F8.J.e(f11, k10.f778g, f11);
        F8.J.i(I8.m.F(8, f11, 2, 0), f11);
        F8.J.i(I8.m.G(8, f12, 3, 0, f9), f9);
        F8.K k12 = new F8.K(f12);
        F8.J.j(f10, k12.f778g);
        int[] iArr2 = k12.f778g;
        F8.J.m(iArr2, f11, iArr2);
        int[] iArr3 = k12.f778g;
        F8.J.m(iArr3, f11, iArr3);
        F8.K k13 = new F8.K(f11);
        F8.J.m(f11, k12.f778g, k13.f778g);
        int[] iArr4 = k13.f778g;
        F8.J.e(iArr4, f10, iArr4);
        int[] iArr5 = k13.f778g;
        F8.J.m(iArr5, f9, iArr5);
        F8.K k14 = new F8.K(f10);
        F8.J.n(k9.f778g, k14.f778g);
        if (!g10) {
            int[] iArr6 = k14.f778g;
            F8.J.e(iArr6, k11.f778g, iArr6);
        }
        return new F8.L(g9, k12, k13, new C8.d[]{k14}, this.f517e);
    }

    public L(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    L(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
