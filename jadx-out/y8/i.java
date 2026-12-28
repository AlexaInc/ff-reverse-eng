package y8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class i {
    public int a(C8.d dVar) {
        return (dVar.e() + 7) / 8;
    }

    public byte[] b(java.math.BigInteger bigInteger, int i9) {
        byte[] byteArray = bigInteger.toByteArray();
        if (i9 < byteArray.length) {
            byte[] bArr = new byte[i9];
            java.lang.System.arraycopy(byteArray, byteArray.length - i9, bArr, 0, i9);
            return bArr;
        }
        if (i9 <= byteArray.length) {
            return byteArray;
        }
        byte[] bArr2 = new byte[i9];
        java.lang.System.arraycopy(byteArray, 0, bArr2, i9 - byteArray.length, byteArray.length);
        return bArr2;
    }
}
