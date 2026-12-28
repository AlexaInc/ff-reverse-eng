package b5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class i {
    public static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new java.lang.IllegalArgumentException("The key length in bytes must be 32.");
        }
        long c9 = c(bArr, 0, 0) & 67108863;
        int i9 = 3;
        int i10 = 2;
        long c10 = c(bArr, 3, 2) & 67108611;
        long c11 = c(bArr, 6, 4) & 67092735;
        long c12 = c(bArr, 9, 6) & 66076671;
        long c13 = c(bArr, 12, 8) & 1048575;
        long j9 = c10 * 5;
        long j10 = c11 * 5;
        long j11 = c12 * 5;
        long j12 = c13 * 5;
        byte[] bArr3 = new byte[17];
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        int i11 = 0;
        while (i11 < bArr2.length) {
            b(bArr3, bArr2, i11);
            long c14 = j17 + c(bArr3, 0, 0);
            long c15 = j13 + c(bArr3, i9, i10);
            long c16 = j14 + c(bArr3, 6, 4);
            long c17 = j15 + c(bArr3, 9, 6);
            long j18 = c10;
            long c18 = j16 + (c(bArr3, 12, 8) | (bArr3[16] << 24));
            long j19 = (c14 * c9) + (c15 * j12) + (c16 * j11) + (c17 * j10) + (c18 * j9);
            long j20 = (c14 * j18) + (c15 * c9) + (c16 * j12) + (c17 * j11) + (c18 * j10);
            long j21 = (c14 * c11) + (c15 * j18) + (c16 * c9) + (c17 * j12) + (c18 * j11);
            long j22 = (c14 * c12) + (c15 * c11) + (c16 * j18) + (c17 * c9) + (c18 * j12);
            long j23 = (c14 * c13) + (c15 * c12) + (c16 * c11) + (c17 * j18) + (c18 * c9);
            long j24 = j20 + (j19 >> 26);
            long j25 = j21 + (j24 >> 26);
            j14 = j25 & 67108863;
            long j26 = j22 + (j25 >> 26);
            j15 = j26 & 67108863;
            long j27 = j23 + (j26 >> 26);
            j16 = j27 & 67108863;
            long j28 = (j19 & 67108863) + ((j27 >> 26) * 5);
            j17 = j28 & 67108863;
            j13 = (j24 & 67108863) + (j28 >> 26);
            i11 += 16;
            c10 = j18;
            i9 = 3;
            i10 = 2;
        }
        long j29 = j14 + (j13 >> 26);
        long j30 = j29 & 67108863;
        long j31 = j15 + (j29 >> 26);
        long j32 = j31 & 67108863;
        long j33 = j16 + (j31 >> 26);
        long j34 = j33 & 67108863;
        long j35 = j17 + ((j33 >> 26) * 5);
        long j36 = j35 & 67108863;
        long j37 = (j13 & 67108863) + (j35 >> 26);
        long j38 = j36 + 5;
        long j39 = j38 & 67108863;
        long j40 = (j38 >> 26) + j37;
        long j41 = j30 + (j40 >> 26);
        long j42 = j32 + (j41 >> 26);
        long j43 = j42 & 67108863;
        long j44 = (j34 + (j42 >> 26)) - 67108864;
        long j45 = j44 >> 63;
        long j46 = j36 & j45;
        long j47 = j37 & j45;
        long j48 = j30 & j45;
        long j49 = j32 & j45;
        long j50 = j34 & j45;
        long j51 = ~j45;
        long j52 = (j40 & 67108863 & j51) | j47;
        long j53 = (j41 & 67108863 & j51) | j48;
        long j54 = (j43 & j51) | j49;
        long j55 = j50 | (j44 & j51);
        long j56 = (j46 | (j39 & j51) | (j52 << 26)) & 4294967295L;
        long j57 = ((j52 >> 6) | (j53 << 20)) & 4294967295L;
        long j58 = ((j53 >> 12) | (j54 << 14)) & 4294967295L;
        long j59 = ((j54 >> 18) | (j55 << 8)) & 4294967295L;
        long d9 = j56 + d(bArr, 16);
        long j60 = d9 & 4294967295L;
        long d10 = j57 + d(bArr, 20) + (d9 >> 32);
        long j61 = d10 & 4294967295L;
        long d11 = j58 + d(bArr, 24) + (d10 >> 32);
        long j62 = d11 & 4294967295L;
        long d12 = (j59 + d(bArr, 28) + (d11 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        e(bArr4, j60, 0);
        e(bArr4, j61, 4);
        e(bArr4, j62, 8);
        e(bArr4, d12, 12);
        return bArr4;
    }

    private static void b(byte[] bArr, byte[] bArr2, int i9) {
        int min = java.lang.Math.min(16, bArr2.length - i9);
        java.lang.System.arraycopy(bArr2, i9, bArr, 0, min);
        bArr[min] = 1;
        if (min != 16) {
            java.util.Arrays.fill(bArr, min + 1, bArr.length, (byte) 0);
        }
    }

    private static long c(byte[] bArr, int i9, int i10) {
        return (d(bArr, i9) >> i10) & 67108863;
    }

    private static long d(byte[] bArr, int i9) {
        return (((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16)) & 4294967295L;
    }

    private static void e(byte[] bArr, long j9, int i9) {
        int i10 = 0;
        while (i10 < 4) {
            bArr[i9 + i10] = (byte) (255 & j9);
            i10++;
            j9 >>= 8;
        }
    }

    public static void f(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (!m5.AbstractC2953f.b(a(bArr, bArr2), bArr3)) {
            throw new java.security.GeneralSecurityException("invalid MAC");
        }
    }
}
