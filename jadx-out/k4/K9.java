package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class K9 {

    /* renamed from: a, reason: collision with root package name */
    private static k4.K9 f26446a;

    private K9() {
    }

    public static synchronized k4.K9 a() {
        k4.K9 k9;
        synchronized (k4.K9.class) {
            try {
                if (f26446a == null) {
                    f26446a = new k4.K9();
                }
                k9 = f26446a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return k9;
    }
}
