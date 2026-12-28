package X4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f extends X4.b {
    public static boolean a(java.lang.Object obj, java.lang.Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(java.lang.Object... objArr) {
        return java.util.Arrays.hashCode(objArr);
    }
}
