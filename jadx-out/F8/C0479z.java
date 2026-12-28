package F8;

/* renamed from: F8.z, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0479z extends C8.f.b {
    public C0479z(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        F8.C0478y c0478y = (F8.C0478y) this.f514b;
        F8.C0478y c0478y2 = (F8.C0478y) this.f515c;
        F8.C0478y c0478y3 = (F8.C0478y) fVar.l();
        F8.C0478y c0478y4 = (F8.C0478y) fVar.m();
        F8.C0478y c0478y5 = (F8.C0478y) this.f516d[0];
        F8.C0478y c0478y6 = (F8.C0478y) fVar.n(0);
        int[] e9 = I8.f.e();
        int[] d9 = I8.f.d();
        int[] d10 = I8.f.d();
        int[] d11 = I8.f.d();
        boolean g10 = c0478y5.g();
        if (g10) {
            iArr = c0478y3.f861g;
            iArr2 = c0478y4.f861g;
        } else {
            F8.AbstractC0477x.i(c0478y5.f861g, d10);
            F8.AbstractC0477x.d(d10, c0478y3.f861g, d9);
            F8.AbstractC0477x.d(d10, c0478y5.f861g, d10);
            F8.AbstractC0477x.d(d10, c0478y4.f861g, d10);
            iArr = d9;
            iArr2 = d10;
        }
        boolean g11 = c0478y6.g();
        if (g11) {
            iArr3 = c0478y.f861g;
            iArr4 = c0478y2.f861g;
        } else {
            F8.AbstractC0477x.i(c0478y6.f861g, d11);
            F8.AbstractC0477x.d(d11, c0478y.f861g, e9);
            F8.AbstractC0477x.d(d11, c0478y6.f861g, d11);
            F8.AbstractC0477x.d(d11, c0478y2.f861g, d11);
            iArr3 = e9;
            iArr4 = d11;
        }
        int[] d12 = I8.f.d();
        F8.AbstractC0477x.k(iArr3, iArr, d12);
        F8.AbstractC0477x.k(iArr4, iArr2, d9);
        if (I8.f.k(d12)) {
            return I8.f.k(d9) ? w() : g9.q();
        }
        F8.AbstractC0477x.i(d12, d10);
        int[] d13 = I8.f.d();
        F8.AbstractC0477x.d(d10, d12, d13);
        F8.AbstractC0477x.d(d10, iArr3, d10);
        F8.AbstractC0477x.f(d13, d13);
        I8.f.l(iArr4, d13, e9);
        F8.AbstractC0477x.h(I8.f.b(d10, d10, d13), d13);
        F8.C0478y c0478y7 = new F8.C0478y(d11);
        F8.AbstractC0477x.i(d9, c0478y7.f861g);
        int[] iArr5 = c0478y7.f861g;
        F8.AbstractC0477x.k(iArr5, d13, iArr5);
        F8.C0478y c0478y8 = new F8.C0478y(d13);
        F8.AbstractC0477x.k(d10, c0478y7.f861g, c0478y8.f861g);
        F8.AbstractC0477x.e(c0478y8.f861g, d9, e9);
        F8.AbstractC0477x.g(e9, c0478y8.f861g);
        F8.C0478y c0478y9 = new F8.C0478y(d12);
        if (!g10) {
            int[] iArr6 = c0478y9.f861g;
            F8.AbstractC0477x.d(iArr6, c0478y5.f861g, iArr6);
        }
        if (!g11) {
            int[] iArr7 = c0478y9.f861g;
            F8.AbstractC0477x.d(iArr7, c0478y6.f861g, iArr7);
        }
        return new F8.C0479z(g9, c0478y7, c0478y8, new C8.d[]{c0478y9}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.C0479z(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.C0478y c0478y = (F8.C0478y) this.f515c;
        if (c0478y.h()) {
            return g9.q();
        }
        F8.C0478y c0478y2 = (F8.C0478y) this.f514b;
        F8.C0478y c0478y3 = (F8.C0478y) this.f516d[0];
        int[] d9 = I8.f.d();
        F8.AbstractC0477x.i(c0478y.f861g, d9);
        int[] d10 = I8.f.d();
        F8.AbstractC0477x.i(d9, d10);
        int[] d11 = I8.f.d();
        F8.AbstractC0477x.i(c0478y2.f861g, d11);
        F8.AbstractC0477x.h(I8.f.b(d11, d11, d11), d11);
        F8.AbstractC0477x.d(d9, c0478y2.f861g, d9);
        F8.AbstractC0477x.h(I8.m.F(7, d9, 2, 0), d9);
        int[] d12 = I8.f.d();
        F8.AbstractC0477x.h(I8.m.G(7, d10, 3, 0, d12), d12);
        F8.C0478y c0478y4 = new F8.C0478y(d10);
        F8.AbstractC0477x.i(d11, c0478y4.f861g);
        int[] iArr = c0478y4.f861g;
        F8.AbstractC0477x.k(iArr, d9, iArr);
        int[] iArr2 = c0478y4.f861g;
        F8.AbstractC0477x.k(iArr2, d9, iArr2);
        F8.C0478y c0478y5 = new F8.C0478y(d9);
        F8.AbstractC0477x.k(d9, c0478y4.f861g, c0478y5.f861g);
        int[] iArr3 = c0478y5.f861g;
        F8.AbstractC0477x.d(iArr3, d11, iArr3);
        int[] iArr4 = c0478y5.f861g;
        F8.AbstractC0477x.k(iArr4, d12, iArr4);
        F8.C0478y c0478y6 = new F8.C0478y(d11);
        F8.AbstractC0477x.l(c0478y.f861g, c0478y6.f861g);
        if (!c0478y3.g()) {
            int[] iArr5 = c0478y6.f861g;
            F8.AbstractC0477x.d(iArr5, c0478y3.f861g, iArr5);
        }
        return new F8.C0479z(g9, c0478y4, c0478y5, new C8.d[]{c0478y6}, this.f517e);
    }

    public C0479z(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    C0479z(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
