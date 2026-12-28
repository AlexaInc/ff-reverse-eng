package x5;

/* renamed from: x5.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3454d extends x5.F.a.AbstractC0405a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32501a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32502b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f32503c;

    /* renamed from: x5.d$b */
    static final class b extends x5.F.a.AbstractC0405a.AbstractC0406a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32504a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32505b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f32506c;

        b() {
        }

        @Override // x5.F.a.AbstractC0405a.AbstractC0406a
        public x5.F.a.AbstractC0405a a() {
            java.lang.String str;
            java.lang.String str2;
            java.lang.String str3 = this.f32504a;
            if (str3 != null && (str = this.f32505b) != null && (str2 = this.f32506c) != null) {
                return new x5.C3454d(str3, str, str2);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32504a == null) {
                sb.append(" arch");
            }
            if (this.f32505b == null) {
                sb.append(" libraryName");
            }
            if (this.f32506c == null) {
                sb.append(" buildId");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.a.AbstractC0405a.AbstractC0406a
        public x5.F.a.AbstractC0405a.AbstractC0406a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null arch");
            }
            this.f32504a = str;
            return this;
        }

        @Override // x5.F.a.AbstractC0405a.AbstractC0406a
        public x5.F.a.AbstractC0405a.AbstractC0406a c(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null buildId");
            }
            this.f32506c = str;
            return this;
        }

        @Override // x5.F.a.AbstractC0405a.AbstractC0406a
        public x5.F.a.AbstractC0405a.AbstractC0406a d(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null libraryName");
            }
            this.f32505b = str;
            return this;
        }
    }

    @Override // x5.F.a.AbstractC0405a
    public java.lang.String b() {
        return this.f32501a;
    }

    @Override // x5.F.a.AbstractC0405a
    public java.lang.String c() {
        return this.f32503c;
    }

    @Override // x5.F.a.AbstractC0405a
    public java.lang.String d() {
        return this.f32502b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.a.AbstractC0405a) {
            x5.F.a.AbstractC0405a abstractC0405a = (x5.F.a.AbstractC0405a) obj;
            if (this.f32501a.equals(abstractC0405a.b()) && this.f32502b.equals(abstractC0405a.d()) && this.f32503c.equals(abstractC0405a.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f32501a.hashCode() ^ 1000003) * 1000003) ^ this.f32502b.hashCode()) * 1000003) ^ this.f32503c.hashCode();
    }

    public java.lang.String toString() {
        return "BuildIdMappingForArch{arch=" + this.f32501a + ", libraryName=" + this.f32502b + ", buildId=" + this.f32503c + "}";
    }

    private C3454d(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this.f32501a = str;
        this.f32502b = str2;
        this.f32503c = str3;
    }
}
