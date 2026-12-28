package G;

import G.e;
import H.b;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f extends m {

    /* renamed from: C0, reason: collision with root package name */
    int f657C0;

    /* renamed from: D0, reason: collision with root package name */
    int f658D0;

    /* renamed from: E0, reason: collision with root package name */
    int f659E0;

    /* renamed from: F0, reason: collision with root package name */
    int f660F0;

    /* renamed from: x0, reason: collision with root package name */
    H.b f675x0 = new H.b(this);

    /* renamed from: y0, reason: collision with root package name */
    public H.e f676y0 = new H.e(this);

    /* renamed from: z0, reason: collision with root package name */
    protected b.InterfaceC0021b f677z0 = null;

    /* renamed from: A0, reason: collision with root package name */
    private boolean f655A0 = false;

    /* renamed from: B0, reason: collision with root package name */
    protected F.d f656B0 = new F.d();

    /* renamed from: G0, reason: collision with root package name */
    int f661G0 = 0;

    /* renamed from: H0, reason: collision with root package name */
    int f662H0 = 0;

    /* renamed from: I0, reason: collision with root package name */
    c[] f663I0 = new c[4];

    /* renamed from: J0, reason: collision with root package name */
    c[] f664J0 = new c[4];

    /* renamed from: K0, reason: collision with root package name */
    public boolean f665K0 = false;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f666L0 = false;

    /* renamed from: M0, reason: collision with root package name */
    public boolean f667M0 = false;

    /* renamed from: N0, reason: collision with root package name */
    public int f668N0 = 0;

    /* renamed from: O0, reason: collision with root package name */
    public int f669O0 = 0;

    /* renamed from: P0, reason: collision with root package name */
    private int f670P0 = 263;

    /* renamed from: Q0, reason: collision with root package name */
    public boolean f671Q0 = false;

    /* renamed from: R0, reason: collision with root package name */
    private boolean f672R0 = false;

    /* renamed from: S0, reason: collision with root package name */
    private boolean f673S0 = false;

    /* renamed from: T0, reason: collision with root package name */
    int f674T0 = 0;

    private void P0(e eVar) {
        int i5 = this.f661G0 + 1;
        c[] cVarArr = this.f664J0;
        if (i5 >= cVarArr.length) {
            this.f664J0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f664J0[this.f661G0] = new c(eVar, 0, a1());
        this.f661G0++;
    }

    private void Q0(e eVar) {
        int i5 = this.f662H0 + 1;
        c[] cVarArr = this.f663I0;
        if (i5 >= cVarArr.length) {
            this.f663I0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f663I0[this.f662H0] = new c(eVar, 1, a1());
        this.f662H0++;
    }

    private void e1() {
        this.f661G0 = 0;
        this.f662H0 = 0;
    }

    @Override // G.e
    public void I0(boolean z5, boolean z6) {
        super.I0(z5, z6);
        int size = this.f744w0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((e) this.f744w0.get(i5)).I0(z5, z6);
        }
    }

    @Override // G.m
    public void K0() {
        char c5;
        boolean z5;
        this.f593S = 0;
        this.f594T = 0;
        int max = Math.max(0, P());
        int max2 = Math.max(0, v());
        this.f672R0 = false;
        this.f673S0 = false;
        boolean z6 = d1(64) || d1(128);
        F.d dVar = this.f656B0;
        dVar.f434g = false;
        dVar.f435h = false;
        if (this.f670P0 != 0 && z6) {
            dVar.f435h = true;
        }
        e.b[] bVarArr = this.f587M;
        e.b bVar = bVarArr[1];
        e.b bVar2 = bVarArr[0];
        ArrayList arrayList = this.f744w0;
        e.b y5 = y();
        e.b bVar3 = e.b.WRAP_CONTENT;
        boolean z7 = y5 == bVar3 || M() == bVar3;
        e1();
        int size = this.f744w0.size();
        for (int i5 = 0; i5 < size; i5++) {
            e eVar = (e) this.f744w0.get(i5);
            if (eVar instanceof m) {
                ((m) eVar).K0();
            }
        }
        int i6 = 0;
        boolean z8 = true;
        boolean z9 = false;
        while (z8) {
            int i7 = i6 + 1;
            try {
                this.f656B0.D();
                e1();
                l(this.f656B0);
                for (int i8 = 0; i8 < size; i8++) {
                    ((e) this.f744w0.get(i8)).l(this.f656B0);
                }
                z8 = O0(this.f656B0);
                if (z8) {
                    this.f656B0.z();
                }
                c5 = 0;
            } catch (Exception e5) {
                e5.printStackTrace();
                PrintStream printStream = System.out;
                StringBuilder sb = new StringBuilder();
                c5 = 0;
                sb.append("EXCEPTION : ");
                sb.append(e5);
                printStream.println(sb.toString());
            }
            if (z8) {
                i1(this.f656B0, k.f730a);
            } else {
                J0(this.f656B0);
                for (int i9 = 0; i9 < size; i9++) {
                    ((e) this.f744w0.get(i9)).J0(this.f656B0);
                }
            }
            if (z7 && i7 < 8 && k.f730a[2]) {
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    e eVar2 = (e) this.f744w0.get(i12);
                    i10 = Math.max(i10, eVar2.f593S + eVar2.P());
                    i11 = Math.max(i11, eVar2.f594T + eVar2.v());
                }
                int max3 = Math.max(this.f600Z, i10);
                int max4 = Math.max(this.f602a0, i11);
                e.b bVar4 = e.b.WRAP_CONTENT;
                if (bVar2 != bVar4 || P() >= max3) {
                    z5 = false;
                } else {
                    E0(max3);
                    this.f587M[c5] = bVar4;
                    z5 = true;
                    z9 = true;
                }
                if (bVar == bVar4 && v() < max4) {
                    h0(max4);
                    this.f587M[1] = bVar4;
                    z5 = true;
                    z9 = true;
                }
            } else {
                z5 = false;
            }
            int max5 = Math.max(this.f600Z, P());
            if (max5 > P()) {
                E0(max5);
                this.f587M[c5] = e.b.FIXED;
                z5 = true;
                z9 = true;
            }
            int max6 = Math.max(this.f602a0, v());
            if (max6 > v()) {
                h0(max6);
                this.f587M[1] = e.b.FIXED;
                z5 = true;
                z9 = true;
            }
            if (!z9) {
                e.b bVar5 = this.f587M[c5];
                e.b bVar6 = e.b.WRAP_CONTENT;
                if (bVar5 == bVar6 && max > 0 && P() > max) {
                    this.f672R0 = true;
                    this.f587M[c5] = e.b.FIXED;
                    E0(max);
                    z5 = true;
                    z9 = true;
                }
                if (this.f587M[1] == bVar6 && max2 > 0 && v() > max2) {
                    this.f673S0 = true;
                    this.f587M[1] = e.b.FIXED;
                    h0(max2);
                    z8 = true;
                    z9 = true;
                    i6 = i7;
                }
            }
            z8 = z5;
            i6 = i7;
        }
        this.f744w0 = arrayList;
        if (z9) {
            e.b[] bVarArr2 = this.f587M;
            bVarArr2[0] = bVar2;
            bVarArr2[1] = bVar;
        }
        a0(this.f656B0.v());
    }

    void N0(e eVar, int i5) {
        if (i5 == 0) {
            P0(eVar);
        } else if (i5 == 1) {
            Q0(eVar);
        }
    }

    public boolean O0(F.d dVar) {
        f(dVar);
        int size = this.f744w0.size();
        boolean z5 = false;
        for (int i5 = 0; i5 < size; i5++) {
            e eVar = (e) this.f744w0.get(i5);
            eVar.o0(0, false);
            eVar.o0(1, false);
            if (eVar instanceof a) {
                z5 = true;
            }
        }
        if (z5) {
            for (int i6 = 0; i6 < size; i6++) {
                e eVar2 = (e) this.f744w0.get(i6);
                if (eVar2 instanceof a) {
                    ((a) eVar2).N0();
                }
            }
        }
        for (int i7 = 0; i7 < size; i7++) {
            e eVar3 = (e) this.f744w0.get(i7);
            if (eVar3.e()) {
                eVar3.f(dVar);
            }
        }
        for (int i8 = 0; i8 < size; i8++) {
            e eVar4 = (e) this.f744w0.get(i8);
            if (eVar4 instanceof f) {
                e.b[] bVarArr = eVar4.f587M;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                e.b bVar3 = e.b.WRAP_CONTENT;
                if (bVar == bVar3) {
                    eVar4.l0(e.b.FIXED);
                }
                if (bVar2 == bVar3) {
                    eVar4.A0(e.b.FIXED);
                }
                eVar4.f(dVar);
                if (bVar == bVar3) {
                    eVar4.l0(bVar);
                }
                if (bVar2 == bVar3) {
                    eVar4.A0(bVar2);
                }
            } else {
                k.a(this, dVar, eVar4);
                if (!eVar4.e()) {
                    eVar4.f(dVar);
                }
            }
        }
        if (this.f661G0 > 0) {
            b.a(this, dVar, 0);
        }
        if (this.f662H0 > 0) {
            b.a(this, dVar, 1);
        }
        return true;
    }

    public boolean R0(boolean z5) {
        return this.f676y0.f(z5);
    }

    public boolean S0(boolean z5) {
        return this.f676y0.g(z5);
    }

    public boolean T0(boolean z5, int i5) {
        return this.f676y0.h(z5, i5);
    }

    public b.InterfaceC0021b U0() {
        return this.f677z0;
    }

    public int V0() {
        return this.f670P0;
    }

    public boolean W0() {
        return false;
    }

    public void X0() {
        this.f676y0.j();
    }

    @Override // G.m, G.e
    public void Y() {
        this.f656B0.D();
        this.f657C0 = 0;
        this.f659E0 = 0;
        this.f658D0 = 0;
        this.f660F0 = 0;
        this.f671Q0 = false;
        super.Y();
    }

    public void Y0() {
        this.f676y0.k();
    }

    public boolean Z0() {
        return this.f673S0;
    }

    public boolean a1() {
        return this.f655A0;
    }

    public boolean b1() {
        return this.f672R0;
    }

    public long c1(int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f657C0 = i12;
        this.f658D0 = i13;
        return this.f675x0.d(this, i5, i12, i13, i6, i7, i8, i9, i10, i11);
    }

    public boolean d1(int i5) {
        return (this.f670P0 & i5) == i5;
    }

    public void f1(b.InterfaceC0021b interfaceC0021b) {
        this.f677z0 = interfaceC0021b;
        this.f676y0.n(interfaceC0021b);
    }

    public void g1(int i5) {
        this.f670P0 = i5;
        F.d.f425r = k.b(i5, 256);
    }

    public void h1(boolean z5) {
        this.f655A0 = z5;
    }

    public void i1(F.d dVar, boolean[] zArr) {
        zArr[2] = false;
        J0(dVar);
        int size = this.f744w0.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((e) this.f744w0.get(i5)).J0(dVar);
        }
    }

    public void j1() {
        this.f675x0.e(this);
    }
}
