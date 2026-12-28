package S7;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class v implements v7.InterfaceC3351c, x7.InterfaceC3463e {

    /* renamed from: a, reason: collision with root package name */
    private final v7.InterfaceC3351c f4261a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext f4262b;

    public v(v7.InterfaceC3351c interfaceC3351c, kotlin.coroutines.CoroutineContext coroutineContext) {
        this.f4261a = interfaceC3351c;
        this.f4262b = coroutineContext;
    }

    @Override // x7.InterfaceC3463e
    public x7.InterfaceC3463e getCallerFrame() {
        v7.InterfaceC3351c interfaceC3351c = this.f4261a;
        if (interfaceC3351c instanceof x7.InterfaceC3463e) {
            return (x7.InterfaceC3463e) interfaceC3351c;
        }
        return null;
    }

    @Override // v7.InterfaceC3351c
    public kotlin.coroutines.CoroutineContext getContext() {
        return this.f4262b;
    }

    @Override // v7.InterfaceC3351c
    public void resumeWith(java.lang.Object obj) {
        this.f4261a.resumeWith(obj);
    }
}
