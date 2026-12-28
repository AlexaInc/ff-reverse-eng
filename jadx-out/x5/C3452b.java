package x5;

/* renamed from: x5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3452b extends x5.F {

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32457b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f32458c;

    /* renamed from: d, reason: collision with root package name */
    private final int f32459d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f32460e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f32461f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f32462g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f32463h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.String f32464i;

    /* renamed from: j, reason: collision with root package name */
    private final java.lang.String f32465j;

    /* renamed from: k, reason: collision with root package name */
    private final x5.F.e f32466k;

    /* renamed from: l, reason: collision with root package name */
    private final x5.F.d f32467l;

    /* renamed from: m, reason: collision with root package name */
    private final x5.F.a f32468m;

    /* renamed from: x5.b$b, reason: collision with other inner class name */
    static final class C0424b extends x5.F.b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32469a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32470b;

        /* renamed from: c, reason: collision with root package name */
        private int f32471c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f32472d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.String f32473e;

        /* renamed from: f, reason: collision with root package name */
        private java.lang.String f32474f;

        /* renamed from: g, reason: collision with root package name */
        private java.lang.String f32475g;

        /* renamed from: h, reason: collision with root package name */
        private java.lang.String f32476h;

        /* renamed from: i, reason: collision with root package name */
        private java.lang.String f32477i;

        /* renamed from: j, reason: collision with root package name */
        private x5.F.e f32478j;

        /* renamed from: k, reason: collision with root package name */
        private x5.F.d f32479k;

        /* renamed from: l, reason: collision with root package name */
        private x5.F.a f32480l;

        /* renamed from: m, reason: collision with root package name */
        private byte f32481m;

        @Override // x5.F.b
        public x5.F a() {
            if (this.f32481m == 1 && this.f32469a != null && this.f32470b != null && this.f32472d != null && this.f32476h != null && this.f32477i != null) {
                return new x5.C3452b(this.f32469a, this.f32470b, this.f32471c, this.f32472d, this.f32473e, this.f32474f, this.f32475g, this.f32476h, this.f32477i, this.f32478j, this.f32479k, this.f32480l);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32469a == null) {
                sb.append(" sdkVersion");
            }
            if (this.f32470b == null) {
                sb.append(" gmpAppId");
            }
            if ((1 & this.f32481m) == 0) {
                sb.append(" platform");
            }
            if (this.f32472d == null) {
                sb.append(" installationUuid");
            }
            if (this.f32476h == null) {
                sb.append(" buildVersion");
            }
            if (this.f32477i == null) {
                sb.append(" displayVersion");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.b
        public x5.F.b b(x5.F.a aVar) {
            this.f32480l = aVar;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b c(java.lang.String str) {
            this.f32475g = str;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b d(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null buildVersion");
            }
            this.f32476h = str;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b e(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null displayVersion");
            }
            this.f32477i = str;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b f(java.lang.String str) {
            this.f32474f = str;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b g(java.lang.String str) {
            this.f32473e = str;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b h(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null gmpAppId");
            }
            this.f32470b = str;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b i(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null installationUuid");
            }
            this.f32472d = str;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b j(x5.F.d dVar) {
            this.f32479k = dVar;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b k(int i9) {
            this.f32471c = i9;
            this.f32481m = (byte) (this.f32481m | 1);
            return this;
        }

        @Override // x5.F.b
        public x5.F.b l(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null sdkVersion");
            }
            this.f32469a = str;
            return this;
        }

        @Override // x5.F.b
        public x5.F.b m(x5.F.e eVar) {
            this.f32478j = eVar;
            return this;
        }

        C0424b() {
        }

        private C0424b(x5.F f9) {
            this.f32469a = f9.m();
            this.f32470b = f9.i();
            this.f32471c = f9.l();
            this.f32472d = f9.j();
            this.f32473e = f9.h();
            this.f32474f = f9.g();
            this.f32475g = f9.d();
            this.f32476h = f9.e();
            this.f32477i = f9.f();
            this.f32478j = f9.n();
            this.f32479k = f9.k();
            this.f32480l = f9.c();
            this.f32481m = (byte) 1;
        }
    }

    @Override // x5.F
    public x5.F.a c() {
        return this.f32468m;
    }

    @Override // x5.F
    public java.lang.String d() {
        return this.f32463h;
    }

    @Override // x5.F
    public java.lang.String e() {
        return this.f32464i;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        x5.F.e eVar;
        x5.F.d dVar;
        x5.F.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F) {
            x5.F f9 = (x5.F) obj;
            if (this.f32457b.equals(f9.m()) && this.f32458c.equals(f9.i()) && this.f32459d == f9.l() && this.f32460e.equals(f9.j()) && ((str = this.f32461f) != null ? str.equals(f9.h()) : f9.h() == null) && ((str2 = this.f32462g) != null ? str2.equals(f9.g()) : f9.g() == null) && ((str3 = this.f32463h) != null ? str3.equals(f9.d()) : f9.d() == null) && this.f32464i.equals(f9.e()) && this.f32465j.equals(f9.f()) && ((eVar = this.f32466k) != null ? eVar.equals(f9.n()) : f9.n() == null) && ((dVar = this.f32467l) != null ? dVar.equals(f9.k()) : f9.k() == null) && ((aVar = this.f32468m) != null ? aVar.equals(f9.c()) : f9.c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // x5.F
    public java.lang.String f() {
        return this.f32465j;
    }

    @Override // x5.F
    public java.lang.String g() {
        return this.f32462g;
    }

    @Override // x5.F
    public java.lang.String h() {
        return this.f32461f;
    }

    public int hashCode() {
        int hashCode = (((((((this.f32457b.hashCode() ^ 1000003) * 1000003) ^ this.f32458c.hashCode()) * 1000003) ^ this.f32459d) * 1000003) ^ this.f32460e.hashCode()) * 1000003;
        java.lang.String str = this.f32461f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        java.lang.String str2 = this.f32462g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        java.lang.String str3 = this.f32463h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f32464i.hashCode()) * 1000003) ^ this.f32465j.hashCode()) * 1000003;
        x5.F.e eVar = this.f32466k;
        int hashCode5 = (hashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        x5.F.d dVar = this.f32467l;
        int hashCode6 = (hashCode5 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        x5.F.a aVar = this.f32468m;
        return hashCode6 ^ (aVar != null ? aVar.hashCode() : 0);
    }

    @Override // x5.F
    public java.lang.String i() {
        return this.f32458c;
    }

    @Override // x5.F
    public java.lang.String j() {
        return this.f32460e;
    }

    @Override // x5.F
    public x5.F.d k() {
        return this.f32467l;
    }

    @Override // x5.F
    public int l() {
        return this.f32459d;
    }

    @Override // x5.F
    public java.lang.String m() {
        return this.f32457b;
    }

    @Override // x5.F
    public x5.F.e n() {
        return this.f32466k;
    }

    @Override // x5.F
    protected x5.F.b o() {
        return new x5.C3452b.C0424b(this);
    }

    public java.lang.String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f32457b + ", gmpAppId=" + this.f32458c + ", platform=" + this.f32459d + ", installationUuid=" + this.f32460e + ", firebaseInstallationId=" + this.f32461f + ", firebaseAuthenticationToken=" + this.f32462g + ", appQualitySessionId=" + this.f32463h + ", buildVersion=" + this.f32464i + ", displayVersion=" + this.f32465j + ", session=" + this.f32466k + ", ndkPayload=" + this.f32467l + ", appExitInfo=" + this.f32468m + "}";
    }

    private C3452b(java.lang.String str, java.lang.String str2, int i9, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, x5.F.e eVar, x5.F.d dVar, x5.F.a aVar) {
        this.f32457b = str;
        this.f32458c = str2;
        this.f32459d = i9;
        this.f32460e = str3;
        this.f32461f = str4;
        this.f32462g = str5;
        this.f32463h = str6;
        this.f32464i = str7;
        this.f32465j = str8;
        this.f32466k = eVar;
        this.f32467l = dVar;
        this.f32468m = aVar;
    }
}
