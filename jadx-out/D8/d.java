package D8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class d extends C8.f.b {
    public d(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        D8.c cVar = (D8.c) this.f514b;
        D8.c cVar2 = (D8.c) this.f515c;
        D8.c cVar3 = (D8.c) this.f516d[0];
        D8.c cVar4 = (D8.c) fVar.l();
        D8.c cVar5 = (D8.c) fVar.m();
        D8.c cVar6 = (D8.c) fVar.n(0);
        int[] h9 = I8.g.h();
        int[] f9 = I8.g.f();
        int[] f10 = I8.g.f();
        int[] f11 = I8.g.f();
        boolean g10 = cVar3.g();
        if (g10) {
            iArr = cVar4.f573g;
            iArr2 = cVar5.f573g;
        } else {
            D8.b.j(cVar3.f573g, f10);
            D8.b.e(f10, cVar4.f573g, f9);
            D8.b.e(f10, cVar3.f573g, f10);
            D8.b.e(f10, cVar5.f573g, f10);
            iArr = f9;
            iArr2 = f10;
        }
        boolean g11 = cVar6.g();
        if (g11) {
            iArr3 = cVar.f573g;
            iArr4 = cVar2.f573g;
        } else {
            D8.b.j(cVar6.f573g, f11);
            D8.b.e(f11, cVar.f573g, h9);
            D8.b.e(f11, cVar6.f573g, f11);
            D8.b.e(f11, cVar2.f573g, f11);
            iArr3 = h9;
            iArr4 = f11;
        }
        int[] f12 = I8.g.f();
        D8.b.n(iArr3, iArr, f12);
        D8.b.n(iArr4, iArr2, f9);
        if (I8.g.t(f12)) {
            return I8.g.t(f9) ? w() : g9.q();
        }
        int[] f13 = I8.g.f();
        D8.b.j(f12, f13);
        int[] f14 = I8.g.f();
        D8.b.e(f13, f12, f14);
        D8.b.e(f13, iArr3, f10);
        D8.b.g(f14, f14);
        I8.g.w(iArr4, f14, h9);
        D8.b.i(I8.g.b(f10, f10, f14), f14);
        D8.c cVar7 = new D8.c(f11);
        D8.b.j(f9, cVar7.f573g);
        int[] iArr5 = cVar7.f573g;
        D8.b.n(iArr5, f14, iArr5);
        D8.c cVar8 = new D8.c(f14);
        D8.b.n(f10, cVar7.f573g, cVar8.f573g);
        D8.b.f(cVar8.f573g, f9, h9);
        D8.b.h(h9, cVar8.f573g);
        D8.c cVar9 = new D8.c(f12);
        if (!g10) {
            int[] iArr6 = cVar9.f573g;
            D8.b.e(iArr6, cVar3.f573g, iArr6);
        }
        if (!g11) {
            int[] iArr7 = cVar9.f573g;
            D8.b.e(iArr7, cVar6.f573g, iArr7);
        }
        if (!g10 || !g11) {
            f13 = null;
        }
        return new D8.d(g9, cVar7, cVar8, new C8.d[]{cVar9, x(cVar9, f13)}, this.f517e);
    }

    @Override // C8.f
    public C8.d n(int i9) {
        return i9 == 1 ? y() : super.n(i9);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new D8.d(g(), this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        return this.f515c.h() ? g().q() : z(true);
    }

    protected D8.c x(D8.c cVar, int[] iArr) {
        D8.c cVar2 = (D8.c) g().k();
        if (cVar.g()) {
            return cVar2;
        }
        D8.c cVar3 = new D8.c();
        if (iArr == null) {
            iArr = cVar3.f573g;
            D8.b.j(cVar.f573g, iArr);
        }
        D8.b.j(iArr, cVar3.f573g);
        int[] iArr2 = cVar3.f573g;
        D8.b.e(iArr2, cVar2.f573g, iArr2);
        return cVar3;
    }

    protected D8.c y() {
        C8.d[] dVarArr = this.f516d;
        D8.c cVar = (D8.c) dVarArr[1];
        if (cVar != null) {
            return cVar;
        }
        D8.c x9 = x((D8.c) dVarArr[0], null);
        dVarArr[1] = x9;
        return x9;
    }

    protected D8.d z(boolean z9) {
        D8.c cVar;
        D8.c cVar2 = (D8.c) this.f514b;
        D8.c cVar3 = (D8.c) this.f515c;
        D8.c cVar4 = (D8.c) this.f516d[0];
        D8.c y9 = y();
        int[] f9 = I8.g.f();
        D8.b.j(cVar2.f573g, f9);
        D8.b.i(I8.g.b(f9, f9, f9) + I8.g.d(y9.f573g, f9), f9);
        int[] f10 = I8.g.f();
        D8.b.o(cVar3.f573g, f10);
        int[] f11 = I8.g.f();
        D8.b.e(f10, cVar3.f573g, f11);
        int[] f12 = I8.g.f();
        D8.b.e(f11, cVar2.f573g, f12);
        D8.b.o(f12, f12);
        int[] f13 = I8.g.f();
        D8.b.j(f11, f13);
        D8.b.o(f13, f13);
        D8.c cVar5 = new D8.c(f11);
        D8.b.j(f9, cVar5.f573g);
        int[] iArr = cVar5.f573g;
        D8.b.n(iArr, f12, iArr);
        int[] iArr2 = cVar5.f573g;
        D8.b.n(iArr2, f12, iArr2);
        D8.c cVar6 = new D8.c(f12);
        D8.b.n(f12, cVar5.f573g, cVar6.f573g);
        int[] iArr3 = cVar6.f573g;
        D8.b.e(iArr3, f9, iArr3);
        int[] iArr4 = cVar6.f573g;
        D8.b.n(iArr4, f13, iArr4);
        D8.c cVar7 = new D8.c(f10);
        if (!I8.g.r(cVar4.f573g)) {
            int[] iArr5 = cVar7.f573g;
            D8.b.e(iArr5, cVar4.f573g, iArr5);
        }
        if (z9) {
            cVar = new D8.c(f13);
            int[] iArr6 = cVar.f573g;
            D8.b.e(iArr6, y9.f573g, iArr6);
            int[] iArr7 = cVar.f573g;
            D8.b.o(iArr7, iArr7);
        } else {
            cVar = null;
        }
        return new D8.d(g(), cVar5, cVar6, new C8.d[]{cVar7, cVar}, this.f517e);
    }

    public d(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    d(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
