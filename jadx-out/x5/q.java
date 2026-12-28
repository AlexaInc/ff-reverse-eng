package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class q extends x5.F.e.d.a.b.AbstractC0413d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32633a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32634b;

    /* renamed from: c, reason: collision with root package name */
    private final long f32635c;

    static final class b extends x5.F.e.d.a.b.AbstractC0413d.AbstractC0414a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32636a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32637b;

        /* renamed from: c, reason: collision with root package name */
        private long f32638c;

        /* renamed from: d, reason: collision with root package name */
        private byte f32639d;

        b() {
        }

        @Override // x5.F.e.d.a.b.AbstractC0413d.AbstractC0414a
        public x5.F.e.d.a.b.AbstractC0413d a() {
            java.lang.String str;
            java.lang.String str2;
            if (this.f32639d == 1 && (str = this.f32636a) != null && (str2 = this.f32637b) != null) {
                return new x5.q(str, str2, this.f32638c);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32636a == null) {
                sb.append(" name");
            }
            if (this.f32637b == null) {
                sb.append(" code");
            }
            if ((1 & this.f32639d) == 0) {
                sb.append(" address");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.e.d.a.b.AbstractC0413d.AbstractC0414a
        public x5.F.e.d.a.b.AbstractC0413d.AbstractC0414a b(long j9) {
            this.f32638c = j9;
            this.f32639d = (byte) (this.f32639d | 1);
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0413d.AbstractC0414a
        public x5.F.e.d.a.b.AbstractC0413d.AbstractC0414a c(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null code");
            }
            this.f32637b = str;
            return this;
        }

        @Override // x5.F.e.d.a.b.AbstractC0413d.AbstractC0414a
        public x5.F.e.d.a.b.AbstractC0413d.AbstractC0414a d(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null name");
            }
            this.f32636a = str;
            return this;
        }
    }

    @Override // x5.F.e.d.a.b.AbstractC0413d
    public long b() {
        return this.f32635c;
    }

    @Override // x5.F.e.d.a.b.AbstractC0413d
    public java.lang.String c() {
        return this.f32634b;
    }

    @Override // x5.F.e.d.a.b.AbstractC0413d
    public java.lang.String d() {
        return this.f32633a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.a.b.AbstractC0413d) {
            x5.F.e.d.a.b.AbstractC0413d abstractC0413d = (x5.F.e.d.a.b.AbstractC0413d) obj;
            if (this.f32633a.equals(abstractC0413d.d()) && this.f32634b.equals(abstractC0413d.c()) && this.f32635c == abstractC0413d.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.f32633a.hashCode() ^ 1000003) * 1000003) ^ this.f32634b.hashCode()) * 1000003;
        long j9 = this.f32635c;
        return hashCode ^ ((int) (j9 ^ (j9 >>> 32)));
    }

    public java.lang.String toString() {
        return "Signal{name=" + this.f32633a + ", code=" + this.f32634b + ", address=" + this.f32635c + "}";
    }

    private q(java.lang.String str, java.lang.String str2, long j9) {
        this.f32633a = str;
        this.f32634b = str2;
        this.f32635c = j9;
    }
}
