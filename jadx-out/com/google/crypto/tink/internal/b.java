package com.google.crypto.tink.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private final n5.C3016a f21442a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f21443b;

    class a extends com.google.crypto.tink.internal.b {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.internal.b.InterfaceC0266b f21444c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n5.C3016a c3016a, java.lang.Class cls, com.google.crypto.tink.internal.b.InterfaceC0266b interfaceC0266b) {
            super(c3016a, cls, null);
            this.f21444c = interfaceC0266b;
        }

        @Override // com.google.crypto.tink.internal.b
        public Z4.g d(com.google.crypto.tink.internal.q qVar, Z4.y yVar) {
            return this.f21444c.a(qVar, yVar);
        }
    }

    /* renamed from: com.google.crypto.tink.internal.b$b, reason: collision with other inner class name */
    public interface InterfaceC0266b {
        Z4.g a(com.google.crypto.tink.internal.q qVar, Z4.y yVar);
    }

    /* synthetic */ b(n5.C3016a c3016a, java.lang.Class cls, com.google.crypto.tink.internal.b.a aVar) {
        this(c3016a, cls);
    }

    public static com.google.crypto.tink.internal.b a(com.google.crypto.tink.internal.b.InterfaceC0266b interfaceC0266b, n5.C3016a c3016a, java.lang.Class cls) {
        return new com.google.crypto.tink.internal.b.a(c3016a, cls, interfaceC0266b);
    }

    public final n5.C3016a b() {
        return this.f21442a;
    }

    public final java.lang.Class c() {
        return this.f21443b;
    }

    public abstract Z4.g d(com.google.crypto.tink.internal.q qVar, Z4.y yVar);

    private b(n5.C3016a c3016a, java.lang.Class cls) {
        this.f21442a = c3016a;
        this.f21443b = cls;
    }
}
