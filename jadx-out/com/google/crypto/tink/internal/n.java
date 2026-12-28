package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f21476a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f21477b;

    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Class f21480a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Class f21481b;

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof com.google.crypto.tink.internal.n.c)) {
                return false;
            }
            com.google.crypto.tink.internal.n.c cVar = (com.google.crypto.tink.internal.n.c) obj;
            return cVar.f21480a.equals(this.f21480a) && cVar.f21481b.equals(this.f21481b);
        }

        public int hashCode() {
            return j$.util.Objects.hash(this.f21480a, this.f21481b);
        }

        public java.lang.String toString() {
            return this.f21480a.getSimpleName() + " with primitive type: " + this.f21481b.getSimpleName();
        }

        private c(java.lang.Class cls, java.lang.Class cls2) {
            this.f21480a = cls;
            this.f21481b = cls2;
        }
    }

    public java.lang.Class c(java.lang.Class cls) {
        if (this.f21477b.containsKey(cls)) {
            return ((Z4.w) this.f21477b.get(cls)).a();
        }
        throw new java.security.GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    public java.lang.Object d(Z4.g gVar, java.lang.Class cls) {
        com.google.crypto.tink.internal.n.c cVar = new com.google.crypto.tink.internal.n.c(gVar.getClass(), cls);
        if (this.f21476a.containsKey(cVar)) {
            return ((com.google.crypto.tink.internal.l) this.f21476a.get(cVar)).a(gVar);
        }
        throw new java.security.GeneralSecurityException("No PrimitiveConstructor for " + cVar + " available");
    }

    public java.lang.Object e(Z4.v vVar, java.lang.Class cls) {
        if (!this.f21477b.containsKey(cls)) {
            throw new java.security.GeneralSecurityException("No wrapper found for " + cls);
        }
        Z4.w wVar = (Z4.w) this.f21477b.get(cls);
        if (vVar.g().equals(wVar.a()) && wVar.a().equals(vVar.g())) {
            return wVar.b(vVar);
        }
        throw new java.security.GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    }

    private n(com.google.crypto.tink.internal.n.b bVar) {
        this.f21476a = new java.util.HashMap(bVar.f21478a);
        this.f21477b = new java.util.HashMap(bVar.f21479b);
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Map f21478a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.Map f21479b;

        public b() {
            this.f21478a = new java.util.HashMap();
            this.f21479b = new java.util.HashMap();
        }

        com.google.crypto.tink.internal.n c() {
            return new com.google.crypto.tink.internal.n(this);
        }

        public com.google.crypto.tink.internal.n.b d(com.google.crypto.tink.internal.l lVar) {
            if (lVar == null) {
                throw new java.lang.NullPointerException("primitive constructor must be non-null");
            }
            com.google.crypto.tink.internal.n.c cVar = new com.google.crypto.tink.internal.n.c(lVar.c(), lVar.d());
            if (!this.f21478a.containsKey(cVar)) {
                this.f21478a.put(cVar, lVar);
                return this;
            }
            com.google.crypto.tink.internal.l lVar2 = (com.google.crypto.tink.internal.l) this.f21478a.get(cVar);
            if (lVar2.equals(lVar) && lVar.equals(lVar2)) {
                return this;
            }
            throw new java.security.GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + cVar);
        }

        public com.google.crypto.tink.internal.n.b e(Z4.w wVar) {
            if (wVar == null) {
                throw new java.lang.NullPointerException("wrapper must be non-null");
            }
            java.lang.Class c9 = wVar.c();
            if (!this.f21479b.containsKey(c9)) {
                this.f21479b.put(c9, wVar);
                return this;
            }
            Z4.w wVar2 = (Z4.w) this.f21479b.get(c9);
            if (wVar2.equals(wVar) && wVar.equals(wVar2)) {
                return this;
            }
            throw new java.security.GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + c9);
        }

        public b(com.google.crypto.tink.internal.n nVar) {
            this.f21478a = new java.util.HashMap(nVar.f21476a);
            this.f21479b = new java.util.HashMap(nVar.f21477b);
        }
    }
}
