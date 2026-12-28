package a5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class v extends a5.AbstractC0762c {

    /* renamed from: a, reason: collision with root package name */
    private final int f6895a;

    /* renamed from: b, reason: collision with root package name */
    private final a5.v.c f6896b;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Integer f6897a;

        /* renamed from: b, reason: collision with root package name */
        private a5.v.c f6898b;

        public a5.v a() {
            java.lang.Integer num = this.f6897a;
            if (num == null) {
                throw new java.security.GeneralSecurityException("Key size is not set");
            }
            if (this.f6898b != null) {
                return new a5.v(num.intValue(), this.f6898b);
            }
            throw new java.security.GeneralSecurityException("Variant is not set");
        }

        public a5.v.b b(int i9) {
            if (i9 != 16 && i9 != 32) {
                throw new java.security.InvalidAlgorithmParameterException(java.lang.String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", java.lang.Integer.valueOf(i9)));
            }
            this.f6897a = java.lang.Integer.valueOf(i9);
            return this;
        }

        public a5.v.b c(a5.v.c cVar) {
            this.f6898b = cVar;
            return this;
        }

        private b() {
            this.f6897a = null;
            this.f6898b = a5.v.c.f6901d;
        }
    }

    public static final class c {

        /* renamed from: b, reason: collision with root package name */
        public static final a5.v.c f6899b = new a5.v.c("TINK");

        /* renamed from: c, reason: collision with root package name */
        public static final a5.v.c f6900c = new a5.v.c("CRUNCHY");

        /* renamed from: d, reason: collision with root package name */
        public static final a5.v.c f6901d = new a5.v.c("NO_PREFIX");

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f6902a;

        private c(java.lang.String str) {
            this.f6902a = str;
        }

        public java.lang.String toString() {
            return this.f6902a;
        }
    }

    public static a5.v.b a() {
        return new a5.v.b();
    }

    public int b() {
        return this.f6895a;
    }

    public a5.v.c c() {
        return this.f6896b;
    }

    public boolean d() {
        return this.f6896b != a5.v.c.f6901d;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof a5.v)) {
            return false;
        }
        a5.v vVar = (a5.v) obj;
        return vVar.b() == b() && vVar.c() == c();
    }

    public int hashCode() {
        return j$.util.Objects.hash(java.lang.Integer.valueOf(this.f6895a), this.f6896b);
    }

    public java.lang.String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f6896b + ", " + this.f6895a + "-byte key)";
    }

    private v(int i9, a5.v.c cVar) {
        this.f6895a = i9;
        this.f6896b = cVar;
    }
}
