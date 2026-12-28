package Q7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract /* synthetic */ class i {
    public static /* synthetic */ boolean a(java.util.concurrent.atomic.AtomicReferenceArray atomicReferenceArray, int i9, java.lang.Object obj, java.lang.Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i9, obj, obj2)) {
            if (atomicReferenceArray.get(i9) != obj) {
                return false;
            }
        }
        return true;
    }
}
