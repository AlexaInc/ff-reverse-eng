package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class F9 implements k4.InterfaceC2542n9 {

    /* renamed from: a, reason: collision with root package name */
    private com.google.firebase.inject.Provider f26387a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.inject.Provider f26388b;

    /* renamed from: c, reason: collision with root package name */
    private final k4.AbstractC2564p9 f26389c;

    public F9(android.content.Context context, k4.AbstractC2564p9 abstractC2564p9) {
        this.f26389c = abstractC2564p9;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f15479g;
        b3.u.f(context);
        final com.google.android.datatransport.TransportFactory g9 = b3.u.c().g(aVar);
        if (aVar.a().contains(Z2.c.b("json"))) {
            this.f26387a = new com.google.firebase.components.Lazy(new com.google.firebase.inject.Provider() { // from class: k4.C9
                @Override // com.google.firebase.inject.Provider
                public final java.lang.Object get() {
                    return com.google.android.datatransport.TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("json"), new Z2.h() { // from class: k4.E9
                        @Override // Z2.h
                        public final java.lang.Object apply(java.lang.Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f26388b = new com.google.firebase.components.Lazy(new com.google.firebase.inject.Provider() { // from class: k4.D9
            @Override // com.google.firebase.inject.Provider
            public final java.lang.Object get() {
                return com.google.android.datatransport.TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("proto"), new Z2.h() { // from class: k4.B9
                    @Override // Z2.h
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static Z2.d b(k4.AbstractC2564p9 abstractC2564p9, k4.InterfaceC2531m9 interfaceC2531m9) {
        int a9 = abstractC2564p9.a();
        return interfaceC2531m9.zza() != 0 ? Z2.d.f(interfaceC2531m9.b(a9, false)) : Z2.d.h(interfaceC2531m9.b(a9, false));
    }

    @Override // k4.InterfaceC2542n9
    public final void a(k4.InterfaceC2531m9 interfaceC2531m9) {
        if (this.f26389c.a() != 0) {
            ((Z2.i) this.f26388b.get()).a(b(this.f26389c, interfaceC2531m9));
            return;
        }
        com.google.firebase.inject.Provider provider = this.f26387a;
        if (provider != null) {
            ((Z2.i) provider.get()).a(b(this.f26389c, interfaceC2531m9));
        }
    }
}
