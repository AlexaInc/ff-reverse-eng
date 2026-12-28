package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class D5 implements l4.InterfaceC2836q5 {

    /* renamed from: a, reason: collision with root package name */
    private com.google.firebase.inject.Provider f27594a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.inject.Provider f27595b;

    /* renamed from: c, reason: collision with root package name */
    private final l4.AbstractC2849s5 f27596c;

    public D5(android.content.Context context, l4.AbstractC2849s5 abstractC2849s5) {
        this.f27596c = abstractC2849s5;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f15479g;
        b3.u.f(context);
        final com.google.android.datatransport.TransportFactory g9 = b3.u.c().g(aVar);
        if (aVar.a().contains(Z2.c.b("json"))) {
            this.f27594a = new com.google.firebase.components.Lazy(new com.google.firebase.inject.Provider() { // from class: l4.A5
                @Override // com.google.firebase.inject.Provider
                public final java.lang.Object get() {
                    return com.google.android.datatransport.TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("json"), new Z2.h() { // from class: l4.C5
                        @Override // Z2.h
                        public final java.lang.Object apply(java.lang.Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f27595b = new com.google.firebase.components.Lazy(new com.google.firebase.inject.Provider() { // from class: l4.B5
            @Override // com.google.firebase.inject.Provider
            public final java.lang.Object get() {
                return com.google.android.datatransport.TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("proto"), new Z2.h() { // from class: l4.z5
                    @Override // Z2.h
                    public final java.lang.Object apply(java.lang.Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static Z2.d b(l4.AbstractC2849s5 abstractC2849s5, l4.InterfaceC2829p5 interfaceC2829p5) {
        return Z2.d.h(interfaceC2829p5.d(abstractC2849s5.a(), false));
    }

    @Override // l4.InterfaceC2836q5
    public final void a(l4.InterfaceC2829p5 interfaceC2829p5) {
        if (this.f27596c.a() != 0) {
            ((Z2.i) this.f27595b.get()).a(b(this.f27596c, interfaceC2829p5));
            return;
        }
        com.google.firebase.inject.Provider provider = this.f27594a;
        if (provider != null) {
            ((Z2.i) provider.get()).a(b(this.f27596c, interfaceC2829p5));
        }
    }
}
