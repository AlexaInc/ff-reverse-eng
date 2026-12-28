package G;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends G.j {

    /* renamed from: y0, reason: collision with root package name */
    private int f864y0 = 0;

    /* renamed from: z0, reason: collision with root package name */
    private boolean f865z0 = true;

    /* renamed from: A0, reason: collision with root package name */
    private int f863A0 = 0;

    public boolean K0() {
        return this.f865z0;
    }

    public int L0() {
        return this.f864y0;
    }

    public int M0() {
        return this.f863A0;
    }

    protected void N0() {
        for (int i9 = 0; i9 < this.f1061x0; i9++) {
            G.e eVar = this.f1060w0[i9];
            int i10 = this.f864y0;
            if (i10 == 0 || i10 == 1) {
                eVar.o0(0, true);
            } else if (i10 == 2 || i10 == 3) {
                eVar.o0(1, true);
            }
        }
    }

    public void O0(boolean z9) {
        this.f865z0 = z9;
    }

    public void P0(int i9) {
        this.f864y0 = i9;
    }

    public void Q0(int i9) {
        this.f863A0 = i9;
    }

    @Override // G.e
    public void f(F.d dVar) {
        G.d[] dVarArr;
        boolean z9;
        int i9;
        int i10;
        int i11;
        G.d[] dVarArr2 = this.f916J;
        dVarArr2[0] = this.f908B;
        dVarArr2[2] = this.f909C;
        dVarArr2[1] = this.f910D;
        dVarArr2[3] = this.f911E;
        int i12 = 0;
        while (true) {
            dVarArr = this.f916J;
            if (i12 >= dVarArr.length) {
                break;
            }
            G.d dVar2 = dVarArr[i12];
            dVar2.f894g = dVar.q(dVar2);
            i12++;
        }
        int i13 = this.f864y0;
        if (i13 < 0 || i13 >= 4) {
            return;
        }
        G.d dVar3 = dVarArr[i13];
        for (int i14 = 0; i14 < this.f1061x0; i14++) {
            G.e eVar = this.f1060w0[i14];
            if ((this.f865z0 || eVar.g()) && ((((i10 = this.f864y0) == 0 || i10 == 1) && eVar.y() == G.e.b.MATCH_CONSTRAINT && eVar.f908B.f891d != null && eVar.f910D.f891d != null) || (((i11 = this.f864y0) == 2 || i11 == 3) && eVar.M() == G.e.b.MATCH_CONSTRAINT && eVar.f909C.f891d != null && eVar.f911E.f891d != null))) {
                z9 = true;
                break;
            }
        }
        z9 = false;
        boolean z10 = this.f908B.i() || this.f910D.i();
        boolean z11 = this.f909C.i() || this.f911E.i();
        int i15 = !(!z9 && (((i9 = this.f864y0) == 0 && z10) || ((i9 == 2 && z11) || ((i9 == 1 && z10) || (i9 == 3 && z11))))) ? 4 : 5;
        for (int i16 = 0; i16 < this.f1061x0; i16++) {
            G.e eVar2 = this.f1060w0[i16];
            if (this.f865z0 || eVar2.g()) {
                F.i q9 = dVar.q(eVar2.f916J[this.f864y0]);
                G.d[] dVarArr3 = eVar2.f916J;
                int i17 = this.f864y0;
                G.d dVar4 = dVarArr3[i17];
                dVar4.f894g = q9;
                G.d dVar5 = dVar4.f891d;
                int i18 = (dVar5 == null || dVar5.f889b != this) ? 0 : dVar4.f892e;
                if (i17 == 0 || i17 == 2) {
                    dVar.i(dVar3.f894g, q9, this.f863A0 - i18, z9);
                } else {
                    dVar.g(dVar3.f894g, q9, this.f863A0 + i18, z9);
                }
                dVar.e(dVar3.f894g, q9, this.f863A0 + i18, i15);
            }
        }
        int i19 = this.f864y0;
        if (i19 == 0) {
            dVar.e(this.f910D.f894g, this.f908B.f894g, 0, 8);
            dVar.e(this.f908B.f894g, this.f920N.f910D.f894g, 0, 4);
            dVar.e(this.f908B.f894g, this.f920N.f908B.f894g, 0, 0);
            return;
        }
        if (i19 == 1) {
            dVar.e(this.f908B.f894g, this.f910D.f894g, 0, 8);
            dVar.e(this.f908B.f894g, this.f920N.f908B.f894g, 0, 4);
            dVar.e(this.f908B.f894g, this.f920N.f910D.f894g, 0, 0);
        } else if (i19 == 2) {
            dVar.e(this.f911E.f894g, this.f909C.f894g, 0, 8);
            dVar.e(this.f909C.f894g, this.f920N.f911E.f894g, 0, 4);
            dVar.e(this.f909C.f894g, this.f920N.f909C.f894g, 0, 0);
        } else if (i19 == 3) {
            dVar.e(this.f909C.f894g, this.f911E.f894g, 0, 8);
            dVar.e(this.f909C.f894g, this.f920N.f909C.f894g, 0, 4);
            dVar.e(this.f909C.f894g, this.f920N.f911E.f894g, 0, 0);
        }
    }

    @Override // G.e
    public boolean g() {
        return true;
    }

    @Override // G.e
    public java.lang.String toString() {
        java.lang.String str = "[Barrier] " + r() + " {";
        for (int i9 = 0; i9 < this.f1061x0; i9++) {
            G.e eVar = this.f1060w0[i9];
            if (i9 > 0) {
                str = str + ", ";
            }
            str = str + eVar.r();
        }
        return str + "}";
    }
}
