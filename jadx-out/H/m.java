package H;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class m implements H.d {

    /* renamed from: a, reason: collision with root package name */
    public int f1322a;

    /* renamed from: b, reason: collision with root package name */
    G.e f1323b;

    /* renamed from: c, reason: collision with root package name */
    H.k f1324c;

    /* renamed from: d, reason: collision with root package name */
    protected G.e.b f1325d;

    /* renamed from: e, reason: collision with root package name */
    H.g f1326e = new H.g(this);

    /* renamed from: f, reason: collision with root package name */
    public int f1327f = 0;

    /* renamed from: g, reason: collision with root package name */
    boolean f1328g = false;

    /* renamed from: h, reason: collision with root package name */
    public H.f f1329h = new H.f(this);

    /* renamed from: i, reason: collision with root package name */
    public H.f f1330i = new H.f(this);

    /* renamed from: j, reason: collision with root package name */
    protected H.m.b f1331j = H.m.b.NONE;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1332a;

        static {
            int[] iArr = new int[G.d.b.values().length];
            f1332a = iArr;
            try {
                iArr[G.d.b.LEFT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f1332a[G.d.b.RIGHT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f1332a[G.d.b.TOP.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f1332a[G.d.b.BASELINE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f1332a[G.d.b.BOTTOM.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
        }
    }

    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public m(G.e eVar) {
        this.f1323b = eVar;
    }

    private void l(int i9, int i10) {
        int i11 = this.f1322a;
        if (i11 == 0) {
            this.f1326e.d(g(i10, i9));
            return;
        }
        if (i11 == 1) {
            this.f1326e.d(java.lang.Math.min(g(this.f1326e.f1308m, i9), i10));
            return;
        }
        if (i11 == 2) {
            G.e G9 = this.f1323b.G();
            if (G9 != null) {
                if ((i9 == 0 ? G9.f941e : G9.f943f).f1326e.f1296j) {
                    G.e eVar = this.f1323b;
                    this.f1326e.d(g((int) ((r9.f1293g * (i9 == 0 ? eVar.f965q : eVar.f971t)) + 0.5f), i9));
                    return;
                }
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        G.e eVar2 = this.f1323b;
        H.m mVar = eVar2.f941e;
        G.e.b bVar = mVar.f1325d;
        G.e.b bVar2 = G.e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && mVar.f1322a == 3) {
            H.l lVar = eVar2.f943f;
            if (lVar.f1325d == bVar2 && lVar.f1322a == 3) {
                return;
            }
        }
        if (i9 == 0) {
            mVar = eVar2.f943f;
        }
        if (mVar.f1326e.f1296j) {
            float t9 = eVar2.t();
            this.f1326e.d(i9 == 1 ? (int) ((mVar.f1326e.f1293g / t9) + 0.5f) : (int) ((t9 * mVar.f1326e.f1293g) + 0.5f));
        }
    }

    @Override // H.d
    public abstract void a(H.d dVar);

    protected final void b(H.f fVar, H.f fVar2, int i9) {
        fVar.f1298l.add(fVar2);
        fVar.f1292f = i9;
        fVar2.f1297k.add(fVar);
    }

    protected final void c(H.f fVar, H.f fVar2, int i9, H.g gVar) {
        fVar.f1298l.add(fVar2);
        fVar.f1298l.add(this.f1326e);
        fVar.f1294h = i9;
        fVar.f1295i = gVar;
        fVar2.f1297k.add(fVar);
        gVar.f1297k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i9, int i10) {
        if (i10 == 0) {
            G.e eVar = this.f1323b;
            int i11 = eVar.f963p;
            int max = java.lang.Math.max(eVar.f961o, i9);
            if (i11 > 0) {
                max = java.lang.Math.min(i11, i9);
            }
            if (max != i9) {
                return max;
            }
        } else {
            G.e eVar2 = this.f1323b;
            int i12 = eVar2.f969s;
            int max2 = java.lang.Math.max(eVar2.f967r, i9);
            if (i12 > 0) {
                max2 = java.lang.Math.min(i12, i9);
            }
            if (max2 != i9) {
                return max2;
            }
        }
        return i9;
    }

    protected final H.f h(G.d dVar) {
        G.d dVar2 = dVar.f891d;
        if (dVar2 == null) {
            return null;
        }
        G.e eVar = dVar2.f889b;
        int i9 = H.m.a.f1332a[dVar2.f890c.ordinal()];
        if (i9 == 1) {
            return eVar.f941e.f1329h;
        }
        if (i9 == 2) {
            return eVar.f941e.f1330i;
        }
        if (i9 == 3) {
            return eVar.f943f.f1329h;
        }
        if (i9 == 4) {
            return eVar.f943f.f1319k;
        }
        if (i9 != 5) {
            return null;
        }
        return eVar.f943f.f1330i;
    }

    protected final H.f i(G.d dVar, int i9) {
        G.d dVar2 = dVar.f891d;
        if (dVar2 == null) {
            return null;
        }
        G.e eVar = dVar2.f889b;
        H.m mVar = i9 == 0 ? eVar.f941e : eVar.f943f;
        int i10 = H.m.a.f1332a[dVar2.f890c.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 5) {
                        return null;
                    }
                }
            }
            return mVar.f1330i;
        }
        return mVar.f1329h;
    }

    public long j() {
        if (this.f1326e.f1296j) {
            return r0.f1293g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f1328g;
    }

    abstract boolean m();

    protected void n(H.d dVar, G.d dVar2, G.d dVar3, int i9) {
        H.f h9 = h(dVar2);
        H.f h10 = h(dVar3);
        if (h9.f1296j && h10.f1296j) {
            int c9 = h9.f1293g + dVar2.c();
            int c10 = h10.f1293g - dVar3.c();
            int i10 = c10 - c9;
            if (!this.f1326e.f1296j && this.f1325d == G.e.b.MATCH_CONSTRAINT) {
                l(i9, i10);
            }
            H.g gVar = this.f1326e;
            if (gVar.f1296j) {
                if (gVar.f1293g == i10) {
                    this.f1329h.d(c9);
                    this.f1330i.d(c10);
                    return;
                }
                G.e eVar = this.f1323b;
                float w9 = i9 == 0 ? eVar.w() : eVar.K();
                if (h9 == h10) {
                    c9 = h9.f1293g;
                    c10 = h10.f1293g;
                    w9 = 0.5f;
                }
                this.f1329h.d((int) (c9 + 0.5f + (((c10 - c9) - this.f1326e.f1293g) * w9)));
                this.f1330i.d(this.f1329h.f1293g + this.f1326e.f1293g);
            }
        }
    }

    protected void o(H.d dVar) {
    }

    protected void p(H.d dVar) {
    }
}
