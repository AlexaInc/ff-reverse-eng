package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class h extends a3.r {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Integer f6676a;

    static final class b extends a3.r.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Integer f6677a;

        b() {
        }

        @Override // a3.r.a
        public a3.r a() {
            return new a3.h(this.f6677a);
        }

        @Override // a3.r.a
        public a3.r.a b(java.lang.Integer num) {
            this.f6677a = num;
            return this;
        }
    }

    @Override // a3.r
    public java.lang.Integer b() {
        return this.f6676a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a3.r)) {
            return false;
        }
        java.lang.Integer num = this.f6676a;
        java.lang.Integer b9 = ((a3.r) obj).b();
        return num == null ? b9 == null : num.equals(b9);
    }

    public int hashCode() {
        java.lang.Integer num = this.f6676a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public java.lang.String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f6676a + "}";
    }

    private h(java.lang.Integer num) {
        this.f6676a = num;
    }
}
