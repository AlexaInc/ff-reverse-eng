package b5;

/* renamed from: b5.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C0903c extends b5.AbstractC0904d {
    public C0903c(byte[] bArr, int i9) {
        super(bArr, i9);
    }

    @Override // b5.AbstractC0904d
    public int[] b(int[] iArr, int i9) {
        if (iArr.length != e() / 4) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", java.lang.Integer.valueOf(iArr.length * 32)));
        }
        int[] iArr2 = new int[16];
        b5.AbstractC0901a.c(iArr2, this.f12039a);
        iArr2[12] = i9;
        java.lang.System.arraycopy(iArr, 0, iArr2, 13, iArr.length);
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
    public int e() {
        return 12;
    }
}
