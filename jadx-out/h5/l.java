package h5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class l extends h5.q {

    /* renamed from: a, reason: collision with root package name */
    private final int f24529a;

    /* renamed from: b, reason: collision with root package name */
    private final int f24530b;

    /* renamed from: c, reason: collision with root package name */
    private final h5.l.d f24531c;

    /* renamed from: d, reason: collision with root package name */
    private final h5.l.c f24532d;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Integer f24533a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Integer f24534b;

        /* renamed from: c, reason: collision with root package name */
        private h5.l.c f24535c;

        /* renamed from: d, reason: collision with root package name */
        private h5.l.d f24536d;

        private static void f(int i9, h5.l.c cVar) {
            if (i9 < 10) {
                throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid tag size in bytes %d; must be at least 10 bytes", java.lang.Integer.valueOf(i9)));
            }
            if (cVar == h5.l.c.f24537b) {
                if (i9 > 20) {
                    throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", java.lang.Integer.valueOf(i9)));
                }
                return;
            }
            if (cVar == h5.l.c.f24538c) {
                if (i9 > 28) {
                    throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", java.lang.Integer.valueOf(i9)));
                }
                return;
            }
            if (cVar == h5.l.c.f24539d) {
                if (i9 > 32) {
                    throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", java.lang.Integer.valueOf(i9)));
                }
            } else if (cVar == h5.l.c.f24540e) {
                if (i9 > 48) {
                    throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", java.lang.Integer.valueOf(i9)));
                }
            } else {
                if (cVar != h5.l.c.f24541f) {
                    throw new java.security.GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (i9 > 64) {
                    throw new java.security.GeneralSecurityException(java.lang.String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", java.lang.Integer.valueOf(i9)));
                }
            }
        }

        public h5.l a() {
            java.lang.Integer num = this.f24533a;
            if (num == null) {
                throw new java.security.GeneralSecurityException("key size is not set");
            }
            if (this.f24534b == null) {
                throw new java.security.GeneralSecurityException("tag size is not set");
            }
            if (this.f24535c == null) {
                throw new java.security.GeneralSecurityException("hash type is not set");
            }
            if (this.f24536d == null) {
                throw new java.security.GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new java.security.InvalidAlgorithmParameterException(java.lang.String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f24533a));
            }
            f(this.f24534b.intValue(), this.f24535c);
            return new h5.l(this.f24533a.intValue(), this.f24534b.intValue(), this.f24536d, this.f24535c);
        }

        public h5.l.b b(h5.l.c cVar) {
            this.f24535c = cVar;
            return this;
        }

        public h5.l.b c(int i9) {
            this.f24533a = java.lang.Integer.valueOf(i9);
            return this;
        }

        public h5.l.b d(int i9) {
            this.f24534b = java.lang.Integer.valueOf(i9);
            return this;
        }

        public h5.l.b e(h5.l.d dVar) {
            this.f24536d = dVar;
            return this;
        }

        private b() {
            this.f24533a = null;
            this.f24534b = null;
            this.f24535c = null;
            this.f24536d = h5.l.d.f24546e;
        }
    }

    public static final class c {

        /* renamed from: b, reason: collision with root package name */
        public static final h5.l.c f24537b = new h5.l.c("SHA1");

        /* renamed from: c, reason: collision with root package name */
        public static final h5.l.c f24538c = new h5.l.c("SHA224");

        /* renamed from: d, reason: collision with root package name */
        public static final h5.l.c f24539d = new h5.l.c("SHA256");

        /* renamed from: e, reason: collision with root package name */
        public static final h5.l.c f24540e = new h5.l.c("SHA384");

        /* renamed from: f, reason: collision with root package name */
        public static final h5.l.c f24541f = new h5.l.c("SHA512");

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f24542a;

        private c(java.lang.String str) {
            this.f24542a = str;
        }

        public java.lang.String toString() {
            return this.f24542a;
        }
    }

    public static final class d {

        /* renamed from: b, reason: collision with root package name */
        public static final h5.l.d f24543b = new h5.l.d("TINK");

        /* renamed from: c, reason: collision with root package name */
        public static final h5.l.d f24544c = new h5.l.d("CRUNCHY");

        /* renamed from: d, reason: collision with root package name */
        public static final h5.l.d f24545d = new h5.l.d("LEGACY");

        /* renamed from: e, reason: collision with root package name */
        public static final h5.l.d f24546e = new h5.l.d("NO_PREFIX");

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f24547a;

        private d(java.lang.String str) {
            this.f24547a = str;
        }

        public java.lang.String toString() {
            return this.f24547a;
        }
    }

    public static h5.l.b a() {
        return new h5.l.b();
    }

    public int b() {
        return this.f24530b;
    }

    public h5.l.c c() {
        return this.f24532d;
    }

    public int d() {
        return this.f24529a;
    }

    public int e() {
        int b9;
        h5.l.d dVar = this.f24531c;
        if (dVar == h5.l.d.f24546e) {
            return b();
        }
        if (dVar == h5.l.d.f24543b) {
            b9 = b();
        } else if (dVar == h5.l.d.f24544c) {
            b9 = b();
        } else {
            if (dVar != h5.l.d.f24545d) {
                throw new java.lang.IllegalStateException("Unknown variant");
            }
            b9 = b();
        }
        return b9 + 5;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof h5.l)) {
            return false;
        }
        h5.l lVar = (h5.l) obj;
        return lVar.d() == d() && lVar.e() == e() && lVar.f() == f() && lVar.c() == c();
    }

    public h5.l.d f() {
        return this.f24531c;
    }

    public boolean g() {
        return this.f24531c != h5.l.d.f24546e;
    }

    public int hashCode() {
        return j$.util.Objects.hash(java.lang.Integer.valueOf(this.f24529a), java.lang.Integer.valueOf(this.f24530b), this.f24531c, this.f24532d);
    }

    public java.lang.String toString() {
        return "HMAC Parameters (variant: " + this.f24531c + ", hashType: " + this.f24532d + ", " + this.f24530b + "-byte tags, and " + this.f24529a + "-byte key)";
    }

    private l(int i9, int i10, h5.l.d dVar, h5.l.c cVar) {
        this.f24529a = i9;
        this.f24530b = i10;
        this.f24531c = dVar;
        this.f24532d = cVar;
    }
}
