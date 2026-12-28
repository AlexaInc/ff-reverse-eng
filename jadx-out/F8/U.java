package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class U extends C8.f.b {
    public U(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        F8.T t9 = (F8.T) this.f514b;
        F8.T t10 = (F8.T) this.f515c;
        F8.T t11 = (F8.T) fVar.l();
        F8.T t12 = (F8.T) fVar.m();
        F8.T t13 = (F8.T) this.f516d[0];
        F8.T t14 = (F8.T) fVar.n(0);
        int[] i9 = I8.m.i(17);
        int[] i10 = I8.m.i(17);
        int[] i11 = I8.m.i(17);
        int[] i12 = I8.m.i(17);
        boolean g10 = t13.g();
        if (g10) {
            iArr = t11.f795g;
            iArr2 = t12.f795g;
        } else {
            F8.S.j(t13.f795g, i11);
            F8.S.f(i11, t11.f795g, i10);
            F8.S.f(i11, t13.f795g, i11);
            F8.S.f(i11, t12.f795g, i11);
            iArr = i10;
            iArr2 = i11;
        }
        boolean g11 = t14.g();
        if (g11) {
            iArr3 = t9.f795g;
            iArr4 = t10.f795g;
            c9 = 0;
        } else {
            c9 = 0;
            F8.S.j(t14.f795g, i12);
            F8.S.f(i12, t9.f795g, i9);
            F8.S.f(i12, t14.f795g, i12);
            F8.S.f(i12, t10.f795g, i12);
            iArr3 = i9;
            iArr4 = i12;
        }
        int[] i13 = I8.m.i(17);
        F8.S.l(iArr3, iArr, i13);
        F8.S.l(iArr4, iArr2, i10);
        if (I8.m.v(17, i13)) {
            return I8.m.v(17, i10) ? w() : g9.q();
        }
        F8.S.j(i13, i11);
        int[] i14 = I8.m.i(17);
        F8.S.f(i11, i13, i14);
        F8.S.f(i11, iArr3, i11);
        F8.S.f(iArr4, i14, i9);
        F8.T t15 = new F8.T(i12);
        F8.S.j(i10, t15.f795g);
        int[] iArr5 = t15.f795g;
        F8.S.a(iArr5, i14, iArr5);
        int[] iArr6 = t15.f795g;
        F8.S.l(iArr6, i11, iArr6);
        int[] iArr7 = t15.f795g;
        F8.S.l(iArr7, i11, iArr7);
        F8.T t16 = new F8.T(i14);
        F8.S.l(i11, t15.f795g, t16.f795g);
        F8.S.f(t16.f795g, i10, i10);
        F8.S.l(i10, i9, t16.f795g);
        F8.T t17 = new F8.T(i13);
        if (!g10) {
            int[] iArr8 = t17.f795g;
            F8.S.f(iArr8, t13.f795g, iArr8);
        }
        if (!g11) {
            int[] iArr9 = t17.f795g;
            F8.S.f(iArr9, t14.f795g, iArr9);
        }
        C8.d[] dVarArr = new C8.d[1];
        dVarArr[c9] = t17;
        return new F8.U(g9, t15, t16, dVarArr, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.U(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.T t9 = (F8.T) this.f515c;
        if (t9.h()) {
            return g9.q();
        }
        F8.T t10 = (F8.T) this.f514b;
        F8.T t11 = (F8.T) this.f516d[0];
        int[] i9 = I8.m.i(17);
        int[] i10 = I8.m.i(17);
        int[] i11 = I8.m.i(17);
        F8.S.j(t9.f795g, i11);
        int[] i12 = I8.m.i(17);
        F8.S.j(i11, i12);
        boolean g10 = t11.g();
        int[] iArr = t11.f795g;
        if (!g10) {
            F8.S.j(iArr, i10);
            iArr = i10;
        }
        F8.S.l(t10.f795g, iArr, i9);
        F8.S.a(t10.f795g, iArr, i10);
        F8.S.f(i10, i9, i10);
        I8.m.c(17, i10, i10, i10);
        F8.S.i(i10);
        F8.S.f(i11, t10.f795g, i11);
        I8.m.F(17, i11, 2, 0);
        F8.S.i(i11);
        I8.m.G(17, i12, 3, 0, i9);
        F8.S.i(i9);
        F8.T t12 = new F8.T(i12);
        F8.S.j(i10, t12.f795g);
        int[] iArr2 = t12.f795g;
        F8.S.l(iArr2, i11, iArr2);
        int[] iArr3 = t12.f795g;
        F8.S.l(iArr3, i11, iArr3);
        F8.T t13 = new F8.T(i11);
        F8.S.l(i11, t12.f795g, t13.f795g);
        int[] iArr4 = t13.f795g;
        F8.S.f(iArr4, i10, iArr4);
        int[] iArr5 = t13.f795g;
        F8.S.l(iArr5, i9, iArr5);
        F8.T t14 = new F8.T(i10);
        F8.S.m(t9.f795g, t14.f795g);
        if (!g10) {
            int[] iArr6 = t14.f795g;
            F8.S.f(iArr6, t11.f795g, iArr6);
        }
        return new F8.U(g9, t12, t13, new C8.d[]{t14}, this.f517e);
    }

    public U(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    U(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
