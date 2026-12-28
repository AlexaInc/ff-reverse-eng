package x5;

/* renamed from: x5.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3455e extends x5.F.c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32507a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f32508b;

    /* renamed from: x5.e$b */
    static final class b extends x5.F.c.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32509a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f32510b;

        b() {
        }

        @Override // x5.F.c.a
        public x5.F.c a() {
            java.lang.String str;
            java.lang.String str2 = this.f32509a;
            if (str2 != null && (str = this.f32510b) != null) {
                return new x5.C3455e(str2, str);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32509a == null) {
                sb.append(" key");
            }
            if (this.f32510b == null) {
                sb.append(" value");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.c.a
        public x5.F.c.a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null key");
            }
            this.f32509a = str;
            return this;
        }

        @Override // x5.F.c.a
        public x5.F.c.a c(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null value");
            }
            this.f32510b = str;
            return this;
        }
    }

    @Override // x5.F.c
    public java.lang.String b() {
        return this.f32507a;
    }

    @Override // x5.F.c
    public java.lang.String c() {
        return this.f32508b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.c) {
            x5.F.c cVar = (x5.F.c) obj;
            if (this.f32507a.equals(cVar.b()) && this.f32508b.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f32507a.hashCode() ^ 1000003) * 1000003) ^ this.f32508b.hashCode();
    }

    public java.lang.String toString() {
        return "CustomAttribute{key=" + this.f32507a + ", value=" + this.f32508b + "}";
    }

    private C3455e(java.lang.String str, java.lang.String str2) {
        this.f32507a = str;
        this.f32508b = str2;
    }
}
