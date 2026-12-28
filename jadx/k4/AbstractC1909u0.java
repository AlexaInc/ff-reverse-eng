package k4;

/* renamed from: k4.u0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1909u0 {
    static Object[] a(Object[] objArr, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (objArr[i6] == null) {
                throw new NullPointerException("at index " + i6);
            }
        }
        return objArr;
    }
}
