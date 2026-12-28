package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class H extends C8.f.b {
    public H(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        F8.G g10 = (F8.G) this.f514b;
        F8.G g11 = (F8.G) this.f515c;
        F8.G g12 = (F8.G) fVar.l();
        F8.G g13 = (F8.G) fVar.m();
        F8.G g14 = (F8.G) this.f516d[0];
        F8.G g15 = (F8.G) fVar.n(0);
        int[] h9 = I8.g.h();
        int[] f9 = I8.g.f();
        int[] f10 = I8.g.f();
        int[] f11 = I8.g.f();
        boolean g16 = g14.g();
        if (g16) {
            iArr = g12.f769g;
            iArr2 = g13.f769g;
        } else {
            F8.F.i(g14.f769g, f10);
            F8.F.d(f10, g12.f769g, f9);
            F8.F.d(f10, g14.f769g, f10);
            F8.F.d(f10, g13.f769g, f10);
            iArr = f9;
            iArr2 = f10;
        }
        boolean g17 = g15.g();
        if (g17) {
            iArr3 = g10.f769g;
            iArr4 = g11.f769g;
        } else {
            F8.F.i(g15.f769g, f11);
            F8.F.d(f11, g10.f769g, h9);
            F8.F.d(f11, g15.f769g, f11);
            F8.F.d(f11, g11.f769g, f11);
            iArr3 = h9;
            iArr4 = f11;
        }
        int[] f12 = I8.g.f();
        F8.F.k(iArr3, iArr, f12);
        F8.F.k(iArr4, iArr2, f9);
        if (I8.g.t(f12)) {
            return I8.g.t(f9) ? w() : g9.q();
        }
        F8.F.i(f12, f10);
        int[] f13 = I8.g.f();
        F8.F.d(f10, f12, f13);
        F8.F.d(f10, iArr3, f10);
        F8.F.f(f13, f13);
        I8.g.w(iArr4, f13, h9);
        F8.F.h(I8.g.b(f10, f10, f13), f13);
        F8.G g18 = new F8.G(f11);
        F8.F.i(f9, g18.f769g);
        int[] iArr5 = g18.f769g;
        F8.F.k(iArr5, f13, iArr5);
        F8.G g19 = new F8.G(f13);
        F8.F.k(f10, g18.f769g, g19.f769g);
        F8.F.e(g19.f769g, f9, h9);
        F8.F.g(h9, g19.f769g);
        F8.G g20 = new F8.G(f12);
        if (!g16) {
            int[] iArr6 = g20.f769g;
            F8.F.d(iArr6, g14.f769g, iArr6);
        }
        if (!g17) {
            int[] iArr7 = g20.f769g;
            F8.F.d(iArr7, g15.f769g, iArr7);
        }
        return new F8.H(g9, g18, g19, new C8.d[]{g20}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.H(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.G g10 = (F8.G) this.f515c;
        if (g10.h()) {
            return g9.q();
        }
        F8.G g11 = (F8.G) this.f514b;
        F8.G g12 = (F8.G) this.f516d[0];
        int[] f9 = I8.g.f();
        F8.F.i(g10.f769g, f9);
        int[] f10 = I8.g.f();
        F8.F.i(f9, f10);
        int[] f11 = I8.g.f();
        F8.F.i(g11.f769g, f11);
        F8.F.h(I8.g.b(f11, f11, f11), f11);
        F8.F.d(f9, g11.f769g, f9);
        F8.F.h(I8.m.F(8, f9, 2, 0), f9);
        int[] f12 = I8.g.f();
        F8.F.h(I8.m.G(8, f10, 3, 0, f12), f12);
        F8.G g13 = new F8.G(f10);
        F8.F.i(f11, g13.f769g);
        int[] iArr = g13.f769g;
        F8.F.k(iArr, f9, iArr);
        int[] iArr2 = g13.f769g;
        F8.F.k(iArr2, f9, iArr2);
        F8.G g14 = new F8.G(f9);
        F8.F.k(f9, g13.f769g, g14.f769g);
        int[] iArr3 = g14.f769g;
        F8.F.d(iArr3, f11, iArr3);
        int[] iArr4 = g14.f769g;
        F8.F.k(iArr4, f12, iArr4);
        F8.G g15 = new F8.G(f11);
        F8.F.l(g10.f769g, g15.f769g);
        if (!g12.g()) {
            int[] iArr5 = g15.f769g;
            F8.F.d(iArr5, g12.f769g, iArr5);
        }
        return new F8.H(g9, g13, g14, new C8.d[]{g15}, this.f517e);
    }

    public H(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    H(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
