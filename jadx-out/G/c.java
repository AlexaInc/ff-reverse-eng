package G;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected G.e f866a;

    /* renamed from: b, reason: collision with root package name */
    protected G.e f867b;

    /* renamed from: c, reason: collision with root package name */
    protected G.e f868c;

    /* renamed from: d, reason: collision with root package name */
    protected G.e f869d;

    /* renamed from: e, reason: collision with root package name */
    protected G.e f870e;

    /* renamed from: f, reason: collision with root package name */
    protected G.e f871f;

    /* renamed from: g, reason: collision with root package name */
    protected G.e f872g;

    /* renamed from: h, reason: collision with root package name */
    protected java.util.ArrayList f873h;

    /* renamed from: i, reason: collision with root package name */
    protected int f874i;

    /* renamed from: j, reason: collision with root package name */
    protected int f875j;

    /* renamed from: k, reason: collision with root package name */
    protected float f876k = 0.0f;

    /* renamed from: l, reason: collision with root package name */
    int f877l;

    /* renamed from: m, reason: collision with root package name */
    int f878m;

    /* renamed from: n, reason: collision with root package name */
    int f879n;

    /* renamed from: o, reason: collision with root package name */
    boolean f880o;

    /* renamed from: p, reason: collision with root package name */
    private int f881p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f882q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f883r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f884s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f885t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f886u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f887v;

    public c(G.e eVar, int i9, boolean z9) {
        this.f866a = eVar;
        this.f881p = i9;
        this.f882q = z9;
    }

    private void b() {
        int i9 = this.f881p * 2;
        G.e eVar = this.f866a;
        this.f880o = true;
        G.e eVar2 = eVar;
        boolean z9 = false;
        while (!z9) {
            this.f874i++;
            G.e[] eVarArr = eVar.f970s0;
            int i10 = this.f881p;
            G.e eVar3 = null;
            eVarArr[i10] = null;
            eVar.f968r0[i10] = null;
            if (eVar.O() != 8) {
                this.f877l++;
                G.e.b s9 = eVar.s(this.f881p);
                G.e.b bVar = G.e.b.MATCH_CONSTRAINT;
                if (s9 != bVar) {
                    this.f878m += eVar.A(this.f881p);
                }
                int c9 = this.f878m + eVar.f916J[i9].c();
                this.f878m = c9;
                int i11 = i9 + 1;
                this.f878m = c9 + eVar.f916J[i11].c();
                int c10 = this.f879n + eVar.f916J[i9].c();
                this.f879n = c10;
                this.f879n = c10 + eVar.f916J[i11].c();
                if (this.f867b == null) {
                    this.f867b = eVar;
                }
                this.f869d = eVar;
                G.e.b[] bVarArr = eVar.f919M;
                int i12 = this.f881p;
                if (bVarArr[i12] == bVar) {
                    int i13 = eVar.f959n[i12];
                    if (i13 == 0 || i13 == 3 || i13 == 2) {
                        this.f875j++;
                        float f9 = eVar.f966q0[i12];
                        if (f9 > 0.0f) {
                            this.f876k += f9;
                        }
                        if (c(eVar, i12)) {
                            if (f9 < 0.0f) {
                                this.f883r = true;
                            } else {
                                this.f884s = true;
                            }
                            if (this.f873h == null) {
                                this.f873h = new java.util.ArrayList();
                            }
                            this.f873h.add(eVar);
                        }
                        if (this.f871f == null) {
                            this.f871f = eVar;
                        }
                        G.e eVar4 = this.f872g;
                        if (eVar4 != null) {
                            eVar4.f968r0[this.f881p] = eVar;
                        }
                        this.f872g = eVar;
                    }
                    if (this.f881p == 0) {
                        if (eVar.f955l != 0) {
                            this.f880o = false;
                        } else if (eVar.f961o != 0 || eVar.f963p != 0) {
                            this.f880o = false;
                        }
                    } else if (eVar.f957m != 0) {
                        this.f880o = false;
                    } else if (eVar.f967r != 0 || eVar.f969s != 0) {
                        this.f880o = false;
                    }
                    if (eVar.f923Q != 0.0f) {
                        this.f880o = false;
                        this.f886u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f970s0[this.f881p] = eVar;
            }
            G.d dVar = eVar.f916J[i9 + 1].f891d;
            if (dVar != null) {
                G.e eVar5 = dVar.f889b;
                G.d dVar2 = eVar5.f916J[i9].f891d;
                if (dVar2 != null && dVar2.f889b == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z9 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        G.e eVar6 = this.f867b;
        if (eVar6 != null) {
            this.f878m -= eVar6.f916J[i9].c();
        }
        G.e eVar7 = this.f869d;
        if (eVar7 != null) {
            this.f878m -= eVar7.f916J[i9 + 1].c();
        }
        this.f868c = eVar;
        if (this.f881p == 0 && this.f882q) {
            this.f870e = eVar;
        } else {
            this.f870e = this.f866a;
        }
        this.f885t = this.f884s && this.f883r;
    }

    private static boolean c(G.e eVar, int i9) {
        if (eVar.O() == 8 || eVar.f919M[i9] != G.e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i10 = eVar.f959n[i9];
        return i10 == 0 || i10 == 3;
    }

    public void a() {
        if (!this.f887v) {
            b();
        }
        this.f887v = true;
    }
}
