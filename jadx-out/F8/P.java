package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class P extends C8.f.b {
    public P(C8.c cVar, C8.d dVar, C8.d dVar2) {
        this(cVar, dVar, dVar2, false);
    }

    @Override // C8.f
    public C8.f a(C8.f fVar) {
        int[] iArr;
        int[] iArr2;
        char c9;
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
        F8.O o9 = (F8.O) this.f514b;
        F8.O o10 = (F8.O) this.f515c;
        F8.O o11 = (F8.O) fVar.l();
        F8.O o12 = (F8.O) fVar.m();
        F8.O o13 = (F8.O) this.f516d[0];
        F8.O o14 = (F8.O) fVar.n(0);
        int[] i9 = I8.m.i(24);
        int[] i10 = I8.m.i(24);
        int[] i11 = I8.m.i(12);
        int[] i12 = I8.m.i(12);
        boolean g10 = o13.g();
        if (g10) {
            iArr = o11.f787g;
            iArr2 = o12.f787g;
        } else {
            F8.N.j(o13.f787g, i11);
            F8.N.f(i11, o11.f787g, i10);
            F8.N.f(i11, o13.f787g, i11);
            F8.N.f(i11, o12.f787g, i11);
            iArr = i10;
            iArr2 = i11;
        }
        boolean g11 = o14.g();
        if (g11) {
            iArr3 = o9.f787g;
            iArr4 = o10.f787g;
            c9 = 0;
        } else {
            c9 = 0;
            F8.N.j(o14.f787g, i12);
            F8.N.f(i12, o9.f787g, i9);
            F8.N.f(i12, o14.f787g, i12);
            F8.N.f(i12, o10.f787g, i12);
            iArr3 = i9;
            iArr4 = i12;
        }
        int[] i13 = I8.m.i(12);
        F8.N.m(iArr3, iArr, i13);
        int[] i14 = I8.m.i(12);
        F8.N.m(iArr4, iArr2, i14);
        if (I8.m.v(12, i13)) {
            return I8.m.v(12, i14) ? w() : g9.q();
        }
        F8.N.j(i13, i11);
        int[] i15 = I8.m.i(12);
        F8.N.f(i11, i13, i15);
        F8.N.f(i11, iArr3, i11);
        F8.N.g(i15, i15);
        I8.i.a(iArr4, i15, i9);
        F8.N.i(I8.m.c(12, i11, i11, i15), i15);
        F8.O o15 = new F8.O(i12);
        F8.N.j(i14, o15.f787g);
        int[] iArr5 = o15.f787g;
        F8.N.m(iArr5, i15, iArr5);
        F8.O o16 = new F8.O(i15);
        F8.N.m(i11, o15.f787g, o16.f787g);
        I8.i.a(o16.f787g, i14, i10);
        F8.N.b(i9, i10, i9);
        F8.N.h(i9, o16.f787g);
        F8.O o17 = new F8.O(i13);
        if (!g10) {
            int[] iArr6 = o17.f787g;
            F8.N.f(iArr6, o13.f787g, iArr6);
        }
        if (!g11) {
            int[] iArr7 = o17.f787g;
            F8.N.f(iArr7, o14.f787g, iArr7);
        }
        C8.d[] dVarArr = new C8.d[1];
        dVarArr[c9] = o17;
        return new F8.P(g9, o15, o16, dVarArr, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.P(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.O o9 = (F8.O) this.f515c;
        if (o9.h()) {
            return g9.q();
        }
        F8.O o10 = (F8.O) this.f514b;
        F8.O o11 = (F8.O) this.f516d[0];
        int[] i9 = I8.m.i(12);
        int[] i10 = I8.m.i(12);
        int[] i11 = I8.m.i(12);
        F8.N.j(o9.f787g, i11);
        int[] i12 = I8.m.i(12);
        F8.N.j(i11, i12);
        boolean g10 = o11.g();
        int[] iArr = o11.f787g;
        if (!g10) {
            F8.N.j(iArr, i10);
            iArr = i10;
        }
        F8.N.m(o10.f787g, iArr, i9);
        F8.N.a(o10.f787g, iArr, i10);
        F8.N.f(i10, i9, i10);
        F8.N.i(I8.m.c(12, i10, i10, i10), i10);
        F8.N.f(i11, o10.f787g, i11);
        F8.N.i(I8.m.F(12, i11, 2, 0), i11);
        F8.N.i(I8.m.G(12, i12, 3, 0, i9), i9);
        F8.O o12 = new F8.O(i12);
        F8.N.j(i10, o12.f787g);
        int[] iArr2 = o12.f787g;
        F8.N.m(iArr2, i11, iArr2);
        int[] iArr3 = o12.f787g;
        F8.N.m(iArr3, i11, iArr3);
        F8.O o13 = new F8.O(i11);
        F8.N.m(i11, o12.f787g, o13.f787g);
        int[] iArr4 = o13.f787g;
        F8.N.f(iArr4, i10, iArr4);
        int[] iArr5 = o13.f787g;
        F8.N.m(iArr5, i9, iArr5);
        F8.O o14 = new F8.O(i10);
        F8.N.n(o9.f787g, o14.f787g);
        if (!g10) {
            int[] iArr6 = o14.f787g;
            F8.N.f(iArr6, o11.f787g, iArr6);
        }
        return new F8.P(g9, o12, o13, new C8.d[]{o14}, this.f517e);
    }

    public P(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    P(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
