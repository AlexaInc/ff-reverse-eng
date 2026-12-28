package a5;

/* renamed from: a5.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0755A extends a5.AbstractC0762c {

    /* renamed from: a, reason: collision with root package name */
    private final a5.C0755A.a f6785a;

    /* renamed from: a5.A$a */
    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        public static final a5.C0755A.a f6786b = new a5.C0755A.a("TINK");

        /* renamed from: c, reason: collision with root package name */
        public static final a5.C0755A.a f6787c = new a5.C0755A.a("CRUNCHY");

        /* renamed from: d, reason: collision with root package name */
        public static final a5.C0755A.a f6788d = new a5.C0755A.a("NO_PREFIX");

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f6789a;

        private a(java.lang.String str) {
            this.f6789a = str;
        }

        public java.lang.String toString() {
            return this.f6789a;
        }
    }

    private C0755A(a5.C0755A.a aVar) {
        this.f6785a = aVar;
    }

    public static a5.C0755A a(a5.C0755A.a aVar) {
        return new a5.C0755A(aVar);
    }

    public a5.C0755A.a b() {
        return this.f6785a;
    }

    public boolean equals(java.lang.Object obj) {
        return (obj instanceof a5.C0755A) && ((a5.C0755A) obj).b() == b();
    }

    public int hashCode() {
        return j$.util.Objects.hashCode(this.f6785a);
    }

    public java.lang.String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.f6785a + ")";
    }
}
