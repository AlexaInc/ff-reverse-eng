package l4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class K5 {

    /* renamed from: a, reason: collision with root package name */
    private static l4.K5 f27910a;

    private K5() {
    }

    public static synchronized l4.K5 a() {
        l4.K5 k52;
        synchronized (l4.K5.class) {
            try {
                if (f27910a == null) {
                    f27910a = new l4.K5();
                }
                k52 = f27910a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return k52;
    }

    public static final boolean b() {
        return l4.J5.a("mlkit-dev-profiling");
    }
}
