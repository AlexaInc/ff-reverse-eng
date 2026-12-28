package k4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class J9 {

    /* renamed from: a, reason: collision with root package name */
    private static H9 f19848a;

    public static synchronized C1951x9 a(AbstractC1864p9 abstractC1864p9) {
        C1951x9 c1951x9;
        synchronized (J9.class) {
            try {
                if (f19848a == null) {
                    f19848a = new H9(null);
                }
                c1951x9 = (C1951x9) f19848a.b(abstractC1864p9);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1951x9;
    }

    public static synchronized C1951x9 b(String str) {
        C1951x9 a5;
        synchronized (J9.class) {
            a5 = a(AbstractC1864p9.d(str).c());
        }
        return a5;
    }
}
