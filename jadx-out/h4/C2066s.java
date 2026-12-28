package h4;

/* renamed from: h4.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2066s {

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReference f24476c = new java.util.concurrent.atomic.AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    private final h4.r f24477a;

    /* renamed from: b, reason: collision with root package name */
    private final h4.InterfaceC2068t f24478b;

    C2066s(android.app.Application application, h4.InterfaceC2068t interfaceC2068t) {
        this.f24477a = new h4.r(this, application, null);
        this.f24478b = interfaceC2068t;
    }

    static h4.C2066s a(android.app.Application application) {
        java.util.concurrent.atomic.AtomicReference atomicReference = f24476c;
        h4.C2066s c2066s = (h4.C2066s) atomicReference.get();
        if (c2066s != null) {
            return c2066s;
        }
        h4.C2066s c2066s2 = new h4.C2066s(application, h4.AbstractC2072v.a(application));
        while (!k.b.a(atomicReference, null, c2066s2) && atomicReference.get() == null) {
        }
        return (h4.C2066s) z3.AbstractC3519k.l((h4.C2066s) f24476c.get());
    }

    public final void c() {
        h4.AbstractC2073v0.a("AutomaticGamesAuthenticator", "startWatching()");
        h4.r.a(this.f24477a);
    }
}
