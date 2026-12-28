package F8;

/* renamed from: F8.m0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0457m0 extends C8.f.a {
    public C0457m0(C8.c cVar, C8.d dVar, C8.d dVar2) {
        this(cVar, dVar, dVar2, false);
    }

    @Override // C8.f
    public C8.f a(C8.f fVar) {
        C8.d dVar;
        C8.d dVar2;
        C8.d dVar3;
        C8.d dVar4;
        C8.d dVar5;
        C8.d dVar6;
        if (o()) {
            return fVar;
        }
        if (fVar.o()) {
            return this;
        }
        C8.c g9 = g();
        C8.d dVar7 = this.f514b;
        C8.d j9 = fVar.j();
        if (dVar7.h()) {
            return j9.h() ? g9.q() : fVar.a(this);
        }
        C8.d dVar8 = this.f515c;
        C8.d dVar9 = this.f516d[0];
        C8.d k9 = fVar.k();
        C8.d n9 = fVar.n(0);
        boolean g10 = dVar9.g();
        if (g10) {
            dVar = j9;
            dVar2 = k9;
        } else {
            dVar = j9.i(dVar9);
            dVar2 = k9.i(dVar9);
        }
        boolean g11 = n9.g();
        if (g11) {
            dVar3 = dVar8;
        } else {
            dVar7 = dVar7.i(n9);
            dVar3 = dVar8.i(n9);
        }
        C8.d a9 = dVar3.a(dVar2);
        C8.d a10 = dVar7.a(dVar);
        if (a10.h()) {
            return a9.h() ? w() : g9.q();
        }
        if (j9.h()) {
            C8.f s9 = s();
            C8.d l9 = s9.l();
            C8.d m9 = s9.m();
            C8.d d9 = m9.a(k9).d(l9);
            dVar4 = d9.n().a(d9).a(l9).a(g9.k());
            if (dVar4.h()) {
                return new F8.C0457m0(g9, dVar4, g9.l().m(), this.f517e);
            }
            C8.d a11 = d9.i(l9.a(dVar4)).a(dVar4).a(m9).d(dVar4).a(dVar4);
            dVar6 = g9.j(C8.b.f481b);
            dVar5 = a11;
        } else {
            C8.d n10 = a10.n();
            C8.d i9 = a9.i(dVar7);
            C8.d i10 = a9.i(dVar);
            C8.d i11 = i9.i(i10);
            if (i11.h()) {
                return new F8.C0457m0(g9, i11, g9.l().m(), this.f517e);
            }
            C8.d i12 = a9.i(n10);
            C8.d i13 = !g11 ? i12.i(n9) : i12;
            C8.d o9 = i10.a(n10).o(i13, dVar8.a(dVar9));
            if (!g10) {
                i13 = i13.i(dVar9);
            }
            dVar4 = i11;
            dVar5 = o9;
            dVar6 = i13;
        }
        return new F8.C0457m0(g9, dVar4, dVar5, new C8.d[]{dVar6}, this.f517e);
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
                return new F8.C0457m0(this.f513a, dVar, dVar2.a(dVar3), new C8.d[]{dVar3}, this.f517e);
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
        C8.d i9 = g10 ? dVar2 : dVar2.i(dVar3);
        C8.d n9 = g10 ? dVar3 : dVar3.n();
        C8.d k9 = g9.k();
        if (!g10) {
            k9 = k9.i(n9);
        }
        C8.d a9 = dVar2.n().a(i9).a(k9);
        if (a9.h()) {
            return new F8.C0457m0(g9, a9, g9.l().m(), this.f517e);
        }
        C8.d n10 = a9.n();
        C8.d i10 = g10 ? a9 : a9.i(n9);
        if (!g10) {
            dVar = dVar.i(dVar3);
        }
        return new F8.C0457m0(g9, n10, dVar.o(a9, i9).a(n10).a(i10), new C8.d[]{i10}, this.f517e);
    }

    public C0457m0(C8.c cVar, C8.d dVar, C8.d dVar2, boolean z9) {
        super(cVar, dVar, dVar2);
        if ((dVar == null) != (dVar2 == null)) {
            throw new java.lang.IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f517e = z9;
    }

    C0457m0(C8.c cVar, C8.d dVar, C8.d dVar2, C8.d[] dVarArr, boolean z9) {
        super(cVar, dVar, dVar2, dVarArr);
        this.f517e = z9;
    }
}
