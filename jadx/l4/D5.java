package l4;

import android.content.Context;
import com.google.android.datatransport.TransportFactory;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D5 implements InterfaceC2103q5 {

    /* renamed from: a, reason: collision with root package name */
    private Provider f20779a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f20780b;

    /* renamed from: c, reason: collision with root package name */
    private final AbstractC2116s5 f20781c;

    public D5(Context context, AbstractC2116s5 abstractC2116s5) {
        this.f20781c = abstractC2116s5;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f12396g;
        b3.u.f(context);
        final TransportFactory g5 = b3.u.c().g(aVar);
        if (aVar.a().contains(Z2.c.b("json"))) {
            this.f20779a = new Lazy(new Provider() { // from class: l4.A5
                public final Object get() {
                    return TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("json"), new Z2.h() { // from class: l4.C5
                        @Override // Z2.h
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f20780b = new Lazy(new Provider() { // from class: l4.B5
            public final Object get() {
                return TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("proto"), new Z2.h() { // from class: l4.z5
                    @Override // Z2.h
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static Z2.d b(AbstractC2116s5 abstractC2116s5, InterfaceC2096p5 interfaceC2096p5) {
        return Z2.d.h(interfaceC2096p5.d(abstractC2116s5.a(), false));
    }

    @Override // l4.InterfaceC2103q5
    public final void a(InterfaceC2096p5 interfaceC2096p5) {
        if (this.f20781c.a() != 0) {
            ((Z2.i) this.f20780b.get()).a(b(this.f20781c, interfaceC2096p5));
            return;
        }
        Provider provider = this.f20779a;
        if (provider != null) {
            ((Z2.i) provider.get()).a(b(this.f20781c, interfaceC2096p5));
        }
    }
}
