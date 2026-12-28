package l4;

/* renamed from: l4.j3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC2785j3 {
    static void a(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == null) {
            j$.util.Objects.toString(obj2);
            throw new java.lang.NullPointerException("null key in entry: null=".concat(java.lang.String.valueOf(obj2)));
        }
        if (obj2 != null) {
            return;
        }
        throw new java.lang.NullPointerException("null value in entry: " + obj + "=null");
    }
}
