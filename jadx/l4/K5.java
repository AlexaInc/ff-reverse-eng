package l4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K5 {

    /* renamed from: a, reason: collision with root package name */
    private static K5 f21095a;

    private K5() {
    }

    public static synchronized K5 a() {
        K5 k5;
        synchronized (K5.class) {
            try {
                if (f21095a == null) {
                    f21095a = new K5();
                }
                k5 = f21095a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return k5;
    }

    public static final boolean b() {
        return J5.a("mlkit-dev-profiling");
    }
}
