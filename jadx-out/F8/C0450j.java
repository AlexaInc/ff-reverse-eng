package F8;

/* renamed from: F8.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0450j extends C8.f.b {
    public C0450j(C8.c cVar, C8.d dVar, C8.d dVar2) {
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
        F8.C0448i c0448i = (F8.C0448i) this.f514b;
        F8.C0448i c0448i2 = (F8.C0448i) this.f515c;
        F8.C0448i c0448i3 = (F8.C0448i) fVar.l();
        F8.C0448i c0448i4 = (F8.C0448i) fVar.m();
        F8.C0448i c0448i5 = (F8.C0448i) this.f516d[0];
        F8.C0448i c0448i6 = (F8.C0448i) fVar.n(0);
        int[] d9 = I8.d.d();
        int[] c9 = I8.d.c();
        int[] c10 = I8.d.c();
        int[] c11 = I8.d.c();
        boolean g10 = c0448i5.g();
        if (g10) {
            iArr = c0448i3.f823g;
            iArr2 = c0448i4.f823g;
        } else {
            F8.AbstractC0446h.i(c0448i5.f823g, c10);
            F8.AbstractC0446h.d(c10, c0448i3.f823g, c9);
            F8.AbstractC0446h.d(c10, c0448i5.f823g, c10);
            F8.AbstractC0446h.d(c10, c0448i4.f823g, c10);
            iArr = c9;
            iArr2 = c10;
        }
        boolean g11 = c0448i6.g();
        if (g11) {
            iArr3 = c0448i.f823g;
            iArr4 = c0448i2.f823g;
        } else {
            F8.AbstractC0446h.i(c0448i6.f823g, c11);
            F8.AbstractC0446h.d(c11, c0448i.f823g, d9);
            F8.AbstractC0446h.d(c11, c0448i6.f823g, c11);
            F8.AbstractC0446h.d(c11, c0448i2.f823g, c11);
            iArr3 = d9;
            iArr4 = c11;
        }
        int[] c12 = I8.d.c();
        F8.AbstractC0446h.k(iArr3, iArr, c12);
        F8.AbstractC0446h.k(iArr4, iArr2, c9);
        if (I8.d.j(c12)) {
            return I8.d.j(c9) ? w() : g9.q();
        }
        F8.AbstractC0446h.i(c12, c10);
        int[] c13 = I8.d.c();
        F8.AbstractC0446h.d(c10, c12, c13);
        F8.AbstractC0446h.d(c10, iArr3, c10);
        F8.AbstractC0446h.f(c13, c13);
        I8.d.k(iArr4, c13, d9);
        F8.AbstractC0446h.h(I8.d.b(c10, c10, c13), c13);
        F8.C0448i c0448i7 = new F8.C0448i(c11);
        F8.AbstractC0446h.i(c9, c0448i7.f823g);
        int[] iArr5 = c0448i7.f823g;
        F8.AbstractC0446h.k(iArr5, c13, iArr5);
        F8.C0448i c0448i8 = new F8.C0448i(c13);
        F8.AbstractC0446h.k(c10, c0448i7.f823g, c0448i8.f823g);
        F8.AbstractC0446h.e(c0448i8.f823g, c9, d9);
        F8.AbstractC0446h.g(d9, c0448i8.f823g);
        F8.C0448i c0448i9 = new F8.C0448i(c12);
        if (!g10) {
            int[] iArr6 = c0448i9.f823g;
            F8.AbstractC0446h.d(iArr6, c0448i5.f823g, iArr6);
        }
        if (!g11) {
            int[] iArr7 = c0448i9.f823g;
            F8.AbstractC0446h.d(iArr7, c0448i6.f823g, iArr7);
        }
        return new F8.C0450j(g9, c0448i7, c0448i8, new C8.d[]{c0448i9}, this.f517e);
    }

    @Override // C8.f
    public C8.f r() {
        return o() ? this : new F8.C0450j(this.f513a, this.f514b, this.f515c.l(), this.f516d, this.f517e);
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        F8.C0448i c0448i = (F8.C0448i) this.f515c;
        if (c0448i.h()) {
            return g9.q();
        }
        F8.C0448i c0448i2 = (F8.C0448i) this.f514b;
        F8.C0448i c0448i3 = (F8.C0448i) this.f516d[0];
        int[] c9 = I8.d.c();
        int[] c10 = I8.d.c();
        int[] c11 = I8.d.c();
        F8.AbstractC0446h.i(c0448i.f823g, c11);
        int[] c12 = I8.d.c();
        F8.AbstractC0446h.i(c11, c12);
        boolean g10 = c0448i3.g();
        int[] iArr = c0448i3.f823g;
        if (!g10) {
            F8.AbstractC0446h.i(iArr, c10);
            iArr = c10;
        }
        F8.AbstractC0446h.k(c0448i2.f823g, iArr, c9);
        F8.AbstractC0446h.a(c0448i2.f823g, iArr, c10);
        F8.AbstractC0446h.d(c10, c9, c10);
        F8.AbstractC0446h.h(I8.d.b(c10, c10, c10), c10);
        F8.AbstractC0446h.d(c11, c0448i2.f823g, c11);
        F8.AbstractC0446h.h(I8.m.F(5, c11, 2, 0), c11);
        F8.AbstractC0446h.h(I8.m.G(5, c12, 3, 0, c9), c9);
        F8.C0448i c0448i4 = new F8.C0448i(c12);
        F8.AbstractC0446h.i(c10, c0448i4.f823g);
        int[] iArr2 = c0448i4.f823g;
        F8.AbstractC0446h.k(iArr2, c11, iArr2);
        int[] iArr3 = c0448i4.f823g;
        F8.AbstractC0446h.k(iArr3, c11, iArr3);
        F8.C0448i c0448i5 = new F8.C0448i(c11);
        F8.AbstractC0446h.k(c11, c0448i4.f823g, c0448i5.f823g);
        int[] iArr4 = c0448i5.f823g;
        F8.AbstractC0446h.d(iArr4, c10, iArr4);
        int[] iArr5 = c0448i5.f823g;
        F8.AbstractC0446h.k(iArr5, c9, iArr5);
        F8.C0448i c0448i6 = new F8.C0448i(c10);
        F8.AbstractC0446h.l(c0448i.f823g, c0448i6.f823g);
        if (!g10) {
            int[] iArr6 = c0448i6.f823g;
            F8.AbstractC0446h.d(iArr6, c0448i3.f823g, iArr6);
        }
        return new F8.C0450j(g9, c0448i4, c0448i5, new C8.d[]{c0448i6}, this.f517e);
    }

    public C0450j(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    C0450j(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
