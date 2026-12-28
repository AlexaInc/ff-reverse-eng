package q8;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class m {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f30427a = new byte[1024];

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f30428b = new int[1024];

    static void a(byte[] bArr, int i9, int i10) {
        int i11 = 0;
        while (i11 < i10) {
            int min = java.lang.Math.min(i11 + 1024, i10) - i11;
            java.lang.System.arraycopy(f30427a, 0, bArr, i9 + i11, min);
            i11 += min;
        }
    }

    static void b(int[] iArr, int i9, int i10) {
        int i11 = 0;
        while (i11 < i10) {
            int min = java.lang.Math.min(i11 + 1024, i10) - i11;
            java.lang.System.arraycopy(f30428b, 0, iArr, i9 + i11, min);
            i11 += min;
        }
    }
}
