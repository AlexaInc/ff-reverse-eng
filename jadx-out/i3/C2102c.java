package i3;

/* renamed from: i3.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2102c extends i3.f.b {

    /* renamed from: a, reason: collision with root package name */
    private final long f24824a;

    /* renamed from: b, reason: collision with root package name */
    private final long f24825b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Set f24826c;

    /* renamed from: i3.c$b */
    static final class b extends i3.f.b.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Long f24827a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Long f24828b;

        /* renamed from: c, reason: collision with root package name */
        private java.util.Set f24829c;

        b() {
        }

        @Override // i3.f.b.a
        public i3.f.b a() {
            java.lang.String str = "";
            if (this.f24827a == null) {
                str = " delta";
            }
            if (this.f24828b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f24829c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new i3.C2102c(this.f24827a.longValue(), this.f24828b.longValue(), this.f24829c);
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // i3.f.b.a
        public i3.f.b.a b(long j9) {
            this.f24827a = java.lang.Long.valueOf(j9);
            return this;
        }

        @Override // i3.f.b.a
        public i3.f.b.a c(java.util.Set set) {
            if (set == null) {
                throw new java.lang.NullPointerException("Null flags");
            }
            this.f24829c = set;
            return this;
        }

        @Override // i3.f.b.a
        public i3.f.b.a d(long j9) {
            this.f24828b = java.lang.Long.valueOf(j9);
            return this;
        }
    }

    @Override // i3.f.b
    long b() {
        return this.f24824a;
    }

    @Override // i3.f.b
    java.util.Set c() {
        return this.f24826c;
    }

    @Override // i3.f.b
    long d() {
        return this.f24825b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i3.f.b) {
            i3.f.b bVar = (i3.f.b) obj;
            if (this.f24824a == bVar.b() && this.f24825b == bVar.d() && this.f24826c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j9 = this.f24824a;
        int i9 = (((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003;
        long j10 = this.f24825b;
        return this.f24826c.hashCode() ^ ((i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003);
    }

    public java.lang.String toString() {
        return "ConfigValue{delta=" + this.f24824a + ", maxAllowedDelay=" + this.f24825b + ", flags=" + this.f24826c + "}";
    }

    private C2102c(long j9, long j10, java.util.Set set) {
        this.f24824a = j9;
        this.f24825b = j10;
        this.f24826c = set;
    }
}
