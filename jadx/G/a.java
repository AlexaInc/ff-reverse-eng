package G;

import G.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends j {

    /* renamed from: y0, reason: collision with root package name */
    private int f532y0 = 0;

    /* renamed from: z0, reason: collision with root package name */
    private boolean f533z0 = true;

    /* renamed from: A0, reason: collision with root package name */
    private int f531A0 = 0;

    public boolean K0() {
        return this.f533z0;
    }

    public int L0() {
        return this.f532y0;
    }

    public int M0() {
        return this.f531A0;
    }

    protected void N0() {
        for (int i5 = 0; i5 < this.f729x0; i5++) {
            e eVar = this.f728w0[i5];
            int i6 = this.f532y0;
            if (i6 == 0 || i6 == 1) {
                eVar.o0(0, true);
            } else if (i6 == 2 || i6 == 3) {
                eVar.o0(1, true);
            }
        }
    }

    public void O0(boolean z5) {
        this.f533z0 = z5;
    }

    public void P0(int i5) {
        this.f532y0 = i5;
    }

    public void Q0(int i5) {
        this.f531A0 = i5;
    }

    @Override // G.e
    public void f(F.d dVar) {
        d[] dVarArr;
        boolean z5;
        int i5;
        int i6;
        int i7;
        d[] dVarArr2 = this.f584J;
        dVarArr2[0] = this.f576B;
        dVarArr2[2] = this.f577C;
        dVarArr2[1] = this.f578D;
        dVarArr2[3] = this.f579E;
        int i8 = 0;
        while (true) {
            dVarArr = this.f584J;
            if (i8 >= dVarArr.length) {
                break;
            }
            d dVar2 = dVarArr[i8];
            dVar2.f562g = dVar.q(dVar2);
            i8++;
        }
        int i9 = this.f532y0;
        if (i9 < 0 || i9 >= 4) {
            return;
        }
        d dVar3 = dVarArr[i9];
        for (int i10 = 0; i10 < this.f729x0; i10++) {
            e eVar = this.f728w0[i10];
            if ((this.f533z0 || eVar.g()) && ((((i6 = this.f532y0) == 0 || i6 == 1) && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.f576B.f559d != null && eVar.f578D.f559d != null) || (((i7 = this.f532y0) == 2 || i7 == 3) && eVar.M() == e.b.MATCH_CONSTRAINT && eVar.f577C.f559d != null && eVar.f579E.f559d != null))) {
                z5 = true;
                break;
            }
        }
        z5 = false;
        boolean z6 = this.f576B.i() || this.f578D.i();
        boolean z7 = this.f577C.i() || this.f579E.i();
        int i11 = !(!z5 && (((i5 = this.f532y0) == 0 && z6) || ((i5 == 2 && z7) || ((i5 == 1 && z6) || (i5 == 3 && z7))))) ? 4 : 5;
        for (int i12 = 0; i12 < this.f729x0; i12++) {
            e eVar2 = this.f728w0[i12];
            if (this.f533z0 || eVar2.g()) {
                F.i q5 = dVar.q(eVar2.f584J[this.f532y0]);
                d[] dVarArr3 = eVar2.f584J;
                int i13 = this.f532y0;
                d dVar4 = dVarArr3[i13];
                dVar4.f562g = q5;
                d dVar5 = dVar4.f559d;
                int i14 = (dVar5 == null || dVar5.f557b != this) ? 0 : dVar4.f560e;
                if (i13 == 0 || i13 == 2) {
                    dVar.i(dVar3.f562g, q5, this.f531A0 - i14, z5);
                } else {
                    dVar.g(dVar3.f562g, q5, this.f531A0 + i14, z5);
                }
                dVar.e(dVar3.f562g, q5, this.f531A0 + i14, i11);
            }
        }
        int i15 = this.f532y0;
        if (i15 == 0) {
            dVar.e(this.f578D.f562g, this.f576B.f562g, 0, 8);
            dVar.e(this.f576B.f562g, this.f588N.f578D.f562g, 0, 4);
            dVar.e(this.f576B.f562g, this.f588N.f576B.f562g, 0, 0);
            return;
        }
        if (i15 == 1) {
            dVar.e(this.f576B.f562g, this.f578D.f562g, 0, 8);
            dVar.e(this.f576B.f562g, this.f588N.f576B.f562g, 0, 4);
            dVar.e(this.f576B.f562g, this.f588N.f578D.f562g, 0, 0);
        } else if (i15 == 2) {
            dVar.e(this.f579E.f562g, this.f577C.f562g, 0, 8);
            dVar.e(this.f577C.f562g, this.f588N.f579E.f562g, 0, 4);
            dVar.e(this.f577C.f562g, this.f588N.f577C.f562g, 0, 0);
        } else if (i15 == 3) {
            dVar.e(this.f577C.f562g, this.f579E.f562g, 0, 8);
            dVar.e(this.f577C.f562g, this.f588N.f577C.f562g, 0, 4);
            dVar.e(this.f577C.f562g, this.f588N.f579E.f562g, 0, 0);
        }
    }

    @Override // G.e
    public boolean g() {
        return true;
    }

    @Override // G.e
    public String toString() {
        String str = "[Barrier] " + r() + " {";
        for (int i5 = 0; i5 < this.f729x0; i5++) {
            e eVar = this.f728w0[i5];
            if (i5 > 0) {
                str = str + ", ";
            }
            str = str + eVar.r();
        }
        return str + "}";
    }
}
