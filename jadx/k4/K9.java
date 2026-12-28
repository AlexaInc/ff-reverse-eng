package k4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K9 {

    /* renamed from: a, reason: collision with root package name */
    private static K9 f19870a;

    private K9() {
    }

    public static synchronized K9 a() {
        K9 k9;
        synchronized (K9.class) {
            try {
                if (f19870a == null) {
                    f19870a = new K9();
                }
                k9 = f19870a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return k9;
    }
}
