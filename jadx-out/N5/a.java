package N5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class a extends N5.d {

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f2795b;

    /* renamed from: c, reason: collision with root package name */
    private final N5.c.a f2796c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f2797d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f2798e;

    /* renamed from: f, reason: collision with root package name */
    private final long f2799f;

    /* renamed from: g, reason: collision with root package name */
    private final long f2800g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f2801h;

    static final class b extends N5.d.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f2802a;

        /* renamed from: b, reason: collision with root package name */
        private N5.c.a f2803b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f2804c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f2805d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.Long f2806e;

        /* renamed from: f, reason: collision with root package name */
        private java.lang.Long f2807f;

        /* renamed from: g, reason: collision with root package name */
        private java.lang.String f2808g;

        @Override // N5.d.a
        public N5.d a() {
            java.lang.String str = "";
            if (this.f2803b == null) {
                str = " registrationStatus";
            }
            if (this.f2806e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f2807f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new N5.a(this.f2802a, this.f2803b, this.f2804c, this.f2805d, this.f2806e.longValue(), this.f2807f.longValue(), this.f2808g);
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // N5.d.a
        public N5.d.a b(java.lang.String str) {
            this.f2804c = str;
            return this;
        }

        @Override // N5.d.a
        public N5.d.a c(long j9) {
            this.f2806e = java.lang.Long.valueOf(j9);
            return this;
        }

        @Override // N5.d.a
        public N5.d.a d(java.lang.String str) {
            this.f2802a = str;
            return this;
        }

        @Override // N5.d.a
        public N5.d.a e(java.lang.String str) {
            this.f2808g = str;
            return this;
        }

        @Override // N5.d.a
        public N5.d.a f(java.lang.String str) {
            this.f2805d = str;
            return this;
        }

        @Override // N5.d.a
        public N5.d.a g(N5.c.a aVar) {
            if (aVar == null) {
                throw new java.lang.NullPointerException("Null registrationStatus");
            }
            this.f2803b = aVar;
            return this;
        }

        @Override // N5.d.a
        public N5.d.a h(long j9) {
            this.f2807f = java.lang.Long.valueOf(j9);
            return this;
        }

        b() {
        }

        private b(N5.d dVar) {
            this.f2802a = dVar.d();
            this.f2803b = dVar.g();
            this.f2804c = dVar.b();
            this.f2805d = dVar.f();
            this.f2806e = java.lang.Long.valueOf(dVar.c());
            this.f2807f = java.lang.Long.valueOf(dVar.h());
            this.f2808g = dVar.e();
        }
    }

    @Override // N5.d
    public java.lang.String b() {
        return this.f2797d;
    }

    @Override // N5.d
    public long c() {
        return this.f2799f;
    }

    @Override // N5.d
    public java.lang.String d() {
        return this.f2795b;
    }

    @Override // N5.d
    public java.lang.String e() {
        return this.f2801h;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof N5.d) {
            N5.d dVar = (N5.d) obj;
            java.lang.String str4 = this.f2795b;
            if (str4 != null ? str4.equals(dVar.d()) : dVar.d() == null) {
                if (this.f2796c.equals(dVar.g()) && ((str = this.f2797d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f2798e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f2799f == dVar.c() && this.f2800g == dVar.h() && ((str3 = this.f2801h) != null ? str3.equals(dVar.e()) : dVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // N5.d
    public java.lang.String f() {
        return this.f2798e;
    }

    @Override // N5.d
    public N5.c.a g() {
        return this.f2796c;
    }

    @Override // N5.d
    public long h() {
        return this.f2800g;
    }

    public int hashCode() {
        java.lang.String str = this.f2795b;
        int hashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f2796c.hashCode()) * 1000003;
        java.lang.String str2 = this.f2797d;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        java.lang.String str3 = this.f2798e;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j9 = this.f2799f;
        int i9 = (hashCode3 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f2800g;
        int i10 = (i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        java.lang.String str4 = this.f2801h;
        return i10 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // N5.d
    public N5.d.a n() {
        return new N5.a.b(this);
    }

    public java.lang.String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f2795b + ", registrationStatus=" + this.f2796c + ", authToken=" + this.f2797d + ", refreshToken=" + this.f2798e + ", expiresInSecs=" + this.f2799f + ", tokenCreationEpochInSecs=" + this.f2800g + ", fisError=" + this.f2801h + "}";
    }

    private a(java.lang.String str, N5.c.a aVar, java.lang.String str2, java.lang.String str3, long j9, long j10, java.lang.String str4) {
        this.f2795b = str;
        this.f2796c = aVar;
        this.f2797d = str2;
        this.f2798e = str3;
        this.f2799f = j9;
        this.f2800g = j10;
        this.f2801h = str4;
    }
}
