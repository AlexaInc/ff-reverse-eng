package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class j {
    public static long[] a() {
        return new long[7];
    }

    public static long[] b() {
        return new long[14];
    }

    public static boolean c(long[] jArr, long[] jArr2) {
        for (int i9 = 6; i9 >= 0; i9--) {
            if (jArr[i9] != jArr2[i9]) {
                return false;
            }
        }
        return true;
    }

    public static long[] d(java.math.BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 448) {
            throw new java.lang.IllegalArgumentException();
        }
        long[] a9 = a();
        int i9 = 0;
        while (bigInteger.signum() != 0) {
            a9[i9] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
            i9++;
        }
        return a9;
    }

    public static boolean e(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i9 = 1; i9 < 7; i9++) {
            if (jArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean f(long[] jArr) {
        for (int i9 = 0; i9 < 7; i9++) {
            if (jArr[i9] != 0) {
                return false;
            }
        }
        return true;
    }

    public static java.math.BigInteger g(long[] jArr) {
        byte[] bArr = new byte[56];
        for (int i9 = 0; i9 < 7; i9++) {
            long j9 = jArr[i9];
            if (j9 != 0) {
                J8.d.b(j9, bArr, (6 - i9) << 3);
            }
        }
        return new java.math.BigInteger(1, bArr);
    }
}
