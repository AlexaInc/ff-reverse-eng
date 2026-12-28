package c3;

/* renamed from: c3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C0977a extends c3.f {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Iterable f12354a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f12355b;

    /* renamed from: c3.a$b */
    static final class b extends c3.f.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Iterable f12356a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f12357b;

        b() {
        }

        @Override // c3.f.a
        public c3.f a() {
            java.lang.String str = "";
            if (this.f12356a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new c3.C0977a(this.f12356a, this.f12357b);
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // c3.f.a
        public c3.f.a b(java.lang.Iterable iterable) {
            if (iterable == null) {
                throw new java.lang.NullPointerException("Null events");
            }
            this.f12356a = iterable;
            return this;
        }

        @Override // c3.f.a
        public c3.f.a c(byte[] bArr) {
            this.f12357b = bArr;
            return this;
        }
    }

    @Override // c3.f
    public java.lang.Iterable b() {
        return this.f12354a;
    }

    @Override // c3.f
    public byte[] c() {
        return this.f12355b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c3.f) {
            c3.f fVar = (c3.f) obj;
            if (this.f12354a.equals(fVar.b())) {
                if (java.util.Arrays.equals(this.f12355b, fVar instanceof c3.C0977a ? ((c3.C0977a) fVar).f12355b : fVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f12354a.hashCode() ^ 1000003) * 1000003) ^ java.util.Arrays.hashCode(this.f12355b);
    }

    public java.lang.String toString() {
        return "BackendRequest{events=" + this.f12354a + ", extras=" + java.util.Arrays.toString(this.f12355b) + "}";
    }

    private C0977a(java.lang.Iterable iterable, byte[] bArr) {
        this.f12354a = iterable;
        this.f12355b = bArr;
    }
}
