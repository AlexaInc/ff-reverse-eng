package T5;

/* renamed from: T5.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C0633i implements V5.b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.InterfaceC3206a f4523a;

    public C0633i(r7.InterfaceC3206a interfaceC3206a) {
        this.f4523a = interfaceC3206a;
    }

    public static T5.C0633i a(r7.InterfaceC3206a interfaceC3206a) {
        return new T5.C0633i(interfaceC3206a);
    }

    public static T5.C0631g c(com.google.firebase.inject.Provider provider) {
        return new T5.C0631g(provider);
    }

    @Override // r7.InterfaceC3206a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public T5.C0631g get() {
        return c((com.google.firebase.inject.Provider) this.f4523a.get());
    }
}
