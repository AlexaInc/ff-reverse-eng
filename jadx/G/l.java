package G;

import G.e;
import H.b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class l extends j {

    /* renamed from: y0, reason: collision with root package name */
    private int f742y0 = 0;

    /* renamed from: z0, reason: collision with root package name */
    private int f743z0 = 0;

    /* renamed from: A0, reason: collision with root package name */
    private int f731A0 = 0;

    /* renamed from: B0, reason: collision with root package name */
    private int f732B0 = 0;

    /* renamed from: C0, reason: collision with root package name */
    private int f733C0 = 0;

    /* renamed from: D0, reason: collision with root package name */
    private int f734D0 = 0;

    /* renamed from: E0, reason: collision with root package name */
    private int f735E0 = 0;

    /* renamed from: F0, reason: collision with root package name */
    private int f736F0 = 0;

    /* renamed from: G0, reason: collision with root package name */
    private boolean f737G0 = false;

    /* renamed from: H0, reason: collision with root package name */
    private int f738H0 = 0;

    /* renamed from: I0, reason: collision with root package name */
    private int f739I0 = 0;

    /* renamed from: J0, reason: collision with root package name */
    protected b.a f740J0 = new b.a();

    /* renamed from: K0, reason: collision with root package name */
    b.InterfaceC0021b f741K0 = null;

    public void K0(boolean z5) {
        int i5 = this.f733C0;
        if (i5 > 0 || this.f734D0 > 0) {
            if (z5) {
                this.f735E0 = this.f734D0;
                this.f736F0 = i5;
            } else {
                this.f735E0 = i5;
                this.f736F0 = this.f734D0;
            }
        }
    }

    public void L0() {
        for (int i5 = 0; i5 < this.f729x0; i5++) {
            e eVar = this.f728w0[i5];
            if (eVar != null) {
                eVar.q0(true);
            }
        }
    }

    public int M0() {
        return this.f739I0;
    }

    public int N0() {
        return this.f738H0;
    }

    public int O0() {
        return this.f743z0;
    }

    public int P0() {
        return this.f735E0;
    }

    public int Q0() {
        return this.f736F0;
    }

    public int R0() {
        return this.f742y0;
    }

    public abstract void S0(int i5, int i6, int i7, int i8);

    protected void T0(e eVar, e.b bVar, int i5, e.b bVar2, int i6) {
        while (this.f741K0 == null && G() != null) {
            this.f741K0 = ((f) G()).U0();
        }
        b.a aVar = this.f740J0;
        aVar.f772a = bVar;
        aVar.f773b = bVar2;
        aVar.f774c = i5;
        aVar.f775d = i6;
        this.f741K0.b(eVar, aVar);
        eVar.E0(this.f740J0.f776e);
        eVar.h0(this.f740J0.f777f);
        eVar.g0(this.f740J0.f779h);
        eVar.b0(this.f740J0.f778g);
    }

    protected boolean U0() {
        e eVar = this.f588N;
        b.InterfaceC0021b U02 = eVar != null ? ((f) eVar).U0() : null;
        if (U02 == null) {
            return false;
        }
        for (int i5 = 0; i5 < this.f729x0; i5++) {
            e eVar2 = this.f728w0[i5];
            if (eVar2 != null && !(eVar2 instanceof h)) {
                e.b s5 = eVar2.s(0);
                e.b s6 = eVar2.s(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (s5 != bVar || eVar2.f623l == 1 || s6 != bVar || eVar2.f625m == 1) {
                    if (s5 == bVar) {
                        s5 = e.b.WRAP_CONTENT;
                    }
                    if (s6 == bVar) {
                        s6 = e.b.WRAP_CONTENT;
                    }
                    b.a aVar = this.f740J0;
                    aVar.f772a = s5;
                    aVar.f773b = s6;
                    aVar.f774c = eVar2.P();
                    this.f740J0.f775d = eVar2.v();
                    U02.b(eVar2, this.f740J0);
                    eVar2.E0(this.f740J0.f776e);
                    eVar2.h0(this.f740J0.f777f);
                    eVar2.b0(this.f740J0.f778g);
                }
            }
        }
        return true;
    }

    public boolean V0() {
        return this.f737G0;
    }

    protected void W0(boolean z5) {
        this.f737G0 = z5;
    }

    public void X0(int i5, int i6) {
        this.f738H0 = i5;
        this.f739I0 = i6;
    }

    public void Y0(int i5) {
        this.f731A0 = i5;
        this.f742y0 = i5;
        this.f732B0 = i5;
        this.f743z0 = i5;
        this.f733C0 = i5;
        this.f734D0 = i5;
    }

    public void Z0(int i5) {
        this.f743z0 = i5;
    }

    public void a1(int i5) {
        this.f734D0 = i5;
    }

    public void b1(int i5) {
        this.f731A0 = i5;
        this.f735E0 = i5;
    }

    @Override // G.j, G.i
    public void c(f fVar) {
        L0();
    }

    public void c1(int i5) {
        this.f732B0 = i5;
        this.f736F0 = i5;
    }

    public void d1(int i5) {
        this.f733C0 = i5;
        this.f735E0 = i5;
        this.f736F0 = i5;
    }

    public void e1(int i5) {
        this.f742y0 = i5;
    }
}
