package h4;

/* renamed from: h4.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class AbstractC2074w {
    public static /* synthetic */ boolean a(java.util.concurrent.atomic.AtomicReference atomicReference, java.lang.Object obj, java.lang.Object obj2) {
        while (!k.b.a(atomicReference, obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
