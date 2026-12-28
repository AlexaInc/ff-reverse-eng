package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class l extends x5.F.e.d {

    /* renamed from: a, reason: collision with root package name */
    private final long f32575a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32576b;

    /* renamed from: c, reason: collision with root package name */
    private final x5.F.e.d.a f32577c;

    /* renamed from: d, reason: collision with root package name */
    private final x5.F.e.d.c f32578d;

    /* renamed from: e, reason: collision with root package name */
    private final x5.F.e.d.AbstractC0420d f32579e;

    /* renamed from: f, reason: collision with root package name */
    private final x5.F.e.d.f f32580f;

    static final class b extends x5.F.e.d.b {

        /* renamed from: a, reason: collision with root package name */
        private long f32581a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32582b;

        /* renamed from: c, reason: collision with root package name */
        private x5.F.e.d.a f32583c;

        /* renamed from: d, reason: collision with root package name */
        private x5.F.e.d.c f32584d;

        /* renamed from: e, reason: collision with root package name */
        private x5.F.e.d.AbstractC0420d f32585e;

        /* renamed from: f, reason: collision with root package name */
        private x5.F.e.d.f f32586f;

        /* renamed from: g, reason: collision with root package name */
        private byte f32587g;

        @Override // x5.F.e.d.b
        public x5.F.e.d a() {
            java.lang.String str;
            x5.F.e.d.a aVar;
            x5.F.e.d.c cVar;
            if (this.f32587g == 1 && (str = this.f32582b) != null && (aVar = this.f32583c) != null && (cVar = this.f32584d) != null) {
                return new x5.l(this.f32581a, str, aVar, cVar, this.f32585e, this.f32586f);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if ((1 & this.f32587g) == 0) {
                sb.append(" timestamp");
            }
            if (this.f32582b == null) {
                sb.append(" type");
            }
            if (this.f32583c == null) {
                sb.append(" app");
            }
            if (this.f32584d == null) {
                sb.append(" device");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.b
        public x5.F.e.d.b b(x5.F.e.d.a aVar) {
            if (aVar == null) {
                throw new java.lang.NullPointerException("Null app");
            }
            this.f32583c = aVar;
            return this;
        }

        @Override // x5.F.e.d.b
        public x5.F.e.d.b c(x5.F.e.d.c cVar) {
            if (cVar == null) {
                throw new java.lang.NullPointerException("Null device");
            }
            this.f32584d = cVar;
            return this;
        }

        @Override // x5.F.e.d.b
        public x5.F.e.d.b d(x5.F.e.d.AbstractC0420d abstractC0420d) {
            this.f32585e = abstractC0420d;
            return this;
        }

        @Override // x5.F.e.d.b
        public x5.F.e.d.b e(x5.F.e.d.f fVar) {
            this.f32586f = fVar;
            return this;
        }

        @Override // x5.F.e.d.b
        public x5.F.e.d.b f(long j9) {
            this.f32581a = j9;
            this.f32587g = (byte) (this.f32587g | 1);
            return this;
        }

        @Override // x5.F.e.d.b
        public x5.F.e.d.b g(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null type");
            }
            this.f32582b = str;
            return this;
        }

        b() {
        }

        private b(x5.F.e.d dVar) {
            this.f32581a = dVar.f();
            this.f32582b = dVar.g();
            this.f32583c = dVar.b();
            this.f32584d = dVar.c();
            this.f32585e = dVar.d();
            this.f32586f = dVar.e();
            this.f32587g = (byte) 1;
        }
    }

    @Override // x5.F.e.d
    public x5.F.e.d.a b() {
        return this.f32577c;
    }

    @Override // x5.F.e.d
    public x5.F.e.d.c c() {
        return this.f32578d;
    }

    @Override // x5.F.e.d
    public x5.F.e.d.AbstractC0420d d() {
        return this.f32579e;
    }

    @Override // x5.F.e.d
    public x5.F.e.d.f e() {
        return this.f32580f;
    }

    public boolean equals(java.lang.Object obj) {
        x5.F.e.d.AbstractC0420d abstractC0420d;
        x5.F.e.d.f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d) {
            x5.F.e.d dVar = (x5.F.e.d) obj;
            if (this.f32575a == dVar.f() && this.f32576b.equals(dVar.g()) && this.f32577c.equals(dVar.b()) && this.f32578d.equals(dVar.c()) && ((abstractC0420d = this.f32579e) != null ? abstractC0420d.equals(dVar.d()) : dVar.d() == null) && ((fVar = this.f32580f) != null ? fVar.equals(dVar.e()) : dVar.e() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.F.e.d
    public long f() {
        return this.f32575a;
    }

    @Override // x5.F.e.d
    public java.lang.String g() {
        return this.f32576b;
    }

    @Override // x5.F.e.d
    public x5.F.e.d.b h() {
        return new x5.l.b(this);
    }

    public int hashCode() {
        long j9 = this.f32575a;
        int hashCode = (((((((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ this.f32576b.hashCode()) * 1000003) ^ this.f32577c.hashCode()) * 1000003) ^ this.f32578d.hashCode()) * 1000003;
        x5.F.e.d.AbstractC0420d abstractC0420d = this.f32579e;
        int hashCode2 = (hashCode ^ (abstractC0420d == null ? 0 : abstractC0420d.hashCode())) * 1000003;
        x5.F.e.d.f fVar = this.f32580f;
        return hashCode2 ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "Event{timestamp=" + this.f32575a + ", type=" + this.f32576b + ", app=" + this.f32577c + ", device=" + this.f32578d + ", log=" + this.f32579e + ", rollouts=" + this.f32580f + "}";
    }

    private l(long j9, java.lang.String str, x5.F.e.d.a aVar, x5.F.e.d.c cVar, x5.F.e.d.AbstractC0420d abstractC0420d, x5.F.e.d.f fVar) {
        this.f32575a = j9;
        this.f32576b = str;
        this.f32577c = aVar;
        this.f32578d = cVar;
        this.f32579e = abstractC0420d;
        this.f32580f = fVar;
    }
}
