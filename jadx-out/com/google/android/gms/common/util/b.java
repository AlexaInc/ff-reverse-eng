package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {
    public static boolean a(int[] iArr, int i9) {
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == i9) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(java.lang.Object[] objArr, java.lang.Object obj) {
        int length = objArr != null ? objArr.length : 0;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                break;
            }
            if (!z3.AbstractC3517i.a(objArr[i9], obj)) {
                i9++;
            } else if (i9 >= 0) {
                return true;
            }
        }
        return false;
    }

    public static void c(java.lang.StringBuilder sb, double[] dArr) {
        int length = dArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            sb.append(dArr[i9]);
        }
    }

    public static void d(java.lang.StringBuilder sb, float[] fArr) {
        int length = fArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            sb.append(fArr[i9]);
        }
    }

    public static void e(java.lang.StringBuilder sb, int[] iArr) {
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            sb.append(iArr[i9]);
        }
    }

    public static void f(java.lang.StringBuilder sb, long[] jArr) {
        int length = jArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            sb.append(jArr[i9]);
        }
    }

    public static void g(java.lang.StringBuilder sb, java.lang.Object[] objArr) {
        int length = objArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            sb.append(objArr[i9]);
        }
    }

    public static void h(java.lang.StringBuilder sb, boolean[] zArr) {
        int length = zArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            sb.append(zArr[i9]);
        }
    }

    public static void i(java.lang.StringBuilder sb, java.lang.String[] strArr) {
        int length = strArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 != 0) {
                sb.append(",");
            }
            sb.append("\"");
            sb.append(strArr[i9]);
            sb.append("\"");
        }
    }
}
