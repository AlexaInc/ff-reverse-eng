package G;

import G.e;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g extends l {

    /* renamed from: i1, reason: collision with root package name */
    private e[] f701i1;

    /* renamed from: L0, reason: collision with root package name */
    private int f678L0 = -1;

    /* renamed from: M0, reason: collision with root package name */
    private int f679M0 = -1;

    /* renamed from: N0, reason: collision with root package name */
    private int f680N0 = -1;

    /* renamed from: O0, reason: collision with root package name */
    private int f681O0 = -1;

    /* renamed from: P0, reason: collision with root package name */
    private int f682P0 = -1;

    /* renamed from: Q0, reason: collision with root package name */
    private int f683Q0 = -1;

    /* renamed from: R0, reason: collision with root package name */
    private float f684R0 = 0.5f;

    /* renamed from: S0, reason: collision with root package name */
    private float f685S0 = 0.5f;

    /* renamed from: T0, reason: collision with root package name */
    private float f686T0 = 0.5f;

    /* renamed from: U0, reason: collision with root package name */
    private float f687U0 = 0.5f;

    /* renamed from: V0, reason: collision with root package name */
    private float f688V0 = 0.5f;

    /* renamed from: W0, reason: collision with root package name */
    private float f689W0 = 0.5f;

    /* renamed from: X0, reason: collision with root package name */
    private int f690X0 = 0;

    /* renamed from: Y0, reason: collision with root package name */
    private int f691Y0 = 0;

    /* renamed from: Z0, reason: collision with root package name */
    private int f692Z0 = 2;

    /* renamed from: a1, reason: collision with root package name */
    private int f693a1 = 2;

    /* renamed from: b1, reason: collision with root package name */
    private int f694b1 = 0;

    /* renamed from: c1, reason: collision with root package name */
    private int f695c1 = -1;

    /* renamed from: d1, reason: collision with root package name */
    private int f696d1 = 0;

    /* renamed from: e1, reason: collision with root package name */
    private ArrayList f697e1 = new ArrayList();

    /* renamed from: f1, reason: collision with root package name */
    private e[] f698f1 = null;

    /* renamed from: g1, reason: collision with root package name */
    private e[] f699g1 = null;

    /* renamed from: h1, reason: collision with root package name */
    private int[] f700h1 = null;

    /* renamed from: j1, reason: collision with root package name */
    private int f702j1 = 0;

    private class a {

        /* renamed from: a, reason: collision with root package name */
        private int f703a;

        /* renamed from: d, reason: collision with root package name */
        private d f706d;

        /* renamed from: e, reason: collision with root package name */
        private d f707e;

        /* renamed from: f, reason: collision with root package name */
        private d f708f;

        /* renamed from: g, reason: collision with root package name */
        private d f709g;

        /* renamed from: h, reason: collision with root package name */
        private int f710h;

        /* renamed from: i, reason: collision with root package name */
        private int f711i;

        /* renamed from: j, reason: collision with root package name */
        private int f712j;

        /* renamed from: k, reason: collision with root package name */
        private int f713k;

        /* renamed from: q, reason: collision with root package name */
        private int f719q;

        /* renamed from: b, reason: collision with root package name */
        private e f704b = null;

        /* renamed from: c, reason: collision with root package name */
        int f705c = 0;

        /* renamed from: l, reason: collision with root package name */
        private int f714l = 0;

        /* renamed from: m, reason: collision with root package name */
        private int f715m = 0;

        /* renamed from: n, reason: collision with root package name */
        private int f716n = 0;

        /* renamed from: o, reason: collision with root package name */
        private int f717o = 0;

        /* renamed from: p, reason: collision with root package name */
        private int f718p = 0;

        public a(int i5, d dVar, d dVar2, d dVar3, d dVar4, int i6) {
            this.f710h = 0;
            this.f711i = 0;
            this.f712j = 0;
            this.f713k = 0;
            this.f719q = 0;
            this.f703a = i5;
            this.f706d = dVar;
            this.f707e = dVar2;
            this.f708f = dVar3;
            this.f709g = dVar4;
            this.f710h = g.this.P0();
            this.f711i = g.this.R0();
            this.f712j = g.this.Q0();
            this.f713k = g.this.O0();
            this.f719q = i6;
        }

        private void h() {
            this.f714l = 0;
            this.f715m = 0;
            this.f704b = null;
            this.f705c = 0;
            int i5 = this.f717o;
            for (int i6 = 0; i6 < i5 && this.f716n + i6 < g.this.f702j1; i6++) {
                e eVar = g.this.f701i1[this.f716n + i6];
                if (this.f703a == 0) {
                    int P5 = eVar.P();
                    int i7 = g.this.f690X0;
                    if (eVar.O() == 8) {
                        i7 = 0;
                    }
                    this.f714l += P5 + i7;
                    int A12 = g.this.A1(eVar, this.f719q);
                    if (this.f704b == null || this.f705c < A12) {
                        this.f704b = eVar;
                        this.f705c = A12;
                        this.f715m = A12;
                    }
                } else {
                    int B12 = g.this.B1(eVar, this.f719q);
                    int A13 = g.this.A1(eVar, this.f719q);
                    int i8 = g.this.f691Y0;
                    if (eVar.O() == 8) {
                        i8 = 0;
                    }
                    this.f715m += A13 + i8;
                    if (this.f704b == null || this.f705c < B12) {
                        this.f704b = eVar;
                        this.f705c = B12;
                        this.f714l = B12;
                    }
                }
            }
        }

        public void b(e eVar) {
            if (this.f703a == 0) {
                int B12 = g.this.B1(eVar, this.f719q);
                if (eVar.y() == e.b.MATCH_CONSTRAINT) {
                    this.f718p++;
                    B12 = 0;
                }
                this.f714l += B12 + (eVar.O() != 8 ? g.this.f690X0 : 0);
                int A12 = g.this.A1(eVar, this.f719q);
                if (this.f704b == null || this.f705c < A12) {
                    this.f704b = eVar;
                    this.f705c = A12;
                    this.f715m = A12;
                }
            } else {
                int B13 = g.this.B1(eVar, this.f719q);
                int A13 = g.this.A1(eVar, this.f719q);
                if (eVar.M() == e.b.MATCH_CONSTRAINT) {
                    this.f718p++;
                    A13 = 0;
                }
                this.f715m += A13 + (eVar.O() != 8 ? g.this.f691Y0 : 0);
                if (this.f704b == null || this.f705c < B13) {
                    this.f704b = eVar;
                    this.f705c = B13;
                    this.f714l = B13;
                }
            }
            this.f717o++;
        }

        public void c() {
            this.f705c = 0;
            this.f704b = null;
            this.f714l = 0;
            this.f715m = 0;
            this.f716n = 0;
            this.f717o = 0;
            this.f718p = 0;
        }

        public void d(boolean z5, int i5, boolean z6) {
            e eVar;
            int i6 = this.f717o;
            for (int i7 = 0; i7 < i6 && this.f716n + i7 < g.this.f702j1; i7++) {
                e eVar2 = g.this.f701i1[this.f716n + i7];
                if (eVar2 != null) {
                    eVar2.Z();
                }
            }
            if (i6 == 0 || this.f704b == null) {
                return;
            }
            boolean z7 = z6 && i5 == 0;
            int i8 = -1;
            int i9 = -1;
            for (int i10 = 0; i10 < i6; i10++) {
                int i11 = z5 ? (i6 - 1) - i10 : i10;
                if (this.f716n + i11 >= g.this.f702j1) {
                    break;
                }
                if (g.this.f701i1[this.f716n + i11].O() == 0) {
                    if (i8 == -1) {
                        i8 = i10;
                    }
                    i9 = i10;
                }
            }
            e eVar3 = null;
            if (this.f703a != 0) {
                e eVar4 = this.f704b;
                eVar4.j0(g.this.f678L0);
                int i12 = this.f710h;
                if (i5 > 0) {
                    i12 += g.this.f690X0;
                }
                if (z5) {
                    eVar4.f578D.a(this.f708f, i12);
                    if (z6) {
                        eVar4.f576B.a(this.f706d, this.f712j);
                    }
                    if (i5 > 0) {
                        this.f708f.f557b.f576B.a(eVar4.f578D, 0);
                    }
                } else {
                    eVar4.f576B.a(this.f706d, i12);
                    if (z6) {
                        eVar4.f578D.a(this.f708f, this.f712j);
                    }
                    if (i5 > 0) {
                        this.f706d.f557b.f578D.a(eVar4.f576B, 0);
                    }
                }
                int i13 = 0;
                while (i13 < i6 && this.f716n + i13 < g.this.f702j1) {
                    e eVar5 = g.this.f701i1[this.f716n + i13];
                    if (i13 == 0) {
                        eVar5.j(eVar5.f577C, this.f707e, this.f711i);
                        int i14 = g.this.f679M0;
                        float f5 = g.this.f685S0;
                        if (this.f716n == 0 && g.this.f681O0 != -1) {
                            i14 = g.this.f681O0;
                            f5 = g.this.f687U0;
                        } else if (z6 && g.this.f683Q0 != -1) {
                            i14 = g.this.f683Q0;
                            f5 = g.this.f689W0;
                        }
                        eVar5.y0(i14);
                        eVar5.x0(f5);
                    }
                    if (i13 == i6 - 1) {
                        eVar5.j(eVar5.f579E, this.f709g, this.f713k);
                    }
                    if (eVar3 != null) {
                        eVar5.f577C.a(eVar3.f579E, g.this.f691Y0);
                        if (i13 == i8) {
                            eVar5.f577C.n(this.f711i);
                        }
                        eVar3.f579E.a(eVar5.f577C, 0);
                        if (i13 == i9 + 1) {
                            eVar3.f579E.n(this.f713k);
                        }
                    }
                    if (eVar5 != eVar4) {
                        if (z5) {
                            int i15 = g.this.f692Z0;
                            if (i15 == 0) {
                                eVar5.f578D.a(eVar4.f578D, 0);
                            } else if (i15 == 1) {
                                eVar5.f576B.a(eVar4.f576B, 0);
                            } else if (i15 == 2) {
                                eVar5.f576B.a(eVar4.f576B, 0);
                                eVar5.f578D.a(eVar4.f578D, 0);
                            }
                        } else {
                            int i16 = g.this.f692Z0;
                            if (i16 == 0) {
                                eVar5.f576B.a(eVar4.f576B, 0);
                            } else if (i16 == 1) {
                                eVar5.f578D.a(eVar4.f578D, 0);
                            } else if (i16 == 2) {
                                if (z7) {
                                    eVar5.f576B.a(this.f706d, this.f710h);
                                    eVar5.f578D.a(this.f708f, this.f712j);
                                } else {
                                    eVar5.f576B.a(eVar4.f576B, 0);
                                    eVar5.f578D.a(eVar4.f578D, 0);
                                }
                            }
                            i13++;
                            eVar3 = eVar5;
                        }
                    }
                    i13++;
                    eVar3 = eVar5;
                }
                return;
            }
            e eVar6 = this.f704b;
            eVar6.y0(g.this.f679M0);
            int i17 = this.f711i;
            if (i5 > 0) {
                i17 += g.this.f691Y0;
            }
            eVar6.f577C.a(this.f707e, i17);
            if (z6) {
                eVar6.f579E.a(this.f709g, this.f713k);
            }
            if (i5 > 0) {
                this.f707e.f557b.f579E.a(eVar6.f577C, 0);
            }
            if (g.this.f693a1 == 3 && !eVar6.S()) {
                for (int i18 = 0; i18 < i6; i18++) {
                    int i19 = z5 ? (i6 - 1) - i18 : i18;
                    if (this.f716n + i19 >= g.this.f702j1) {
                        break;
                    }
                    eVar = g.this.f701i1[this.f716n + i19];
                    if (eVar.S()) {
                        break;
                    }
                }
            }
            eVar = eVar6;
            int i20 = 0;
            while (i20 < i6) {
                int i21 = z5 ? (i6 - 1) - i20 : i20;
                if (this.f716n + i21 >= g.this.f702j1) {
                    return;
                }
                e eVar7 = g.this.f701i1[this.f716n + i21];
                if (i20 == 0) {
                    eVar7.j(eVar7.f576B, this.f706d, this.f710h);
                }
                if (i21 == 0) {
                    int i22 = g.this.f678L0;
                    float f6 = g.this.f684R0;
                    if (this.f716n == 0 && g.this.f680N0 != -1) {
                        i22 = g.this.f680N0;
                        f6 = g.this.f686T0;
                    } else if (z6 && g.this.f682P0 != -1) {
                        i22 = g.this.f682P0;
                        f6 = g.this.f688V0;
                    }
                    eVar7.j0(i22);
                    eVar7.i0(f6);
                }
                if (i20 == i6 - 1) {
                    eVar7.j(eVar7.f578D, this.f708f, this.f712j);
                }
                if (eVar3 != null) {
                    eVar7.f576B.a(eVar3.f578D, g.this.f690X0);
                    if (i20 == i8) {
                        eVar7.f576B.n(this.f710h);
                    }
                    eVar3.f578D.a(eVar7.f576B, 0);
                    if (i20 == i9 + 1) {
                        eVar3.f578D.n(this.f712j);
                    }
                }
                if (eVar7 != eVar6) {
                    if (g.this.f693a1 == 3 && eVar.S() && eVar7 != eVar && eVar7.S()) {
                        eVar7.f580F.a(eVar.f580F, 0);
                    } else {
                        int i23 = g.this.f693a1;
                        if (i23 == 0) {
                            eVar7.f577C.a(eVar6.f577C, 0);
                        } else if (i23 == 1) {
                            eVar7.f579E.a(eVar6.f579E, 0);
                        } else if (z7) {
                            eVar7.f577C.a(this.f707e, this.f711i);
                            eVar7.f579E.a(this.f709g, this.f713k);
                        } else {
                            eVar7.f577C.a(eVar6.f577C, 0);
                            eVar7.f579E.a(eVar6.f579E, 0);
                        }
                    }
                }
                i20++;
                eVar3 = eVar7;
            }
        }

        public int e() {
            return this.f703a == 1 ? this.f715m - g.this.f691Y0 : this.f715m;
        }

        public int f() {
            return this.f703a == 0 ? this.f714l - g.this.f690X0 : this.f714l;
        }

        public void g(int i5) {
            int i6 = this.f718p;
            if (i6 == 0) {
                return;
            }
            int i7 = this.f717o;
            int i8 = i5 / i6;
            for (int i9 = 0; i9 < i7 && this.f716n + i9 < g.this.f702j1; i9++) {
                e eVar = g.this.f701i1[this.f716n + i9];
                if (this.f703a == 0) {
                    if (eVar != null && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.f623l == 0) {
                        g.this.T0(eVar, e.b.FIXED, i8, eVar.M(), eVar.v());
                    }
                } else if (eVar != null && eVar.M() == e.b.MATCH_CONSTRAINT && eVar.f625m == 0) {
                    int i10 = i8;
                    g.this.T0(eVar, eVar.y(), eVar.P(), e.b.FIXED, i10);
                    i8 = i10;
                }
            }
            h();
        }

        public void i(int i5) {
            this.f716n = i5;
        }

        public void j(int i5, d dVar, d dVar2, d dVar3, d dVar4, int i6, int i7, int i8, int i9, int i10) {
            this.f703a = i5;
            this.f706d = dVar;
            this.f707e = dVar2;
            this.f708f = dVar3;
            this.f709g = dVar4;
            this.f710h = i6;
            this.f711i = i7;
            this.f712j = i8;
            this.f713k = i9;
            this.f719q = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A1(e eVar, int i5) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.M() == e.b.MATCH_CONSTRAINT) {
            int i6 = eVar.f625m;
            if (i6 == 0) {
                return 0;
            }
            if (i6 == 2) {
                int i7 = (int) (eVar.f639t * i5);
                if (i7 != eVar.v()) {
                    T0(eVar, eVar.y(), eVar.P(), e.b.FIXED, i7);
                }
                return i7;
            }
            eVar2 = eVar;
            if (i6 == 1) {
                return eVar2.v();
            }
            if (i6 == 3) {
                return (int) ((eVar2.P() * eVar2.f591Q) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B1(e eVar, int i5) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.y() == e.b.MATCH_CONSTRAINT) {
            int i6 = eVar.f623l;
            if (i6 == 0) {
                return 0;
            }
            if (i6 == 2) {
                int i7 = (int) (eVar.f633q * i5);
                if (i7 != eVar.P()) {
                    T0(eVar, e.b.FIXED, i7, eVar.M(), eVar.v());
                }
                return i7;
            }
            eVar2 = eVar;
            if (i6 == 1) {
                return eVar2.P();
            }
            if (i6 == 3) {
                return (int) ((eVar2.v() * eVar2.f591Q) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.P();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x010d -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x010f -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0115 -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0117 -> B:22:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void C1(G.e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G.g.C1(G.e[], int, int, int, int[]):void");
    }

    private void D1(e[] eVarArr, int i5, int i6, int i7, int[] iArr) {
        int i8;
        g gVar;
        int i9;
        d dVar;
        int i10;
        g gVar2 = this;
        if (i5 == 0) {
            return;
        }
        gVar2.f697e1.clear();
        int i11 = i7;
        a aVar = gVar2.new a(i6, gVar2.f576B, gVar2.f577C, gVar2.f578D, gVar2.f579E, i11);
        gVar2.f697e1.add(aVar);
        if (i6 == 0) {
            i8 = 0;
            int i12 = 0;
            int i13 = 0;
            while (i13 < i5) {
                e eVar = eVarArr[i13];
                int B12 = gVar2.B1(eVar, i11);
                if (eVar.y() == e.b.MATCH_CONSTRAINT) {
                    i8++;
                }
                int i14 = i8;
                boolean z5 = (i12 == i11 || (gVar2.f690X0 + i12) + B12 > i11) && aVar.f704b != null;
                if (!z5 && i13 > 0 && (i10 = gVar2.f695c1) > 0 && i13 % i10 == 0) {
                    z5 = true;
                }
                if (z5) {
                    aVar = gVar2.new a(i6, gVar2.f576B, gVar2.f577C, gVar2.f578D, gVar2.f579E, i11);
                    aVar.i(i13);
                    gVar2.f697e1.add(aVar);
                } else if (i13 > 0) {
                    i12 += gVar2.f690X0 + B12;
                    aVar.b(eVar);
                    i13++;
                    i8 = i14;
                }
                i12 = B12;
                aVar.b(eVar);
                i13++;
                i8 = i14;
            }
        } else {
            i8 = 0;
            int i15 = 0;
            int i16 = 0;
            while (i16 < i5) {
                e eVar2 = eVarArr[i16];
                int A12 = gVar2.A1(eVar2, i11);
                if (eVar2.M() == e.b.MATCH_CONSTRAINT) {
                    i8++;
                }
                int i17 = i8;
                boolean z6 = (i15 == i11 || (gVar2.f691Y0 + i15) + A12 > i11) && aVar.f704b != null;
                if (!z6 && i16 > 0 && (i9 = gVar2.f695c1) > 0 && i16 % i9 == 0) {
                    z6 = true;
                }
                if (z6) {
                    aVar = gVar2.new a(i6, gVar2.f576B, gVar2.f577C, gVar2.f578D, gVar2.f579E, i11);
                    gVar = gVar2;
                    aVar.i(i16);
                    gVar.f697e1.add(aVar);
                } else {
                    gVar = gVar2;
                    if (i16 > 0) {
                        i15 += gVar.f691Y0 + A12;
                        aVar.b(eVar2);
                        i16++;
                        i11 = i7;
                        i8 = i17;
                        gVar2 = gVar;
                    }
                }
                i15 = A12;
                aVar.b(eVar2);
                i16++;
                i11 = i7;
                i8 = i17;
                gVar2 = gVar;
            }
        }
        g gVar3 = gVar2;
        int size = gVar3.f697e1.size();
        d dVar2 = gVar3.f576B;
        d dVar3 = gVar3.f577C;
        d dVar4 = gVar3.f578D;
        d dVar5 = gVar3.f579E;
        int P02 = gVar3.P0();
        int R02 = gVar3.R0();
        int Q02 = gVar3.Q0();
        int O02 = gVar3.O0();
        e.b y5 = gVar3.y();
        e.b bVar = e.b.WRAP_CONTENT;
        boolean z7 = y5 == bVar || gVar3.M() == bVar;
        if (i8 > 0 && z7) {
            for (int i18 = 0; i18 < size; i18++) {
                a aVar2 = (a) gVar3.f697e1.get(i18);
                if (i6 == 0) {
                    aVar2.g(i7 - aVar2.f());
                } else {
                    aVar2.g(i7 - aVar2.e());
                }
            }
        }
        d dVar6 = dVar2;
        int i19 = O02;
        int i20 = 0;
        int i21 = Q02;
        int i22 = R02;
        int i23 = P02;
        d dVar7 = dVar5;
        d dVar8 = dVar4;
        d dVar9 = dVar3;
        int i24 = 0;
        for (int i25 = 0; i25 < size; i25++) {
            a aVar3 = (a) gVar3.f697e1.get(i25);
            if (i6 == 0) {
                if (i25 < size - 1) {
                    dVar7 = ((a) gVar3.f697e1.get(i25 + 1)).f704b.f577C;
                    i19 = 0;
                } else {
                    dVar7 = gVar3.f579E;
                    i19 = gVar3.O0();
                }
                d dVar10 = aVar3.f704b.f579E;
                int i26 = i24;
                aVar3.j(i6, dVar6, dVar9, dVar8, dVar7, i23, i22, i21, i19, i7);
                int max = Math.max(i20, aVar3.f());
                int e5 = aVar3.e() + i26;
                if (i25 > 0) {
                    e5 += gVar3.f691Y0;
                }
                i24 = e5;
                i20 = max;
                dVar9 = dVar10;
                i22 = 0;
            } else {
                int i27 = i20;
                int i28 = i24;
                if (i25 < size - 1) {
                    dVar = ((a) gVar3.f697e1.get(i25 + 1)).f704b.f576B;
                    i21 = 0;
                } else {
                    dVar = gVar3.f578D;
                    i21 = gVar3.Q0();
                }
                dVar8 = dVar;
                d dVar11 = aVar3.f704b.f578D;
                aVar3.j(i6, dVar6, dVar9, dVar8, dVar7, i23, i22, i21, i19, i7);
                int f5 = aVar3.f() + i27;
                int max2 = Math.max(i28, aVar3.e());
                if (i25 > 0) {
                    f5 += gVar3.f690X0;
                }
                int i29 = f5;
                i24 = max2;
                i20 = i29;
                dVar6 = dVar11;
                i23 = 0;
            }
        }
        iArr[0] = i20;
        iArr[1] = i24;
    }

    private void E1(e[] eVarArr, int i5, int i6, int i7, int[] iArr) {
        a aVar;
        if (i5 == 0) {
            return;
        }
        if (this.f697e1.size() == 0) {
            aVar = new a(i6, this.f576B, this.f577C, this.f578D, this.f579E, i7);
            this.f697e1.add(aVar);
        } else {
            a aVar2 = (a) this.f697e1.get(0);
            aVar2.c();
            aVar2.j(i6, this.f576B, this.f577C, this.f578D, this.f579E, P0(), R0(), Q0(), O0(), i7);
            aVar = aVar2;
        }
        for (int i8 = 0; i8 < i5; i8++) {
            aVar.b(eVarArr[i8]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    private void z1(boolean z5) {
        e eVar;
        if (this.f700h1 == null || this.f699g1 == null || this.f698f1 == null) {
            return;
        }
        for (int i5 = 0; i5 < this.f702j1; i5++) {
            this.f701i1[i5].Z();
        }
        int[] iArr = this.f700h1;
        int i6 = iArr[0];
        int i7 = iArr[1];
        e eVar2 = null;
        for (int i8 = 0; i8 < i6; i8++) {
            e eVar3 = this.f699g1[z5 ? (i6 - i8) - 1 : i8];
            if (eVar3 != null && eVar3.O() != 8) {
                if (i8 == 0) {
                    eVar3.j(eVar3.f576B, this.f576B, P0());
                    eVar3.j0(this.f678L0);
                    eVar3.i0(this.f684R0);
                }
                if (i8 == i6 - 1) {
                    eVar3.j(eVar3.f578D, this.f578D, Q0());
                }
                if (i8 > 0) {
                    eVar3.j(eVar3.f576B, eVar2.f578D, this.f690X0);
                    eVar2.j(eVar2.f578D, eVar3.f576B, 0);
                }
                eVar2 = eVar3;
            }
        }
        for (int i9 = 0; i9 < i7; i9++) {
            e eVar4 = this.f698f1[i9];
            if (eVar4 != null && eVar4.O() != 8) {
                if (i9 == 0) {
                    eVar4.j(eVar4.f577C, this.f577C, R0());
                    eVar4.y0(this.f679M0);
                    eVar4.x0(this.f685S0);
                }
                if (i9 == i7 - 1) {
                    eVar4.j(eVar4.f579E, this.f579E, O0());
                }
                if (i9 > 0) {
                    eVar4.j(eVar4.f577C, eVar2.f579E, this.f691Y0);
                    eVar2.j(eVar2.f579E, eVar4.f577C, 0);
                }
                eVar2 = eVar4;
            }
        }
        for (int i10 = 0; i10 < i6; i10++) {
            for (int i11 = 0; i11 < i7; i11++) {
                int i12 = (i11 * i6) + i10;
                if (this.f696d1 == 1) {
                    i12 = (i10 * i7) + i11;
                }
                e[] eVarArr = this.f701i1;
                if (i12 < eVarArr.length && (eVar = eVarArr[i12]) != null && eVar.O() != 8) {
                    e eVar5 = this.f699g1[i10];
                    e eVar6 = this.f698f1[i11];
                    if (eVar != eVar5) {
                        eVar.j(eVar.f576B, eVar5.f576B, 0);
                        eVar.j(eVar.f578D, eVar5.f578D, 0);
                    }
                    if (eVar != eVar6) {
                        eVar.j(eVar.f577C, eVar6.f577C, 0);
                        eVar.j(eVar.f579E, eVar6.f579E, 0);
                    }
                }
            }
        }
    }

    public void F1(float f5) {
        this.f686T0 = f5;
    }

    public void G1(int i5) {
        this.f680N0 = i5;
    }

    public void H1(float f5) {
        this.f687U0 = f5;
    }

    public void I1(int i5) {
        this.f681O0 = i5;
    }

    public void J1(int i5) {
        this.f692Z0 = i5;
    }

    public void K1(float f5) {
        this.f684R0 = f5;
    }

    public void L1(int i5) {
        this.f690X0 = i5;
    }

    public void M1(int i5) {
        this.f678L0 = i5;
    }

    public void N1(float f5) {
        this.f688V0 = f5;
    }

    public void O1(int i5) {
        this.f682P0 = i5;
    }

    public void P1(float f5) {
        this.f689W0 = f5;
    }

    public void Q1(int i5) {
        this.f683Q0 = i5;
    }

    public void R1(int i5) {
        this.f695c1 = i5;
    }

    @Override // G.l
    public void S0(int i5, int i6, int i7, int i8) {
        int i9;
        e[] eVarArr;
        if (this.f729x0 > 0 && !U0()) {
            X0(0, 0);
            W0(false);
            return;
        }
        int P02 = P0();
        int Q02 = Q0();
        int R02 = R0();
        int O02 = O0();
        int[] iArr = new int[2];
        int i10 = (i6 - P02) - Q02;
        int i11 = this.f696d1;
        if (i11 == 1) {
            i10 = (i8 - R02) - O02;
        }
        int i12 = i10;
        if (i11 == 0) {
            if (this.f678L0 == -1) {
                this.f678L0 = 0;
            }
            if (this.f679M0 == -1) {
                this.f679M0 = 0;
            }
        } else {
            if (this.f678L0 == -1) {
                this.f678L0 = 0;
            }
            if (this.f679M0 == -1) {
                this.f679M0 = 0;
            }
        }
        e[] eVarArr2 = this.f728w0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i9 = this.f729x0;
            if (i13 >= i9) {
                break;
            }
            if (this.f728w0[i13].O() == 8) {
                i14++;
            }
            i13++;
        }
        if (i14 > 0) {
            e[] eVarArr3 = new e[i9 - i14];
            int i15 = 0;
            i9 = 0;
            while (i15 < this.f729x0) {
                e eVar = this.f728w0[i15];
                e[] eVarArr4 = eVarArr3;
                if (eVar.O() != 8) {
                    eVarArr4[i9] = eVar;
                    i9++;
                }
                i15++;
                eVarArr3 = eVarArr4;
            }
            eVarArr = eVarArr3;
        } else {
            eVarArr = eVarArr2;
        }
        int i16 = i9;
        this.f701i1 = eVarArr;
        this.f702j1 = i16;
        int i17 = this.f694b1;
        if (i17 == 0) {
            E1(eVarArr, i16, this.f696d1, i12, iArr);
        } else if (i17 == 1) {
            D1(eVarArr, i16, this.f696d1, i12, iArr);
        } else if (i17 == 2) {
            C1(eVarArr, i16, this.f696d1, i12, iArr);
        }
        int i18 = iArr[0] + P02 + Q02;
        int i19 = iArr[1] + R02 + O02;
        if (i5 == 1073741824) {
            i18 = i6;
        } else if (i5 == Integer.MIN_VALUE) {
            i18 = Math.min(i18, i6);
        } else if (i5 != 0) {
            i18 = 0;
        }
        if (i7 == 1073741824) {
            i19 = i8;
        } else if (i7 == Integer.MIN_VALUE) {
            i19 = Math.min(i19, i8);
        } else if (i7 != 0) {
            i19 = 0;
        }
        X0(i18, i19);
        E0(i18);
        h0(i19);
        W0(this.f729x0 > 0);
    }

    public void S1(int i5) {
        this.f696d1 = i5;
    }

    public void T1(int i5) {
        this.f693a1 = i5;
    }

    public void U1(float f5) {
        this.f685S0 = f5;
    }

    public void V1(int i5) {
        this.f691Y0 = i5;
    }

    public void W1(int i5) {
        this.f679M0 = i5;
    }

    public void X1(int i5) {
        this.f694b1 = i5;
    }

    @Override // G.e
    public void f(F.d dVar) {
        super.f(dVar);
        boolean a12 = G() != null ? ((f) G()).a1() : false;
        int i5 = this.f694b1;
        if (i5 != 0) {
            if (i5 == 1) {
                int size = this.f697e1.size();
                int i6 = 0;
                while (i6 < size) {
                    ((a) this.f697e1.get(i6)).d(a12, i6, i6 == size + (-1));
                    i6++;
                }
            } else if (i5 == 2) {
                z1(a12);
            }
        } else if (this.f697e1.size() > 0) {
            ((a) this.f697e1.get(0)).d(a12, 0, true);
        }
        W0(false);
    }
}
