package j4;

import android.content.Context;
import com.google.android.datatransport.TransportFactory;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class N implements InterfaceC1640B {

    /* renamed from: a, reason: collision with root package name */
    private Provider f19506a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f19507b;

    /* renamed from: c, reason: collision with root package name */
    private final AbstractC1643E f19508c;

    public N(Context context, AbstractC1643E abstractC1643E) {
        this.f19508c = abstractC1643E;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f12396g;
        b3.u.f(context);
        final TransportFactory g5 = b3.u.c().g(aVar);
        if (aVar.a().contains(Z2.c.b("json"))) {
            this.f19506a = new Lazy(new Provider() { // from class: j4.K
                public final Object get() {
                    return TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("json"), new Z2.h() { // from class: j4.M
                        @Override // Z2.h
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f19507b = new Lazy(new Provider() { // from class: j4.L
            public final Object get() {
                return TransportFactory.this.a("FIREBASE_ML_SDK", byte[].class, Z2.c.b("proto"), new Z2.h() { // from class: j4.J
                    @Override // Z2.h
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
