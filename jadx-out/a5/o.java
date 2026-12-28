package a5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class o extends a5.AbstractC0761b {

    /* renamed from: a, reason: collision with root package name */
    private final a5.q f6861a;

    /* renamed from: b, reason: collision with root package name */
    private final n5.C3017b f6862b;

    /* renamed from: c, reason: collision with root package name */
    private final n5.C3016a f6863c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f6864d;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private a5.q f6865a;

        /* renamed from: b, reason: collision with root package name */
        private n5.C3017b f6866b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f6867c;

        private n5.C3016a b() {
            if (this.f6865a.e() == a5.q.c.f6879d) {
                return n5.C3016a.a(new byte[0]);
            }
            if (this.f6865a.e() == a5.q.c.f6878c) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 0).putInt(this.f6867c.intValue()).array());
            }
            if (this.f6865a.e() == a5.q.c.f6877b) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 1).putInt(this.f6867c.intValue()).array());
            }
            throw new java.lang.IllegalStateException("Unknown AesGcmParameters.Variant: " + this.f6865a.e());
        }

        public a5.o a() {
            a5.q qVar = this.f6865a;
            if (qVar == null || this.f6866b == null) {
                throw new java.security.GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (qVar.c() != this.f6866b.b()) {
                throw new java.security.GeneralSecurityException("Key size mismatch");
            }
            if (this.f6865a.f() && this.f6867c == null) {
                throw new java.security.GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f6865a.f() && this.f6867c != null) {
                throw new java.security.GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a5.o(this.f6865a, this.f6866b, b(), this.f6867c);
        }

        public a5.o.b c(java.lang.Integer num) {
            this.f6867c = num;
            return this;
        }

        public a5.o.b d(n5.C3017b c3017b) {
            this.f6866b = c3017b;
            return this;
        }

        public a5.o.b e(a5.q qVar) {
            this.f6865a = qVar;
            return this;
        }

        private b() {
            this.f6865a = null;
            this.f6866b = null;
            this.f6867c = null;
        }
    }

    public static a5.o.b a() {
        return new a5.o.b();
    }

    private o(a5.q qVar, n5.C3017b c3017b, n5.C3016a c3016a, java.lang.Integer num) {
        this.f6861a = qVar;
        this.f6862b = c3017b;
        this.f6863c = c3016a;
        this.f6864d = num;
    }
}
