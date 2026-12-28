package O5;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class b extends O5.f {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f3036a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3037b;

    /* renamed from: c, reason: collision with root package name */
    private final O5.f.b f3038c;

    /* renamed from: O5.b$b, reason: collision with other inner class name */
    static final class C0055b extends O5.f.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f3039a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Long f3040b;

        /* renamed from: c, reason: collision with root package name */
        private O5.f.b f3041c;

        C0055b() {
        }

        @Override // O5.f.a
        public O5.f a() {
            java.lang.String str = "";
            if (this.f3040b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new O5.b(this.f3039a, this.f3040b.longValue(), this.f3041c);
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // O5.f.a
        public O5.f.a b(O5.f.b bVar) {
            this.f3041c = bVar;
            return this;
        }

        @Override // O5.f.a
        public O5.f.a c(java.lang.String str) {
            this.f3039a = str;
            return this;
        }

        @Override // O5.f.a
        public O5.f.a d(long j9) {
            this.f3040b = java.lang.Long.valueOf(j9);
            return this;
        }
    }

    @Override // O5.f
    public O5.f.b b() {
        return this.f3038c;
    }

    @Override // O5.f
    public java.lang.String c() {
        return this.f3036a;
    }

    @Override // O5.f
    public long d() {
        return this.f3037b;
    }

    public boolean equals(java.lang.Object obj) {
        O5.f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof O5.f) {
            O5.f fVar = (O5.f) obj;
            java.lang.String str = this.f3036a;
            if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
                if (this.f3037b == fVar.d() && ((bVar = this.f3038c) != null ? bVar.equals(fVar.b()) : fVar.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        java.lang.String str = this.f3036a;
        int hashCode = str == null ? 0 : str.hashCode();
        long j9 = this.f3037b;
        int i9 = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        O5.f.b bVar = this.f3038c;
        return i9 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "TokenResult{token=" + this.f3036a + ", tokenExpirationTimestamp=" + this.f3037b + ", responseCode=" + this.f3038c + "}";
    }

    private b(java.lang.String str, long j9, O5.f.b bVar) {
        this.f3036a = str;
        this.f3037b = j9;
        this.f3038c = bVar;
    }
}
