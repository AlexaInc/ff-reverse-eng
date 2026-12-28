package E8;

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
        E8.c cVar = (E8.c) this.f514b;
        E8.c cVar2 = (E8.c) this.f515c;
        E8.c cVar3 = (E8.c) fVar.l();
        E8.c cVar4 = (E8.c) fVar.m();
        E8.c cVar5 = (E8.c) this.f516d[0];
        E8.c cVar6 = (E8.c) fVar.n(0);
        int[] h9 = I8.g.h();
        int[] f9 = I8.g.f();
        int[] f10 = I8.g.f();
        int[] f11 = I8.g.f();
        boolean g10 = cVar5.g();
        if (g10) {
            iArr = cVar3.f623g;
            iArr2 = cVar4.f623g;
        } else {
            E8.b.j(cVar5.f623g, f10);
            E8.b.e(f10, cVar3.f623g, f9);
            E8.b.e(f10, cVar5.f623g, f10);
            E8.b.e(f10, cVar4.f623g, f10);
            iArr = f9;
            iArr2 = f10;
        }
        boolean g11 = cVar6.g();
        if (g11) {
            iArr3 = cVar.f623g;
            iArr4 = cVar2.f623g;
        } else {
            E8.b.j(cVar6.f623g, f11);
            E8.b.e(f11, cVar.f623g, h9);
            E8.b.e(f11, cVar6.f623g, f11);
            E8.b.e(f11, cVar2.f623g, f11);
            iArr3 = h9;
            iArr4 = f11;
        }
        int[] f12 = I8.g.f();
        E8.b.m(iArr3, iArr, f12);
        E8.b.m(iArr4, iArr2, f9);
        if (I8.g.t(f12)) {
            return I8.g.t(f9) ? w() : g9.q();
        }
        E8.b.j(f12, f10);
        int[] f13 = I8.g.f();
        E8.b.e(f10, f12, f13);
        E8.b.e(f10, iArr3, f10);
        E8.b.g(f13, f13);
        I8.g.w(iArr4, f13, h9);
        E8.b.i(I8.g.b(f10, f10, f13), f13);
        E8.c cVar7 = new E8.c(f11);
        E8.b.j(f9, cVar7.f623g);
        int[] iArr5 = cVar7.f623g;
        E8.b.m(iArr5, f13, iArr5);
        E8.c cVar8 = new E8.c(f13);
        E8.b.m(f10, cVar7.f623g, cVar8.f623g);
        E8.b.f(cVar8.f623g, f9, h9);
        E8.b.h(h9, cVar8.f623g);
        E8.c cVar9 = new E8.c(f12);
        if (!g10) {
            int[] iArr6 = cVar9.f623g;
            E8.b.e(iArr6, cVar5.f623g, iArr6);
        }
        if (!g11) {
            int[] iArr7 = cVar9.f623g;
            E8.b.e(iArr7, cVar6.f623g, iArr7);
        }
        return new E8.d(g9, cVar7, cVar8, new C8.d[]{cVar9}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new E8.d(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        E8.c cVar = (E8.c) this.f515c;
        if (cVar.h()) {
            return g9.q();
        }
        E8.c cVar2 = (E8.c) this.f514b;
        E8.c cVar3 = (E8.c) this.f516d[0];
        int[] f9 = I8.g.f();
        int[] f10 = I8.g.f();
        int[] f11 = I8.g.f();
        E8.b.j(cVar.f623g, f11);
        int[] f12 = I8.g.f();
        E8.b.j(f11, f12);
        boolean g10 = cVar3.g();
        int[] iArr = cVar3.f623g;
        if (!g10) {
            E8.b.j(iArr, f10);
            iArr = f10;
        }
        E8.b.m(cVar2.f623g, iArr, f9);
        E8.b.a(cVar2.f623g, iArr, f10);
        E8.b.e(f10, f9, f10);
        E8.b.i(I8.g.b(f10, f10, f10), f10);
        E8.b.e(f11, cVar2.f623g, f11);
        E8.b.i(I8.m.F(8, f11, 2, 0), f11);
        E8.b.i(I8.m.G(8, f12, 3, 0, f9), f9);
        E8.c cVar4 = new E8.c(f12);
        E8.b.j(f10, cVar4.f623g);
        int[] iArr2 = cVar4.f623g;
        E8.b.m(iArr2, f11, iArr2);
        int[] iArr3 = cVar4.f623g;
        E8.b.m(iArr3, f11, iArr3);
        E8.c cVar5 = new E8.c(f11);
        E8.b.m(f11, cVar4.f623g, cVar5.f623g);
        int[] iArr4 = cVar5.f623g;
        E8.b.e(iArr4, f10, iArr4);
        int[] iArr5 = cVar5.f623g;
        E8.b.m(iArr5, f9, iArr5);
        E8.c cVar6 = new E8.c(f10);
        E8.b.n(cVar.f623g, cVar6.f623g);
        if (!g10) {
            int[] iArr6 = cVar6.f623g;
            E8.b.e(iArr6, cVar3.f623g, iArr6);
        }
        return new E8.d(g9, cVar4, cVar5, new C8.d[]{cVar6}, this.f517e);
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
