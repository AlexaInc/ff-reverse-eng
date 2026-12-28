package com.google.firebase.components;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class k implements q5.e {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Set f21877a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Set f21878b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Set f21879c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Set f21880d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Set f21881e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.Set f21882f;

    /* renamed from: g, reason: collision with root package name */
    private final q5.e f21883g;

    private static class a implements K5.c {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Set f21884a;

        /* renamed from: b, reason: collision with root package name */
        private final K5.c f21885b;

        public a(java.util.Set set, K5.c cVar) {
            this.f21884a = set;
            this.f21885b = cVar;
        }

        @Override // K5.c
        public void d(K5.a aVar) {
            if (!this.f21884a.contains(aVar.b())) {
                throw new q5.p(java.lang.String.format("Attempting to publish an undeclared event %s.", aVar));
            }
            this.f21885b.d(aVar);
        }
    }

    k(q5.c cVar, q5.e eVar) {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.HashSet hashSet2 = new java.util.HashSet();
        java.util.HashSet hashSet3 = new java.util.HashSet();
        java.util.HashSet hashSet4 = new java.util.HashSet();
        java.util.HashSet hashSet5 = new java.util.HashSet();
        for (q5.n nVar : cVar.g()) {
            if (nVar.e()) {
                if (nVar.g()) {
                    hashSet4.add(nVar.c());
                } else {
                    hashSet.add(nVar.c());
                }
            } else if (nVar.d()) {
                hashSet3.add(nVar.c());
            } else if (nVar.g()) {
                hashSet5.add(nVar.c());
            } else {
                hashSet2.add(nVar.c());
            }
        }
        if (!cVar.k().isEmpty()) {
            hashSet.add(q5.t.b(K5.c.class));
        }
        this.f21877a = j$.util.DesugarCollections.unmodifiableSet(hashSet);
        this.f21878b = j$.util.DesugarCollections.unmodifiableSet(hashSet2);
        this.f21879c = j$.util.DesugarCollections.unmodifiableSet(hashSet3);
        this.f21880d = j$.util.DesugarCollections.unmodifiableSet(hashSet4);
        this.f21881e = j$.util.DesugarCollections.unmodifiableSet(hashSet5);
        this.f21882f = cVar.k();
        this.f21883g = eVar;
    }

    @Override // q5.e
    public java.lang.Object a(java.lang.Class cls) {
        if (!this.f21877a.contains(q5.t.b(cls))) {
            throw new q5.p(java.lang.String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        java.lang.Object a9 = this.f21883g.a(cls);
        return !cls.equals(K5.c.class) ? a9 : new com.google.firebase.components.k.a(this.f21882f, (K5.c) a9);
    }

    @Override // q5.e
    public com.google.firebase.inject.Deferred b(q5.t tVar) {
        if (this.f21879c.contains(tVar)) {
            return this.f21883g.b(tVar);
        }
        throw new q5.p(java.lang.String.format("Attempting to request an undeclared dependency Deferred<%s>.", tVar));
    }

    @Override // q5.e
    public java.util.Set c(q5.t tVar) {
        if (this.f21880d.contains(tVar)) {
            return this.f21883g.c(tVar);
        }
        throw new q5.p(java.lang.String.format("Attempting to request an undeclared dependency Set<%s>.", tVar));
    }

    @Override // q5.e
    public com.google.firebase.inject.Provider d(java.lang.Class cls) {
        return g(q5.t.b(cls));
    }

    @Override // q5.e
    public com.google.firebase.inject.Provider e(q5.t tVar) {
        if (this.f21881e.contains(tVar)) {
            return this.f21883g.e(tVar);
        }
        throw new q5.p(java.lang.String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", tVar));
    }

    @Override // q5.e
    public java.lang.Object f(q5.t tVar) {
        if (this.f21877a.contains(tVar)) {
            return this.f21883g.f(tVar);
        }
        throw new q5.p(java.lang.String.format("Attempting to request an undeclared dependency %s.", tVar));
    }

    @Override // q5.e
    public com.google.firebase.inject.Provider g(q5.t tVar) {
        if (this.f21878b.contains(tVar)) {
            return this.f21883g.g(tVar);
        }
        throw new q5.p(java.lang.String.format("Attempting to request an undeclared dependency Provider<%s>.", tVar));
    }

    @Override // q5.e
    public /* synthetic */ java.util.Set h(java.lang.Class cls) {
        return q5.d.e(this, cls);
    }

    @Override // q5.e
    public com.google.firebase.inject.Deferred i(java.lang.Class cls) {
        return b(q5.t.b(cls));
    }
}
