package C8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    protected H8.a f486a;

    /* renamed from: b, reason: collision with root package name */
    protected C8.d f487b;

    /* renamed from: c, reason: collision with root package name */
    protected C8.d f488c;

    /* renamed from: d, reason: collision with root package name */
    protected java.math.BigInteger f489d;

    /* renamed from: e, reason: collision with root package name */
    protected java.math.BigInteger f490e;

    /* renamed from: f, reason: collision with root package name */
    protected int f491f = 0;

    /* renamed from: g, reason: collision with root package name */
    protected G8.a f492g = null;

    public static abstract class a extends C8.c {

        /* renamed from: h, reason: collision with root package name */
        private java.math.BigInteger[] f493h;

        protected a(int i9, int i10, int i11, int i12) {
            super(y(i9, i10, i11, i12));
            this.f493h = null;
        }

        private static H8.a y(int i9, int i10, int i11, int i12) {
            if (i10 == 0) {
                throw new java.lang.IllegalArgumentException("k1 must be > 0");
            }
            if (i11 == 0) {
                if (i12 == 0) {
                    return H8.b.a(new int[]{0, i10, i9});
                }
                throw new java.lang.IllegalArgumentException("k3 must be 0 if k2 == 0");
            }
            if (i11 <= i10) {
                throw new java.lang.IllegalArgumentException("k2 must be > k1");
            }
            if (i12 > i11) {
                return H8.b.a(new int[]{0, i10, i11, i12, i9});
            }
            throw new java.lang.IllegalArgumentException("k3 must be > k2");
        }

        private C8.d z(C8.d dVar) {
            C8.d dVar2;
            if (dVar.h()) {
                return dVar;
            }
            C8.d j9 = j(C8.b.f480a);
            int p9 = p();
            java.util.Random random = new java.util.Random();
            do {
                C8.d j10 = j(new java.math.BigInteger(p9, random));
                C8.d dVar3 = dVar;
                dVar2 = j9;
                for (int i9 = 1; i9 < p9; i9++) {
                    C8.d n9 = dVar3.n();
                    dVar2 = dVar2.n().a(n9.i(j10));
                    dVar3 = n9.a(dVar);
                }
                if (!dVar3.h()) {
                    return null;
                }
            } while (dVar2.n().a(dVar2).h());
            return dVar2;
        }

        @Override // C8.c
        public C8.f e(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, boolean z9) {
            C8.d j9 = j(bigInteger);
            C8.d j10 = j(bigInteger2);
            int n9 = n();
            if (n9 == 5 || n9 == 6) {
                if (!j9.h()) {
                    j10 = j10.d(j9).a(j9);
                } else if (!j10.n().equals(l())) {
                    throw new java.lang.IllegalArgumentException();
                }
            }
            return f(j9, j10, z9);
        }

        @Override // C8.c
        protected C8.f h(int i9, java.math.BigInteger bigInteger) {
            C8.d dVar;
            C8.d j9 = j(bigInteger);
            if (j9.h()) {
                dVar = l().m();
            } else {
                C8.d z9 = z(j9.n().f().i(l()).a(k()).a(j9));
                if (z9 != null) {
                    if (z9.q() != (i9 == 1)) {
                        z9 = z9.b();
                    }
                    int n9 = n();
                    dVar = (n9 == 5 || n9 == 6) ? z9.a(j9) : z9.i(j9);
                } else {
                    dVar = null;
                }
            }
            if (dVar != null) {
                return f(j9, dVar, true);
            }
            throw new java.lang.IllegalArgumentException("Invalid point compression");
        }
    }

    public static abstract class b extends C8.c {
        protected b(java.math.BigInteger bigInteger) {
            super(H8.b.b(bigInteger));
        }

        @Override // C8.c
        protected C8.f h(int i9, java.math.BigInteger bigInteger) {
            C8.d j9 = j(bigInteger);
            C8.d m9 = j9.n().a(this.f487b).i(j9).a(this.f488c).m();
            if (m9 == null) {
                throw new java.lang.IllegalArgumentException("Invalid point compression");
            }
            if (m9.q() != (i9 == 1)) {
                m9 = m9.l();
            }
            return f(j9, m9, true);
        }
    }

    /* renamed from: C8.c$c, reason: collision with other inner class name */
    public class C0017c {

        /* renamed from: a, reason: collision with root package name */
        protected int f494a;

        /* renamed from: b, reason: collision with root package name */
        protected G8.a f495b;

        C0017c(int i9, G8.a aVar, C8.e eVar) {
            this.f494a = i9;
            this.f495b = aVar;
        }

        public C8.c a() {
            if (!C8.c.this.v(this.f494a)) {
                throw new java.lang.IllegalStateException("unsupported coordinate system");
            }
            C8.c b9 = C8.c.this.b();
            if (b9 == C8.c.this) {
                throw new java.lang.IllegalStateException("implementation returned current curve");
            }
            synchronized (b9) {
                b9.f491f = this.f494a;
                b9.f492g = this.f495b;
            }
            return b9;
        }

        public C8.c.C0017c b(G8.a aVar) {
            this.f495b = aVar;
            return this;
        }
    }

    public static class d extends C8.c.a {

        /* renamed from: i, reason: collision with root package name */
        private int f497i;

        /* renamed from: j, reason: collision with root package name */
        private int f498j;

        /* renamed from: k, reason: collision with root package name */
        private int f499k;

        /* renamed from: l, reason: collision with root package name */
        private int f500l;

        /* renamed from: m, reason: collision with root package name */
        private C8.f.c f501m;

        public d(int i9, int i10, java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, java.math.BigInteger bigInteger3, java.math.BigInteger bigInteger4) {
            this(i9, i10, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
        }

        @Override // C8.c
        protected C8.c b() {
            return new C8.c.d(this.f497i, this.f498j, this.f499k, this.f500l, this.f487b, this.f488c, this.f489d, this.f490e);
        }

        @Override // C8.c
        protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
            return new C8.f.c(this, dVar, dVar2, z9);
        }

        @Override // C8.c
        public C8.d j(java.math.BigInteger bigInteger) {
            return new C8.d.a(this.f497i, this.f498j, this.f499k, this.f500l, bigInteger);
        }

        @Override // C8.c
        public int p() {
            return this.f497i;
        }

        @Override // C8.c
        public C8.f q() {
            return this.f501m;
        }

        @Override // C8.c
        public boolean v(int i9) {
            return i9 == 0 || i9 == 1 || i9 == 6;
        }

        public d(int i9, int i10, int i11, int i12, java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, java.math.BigInteger bigInteger3, java.math.BigInteger bigInteger4) {
            super(i9, i10, i11, i12);
            this.f497i = i9;
            this.f498j = i10;
            this.f499k = i11;
            this.f500l = i12;
            this.f489d = bigInteger3;
            this.f490e = bigInteger4;
            this.f501m = new C8.f.c(this, null, null);
            this.f487b = j(bigInteger);
            this.f488c = j(bigInteger2);
            this.f491f = 6;
        }

        protected d(int i9, int i10, int i11, int i12, C8.d dVar, C8.d dVar2, java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2) {
            super(i9, i10, i11, i12);
            this.f497i = i9;
            this.f498j = i10;
            this.f499k = i11;
            this.f500l = i12;
            this.f489d = bigInteger;
            this.f490e = bigInteger2;
            this.f501m = new C8.f.c(this, null, null);
            this.f487b = dVar;
            this.f488c = dVar2;
            this.f491f = 6;
        }
    }

    protected c(H8.a aVar) {
        this.f486a = aVar;
    }

    protected void a(C8.f[] fVarArr, int i9, int i10) {
        if (fVarArr == null) {
            throw new java.lang.IllegalArgumentException("'points' cannot be null");
        }
        if (i9 < 0 || i10 < 0 || i9 > fVarArr.length - i10) {
            throw new java.lang.IllegalArgumentException("invalid range specified for 'points'");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            C8.f fVar = fVarArr[i9 + i11];
            if (fVar != null && this != fVar.g()) {
                throw new java.lang.IllegalArgumentException("'points' entries must be null or on this curve");
            }
        }
    }

    protected abstract C8.c b();

    public synchronized C8.c.C0017c c() {
        return new C8.c.C0017c(this.f491f, this.f492g, null);
    }

    public C8.f d(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2) {
        return e(bigInteger, bigInteger2, false);
    }

    public C8.f e(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, boolean z9) {
        return f(j(bigInteger), j(bigInteger2), z9);
    }

    public boolean equals(java.lang.Object obj) {
        if (this != obj) {
            return (obj instanceof C8.c) && i((C8.c) obj);
        }
        return true;
    }

    protected abstract C8.f f(C8.d dVar, C8.d dVar2, boolean z9);

    public C8.f g(byte[] bArr) {
        C8.f q9;
        int p9 = (p() + 7) / 8;
        byte b9 = bArr[0];
        if (b9 != 0) {
            if (b9 == 2 || b9 == 3) {
                if (bArr.length != p9 + 1) {
                    throw new java.lang.IllegalArgumentException("Incorrect length for compressed encoding");
                }
                q9 = h(b9 & 1, J8.b.a(bArr, 1, p9));
                if (!q9.u()) {
                    throw new java.lang.IllegalArgumentException("Invalid point");
                }
            } else if (b9 != 4) {
                if (b9 != 6 && b9 != 7) {
                    throw new java.lang.IllegalArgumentException("Invalid point encoding 0x" + java.lang.Integer.toString(b9, 16));
                }
                if (bArr.length != (p9 * 2) + 1) {
                    throw new java.lang.IllegalArgumentException("Incorrect length for hybrid encoding");
                }
                java.math.BigInteger a9 = J8.b.a(bArr, 1, p9);
                java.math.BigInteger a10 = J8.b.a(bArr, p9 + 1, p9);
                if (a10.testBit(0) != (b9 == 7)) {
                    throw new java.lang.IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                }
                q9 = w(a9, a10);
            } else {
                if (bArr.length != (p9 * 2) + 1) {
                    throw new java.lang.IllegalArgumentException("Incorrect length for uncompressed encoding");
                }
                q9 = w(J8.b.a(bArr, 1, p9), J8.b.a(bArr, p9 + 1, p9));
            }
        } else {
            if (bArr.length != 1) {
                throw new java.lang.IllegalArgumentException("Incorrect length for infinity encoding");
            }
            q9 = q();
        }
        if (b9 == 0 || !q9.o()) {
            return q9;
        }
        throw new java.lang.IllegalArgumentException("Invalid infinity encoding");
    }

    protected abstract C8.f h(int i9, java.math.BigInteger bigInteger);

    public int hashCode() {
        return (o().hashCode() ^ J8.c.a(k().r().hashCode(), 8)) ^ J8.c.a(l().r().hashCode(), 16);
    }

    public boolean i(C8.c cVar) {
        if (this != cVar) {
            return cVar != null && o().equals(cVar.o()) && k().r().equals(cVar.k().r()) && l().r().equals(cVar.l().r());
        }
        return true;
    }

    public abstract C8.d j(java.math.BigInteger bigInteger);

    public C8.d k() {
        return this.f487b;
    }

    public C8.d l() {
        return this.f488c;
    }

    public java.math.BigInteger m() {
        return this.f490e;
    }

    public int n() {
        return this.f491f;
    }

    public H8.a o() {
        return this.f486a;
    }

    public abstract int p();

    public abstract C8.f q();

    public java.math.BigInteger r() {
        return this.f489d;
    }

    public C8.f s(C8.f fVar) {
        if (this == fVar.g()) {
            return fVar;
        }
        if (fVar.o()) {
            return q();
        }
        C8.f s9 = fVar.s();
        return x(s9.l().r(), s9.m().r(), s9.f517e);
    }

    public void t(C8.f[] fVarArr) {
        u(fVarArr, 0, fVarArr.length, null);
    }

    public void u(C8.f[] fVarArr, int i9, int i10, C8.d dVar) {
        a(fVarArr, i9, i10);
        int n9 = n();
        if (n9 == 0 || n9 == 5) {
            if (dVar != null) {
                throw new java.lang.IllegalArgumentException("'iso' not valid for affine coordinates");
            }
            return;
        }
        C8.d[] dVarArr = new C8.d[i10];
        int[] iArr = new int[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = i9 + i12;
            C8.f fVar = fVarArr[i13];
            if (fVar != null && (dVar != null || !fVar.p())) {
                dVarArr[i11] = fVar.n(0);
                iArr[i11] = i13;
                i11++;
            }
        }
        if (i11 == 0) {
            return;
        }
        C8.a.e(dVarArr, 0, i11, dVar);
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = iArr[i14];
            fVarArr[i15] = fVarArr[i15].t(dVarArr[i14]);
        }
    }

    public abstract boolean v(int i9);

    public C8.f w(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2) {
        C8.f d9 = d(bigInteger, bigInteger2);
        if (d9.q()) {
            return d9;
        }
        throw new java.lang.IllegalArgumentException("Invalid point coordinates");
    }

    public C8.f x(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, boolean z9) {
        C8.f e9 = e(bigInteger, bigInteger2, z9);
        if (e9.q()) {
            return e9;
        }
        throw new java.lang.IllegalArgumentException("Invalid point coordinates");
    }

    public static class e extends C8.c.b {

        /* renamed from: h, reason: collision with root package name */
        java.math.BigInteger f502h;

        /* renamed from: i, reason: collision with root package name */
        java.math.BigInteger f503i;

        /* renamed from: j, reason: collision with root package name */
        C8.f.d f504j;

        public e(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, java.math.BigInteger bigInteger3, java.math.BigInteger bigInteger4, java.math.BigInteger bigInteger5) {
            super(bigInteger);
            this.f502h = bigInteger;
            this.f503i = C8.d.b.s(bigInteger);
            this.f504j = new C8.f.d(this, null, null);
            this.f487b = j(bigInteger2);
            this.f488c = j(bigInteger3);
            this.f489d = bigInteger4;
            this.f490e = bigInteger5;
            this.f491f = 4;
        }

        @Override // C8.c
        protected C8.c b() {
            return new C8.c.e(this.f502h, this.f503i, this.f487b, this.f488c, this.f489d, this.f490e);
        }

        @Override // C8.c
        protected C8.f f(C8.d dVar, C8.d dVar2, boolean z9) {
            return new C8.f.d(this, dVar, dVar2, z9);
        }

        @Override // C8.c
        public C8.d j(java.math.BigInteger bigInteger) {
            return new C8.d.b(this.f502h, this.f503i, bigInteger);
        }

        @Override // C8.c
        public int p() {
            return this.f502h.bitLength();
        }

        @Override // C8.c
        public C8.f q() {
            return this.f504j;
        }

        @Override // C8.c
        public C8.f s(C8.f fVar) {
            int n9;
            return (this == fVar.g() || n() != 2 || fVar.o() || !((n9 = fVar.g().n()) == 2 || n9 == 3 || n9 == 4)) ? super.s(fVar) : new C8.f.d(this, j(fVar.f514b.r()), j(fVar.f515c.r()), new C8.d[]{j(fVar.f516d[0].r())}, fVar.f517e);
        }

        @Override // C8.c
        public boolean v(int i9) {
            return i9 == 0 || i9 == 1 || i9 == 2 || i9 == 4;
        }

        protected e(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2, C8.d dVar, C8.d dVar2, java.math.BigInteger bigInteger3, java.math.BigInteger bigInteger4) {
            super(bigInteger);
            this.f502h = bigInteger;
            this.f503i = bigInteger2;
            this.f504j = new C8.f.d(this, null, null);
            this.f487b = dVar;
            this.f488c = dVar2;
            this.f489d = bigInteger3;
            this.f490e = bigInteger4;
            this.f491f = 4;
        }
    }
}
