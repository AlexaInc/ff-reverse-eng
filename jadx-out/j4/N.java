package j4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class N implements j4.InterfaceC2329B {

    /* renamed from: a, reason: collision with root package name */
    private com.google.firebase.inject.Provider f26025a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.inject.Provider f26026b;

    /* renamed from: c, reason: collision with root package name */
    private final j4.AbstractC2332E f26027c;

    public N(android.content.Context context, j4.AbstractC2332E abstractC2332E) {
        this.f26027c = abstractC2332E;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f15479g;
        b3.u.f(context);
        final com.google.android.datatransport.TransportFactory g9 = b3.u.c().g(aVar);
        if (aVar.a().contains(Z2.c.b("json"))) {
            this.f26025a = new com.google.firebase.components.Lazy(new com.google.firebase.inject.Provider() { // from class: j4.K
                @Override // com.google.firebase.inject.Provider
                public final java.lang.Object get() {
                    return com.google.android.datatransport.TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("json"), new Z2.h() { // from class: j4.M
                        @Override // Z2.h
                        public final java.lang.Object apply(java.lang.Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f26026b = new com.google.firebase.components.Lazy(new com.google.firebase.inject.Provider() { // from class: j4.L
            @Override // com.google.firebase.inject.Provider
            public final java.lang.Object get() {
                return com.google.android.datatransport.TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("proto"), new Z2.h() { // from class: j4.J
                    @Override // Z2.h
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
