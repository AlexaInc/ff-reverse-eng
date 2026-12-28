package G;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f extends G.m {

    /* renamed from: C0, reason: collision with root package name */
    int f989C0;

    /* renamed from: D0, reason: collision with root package name */
    int f990D0;

    /* renamed from: E0, reason: collision with root package name */
    int f991E0;

    /* renamed from: F0, reason: collision with root package name */
    int f992F0;

    /* renamed from: x0, reason: collision with root package name */
    H.b f1007x0 = new H.b(this);

    /* renamed from: y0, reason: collision with root package name */
    public H.e f1008y0 = new H.e(this);

    /* renamed from: z0, reason: collision with root package name */
    protected H.b.InterfaceC0027b f1009z0 = null;

    /* renamed from: A0, reason: collision with root package name */
    private boolean f987A0 = false;

    /* renamed from: B0, reason: collision with root package name */
    protected F.d f988B0 = new F.d();

    /* renamed from: G0, reason: collision with root package name */
    int f993G0 = 0;

    /* renamed from: H0, reason: collision with root package name */
    int f994H0 = 0;

    /* renamed from: I0, reason: collision with root package name */
    G.c[] f995I0 = new G.c[4];

    /* renamed from: J0, reason: collision with root package name */
    G.c[] f996J0 = new G.c[4];

    /* renamed from: K0, reason: collision with root package name */
    public boolean f997K0 = false;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f998L0 = false;

    /* renamed from: M0, reason: collision with root package name */
    public boolean f999M0 = false;

    /* renamed from: N0, reason: collision with root package name */
    public int f1000N0 = 0;

    /* renamed from: O0, reason: collision with root package name */
    public int f1001O0 = 0;

    /* renamed from: P0, reason: collision with root package name */
    private int f1002P0 = 263;

    /* renamed from: Q0, reason: collision with root package name */
    public boolean f1003Q0 = false;

    /* renamed from: R0, reason: collision with root package name */
    private boolean f1004R0 = false;

    /* renamed from: S0, reason: collision with root package name */
    private boolean f1005S0 = false;

    /* renamed from: T0, reason: collision with root package name */
    int f1006T0 = 0;

    private void P0(G.e eVar) {
        int i9 = this.f993G0 + 1;
        G.c[] cVarArr = this.f996J0;
        if (i9 >= cVarArr.length) {
            this.f996J0 = (G.c[]) java.util.Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f996J0[this.f993G0] = new G.c(eVar, 0, a1());
        this.f993G0++;
    }

    private void Q0(G.e eVar) {
        int i9 = this.f994H0 + 1;
        G.c[] cVarArr = this.f995I0;
        if (i9 >= cVarArr.length) {
            this.f995I0 = (G.c[]) java.util.Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.f995I0[this.f994H0] = new G.c(eVar, 1, a1());
        this.f994H0++;
    }

    private void e1() {
        this.f993G0 = 0;
        this.f994H0 = 0;
    }

    @Override // G.e
    public void I0(boolean z9, boolean z10) {
        super.I0(z9, z10);
        int size = this.f1076w0.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((G.e) this.f1076w0.get(i9)).I0(z9, z10);
        }
    }

    @Override // G.m
    public void K0() {
        char c9;
        boolean z9;
        this.f925S = 0;
        this.f926T = 0;
        int max = java.lang.Math.max(0, P());
        int max2 = java.lang.Math.max(0, v());
        this.f1004R0 = false;
        this.f1005S0 = false;
        boolean z10 = d1(64) || d1(128);
        F.d dVar = this.f988B0;
        dVar.f656g = false;
        dVar.f657h = false;
        if (this.f1002P0 != 0 && z10) {
            dVar.f657h = true;
        }
        G.e.b[] bVarArr = this.f919M;
        G.e.b bVar = bVarArr[1];
        G.e.b bVar2 = bVarArr[0];
        java.util.ArrayList arrayList = this.f1076w0;
        G.e.b y9 = y();
        G.e.b bVar3 = G.e.b.WRAP_CONTENT;
        boolean z11 = y9 == bVar3 || M() == bVar3;
        e1();
        int size = this.f1076w0.size();
        for (int i9 = 0; i9 < size; i9++) {
            G.e eVar = (G.e) this.f1076w0.get(i9);
            if (eVar instanceof G.m) {
                ((G.m) eVar).K0();
            }
        }
        int i10 = 0;
        boolean z12 = true;
        boolean z13 = false;
        while (z12) {
            int i11 = i10 + 1;
            try {
                this.f988B0.D();
                e1();
                l(this.f988B0);
                for (int i12 = 0; i12 < size; i12++) {
                    ((G.e) this.f1076w0.get(i12)).l(this.f988B0);
                }
                z12 = O0(this.f988B0);
                if (z12) {
                    this.f988B0.z();
                }
                c9 = 0;
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
                java.io.PrintStream printStream = java.lang.System.out;
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                c9 = 0;
                sb.append("EXCEPTION : ");
                sb.append(e9);
                printStream.println(sb.toString());
            }
            if (z12) {
                i1(this.f988B0, G.k.f1062a);
            } else {
                J0(this.f988B0);
                for (int i13 = 0; i13 < size; i13++) {
                    ((G.e) this.f1076w0.get(i13)).J0(this.f988B0);
                }
            }
            if (z11 && i11 < 8 && G.k.f1062a[2]) {
                int i14 = 0;
                int i15 = 0;
                for (int i16 = 0; i16 < size; i16++) {
                    G.e eVar2 = (G.e) this.f1076w0.get(i16);
                    i14 = java.lang.Math.max(i14, eVar2.f925S + eVar2.P());
                    i15 = java.lang.Math.max(i15, eVar2.f926T + eVar2.v());
                }
                int max3 = java.lang.Math.max(this.f932Z, i14);
                int max4 = java.lang.Math.max(this.f934a0, i15);
                G.e.b bVar4 = G.e.b.WRAP_CONTENT;
                if (bVar2 != bVar4 || P() >= max3) {
                    z9 = false;
                } else {
                    E0(max3);
                    this.f919M[c9] = bVar4;
                    z9 = true;
                    z13 = true;
                }
                if (bVar == bVar4 && v() < max4) {
                    h0(max4);
                    this.f919M[1] = bVar4;
                    z9 = true;
                    z13 = true;
                }
            } else {
                z9 = false;
            }
            int max5 = java.lang.Math.max(this.f932Z, P());
            if (max5 > P()) {
                E0(max5);
                this.f919M[c9] = G.e.b.FIXED;
                z9 = true;
                z13 = true;
            }
            int max6 = java.lang.Math.max(this.f934a0, v());
            if (max6 > v()) {
                h0(max6);
                this.f919M[1] = G.e.b.FIXED;
                z9 = true;
                z13 = true;
            }
            if (!z13) {
                G.e.b bVar5 = this.f919M[c9];
                G.e.b bVar6 = G.e.b.WRAP_CONTENT;
                if (bVar5 == bVar6 && max > 0 && P() > max) {
                    this.f1004R0 = true;
                    this.f919M[c9] = G.e.b.FIXED;
                    E0(max);
                    z9 = true;
                    z13 = true;
                }
                if (this.f919M[1] == bVar6 && max2 > 0 && v() > max2) {
                    this.f1005S0 = true;
                    this.f919M[1] = G.e.b.FIXED;
                    h0(max2);
                    z12 = true;
                    z13 = true;
                    i10 = i11;
                }
            }
            z12 = z9;
            i10 = i11;
        }
        this.f1076w0 = arrayList;
        if (z13) {
            G.e.b[] bVarArr2 = this.f919M;
            bVarArr2[0] = bVar2;
            bVarArr2[1] = bVar;
        }
        a0(this.f988B0.v());
    }

    void N0(G.e eVar, int i9) {
        if (i9 == 0) {
            P0(eVar);
        } else if (i9 == 1) {
            Q0(eVar);
        }
    }

    public boolean O0(F.d dVar) {
        f(dVar);
        int size = this.f1076w0.size();
        boolean z9 = false;
        for (int i9 = 0; i9 < size; i9++) {
            G.e eVar = (G.e) this.f1076w0.get(i9);
            eVar.o0(0, false);
            eVar.o0(1, false);
            if (eVar instanceof G.a) {
                z9 = true;
            }
        }
        if (z9) {
            for (int i10 = 0; i10 < size; i10++) {
                G.e eVar2 = (G.e) this.f1076w0.get(i10);
                if (eVar2 instanceof G.a) {
                    ((G.a) eVar2).N0();
                }
            }
        }
        for (int i11 = 0; i11 < size; i11++) {
            G.e eVar3 = (G.e) this.f1076w0.get(i11);
            if (eVar3.e()) {
                eVar3.f(dVar);
            }
        }
        for (int i12 = 0; i12 < size; i12++) {
            G.e eVar4 = (G.e) this.f1076w0.get(i12);
            if (eVar4 instanceof G.f) {
                G.e.b[] bVarArr = eVar4.f919M;
                G.e.b bVar = bVarArr[0];
                G.e.b bVar2 = bVarArr[1];
                G.e.b bVar3 = G.e.b.WRAP_CONTENT;
                if (bVar == bVar3) {
                    eVar4.l0(G.e.b.FIXED);
                }
                if (bVar2 == bVar3) {
                    eVar4.A0(G.e.b.FIXED);
                }
                eVar4.f(dVar);
                if (bVar == bVar3) {
                    eVar4.l0(bVar);
                }
                if (bVar2 == bVar3) {
                    eVar4.A0(bVar2);
                }
            } else {
                G.k.a(this, dVar, eVar4);
                if (!eVar4.e()) {
                    eVar4.f(dVar);
                }
            }
        }
        if (this.f993G0 > 0) {
            G.b.a(this, dVar, 0);
        }
        if (this.f994H0 > 0) {
            G.b.a(this, dVar, 1);
        }
        return true;
    }

    public boolean R0(boolean z9) {
        return this.f1008y0.f(z9);
    }

    public boolean S0(boolean z9) {
        return this.f1008y0.g(z9);
    }

    public boolean T0(boolean z9, int i9) {
        return this.f1008y0.h(z9, i9);
    }

    public H.b.InterfaceC0027b U0() {
        return this.f1009z0;
    }

    public int V0() {
        return this.f1002P0;
    }

    public boolean W0() {
        return false;
    }

    public void X0() {
        this.f1008y0.j();
    }

    @Override // G.m, G.e
    public void Y() {
        this.f988B0.D();
        this.f989C0 = 0;
        this.f991E0 = 0;
        this.f990D0 = 0;
        this.f992F0 = 0;
        this.f1003Q0 = false;
        super.Y();
    }

    public void Y0() {
        this.f1008y0.k();
    }

    public boolean Z0() {
        return this.f1005S0;
    }

    public boolean a1() {
        return this.f987A0;
    }

    public boolean b1() {
        return this.f1004R0;
    }

    public long c1(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f989C0 = i16;
        this.f990D0 = i17;
        return this.f1007x0.d(this, i9, i16, i17, i10, i11, i12, i13, i14, i15);
    }

    public boolean d1(int i9) {
        return (this.f1002P0 & i9) == i9;
    }

    public void f1(H.b.InterfaceC0027b interfaceC0027b) {
        this.f1009z0 = interfaceC0027b;
        this.f1008y0.n(interfaceC0027b);
    }

    public void g1(int i9) {
        this.f1002P0 = i9;
        F.d.f647r = G.k.b(i9, 256);
    }

    public void h1(boolean z9) {
        this.f987A0 = z9;
    }

    public void i1(F.d dVar, boolean[] zArr) {
        zArr[2] = false;
        J0(dVar);
        int size = this.f1076w0.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((G.e) this.f1076w0.get(i9)).J0(dVar);
        }
    }

    public void j1() {
        this.f1007x0.e(this);
    }
}
