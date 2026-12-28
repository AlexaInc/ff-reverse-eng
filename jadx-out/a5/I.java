package a5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class I extends a5.AbstractC0762c {

    /* renamed from: a, reason: collision with root package name */
    private final a5.I.a f6806a;

    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        public static final a5.I.a f6807b = new a5.I.a("TINK");

        /* renamed from: c, reason: collision with root package name */
        public static final a5.I.a f6808c = new a5.I.a("CRUNCHY");

        /* renamed from: d, reason: collision with root package name */
        public static final a5.I.a f6809d = new a5.I.a("NO_PREFIX");

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f6810a;

        private a(java.lang.String str) {
            this.f6810a = str;
        }

        public java.lang.String toString() {
            return this.f6810a;
        }
    }

    private I(a5.I.a aVar) {
        this.f6806a = aVar;
    }

    public static a5.I a(a5.I.a aVar) {
        return new a5.I(aVar);
    }

    public a5.I.a b() {
        return this.f6806a;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof a5.I) && ((a5.I) obj).b() == b();
    }

    public int hashCode() {
        return j$.util.Objects.hashCode(this.f6806a);
    }

    public java.lang.String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.f6806a + ")";
    }
}
