package j4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    private static j4.P f26028a;

    public static synchronized j4.C2336I a(j4.AbstractC2332E abstractC2332E) {
        j4.C2336I c2336i;
        synchronized (j4.Q.class) {
            try {
                if (f26028a == null) {
                    f26028a = new j4.P(null);
                }
                c2336i = (j4.C2336I) f26028a.b(abstractC2332E);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c2336i;
    }

    public static synchronized j4.C2336I b(java.lang.String str) {
        j4.C2336I a9;
        synchronized (j4.Q.class) {
            a9 = a(j4.AbstractC2332E.d("common").c());
        }
        return a9;
    }
}
