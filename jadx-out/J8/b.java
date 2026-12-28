package J8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final java.math.BigInteger f1919a = java.math.BigInteger.valueOf(0);

    public static java.math.BigInteger a(byte[] bArr, int i9, int i10) {
        if (i9 != 0 || i10 != bArr.length) {
            byte[] bArr2 = new byte[i10];
            java.lang.System.arraycopy(bArr, i9, bArr2, 0, i10);
            bArr = bArr2;
        }
        return new java.math.BigInteger(1, bArr);
    }
}
