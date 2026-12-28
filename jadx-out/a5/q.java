package a5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class q extends a5.AbstractC0762c {

    /* renamed from: a, reason: collision with root package name */
    private final int f6869a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6870b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6871c;

    /* renamed from: d, reason: collision with root package name */
    private final a5.q.c f6872d;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Integer f6873a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Integer f6874b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f6875c;

        /* renamed from: d, reason: collision with root package name */
        private a5.q.c f6876d;

        public a5.q a() {
            java.lang.Integer num = this.f6873a;
            if (num == null) {
                throw new java.security.GeneralSecurityException("Key size is not set");
            }
            if (this.f6876d == null) {
                throw new java.security.GeneralSecurityException("Variant is not set");
            }
            if (this.f6874b == null) {
                throw new java.security.GeneralSecurityException("IV size is not set");
            }
            if (this.f6875c != null) {
                return new a5.q(num.intValue(), this.f6874b.intValue(), this.f6875c.intValue(), this.f6876d);
            }
            throw new java.security.GeneralSecurityException("Tag size is not set");
        }

        public a5.q.b b(int i9) {
            if (i9 <= 0) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid IV size in bytes %d; IV size must be positive", java.lang.Integer.valueOf(i9)));
            }
            this.f6874b = java.lang.Integer.valueOf(i9);
            return this;
        }

        public a5.q.b c(int i9) {
            if (i9 != 16 && i9 != 24 && i9 != 32) {
                throw new java.security.InvalidAlgorithmParameterException(java.lang.String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", java.lang.Integer.valueOf(i9)));
            }
            this.f6873a = java.lang.Integer.valueOf(i9);
            return this;
        }

        public a5.q.b d(int i9) {
            if (i9 != 12 && i9 != 13 && i9 != 14 && i9 != 15 && i9 != 16) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid tag size in bytes %d; value must be one of the following: 12, 13, 14, 15 or 16 bytes", java.lang.Integer.valueOf(i9)));
            }
            this.f6875c = java.lang.Integer.valueOf(i9);
            return this;
        }

        public a5.q.b e(a5.q.c cVar) {
            this.f6876d = cVar;
            return this;
        }

        private b() {
            this.f6873a = null;
            this.f6874b = null;
            this.f6875c = null;
            this.f6876d = a5.q.c.f6879d;
        }
    }

    public static final class c {

        /* renamed from: b, reason: collision with root package name */
        public static final a5.q.c f6877b = new a5.q.c("TINK");

        /* renamed from: c, reason: collision with root package name */
        public static final a5.q.c f6878c = new a5.q.c("CRUNCHY");

        /* renamed from: d, reason: collision with root package name */
        public static final a5.q.c f6879d = new a5.q.c("NO_PREFIX");

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f6880a;

        private c(java.lang.String str) {
            this.f6880a = str;
        }

        public java.lang.String toString() {
            return this.f6880a;
        }
    }

    public static a5.q.b a() {
        return new a5.q.b();
    }

    public int b() {
        return this.f6870b;
    }

    public int c() {
        return this.f6869a;
    }

    public int d() {
        return this.f6871c;
    }

    public a5.q.c e() {
        return this.f6872d;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof a5.q)) {
            return false;
        }
        a5.q qVar = (a5.q) obj;
        return qVar.c() == c() && qVar.b() == b() && qVar.d() == d() && qVar.e() == e();
    }

    public boolean f() {
        return this.f6872d != a5.q.c.f6879d;
    }

    public int hashCode() {
        return j$.util.Objects.hash(java.lang.Integer.valueOf(this.f6869a), java.lang.Integer.valueOf(this.f6870b), java.lang.Integer.valueOf(this.f6871c), this.f6872d);
    }

    public java.lang.String toString() {
        return "AesGcm Parameters (variant: " + this.f6872d + ", " + this.f6870b + "-byte IV, " + this.f6871c + "-byte tag, and " + this.f6869a + "-byte key)";
    }

    private q(int i9, int i10, int i11, a5.q.c cVar) {
        this.f6869a = i9;
        this.f6870b = i10;
        this.f6871c = i11;
        this.f6872d = cVar;
    }
}
