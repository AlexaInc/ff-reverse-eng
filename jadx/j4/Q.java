package j4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    private static P f19509a;

    public static synchronized C1647I a(AbstractC1643E abstractC1643E) {
        C1647I c1647i;
        synchronized (Q.class) {
            try {
                if (f19509a == null) {
                    f19509a = new P(null);
                }
                c1647i = (C1647I) f19509a.b(abstractC1643E);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1647i;
    }

    public static synchronized C1647I b(String str) {
        C1647I a5;
        synchronized (Q.class) {
            a5 = a(AbstractC1643E.d("common").c());
        }
        return a5;
    }
}
