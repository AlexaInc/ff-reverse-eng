package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f21448a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f21449b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Class f21450c;

    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.Class f21451a;

        /* renamed from: com.google.crypto.tink.internal.d$a$a, reason: collision with other inner class name */
        public static final class C0267a {

            /* renamed from: a, reason: collision with root package name */
            public java.lang.Object f21452a;

            /* renamed from: b, reason: collision with root package name */
            public Z4.l.b f21453b;

            public C0267a(java.lang.Object obj, Z4.l.b bVar) {
                this.f21452a = obj;
                this.f21453b = bVar;
            }
        }

        public a(java.lang.Class cls) {
            this.f21451a = cls;
        }

        public abstract com.google.crypto.tink.shaded.protobuf.O a(com.google.crypto.tink.shaded.protobuf.O o9);

        public final java.lang.Class b() {
            return this.f21451a;
        }

        public java.util.Map c() {
            return java.util.Collections.EMPTY_MAP;
        }

        public abstract com.google.crypto.tink.shaded.protobuf.O d(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h);

        public abstract void e(com.google.crypto.tink.shaded.protobuf.O o9);
    }

    protected d(java.lang.Class cls, com.google.crypto.tink.internal.m... mVarArr) {
        this.f21448a = cls;
        java.util.HashMap hashMap = new java.util.HashMap();
        for (com.google.crypto.tink.internal.m mVar : mVarArr) {
            if (hashMap.containsKey(mVar.b())) {
                throw new java.lang.IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + mVar.b().getCanonicalName());
            }
            hashMap.put(mVar.b(), mVar);
        }
        if (mVarArr.length > 0) {
            this.f21450c = mVarArr[0].b();
        } else {
            this.f21450c = java.lang.Void.class;
        }
        this.f21449b = j$.util.DesugarCollections.unmodifiableMap(hashMap);
    }

    public e5.AbstractC1933b.EnumC0299b a() {
        return e5.AbstractC1933b.EnumC0299b.f23541a;
    }

    public final java.lang.Class b() {
        return this.f21450c;
    }

    public final java.lang.Class c() {
        return this.f21448a;
    }

    public abstract java.lang.String d();

    public final java.lang.Object e(com.google.crypto.tink.shaded.protobuf.O o9, java.lang.Class cls) {
        com.google.crypto.tink.internal.m mVar = (com.google.crypto.tink.internal.m) this.f21449b.get(cls);
        if (mVar != null) {
            return mVar.a(o9);
        }
        throw new java.lang.IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public abstract com.google.crypto.tink.internal.d.a f();

    public abstract l5.y.c g();

    public abstract com.google.crypto.tink.shaded.protobuf.O h(com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h);

    public final java.util.Set i() {
        return this.f21449b.keySet();
    }

    public abstract void j(com.google.crypto.tink.shaded.protobuf.O o9);
}
