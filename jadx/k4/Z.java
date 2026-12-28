package k4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class Z {
    static int a(Object obj) {
        return (int) (Integer.rotateLeft((int) ((obj == null ? 0 : obj.hashCode()) * (-862048943)), 15) * 461845907);
    }
}
