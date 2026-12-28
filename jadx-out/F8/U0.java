package F8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class U0 extends C8.f.a {
    public U0(C8.c cVar, C8.d dVar, C8.d dVar2) {
        this(cVar, dVar, dVar2, false);
    }

    @Override // C8.f
    public C8.f a(C8.f fVar) {
        char c9;
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        long[] jArr4;
        F8.S0 s02;
        F8.S0 s03;
        F8.S0 s04;
        if (o()) {
            return fVar;
        }
        if (fVar.o()) {
            return this;
        }
        C8.c g9 = g();
        F8.S0 s05 = (F8.S0) this.f514b;
        F8.S0 s06 = (F8.S0) fVar.j();
        if (s05.h()) {
            return s06.h() ? g9.q() : fVar.a(this);
        }
        F8.S0 s07 = (F8.S0) this.f515c;
        F8.S0 s08 = (F8.S0) this.f516d[0];
        F8.S0 s09 = (F8.S0) fVar.k();
        F8.S0 s010 = (F8.S0) fVar.n(0);
        long[] a9 = I8.l.a();
        long[] a10 = I8.l.a();
        long[] a11 = I8.l.a();
        long[] a12 = I8.l.a();
        long[] o9 = s08.g() ? null : F8.R0.o(s08.f793g);
        if (o9 == null) {
            jArr = s06.f793g;
            c9 = 0;
            jArr2 = s09.f793g;
        } else {
            c9 = 0;
            F8.R0.n(s06.f793g, o9, a10);
            F8.R0.n(s09.f793g, o9, a12);
            jArr = a10;
            jArr2 = a12;
        }
        long[] o10 = s010.g() ? null : F8.R0.o(s010.f793g);
        if (o10 == null) {
            jArr3 = s05.f793g;
            jArr4 = s07.f793g;
        } else {
            F8.R0.n(s05.f793g, o10, a9);
            F8.R0.n(s07.f793g, o10, a11);
            jArr3 = a9;
            jArr4 = a11;
        }
        F8.R0.b(jArr4, jArr2, a11);
        F8.R0.b(jArr3, jArr, a12);
        if (I8.l.f(a12)) {
            return I8.l.f(a11) ? w() : g9.q();
        }
        if (s06.h()) {
            C8.f s9 = s();
            F8.S0 s011 = (F8.S0) s9.l();
            C8.d m9 = s9.m();
            C8.d d9 = m9.a(s09).d(s011);
            s02 = (F8.S0) d9.n().a(d9).a(s011);
            if (s02.h()) {
                return new F8.U0(g9, s02, g9.l(), this.f517e);
            }
            F8.S0 s012 = (F8.S0) d9.i(s011.a(s02)).a(s02).a(m9).d(s02).a(s02);
            s03 = (F8.S0) g9.j(C8.b.f481b);
            s04 = s012;
        } else {
            F8.R0.s(a12, a12);
            long[] o11 = F8.R0.o(a11);
            F8.R0.n(jArr3, o11, a9);
            F8.R0.n(jArr, o11, a10);
            s02 = new F8.S0(a9);
            F8.R0.l(a9, a10, s02.f793g);
            if (s02.h()) {
                return new F8.U0(g9, s02, g9.l(), this.f517e);
            }
            F8.S0 s013 = new F8.S0(a11);
            F8.R0.n(a12, o11, s013.f793g);
            if (o10 != null) {
                long[] jArr5 = s013.f793g;
                F8.R0.n(jArr5, o10, jArr5);
            }
            long[] b9 = I8.l.b();
            F8.R0.b(a10, a12, a12);
            F8.R0.t(a12, b9);
            F8.R0.b(s07.f793g, s08.f793g, a12);
            F8.R0.m(a12, s013.f793g, b9);
            F8.S0 s014 = new F8.S0(a12);
            F8.R0.p(b9, s014.f793g);
            if (o9 != null) {
                long[] jArr6 = s013.f793g;
                F8.R0.n(jArr6, o9, jArr6);
            }
            s03 = s013;
            s04 = s014;
        }
        F8.S0 s015 = s02;
        C8.d[] dVarArr = new C8.d[1];
        dVarArr[c9] = s03;
        return new F8.U0(g9, s015, s04, dVarArr, this.f517e);
    }

    @Override // C8.f
    public C8.d m() {
        C8.d dVar = this.f514b;
        C8.d dVar2 = this.f515c;
        if (o() || dVar.h()) {
            return dVar2;
        }
        C8.d i9 = dVar2.a(dVar).i(dVar);
        C8.d dVar3 = this.f516d[0];
        return !dVar3.g() ? i9.d(dVar3) : i9;
    }

    @Override // C8.f
    public C8.f r() {
        if (!o()) {
            C8.d dVar = this.f514b;
            if (!dVar.h()) {
                C8.d dVar2 = this.f515c;
                C8.d dVar3 = this.f516d[0];
                return new F8.U0(this.f513a, dVar, dVar2.a(dVar3), new C8.d[]{dVar3}, this.f517e);
            }
        }
        return this;
    }

    @Override // C8.f
    public C8.f w() {
        if (o()) {
            return this;
        }
        C8.c g9 = g();
        C8.d dVar = this.f514b;
        if (dVar.h()) {
            return g9.q();
        }
        C8.d dVar2 = this.f515c;
        C8.d dVar3 = this.f516d[0];
        boolean g10 = dVar3.g();
        C8.d n9 = g10 ? dVar3 : dVar3.n();
        C8.d a9 = g10 ? dVar2.n().a(dVar2) : dVar2.a(dVar3).i(dVar2);
        if (a9.h()) {
            return new F8.U0(g9, a9, g9.l(), this.f517e);
        }
        C8.d n10 = a9.n();
        C8.d i9 = g10 ? a9 : a9.i(n9);
        C8.d n11 = dVar2.a(dVar).n();
        return new F8.U0(g9, n10, n11.a(a9).a(n9).i(n11).a(g10 ? dVar3 : n9.n()).a(n10).a(i9), new C8.d[]{i9}, this.f517e);
    }

    public U0(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    U0(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
