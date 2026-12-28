package b5;

/* renamed from: b5.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class AbstractC0901a {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f12034a = e(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});

    static void a(int[] iArr, int i9, int i10, int i11, int i12) {
        int i13 = iArr[i9] + iArr[i10];
        iArr[i9] = i13;
        int b9 = b(i13 ^ iArr[i12], 16);
        iArr[i12] = b9;
        int i14 = iArr[i11] + b9;
        iArr[i11] = i14;
        int b10 = b(iArr[i10] ^ i14, 12);
        iArr[i10] = b10;
        int i15 = iArr[i9] + b10;
        iArr[i9] = i15;
        int b11 = b(iArr[i12] ^ i15, 8);
        iArr[i12] = b11;
        int i16 = iArr[i11] + b11;
        iArr[i11] = i16;
        iArr[i10] = b(iArr[i10] ^ i16, 7);
    }

    private static int b(int i9, int i10) {
        return (i9 >>> (-i10)) | (i9 << i10);
    }

    static void c(int[] iArr, int[] iArr2) {
        int[] iArr3 = f12034a;
        java.lang.System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        java.lang.System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }

    static void d(int[] iArr) {
        for (int i9 = 0; i9 < 10; i9++) {
            a(iArr, 0, 4, 8, 12);
            a(iArr, 1, 5, 9, 13);
            a(iArr, 2, 6, 10, 14);
            a(iArr, 3, 7, 11, 15);
            a(iArr, 0, 5, 10, 15);
            a(iArr, 1, 6, 11, 12);
            a(iArr, 2, 7, 8, 13);
            a(iArr, 3, 4, 9, 14);
        }
    }

    static int[] e(byte[] bArr) {
        java.nio.IntBuffer asIntBuffer = java.nio.ByteBuffer.wrap(bArr).order(java.nio.ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[asIntBuffer.remaining()];
        asIntBuffer.get(iArr);
        return iArr;
    }
}
