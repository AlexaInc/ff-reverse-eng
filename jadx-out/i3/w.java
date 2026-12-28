package i3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class w implements d3.InterfaceC1897b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.InterfaceC3206a f24890a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.InterfaceC3206a f24891b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.InterfaceC3206a f24892c;

    /* renamed from: d, reason: collision with root package name */
    private final r7.InterfaceC3206a f24893d;

    public w(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3, r7.InterfaceC3206a interfaceC3206a4) {
        this.f24890a = interfaceC3206a;
        this.f24891b = interfaceC3206a2;
        this.f24892c = interfaceC3206a3;
        this.f24893d = interfaceC3206a4;
    }

    public static i3.w a(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3, r7.InterfaceC3206a interfaceC3206a4) {
        return new i3.w(interfaceC3206a, interfaceC3206a2, interfaceC3206a3, interfaceC3206a4);
    }

    public static i3.v c(java.util.concurrent.Executor executor, j3.InterfaceC2308d interfaceC2308d, i3.x xVar, k3.InterfaceC2386b interfaceC2386b) {
        return new i3.v(executor, interfaceC2308d, xVar, interfaceC2386b);
    }

    @Override // r7.InterfaceC3206a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i3.v get() {
        return c((java.util.concurrent.Executor) this.f24890a.get(), (j3.InterfaceC2308d) this.f24891b.get(), (i3.x) this.f24892c.get(), (k3.InterfaceC2386b) this.f24893d.get());
    }
}
