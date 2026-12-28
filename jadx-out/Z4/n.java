package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final l5.C2899C f5983a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f5984b;

    /* renamed from: c, reason: collision with root package name */
    private final j5.C2363a f5985c = j5.C2363a.f26071b;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5986a;

        static {
            int[] iArr = new int[l5.z.values().length];
            f5986a = iArr;
            try {
                iArr[l5.z.ENABLED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f5986a[l5.z.DISABLED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f5986a[l5.z.DESTROYED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final Z4.g f5987a;

        /* renamed from: b, reason: collision with root package name */
        private final Z4.k f5988b;

        /* renamed from: c, reason: collision with root package name */
        private final int f5989c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f5990d;

        /* synthetic */ b(Z4.g gVar, Z4.k kVar, int i9, boolean z9, Z4.n.a aVar) {
            this(gVar, kVar, i9, z9);
        }

        public Z4.g a() {
            return this.f5987a;
        }

        private b(Z4.g gVar, Z4.k kVar, int i9, boolean z9) {
            this.f5987a = gVar;
            this.f5988b = kVar;
            this.f5989c = i9;
            this.f5990d = z9;
        }
    }

    private n(l5.C2899C c2899c, java.util.List list) {
        this.f5983a = c2899c;
        this.f5984b = list;
    }

    private static void a(l5.t tVar) {
        if (tVar == null || tVar.R().size() == 0) {
            throw new java.security.GeneralSecurityException("empty keyset");
        }
    }

    private static void b(l5.C2899C c2899c) {
        if (c2899c == null || c2899c.U() <= 0) {
            throw new java.security.GeneralSecurityException("empty keyset");
        }
    }

    private static l5.C2899C c(l5.t tVar, Z4.a aVar, byte[] bArr) {
        try {
            l5.C2899C Z8 = l5.C2899C.Z(aVar.b(tVar.R().t(), bArr), com.google.crypto.tink.shaded.protobuf.C1826p.b());
            b(Z8);
            return Z8;
        } catch (com.google.crypto.tink.shaded.protobuf.A unused) {
            throw new java.security.GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    private static l5.t d(l5.C2899C c2899c, Z4.a aVar, byte[] bArr) {
        byte[] a9 = aVar.a(c2899c.toByteArray(), bArr);
        try {
            if (l5.C2899C.Z(aVar.b(a9, bArr), com.google.crypto.tink.shaded.protobuf.C1826p.b()).equals(c2899c)) {
                return (l5.t) l5.t.S().s(com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f(a9)).t(Z4.z.b(c2899c)).c();
            }
            throw new java.security.GeneralSecurityException("cannot encrypt keyset");
        } catch (com.google.crypto.tink.shaded.protobuf.A unused) {
            throw new java.security.GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    static final Z4.n e(l5.C2899C c2899c) {
        b(c2899c);
        return new Z4.n(c2899c, f(c2899c));
    }

    private static java.util.List f(l5.C2899C c2899c) {
        java.util.ArrayList arrayList = new java.util.ArrayList(c2899c.U());
        for (l5.C2899C.c cVar : c2899c.V()) {
            int U8 = cVar.U();
            try {
                arrayList.add(new Z4.n.b(com.google.crypto.tink.internal.i.a().d(q(cVar), Z4.f.a()), m(cVar.W()), U8, U8 == c2899c.W(), null));
            } catch (java.security.GeneralSecurityException unused) {
                arrayList.add(null);
            }
        }
        return j$.util.DesugarCollections.unmodifiableList(arrayList);
    }

    private java.lang.Object g(Z4.g gVar, java.lang.Class cls) {
        try {
            return Z4.x.c(gVar, cls);
        } catch (java.security.GeneralSecurityException unused) {
            return null;
        }
    }

    private static java.lang.Object j(l5.C2899C.c cVar, java.lang.Class cls) {
        try {
            return Z4.x.g(cVar.T(), cls);
        } catch (java.security.GeneralSecurityException e9) {
            if (e9.getMessage().contains("No key manager found for key type ") || e9.getMessage().contains(" not supported by key manager of type ")) {
                return null;
            }
            throw e9;
        }
    }

    private java.lang.Object l(java.lang.Class cls, java.lang.Class cls2) {
        Z4.z.d(this.f5983a);
        Z4.v.b j9 = Z4.v.j(cls2);
        j9.e(this.f5985c);
        for (int i9 = 0; i9 < p(); i9++) {
            l5.C2899C.c T8 = this.f5983a.T(i9);
            if (T8.W().equals(l5.z.ENABLED)) {
                java.lang.Object j10 = j(T8, cls2);
                java.lang.Object g9 = this.f5984b.get(i9) != null ? g(((Z4.n.b) this.f5984b.get(i9)).a(), cls2) : null;
                if (T8.U() == this.f5983a.W()) {
                    j9.b(g9, j10, T8);
                } else {
                    j9.a(g9, j10, T8);
                }
            }
        }
        return Z4.x.o(j9.d(), cls);
    }

    private static Z4.k m(l5.z zVar) {
        int i9 = Z4.n.a.f5986a[zVar.ordinal()];
        if (i9 == 1) {
            return Z4.k.f5971b;
        }
        if (i9 == 2) {
            return Z4.k.f5972c;
        }
        if (i9 == 3) {
            return Z4.k.f5973d;
        }
        throw new java.security.GeneralSecurityException("Unknown key status");
    }

    public static final Z4.n n(Z4.p pVar, Z4.a aVar) {
        return o(pVar, aVar, new byte[0]);
    }

    public static final Z4.n o(Z4.p pVar, Z4.a aVar, byte[] bArr) {
        l5.t a9 = pVar.a();
        a(a9);
        return e(c(a9, aVar, bArr));
    }

    private static com.google.crypto.tink.internal.o q(l5.C2899C.c cVar) {
        try {
            return com.google.crypto.tink.internal.o.b(cVar.T().U(), cVar.T().V(), cVar.T().T(), cVar.V(), cVar.V() == l5.EnumC2905I.RAW ? null : java.lang.Integer.valueOf(cVar.U()));
        } catch (java.security.GeneralSecurityException e9) {
            throw new com.google.crypto.tink.internal.s("Creating a protokey serialization failed", e9);
        }
    }

    l5.C2899C h() {
        return this.f5983a;
    }

    public l5.C2900D i() {
        return Z4.z.b(this.f5983a);
    }

    public java.lang.Object k(java.lang.Class cls) {
        java.lang.Class d9 = Z4.x.d(cls);
        if (d9 != null) {
            return l(cls, d9);
        }
        throw new java.security.GeneralSecurityException("No wrapper found for " + cls.getName());
    }

    public int p() {
        return this.f5983a.U();
    }

    public void r(Z4.q qVar, Z4.a aVar) {
        s(qVar, aVar, new byte[0]);
    }

    public void s(Z4.q qVar, Z4.a aVar, byte[] bArr) {
        qVar.a(d(this.f5983a, aVar, bArr));
    }

    public java.lang.String toString() {
        return i().toString();
    }
}
