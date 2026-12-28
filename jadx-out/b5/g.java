package b5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class g extends b5.AbstractC0904d {
    public g(byte[] bArr, int i9) {
        super(bArr, i9);
    }

    static int[] g(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        b5.AbstractC0901a.c(iArr3, iArr);
        iArr3[12] = iArr2[0];
        iArr3[13] = iArr2[1];
        iArr3[14] = iArr2[2];
        iArr3[15] = iArr2[3];
        b5.AbstractC0901a.d(iArr3);
        iArr3[4] = iArr3[12];
        iArr3[5] = iArr3[13];
        iArr3[6] = iArr3[14];
        iArr3[7] = iArr3[15];
        return java.util.Arrays.copyOf(iArr3, 8);
    }

    @Override // b5.AbstractC0904d
    int[] b(int[] iArr, int i9) {
        if (iArr.length != e() / 4) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", java.lang.Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        b5.AbstractC0901a.c(iArr2, g(this.f12039a, iArr));
        iArr2[12] = i9;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
        return iArr2;
    }

    @Override // b5.AbstractC0904d
    public /* bridge */ /* synthetic */ byte[] c(byte[] bArr, java.nio.ByteBuffer byteBuffer) {
        return super.c(bArr, byteBuffer);
    }

    @Override // b5.AbstractC0904d
    public /* bridge */ /* synthetic */ void d(java.nio.ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        super.d(byteBuffer, bArr, bArr2);
    }

    @Override // b5.AbstractC0904d
    int e() {
        return 24;
    }
}
