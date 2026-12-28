package L;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class g {
    public static int[] a(int[] iArr, int i9, int i10) {
        if (i9 + 1 > iArr.length) {
            int[] iArr2 = new int[c(i9)];
            java.lang.System.arraycopy(iArr, 0, iArr2, 0, i9);
            iArr = iArr2;
        }
        iArr[i9] = i10;
        return iArr;
    }

    public static java.lang.Object[] b(java.lang.Object[] objArr, int i9, java.lang.Object obj) {
        if (i9 + 1 > objArr.length) {
            java.lang.Object[] objArr2 = (java.lang.Object[]) java.lang.reflect.Array.newInstance(objArr.getClass().getComponentType(), c(i9));
            java.lang.System.arraycopy(objArr, 0, objArr2, 0, i9);
            objArr = objArr2;
        }
        objArr[i9] = obj;
        return objArr;
    }

    public static int c(int i9) {
        if (i9 <= 4) {
            return 8;
        }
        return i9 * 2;
    }
}
