package com.google.firebase.installations;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class a extends com.google.firebase.installations.g {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22228a;

    /* renamed from: b, reason: collision with root package name */
    private final long f22229b;

    /* renamed from: c, reason: collision with root package name */
    private final long f22230c;

    static final class b extends com.google.firebase.installations.g.a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f22231a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.Long f22232b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Long f22233c;

        b() {
        }

        @Override // com.google.firebase.installations.g.a
        public com.google.firebase.installations.g a() {
            java.lang.String str = "";
            if (this.f22231a == null) {
                str = " token";
            }
            if (this.f22232b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f22233c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new com.google.firebase.installations.a(this.f22231a, this.f22232b.longValue(), this.f22233c.longValue());
            }
            throw new java.lang.IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.g.a
        public com.google.firebase.installations.g.a b(java.lang.String str) {
            if (str == null) {
                throw new java.lang.NullPointerException("Null token");
            }
            this.f22231a = str;
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public com.google.firebase.installations.g.a c(long j9) {
            this.f22233c = java.lang.Long.valueOf(j9);
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public com.google.firebase.installations.g.a d(long j9) {
            this.f22232b = java.lang.Long.valueOf(j9);
            return this;
        }
    }

    @Override // com.google.firebase.installations.g
    public java.lang.String b() {
        return this.f22228a;
    }

    @Override // com.google.firebase.installations.g
    public long c() {
        return this.f22230c;
    }

    @Override // com.google.firebase.installations.g
    public long d() {
        return this.f22229b;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.firebase.installations.g) {
            com.google.firebase.installations.g gVar = (com.google.firebase.installations.g) obj;
            if (this.f22228a.equals(gVar.b()) && this.f22229b == gVar.d() && this.f22230c == gVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f22228a.hashCode() ^ 1000003) * 1000003;
        long j9 = this.f22229b;
        long j10 = this.f22230c;
        return ((hashCode ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public java.lang.String toString() {
        return "InstallationTokenResult{token=" + this.f22228a + ", tokenExpirationTimestamp=" + this.f22229b + ", tokenCreationTimestamp=" + this.f22230c + "}";
    }

    private a(java.lang.String str, long j9, long j10) {
        this.f22228a = str;
        this.f22229b = j9;
        this.f22230c = j10;
    }
}
