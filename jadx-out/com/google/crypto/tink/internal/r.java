package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f21488a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f21489b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f21490c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Map f21491d;

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Class f21496a;

        /* renamed from: b, reason: collision with root package name */
        private final n5.C3016a f21497b;

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof com.google.crypto.tink.internal.r.c)) {
                return false;
            }
            com.google.crypto.tink.internal.r.c cVar = (com.google.crypto.tink.internal.r.c) obj;
            return cVar.f21496a.equals(this.f21496a) && cVar.f21497b.equals(this.f21497b);
        }

        public int hashCode() {
            return j$.util.Objects.hash(this.f21496a, this.f21497b);
        }

        public java.lang.String toString() {
            return this.f21496a.getSimpleName() + ", object identifier: " + this.f21497b;
        }

        private c(java.lang.Class cls, n5.C3016a c3016a) {
            this.f21496a = cls;
            this.f21497b = c3016a;
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Class f21498a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Class f21499b;

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof com.google.crypto.tink.internal.r.d)) {
                return false;
            }
            com.google.crypto.tink.internal.r.d dVar = (com.google.crypto.tink.internal.r.d) obj;
            return dVar.f21498a.equals(this.f21498a) && dVar.f21499b.equals(this.f21499b);
        }

        public int hashCode() {
            return j$.util.Objects.hash(this.f21498a, this.f21499b);
        }

        public java.lang.String toString() {
            return this.f21498a.getSimpleName() + " with serialization type: " + this.f21499b.getSimpleName();
        }

        private d(java.lang.Class cls, java.lang.Class cls2) {
            this.f21498a = cls;
            this.f21499b = cls2;
        }
    }

    public boolean e(com.google.crypto.tink.internal.q qVar) {
        return this.f21489b.containsKey(new com.google.crypto.tink.internal.r.c(qVar.getClass(), qVar.a()));
    }

    public Z4.g f(com.google.crypto.tink.internal.q qVar, Z4.y yVar) {
        com.google.crypto.tink.internal.r.c cVar = new com.google.crypto.tink.internal.r.c(qVar.getClass(), qVar.a());
        if (this.f21489b.containsKey(cVar)) {
            return ((com.google.crypto.tink.internal.b) this.f21489b.get(cVar)).d(qVar, yVar);
        }
        throw new java.security.GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    private r(com.google.crypto.tink.internal.r.b bVar) {
        this.f21488a = new java.util.HashMap(bVar.f21492a);
        this.f21489b = new java.util.HashMap(bVar.f21493b);
        this.f21490c = new java.util.HashMap(bVar.f21494c);
        this.f21491d = new java.util.HashMap(bVar.f21495d);
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Map f21492a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.Map f21493b;

        /* renamed from: c, reason: collision with root package name */
        private final java.util.Map f21494c;

        /* renamed from: d, reason: collision with root package name */
        private final java.util.Map f21495d;

        public b() {
            this.f21492a = new java.util.HashMap();
            this.f21493b = new java.util.HashMap();
            this.f21494c = new java.util.HashMap();
            this.f21495d = new java.util.HashMap();
        }

        com.google.crypto.tink.internal.r e() {
            return new com.google.crypto.tink.internal.r(this);
        }

        public com.google.crypto.tink.internal.r.b f(com.google.crypto.tink.internal.b bVar) {
            com.google.crypto.tink.internal.r.c cVar = new com.google.crypto.tink.internal.r.c(bVar.c(), bVar.b());
            if (!this.f21493b.containsKey(cVar)) {
                this.f21493b.put(cVar, bVar);
                return this;
            }
            com.google.crypto.tink.internal.b bVar2 = (com.google.crypto.tink.internal.b) this.f21493b.get(cVar);
            if (bVar2.equals(bVar) && bVar.equals(bVar2)) {
                return this;
            }
            throw new java.security.GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public com.google.crypto.tink.internal.r.b g(com.google.crypto.tink.internal.c cVar) {
            com.google.crypto.tink.internal.r.d dVar = new com.google.crypto.tink.internal.r.d(cVar.b(), cVar.c());
            if (!this.f21492a.containsKey(dVar)) {
                this.f21492a.put(dVar, cVar);
                return this;
            }
            com.google.crypto.tink.internal.c cVar2 = (com.google.crypto.tink.internal.c) this.f21492a.get(dVar);
            if (cVar2.equals(cVar) && cVar.equals(cVar2)) {
                return this;
            }
            throw new java.security.GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public com.google.crypto.tink.internal.r.b h(com.google.crypto.tink.internal.j jVar) {
            com.google.crypto.tink.internal.r.c cVar = new com.google.crypto.tink.internal.r.c(jVar.c(), jVar.b());
            if (!this.f21495d.containsKey(cVar)) {
                this.f21495d.put(cVar, jVar);
                return this;
            }
            com.google.crypto.tink.internal.j jVar2 = (com.google.crypto.tink.internal.j) this.f21495d.get(cVar);
            if (jVar2.equals(jVar) && jVar.equals(jVar2)) {
                return this;
            }
            throw new java.security.GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        public com.google.crypto.tink.internal.r.b i(com.google.crypto.tink.internal.k kVar) {
            com.google.crypto.tink.internal.r.d dVar = new com.google.crypto.tink.internal.r.d(kVar.b(), kVar.c());
            if (!this.f21494c.containsKey(dVar)) {
                this.f21494c.put(dVar, kVar);
                return this;
            }
            com.google.crypto.tink.internal.k kVar2 = (com.google.crypto.tink.internal.k) this.f21494c.get(dVar);
            if (kVar2.equals(kVar) && kVar.equals(kVar2)) {
                return this;
            }
            throw new java.security.GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b(com.google.crypto.tink.internal.r rVar) {
            this.f21492a = new java.util.HashMap(rVar.f21488a);
            this.f21493b = new java.util.HashMap(rVar.f21489b);
            this.f21494c = new java.util.HashMap(rVar.f21490c);
            this.f21495d = new java.util.HashMap(rVar.f21491d);
        }
    }
}
