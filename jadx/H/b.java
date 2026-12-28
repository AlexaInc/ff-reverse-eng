package H;

import G.d;
import G.e;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f769a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private a f770b = new a();

    /* renamed from: c, reason: collision with root package name */
    private G.f f771c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public e.b f772a;

        /* renamed from: b, reason: collision with root package name */
        public e.b f773b;

        /* renamed from: c, reason: collision with root package name */
        public int f774c;

        /* renamed from: d, reason: collision with root package name */
        public int f775d;

        /* renamed from: e, reason: collision with root package name */
        public int f776e;

        /* renamed from: f, reason: collision with root package name */
        public int f777f;

        /* renamed from: g, reason: collision with root package name */
        public int f778g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f779h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f780i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f781j;
    }

    /* renamed from: H.b$b, reason: collision with other inner class name */
    public interface InterfaceC0021b {
        void a();

        void b(G.e eVar, a aVar);
    }

    public b(G.f fVar) {
        this.f771c = fVar;
    }

    private boolean a(InterfaceC0021b interfaceC0021b, G.e eVar, boolean z5) {
        this.f770b.f772a = eVar.y();
        this.f770b.f773b = eVar.M();
        this.f770b.f774c = eVar.P();
        this.f770b.f775d = eVar.v();
        a aVar = this.f770b;
        aVar.f780i = false;
        aVar.f781j = z5;
        e.b bVar = aVar.f772a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z6 = bVar == bVar2;
        boolean z7 = aVar.f773b == bVar2;
        boolean z8 = z6 && eVar.f591Q > 0.0f;
        boolean z9 = z7 && eVar.f591Q > 0.0f;
        if (z8 && eVar.f627n[0] == 4) {
            aVar.f772a = e.b.FIXED;
        }
        if (z9 && eVar.f627n[1] == 4) {
            aVar.f773b = e.b.FIXED;
        }
        interfaceC0021b.b(eVar, aVar);
        eVar.E0(this.f770b.f776e);
        eVar.h0(this.f770b.f777f);
        eVar.g0(this.f770b.f779h);
        eVar.b0(this.f770b.f778g);
        a aVar2 = this.f770b;
        aVar2.f781j = false;
        return aVar2.f780i;
    }

    private void b(G.f fVar) {
        int size = fVar.f744w0.size();
        InterfaceC0021b U02 = fVar.U0();
        for (int i5 = 0; i5 < size; i5++) {
            G.e eVar = (G.e) fVar.f744w0.get(i5);
            if (!(eVar instanceof G.h) && (!eVar.f609e.f832e.f802j || !eVar.f611f.f832e.f802j)) {
                e.b s5 = eVar.s(0);
                e.b s6 = eVar.s(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (s5 != bVar || eVar.f623l == 1 || s6 != bVar || eVar.f625m == 1) {
                    a(U02, eVar, false);
                }
            }
        }
        U02.a();
    }

    private void c(G.f fVar, String str, int i5, int i6) {
        int E5 = fVar.E();
        int D5 = fVar.D();
        fVar.u0(0);
        fVar.t0(0);
        fVar.E0(i5);
        fVar.h0(i6);
        fVar.u0(E5);
        fVar.t0(D5);
        this.f771c.K0();
    }

    public long d(G.f fVar, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        boolean z5;
        int i14;
        long j5;
        boolean z6;
        boolean z7;
        int i15;
        InterfaceC0021b interfaceC0021b;
        boolean z8;
        int i16;
        boolean z9;
        boolean z10;
        boolean z11;
        int i17;
        InterfaceC0021b U02 = fVar.U0();
        int size = fVar.f744w0.size();
        int P5 = fVar.P();
        int v5 = fVar.v();
        boolean b5 = G.k.b(i5, 128);
        boolean z12 = b5 || G.k.b(i5, 64);
        if (z12) {
            for (int i18 = 0; i18 < size; i18++) {
                G.e eVar = (G.e) fVar.f744w0.get(i18);
                e.b y5 = eVar.y();
                e.b bVar = e.b.MATCH_CONSTRAINT;
                boolean z13 = (y5 == bVar) && (eVar.M() == bVar) && eVar.t() > 0.0f;
                if ((eVar.V() && z13) || ((eVar.X() && z13) || (eVar instanceof G.l) || eVar.V() || eVar.X())) {
                    z12 = false;
                    break;
                }
            }
        }
        if (z12) {
            boolean z14 = F.d.f425r;
        }
        if (z12 && ((i8 == 1073741824 && i10 == 1073741824) || b5)) {
            int min = Math.min(fVar.C(), i9);
            int min2 = Math.min(fVar.B(), i11);
            if (i8 == 1073741824 && fVar.P() != min) {
                fVar.E0(min);
                fVar.X0();
            }
            if (i10 == 1073741824 && fVar.v() != min2) {
                fVar.h0(min2);
                fVar.X0();
            }
            if (i8 == 1073741824 && i10 == 1073741824) {
                z5 = fVar.R0(b5);
                i14 = 2;
            } else {
                boolean S02 = fVar.S0(b5);
                if (i8 == 1073741824) {
                    z11 = S02 & fVar.T0(b5, 0);
                    i17 = 1;
                } else {
                    z11 = S02;
                    i17 = 0;
                }
                if (i10 == 1073741824) {
                    boolean T02 = fVar.T0(b5, 1) & z11;
                    i14 = i17 + 1;
                    z5 = T02;
                } else {
                    i14 = i17;
                    z5 = z11;
                }
            }
            if (z5) {
                fVar.I0(i8 == 1073741824, i10 == 1073741824);
            }
        } else {
            z5 = false;
            i14 = 0;
        }
        long j6 = 0;
        if (z5 && i14 == 2) {
            return 0L;
        }
        if (size > 0) {
            b(fVar);
        }
        int V02 = fVar.V0();
        int size2 = this.f769a.size();
        if (size > 0) {
            c(fVar, "First pass", P5, v5);
        }
        if (size2 > 0) {
            e.b y6 = fVar.y();
            e.b bVar2 = e.b.WRAP_CONTENT;
            boolean z15 = y6 == bVar2;
            boolean z16 = fVar.M() == bVar2;
            int max = Math.max(fVar.P(), this.f771c.E());
            int max2 = Math.max(fVar.v(), this.f771c.D());
            int i19 = 0;
            boolean z17 = false;
            while (i19 < size2) {
                long j7 = j6;
                G.e eVar2 = (G.e) this.f769a.get(i19);
                if (eVar2 instanceof G.l) {
                    int P6 = eVar2.P();
                    int v6 = eVar2.v();
                    boolean a5 = z17 | a(U02, eVar2, true);
                    z9 = z16;
                    int P7 = eVar2.P();
                    int v7 = eVar2.v();
                    if (P7 != P6) {
                        eVar2.E0(P7);
                        if (z15 && eVar2.I() > max) {
                            max = Math.max(max, eVar2.I() + eVar2.m(d.b.RIGHT).c());
                        }
                        z10 = true;
                    } else {
                        z10 = a5;
                    }
                    if (v7 != v6) {
                        eVar2.h0(v7);
                        if (z9 && eVar2.p() > max2) {
                            max2 = Math.max(max2, eVar2.p() + eVar2.m(d.b.BOTTOM).c());
                        }
                        z10 = true;
                    }
                    z17 = z10 | ((G.l) eVar2).V0();
                } else {
                    z9 = z16;
                }
                i19++;
                j6 = j7;
                z16 = z9;
            }
            j5 = j6;
            boolean z18 = z16;
            int i20 = 0;
            while (i20 < 2) {
                int i21 = 0;
                while (i21 < size2) {
                    G.e eVar3 = (G.e) this.f769a.get(i21);
                    if (((eVar3 instanceof G.i) && !(eVar3 instanceof G.l)) || (eVar3 instanceof G.h) || eVar3.O() == 8 || ((eVar3.f609e.f832e.f802j && eVar3.f611f.f832e.f802j) || (eVar3 instanceof G.l))) {
                        i15 = i20;
                        interfaceC0021b = U02;
                    } else {
                        int P8 = eVar3.P();
                        int v8 = eVar3.v();
                        int n5 = eVar3.n();
                        i15 = i20;
                        boolean a6 = z17 | a(U02, eVar3, true);
                        int P9 = eVar3.P();
                        interfaceC0021b = U02;
                        int v9 = eVar3.v();
                        if (P9 != P8) {
                            eVar3.E0(P9);
                            if (z15 && eVar3.I() > max) {
                                max = Math.max(max, eVar3.I() + eVar3.m(d.b.RIGHT).c());
                            }
                            z8 = true;
                        } else {
                            z8 = a6;
                        }
                        if (v9 != v8) {
                            eVar3.h0(v9);
                            if (z18 && eVar3.p() > max2) {
                                max2 = Math.max(max2, eVar3.p() + eVar3.m(d.b.BOTTOM).c());
                            }
                            z8 = true;
                        }
                        if (!eVar3.S() || n5 == eVar3.n()) {
                            z17 = z8;
                        } else {
                            i16 = 1;
                            z17 = true;
                            i21 += i16;
                            U02 = interfaceC0021b;
                            i20 = i15;
                        }
                    }
                    i16 = 1;
                    i21 += i16;
                    U02 = interfaceC0021b;
                    i20 = i15;
                }
                int i22 = i20;
                InterfaceC0021b interfaceC0021b2 = U02;
                if (z17) {
                    c(fVar, "intermediate pass", P5, v5);
                    z17 = false;
                }
                i20 = i22 + 1;
                U02 = interfaceC0021b2;
            }
            if (z17) {
                c(fVar, "2nd pass", P5, v5);
                if (fVar.P() < max) {
                    fVar.E0(max);
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (fVar.v() < max2) {
                    fVar.h0(max2);
                    z7 = true;
                } else {
                    z7 = z6;
                }
                if (z7) {
                    c(fVar, "3rd pass", P5, v5);
                }
            }
        } else {
            j5 = 0;
        }
        fVar.g1(V02);
        return j5;
    }

    public void e(G.f fVar) {
        int i5;
        this.f769a.clear();
        int size = fVar.f744w0.size();
        while (i5 < size) {
            G.e eVar = (G.e) fVar.f744w0.get(i5);
            e.b y5 = eVar.y();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (y5 != bVar) {
                e.b y6 = eVar.y();
                e.b bVar2 = e.b.MATCH_PARENT;
                i5 = (y6 == bVar2 || eVar.M() == bVar || eVar.M() == bVar2) ? 0 : i5 + 1;
            }
            this.f769a.add(eVar);
        }
        fVar.X0();
    }
}
