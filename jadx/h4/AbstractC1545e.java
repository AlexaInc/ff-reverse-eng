package h4;

/* renamed from: h4.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1545e {
    public static String a(int i5) {
        if (i5 == 0) {
            return "DAILY";
        }
        if (i5 == 1) {
            return "WEEKLY";
        }
        if (i5 == 2) {
            return "ALL_TIME";
        }
        throw new IllegalArgumentException("Unknown time span " + i5);
    }
}
