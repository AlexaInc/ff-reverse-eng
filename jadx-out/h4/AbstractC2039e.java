package h4;

/* renamed from: h4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC2039e {
    public static java.lang.String a(int i9) {
        if (i9 == 0) {
            return "DAILY";
        }
        if (i9 == 1) {
            return "WEEKLY";
        }
        if (i9 == 2) {
            return "ALL_TIME";
        }
        throw new java.lang.IllegalArgumentException("Unknown time span " + i9);
    }
}
