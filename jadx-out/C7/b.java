package C7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {
    public static final void a(java.io.Closeable closeable, java.lang.Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (java.lang.Throwable th2) {
                s7.AbstractC3228a.a(th, th2);
            }
        }
    }
}
