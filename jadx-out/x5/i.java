package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class i extends x5.F.e.a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32544a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32545b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f32546c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f32547d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f32548e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f32549f;

    static final class b extends x5.F.e.a.AbstractC0407a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32550a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32551b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f32552c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f32553d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.String f32554e;

        /* renamed from: f, reason: collision with root package name */
        private java.lang.String f32555f;

        b() {
        }

        @Override // x5.F.e.a.AbstractC0407a
        public x5.F.e.a a() {
            java.lang.String str;
            java.lang.String str2 = this.f32550a;
            if (str2 != null && (str = this.f32551b) != null) {
                return new x5.i(str2, str, this.f32552c, null, this.f32553d, this.f32554e, this.f32555f);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32550a == null) {
                sb.append(" identifier");
            }
            if (this.f32551b == null) {
                sb.append(" version");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.a.AbstractC0407a
        public x5.F.e.a.AbstractC0407a b(java.lang.String str) {
            this.f32554e = str;
            return this;
        }

        @Override // x5.F.e.a.AbstractC0407a
        public x5.F.e.a.AbstractC0407a c(java.lang.String str) {
            this.f32555f = str;
            return this;
        }

        @Override // x5.F.e.a.AbstractC0407a
        public x5.F.e.a.AbstractC0407a d(java.lang.String str) {
            this.f32552c = str;
            return this;
        }

        @Override // x5.F.e.a.AbstractC0407a
        public x5.F.e.a.AbstractC0407a e(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null identifier");
            }
            this.f32550a = str;
            return this;
        }

        @Override // x5.F.e.a.AbstractC0407a
        public x5.F.e.a.AbstractC0407a f(java.lang.String str) {
            this.f32553d = str;
            return this;
        }

        @Override // x5.F.e.a.AbstractC0407a
        public x5.F.e.a.AbstractC0407a g(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null version");
            }
            this.f32551b = str;
            return this;
        }
    }

    @Override // x5.F.e.a
    public java.lang.String b() {
        return this.f32548e;
    }

    @Override // x5.F.e.a
    public java.lang.String c() {
        return this.f32549f;
    }

    @Override // x5.F.e.a
    public java.lang.String d() {
        return this.f32546c;
    }

    @Override // x5.F.e.a
    public java.lang.String e() {
        return this.f32544a;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.a) {
            x5.F.e.a aVar = (x5.F.e.a) obj;
            if (this.f32544a.equals(aVar.e()) && this.f32545b.equals(aVar.h()) && ((str = this.f32546c) != null ? str.equals(aVar.d()) : aVar.d() == null)) {
                aVar.g();
                java.lang.String str2 = this.f32547d;
                if (str2 != null ? str2.equals(aVar.f()) : aVar.f() == null) {
                    java.lang.String str3 = this.f32548e;
                    if (str3 != null ? str3.equals(aVar.b()) : aVar.b() == null) {
                        java.lang.String str4 = this.f32549f;
                        if (str4 != null ? str4.equals(aVar.c()) : aVar.c() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // x5.F.e.a
    public java.lang.String f() {
        return this.f32547d;
    }

    @Override // x5.F.e.a
    public x5.F.e.a.b g() {
        return null;
    }

    @Override // x5.F.e.a
    public java.lang.String h() {
        return this.f32545b;
    }

    public int hashCode() {
        int hashCode = (((this.f32544a.hashCode() ^ 1000003) * 1000003) ^ this.f32545b.hashCode()) * 1000003;
        java.lang.String str = this.f32546c;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * (-721379959);
        java.lang.String str2 = this.f32547d;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        java.lang.String str3 = this.f32548e;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        java.lang.String str4 = this.f32549f;
        return hashCode4 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "Application{identifier=" + this.f32544a + ", version=" + this.f32545b + ", displayVersion=" + this.f32546c + ", organization=" + ((java.lang.Object) null) + ", installationUuid=" + this.f32547d + ", developmentPlatform=" + this.f32548e + ", developmentPlatformVersion=" + this.f32549f + "}";
    }

    private i(java.lang.String str, java.lang.String str2, java.lang.String str3, x5.F.e.a.b bVar, java.lang.String str4, java.lang.String str5, java.lang.String str6) {
        this.f32544a = str;
        this.f32545b = str2;
        this.f32546c = str3;
        this.f32547d = str4;
        this.f32548e = str5;
        this.f32549f = str6;
    }
}
