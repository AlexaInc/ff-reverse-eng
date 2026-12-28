package H;

import G.e;
import H.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private G.f f784a;

    /* renamed from: d, reason: collision with root package name */
    private G.f f787d;

    /* renamed from: b, reason: collision with root package name */
    private boolean f785b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f786c = true;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f788e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f789f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private b.InterfaceC0021b f790g = null;

    /* renamed from: h, reason: collision with root package name */
    private b.a f791h = new b.a();

    /* renamed from: i, reason: collision with root package name */
    ArrayList f792i = new ArrayList();

    public e(G.f fVar) {
        this.f784a = fVar;
        this.f787d = fVar;
    }

    private void a(f fVar, int i5, int i6, f fVar2, ArrayList arrayList, k kVar) {
        int i7;
        f fVar3;
        ArrayList arrayList2;
        m mVar = fVar.f796d;
        if (mVar.f830c == null) {
            G.f fVar4 = this.f784a;
            if (mVar == fVar4.f609e || mVar == fVar4.f611f) {
                return;
            }
            if (kVar == null) {
                kVar = new k(mVar, i6);
                arrayList.add(kVar);
            }
            k kVar2 = kVar;
            mVar.f830c = kVar2;
            kVar2.a(mVar);
            for (d dVar : mVar.f835h.f803k) {
                if (dVar instanceof f) {
                    i7 = i5;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                    a((f) dVar, i7, 0, fVar3, arrayList2, kVar2);
                } else {
                    i7 = i5;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                }
                i5 = i7;
                fVar2 = fVar3;
                arrayList = arrayList2;
            }
            int i8 = i5;
            f fVar5 = fVar2;
            ArrayList arrayList3 = arrayList;
            for (d dVar2 : mVar.f836i.f803k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i8, 1, fVar5, arrayList3, kVar2);
                }
            }
            if (i8 == 1 && (mVar instanceof l)) {
                for (d dVar3 : ((l) mVar).f825k.f803k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i8, 2, fVar5, arrayList3, kVar2);
                    }
                }
            }
            for (f fVar6 : mVar.f835h.f804l) {
                if (fVar6 == fVar5) {
                    kVar2.f819b = true;
                }
                a(fVar6, i8, 0, fVar5, arrayList3, kVar2);
            }
            for (f fVar7 : mVar.f836i.f804l) {
                if (fVar7 == fVar5) {
                    kVar2.f819b = true;
                }
                a(fVar7, i8, 1, fVar5, arrayList3, kVar2);
            }
            if (i8 == 1 && (mVar instanceof l)) {
                Iterator it = ((l) mVar).f825k.f804l.iterator();
                while (it.hasNext()) {
                    a((f) it.next(), i8, 2, fVar5, arrayList3, kVar2);
                }
            }
        }
    }

    private boolean b(G.f fVar) {
        float f5;
        e.b bVar;
        e.b[] bVarArr;
        e.b bVar2;
        e.b bVar3;
        e.b bVar4;
        e.b bVar5;
        e.b bVar6;
        ArrayList arrayList = fVar.f744w0;
        int size = arrayList.size();
        char c5 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            G.e eVar = (G.e) obj;
            e.b[] bVarArr2 = eVar.f587M;
            e.b bVar7 = bVarArr2[c5];
            e.b bVar8 = bVarArr2[1];
            if (eVar.O() == 8) {
                eVar.f601a = true;
            } else {
                if (eVar.f633q < 1.0f && bVar7 == e.b.MATCH_CONSTRAINT) {
                    eVar.f623l = 2;
                }
                if (eVar.f639t < 1.0f && bVar8 == e.b.MATCH_CONSTRAINT) {
                    eVar.f625m = 2;
                }
                if (eVar.t() > 0.0f) {
                    e.b bVar9 = e.b.MATCH_CONSTRAINT;
                    if (bVar7 == bVar9 && (bVar8 == e.b.WRAP_CONTENT || bVar8 == e.b.FIXED)) {
                        eVar.f623l = 3;
                    } else if (bVar8 == bVar9 && (bVar7 == e.b.WRAP_CONTENT || bVar7 == e.b.FIXED)) {
                        eVar.f625m = 3;
                    } else if (bVar7 == bVar9 && bVar8 == bVar9) {
                        if (eVar.f623l == 0) {
                            eVar.f623l = 3;
                        }
                        if (eVar.f625m == 0) {
                            eVar.f625m = 3;
                        }
                    }
                }
                e.b bVar10 = e.b.MATCH_CONSTRAINT;
                if (bVar7 == bVar10 && eVar.f623l == 1 && (eVar.f576B.f559d == null || eVar.f578D.f559d == null)) {
                    bVar7 = e.b.WRAP_CONTENT;
                }
                if (bVar8 == bVar10 && eVar.f625m == 1 && (eVar.f577C.f559d == null || eVar.f579E.f559d == null)) {
                    bVar8 = e.b.WRAP_CONTENT;
                }
                e.b bVar11 = bVar8;
                j jVar = eVar.f609e;
                jVar.f831d = bVar7;
                int i6 = eVar.f623l;
                jVar.f828a = i6;
                l lVar = eVar.f611f;
                lVar.f831d = bVar11;
                int i7 = eVar.f625m;
                lVar.f828a = i7;
                e.b bVar12 = e.b.MATCH_PARENT;
                if ((bVar7 == bVar12 || bVar7 == e.b.FIXED || bVar7 == e.b.WRAP_CONTENT) && (bVar11 == bVar12 || bVar11 == e.b.FIXED || bVar11 == e.b.WRAP_CONTENT)) {
                    e.b bVar13 = bVar7;
                    int P5 = eVar.P();
                    if (bVar13 == bVar12) {
                        P5 = (fVar.P() - eVar.f576B.f560e) - eVar.f578D.f560e;
                        bVar13 = e.b.FIXED;
                    }
                    int i8 = P5;
                    int v5 = eVar.v();
                    if (bVar11 == bVar12) {
                        v5 = (fVar.v() - eVar.f577C.f560e) - eVar.f579E.f560e;
                        bVar11 = e.b.FIXED;
                    }
                    l(eVar, bVar13, i8, bVar11, v5);
                    eVar.f609e.f832e.d(eVar.P());
                    eVar.f611f.f832e.d(eVar.v());
                    eVar.f601a = true;
                } else {
                    if (bVar7 == bVar10) {
                        e.b bVar14 = e.b.WRAP_CONTENT;
                        f5 = 1.0f;
                        if (bVar11 == bVar14 || bVar11 == e.b.FIXED) {
                            if (i6 == 3) {
                                if (bVar11 == bVar14) {
                                    l(eVar, bVar14, 0, bVar14, 0);
                                }
                                int v6 = eVar.v();
                                int i9 = (int) ((v6 * eVar.f591Q) + 0.5f);
                                e.b bVar15 = e.b.FIXED;
                                l(eVar, bVar15, i9, bVar15, v6);
                                eVar.f609e.f832e.d(eVar.P());
                                eVar.f611f.f832e.d(eVar.v());
                                eVar.f601a = true;
                            } else if (i6 == 1) {
                                l(eVar, bVar14, 0, bVar11, 0);
                                eVar.f609e.f832e.f814m = eVar.P();
                            } else if (i6 == 2) {
                                e.b bVar16 = fVar.f587M[0];
                                e.b bVar17 = e.b.FIXED;
                                if (bVar16 == bVar17 || bVar16 == bVar12) {
                                    l(eVar, bVar17, (int) ((eVar.f633q * fVar.P()) + 0.5f), bVar11, eVar.v());
                                    eVar.f609e.f832e.d(eVar.P());
                                    eVar.f611f.f832e.d(eVar.v());
                                    eVar.f601a = true;
                                }
                            } else {
                                G.d[] dVarArr = eVar.f584J;
                                if (dVarArr[0].f559d == null || dVarArr[1].f559d == null) {
                                    l(eVar, bVar14, 0, bVar11, 0);
                                    eVar.f609e.f832e.d(eVar.P());
                                    eVar.f611f.f832e.d(eVar.v());
                                    eVar.f601a = true;
                                }
                            }
                        }
                    } else {
                        f5 = 1.0f;
                    }
                    if (bVar11 != bVar10 || (bVar7 != (bVar5 = e.b.WRAP_CONTENT) && bVar7 != e.b.FIXED)) {
                        bVar = bVar7;
                    } else if (i7 == 3) {
                        if (bVar7 == bVar5) {
                            l(eVar, bVar5, 0, bVar5, 0);
                        }
                        int P6 = eVar.P();
                        float f6 = eVar.f591Q;
                        if (eVar.u() == -1) {
                            f6 = f5 / f6;
                        }
                        e.b bVar18 = e.b.FIXED;
                        l(eVar, bVar18, P6, bVar18, (int) ((P6 * f6) + 0.5f));
                        eVar.f609e.f832e.d(eVar.P());
                        eVar.f611f.f832e.d(eVar.v());
                        eVar.f601a = true;
                    } else if (i7 == 1) {
                        l(eVar, bVar7, 0, bVar5, 0);
                        eVar.f611f.f832e.f814m = eVar.v();
                    } else {
                        bVar = bVar7;
                        if (i7 == 2) {
                            e.b bVar19 = fVar.f587M[1];
                            bVar6 = bVar11;
                            e.b bVar20 = e.b.FIXED;
                            if (bVar19 == bVar20 || bVar19 == bVar12) {
                                l(eVar, bVar, eVar.P(), bVar20, (int) ((eVar.f639t * fVar.v()) + 0.5f));
                                eVar.f609e.f832e.d(eVar.P());
                                eVar.f611f.f832e.d(eVar.v());
                                eVar.f601a = true;
                            }
                            bVar11 = bVar6;
                        } else {
                            bVar6 = bVar11;
                            G.d[] dVarArr2 = eVar.f584J;
                            if (dVarArr2[2].f559d == null || dVarArr2[3].f559d == null) {
                                l(eVar, bVar5, 0, bVar6, 0);
                                eVar.f609e.f832e.d(eVar.P());
                                eVar.f611f.f832e.d(eVar.v());
                                eVar.f601a = true;
                            }
                            bVar11 = bVar6;
                        }
                    }
                    if (bVar == bVar10 && bVar11 == bVar10) {
                        if (i6 == 1 || i7 == 1) {
                            e.b bVar21 = e.b.WRAP_CONTENT;
                            l(eVar, bVar21, 0, bVar21, 0);
                            eVar.f609e.f832e.f814m = eVar.P();
                            eVar.f611f.f832e.f814m = eVar.v();
                        } else if (i7 == 2 && i6 == 2 && (((bVar2 = (bVarArr = fVar.f587M)[0]) == (bVar3 = e.b.FIXED) || bVar2 == bVar3) && ((bVar4 = bVarArr[1]) == bVar3 || bVar4 == bVar3))) {
                            l(eVar, bVar3, (int) ((eVar.f633q * fVar.P()) + 0.5f), bVar3, (int) ((eVar.f639t * fVar.v()) + 0.5f));
                            eVar.f609e.f832e.d(eVar.P());
                            eVar.f611f.f832e.d(eVar.v());
                            eVar.f601a = true;
                        }
                    }
                }
                c5 = 0;
            }
        }
        return false;
    }

    private int e(G.f fVar, int i5) {
        int size = this.f792i.size();
        long j5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            j5 = Math.max(j5, ((k) this.f792i.get(i6)).b(fVar, i5));
        }
        return (int) j5;
    }

    private void i(m mVar, int i5, ArrayList arrayList) {
        for (d dVar : mVar.f835h.f803k) {
            if (dVar instanceof f) {
                a((f) dVar, i5, 0, mVar.f836i, arrayList, null);
            } else if (dVar instanceof m) {
                a(((m) dVar).f835h, i5, 0, mVar.f836i, arrayList, null);
            }
        }
        for (d dVar2 : mVar.f836i.f803k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i5, 1, mVar.f835h, arrayList, null);
            } else if (dVar2 instanceof m) {
                a(((m) dVar2).f836i, i5, 1, mVar.f835h, arrayList, null);
            }
        }
        int i6 = i5;
        if (i6 == 1) {
            for (d dVar3 : ((l) mVar).f825k.f803k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i6, 2, null, arrayList, null);
                }
                i6 = i5;
            }
        }
    }

    private void l(G.e eVar, e.b bVar, int i5, e.b bVar2, int i6) {
        b.a aVar = this.f791h;
        aVar.f772a = bVar;
        aVar.f773b = bVar2;
        aVar.f774c = i5;
        aVar.f775d = i6;
        this.f790g.b(eVar, aVar);
        eVar.E0(this.f791h.f776e);
        eVar.h0(this.f791h.f777f);
        eVar.g0(this.f791h.f779h);
        eVar.b0(this.f791h.f778g);
    }

    public void c() {
        d(this.f788e);
        this.f792i.clear();
        k.f817h = 0;
        i(this.f784a.f609e, 0, this.f792i);
        i(this.f784a.f611f, 1, this.f792i);
        this.f785b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.f787d.f609e.f();
        this.f787d.f611f.f();
        arrayList.add(this.f787d.f609e);
        arrayList.add(this.f787d.f611f);
        ArrayList arrayList2 = this.f787d.f744w0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i5 = 0;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            G.e eVar = (G.e) obj;
            if (eVar instanceof G.h) {
                arrayList.add(new h(eVar));
            } else {
                if (eVar.V()) {
                    if (eVar.f605c == null) {
                        eVar.f605c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f605c);
                } else {
                    arrayList.add(eVar.f609e);
                }
                if (eVar.X()) {
                    if (eVar.f607d == null) {
                        eVar.f607d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f607d);
                } else {
                    arrayList.add(eVar.f611f);
                }
                if (eVar instanceof G.j) {
                    arrayList.add(new i(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayList.get(i7);
            i7++;
            ((m) obj2).f();
        }
        int size3 = arrayList.size();
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            m mVar = (m) obj3;
            if (mVar.f829b != this.f787d) {
                mVar.d();
            }
        }
    }

    public boolean f(boolean z5) {
        boolean z6;
        boolean z7 = false;
        if (this.f785b || this.f786c) {
            ArrayList arrayList = this.f784a.f744w0;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                G.e eVar = (G.e) obj;
                eVar.f601a = false;
                eVar.f609e.r();
                eVar.f611f.q();
            }
            G.f fVar = this.f784a;
            fVar.f601a = false;
            fVar.f609e.r();
            this.f784a.f611f.q();
            this.f786c = false;
        }
        if (b(this.f787d)) {
            return false;
        }
        this.f784a.F0(0);
        this.f784a.G0(0);
        e.b s5 = this.f784a.s(0);
        e.b s6 = this.f784a.s(1);
        if (this.f785b) {
            c();
        }
        int Q5 = this.f784a.Q();
        int R5 = this.f784a.R();
        this.f784a.f609e.f835h.d(Q5);
        this.f784a.f611f.f835h.d(R5);
        m();
        e.b bVar = e.b.WRAP_CONTENT;
        if (s5 == bVar || s6 == bVar) {
            if (z5) {
                ArrayList arrayList2 = this.f788e;
                int size2 = arrayList2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size2) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i6);
                    i6++;
                    if (!((m) obj2).m()) {
                        z5 = false;
                        break;
                    }
                }
            }
            if (z5 && s5 == e.b.WRAP_CONTENT) {
                this.f784a.l0(e.b.FIXED);
                G.f fVar2 = this.f784a;
                fVar2.E0(e(fVar2, 0));
                G.f fVar3 = this.f784a;
                fVar3.f609e.f832e.d(fVar3.P());
            }
            if (z5 && s6 == e.b.WRAP_CONTENT) {
                this.f784a.A0(e.b.FIXED);
                G.f fVar4 = this.f784a;
                fVar4.h0(e(fVar4, 1));
                G.f fVar5 = this.f784a;
                fVar5.f611f.f832e.d(fVar5.v());
            }
        }
        G.f fVar6 = this.f784a;
        e.b bVar2 = fVar6.f587M[0];
        e.b bVar3 = e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == e.b.MATCH_PARENT) {
            int P5 = fVar6.P() + Q5;
            this.f784a.f609e.f836i.d(P5);
            this.f784a.f609e.f832e.d(P5 - Q5);
            m();
            G.f fVar7 = this.f784a;
            e.b bVar4 = fVar7.f587M[1];
            if (bVar4 == bVar3 || bVar4 == e.b.MATCH_PARENT) {
                int v5 = fVar7.v() + R5;
                this.f784a.f611f.f836i.d(v5);
                this.f784a.f611f.f832e.d(v5 - R5);
            }
            m();
            z6 = true;
        } else {
            z6 = false;
        }
        ArrayList arrayList3 = this.f788e;
        int size3 = arrayList3.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = arrayList3.get(i7);
            i7++;
            m mVar = (m) obj3;
            if (mVar.f829b != this.f784a || mVar.f834g) {
                mVar.e();
            }
        }
        ArrayList arrayList4 = this.f788e;
        int size4 = arrayList4.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                z7 = true;
                break;
            }
            Object obj4 = arrayList4.get(i8);
            i8++;
            m mVar2 = (m) obj4;
            if (z6 || mVar2.f829b != this.f784a) {
                if (!mVar2.f835h.f802j) {
                    break;
                }
                if (!mVar2.f836i.f802j) {
                    if (!(mVar2 instanceof h)) {
                        break;
                    }
                }
                if (!mVar2.f832e.f802j && !(mVar2 instanceof c) && !(mVar2 instanceof h)) {
                    break;
                }
            }
        }
        this.f784a.l0(s5);
        this.f784a.A0(s6);
        return z7;
    }

    public boolean g(boolean z5) {
        if (this.f785b) {
            ArrayList arrayList = this.f784a.f744w0;
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                G.e eVar = (G.e) obj;
                eVar.f601a = false;
                j jVar = eVar.f609e;
                jVar.f832e.f802j = false;
                jVar.f834g = false;
                jVar.r();
                l lVar = eVar.f611f;
                lVar.f832e.f802j = false;
                lVar.f834g = false;
                lVar.q();
            }
            G.f fVar = this.f784a;
            fVar.f601a = false;
            j jVar2 = fVar.f609e;
            jVar2.f832e.f802j = false;
            jVar2.f834g = false;
            jVar2.r();
            l lVar2 = this.f784a.f611f;
            lVar2.f832e.f802j = false;
            lVar2.f834g = false;
            lVar2.q();
            c();
        }
        if (b(this.f787d)) {
            return false;
        }
        this.f784a.F0(0);
        this.f784a.G0(0);
        this.f784a.f609e.f835h.d(0);
        this.f784a.f611f.f835h.d(0);
        return true;
    }

    public boolean h(boolean z5, int i5) {
        boolean z6;
        e.b bVar;
        boolean z7 = false;
        e.b s5 = this.f784a.s(0);
        e.b s6 = this.f784a.s(1);
        int Q5 = this.f784a.Q();
        int R5 = this.f784a.R();
        if (z5 && (s5 == (bVar = e.b.WRAP_CONTENT) || s6 == bVar)) {
            ArrayList arrayList = this.f788e;
            int size = arrayList.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    break;
                }
                Object obj = arrayList.get(i6);
                i6++;
                m mVar = (m) obj;
                if (mVar.f833f == i5 && !mVar.m()) {
                    z5 = false;
                    break;
                }
            }
            if (i5 == 0) {
                if (z5 && s5 == e.b.WRAP_CONTENT) {
                    this.f784a.l0(e.b.FIXED);
                    G.f fVar = this.f784a;
                    fVar.E0(e(fVar, 0));
                    G.f fVar2 = this.f784a;
                    fVar2.f609e.f832e.d(fVar2.P());
                }
            } else if (z5 && s6 == e.b.WRAP_CONTENT) {
                this.f784a.A0(e.b.FIXED);
                G.f fVar3 = this.f784a;
                fVar3.h0(e(fVar3, 1));
                G.f fVar4 = this.f784a;
                fVar4.f611f.f832e.d(fVar4.v());
            }
        }
        if (i5 == 0) {
            G.f fVar5 = this.f784a;
            e.b bVar2 = fVar5.f587M[0];
            if (bVar2 == e.b.FIXED || bVar2 == e.b.MATCH_PARENT) {
                int P5 = fVar5.P() + Q5;
                this.f784a.f609e.f836i.d(P5);
                this.f784a.f609e.f832e.d(P5 - Q5);
                z6 = true;
            }
            z6 = false;
        } else {
            G.f fVar6 = this.f784a;
            e.b bVar3 = fVar6.f587M[1];
            if (bVar3 == e.b.FIXED || bVar3 == e.b.MATCH_PARENT) {
                int v5 = fVar6.v() + R5;
                this.f784a.f611f.f836i.d(v5);
                this.f784a.f611f.f832e.d(v5 - R5);
                z6 = true;
            }
            z6 = false;
        }
        m();
        ArrayList arrayList2 = this.f788e;
        int size2 = arrayList2.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayList2.get(i7);
            i7++;
            m mVar2 = (m) obj2;
            if (mVar2.f833f == i5 && (mVar2.f829b != this.f784a || mVar2.f834g)) {
                mVar2.e();
            }
        }
        ArrayList arrayList3 = this.f788e;
        int size3 = arrayList3.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size3) {
                z7 = true;
                break;
            }
            Object obj3 = arrayList3.get(i8);
            i8++;
            m mVar3 = (m) obj3;
            if (mVar3.f833f == i5 && (z6 || mVar3.f829b != this.f784a)) {
                if (!mVar3.f835h.f802j) {
                    break;
                }
                if (!mVar3.f836i.f802j) {
                    break;
                }
                if (!(mVar3 instanceof c) && !mVar3.f832e.f802j) {
                    break;
                }
            }
        }
        this.f784a.l0(s5);
        this.f784a.A0(s6);
        return z7;
    }

    public void j() {
        this.f785b = true;
    }

    public void k() {
        this.f786c = true;
    }

    public void m() {
        g gVar;
        ArrayList arrayList = this.f784a.f744w0;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            G.e eVar = (G.e) obj;
            if (!eVar.f601a) {
                e.b[] bVarArr = eVar.f587M;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                int i6 = eVar.f623l;
                int i7 = eVar.f625m;
                e.b bVar3 = e.b.WRAP_CONTENT;
                boolean z5 = bVar == bVar3 || (bVar == e.b.MATCH_CONSTRAINT && i6 == 1);
                boolean z6 = bVar2 == bVar3 || (bVar2 == e.b.MATCH_CONSTRAINT && i7 == 1);
                g gVar2 = eVar.f609e.f832e;
                boolean z7 = gVar2.f802j;
                g gVar3 = eVar.f611f.f832e;
                boolean z8 = gVar3.f802j;
                if (z7 && z8) {
                    e.b bVar4 = e.b.FIXED;
                    l(eVar, bVar4, gVar2.f799g, bVar4, gVar3.f799g);
                    eVar.f601a = true;
                } else if (z7 && z6) {
                    l(eVar, e.b.FIXED, gVar2.f799g, bVar3, gVar3.f799g);
                    if (bVar2 == e.b.MATCH_CONSTRAINT) {
                        eVar.f611f.f832e.f814m = eVar.v();
                    } else {
                        eVar.f611f.f832e.d(eVar.v());
                        eVar.f601a = true;
                    }
                } else if (z8 && z5) {
                    l(eVar, bVar3, gVar2.f799g, e.b.FIXED, gVar3.f799g);
                    if (bVar == e.b.MATCH_CONSTRAINT) {
                        eVar.f609e.f832e.f814m = eVar.P();
                    } else {
                        eVar.f609e.f832e.d(eVar.P());
                        eVar.f601a = true;
                    }
                }
                if (eVar.f601a && (gVar = eVar.f611f.f826l) != null) {
                    gVar.d(eVar.n());
                }
            }
        }
    }

    public void n(b.InterfaceC0021b interfaceC0021b) {
        this.f790g = interfaceC0021b;
    }
}
