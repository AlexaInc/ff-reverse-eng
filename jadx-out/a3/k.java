package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class k extends a3.u {

    /* renamed from: a, reason: collision with root package name */
    private final long f6698a;

    /* renamed from: b, reason: collision with root package name */
    private final long f6699b;

    /* renamed from: c, reason: collision with root package name */
    private final a3.o f6700c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f6701d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f6702e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f6703f;

    /* renamed from: g, reason: collision with root package name */
    private final a3.x f6704g;

    static final class b extends a3.u.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Long f6705a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Long f6706b;

        /* renamed from: c, reason: collision with root package name */
        private a3.o f6707c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.Integer f6708d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.String f6709e;

        /* renamed from: f, reason: collision with root package name */
        private java.util.List f6710f;

        /* renamed from: g, reason: collision with root package name */
        private a3.x f6711g;

        b() {
        }

        @Override // a3.u.a
        public a3.u a() {
            java.lang.String str = "";
            if (this.f6705a == null) {
                str = " requestTimeMs";
            }
            if (this.f6706b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new a3.k(this.f6705a.longValue(), this.f6706b.longValue(), this.f6707c, this.f6708d, this.f6709e, this.f6710f, this.f6711g);
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // a3.u.a
        public a3.u.a b(a3.o oVar) {
            this.f6707c = oVar;
            return this;
        }

        @Override // a3.u.a
        public a3.u.a c(java.util.List list) {
            this.f6710f = list;
            return this;
        }

        @Override // a3.u.a
        a3.u.a d(java.lang.Integer num) {
            this.f6708d = num;
            return this;
        }

        @Override // a3.u.a
        a3.u.a e(java.lang.String str) {
            this.f6709e = str;
            return this;
        }

        @Override // a3.u.a
        public a3.u.a f(a3.x xVar) {
            this.f6711g = xVar;
            return this;
        }

        @Override // a3.u.a
        public a3.u.a g(long j9) {
            this.f6705a = java.lang.Long.valueOf(j9);
            return this;
        }

        @Override // a3.u.a
        public a3.u.a h(long j9) {
            this.f6706b = java.lang.Long.valueOf(j9);
            return this;
        }
    }

    @Override // a3.u
    public a3.o b() {
        return this.f6700c;
    }

    @Override // a3.u
    public java.util.List c() {
        return this.f6703f;
    }

    @Override // a3.u
    public java.lang.Integer d() {
        return this.f6701d;
    }

    @Override // a3.u
    public java.lang.String e() {
        return this.f6702e;
    }

    public boolean equals(java.lang.Object obj) {
        a3.o oVar;
        java.lang.Integer num;
        java.lang.String str;
        java.util.List list;
        a3.x xVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a3.u) {
            a3.u uVar = (a3.u) obj;
            if (this.f6698a == uVar.g() && this.f6699b == uVar.h() && ((oVar = this.f6700c) != null ? oVar.equals(uVar.b()) : uVar.b() == null) && ((num = this.f6701d) != null ? num.equals(uVar.d()) : uVar.d() == null) && ((str = this.f6702e) != null ? str.equals(uVar.e()) : uVar.e() == null) && ((list = this.f6703f) != null ? list.equals(uVar.c()) : uVar.c() == null) && ((xVar = this.f6704g) != null ? xVar.equals(uVar.f()) : uVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // a3.u
    public a3.x f() {
        return this.f6704g;
    }

    @Override // a3.u
    public long g() {
        return this.f6698a;
    }

    @Override // a3.u
    public long h() {
        return this.f6699b;
    }

    public int hashCode() {
        long j9 = this.f6698a;
        long j10 = this.f6699b;
        int i9 = (((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        a3.o oVar = this.f6700c;
        int hashCode = (i9 ^ (oVar == null ? 0 : oVar.hashCode())) * 1000003;
        java.lang.Integer num = this.f6701d;
        int hashCode2 = (hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        java.lang.String str = this.f6702e;
        int hashCode3 = (hashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        java.util.List list = this.f6703f;
        int hashCode4 = (hashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        a3.x xVar = this.f6704g;
        return hashCode4 ^ (xVar != null ? xVar.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "LogRequest{requestTimeMs=" + this.f6698a + ", requestUptimeMs=" + this.f6699b + ", clientInfo=" + this.f6700c + ", logSource=" + this.f6701d + ", logSourceName=" + this.f6702e + ", logEvents=" + this.f6703f + ", qosTier=" + this.f6704g + "}";
    }

    private k(long j9, long j10, a3.o oVar, java.lang.Integer num, java.lang.String str, java.util.List list, a3.x xVar) {
        this.f6698a = j9;
        this.f6699b = j10;
        this.f6700c = oVar;
        this.f6701d = num;
        this.f6702e = str;
        this.f6703f = list;
        this.f6704g = xVar;
    }
}
