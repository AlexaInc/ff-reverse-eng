package h4;

/* renamed from: h4.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2059o {

    /* renamed from: a, reason: collision with root package name */
    private final h4.InterfaceC2068t f24465a;

    private C2059o(h4.InterfaceC2068t interfaceC2068t) {
        this.f24465a = interfaceC2068t;
    }

    public static h4.C2059o a(android.app.Application application) {
        return new h4.C2059o(h4.AbstractC2072v.a(application));
    }

    public final com.google.android.gms.tasks.Task b(h4.InterfaceC2057n interfaceC2057n) {
        j$.util.Objects.requireNonNull(interfaceC2057n);
        return this.f24465a.b(new h4.C2055m(interfaceC2057n));
    }
}
