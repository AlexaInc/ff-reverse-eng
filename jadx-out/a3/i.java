package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class i extends a3.s {

    /* renamed from: a, reason: collision with root package name */
    private final a3.r f6678a;

    static final class b extends a3.s.a {

        /* renamed from: a, reason: collision with root package name */
        private a3.r f6679a;

        b() {
        }

        @Override // a3.s.a
        public a3.s a() {
            return new a3.i(this.f6679a);
        }

        @Override // a3.s.a
        public a3.s.a b(a3.r rVar) {
            this.f6679a = rVar;
            return this;
        }
    }

    @Override // a3.s
    public a3.r b() {
        return this.f6678a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a3.s)) {
            return false;
        }
        a3.r rVar = this.f6678a;
        a3.r b9 = ((a3.s) obj).b();
        return rVar == null ? b9 == null : rVar.equals(b9);
    }

    public int hashCode() {
        a3.r rVar = this.f6678a;
        return (rVar == null ? 0 : rVar.hashCode()) ^ 1000003;
    }

    public java.lang.String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f6678a + "}";
    }

    private i(a3.r rVar) {
        this.f6678a = rVar;
    }
}
