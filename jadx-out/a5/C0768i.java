package a5;

/* renamed from: a5.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0768i extends a5.AbstractC0762c {

    /* renamed from: a, reason: collision with root package name */
    private final int f6843a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6844b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6845c;

    /* renamed from: d, reason: collision with root package name */
    private final a5.C0768i.c f6846d;

    /* renamed from: a5.i$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Integer f6847a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Integer f6848b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f6849c;

        /* renamed from: d, reason: collision with root package name */
        private a5.C0768i.c f6850d;

        public a5.C0768i a() {
            java.lang.Integer num = this.f6847a;
            if (num == null) {
                throw new java.security.GeneralSecurityException("Key size is not set");
            }
            if (this.f6848b == null) {
                throw new java.security.GeneralSecurityException("IV size is not set");
            }
            if (this.f6850d == null) {
                throw new java.security.GeneralSecurityException("Variant is not set");
            }
            if (this.f6849c != null) {
                return new a5.C0768i(num.intValue(), this.f6848b.intValue(), this.f6849c.intValue(), this.f6850d);
            }
            throw new java.security.GeneralSecurityException("Tag size is not set");
        }

        public a5.C0768i.b b(int i9) {
            if (i9 != 12 && i9 != 16) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", java.lang.Integer.valueOf(i9)));
            }
            this.f6848b = java.lang.Integer.valueOf(i9);
            return this;
        }

        public a5.C0768i.b c(int i9) {
            if (i9 != 16 && i9 != 24 && i9 != 32) {
                throw new java.security.InvalidAlgorithmParameterException(java.lang.String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", java.lang.Integer.valueOf(i9)));
            }
            this.f6847a = java.lang.Integer.valueOf(i9);
            return this;
        }

        public a5.C0768i.b d(int i9) {
            if (i9 < 0 || i9 > 16) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", java.lang.Integer.valueOf(i9)));
            }
            this.f6849c = java.lang.Integer.valueOf(i9);
            return this;
        }

        public a5.C0768i.b e(a5.C0768i.c cVar) {
            this.f6850d = cVar;
            return this;
        }

        private b() {
            this.f6847a = null;
            this.f6848b = null;
            this.f6849c = null;
            this.f6850d = a5.C0768i.c.f6853d;
        }
    }

    /* renamed from: a5.i$c */
    public static final class c {

        /* renamed from: b, reason: collision with root package name */
        public static final a5.C0768i.c f6851b = new a5.C0768i.c("TINK");

        /* renamed from: c, reason: collision with root package name */
        public static final a5.C0768i.c f6852c = new a5.C0768i.c("CRUNCHY");

        /* renamed from: d, reason: collision with root package name */
        public static final a5.C0768i.c f6853d = new a5.C0768i.c("NO_PREFIX");

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f6854a;

        private c(java.lang.String str) {
            this.f6854a = str;
        }

        public java.lang.String toString() {
            return this.f6854a;
        }
    }

    public static a5.C0768i.b a() {
        return new a5.C0768i.b();
    }

    public int b() {
        return this.f6844b;
    }

    public int c() {
        return this.f6843a;
    }

    public int d() {
        return this.f6845c;
    }

    public a5.C0768i.c e() {
        return this.f6846d;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof a5.C0768i)) {
            return false;
        }
        a5.C0768i c0768i = (a5.C0768i) obj;
        return c0768i.c() == c() && c0768i.b() == b() && c0768i.d() == d() && c0768i.e() == e();
    }

    public boolean f() {
        return this.f6846d != a5.C0768i.c.f6853d;
    }

    public int hashCode() {
        return j$.util.Objects.hash(java.lang.Integer.valueOf(this.f6843a), java.lang.Integer.valueOf(this.f6844b), java.lang.Integer.valueOf(this.f6845c), this.f6846d);
    }

    public java.lang.String toString() {
        return "AesEax Parameters (variant: " + this.f6846d + ", " + this.f6844b + "-byte IV, " + this.f6845c + "-byte tag, and " + this.f6843a + "-byte key)";
    }

    private C0768i(int i9, int i10, int i11, a5.C0768i.c cVar) {
        this.f6843a = i9;
        this.f6844b = i10;
        this.f6845c = i11;
        this.f6846d = cVar;
    }
}
