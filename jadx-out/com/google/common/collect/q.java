package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class q {
    static java.lang.Object a(java.lang.Object obj, int i9) {
        if (obj != null) {
            return obj;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder(20);
        sb.append("at index ");
        sb.append(i9);
        throw new java.lang.NullPointerException(sb.toString());
    }

    static java.lang.Object[] b(java.lang.Object... objArr) {
        c(objArr, objArr.length);
        return objArr;
    }

    static java.lang.Object[] c(java.lang.Object[] objArr, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            a(objArr[i10], i10);
        }
        return objArr;
    }

    public static java.lang.Object[] d(java.lang.Object[] objArr, int i9) {
        return com.google.common.collect.s.b(objArr, i9);
    }
}
