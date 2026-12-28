package j3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class X implements d3.InterfaceC1897b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.InterfaceC3206a f25966a;

    /* renamed from: b, reason: collision with root package name */
    private final r7.InterfaceC3206a f25967b;

    /* renamed from: c, reason: collision with root package name */
    private final r7.InterfaceC3206a f25968c;

    public X(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3) {
        this.f25966a = interfaceC3206a;
        this.f25967b = interfaceC3206a2;
        this.f25968c = interfaceC3206a3;
    }

    public static j3.X a(r7.InterfaceC3206a interfaceC3206a, r7.InterfaceC3206a interfaceC3206a2, r7.InterfaceC3206a interfaceC3206a3) {
        return new j3.X(interfaceC3206a, interfaceC3206a2, interfaceC3206a3);
    }

    public static j3.W c(android.content.Context context, java.lang.String str, int i9) {
        return new j3.W(context, str, i9);
    }

    @Override // r7.InterfaceC3206a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j3.W get() {
        return c((android.content.Context) this.f25966a.get(), (java.lang.String) this.f25967b.get(), ((java.lang.Integer) this.f25968c.get()).intValue());
    }
}
