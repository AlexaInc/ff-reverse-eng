package D7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    public static final void a(java.lang.AutoCloseable autoCloseable, java.lang.Throwable th) {
        if (autoCloseable != null) {
            if (th == null) {
                S.g.a(autoCloseable);
                return;
            }
            try {
                S.g.a(autoCloseable);
            } catch (java.lang.Throwable th2) {
                s7.AbstractC3228a.a(th, th2);
            }
        }
    }
}
