package h5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class d extends h5.q {

    /* renamed from: a, reason: collision with root package name */
    private final int f24500a;

    /* renamed from: b, reason: collision with root package name */
    private final int f24501b;

    /* renamed from: c, reason: collision with root package name */
    private final h5.d.c f24502c;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Integer f24503a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Integer f24504b;

        /* renamed from: c, reason: collision with root package name */
        private h5.d.c f24505c;

        public h5.d a() {
            java.lang.Integer num = this.f24503a;
            if (num == null) {
                throw new java.security.GeneralSecurityException("key size not set");
            }
            if (this.f24504b == null) {
                throw new java.security.GeneralSecurityException("tag size not set");
            }
            if (this.f24505c != null) {
                return new h5.d(num.intValue(), this.f24504b.intValue(), this.f24505c);
            }
            throw new java.security.GeneralSecurityException("variant not set");
        }

        public h5.d.b b(int i9) {
            if (i9 != 16 && i9 != 32) {
                throw new java.security.InvalidAlgorithmParameterException(java.lang.String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", java.lang.Integer.valueOf(i9 * 8)));
            }
            this.f24503a = java.lang.Integer.valueOf(i9);
            return this;
        }

        public h5.d.b c(int i9) {
            if (i9 >= 10 && 16 >= i9) {
                this.f24504b = java.lang.Integer.valueOf(i9);
                return this;
            }
            throw new java.security.GeneralSecurityException("Invalid tag size for AesCmacParameters: " + i9);
        }

        public h5.d.b d(h5.d.c cVar) {
            this.f24505c = cVar;
            return this;
        }

        private b() {
            this.f24503a = null;
            this.f24504b = null;
            this.f24505c = h5.d.c.f24509e;
        }
    }

    public static final class c {

        /* renamed from: b, reason: collision with root package name */
        public static final h5.d.c f24506b = new h5.d.c("TINK");

        /* renamed from: c, reason: collision with root package name */
        public static final h5.d.c f24507c = new h5.d.c("CRUNCHY");

        /* renamed from: d, reason: collision with root package name */
        public static final h5.d.c f24508d = new h5.d.c("LEGACY");

        /* renamed from: e, reason: collision with root package name */
        public static final h5.d.c f24509e = new h5.d.c("NO_PREFIX");

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f24510a;

        private c(java.lang.String str) {
            this.f24510a = str;
        }

        public java.lang.String toString() {
            return this.f24510a;
        }
    }

    public static h5.d.b a() {
        return new h5.d.b();
    }

    public int b() {
        return this.f24501b;
    }

    public int c() {
        return this.f24500a;
    }

    public int d() {
        int b9;
        h5.d.c cVar = this.f24502c;
        if (cVar == h5.d.c.f24509e) {
            return b();
        }
        if (cVar == h5.d.c.f24506b) {
            b9 = b();
        } else if (cVar == h5.d.c.f24507c) {
            b9 = b();
        } else {
            if (cVar != h5.d.c.f24508d) {
                throw new java.lang.IllegalStateException("Unknown variant");
            }
            b9 = b();
        }
        return b9 + 5;
    }

    public h5.d.c e() {
        return this.f24502c;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof h5.d)) {
            return false;
        }
        h5.d dVar = (h5.d) obj;
        return dVar.c() == c() && dVar.d() == d() && dVar.e() == e();
    }

    public boolean f() {
        return this.f24502c != h5.d.c.f24509e;
    }

    public int hashCode() {
        return j$.util.Objects.hash(java.lang.Integer.valueOf(this.f24500a), java.lang.Integer.valueOf(this.f24501b), this.f24502c);
    }

    public java.lang.String toString() {
        return "AES-CMAC Parameters (variant: " + this.f24502c + ", " + this.f24501b + "-byte tags, and " + this.f24500a + "-byte key)";
    }

    private d(int i9, int i10, h5.d.c cVar) {
        this.f24500a = i9;
        this.f24501b = i10;
        this.f24502c = cVar;
    }
}
