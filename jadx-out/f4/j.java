package f4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j {
    static java.lang.Object[] a(java.lang.Object[] objArr, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (objArr[i10] == null) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(i10).length() + 9);
                sb.append("at index ");
                sb.append(i10);
                throw new java.lang.NullPointerException(sb.toString());
            }
        }
        return objArr;
    }
}
