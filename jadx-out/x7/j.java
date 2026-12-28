package x7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class j extends x7.AbstractC3459a {
    public j(v7.InterfaceC3351c interfaceC3351c) {
        super(interfaceC3351c);
        if (interfaceC3351c != null && interfaceC3351c.getContext() != kotlin.coroutines.e.f27367a) {
            throw new java.lang.IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // v7.InterfaceC3351c
    public kotlin.coroutines.CoroutineContext getContext() {
        return kotlin.coroutines.e.f27367a;
    }
}
