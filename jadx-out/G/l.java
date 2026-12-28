package G;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class l extends G.j {

    /* renamed from: y0, reason: collision with root package name */
    private int f1074y0 = 0;

    /* renamed from: z0, reason: collision with root package name */
    private int f1075z0 = 0;

    /* renamed from: A0, reason: collision with root package name */
    private int f1063A0 = 0;

    /* renamed from: B0, reason: collision with root package name */
    private int f1064B0 = 0;

    /* renamed from: C0, reason: collision with root package name */
    private int f1065C0 = 0;

    /* renamed from: D0, reason: collision with root package name */
    private int f1066D0 = 0;

    /* renamed from: E0, reason: collision with root package name */
    private int f1067E0 = 0;

    /* renamed from: F0, reason: collision with root package name */
    private int f1068F0 = 0;

    /* renamed from: G0, reason: collision with root package name */
    private boolean f1069G0 = false;

    /* renamed from: H0, reason: collision with root package name */
    private int f1070H0 = 0;

    /* renamed from: I0, reason: collision with root package name */
    private int f1071I0 = 0;

    /* renamed from: J0, reason: collision with root package name */
    protected H.b.a f1072J0 = new H.b.a();

    /* renamed from: K0, reason: collision with root package name */
    H.b.InterfaceC0027b f1073K0 = null;

    public void K0(boolean z9) {
        int i9 = this.f1065C0;
        if (i9 > 0 || this.f1066D0 > 0) {
            if (z9) {
                this.f1067E0 = this.f1066D0;
                this.f1068F0 = i9;
            } else {
                this.f1067E0 = i9;
                this.f1068F0 = this.f1066D0;
            }
        }
    }

    public void L0() {
        for (int i9 = 0; i9 < this.f1061x0; i9++) {
            G.e eVar = this.f1060w0[i9];
            if (eVar != null) {
                eVar.q0(true);
            }
        }
    }

    public int M0() {
        return this.f1071I0;
    }

    public int N0() {
        return this.f1070H0;
    }

    public int O0() {
        return this.f1075z0;
    }

    public int P0() {
        return this.f1067E0;
    }

    public int Q0() {
        return this.f1068F0;
    }

    public int R0() {
        return this.f1074y0;
    }

    public abstract void S0(int i9, int i10, int i11, int i12);

    protected void T0(G.e eVar, G.e.b bVar, int i9, G.e.b bVar2, int i10) {
        while (this.f1073K0 == null && G() != null) {
            this.f1073K0 = ((G.f) G()).U0();
        }
        H.b.a aVar = this.f1072J0;
        aVar.f1266a = bVar;
        aVar.f1267b = bVar2;
        aVar.f1268c = i9;
        aVar.f1269d = i10;
        this.f1073K0.b(eVar, aVar);
        eVar.E0(this.f1072J0.f1270e);
        eVar.h0(this.f1072J0.f1271f);
        eVar.g0(this.f1072J0.f1273h);
        eVar.b0(this.f1072J0.f1272g);
    }

    protected boolean U0() {
        G.e eVar = this.f920N;
        H.b.InterfaceC0027b U02 = eVar != null ? ((G.f) eVar).U0() : null;
        if (U02 == null) {
            return false;
        }
        for (int i9 = 0; i9 < this.f1061x0; i9++) {
            G.e eVar2 = this.f1060w0[i9];
            if (eVar2 != null && !(eVar2 instanceof G.h)) {
                G.e.b s9 = eVar2.s(0);
                G.e.b s10 = eVar2.s(1);
                G.e.b bVar = G.e.b.MATCH_CONSTRAINT;
                if (s9 != bVar || eVar2.f955l == 1 || s10 != bVar || eVar2.f957m == 1) {
                    if (s9 == bVar) {
                        s9 = G.e.b.WRAP_CONTENT;
                    }
                    if (s10 == bVar) {
                        s10 = G.e.b.WRAP_CONTENT;
                    }
                    H.b.a aVar = this.f1072J0;
                    aVar.f1266a = s9;
                    aVar.f1267b = s10;
                    aVar.f1268c = eVar2.P();
                    this.f1072J0.f1269d = eVar2.v();
                    U02.b(eVar2, this.f1072J0);
                    eVar2.E0(this.f1072J0.f1270e);
                    eVar2.h0(this.f1072J0.f1271f);
                    eVar2.b0(this.f1072J0.f1272g);
                }
            }
        }
        return true;
    }

    public boolean V0() {
        return this.f1069G0;
    }

    protected void W0(boolean z9) {
        this.f1069G0 = z9;
    }

    public void X0(int i9, int i10) {
        this.f1070H0 = i9;
        this.f1071I0 = i10;
    }

    public void Y0(int i9) {
        this.f1063A0 = i9;
        this.f1074y0 = i9;
        this.f1064B0 = i9;
        this.f1075z0 = i9;
        this.f1065C0 = i9;
        this.f1066D0 = i9;
    }

    public void Z0(int i9) {
        this.f1075z0 = i9;
    }

    public void a1(int i9) {
        this.f1066D0 = i9;
    }

    public void b1(int i9) {
        this.f1063A0 = i9;
        this.f1067E0 = i9;
    }

    @Override // G.j, G.i
    public void c(G.f fVar) {
        L0();
    }

    public void c1(int i9) {
        this.f1064B0 = i9;
        this.f1068F0 = i9;
    }

    public void d1(int i9) {
        this.f1065C0 = i9;
        this.f1067E0 = i9;
        this.f1068F0 = i9;
    }

    public void e1(int i9) {
        this.f1074y0 = i9;
    }
}
