package O5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class a extends O5.d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f3026a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f3027b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f3028c;

    /* renamed from: d, reason: collision with root package name */
    private final O5.f f3029d;

    /* renamed from: e, reason: collision with root package name */
    private final O5.d.b f3030e;

    static final class b extends O5.d.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f3031a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f3032b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f3033c;

        /* renamed from: d, reason: collision with root package name */
        private O5.f f3034d;

        /* renamed from: e, reason: collision with root package name */
        private O5.d.b f3035e;

        b() {
        }

        @Override // O5.d.a
        public O5.d a() {
            return new O5.a(this.f3031a, this.f3032b, this.f3033c, this.f3034d, this.f3035e);
        }

        @Override // O5.d.a
        public O5.d.a b(O5.f fVar) {
            this.f3034d = fVar;
            return this;
        }

        @Override // O5.d.a
        public O5.d.a c(java.lang.String str) {
            this.f3032b = str;
            return this;
        }

        @Override // O5.d.a
        public O5.d.a d(java.lang.String str) {
            this.f3033c = str;
            return this;
        }

        @Override // O5.d.a
        public O5.d.a e(O5.d.b bVar) {
            this.f3035e = bVar;
            return this;
        }

        @Override // O5.d.a
        public O5.d.a f(java.lang.String str) {
            this.f3031a = str;
            return this;
        }
    }

    @Override // O5.d
    public O5.f b() {
        return this.f3029d;
    }

    @Override // O5.d
    public java.lang.String c() {
        return this.f3027b;
    }

    @Override // O5.d
    public java.lang.String d() {
        return this.f3028c;
    }

    @Override // O5.d
    public O5.d.b e() {
        return this.f3030e;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O5.d) {
            O5.d dVar = (O5.d) obj;
            java.lang.String str = this.f3026a;
            if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
                java.lang.String str2 = this.f3027b;
                if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                    java.lang.String str3 = this.f3028c;
                    if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                        O5.f fVar = this.f3029d;
                        if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                            O5.d.b bVar = this.f3030e;
                            if (bVar != null ? bVar.equals(dVar.e()) : dVar.e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // O5.d
    public java.lang.String f() {
        return this.f3026a;
    }

    public int hashCode() {
        java.lang.String str = this.f3026a;
        int hashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        java.lang.String str2 = this.f3027b;
        int hashCode2 = (hashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        java.lang.String str3 = this.f3028c;
        int hashCode3 = (hashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        O5.f fVar = this.f3029d;
        int hashCode4 = (hashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        O5.d.b bVar = this.f3030e;
        return hashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "InstallationResponse{uri=" + this.f3026a + ", fid=" + this.f3027b + ", refreshToken=" + this.f3028c + ", authToken=" + this.f3029d + ", responseCode=" + this.f3030e + "}";
    }

    private a(java.lang.String str, java.lang.String str2, java.lang.String str3, O5.f fVar, O5.d.b bVar) {
        this.f3026a = str;
        this.f3027b = str2;
        this.f3028c = str3;
        this.f3029d = fVar;
        this.f3030e = bVar;
    }
}
