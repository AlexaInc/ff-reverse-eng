package G;

import G.e;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected e f534a;

    /* renamed from: b, reason: collision with root package name */
    protected e f535b;

    /* renamed from: c, reason: collision with root package name */
    protected e f536c;

    /* renamed from: d, reason: collision with root package name */
    protected e f537d;

    /* renamed from: e, reason: collision with root package name */
    protected e f538e;

    /* renamed from: f, reason: collision with root package name */
    protected e f539f;

    /* renamed from: g, reason: collision with root package name */
    protected e f540g;

    /* renamed from: h, reason: collision with root package name */
    protected ArrayList f541h;

    /* renamed from: i, reason: collision with root package name */
    protected int f542i;

    /* renamed from: j, reason: collision with root package name */
    protected int f543j;

    /* renamed from: k, reason: collision with root package name */
    protected float f544k = 0.0f;

    /* renamed from: l, reason: collision with root package name */
    int f545l;

    /* renamed from: m, reason: collision with root package name */
    int f546m;

    /* renamed from: n, reason: collision with root package name */
    int f547n;

    /* renamed from: o, reason: collision with root package name */
    boolean f548o;

    /* renamed from: p, reason: collision with root package name */
    private int f549p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f550q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f551r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f552s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f553t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f554u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f555v;

    public c(e eVar, int i5, boolean z5) {
        this.f534a = eVar;
        this.f549p = i5;
        this.f550q = z5;
    }

    private void b() {
        int i5 = this.f549p * 2;
        e eVar = this.f534a;
        this.f548o = true;
        e eVar2 = eVar;
        boolean z5 = false;
        while (!z5) {
            this.f542i++;
            e[] eVarArr = eVar.f638s0;
            int i6 = this.f549p;
            e eVar3 = null;
            eVarArr[i6] = null;
            eVar.f636r0[i6] = null;
            if (eVar.O() != 8) {
                this.f545l++;
                e.b s5 = eVar.s(this.f549p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (s5 != bVar) {
                    this.f546m += eVar.A(this.f549p);
                }
                int c5 = this.f546m + eVar.f584J[i5].c();
                this.f546m = c5;
                int i7 = i5 + 1;
                this.f546m = c5 + eVar.f584J[i7].c();
                int c6 = this.f547n + eVar.f584J[i5].c();
                this.f547n = c6;
                this.f547n = c6 + eVar.f584J[i7].c();
                if (this.f535b == null) {
                    this.f535b = eVar;
                }
                this.f537d = eVar;
                e.b[] bVarArr = eVar.f587M;
                int i8 = this.f549p;
                if (bVarArr[i8] == bVar) {
                    int i9 = eVar.f627n[i8];
                    if (i9 == 0 || i9 == 3 || i9 == 2) {
                        this.f543j++;
                        float f5 = eVar.f634q0[i8];
                        if (f5 > 0.0f) {
                            this.f544k += f5;
                        }
                        if (c(eVar, i8)) {
                            if (f5 < 0.0f) {
                                this.f551r = true;
                            } else {
                                this.f552s = true;
                            }
                            if (this.f541h == null) {
                                this.f541h = new ArrayList();
                            }
                            this.f541h.add(eVar);
                        }
                        if (this.f539f == null) {
                            this.f539f = eVar;
                        }
                        e eVar4 = this.f540g;
                        if (eVar4 != null) {
                            eVar4.f636r0[this.f549p] = eVar;
                        }
                        this.f540g = eVar;
                    }
                    if (this.f549p == 0) {
                        if (eVar.f623l != 0) {
                            this.f548o = false;
                        } else if (eVar.f629o != 0 || eVar.f631p != 0) {
                            this.f548o = false;
                        }
                    } else if (eVar.f625m != 0) {
                        this.f548o = false;
                    } else if (eVar.f635r != 0 || eVar.f637s != 0) {
                        this.f548o = false;
                    }
                    if (eVar.f591Q != 0.0f) {
                        this.f548o = false;
                        this.f554u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f638s0[this.f549p] = eVar;
            }
            d dVar = eVar.f584J[i5 + 1].f559d;
            if (dVar != null) {
                e eVar5 = dVar.f557b;
                d dVar2 = eVar5.f584J[i5].f559d;
                if (dVar2 != null && dVar2.f557b == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z5 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f535b;
        if (eVar6 != null) {
            this.f546m -= eVar6.f584J[i5].c();
        }
        e eVar7 = this.f537d;
        if (eVar7 != null) {
            this.f546m -= eVar7.f584J[i5 + 1].c();
        }
        this.f536c = eVar;
        if (this.f549p == 0 && this.f550q) {
            this.f538e = eVar;
        } else {
            this.f538e = this.f534a;
        }
        this.f553t = this.f552s && this.f551r;
    }

    private static boolean c(e eVar, int i5) {
        if (eVar.O() == 8 || eVar.f587M[i5] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i6 = eVar.f627n[i5];
        return i6 == 0 || i6 == 3;
    }

    public void a() {
        if (!this.f555v) {
            b();
        }
        this.f555v = true;
    }
}
