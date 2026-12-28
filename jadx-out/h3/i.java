package h3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class i implements d3.InterfaceC1897b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.InterfaceC3206a f24348a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.InterfaceC3206a f24349b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.InterfaceC3206a f24350c;

    /* renamed from: d, reason: collision with root package name */
    private final r7.InterfaceC3206a f24351d;

    public i(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3, r7.InterfaceC3206a interfaceC3206a4) {
        this.f24348a = interfaceC3206a;
        this.f24349b = interfaceC3206a2;
        this.f24350c = interfaceC3206a3;
        this.f24351d = interfaceC3206a4;
    }

    public static h3.i a(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3, r7.InterfaceC3206a interfaceC3206a4) {
        return new h3.i(interfaceC3206a, interfaceC3206a2, interfaceC3206a3, interfaceC3206a4);
    }

    public static i3.x c(android.content.Context context, j3.InterfaceC2308d interfaceC2308d, i3.f fVar, l3.InterfaceC2712a interfaceC2712a) {
        return (i3.x) d3.AbstractC1899d.d(h3.h.a(context, interfaceC2308d, fVar, interfaceC2712a));
    }

    @Override // r7.InterfaceC3206a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i3.x get() {
        return c((android.content.Context) this.f24348a.get(), (j3.InterfaceC2308d) this.f24349b.get(), (i3.f) this.f24350c.get(), (l3.InterfaceC2712a) this.f24351d.get());
    }
}
