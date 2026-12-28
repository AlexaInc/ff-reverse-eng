package l4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class G5 {

    /* renamed from: a, reason: collision with root package name */
    private static F5 f21026a;

    public static synchronized C2151x5 a(AbstractC2116s5 abstractC2116s5) {
        C2151x5 c2151x5;
        synchronized (G5.class) {
            try {
                if (f21026a == null) {
                    f21026a = new F5(null);
                }
                c2151x5 = (C2151x5) f21026a.b(abstractC2116s5);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2151x5;
    }

    public static synchronized C2151x5 b(String str) {
        C2151x5 a5;
        synchronized (G5.class) {
            a5 = a(AbstractC2116s5.d("vision-common").c());
        }
        return a5;
    }
}
