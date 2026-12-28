package f5;

/* renamed from: f5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C1955a extends com.google.crypto.tink.internal.d {

    /* renamed from: f5.a$a, reason: collision with other inner class name */
    class C0312a extends com.google.crypto.tink.internal.m {
        C0312a(java.lang.Class cls) {
            super(cls);
        }

        @Override // com.google.crypto.tink.internal.m
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Z4.e a(l5.p pVar) {
            return new m5.C2951d(pVar.R().t());
        }
    }

    /* renamed from: f5.a$b */
    class b extends com.google.crypto.tink.internal.d.a {
        b(java.lang.Class cls) {
            super(cls);
        }

        @Override // com.google.crypto.tink.internal.d.a
        public java.util.Map c() {
            java.util.HashMap hashMap = new java.util.HashMap();
            hashMap.put("AES256_SIV", new com.google.crypto.tink.internal.d.a.C0267a((l5.q) l5.q.R().s(64).c(), Z4.l.b.TINK));
            hashMap.put("AES256_SIV_RAW", new com.google.crypto.tink.internal.d.a.C0267a((l5.q) l5.q.R().s(64).c(), Z4.l.b.RAW));
            return j$.util.DesugarCollections.unmodifiableMap(hashMap);
        }

        @Override // com.google.crypto.tink.internal.d.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public l5.p a(l5.q qVar) {
            return (l5.p) l5.p.T().s(com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f(m5.p.c(qVar.Q()))).t(f5.C1955a.this.k()).c();
        }

        @Override // com.google.crypto.tink.internal.d.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public l5.q d(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
            return l5.q.S(abstractC1818h, com.google.crypto.tink.shaded.protobuf.C1826p.b());
        }

        @Override // com.google.crypto.tink.internal.d.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void e(l5.q qVar) {
            if (qVar.Q() == 64) {
                return;
            }
            throw new java.security.InvalidAlgorithmParameterException("invalid key size: " + qVar.Q() + ". Valid keys must have 64 bytes.");
        }
    }

    C1955a() {
        super(l5.p.class, new f5.C1955a.C0312a(Z4.e.class));
    }

    public static void m(boolean z9) {
        Z4.x.l(new f5.C1955a(), z9);
    }

    @Override // com.google.crypto.tink.internal.d
    public java.lang.String d() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // com.google.crypto.tink.internal.d
    public com.google.crypto.tink.internal.d.a f() {
        return new f5.C1955a.b(l5.q.class);
    }

    @Override // com.google.crypto.tink.internal.d
    public l5.y.c g() {
        return l5.y.c.SYMMETRIC;
    }

    public int k() {
        return 0;
    }

    @Override // com.google.crypto.tink.internal.d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public l5.p h(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        return l5.p.U(abstractC1818h, com.google.crypto.tink.shaded.protobuf.C1826p.b());
    }

    @Override // com.google.crypto.tink.internal.d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void j(l5.p pVar) {
        m5.r.c(pVar.S(), k());
        if (pVar.R().size() == 64) {
            return;
        }
        throw new java.security.InvalidKeyException("invalid key size: " + pVar.R().size() + ". Valid keys must have 64 bytes.");
    }
}
