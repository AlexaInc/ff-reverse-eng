package H;

import G.d;
import G.e;
import H.f;
import H.m;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class l extends m {

    /* renamed from: k, reason: collision with root package name */
    public f f825k;

    /* renamed from: l, reason: collision with root package name */
    g f826l;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f827a;

        static {
            int[] iArr = new int[m.b.values().length];
            f827a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f827a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f827a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(G.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f825k = fVar;
        this.f826l = null;
        this.f835h.f797e = f.a.TOP;
        this.f836i.f797e = f.a.BOTTOM;
        fVar.f797e = f.a.BASELINE;
        this.f833f = 1;
    }

    @Override // H.m, H.d
    public void a(d dVar) {
        float f5;
        float t5;
        float f6;
        int i5;
        int i6 = a.f827a[this.f837j.ordinal()];
        if (i6 == 1) {
            p(dVar);
        } else if (i6 == 2) {
            o(dVar);
        } else if (i6 == 3) {
            G.e eVar = this.f829b;
            n(dVar, eVar.f577C, eVar.f579E, 1);
            return;
        }
        g gVar = this.f832e;
        if (gVar.f795c && !gVar.f802j && this.f831d == e.b.MATCH_CONSTRAINT) {
            G.e eVar2 = this.f829b;
            int i7 = eVar2.f625m;
            if (i7 == 2) {
                G.e G5 = eVar2.G();
                if (G5 != null) {
                    if (G5.f611f.f832e.f802j) {
                        this.f832e.d((int) ((r7.f799g * this.f829b.f639t) + 0.5f));
                    }
                }
            } else if (i7 == 3 && eVar2.f609e.f832e.f802j) {
                int u5 = eVar2.u();
                if (u5 == -1) {
                    G.e eVar3 = this.f829b;
                    f5 = eVar3.f609e.f832e.f799g;
                    t5 = eVar3.t();
                } else if (u5 == 0) {
                    f6 = r7.f609e.f832e.f799g * this.f829b.t();
                    i5 = (int) (f6 + 0.5f);
                    this.f832e.d(i5);
                } else if (u5 != 1) {
                    i5 = 0;
                    this.f832e.d(i5);
                } else {
                    G.e eVar4 = this.f829b;
                    f5 = eVar4.f609e.f832e.f799g;
                    t5 = eVar4.t();
                }
                f6 = f5 / t5;
                i5 = (int) (f6 + 0.5f);
                this.f832e.d(i5);
            }
        }
        f fVar = this.f835h;
        if (fVar.f795c) {
            f fVar2 = this.f836i;
            if (fVar2.f795c) {
                if (fVar.f802j && fVar2.f802j && this.f832e.f802j) {
                    return;
                }
                if (!this.f832e.f802j && this.f831d == e.b.MATCH_CONSTRAINT) {
                    G.e eVar5 = this.f829b;
                    if (eVar5.f623l == 0 && !eVar5.X()) {
                        f fVar3 = (f) this.f835h.f804l.get(0);
                        f fVar4 = (f) this.f836i.f804l.get(0);
                        int i8 = fVar3.f799g;
                        f fVar5 = this.f835h;
                        int i9 = i8 + fVar5.f798f;
                        int i10 = fVar4.f799g + this.f836i.f798f;
                        fVar5.d(i9);
                        this.f836i.d(i10);
                        this.f832e.d(i10 - i9);
                        return;
                    }
                }
                if (!this.f832e.f802j && this.f831d == e.b.MATCH_CONSTRAINT && this.f828a == 1 && this.f835h.f804l.size() > 0 && this.f836i.f804l.size() > 0) {
                    f fVar6 = (f) this.f835h.f804l.get(0);
                    int i11 = (((f) this.f836i.f804l.get(0)).f799g + this.f836i.f798f) - (fVar6.f799g + this.f835h.f798f);
                    g gVar2 = this.f832e;
                    int i12 = gVar2.f814m;
                    if (i11 < i12) {
                        gVar2.d(i11);
                    } else {
                        gVar2.d(i12);
                    }
                }
                if (this.f832e.f802j && this.f835h.f804l.size() > 0 && this.f836i.f804l.size() > 0) {
                    f fVar7 = (f) this.f835h.f804l.get(0);
                    f fVar8 = (f) this.f836i.f804l.get(0);
                    int i13 = fVar7.f799g + this.f835h.f798f;
                    int i14 = fVar8.f799g + this.f836i.f798f;
                    float K5 = this.f829b.K();
                    if (fVar7 == fVar8) {
                        i13 = fVar7.f799g;
                        i14 = fVar8.f799g;
                        K5 = 0.5f;
                    }
                    this.f835h.d((int) (i13 + 0.5f + (((i14 - i13) - this.f832e.f799g) * K5)));
                    this.f836i.d(this.f835h.f799g + this.f832e.f799g);
                }
            }
        }
    }

    @Override // H.m
    void d() {
        G.e G5;
        G.e G6;
        G.e eVar = this.f829b;
        if (eVar.f601a) {
            this.f832e.d(eVar.v());
        }
        if (!this.f832e.f802j) {
            this.f831d = this.f829b.M();
            if (this.f829b.S()) {
                this.f826l = new H.a(this);
            }
            e.b bVar = this.f831d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (G6 = this.f829b.G()) != null && G6.M() == e.b.FIXED) {
                    int v5 = (G6.v() - this.f829b.f577C.c()) - this.f829b.f579E.c();
                    b(this.f835h, G6.f611f.f835h, this.f829b.f577C.c());
                    b(this.f836i, G6.f611f.f836i, -this.f829b.f579E.c());
                    this.f832e.d(v5);
                    return;
                }
                if (this.f831d == e.b.FIXED) {
                    this.f832e.d(this.f829b.v());
                }
            }
        } else if (this.f831d == e.b.MATCH_PARENT && (G5 = this.f829b.G()) != null && G5.M() == e.b.FIXED) {
            b(this.f835h, G5.f611f.f835h, this.f829b.f577C.c());
            b(this.f836i, G5.f611f.f836i, -this.f829b.f579E.c());
            return;
        }
        g gVar = this.f832e;
        boolean z5 = gVar.f802j;
        if (z5) {
            G.e eVar2 = this.f829b;
            if (eVar2.f601a) {
                G.d[] dVarArr = eVar2.f584J;
                G.d dVar = dVarArr[2];
                G.d dVar2 = dVar.f559d;
                if (dVar2 != null && dVarArr[3].f559d != null) {
                    if (eVar2.X()) {
                        this.f835h.f798f = this.f829b.f584J[2].c();
                        this.f836i.f798f = -this.f829b.f584J[3].c();
                    } else {
                        f h5 = h(this.f829b.f584J[2]);
                        if (h5 != null) {
                            b(this.f835h, h5, this.f829b.f584J[2].c());
                        }
                        f h6 = h(this.f829b.f584J[3]);
                        if (h6 != null) {
                            b(this.f836i, h6, -this.f829b.f584J[3].c());
                        }
                        this.f835h.f794b = true;
                        this.f836i.f794b = true;
                    }
                    if (this.f829b.S()) {
                        b(this.f825k, this.f835h, this.f829b.n());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f h7 = h(dVar);
                    if (h7 != null) {
                        b(this.f835h, h7, this.f829b.f584J[2].c());
                        b(this.f836i, this.f835h, this.f832e.f799g);
                        if (this.f829b.S()) {
                            b(this.f825k, this.f835h, this.f829b.n());
                            return;
                        }
                        return;
                    }
                    return;
                }
                G.d dVar3 = dVarArr[3];
                if (dVar3.f559d != null) {
                    f h8 = h(dVar3);
                    if (h8 != null) {
                        b(this.f836i, h8, -this.f829b.f584J[3].c());
                        b(this.f835h, this.f836i, -this.f832e.f799g);
                    }
                    if (this.f829b.S()) {
                        b(this.f825k, this.f835h, this.f829b.n());
                        return;
                    }
                    return;
                }
                G.d dVar4 = dVarArr[4];
                if (dVar4.f559d != null) {
                    f h9 = h(dVar4);
                    if (h9 != null) {
                        b(this.f825k, h9, 0);
                        b(this.f835h, this.f825k, -this.f829b.n());
                        b(this.f836i, this.f835h, this.f832e.f799g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof G.i) || eVar2.G() == null || this.f829b.m(d.b.CENTER).f559d != null) {
                    return;
                }
                b(this.f835h, this.f829b.G().f611f.f835h, this.f829b.R());
                b(this.f836i, this.f835h, this.f832e.f799g);
                if (this.f829b.S()) {
                    b(this.f825k, this.f835h, this.f829b.n());
                    return;
                }
                return;
            }
        }
        if (z5 || this.f831d != e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            G.e eVar3 = this.f829b;
            int i5 = eVar3.f625m;
            if (i5 == 2) {
                G.e G7 = eVar3.G();
                if (G7 != null) {
                    g gVar2 = G7.f611f.f832e;
                    this.f832e.f804l.add(gVar2);
                    gVar2.f803k.add(this.f832e);
                    g gVar3 = this.f832e;
                    gVar3.f794b = true;
                    gVar3.f803k.add(this.f835h);
                    this.f832e.f803k.add(this.f836i);
                }
            } else if (i5 == 3 && !eVar3.X()) {
                G.e eVar4 = this.f829b;
                if (eVar4.f623l != 3) {
                    g gVar4 = eVar4.f609e.f832e;
                    this.f832e.f804l.add(gVar4);
                    gVar4.f803k.add(this.f832e);
                    g gVar5 = this.f832e;
                    gVar5.f794b = true;
                    gVar5.f803k.add(this.f835h);
                    this.f832e.f803k.add(this.f836i);
                }
            }
        }
        G.e eVar5 = this.f829b;
        G.d[] dVarArr2 = eVar5.f584J;
        G.d dVar5 = dVarArr2[2];
        G.d dVar6 = dVar5.f559d;
        if (dVar6 != null && dVarArr2[3].f559d != null) {
            if (eVar5.X()) {
                this.f835h.f798f = this.f829b.f584J[2].c();
                this.f836i.f798f = -this.f829b.f584J[3].c();
            } else {
                f h10 = h(this.f829b.f584J[2]);
                f h11 = h(this.f829b.f584J[3]);
                h10.b(this);
                h11.b(this);
                this.f837j = m.b.CENTER;
            }
            if (this.f829b.S()) {
                c(this.f825k, this.f835h, 1, this.f826l);
            }
        } else if (dVar6 != null) {
            f h12 = h(dVar5);
            if (h12 != null) {
                b(this.f835h, h12, this.f829b.f584J[2].c());
                c(this.f836i, this.f835h, 1, this.f832e);
                if (this.f829b.S()) {
                    c(this.f825k, this.f835h, 1, this.f826l);
                }
                e.b bVar2 = this.f831d;
                e.b bVar3 = e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f829b.t() > 0.0f) {
                    j jVar = this.f829b.f609e;
                    if (jVar.f831d == bVar3) {
                        jVar.f832e.f803k.add(this.f832e);
                        this.f832e.f804l.add(this.f829b.f609e.f832e);
                        this.f832e.f793a = this;
                    }
                }
            }
        } else {
            G.d dVar7 = dVarArr2[3];
            if (dVar7.f559d != null) {
                f h13 = h(dVar7);
                if (h13 != null) {
                    b(this.f836i, h13, -this.f829b.f584J[3].c());
                    c(this.f835h, this.f836i, -1, this.f832e);
                    if (this.f829b.S()) {
                        c(this.f825k, this.f835h, 1, this.f826l);
                    }
                }
            } else {
                G.d dVar8 = dVarArr2[4];
                if (dVar8.f559d != null) {
                    f h14 = h(dVar8);
                    if (h14 != null) {
                        b(this.f825k, h14, 0);
                        c(this.f835h, this.f825k, -1, this.f826l);
                        c(this.f836i, this.f835h, 1, this.f832e);
                    }
                } else if (!(eVar5 instanceof G.i) && eVar5.G() != null) {
                    b(this.f835h, this.f829b.G().f611f.f835h, this.f829b.R());
                    c(this.f836i, this.f835h, 1, this.f832e);
                    if (this.f829b.S()) {
                        c(this.f825k, this.f835h, 1, this.f826l);
                    }
                    e.b bVar4 = this.f831d;
                    e.b bVar5 = e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f829b.t() > 0.0f) {
                        j jVar2 = this.f829b.f609e;
                        if (jVar2.f831d == bVar5) {
                            jVar2.f832e.f803k.add(this.f832e);
                            this.f832e.f804l.add(this.f829b.f609e.f832e);
                            this.f832e.f793a = this;
                        }
                    }
                }
            }
        }
        if (this.f832e.f804l.size() == 0) {
            this.f832e.f795c = true;
        }
    }

    @Override // H.m
    public void e() {
        f fVar = this.f835h;
        if (fVar.f802j) {
            this.f829b.G0(fVar.f799g);
        }
    }

    @Override // H.m
    void f() {
        this.f830c = null;
        this.f835h.c();
        this.f836i.c();
        this.f825k.c();
        this.f832e.c();
        this.f834g = false;
    }

    @Override // H.m
    boolean m() {
        return this.f831d != e.b.MATCH_CONSTRAINT || this.f829b.f625m == 0;
    }

    void q() {
        this.f834g = false;
        this.f835h.c();
        this.f835h.f802j = false;
        this.f836i.c();
        this.f836i.f802j = false;
        this.f825k.c();
        this.f825k.f802j = false;
        this.f832e.f802j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f829b.r();
    }
}
