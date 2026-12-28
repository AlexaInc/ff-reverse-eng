package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    public static int a(int i9) {
        int i10 = i9 & 65535;
        int i11 = (i10 | (i10 << 8)) & 16711935;
        int i12 = (i11 | (i11 << 4)) & 252645135;
        int i13 = (i12 | (i12 << 2)) & 858993459;
        return (i13 | (i13 << 1)) & 1431655765;
    }

    public static long b(int i9) {
        int i10 = ((i9 >>> 8) ^ i9) & 65280;
        int i11 = i9 ^ (i10 ^ (i10 << 8));
        int i12 = ((i11 >>> 4) ^ i11) & 15728880;
        int i13 = i11 ^ (i12 ^ (i12 << 4));
        int i14 = ((i13 >>> 2) ^ i13) & 202116108;
        int i15 = i13 ^ (i14 ^ (i14 << 2));
        int i16 = ((i15 >>> 1) ^ i15) & 572662306;
        return (((r6 >>> 1) & 1431655765) << 32) | (1431655765 & (i15 ^ (i16 ^ (i16 << 1))));
    }

    public static void c(long j9, long[] jArr, int i9) {
        long j10 = ((j9 >>> 16) ^ j9) & 4294901760L;
        long j11 = j9 ^ (j10 ^ (j10 << 16));
        long j12 = ((j11 >>> 8) ^ j11) & 280375465148160L;
        long j13 = j11 ^ (j12 ^ (j12 << 8));
        long j14 = ((j13 >>> 4) ^ j13) & 67555025218437360L;
        long j15 = j13 ^ (j14 ^ (j14 << 4));
        long j16 = ((j15 >>> 2) ^ j15) & 868082074056920076L;
        long j17 = j15 ^ (j16 ^ (j16 << 2));
        long j18 = ((j17 >>> 1) ^ j17) & 2459565876494606882L;
        long j19 = j17 ^ (j18 ^ (j18 << 1));
        jArr[i9] = j19 & 6148914691236517205L;
        jArr[i9 + 1] = (j19 >>> 1) & 6148914691236517205L;
    }

    public static int d(int i9) {
        int i10 = i9 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        int i11 = (i10 | (i10 << 4)) & 3855;
        int i12 = (i11 | (i11 << 2)) & 13107;
        return (i12 | (i12 << 1)) & 21845;
    }

    public static long e(long j9) {
        long j10 = ((j9 >>> 1) ^ j9) & 2459565876494606882L;
        long j11 = j9 ^ (j10 ^ (j10 << 1));
        long j12 = ((j11 >>> 2) ^ j11) & 868082074056920076L;
        long j13 = j11 ^ (j12 ^ (j12 << 2));
        long j14 = ((j13 >>> 4) ^ j13) & 67555025218437360L;
        long j15 = j13 ^ (j14 ^ (j14 << 4));
        long j16 = ((j15 >>> 8) ^ j15) & 280375465148160L;
        long j17 = j15 ^ (j16 ^ (j16 << 8));
        long j18 = ((j17 >>> 16) ^ j17) & 4294901760L;
        return j17 ^ (j18 ^ (j18 << 16));
    }
}
