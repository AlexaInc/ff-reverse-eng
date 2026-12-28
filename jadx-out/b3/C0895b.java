package b3;

/* renamed from: b3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C0895b extends b3.i {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f11956a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Integer f11957b;

    /* renamed from: c, reason: collision with root package name */
    private final b3.h f11958c;

    /* renamed from: d, reason: collision with root package name */
    private final long f11959d;

    /* renamed from: e, reason: collision with root package name */
    private final long f11960e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.Map f11961f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.Integer f11962g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f11963h;

    /* renamed from: i, reason: collision with root package name */
    private final byte[] f11964i;

    /* renamed from: j, reason: collision with root package name */
    private final byte[] f11965j;

    /* renamed from: b3.b$b, reason: collision with other inner class name */
    static final class C0210b extends b3.i.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f11966a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Integer f11967b;

        /* renamed from: c, reason: collision with root package name */
        private b3.h f11968c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.Long f11969d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.Long f11970e;

        /* renamed from: f, reason: collision with root package name */
        private java.util.Map f11971f;

        /* renamed from: g, reason: collision with root package name */
        private java.lang.Integer f11972g;

        /* renamed from: h, reason: collision with root package name */
        private java.lang.String f11973h;

        /* renamed from: i, reason: collision with root package name */
        private byte[] f11974i;

        /* renamed from: j, reason: collision with root package name */
        private byte[] f11975j;

        C0210b() {
        }

        @Override // b3.i.a
        public b3.i d() {
            java.lang.String str = "";
            if (this.f11966a == null) {
                str = " transportName";
            }
            if (this.f11968c == null) {
                str = str + " encodedPayload";
            }
            if (this.f11969d == null) {
                str = str + " eventMillis";
            }
            if (this.f11970e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f11971f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new b3.C0895b(this.f11966a, this.f11967b, this.f11968c, this.f11969d.longValue(), this.f11970e.longValue(), this.f11971f, this.f11972g, this.f11973h, this.f11974i, this.f11975j);
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // b3.i.a
        protected java.util.Map e() {
            java.util.Map map = this.f11971f;
            if (map != null) {
                return map;
            }
            throw new java.lang.IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // b3.i.a
        protected b3.i.a f(java.util.Map map) {
            if (map == null) {
                throw new java.lang.NullPointerException("Null autoMetadata");
            }
            this.f11971f = map;
            return this;
        }

        @Override // b3.i.a
        public b3.i.a g(java.lang.Integer num) {
            this.f11967b = num;
            return this;
        }

        @Override // b3.i.a
        public b3.i.a h(b3.h hVar) {
            if (hVar == null) {
                throw new java.lang.NullPointerException("Null encodedPayload");
            }
            this.f11968c = hVar;
            return this;
        }

        @Override // b3.i.a
        public b3.i.a i(long j9) {
            this.f11969d = java.lang.Long.valueOf(j9);
            return this;
        }

        @Override // b3.i.a
        public b3.i.a j(byte[] bArr) {
            this.f11974i = bArr;
            return this;
        }

        @Override // b3.i.a
        public b3.i.a k(byte[] bArr) {
            this.f11975j = bArr;
            return this;
        }

        @Override // b3.i.a
        public b3.i.a l(java.lang.Integer num) {
            this.f11972g = num;
            return this;
        }

        @Override // b3.i.a
        public b3.i.a m(java.lang.String str) {
            this.f11973h = str;
            return this;
        }

        @Override // b3.i.a
        public b3.i.a n(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null transportName");
            }
            this.f11966a = str;
            return this;
        }

        @Override // b3.i.a
        public b3.i.a o(long j9) {
            this.f11970e = java.lang.Long.valueOf(j9);
            return this;
        }
    }

    @Override // b3.i
    protected java.util.Map c() {
        return this.f11961f;
    }

    @Override // b3.i
    public java.lang.Integer d() {
        return this.f11957b;
    }

    @Override // b3.i
    public b3.h e() {
        return this.f11958c;
    }

    public boolean equals(java.lang.Object obj) {
        java.lang.Integer num;
        java.lang.Integer num2;
        java.lang.String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b3.i) {
            b3.i iVar = (b3.i) obj;
            if (this.f11956a.equals(iVar.n()) && ((num = this.f11957b) != null ? num.equals(iVar.d()) : iVar.d() == null) && this.f11958c.equals(iVar.e()) && this.f11959d == iVar.f() && this.f11960e == iVar.o() && this.f11961f.equals(iVar.c()) && ((num2 = this.f11962g) != null ? num2.equals(iVar.l()) : iVar.l() == null) && ((str = this.f11963h) != null ? str.equals(iVar.m()) : iVar.m() == null)) {
                boolean z9 = iVar instanceof b3.C0895b;
                if (java.util.Arrays.equals(this.f11964i, z9 ? ((b3.C0895b) iVar).f11964i : iVar.g())) {
                    if (java.util.Arrays.equals(this.f11965j, z9 ? ((b3.C0895b) iVar).f11965j : iVar.h())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // b3.i
    public long f() {
        return this.f11959d;
    }

    @Override // b3.i
    public byte[] g() {
        return this.f11964i;
    }

    @Override // b3.i
    public byte[] h() {
        return this.f11965j;
    }

    public int hashCode() {
        int hashCode = (this.f11956a.hashCode() ^ 1000003) * 1000003;
        java.lang.Integer num = this.f11957b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f11958c.hashCode()) * 1000003;
        long j9 = this.f11959d;
        int i9 = (hashCode2 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f11960e;
        int hashCode3 = (((i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f11961f.hashCode()) * 1000003;
        java.lang.Integer num2 = this.f11962g;
        int hashCode4 = (hashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        java.lang.String str = this.f11963h;
        return ((((hashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ java.util.Arrays.hashCode(this.f11964i)) * 1000003) ^ java.util.Arrays.hashCode(this.f11965j);
    }

    @Override // b3.i
    public java.lang.Integer l() {
        return this.f11962g;
    }

    @Override // b3.i
    public java.lang.String m() {
        return this.f11963h;
    }

    @Override // b3.i
    public java.lang.String n() {
        return this.f11956a;
    }

    @Override // b3.i
    public long o() {
        return this.f11960e;
    }

    public java.lang.String toString() {
        return "EventInternal{transportName=" + this.f11956a + ", code=" + this.f11957b + ", encodedPayload=" + this.f11958c + ", eventMillis=" + this.f11959d + ", uptimeMillis=" + this.f11960e + ", autoMetadata=" + this.f11961f + ", productId=" + this.f11962g + ", pseudonymousId=" + this.f11963h + ", experimentIdsClear=" + java.util.Arrays.toString(this.f11964i) + ", experimentIdsEncrypted=" + java.util.Arrays.toString(this.f11965j) + "}";
    }

    private C0895b(java.lang.String str, java.lang.Integer num, b3.h hVar, long j9, long j10, java.util.Map map, java.lang.Integer num2, java.lang.String str2, byte[] bArr, byte[] bArr2) {
        this.f11956a = str;
        this.f11957b = num;
        this.f11958c = hVar;
        this.f11959d = j9;
        this.f11960e = j10;
        this.f11961f = map;
        this.f11962g = num2;
        this.f11963h = str2;
        this.f11964i = bArr;
        this.f11965j = bArr2;
    }
}
