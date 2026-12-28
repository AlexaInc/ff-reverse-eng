package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class L {
    static int a(int i9, java.lang.String str) {
        if (i9 >= 0) {
            return i9;
        }
        throw new java.lang.IllegalArgumentException(str + " cannot be negative but was: " + i9);
    }

    static void b(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == null) {
            throw new java.lang.NullPointerException("null key in entry: null=".concat(java.lang.String.valueOf(obj2)));
        }
        if (obj2 != null) {
            return;
        }
        throw new java.lang.NullPointerException("null value in entry: " + obj.toString() + "=null");
    }
}
