package c3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j implements d3.InterfaceC1897b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.InterfaceC3206a f12372a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.InterfaceC3206a f12373b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.InterfaceC3206a f12374c;

    public j(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3) {
        this.f12372a = interfaceC3206a;
        this.f12373b = interfaceC3206a2;
        this.f12374c = interfaceC3206a3;
    }

    public static c3.j a(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3) {
        return new c3.j(interfaceC3206a, interfaceC3206a2, interfaceC3206a3);
    }

    public static c3.i c(android.content.Context context, l3.InterfaceC2712a interfaceC2712a, l3.InterfaceC2712a interfaceC2712a2) {
        return new c3.i(context, interfaceC2712a, interfaceC2712a2);
    }

    @Override // r7.InterfaceC3206a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c3.i get() {
        return c((android.content.Context) this.f12372a.get(), (l3.InterfaceC2712a) this.f12373b.get(), (l3.InterfaceC2712a) this.f12374c.get());
    }
}
