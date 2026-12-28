package j3;

/* renamed from: j3.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2312h implements d3.InterfaceC1897b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.InterfaceC3206a f25984a;

    public C2312h(r7.InterfaceC3206a interfaceC3206a) {
        this.f25984a = interfaceC3206a;
    }

    public static j3.C2312h a(r7.InterfaceC3206a interfaceC3206a) {
        return new j3.C2312h(interfaceC3206a);
    }

    public static java.lang.String c(android.content.Context context) {
        return (java.lang.String) d3.AbstractC1899d.d(j3.AbstractC2310f.b(context));
    }

    @Override // r7.InterfaceC3206a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public java.lang.String get() {
        return c((android.content.Context) this.f25984a.get());
    }
}
