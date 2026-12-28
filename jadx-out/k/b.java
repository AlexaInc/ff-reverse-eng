package k;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class b {
    public static /* synthetic */ boolean a(java.util.concurrent.atomic.AtomicReference atomicReference, java.lang.Object obj, java.lang.Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
