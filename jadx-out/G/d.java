package G;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    public final G.e f889b;

    /* renamed from: c, reason: collision with root package name */
    public final G.d.b f890c;

    /* renamed from: d, reason: collision with root package name */
    public G.d f891d;

    /* renamed from: g, reason: collision with root package name */
    F.i f894g;

    /* renamed from: a, reason: collision with root package name */
    private java.util.HashSet f888a = null;

    /* renamed from: e, reason: collision with root package name */
    public int f892e = 0;

    /* renamed from: f, reason: collision with root package name */
    int f893f = -1;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f895a;

        static {
            int[] iArr = new int[G.d.b.values().length];
            f895a = iArr;
            try {
                iArr[G.d.b.CENTER.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f895a[G.d.b.LEFT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f895a[G.d.b.RIGHT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f895a[G.d.b.TOP.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                f895a[G.d.b.BOTTOM.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                f895a[G.d.b.BASELINE.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                f895a[G.d.b.CENTER_X.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                f895a[G.d.b.CENTER_Y.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                f895a[G.d.b.NONE.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
        }
    }

    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(G.e eVar, G.d.b bVar) {
        this.f889b = eVar;
        this.f890c = bVar;
    }

    public boolean a(G.d dVar, int i9) {
        return b(dVar, i9, -1, false);
    }

    public boolean b(G.d dVar, int i9, int i10, boolean z9) {
        if (dVar == null) {
            l();
            return true;
        }
        if (!z9 && !k(dVar)) {
            return false;
        }
        this.f891d = dVar;
        if (dVar.f888a == null) {
            dVar.f888a = new java.util.HashSet();
        }
        this.f891d.f888a.add(this);
        if (i9 > 0) {
            this.f892e = i9;
        } else {
            this.f892e = 0;
        }
        this.f893f = i10;
        return true;
    }

    public int c() {
        G.d dVar;
        if (this.f889b.O() == 8) {
            return 0;
        }
        return (this.f893f <= -1 || (dVar = this.f891d) == null || dVar.f889b.O() != 8) ? this.f892e : this.f893f;
    }

    public final G.d d() {
        switch (G.d.a.f895a[this.f890c.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f889b.f910D;
            case 3:
                return this.f889b.f908B;
            case 4:
                return this.f889b.f911E;
            case 5:
                return this.f889b.f909C;
            default:
                throw new java.lang.AssertionError(this.f890c.name());
        }
    }

    public G.e e() {
        return this.f889b;
    }

    public F.i f() {
        return this.f894g;
    }

    public G.d g() {
        return this.f891d;
    }

    public G.d.b h() {
        return this.f890c;
    }

    public boolean i() {
        java.util.HashSet hashSet = this.f888a;
        if (hashSet == null) {
            return false;
        }
        java.util.Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((G.d) it.next()).d().j()) {
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        return this.f891d != null;
    }

    public boolean k(G.d dVar) {
        if (dVar == null) {
            return false;
        }
        G.d.b h9 = dVar.h();
        G.d.b bVar = this.f890c;
        if (h9 == bVar) {
            return bVar != G.d.b.BASELINE || (dVar.e().S() && e().S());
        }
        switch (G.d.a.f895a[bVar.ordinal()]) {
            case 1:
                return (h9 == G.d.b.BASELINE || h9 == G.d.b.CENTER_X || h9 == G.d.b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z9 = h9 == G.d.b.LEFT || h9 == G.d.b.RIGHT;
                return dVar.e() instanceof G.h ? z9 || h9 == G.d.b.CENTER_X : z9;
            case 4:
            case 5:
                boolean z10 = h9 == G.d.b.TOP || h9 == G.d.b.BOTTOM;
                return dVar.e() instanceof G.h ? z10 || h9 == G.d.b.CENTER_Y : z10;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new java.lang.AssertionError(this.f890c.name());
        }
    }

    public void l() {
        java.util.HashSet hashSet;
        G.d dVar = this.f891d;
        if (dVar != null && (hashSet = dVar.f888a) != null) {
            hashSet.remove(this);
        }
        this.f891d = null;
        this.f892e = 0;
        this.f893f = -1;
    }

    public void m(F.c cVar) {
        F.i iVar = this.f894g;
        if (iVar == null) {
            this.f894g = new F.i(F.i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public void n(int i9) {
        if (j()) {
            this.f893f = i9;
        }
    }

    public java.lang.String toString() {
        return this.f889b.r() + ":" + this.f890c.toString();
    }
}
