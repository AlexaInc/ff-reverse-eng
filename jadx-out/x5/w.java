package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class w extends x5.F.e.d.AbstractC0421e {

    /* renamed from: a, reason: collision with root package name */
    private final x5.F.e.d.AbstractC0421e.b f32682a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32683b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f32684c;

    /* renamed from: d, reason: collision with root package name */
    private final long f32685d;

    static final class b extends x5.F.e.d.AbstractC0421e.a {

        /* renamed from: a, reason: collision with root package name */
        private x5.F.e.d.AbstractC0421e.b f32686a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32687b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f32688c;

        /* renamed from: d, reason: collision with root package name */
        private long f32689d;

        /* renamed from: e, reason: collision with root package name */
        private byte f32690e;

        b() {
        }

        @Override // x5.F.e.d.AbstractC0421e.a
        public x5.F.e.d.AbstractC0421e a() {
            x5.F.e.d.AbstractC0421e.b bVar;
            java.lang.String str;
            java.lang.String str2;
            if (this.f32690e == 1 && (bVar = this.f32686a) != null && (str = this.f32687b) != null && (str2 = this.f32688c) != null) {
                return new x5.w(bVar, str, str2, this.f32689d);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32686a == null) {
                sb.append(" rolloutVariant");
            }
            if (this.f32687b == null) {
                sb.append(" parameterKey");
            }
            if (this.f32688c == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f32690e) == 0) {
                sb.append(" templateVersion");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.AbstractC0421e.a
        public x5.F.e.d.AbstractC0421e.a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null parameterKey");
            }
            this.f32687b = str;
            return this;
        }

        @Override // x5.F.e.d.AbstractC0421e.a
        public x5.F.e.d.AbstractC0421e.a c(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null parameterValue");
            }
            this.f32688c = str;
            return this;
        }

        @Override // x5.F.e.d.AbstractC0421e.a
        public x5.F.e.d.AbstractC0421e.a d(x5.F.e.d.AbstractC0421e.b bVar) {
            if (bVar == null) {
                throw new java.lang.NullPointerException("Null rolloutVariant");
            }
            this.f32686a = bVar;
            return this;
        }

        @Override // x5.F.e.d.AbstractC0421e.a
        public x5.F.e.d.AbstractC0421e.a e(long j9) {
            this.f32689d = j9;
            this.f32690e = (byte) (this.f32690e | 1);
            return this;
        }
    }

    @Override // x5.F.e.d.AbstractC0421e
    public java.lang.String b() {
        return this.f32683b;
    }

    @Override // x5.F.e.d.AbstractC0421e
    public java.lang.String c() {
        return this.f32684c;
    }

    @Override // x5.F.e.d.AbstractC0421e
    public x5.F.e.d.AbstractC0421e.b d() {
        return this.f32682a;
    }

    @Override // x5.F.e.d.AbstractC0421e
    public long e() {
        return this.f32685d;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.AbstractC0421e) {
            x5.F.e.d.AbstractC0421e abstractC0421e = (x5.F.e.d.AbstractC0421e) obj;
            if (this.f32682a.equals(abstractC0421e.d()) && this.f32683b.equals(abstractC0421e.b()) && this.f32684c.equals(abstractC0421e.c()) && this.f32685d == abstractC0421e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((this.f32682a.hashCode() ^ 1000003) * 1000003) ^ this.f32683b.hashCode()) * 1000003) ^ this.f32684c.hashCode()) * 1000003;
        long j9 = this.f32685d;
        return hashCode ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public java.lang.String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.f32682a + ", parameterKey=" + this.f32683b + ", parameterValue=" + this.f32684c + ", templateVersion=" + this.f32685d + "}";
    }

    private w(x5.F.e.d.AbstractC0421e.b bVar, java.lang.String str, java.lang.String str2, long j9) {
        this.f32682a = bVar;
        this.f32683b = str;
        this.f32684c = str2;
        this.f32685d = j9;
    }
}
