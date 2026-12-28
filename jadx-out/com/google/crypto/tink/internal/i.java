package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.crypto.tink.internal.i f21464b = new com.google.crypto.tink.internal.i();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f21465a = new java.util.concurrent.atomic.AtomicReference(new com.google.crypto.tink.internal.r.b().e());

    public static com.google.crypto.tink.internal.i a() {
        return f21464b;
    }

    public boolean b(com.google.crypto.tink.internal.q qVar) {
        return ((com.google.crypto.tink.internal.r) this.f21465a.get()).e(qVar);
    }

    public Z4.g c(com.google.crypto.tink.internal.q qVar, Z4.y yVar) {
        return ((com.google.crypto.tink.internal.r) this.f21465a.get()).f(qVar, yVar);
    }

    public Z4.g d(com.google.crypto.tink.internal.o oVar, Z4.y yVar) {
        if (yVar == null) {
            throw new java.lang.NullPointerException("access cannot be null");
        }
        if (b(oVar)) {
            return c(oVar, yVar);
        }
        try {
            return new com.google.crypto.tink.internal.e(oVar, yVar);
        } catch (java.security.GeneralSecurityException e9) {
            throw new com.google.crypto.tink.internal.s("Creating a LegacyProtoKey failed", e9);
        }
    }

    public synchronized void e(com.google.crypto.tink.internal.b bVar) {
        this.f21465a.set(new com.google.crypto.tink.internal.r.b((com.google.crypto.tink.internal.r) this.f21465a.get()).f(bVar).e());
    }

    public synchronized void f(com.google.crypto.tink.internal.c cVar) {
        this.f21465a.set(new com.google.crypto.tink.internal.r.b((com.google.crypto.tink.internal.r) this.f21465a.get()).g(cVar).e());
    }

    public synchronized void g(com.google.crypto.tink.internal.j jVar) {
        this.f21465a.set(new com.google.crypto.tink.internal.r.b((com.google.crypto.tink.internal.r) this.f21465a.get()).h(jVar).e());
    }

    public synchronized void h(com.google.crypto.tink.internal.k kVar) {
        this.f21465a.set(new com.google.crypto.tink.internal.r.b((com.google.crypto.tink.internal.r) this.f21465a.get()).i(kVar).e());
    }
}
