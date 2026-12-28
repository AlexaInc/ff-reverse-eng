package f4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class j {
    static Object[] a(Object[] objArr, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (objArr[i6] == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 9);
                sb.append("at index ");
                sb.append(i6);
                throw new NullPointerException(sb.toString());
            }
        }
        return objArr;
    }
}
