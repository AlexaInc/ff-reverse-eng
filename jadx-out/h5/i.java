package h5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i extends h5.p {

    /* renamed from: a, reason: collision with root package name */
    private final h5.l f24519a;

    /* renamed from: b, reason: collision with root package name */
    private final n5.C3017b f24520b;

    /* renamed from: c, reason: collision with root package name */
    private final n5.C3016a f24521c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Integer f24522d;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private h5.l f24523a;

        /* renamed from: b, reason: collision with root package name */
        private n5.C3017b f24524b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f24525c;

        private n5.C3016a b() {
            if (this.f24523a.f() == h5.l.d.f24546e) {
                return n5.C3016a.a(new byte[0]);
            }
            if (this.f24523a.f() == h5.l.d.f24545d || this.f24523a.f() == h5.l.d.f24544c) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 0).putInt(this.f24525c.intValue()).array());
            }
            if (this.f24523a.f() == h5.l.d.f24543b) {
                return n5.C3016a.a(java.nio.ByteBuffer.allocate(5).put((byte) 1).putInt(this.f24525c.intValue()).array());
            }
            throw new java.lang.IllegalStateException("Unknown HmacParameters.Variant: " + this.f24523a.f());
        }

        public h5.i a() {
            h5.l lVar = this.f24523a;
            if (lVar == null || this.f24524b == null) {
                throw new java.security.GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (lVar.d() != this.f24524b.b()) {
                throw new java.security.GeneralSecurityException("Key size mismatch");
            }
            if (this.f24523a.g() && this.f24525c == null) {
                throw new java.security.GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f24523a.g() && this.f24525c != null) {
                throw new java.security.GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new h5.i(this.f24523a, this.f24524b, b(), this.f24525c);
        }

        public h5.i.b c(java.lang.Integer num) {
            this.f24525c = num;
            return this;
        }

        public h5.i.b d(n5.C3017b c3017b) {
            this.f24524b = c3017b;
            return this;
        }

        public h5.i.b e(h5.l lVar) {
            this.f24523a = lVar;
            return this;
        }

        private b() {
            this.f24523a = null;
            this.f24524b = null;
            this.f24525c = null;
        }
    }

    public static h5.i.b c() {
        return new h5.i.b();
    }

    @Override // h5.p
    public n5.C3016a a() {
        return this.f24521c;
    }

    @Override // h5.p
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public h5.l b() {
        return this.f24519a;
    }

    private i(h5.l lVar, n5.C3017b c3017b, n5.C3016a c3016a, java.lang.Integer num) {
        this.f24519a = lVar;
        this.f24520b = c3017b;
        this.f24521c = c3016a;
        this.f24522d = num;
    }
}
