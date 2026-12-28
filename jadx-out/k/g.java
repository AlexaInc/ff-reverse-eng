package k;

/* loaded from: /home/user/ff_apk/classes.dex */
final class g extends k.c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f26140a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f26141b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f26142c;

    static final class b extends k.c.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f26143a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f26144b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Boolean f26145c;

        b() {
        }

        @Override // k.c.a
        k.c a() {
            java.lang.String str = "";
            if (this.f26143a == null) {
                str = " id";
            }
            if (this.f26144b == null) {
                str = str + " providerPackageName";
            }
            if (this.f26145c == null) {
                str = str + " limitAdTrackingEnabled";
            }
            if (str.isEmpty()) {
                return new k.g(this.f26143a, this.f26144b, this.f26145c.booleanValue());
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // k.c.a
        k.c.a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null id");
            }
            this.f26143a = str;
            return this;
        }

        @Override // k.c.a
        k.c.a c(boolean z9) {
            this.f26145c = java.lang.Boolean.valueOf(z9);
            return this;
        }

        @Override // k.c.a
        k.c.a d(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null providerPackageName");
            }
            this.f26144b = str;
            return this;
        }
    }

    @Override // k.c
    public java.lang.String b() {
        return this.f26140a;
    }

    @Override // k.c
    public java.lang.String c() {
        return this.f26141b;
    }

    @Override // k.c
    public boolean d() {
        return this.f26142c;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k.c) {
            k.c cVar = (k.c) obj;
            if (this.f26140a.equals(cVar.b()) && this.f26141b.equals(cVar.c()) && this.f26142c == cVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f26140a.hashCode() ^ 1000003) * 1000003) ^ this.f26141b.hashCode()) * 1000003) ^ (this.f26142c ? 1231 : 1237);
    }

    public java.lang.String toString() {
        return "AdvertisingIdInfo{id=" + this.f26140a + ", providerPackageName=" + this.f26141b + ", limitAdTrackingEnabled=" + this.f26142c + "}";
    }

    private g(java.lang.String str, java.lang.String str2, boolean z9) {
        this.f26140a = str;
        this.f26141b = str2;
        this.f26142c = z9;
    }
}
