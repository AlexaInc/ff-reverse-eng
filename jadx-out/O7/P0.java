package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class P0 extends O7.E {

    /* renamed from: c, reason: collision with root package name */
    public static final O7.P0 f3105c = new O7.P0();

    private P0() {
    }

    @Override // O7.E
    public void o(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable) {
        O7.T0 t02 = (O7.T0) coroutineContext.b(O7.T0.f3109c);
        if (t02 == null) {
            throw new java.lang.UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        t02.f3110b = true;
    }

    @Override // O7.E
    public boolean t(kotlin.coroutines.CoroutineContext coroutineContext) {
        return false;
    }

    @Override // O7.E
    public java.lang.String toString() {
        return "Dispatchers.Unconfined";
    }
}
