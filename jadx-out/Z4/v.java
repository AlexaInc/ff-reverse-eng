package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.ConcurrentMap f5993a;

    /* renamed from: b, reason: collision with root package name */
    private Z4.v.c f5994b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Class f5995c;

    /* renamed from: d, reason: collision with root package name */
    private final j5.C2363a f5996d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f5997e;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Class f5998a;

        /* renamed from: b, reason: collision with root package name */
        private java.util.concurrent.ConcurrentMap f5999b;

        /* renamed from: c, reason: collision with root package name */
        private Z4.v.c f6000c;

        /* renamed from: d, reason: collision with root package name */
        private j5.C2363a f6001d;

        private Z4.v.b c(java.lang.Object obj, java.lang.Object obj2, l5.C2899C.c cVar, boolean z9) {
            if (this.f5999b == null) {
                throw new java.lang.IllegalStateException("addPrimitive cannot be called after build");
            }
            if (obj == null && obj2 == null) {
                throw new java.security.GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
            }
            if (cVar.W() != l5.z.ENABLED) {
                throw new java.security.GeneralSecurityException("only ENABLED key is allowed");
            }
            Z4.v.c b9 = Z4.v.b(obj, obj2, cVar, this.f5999b);
            if (!z9) {
                return this;
            }
            if (this.f6000c != null) {
                throw new java.lang.IllegalStateException("you cannot set two primary primitives");
            }
            this.f6000c = b9;
            return this;
        }

        public Z4.v.b a(java.lang.Object obj, java.lang.Object obj2, l5.C2899C.c cVar) {
            return c(obj, obj2, cVar, false);
        }

        public Z4.v.b b(java.lang.Object obj, java.lang.Object obj2, l5.C2899C.c cVar) {
            return c(obj, obj2, cVar, true);
        }

        public Z4.v d() {
            java.util.concurrent.ConcurrentMap concurrentMap = this.f5999b;
            if (concurrentMap == null) {
                throw new java.lang.IllegalStateException("build cannot be called twice");
            }
            Z4.v vVar = new Z4.v(concurrentMap, this.f6000c, this.f6001d, this.f5998a);
            this.f5999b = null;
            return vVar;
        }

        public Z4.v.b e(j5.C2363a c2363a) {
            if (this.f5999b == null) {
                throw new java.lang.IllegalStateException("setAnnotations cannot be called after build");
            }
            this.f6001d = c2363a;
            return this;
        }

        private b(java.lang.Class cls) {
            this.f5999b = new j$.util.concurrent.ConcurrentHashMap();
            this.f5998a = cls;
            this.f6001d = j5.C2363a.f26071b;
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Object f6002a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Object f6003b;

        /* renamed from: c, reason: collision with root package name */
        private final byte[] f6004c;

        /* renamed from: d, reason: collision with root package name */
        private final l5.z f6005d;

        /* renamed from: e, reason: collision with root package name */
        private final l5.EnumC2905I f6006e;

        /* renamed from: f, reason: collision with root package name */
        private final int f6007f;

        /* renamed from: g, reason: collision with root package name */
        private final java.lang.String f6008g;

        /* renamed from: h, reason: collision with root package name */
        private final Z4.g f6009h;

        c(java.lang.Object obj, java.lang.Object obj2, byte[] bArr, l5.z zVar, l5.EnumC2905I enumC2905I, int i9, java.lang.String str, Z4.g gVar) {
            this.f6002a = obj;
            this.f6003b = obj2;
            this.f6004c = java.util.Arrays.copyOf(bArr, bArr.length);
            this.f6005d = zVar;
            this.f6006e = enumC2905I;
            this.f6007f = i9;
            this.f6008g = str;
            this.f6009h = gVar;
        }

        public java.lang.Object a() {
            return this.f6002a;
        }

        public final byte[] b() {
            byte[] bArr = this.f6004c;
            if (bArr == null) {
                return null;
            }
            return java.util.Arrays.copyOf(bArr, bArr.length);
        }

        public Z4.g c() {
            return this.f6009h;
        }

        public int d() {
            return this.f6007f;
        }

        public java.lang.String e() {
            return this.f6008g;
        }

        public l5.EnumC2905I f() {
            return this.f6006e;
        }

        public java.lang.Object g() {
            return this.f6003b;
        }

        public l5.z h() {
            return this.f6005d;
        }
    }

    private static class d implements java.lang.Comparable {

        /* renamed from: a, reason: collision with root package name */
        private final byte[] f6010a;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Z4.v.d dVar) {
            byte[] bArr = this.f6010a;
            int length = bArr.length;
            byte[] bArr2 = dVar.f6010a;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i9 = 0;
            while (true) {
                byte[] bArr3 = this.f6010a;
                if (i9 >= bArr3.length) {
                    return 0;
                }
                byte b9 = bArr3[i9];
                byte b10 = dVar.f6010a[i9];
                if (b9 != b10) {
                    return b9 - b10;
                }
                i9++;
            }
        }

        public boolean equals(java.lang.Object obj) {
            if (obj instanceof Z4.v.d) {
                return java.util.Arrays.equals(this.f6010a, ((Z4.v.d) obj).f6010a);
            }
            return false;
        }

        public int hashCode() {
            return java.util.Arrays.hashCode(this.f6010a);
        }

        public java.lang.String toString() {
            return m5.k.b(this.f6010a);
        }

        private d(byte[] bArr) {
            this.f6010a = java.util.Arrays.copyOf(bArr, bArr.length);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Z4.v.c b(java.lang.Object obj, java.lang.Object obj2, l5.C2899C.c cVar, java.util.concurrent.ConcurrentMap concurrentMap) {
        java.lang.Integer valueOf = java.lang.Integer.valueOf(cVar.U());
        if (cVar.V() == l5.EnumC2905I.RAW) {
            valueOf = null;
        }
        Z4.v.c cVar2 = new Z4.v.c(obj, obj2, Z4.d.a(cVar), cVar.W(), cVar.V(), cVar.U(), cVar.T().U(), com.google.crypto.tink.internal.i.a().d(com.google.crypto.tink.internal.o.b(cVar.T().U(), cVar.T().V(), cVar.T().T(), cVar.V(), valueOf), Z4.f.a()));
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.add(cVar2);
        Z4.v.d dVar = new Z4.v.d(cVar2.b());
        java.util.List list = (java.util.List) concurrentMap.put(dVar, j$.util.DesugarCollections.unmodifiableList(arrayList));
        if (list != null) {
            java.util.ArrayList arrayList2 = new java.util.ArrayList();
            arrayList2.addAll(list);
            arrayList2.add(cVar2);
            concurrentMap.put(dVar, j$.util.DesugarCollections.unmodifiableList(arrayList2));
        }
        return cVar2;
    }

    public static Z4.v.b j(java.lang.Class cls) {
        return new Z4.v.b(cls);
    }

    public java.util.Collection c() {
        return this.f5993a.values();
    }

    public j5.C2363a d() {
        return this.f5996d;
    }

    public Z4.v.c e() {
        return this.f5994b;
    }

    public java.util.List f(byte[] bArr) {
        java.util.List list = (java.util.List) this.f5993a.get(new Z4.v.d(bArr));
        return list != null ? list : java.util.Collections.EMPTY_LIST;
    }

    public java.lang.Class g() {
        return this.f5995c;
    }

    public java.util.List h() {
        return f(Z4.d.f5963a);
    }

    public boolean i() {
        return !this.f5996d.b().isEmpty();
    }

    private v(java.util.concurrent.ConcurrentMap concurrentMap, Z4.v.c cVar, j5.C2363a c2363a, java.lang.Class cls) {
        this.f5993a = concurrentMap;
        this.f5994b = cVar;
        this.f5995c = cls;
        this.f5996d = c2363a;
        this.f5997e = false;
    }
}
