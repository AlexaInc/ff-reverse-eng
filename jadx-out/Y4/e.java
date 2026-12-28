package Y4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {
    public static java.lang.Object a(java.util.concurrent.Future future) {
        java.lang.Object obj;
        boolean z9 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (java.lang.InterruptedException unused) {
                z9 = true;
            } catch (java.lang.Throwable th) {
                if (z9) {
                    java.lang.Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z9) {
            java.lang.Thread.currentThread().interrupt();
        }
        return obj;
    }
}
