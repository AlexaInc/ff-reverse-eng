package h3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements d3.InterfaceC1897b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.InterfaceC3206a f24342a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.InterfaceC3206a f24343b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.InterfaceC3206a f24344c;

    /* renamed from: d, reason: collision with root package name */
    private final r7.InterfaceC3206a f24345d;

    /* renamed from: e, reason: collision with root package name */
    private final r7.InterfaceC3206a f24346e;

    public d(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3, r7.InterfaceC3206a interfaceC3206a4, r7.InterfaceC3206a interfaceC3206a5) {
        this.f24342a = interfaceC3206a;
        this.f24343b = interfaceC3206a2;
        this.f24344c = interfaceC3206a3;
        this.f24345d = interfaceC3206a4;
        this.f24346e = interfaceC3206a5;
    }

    public static h3.d a(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3, r7.InterfaceC3206a interfaceC3206a4, r7.InterfaceC3206a interfaceC3206a5) {
        return new h3.d(interfaceC3206a, interfaceC3206a2, interfaceC3206a3, interfaceC3206a4, interfaceC3206a5);
    }

    public static h3.c c(java.util.concurrent.Executor executor, c3.e eVar, i3.x xVar, j3.InterfaceC2308d interfaceC2308d, k3.InterfaceC2386b interfaceC2386b) {
        return new h3.c(executor, eVar, xVar, interfaceC2308d, interfaceC2386b);
    }

    @Override // r7.InterfaceC3206a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h3.c get() {
        return c((java.util.concurrent.Executor) this.f24342a.get(), (c3.e) this.f24343b.get(), (i3.x) this.f24344c.get(), (j3.InterfaceC2308d) this.f24345d.get(), (k3.InterfaceC2386b) this.f24346e.get());
    }
}
