package J8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class d {
    public static void a(int i9, byte[] bArr, int i10) {
        bArr[i10] = (byte) (i9 >>> 24);
        bArr[i10 + 1] = (byte) (i9 >>> 16);
        bArr[i10 + 2] = (byte) (i9 >>> 8);
        bArr[i10 + 3] = (byte) i9;
    }

    public static void b(long j9, byte[] bArr, int i9) {
        a((int) (j9 >>> 32), bArr, i9);
        a((int) (j9 & 4294967295L), bArr, i9 + 4);
    }
}
