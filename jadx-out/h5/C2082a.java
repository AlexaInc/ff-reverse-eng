package h5;

/* renamed from: h5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2082a extends h5.p {

    /* renamed from: a, reason: collision with root package name */
    private final h5.d f24491a;

    /* renamed from: b, reason: collision with root package name */
    private final n5.C3017b f24492b;

    /* renamed from: c, reason: collision with root package name */
    private final n5.C3016a f24493c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f24494d;

    /* renamed from: h5.a$b */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private h5.d f24495a;

        /* renamed from: b, reason: collision with root package name */
        private n5.C3017b f24496b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f24497c;

        private n5.C3016a b() {
            if (this.f24495a.e() == h5.d.c.f24509e) {
                return n5.C3016a.a(new byte[0]);
            }
            if (this.f24495a.e() == h5.d.c.f24508d || this.f24495a.e() == h5.d.c.f24507c) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 0).putInt(this.f24497c.intValue()).array());
            }
            if (this.f24495a.e() == h5.d.c.f24506b) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 1).putInt(this.f24497c.intValue()).array());
            }
            throw new java.lang.IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.f24495a.e());
        }

        public h5.C2082a a() {
            h5.d dVar = this.f24495a;
            if (dVar == null || this.f24496b == null) {
                throw new java.security.GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (dVar.c() != this.f24496b.b()) {
                throw new java.security.GeneralSecurityException("Key size mismatch");
            }
            if (this.f24495a.f() && this.f24497c == null) {
                throw new java.security.GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f24495a.f() && this.f24497c != null) {
                throw new java.security.GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new h5.C2082a(this.f24495a, this.f24496b, b(), this.f24497c);
        }

        public h5.C2082a.b c(n5.C3017b c3017b) {
            this.f24496b = c3017b;
            return this;
        }

        public h5.C2082a.b d(java.lang.Integer num) {
            this.f24497c = num;
            return this;
        }

        public h5.C2082a.b e(h5.d dVar) {
            this.f24495a = dVar;
            return this;
        }

        private b() {
            this.f24495a = null;
            this.f24496b = null;
            this.f24497c = null;
        }
    }

    public static h5.C2082a.b c() {
        return new h5.C2082a.b();
    }

    @Override // h5.p
    public n5.C3016a a() {
        return this.f24493c;
    }

    @Override // h5.p
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public h5.d b() {
        return this.f24491a;
    }

    private C2082a(h5.d dVar, n5.C3017b c3017b, n5.C3016a c3016a, java.lang.Integer num) {
        this.f24491a = dVar;
        this.f24492b = c3017b;
        this.f24493c = c3016a;
        this.f24494d = num;
    }
}
