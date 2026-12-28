package h4;

/* renamed from: h4.v, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2072v {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReference f24481a = new java.util.concurrent.atomic.AtomicReference();

    public static h4.InterfaceC2068t a(android.app.Application application) {
        java.util.concurrent.atomic.AtomicReference atomicReference = f24481a;
        h4.InterfaceC2068t interfaceC2068t = (h4.InterfaceC2068t) atomicReference.get();
        if (interfaceC2068t != null) {
            return interfaceC2068t;
        }
        h4.d1 a9 = h4.f1.a();
        a9.a(9);
        a9.b(application.getPackageName());
        h4.f1 c9 = a9.c();
        U3.p b9 = U3.p.b(application);
        h4.J j9 = new h4.J(application, b9, com.google.android.gms.games.internal.v2.resolution.a.a(), new h4.N(application, b9, new h4.C2070u(application, c9)));
        while (!k.b.a(atomicReference, null, j9) && atomicReference.get() == null) {
        }
        return (h4.InterfaceC2068t) z3.AbstractC3519k.l((h4.InterfaceC2068t) f24481a.get());
    }
}
