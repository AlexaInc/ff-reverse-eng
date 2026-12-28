package k4;

import android.content.Context;
import com.google.android.datatransport.TransportFactory;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F9 implements InterfaceC1842n9 {

    /* renamed from: a, reason: collision with root package name */
    private Provider f19811a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f19812b;

    /* renamed from: c, reason: collision with root package name */
    private final AbstractC1864p9 f19813c;

    public F9(Context context, AbstractC1864p9 abstractC1864p9) {
        this.f19813c = abstractC1864p9;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f12396g;
        b3.u.f(context);
        final TransportFactory g5 = b3.u.c().g(aVar);
        if (aVar.a().contains(Z2.c.b("json"))) {
            this.f19811a = new Lazy(new Provider() { // from class: k4.C9
                public final Object get() {
                    return TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("json"), new Z2.h() { // from class: k4.E9
                        @Override // Z2.h
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f19812b = new Lazy(new Provider() { // from class: k4.D9
            public final Object get() {
                return TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("proto"), new Z2.h() { // from class: k4.B9
                    @Override // Z2.h
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static Z2.d b(AbstractC1864p9 abstractC1864p9, InterfaceC1831m9 interfaceC1831m9) {
        int a5 = abstractC1864p9.a();
        return interfaceC1831m9.zza() != 0 ? Z2.d.f(interfaceC1831m9.b(a5, false)) : Z2.d.h(interfaceC1831m9.b(a5, false));
    }

    @Override // k4.InterfaceC1842n9
    public final void a(InterfaceC1831m9 interfaceC1831m9) {
        if (this.f19813c.a() != 0) {
            ((Z2.i) this.f19812b.get()).a(b(this.f19813c, interfaceC1831m9));
            return;
        }
        Provider provider = this.f19811a;
        if (provider != null) {
            ((Z2.i) provider.get()).a(b(this.f19813c, interfaceC1831m9));
        }
    }
}
