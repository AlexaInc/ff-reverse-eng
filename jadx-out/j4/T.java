package j4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    private static j4.T f26030a;

    private T() {
    }

    public static synchronized j4.T a() {
        j4.T t9;
        synchronized (j4.T.class) {
            try {
                if (f26030a == null) {
                    f26030a = new j4.T();
                }
                t9 = f26030a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return t9;
    }

    public static void b() {
        j4.S.a();
    }
}
