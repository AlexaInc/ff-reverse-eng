package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class Z {
    static int a(java.lang.Object obj) {
        return (int) (java.lang.Integer.rotateLeft((int) ((obj == null ? 0 : obj.hashCode()) * (-862048943)), 15) * 461845907);
    }
}
