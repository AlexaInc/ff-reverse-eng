package x5;

/* renamed from: x5.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C3457g extends x5.F.d.b {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f32515a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f32516b;

    /* renamed from: x5.g$b */
    static final class b extends x5.F.d.b.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f32517a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f32518b;

        b() {
        }

        @Override // x5.F.d.b.a
        public x5.F.d.b a() {
            byte[] bArr;
            java.lang.String str = this.f32517a;
            if (str != null && (bArr = this.f32518b) != null) {
                return new x5.C3457g(str, bArr);
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            if (this.f32517a == null) {
                sb.append(" filename");
            }
            if (this.f32518b == null) {
                sb.append(" contents");
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + ((java.lang.Object) sb));
        }

        @Override // x5.F.d.b.a
        public x5.F.d.b.a b(byte[] bArr) {
            if (bArr == null) {
                throw new java.lang.NullPointerException("Null contents");
            }
            this.f32518b = bArr;
            return this;
        }

        @Override // x5.F.d.b.a
        public x5.F.d.b.a c(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null filename");
            }
            this.f32517a = str;
            return this;
        }
    }

    @Override // x5.F.d.b
    public byte[] b() {
        return this.f32516b;
    }

    @Override // x5.F.d.b
    public java.lang.String c() {
        return this.f32515a;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof x5.F.d.b) {
            x5.F.d.b bVar = (x5.F.d.b) obj;
            if (this.f32515a.equals(bVar.c())) {
                if (java.util.Arrays.equals(this.f32516b, bVar instanceof x5.C3457g ? ((x5.C3457g) bVar).f32516b : bVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f32515a.hashCode() ^ 1000003) * 1000003) ^ java.util.Arrays.hashCode(this.f32516b);
    }

    public java.lang.String toString() {
        return "File{filename=" + this.f32515a + ", contents=" + java.util.Arrays.toString(this.f32516b) + "}";
    }

    private C3457g(java.lang.String str, byte[] bArr) {
        this.f32515a = str;
        this.f32516b = bArr;
    }
}
