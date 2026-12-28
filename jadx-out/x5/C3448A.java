package x5;

/* renamed from: x5.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3448A extends x5.F.e.f {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32286a;

    /* renamed from: x5.A$b */
    static final class b extends x5.F.e.f.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32287a;

        b() {
        }

        @Override // x5.F.e.f.a
        public x5.F.e.f a() {
            java.lang.String str = this.f32287a;
            if (str != null) {
                return new x5.C3448A(str);
            }
            throw new java.lang.IllegalStateException("Missing required properties: identifier");
        }

        @Override // x5.F.e.f.a
        public x5.F.e.f.a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null identifier");
            }
            this.f32287a = str;
            return this;
        }
    }

    @Override // x5.F.e.f
    public java.lang.String b() {
        return this.f32286a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.f) {
            return this.f32286a.equals(((x5.F.e.f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f32286a.hashCode() ^ 1000003;
    }

    public java.lang.String toString() {
        return "User{identifier=" + this.f32286a + "}";
    }

    private C3448A(java.lang.String str) {
        this.f32286a = str;
    }
}
