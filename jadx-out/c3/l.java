package c3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class l implements d3.InterfaceC1897b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.InterfaceC3206a f12380a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.InterfaceC3206a f12381b;

    public l(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2) {
        this.f12380a = interfaceC3206a;
        this.f12381b = interfaceC3206a2;
    }

    public static c3.l a(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2) {
        return new c3.l(interfaceC3206a, interfaceC3206a2);
    }

    public static c3.k c(android.content.Context context, java.lang.Object obj) {
        return new c3.k(context, (c3.i) obj);
    }

    @Override // r7.InterfaceC3206a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c3.k get() {
        return c((android.content.Context) this.f12380a.get(), this.f12381b.get());
    }
}
