package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    private static com.google.crypto.tink.internal.h f21462b = new com.google.crypto.tink.internal.h();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f21463a = new java.util.concurrent.atomic.AtomicReference(new com.google.crypto.tink.internal.n.b().c());

    h() {
    }

    public static com.google.crypto.tink.internal.h c() {
        return f21462b;
    }

    public java.lang.Class a(java.lang.Class cls) {
        return ((com.google.crypto.tink.internal.n) this.f21463a.get()).c(cls);
    }

    public java.lang.Object b(Z4.g gVar, java.lang.Class cls) {
        return ((com.google.crypto.tink.internal.n) this.f21463a.get()).d(gVar, cls);
    }

    public synchronized void d(com.google.crypto.tink.internal.l lVar) {
        this.f21463a.set(new com.google.crypto.tink.internal.n.b((com.google.crypto.tink.internal.n) this.f21463a.get()).d(lVar).c());
    }

    public synchronized void e(Z4.w wVar) {
        this.f21463a.set(new com.google.crypto.tink.internal.n.b((com.google.crypto.tink.internal.n) this.f21463a.get()).e(wVar).c());
    }

    public java.lang.Object f(Z4.v vVar, java.lang.Class cls) {
        return ((com.google.crypto.tink.internal.n) this.f21463a.get()).e(vVar, cls);
    }
}
