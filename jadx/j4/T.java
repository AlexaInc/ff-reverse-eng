package j4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    private static T f19511a;

    private T() {
    }

    public static synchronized T a() {
        T t5;
        synchronized (T.class) {
            try {
                if (f19511a == null) {
                    f19511a = new T();
                }
                t5 = f19511a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t5;
    }

    public static void b() {
        S.a();
    }
}
