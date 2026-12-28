package com.google.firebase.components;

/* loaded from: /home/user/ff_apk/classes3.dex */
class j implements com.google.firebase.inject.Provider, com.google.firebase.inject.Deferred {

    /* renamed from: c, reason: collision with root package name */
    private static final com.google.firebase.inject.Deferred.a f21873c = new com.google.firebase.inject.Deferred.a() { // from class: com.google.firebase.components.g
        @Override // com.google.firebase.inject.Deferred.a
        public final void a(com.google.firebase.inject.Provider provider) {
            com.google.firebase.components.j.d(provider);
        }
    };

    /* renamed from: d, reason: collision with root package name */
    private static final com.google.firebase.inject.Provider f21874d = new com.google.firebase.inject.Provider() { // from class: com.google.firebase.components.h
        @Override // com.google.firebase.inject.Provider
        public final java.lang.Object get() {
            return com.google.firebase.components.j.b();
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private com.google.firebase.inject.Deferred.a f21875a;

    /* renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.inject.Provider f21876b;

    private j(com.google.firebase.inject.Deferred.a aVar, com.google.firebase.inject.Provider provider) {
        this.f21875a = aVar;
        this.f21876b = provider;
    }

    public static /* synthetic */ java.lang.Object b() {
        return null;
    }

    public static /* synthetic */ void c(com.google.firebase.inject.Deferred.a aVar, com.google.firebase.inject.Deferred.a aVar2, com.google.firebase.inject.Provider provider) {
        aVar.a(provider);
        aVar2.a(provider);
    }

    public static /* synthetic */ void d(com.google.firebase.inject.Provider provider) {
    }

    static com.google.firebase.components.j e() {
        return new com.google.firebase.components.j(f21873c, f21874d);
    }

    static com.google.firebase.components.j f(com.google.firebase.inject.Provider provider) {
        return new com.google.firebase.components.j(null, provider);
    }

    @Override // com.google.firebase.inject.Deferred
    public void a(final com.google.firebase.inject.Deferred.a aVar) {
        com.google.firebase.inject.Provider provider;
        com.google.firebase.inject.Provider provider2;
        com.google.firebase.inject.Provider provider3 = this.f21876b;
        com.google.firebase.inject.Provider provider4 = f21874d;
        if (provider3 != provider4) {
            aVar.a(provider3);
            return;
        }
        synchronized (this) {
            provider = this.f21876b;
            if (provider != provider4) {
                provider2 = provider;
            } else {
                final com.google.firebase.inject.Deferred.a aVar2 = this.f21875a;
                this.f21875a = new com.google.firebase.inject.Deferred.a() { // from class: com.google.firebase.components.i
                    @Override // com.google.firebase.inject.Deferred.a
                    public final void a(com.google.firebase.inject.Provider provider5) {
                        com.google.firebase.components.j.c(com.google.firebase.inject.Deferred.a.this, aVar, provider5);
                    }
                };
                provider2 = null;
            }
        }
        if (provider2 != null) {
            aVar.a(provider);
        }
    }

    void g(com.google.firebase.inject.Provider provider) {
        com.google.firebase.inject.Deferred.a aVar;
        if (this.f21876b != f21874d) {
            throw new java.lang.IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f21875a;
            this.f21875a = null;
            this.f21876b = provider;
        }
        aVar.a(provider);
    }

    @Override // com.google.firebase.inject.Provider
    public java.lang.Object get() {
        return this.f21876b.get();
    }
}
