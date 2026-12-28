package H;

import G.d;
import G.e;
import H.f;
import H.m;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j extends m {

    /* renamed from: k, reason: collision with root package name */
    private static int[] f815k = new int[2];

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f816a;

        static {
            int[] iArr = new int[m.b.values().length];
            f816a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f816a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f816a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(G.e eVar) {
        super(eVar);
        this.f835h.f797e = f.a.LEFT;
        this.f836i.f797e = f.a.RIGHT;
        this.f833f = 0;
    }

    private void q(int[] iArr, int i5, int i6, int i7, int i8, float f5, int i9) {
        int i10 = i6 - i5;
        int i11 = i8 - i7;
        if (i9 != -1) {
            if (i9 == 0) {
                iArr[0] = (int) ((i11 * f5) + 0.5f);
                iArr[1] = i11;
                return;
            } else {
                if (i9 != 1) {
                    return;
                }
                iArr[0] = i10;
                iArr[1] = (int) ((i10 * f5) + 0.5f);
                return;
            }
        }
        int i12 = (int) ((i11 * f5) + 0.5f);
        int i13 = (int) ((i10 / f5) + 0.5f);
        if (i12 <= i10) {
            iArr[0] = i12;
            iArr[1] = i11;
        } else if (i13 <= i11) {
            iArr[0] = i10;
            iArr[1] = i13;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x02a8, code lost:
    
        if (r7 != 1) goto L131;
     */
    @Override // H.m, H.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(H.d r14) {
        /*
            Method dump skipped, instructions count: 1075
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H.j.a(H.d):void");
    }

    @Override // H.m
    void d() {
        G.e G5;
        G.e G6;
        G.e eVar = this.f829b;
        if (eVar.f601a) {
            this.f832e.d(eVar.P());
        }
        if (this.f832e.f802j) {
            e.b bVar = this.f831d;
            e.b bVar2 = e.b.MATCH_PARENT;
            if (bVar == bVar2 && (((G5 = this.f829b.G()) != null && G5.y() == e.b.FIXED) || G5.y() == bVar2)) {
                b(this.f835h, G5.f609e.f835h, this.f829b.f576B.c());
                b(this.f836i, G5.f609e.f836i, -this.f829b.f578D.c());
                return;
            }
        } else {
            e.b y5 = this.f829b.y();
            this.f831d = y5;
            if (y5 != e.b.MATCH_CONSTRAINT) {
                e.b bVar3 = e.b.MATCH_PARENT;
                if (y5 == bVar3 && (((G6 = this.f829b.G()) != null && G6.y() == e.b.FIXED) || G6.y() == bVar3)) {
                    int P5 = (G6.P() - this.f829b.f576B.c()) - this.f829b.f578D.c();
                    b(this.f835h, G6.f609e.f835h, this.f829b.f576B.c());
                    b(this.f836i, G6.f609e.f836i, -this.f829b.f578D.c());
                    this.f832e.d(P5);
                    return;
                }
                if (this.f831d == e.b.FIXED) {
                    this.f832e.d(this.f829b.P());
                }
            }
        }
        g gVar = this.f832e;
        if (gVar.f802j) {
            G.e eVar2 = this.f829b;
            if (eVar2.f601a) {
                G.d[] dVarArr = eVar2.f584J;
                G.d dVar = dVarArr[0];
                G.d dVar2 = dVar.f559d;
                if (dVar2 != null && dVarArr[1].f559d != null) {
                    if (eVar2.V()) {
                        this.f835h.f798f = this.f829b.f584J[0].c();
                        this.f836i.f798f = -this.f829b.f584J[1].c();
                        return;
                    }
                    f h5 = h(this.f829b.f584J[0]);
                    if (h5 != null) {
                        b(this.f835h, h5, this.f829b.f584J[0].c());
                    }
                    f h6 = h(this.f829b.f584J[1]);
                    if (h6 != null) {
                        b(this.f836i, h6, -this.f829b.f584J[1].c());
                    }
                    this.f835h.f794b = true;
                    this.f836i.f794b = true;
                    return;
                }
                if (dVar2 != null) {
                    f h7 = h(dVar);
                    if (h7 != null) {
                        b(this.f835h, h7, this.f829b.f584J[0].c());
                        b(this.f836i, this.f835h, this.f832e.f799g);
                        return;
                    }
                    return;
                }
                G.d dVar3 = dVarArr[1];
                if (dVar3.f559d != null) {
                    f h8 = h(dVar3);
                    if (h8 != null) {
                        b(this.f836i, h8, -this.f829b.f584J[1].c());
                        b(this.f835h, this.f836i, -this.f832e.f799g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof G.i) || eVar2.G() == null || this.f829b.m(d.b.CENTER).f559d != null) {
                    return;
                }
                b(this.f835h, this.f829b.G().f609e.f835h, this.f829b.Q());
                b(this.f836i, this.f835h, this.f832e.f799g);
                return;
            }
        }
        if (this.f831d == e.b.MATCH_CONSTRAINT) {
            G.e eVar3 = this.f829b;
            int i5 = eVar3.f623l;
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
            } else if (i5 == 3) {
                if (eVar3.f625m == 3) {
                    this.f835h.f793a = this;
                    this.f836i.f793a = this;
                    l lVar = eVar3.f611f;
                    lVar.f835h.f793a = this;
                    lVar.f836i.f793a = this;
                    gVar.f793a = this;
                    if (eVar3.X()) {
                        this.f832e.f804l.add(this.f829b.f611f.f832e);
                        this.f829b.f611f.f832e.f803k.add(this.f832e);
                        l lVar2 = this.f829b.f611f;
                        lVar2.f832e.f793a = this;
                        this.f832e.f804l.add(lVar2.f835h);
                        this.f832e.f804l.add(this.f829b.f611f.f836i);
                        this.f829b.f611f.f835h.f803k.add(this.f832e);
                        this.f829b.f611f.f836i.f803k.add(this.f832e);
                    } else if (this.f829b.V()) {
                        this.f829b.f611f.f832e.f804l.add(this.f832e);
                        this.f832e.f803k.add(this.f829b.f611f.f832e);
                    } else {
                        this.f829b.f611f.f832e.f804l.add(this.f832e);
                    }
                } else {
                    g gVar4 = eVar3.f611f.f832e;
                    gVar.f804l.add(gVar4);
                    gVar4.f803k.add(this.f832e);
                    this.f829b.f611f.f835h.f803k.add(this.f832e);
                    this.f829b.f611f.f836i.f803k.add(this.f832e);
                    g gVar5 = this.f832e;
                    gVar5.f794b = true;
                    gVar5.f803k.add(this.f835h);
                    this.f832e.f803k.add(this.f836i);
                    this.f835h.f804l.add(this.f832e);
                    this.f836i.f804l.add(this.f832e);
                }
            }
        }
        G.e eVar4 = this.f829b;
        G.d[] dVarArr2 = eVar4.f584J;
        G.d dVar4 = dVarArr2[0];
        G.d dVar5 = dVar4.f559d;
        if (dVar5 != null && dVarArr2[1].f559d != null) {
            if (eVar4.V()) {
                this.f835h.f798f = this.f829b.f584J[0].c();
                this.f836i.f798f = -this.f829b.f584J[1].c();
                return;
            }
            f h9 = h(this.f829b.f584J[0]);
            f h10 = h(this.f829b.f584J[1]);
            h9.b(this);
            h10.b(this);
            this.f837j = m.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f h11 = h(dVar4);
            if (h11 != null) {
                b(this.f835h, h11, this.f829b.f584J[0].c());
                c(this.f836i, this.f835h, 1, this.f832e);
                return;
            }
            return;
        }
        G.d dVar6 = dVarArr2[1];
        if (dVar6.f559d != null) {
            f h12 = h(dVar6);
            if (h12 != null) {
                b(this.f836i, h12, -this.f829b.f584J[1].c());
                c(this.f835h, this.f836i, -1, this.f832e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof G.i) || eVar4.G() == null) {
            return;
        }
        b(this.f835h, this.f829b.G().f609e.f835h, this.f829b.Q());
        c(this.f836i, this.f835h, 1, this.f832e);
    }

    @Override // H.m
    public void e() {
        f fVar = this.f835h;
        if (fVar.f802j) {
            this.f829b.F0(fVar.f799g);
        }
    }

    @Override // H.m
    void f() {
        this.f830c = null;
        this.f835h.c();
        this.f836i.c();
        this.f832e.c();
        this.f834g = false;
    }

    @Override // H.m
    boolean m() {
        return this.f831d != e.b.MATCH_CONSTRAINT || this.f829b.f623l == 0;
    }

    void r() {
        this.f834g = false;
        this.f835h.c();
        this.f835h.f802j = false;
        this.f836i.c();
        this.f836i.f802j = false;
        this.f832e.f802j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f829b.r();
    }
}
