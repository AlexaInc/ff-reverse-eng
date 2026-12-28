package a5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class t extends a5.AbstractC0761b {

    /* renamed from: a, reason: collision with root package name */
    private final a5.v f6887a;

    /* renamed from: b, reason: collision with root package name */
    private final n5.C3017b f6888b;

    /* renamed from: c, reason: collision with root package name */
    private final n5.C3016a f6889c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f6890d;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private a5.v f6891a;

        /* renamed from: b, reason: collision with root package name */
        private n5.C3017b f6892b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f6893c;

        private n5.C3016a b() {
            if (this.f6891a.c() == a5.v.c.f6901d) {
                return n5.C3016a.a(new byte[0]);
            }
            if (this.f6891a.c() == a5.v.c.f6900c) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 0).putInt(this.f6893c.intValue()).array());
            }
            if (this.f6891a.c() == a5.v.c.f6899b) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 1).putInt(this.f6893c.intValue()).array());
            }
            throw new java.lang.IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.f6891a.c());
        }

        public a5.t a() {
            a5.v vVar = this.f6891a;
            if (vVar == null || this.f6892b == null) {
                throw new java.security.GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (vVar.b() != this.f6892b.b()) {
                throw new java.security.GeneralSecurityException("Key size mismatch");
            }
            if (this.f6891a.d() && this.f6893c == null) {
                throw new java.security.GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f6891a.d() && this.f6893c != null) {
                throw new java.security.GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a5.t(this.f6891a, this.f6892b, b(), this.f6893c);
        }

        public a5.t.b c(java.lang.Integer num) {
            this.f6893c = num;
            return this;
        }

        public a5.t.b d(n5.C3017b c3017b) {
            this.f6892b = c3017b;
            return this;
        }

        public a5.t.b e(a5.v vVar) {
            this.f6891a = vVar;
            return this;
        }

        private b() {
            this.f6891a = null;
            this.f6892b = null;
            this.f6893c = null;
        }
    }

    public static a5.t.b a() {
        return new a5.t.b();
    }

    private t(a5.v vVar, n5.C3017b c3017b, n5.C3016a c3016a, java.lang.Integer num) {
        this.f6887a = vVar;
        this.f6888b = c3017b;
        this.f6889c = c3016a;
        this.f6890d = num;
    }
}
