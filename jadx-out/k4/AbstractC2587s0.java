package k4;

/* renamed from: k4.s0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2587s0 {
    static java.lang.Object a(java.util.Map map, java.lang.Object obj) {
        map.getClass();
        try {
            return map.get(obj);
        } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            return null;
        }
    }

    static boolean b(java.util.Map map, java.lang.Object obj) {
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (java.lang.ClassCastException | java.lang.NullPointerException unused) {
            return false;
        }
    }
}
