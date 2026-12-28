package l4;

/* renamed from: l4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2725b {
    static int a(java.util.Set set) {
        java.util.Iterator it = set.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            java.lang.Object next = it.next();
            i9 += next != null ? next.hashCode() : 0;
        }
        return i9;
    }
}
