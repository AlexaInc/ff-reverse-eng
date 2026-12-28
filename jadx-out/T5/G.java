package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class G implements V5.b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.InterfaceC3206a f4456a;

    public G(r7.InterfaceC3206a interfaceC3206a) {
        this.f4456a = interfaceC3206a;
    }

    public static T5.G a(r7.InterfaceC3206a interfaceC3206a) {
        return new T5.G(interfaceC3206a);
    }

    public static T5.F c(android.content.Context context) {
        return new T5.F(context);
    }

    @Override // r7.InterfaceC3206a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public T5.F get() {
        return c((android.content.Context) this.f4456a.get());
    }
}
