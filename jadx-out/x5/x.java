package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class x extends x5.F.e.d.AbstractC0421e.b {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32691a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32692b;

    static final class b extends x5.F.e.d.AbstractC0421e.b.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32693a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32694b;

        b() {
        }

        @Override // x5.F.e.d.AbstractC0421e.b.a
        public x5.F.e.d.AbstractC0421e.b a() {
            java.lang.String str;
            java.lang.String str2 = this.f32693a;
            if (str2 != null && (str = this.f32694b) != null) {
                return new x5.x(str2, str);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32693a == null) {
                sb.append(" rolloutId");
            }
            if (this.f32694b == null) {
                sb.append(" variantId");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.AbstractC0421e.b.a
        public x5.F.e.d.AbstractC0421e.b.a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null rolloutId");
            }
            this.f32693a = str;
            return this;
        }

        @Override // x5.F.e.d.AbstractC0421e.b.a
        public x5.F.e.d.AbstractC0421e.b.a c(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null variantId");
            }
            this.f32694b = str;
            return this;
        }
    }

    @Override // x5.F.e.d.AbstractC0421e.b
    public java.lang.String b() {
        return this.f32691a;
    }

    @Override // x5.F.e.d.AbstractC0421e.b
    public java.lang.String c() {
        return this.f32692b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.AbstractC0421e.b) {
            x5.F.e.d.AbstractC0421e.b bVar = (x5.F.e.d.AbstractC0421e.b) obj;
            if (this.f32691a.equals(bVar.b()) && this.f32692b.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f32691a.hashCode() ^ 1000003) * 1000003) ^ this.f32692b.hashCode();
    }

    public java.lang.String toString() {
        return "RolloutVariant{rolloutId=" + this.f32691a + ", variantId=" + this.f32692b + "}";
    }

    private x(java.lang.String str, java.lang.String str2) {
        this.f32691a = str;
        this.f32692b = str2;
    }
}
