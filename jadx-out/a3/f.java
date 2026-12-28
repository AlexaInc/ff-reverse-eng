package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class f extends a3.p {

    /* renamed from: a, reason: collision with root package name */
    private final a3.s f6668a;

    /* renamed from: b, reason: collision with root package name */
    private final a3.p.b f6669b;

    static final class b extends a3.p.a {

        /* renamed from: a, reason: collision with root package name */
        private a3.s f6670a;

        /* renamed from: b, reason: collision with root package name */
        private a3.p.b f6671b;

        b() {
        }

        @Override // a3.p.a
        public a3.p a() {
            return new a3.f(this.f6670a, this.f6671b);
        }

        @Override // a3.p.a
        public a3.p.a b(a3.s sVar) {
            this.f6670a = sVar;
            return this;
        }

        @Override // a3.p.a
        public a3.p.a c(a3.p.b bVar) {
            this.f6671b = bVar;
            return this;
        }
    }

    @Override // a3.p
    public a3.s b() {
        return this.f6668a;
    }

    @Override // a3.p
    public a3.p.b c() {
        return this.f6669b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a3.p) {
            a3.p pVar = (a3.p) obj;
            a3.s sVar = this.f6668a;
            if (sVar != null ? sVar.equals(pVar.b()) : pVar.b() == null) {
                a3.p.b bVar = this.f6669b;
                if (bVar != null ? bVar.equals(pVar.c()) : pVar.c() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        a3.s sVar = this.f6668a;
        int hashCode = ((sVar == null ? 0 : sVar.hashCode()) ^ 1000003) * 1000003;
        a3.p.b bVar = this.f6669b;
        return hashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "ComplianceData{privacyContext=" + this.f6668a + ", productIdOrigin=" + this.f6669b + "}";
    }

    private f(a3.s sVar, a3.p.b bVar) {
        this.f6668a = sVar;
        this.f6669b = bVar;
    }
}
