package P0;

/* renamed from: P0.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0567f {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f3248a;

    static {
        java.lang.String i9 = P0.AbstractC0581u.i("Data");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "tagWithPrefix(\"Data\")");
        f3248a = i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean[] h(boolean[] zArr) {
        int length = zArr.length;
        java.lang.Boolean[] boolArr = new java.lang.Boolean[length];
        for (int i9 = 0; i9 < length; i9++) {
            boolArr[i9] = java.lang.Boolean.valueOf(zArr[i9]);
        }
        return boolArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Byte[] i(byte[] bArr) {
        int length = bArr.length;
        java.lang.Byte[] bArr2 = new java.lang.Byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            bArr2[i9] = java.lang.Byte.valueOf(bArr[i9]);
        }
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Double[] j(double[] dArr) {
        int length = dArr.length;
        java.lang.Double[] dArr2 = new java.lang.Double[length];
        for (int i9 = 0; i9 < length; i9++) {
            dArr2[i9] = java.lang.Double.valueOf(dArr[i9]);
        }
        return dArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Float[] k(float[] fArr) {
        int length = fArr.length;
        java.lang.Float[] fArr2 = new java.lang.Float[length];
        for (int i9 = 0; i9 < length; i9++) {
            fArr2[i9] = java.lang.Float.valueOf(fArr[i9]);
        }
        return fArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Integer[] l(int[] iArr) {
        int length = iArr.length;
        java.lang.Integer[] numArr = new java.lang.Integer[length];
        for (int i9 = 0; i9 < length; i9++) {
            numArr[i9] = java.lang.Integer.valueOf(iArr[i9]);
        }
        return numArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Long[] m(long[] jArr) {
        int length = jArr.length;
        java.lang.Long[] lArr = new java.lang.Long[length];
        for (int i9 = 0; i9 < length; i9++) {
            lArr[i9] = java.lang.Long.valueOf(jArr[i9]);
        }
        return lArr;
    }
}
