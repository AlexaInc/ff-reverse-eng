package O7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class O0 {

    /* renamed from: a, reason: collision with root package name */
    public static final O7.O0 f3103a = new O7.O0();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.ThreadLocal f3104b = T7.L.a(new T7.G("ThreadLocalEventLoop"));

    private O0() {
    }

    public final O7.AbstractC0519b0 a() {
        return (O7.AbstractC0519b0) f3104b.get();
    }

    public final O7.AbstractC0519b0 b() {
        java.lang.ThreadLocal threadLocal = f3104b;
        O7.AbstractC0519b0 abstractC0519b0 = (O7.AbstractC0519b0) threadLocal.get();
        if (abstractC0519b0 != null) {
            return abstractC0519b0;
        }
        O7.AbstractC0519b0 a9 = O7.AbstractC0525e0.a();
        threadLocal.set(a9);
        return a9;
    }

    public final void c() {
        f3104b.set(null);
    }

    public final void d(O7.AbstractC0519b0 abstractC0519b0) {
        f3104b.set(abstractC0519b0);
    }
}
