package b3;

/* renamed from: b3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C0897d extends b3.p {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f11986a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f11987b;

    /* renamed from: c, reason: collision with root package name */
    private final Z2.f f11988c;

    /* renamed from: b3.d$b */
    static final class b extends b3.p.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f11989a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f11990b;

        /* renamed from: c, reason: collision with root package name */
        private Z2.f f11991c;

        b() {
        }

        @Override // b3.p.a
        public b3.p a() {
            java.lang.String str = "";
            if (this.f11989a == null) {
                str = " backendName";
            }
            if (this.f11991c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new b3.C0897d(this.f11989a, this.f11990b, this.f11991c);
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // b3.p.a
        public b3.p.a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null backendName");
            }
            this.f11989a = str;
            return this;
        }

        @Override // b3.p.a
        public b3.p.a c(byte[] bArr) {
            this.f11990b = bArr;
            return this;
        }

        @Override // b3.p.a
        public b3.p.a d(Z2.f fVar) {
            if (fVar == null) {
                throw new java.lang.NullPointerException("Null priority");
            }
            this.f11991c = fVar;
            return this;
        }
    }

    @Override // b3.p
    public java.lang.String b() {
        return this.f11986a;
    }

    @Override // b3.p
    public byte[] c() {
        return this.f11987b;
    }

    @Override // b3.p
    public Z2.f d() {
        return this.f11988c;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b3.p) {
            b3.p pVar = (b3.p) obj;
            if (this.f11986a.equals(pVar.b())) {
                if (java.util.Arrays.equals(this.f11987b, pVar instanceof b3.C0897d ? ((b3.C0897d) pVar).f11987b : pVar.c()) && this.f11988c.equals(pVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f11986a.hashCode() ^ 1000003) * 1000003) ^ java.util.Arrays.hashCode(this.f11987b)) * 1000003) ^ this.f11988c.hashCode();
    }

    private C0897d(java.lang.String str, byte[] bArr, Z2.f fVar) {
        this.f11986a = str;
        this.f11987b = bArr;
        this.f11988c = fVar;
    }
}
