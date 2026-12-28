package T7;

/* renamed from: T7.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0643i {
    public static final void a(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Throwable th) {
        java.util.Iterator it = T7.AbstractC0642h.a().iterator();
        while (it.hasNext()) {
            try {
                ((O7.F) it.next()).L(coroutineContext, th);
            } catch (java.lang.Throwable th2) {
                T7.AbstractC0642h.b(O7.G.b(th, th2));
            }
        }
        try {
            s7.AbstractC3228a.a(th, new T7.C0644j(coroutineContext));
        } catch (java.lang.Throwable unused) {
        }
        T7.AbstractC0642h.b(th);
    }
}
