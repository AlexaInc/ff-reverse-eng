package j3;

/* renamed from: j3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2305a extends j3.AbstractC2309e {

    /* renamed from: b, reason: collision with root package name */
    private final long f25969b;

    /* renamed from: c, reason: collision with root package name */
    private final int f25970c;

    /* renamed from: d, reason: collision with root package name */
    private final int f25971d;

    /* renamed from: e, reason: collision with root package name */
    private final long f25972e;

    /* renamed from: f, reason: collision with root package name */
    private final int f25973f;

    /* renamed from: j3.a$b */
    static final class b extends j3.AbstractC2309e.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Long f25974a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Integer f25975b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f25976c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.Long f25977d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.Integer f25978e;

        b() {
        }

        @Override // j3.AbstractC2309e.a
        j3.AbstractC2309e a() {
            java.lang.String str = "";
            if (this.f25974a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f25975b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f25976c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f25977d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f25978e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new j3.C2305a(this.f25974a.longValue(), this.f25975b.intValue(), this.f25976c.intValue(), this.f25977d.longValue(), this.f25978e.intValue());
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // j3.AbstractC2309e.a
        j3.AbstractC2309e.a b(int i9) {
            this.f25976c = java.lang.Integer.valueOf(i9);
            return this;
        }

        @Override // j3.AbstractC2309e.a
        j3.AbstractC2309e.a c(long j9) {
            this.f25977d = java.lang.Long.valueOf(j9);
            return this;
        }

        @Override // j3.AbstractC2309e.a
        j3.AbstractC2309e.a d(int i9) {
            this.f25975b = java.lang.Integer.valueOf(i9);
            return this;
        }

        @Override // j3.AbstractC2309e.a
        j3.AbstractC2309e.a e(int i9) {
            this.f25978e = java.lang.Integer.valueOf(i9);
            return this;
        }

        @Override // j3.AbstractC2309e.a
        j3.AbstractC2309e.a f(long j9) {
            this.f25974a = java.lang.Long.valueOf(j9);
            return this;
        }
    }

    @Override // j3.AbstractC2309e
    int b() {
        return this.f25971d;
    }

    @Override // j3.AbstractC2309e
    long c() {
        return this.f25972e;
    }

    @Override // j3.AbstractC2309e
    int d() {
        return this.f25970c;
    }

    @Override // j3.AbstractC2309e
    int e() {
        return this.f25973f;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j3.AbstractC2309e) {
            j3.AbstractC2309e abstractC2309e = (j3.AbstractC2309e) obj;
            if (this.f25969b == abstractC2309e.f() && this.f25970c == abstractC2309e.d() && this.f25971d == abstractC2309e.b() && this.f25972e == abstractC2309e.c() && this.f25973f == abstractC2309e.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // j3.AbstractC2309e
    long f() {
        return this.f25969b;
    }

    public int hashCode() {
        long j9 = this.f25969b;
        int i9 = (((((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ this.f25970c) * 1000003) ^ this.f25971d) * 1000003;
        long j10 = this.f25972e;
        return this.f25973f ^ ((i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public java.lang.String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f25969b + ", loadBatchSize=" + this.f25970c + ", criticalSectionEnterTimeoutMs=" + this.f25971d + ", eventCleanUpAge=" + this.f25972e + ", maxBlobByteSizePerRow=" + this.f25973f + "}";
    }

    private C2305a(long j9, int i9, int i10, long j10, int i11) {
        this.f25969b = j9;
        this.f25970c = i9;
        this.f25971d = i10;
        this.f25972e = j10;
        this.f25973f = i11;
    }
}
