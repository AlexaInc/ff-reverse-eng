package H;

import G.d;
import G.e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class m implements d {

    /* renamed from: a, reason: collision with root package name */
    public int f828a;

    /* renamed from: b, reason: collision with root package name */
    G.e f829b;

    /* renamed from: c, reason: collision with root package name */
    k f830c;

    /* renamed from: d, reason: collision with root package name */
    protected e.b f831d;

    /* renamed from: e, reason: collision with root package name */
    g f832e = new g(this);

    /* renamed from: f, reason: collision with root package name */
    public int f833f = 0;

    /* renamed from: g, reason: collision with root package name */
    boolean f834g = false;

    /* renamed from: h, reason: collision with root package name */
    public f f835h = new f(this);

    /* renamed from: i, reason: collision with root package name */
    public f f836i = new f(this);

    /* renamed from: j, reason: collision with root package name */
    protected b f837j = b.NONE;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f838a;

        static {
            int[] iArr = new int[d.b.values().length];
            f838a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f838a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f838a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f838a[d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f838a[d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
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
        this.f829b = eVar;
    }

    private void l(int i5, int i6) {
        int i7 = this.f828a;
        if (i7 == 0) {
            this.f832e.d(g(i6, i5));
            return;
        }
        if (i7 == 1) {
            this.f832e.d(Math.min(g(this.f832e.f814m, i5), i6));
            return;
        }
        if (i7 == 2) {
            G.e G5 = this.f829b.G();
            if (G5 != null) {
                if ((i5 == 0 ? G5.f609e : G5.f611f).f832e.f802j) {
                    G.e eVar = this.f829b;
                    this.f832e.d(g((int) ((r9.f799g * (i5 == 0 ? eVar.f633q : eVar.f639t)) + 0.5f), i5));
                    return;
                }
                return;
            }
            return;
        }
        if (i7 != 3) {
            return;
        }
        G.e eVar2 = this.f829b;
        m mVar = eVar2.f609e;
        e.b bVar = mVar.f831d;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && mVar.f828a == 3) {
            l lVar = eVar2.f611f;
            if (lVar.f831d == bVar2 && lVar.f828a == 3) {
                return;
            }
        }
        if (i5 == 0) {
            mVar = eVar2.f611f;
        }
        if (mVar.f832e.f802j) {
            float t5 = eVar2.t();
            this.f832e.d(i5 == 1 ? (int) ((mVar.f832e.f799g / t5) + 0.5f) : (int) ((t5 * mVar.f832e.f799g) + 0.5f));
        }
    }

    @Override // H.d
    public abstract void a(d dVar);

    protected final void b(f fVar, f fVar2, int i5) {
        fVar.f804l.add(fVar2);
        fVar.f798f = i5;
        fVar2.f803k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i5, g gVar) {
        fVar.f804l.add(fVar2);
        fVar.f804l.add(this.f832e);
        fVar.f800h = i5;
        fVar.f801i = gVar;
        fVar2.f803k.add(fVar);
        gVar.f803k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i5, int i6) {
        if (i6 == 0) {
            G.e eVar = this.f829b;
            int i7 = eVar.f631p;
            int max = Math.max(eVar.f629o, i5);
            if (i7 > 0) {
                max = Math.min(i7, i5);
            }
            if (max != i5) {
                return max;
            }
        } else {
            G.e eVar2 = this.f829b;
            int i8 = eVar2.f637s;
            int max2 = Math.max(eVar2.f635r, i5);
            if (i8 > 0) {
                max2 = Math.min(i8, i5);
            }
            if (max2 != i5) {
                return max2;
            }
        }
        return i5;
    }

    protected final f h(G.d dVar) {
        G.d dVar2 = dVar.f559d;
        if (dVar2 == null) {
            return null;
        }
        G.e eVar = dVar2.f557b;
        int i5 = a.f838a[dVar2.f558c.ordinal()];
        if (i5 == 1) {
            return eVar.f609e.f835h;
        }
        if (i5 == 2) {
            return eVar.f609e.f836i;
        }
        if (i5 == 3) {
            return eVar.f611f.f835h;
        }
        if (i5 == 4) {
            return eVar.f611f.f825k;
        }
        if (i5 != 5) {
            return null;
        }
        return eVar.f611f.f836i;
    }

    protected final f i(G.d dVar, int i5) {
        G.d dVar2 = dVar.f559d;
        if (dVar2 == null) {
            return null;
        }
        G.e eVar = dVar2.f557b;
        m mVar = i5 == 0 ? eVar.f609e : eVar.f611f;
        int i6 = a.f838a[dVar2.f558c.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        return null;
                    }
                }
            }
            return mVar.f836i;
        }
        return mVar.f835h;
    }

    public long j() {
        if (this.f832e.f802j) {
            return r0.f799g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f834g;
    }

    abstract boolean m();

    protected void n(d dVar, G.d dVar2, G.d dVar3, int i5) {
        f h5 = h(dVar2);
        f h6 = h(dVar3);
        if (h5.f802j && h6.f802j) {
            int c5 = h5.f799g + dVar2.c();
            int c6 = h6.f799g - dVar3.c();
            int i6 = c6 - c5;
            if (!this.f832e.f802j && this.f831d == e.b.MATCH_CONSTRAINT) {
                l(i5, i6);
            }
            g gVar = this.f832e;
            if (gVar.f802j) {
                if (gVar.f799g == i6) {
                    this.f835h.d(c5);
                    this.f836i.d(c6);
                    return;
                }
                G.e eVar = this.f829b;
                float w5 = i5 == 0 ? eVar.w() : eVar.K();
                if (h5 == h6) {
                    c5 = h5.f799g;
                    c6 = h6.f799g;
                    w5 = 0.5f;
                }
                this.f835h.d((int) (c5 + 0.5f + (((c6 - c5) - this.f832e.f799g) * w5)));
                this.f836i.d(this.f835h.f799g + this.f832e.f799g);
            }
        }
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
