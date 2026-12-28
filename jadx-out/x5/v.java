package x5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class v extends x5.F.e.d.AbstractC0420d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32680a;

    static final class b extends x5.F.e.d.AbstractC0420d.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32681a;

        b() {
        }

        @Override // x5.F.e.d.AbstractC0420d.a
        public x5.F.e.d.AbstractC0420d a() {
            java.lang.String str = this.f32681a;
            if (str != null) {
                return new x5.v(str);
            }
            throw new java.lang.IllegalStateException("Missing required properties: content");
        }

        @Override // x5.F.e.d.AbstractC0420d.a
        public x5.F.e.d.AbstractC0420d.a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null content");
            }
            this.f32681a = str;
            return this;
        }
    }

    @Override // x5.F.e.d.AbstractC0420d
    public java.lang.String b() {
        return this.f32680a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.e.d.AbstractC0420d) {
            return this.f32680a.equals(((x5.F.e.d.AbstractC0420d) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f32680a.hashCode() ^ 1000003;
    }

    public java.lang.String toString() {
        return "Log{content=" + this.f32680a + "}";
    }

    private v(java.lang.String str) {
        this.f32680a = str;
    }
}
