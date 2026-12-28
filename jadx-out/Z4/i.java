package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
class i implements Z4.h {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.internal.d f5965a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f5966b;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        final com.google.crypto.tink.internal.d.a f5967a;

        a(com.google.crypto.tink.internal.d.a aVar) {
            this.f5967a = aVar;
        }

        private com.google.crypto.tink.shaded.protobuf.O b(com.google.crypto.tink.shaded.protobuf.O o9) {
            this.f5967a.e(o9);
            return this.f5967a.a(o9);
        }

        com.google.crypto.tink.shaded.protobuf.O a(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
            return b(this.f5967a.d(abstractC1818h));
        }
    }

    public i(com.google.crypto.tink.internal.d dVar, java.lang.Class cls) {
        if (!dVar.i().contains(cls) && !java.lang.Void.class.equals(cls)) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Given internalKeyMananger %s does not support primitive class %s", dVar.toString(), cls.getName()));
        }
        this.f5965a = dVar;
        this.f5966b = cls;
    }

    private Z4.i.a e() {
        return new Z4.i.a(this.f5965a.f());
    }

    private java.lang.Object f(com.google.crypto.tink.shaded.protobuf.O o9) {
        if (java.lang.Void.class.equals(this.f5966b)) {
            throw new java.security.GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.f5965a.j(o9);
        return this.f5965a.e(o9, this.f5966b);
    }

    @Override // Z4.h
    public final com.google.crypto.tink.shaded.protobuf.O a(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        try {
            return e().a(abstractC1818h);
        } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
            throw new java.security.GeneralSecurityException("Failures parsing proto of type " + this.f5965a.f().b().getName(), e9);
        }
    }

    @Override // Z4.h
    public final l5.y b(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        try {
            return (l5.y) l5.y.W().t(c()).u(e().a(abstractC1818h).toByteString()).s(this.f5965a.g()).c();
        } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
            throw new java.security.GeneralSecurityException("Unexpected proto", e9);
        }
    }

    @Override // Z4.h
    public final java.lang.String c() {
        return this.f5965a.d();
    }

    @Override // Z4.h
    public final java.lang.Object d(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h) {
        try {
            return f(this.f5965a.h(abstractC1818h));
        } catch (com.google.crypto.tink.shaded.protobuf.A e9) {
            throw new java.security.GeneralSecurityException("Failures parsing proto of type " + this.f5965a.c().getName(), e9);
        }
    }
}
