package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class G {
    public static final void a(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Throwable th) {
        try {
            O7.F f9 = (O7.F) coroutineContext.b(O7.F.f3086n);
            if (f9 != null) {
                f9.L(coroutineContext, th);
            } else {
                T7.AbstractC0643i.a(coroutineContext, th);
            }
        } catch (java.lang.Throwable th2) {
            T7.AbstractC0643i.a(coroutineContext, b(th, th2));
        }
    }

    public static final java.lang.Throwable b(java.lang.Throwable th, java.lang.Throwable th2) {
        if (th == th2) {
            return th;
        }
        java.lang.RuntimeException runtimeException = new java.lang.RuntimeException("Exception while trying to handle coroutine exception", th2);
        s7.AbstractC3228a.a(runtimeException, th);
        return runtimeException;
    }
}
