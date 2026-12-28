package j5;

/* renamed from: j5.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2365c {

    /* renamed from: a, reason: collision with root package name */
    private final j5.C2363a f26074a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f26075b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Integer f26076c;

    /* renamed from: j5.c$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.util.ArrayList f26077a = new java.util.ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private j5.C2363a f26078b = j5.C2363a.f26071b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Integer f26079c = null;

        private boolean c(int i9) {
            java.util.ArrayList arrayList = this.f26077a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                java.lang.Object obj = arrayList.get(i10);
                i10++;
                if (((j5.C2365c.C0337c) obj).a() == i9) {
                    return true;
                }
            }
            return false;
        }

        public j5.C2365c.b a(Z4.k kVar, int i9, java.lang.String str, java.lang.String str2) {
            java.util.ArrayList arrayList = this.f26077a;
            if (arrayList == null) {
                throw new java.lang.IllegalStateException("addEntry cannot be called after build()");
            }
            arrayList.add(new j5.C2365c.C0337c(kVar, i9, str, str2));
            return this;
        }

        public j5.C2365c b() {
            if (this.f26077a == null) {
                throw new java.lang.IllegalStateException("cannot call build() twice");
            }
            java.lang.Integer num = this.f26079c;
            if (num != null && !c(num.intValue())) {
                throw new java.security.GeneralSecurityException("primary key ID is not present in entries");
            }
            j5.C2365c c2365c = new j5.C2365c(this.f26078b, j$.util.DesugarCollections.unmodifiableList(this.f26077a), this.f26079c);
            this.f26077a = null;
            return c2365c;
        }

        public j5.C2365c.b d(j5.C2363a c2363a) {
            if (this.f26077a == null) {
                throw new java.lang.IllegalStateException("setAnnotations cannot be called after build()");
            }
            this.f26078b = c2363a;
            return this;
        }

        public j5.C2365c.b e(int i9) {
            if (this.f26077a == null) {
                throw new java.lang.IllegalStateException("setPrimaryKeyId cannot be called after build()");
            }
            this.f26079c = java.lang.Integer.valueOf(i9);
            return this;
        }
    }

    /* renamed from: j5.c$c, reason: collision with other inner class name */
    public static final class C0337c {

        /* renamed from: a, reason: collision with root package name */
        private final Z4.k f26080a;

        /* renamed from: b, reason: collision with root package name */
        private final int f26081b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f26082c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f26083d;

        public int a() {
            return this.f26081b;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof j5.C2365c.C0337c)) {
                return false;
            }
            j5.C2365c.C0337c c0337c = (j5.C2365c.C0337c) obj;
            return this.f26080a == c0337c.f26080a && this.f26081b == c0337c.f26081b && this.f26082c.equals(c0337c.f26082c) && this.f26083d.equals(c0337c.f26083d);
        }

        public int hashCode() {
            return j$.util.Objects.hash(this.f26080a, java.lang.Integer.valueOf(this.f26081b), this.f26082c, this.f26083d);
        }

        public java.lang.String toString() {
            return java.lang.String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.f26080a, java.lang.Integer.valueOf(this.f26081b), this.f26082c, this.f26083d);
        }

        private C0337c(Z4.k kVar, int i9, java.lang.String str, java.lang.String str2) {
            this.f26080a = kVar;
            this.f26081b = i9;
            this.f26082c = str;
            this.f26083d = str2;
        }
    }

    public static j5.C2365c.b a() {
        return new j5.C2365c.b();
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof j5.C2365c)) {
            return false;
        }
        j5.C2365c c2365c = (j5.C2365c) obj;
        return this.f26074a.equals(c2365c.f26074a) && this.f26075b.equals(c2365c.f26075b) && j$.util.Objects.equals(this.f26076c, c2365c.f26076c);
    }

    public int hashCode() {
        return j$.util.Objects.hash(this.f26074a, this.f26075b);
    }

    public java.lang.String toString() {
        return java.lang.String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f26074a, this.f26075b, this.f26076c);
    }

    private C2365c(j5.C2363a c2363a, java.util.List list, java.lang.Integer num) {
        this.f26074a = c2363a;
        this.f26075b = list;
        this.f26076c = num;
    }
}
