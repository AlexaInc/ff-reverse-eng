package b5;

/* renamed from: b5.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class AbstractC0904d {

    /* renamed from: a, reason: collision with root package name */
    int[] f12039a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12040b;

    public AbstractC0904d(byte[] bArr, int i9) {
        if (bArr.length != 32) {
            throw new java.security.InvalidKeyException("The key length in bytes must be 32.");
        }
        this.f12039a = b5.AbstractC0901a.e(bArr);
        this.f12040b = i9;
    }

    private void f(byte[] bArr, java.nio.ByteBuffer byteBuffer, java.nio.ByteBuffer byteBuffer2) {
        if (bArr.length != e()) {
            throw new java.security.GeneralSecurityException("The nonce length (in bytes) must be " + e());
        }
        int remaining = byteBuffer2.remaining();
        int i9 = remaining / 64;
        int i10 = i9 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            java.nio.ByteBuffer a9 = a(bArr, this.f12040b + i11);
            if (i11 == i9) {
                m5.AbstractC2953f.c(byteBuffer, byteBuffer2, a9, remaining % 64);
            } else {
                m5.AbstractC2953f.c(byteBuffer, byteBuffer2, a9, 64);
            }
        }
    }

    java.nio.ByteBuffer a(byte[] bArr, int i9) {
        int[] b9 = b(b5.AbstractC0901a.e(bArr), i9);
        int[] iArr = (int[]) b9.clone();
        b5.AbstractC0901a.d(iArr);
        for (int i10 = 0; i10 < b9.length; i10++) {
            b9[i10] = b9[i10] + iArr[i10];
        }
        java.nio.ByteBuffer order = java.nio.ByteBuffer.allocate(64).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(b9, 0, 16);
        return order;
    }

    abstract int[] b(int[] iArr, int i9);

    public byte[] c(byte[] bArr, java.nio.ByteBuffer byteBuffer) {
        java.nio.ByteBuffer allocate = java.nio.ByteBuffer.allocate(byteBuffer.remaining());
        f(bArr, allocate, byteBuffer);
        return allocate.array();
    }

    public void d(java.nio.ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() < bArr2.length) {
            throw new java.lang.IllegalArgumentException("Given ByteBuffer output is too small");
        }
        f(bArr, byteBuffer, java.nio.ByteBuffer.wrap(bArr2));
    }

    abstract int e();
}
