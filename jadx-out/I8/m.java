package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class m {
    public static int A(int i9, int[] iArr, int i10, int i11, int i12, int[] iArr2, int i13) {
        while (true) {
            i9--;
            if (i9 < 0) {
                return i12 << (-i11);
            }
            int i14 = iArr[i10 + i9];
            iArr2[i13 + i9] = (i12 << (-i11)) | (i14 >>> i11);
            i12 = i14;
        }
    }

    public static int B(int i9, int[] iArr, int i10) {
        while (true) {
            i9--;
            if (i9 < 0) {
                return i10;
            }
            int i11 = iArr[i9];
            iArr[i9] = i10;
            i10 = i11;
        }
    }

    public static int C(int i9, int[] iArr, int i10, int i11, int[] iArr2, int i12) {
        int i13 = 0;
        while (i13 < i9) {
            int i14 = iArr[i10 + i13];
            iArr2[i12 + i13] = (i11 >>> 31) | (i14 << 1);
            i13++;
            i11 = i14;
        }
        return i11 >>> 31;
    }

    public static int D(int i9, int[] iArr, int i10, int[] iArr2) {
        int i11 = 0;
        while (i11 < i9) {
            int i12 = iArr[i11];
            iArr2[i11] = (i10 >>> 31) | (i12 << 1);
            i11++;
            i10 = i12;
        }
        return i10 >>> 31;
    }

    public static long E(int i9, long[] jArr, int i10, long j9, long[] jArr2, int i11) {
        int i12 = 0;
        while (i12 < i9) {
            long j10 = jArr[i10 + i12];
            jArr2[i11 + i12] = (j9 >>> 63) | (j10 << 1);
            i12++;
            j9 = j10;
        }
        return j9 >>> 63;
    }

    public static int F(int i9, int[] iArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i9) {
            int i13 = iArr[i12];
            iArr[i12] = (i11 >>> (-i10)) | (i13 << i10);
            i12++;
            i11 = i13;
        }
        return i11 >>> (-i10);
    }

    public static int G(int i9, int[] iArr, int i10, int i11, int[] iArr2) {
        int i12 = 0;
        while (i12 < i9) {
            int i13 = iArr[i12];
            iArr2[i12] = (i11 >>> (-i10)) | (i13 << i10);
            i12++;
            i11 = i13;
        }
        return i11 >>> (-i10);
    }

    public static long H(int i9, long[] jArr, int i10, int i11, long j9) {
        int i12 = 0;
        while (i12 < i9) {
            int i13 = i10 + i12;
            long j10 = jArr[i13];
            jArr[i13] = (j9 >>> (-i11)) | (j10 << i11);
            i12++;
            j9 = j10;
        }
        return j9 >>> (-i11);
    }

    public static long I(int i9, long[] jArr, int i10, int i11, long j9, long[] jArr2, int i12) {
        int i13 = 0;
        while (i13 < i9) {
            long j10 = jArr[i10 + i13];
            jArr2[i12 + i13] = (j9 >>> (-i11)) | (j10 << i11);
            i13++;
            j9 = j10;
        }
        return j9 >>> (-i11);
    }

    public static int J(int i9, int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            long j10 = j9 + ((iArr[i10] & 4294967295L) - (4294967295L & iArr2[i10]));
            iArr3[i10] = (int) j10;
            j9 = j10 >> 32;
        }
        return (int) j9;
    }

    public static int K(int i9, int i10, int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) - (i10 & 4294967295L);
        iArr[0] = (int) j9;
        long j10 = (j9 >> 32) + ((4294967295L & iArr[1]) - 1);
        iArr[1] = (int) j10;
        if ((j10 >> 32) == 0) {
            return 0;
        }
        return l(i9, iArr, 2);
    }

    public static int L(int i9, int[] iArr, int i10, int[] iArr2, int i11) {
        long j9 = 0;
        for (int i12 = 0; i12 < i9; i12++) {
            long j10 = j9 + ((iArr2[r3] & 4294967295L) - (4294967295L & iArr[i10 + i12]));
            iArr2[i11 + i12] = (int) j10;
            j9 = j10 >> 32;
        }
        return (int) j9;
    }

    public static int M(int i9, int[] iArr, int[] iArr2) {
        long j9 = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            long j10 = j9 + ((iArr2[i10] & 4294967295L) - (4294967295L & iArr[i10]));
            iArr2[i10] = (int) j10;
            j9 = j10 >> 32;
        }
        return (int) j9;
    }

    public static int N(int i9, int i10, int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) - (4294967295L & i10);
        iArr[0] = (int) j9;
        if ((j9 >> 32) == 0) {
            return 0;
        }
        return l(i9, iArr, 1);
    }

    public static java.math.BigInteger O(int i9, int[] iArr) {
        byte[] bArr = new byte[i9 << 2];
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                J8.d.a(i11, bArr, ((i9 - 1) - i10) << 2);
            }
        }
        return new java.math.BigInteger(1, bArr);
    }

    public static void P(int i9, int[] iArr) {
        for (int i10 = 0; i10 < i9; i10++) {
            iArr[i10] = 0;
        }
    }

    public static int a(int i9, int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            long j10 = j9 + (iArr[i10] & 4294967295L) + (4294967295L & iArr2[i10]);
            iArr3[i10] = (int) j10;
            j9 = j10 >>> 32;
        }
        return (int) j9;
    }

    public static int b(int i9, int i10, int[] iArr) {
        long j9 = (iArr[0] & 4294967295L) + (i10 & 4294967295L);
        iArr[0] = (int) j9;
        long j10 = (j9 >>> 32) + (4294967295L & iArr[1]) + 1;
        iArr[1] = (int) j10;
        if ((j10 >>> 32) == 0) {
            return 0;
        }
        return s(i9, iArr, 2);
    }

    public static int c(int i9, int[] iArr, int[] iArr2, int[] iArr3) {
        long j9 = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            long j10 = j9 + (iArr[i10] & 4294967295L) + (iArr2[i10] & 4294967295L) + (4294967295L & iArr3[i10]);
            iArr3[i10] = (int) j10;
            j9 = j10 >>> 32;
        }
        return (int) j9;
    }

    public static int d(int i9, int[] iArr, int i10, int[] iArr2, int i11) {
        long j9 = 0;
        for (int i12 = 0; i12 < i9; i12++) {
            long j10 = j9 + (iArr[i10 + i12] & 4294967295L) + (4294967295L & iArr2[r7]);
            iArr2[i11 + i12] = (int) j10;
            j9 = j10 >>> 32;
        }
        return (int) j9;
    }

    public static int e(int i9, int[] iArr, int[] iArr2) {
        long j9 = 0;
        for (int i10 = 0; i10 < i9; i10++) {
            long j10 = j9 + (iArr[i10] & 4294967295L) + (4294967295L & iArr2[i10]);
            iArr2[i10] = (int) j10;
            j9 = j10 >>> 32;
        }
        return (int) j9;
    }

    public static int f(int i9, int i10, int[] iArr, int i11) {
        long j9 = (i10 & 4294967295L) + (4294967295L & iArr[i11]);
        iArr[i11] = (int) j9;
        if ((j9 >>> 32) == 0) {
            return 0;
        }
        return s(i9, iArr, i11 + 1);
    }

    public static int g(int i9, int i10, int[] iArr) {
        long j9 = (i10 & 4294967295L) + (4294967295L & iArr[0]);
        iArr[0] = (int) j9;
        if ((j9 >>> 32) == 0) {
            return 0;
        }
        return s(i9, iArr, 1);
    }

    public static int[] h(int i9, int[] iArr) {
        int[] iArr2 = new int[i9];
        java.lang.System.arraycopy(iArr, 0, iArr2, 0, i9);
        return iArr2;
    }

    public static int[] i(int i9) {
        return new int[i9];
    }

    public static long[] j(int i9) {
        return new long[i9];
    }

    public static int k(int i9, int[] iArr) {
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = iArr[i10] - 1;
            iArr[i10] = i11;
            if (i11 != -1) {
                return 0;
            }
        }
        return -1;
    }

    public static int l(int i9, int[] iArr, int i10) {
        while (i10 < i9) {
            int i11 = iArr[i10] - 1;
            iArr[i10] = i11;
            if (i11 != -1) {
                return 0;
            }
            i10++;
        }
        return -1;
    }

    public static boolean m(int i9, int[] iArr, int[] iArr2) {
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] n(int i9, java.math.BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i9) {
            throw new java.lang.IllegalArgumentException();
        }
        int[] i10 = i((i9 + 31) >> 5);
        int i11 = 0;
        while (bigInteger.signum() != 0) {
            i10[i11] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
            i11++;
        }
        return i10;
    }

    public static int o(int[] iArr, int i9) {
        int i10;
        if (i9 == 0) {
            i10 = iArr[0];
        } else {
            int i11 = i9 >> 5;
            if (i11 < 0 || i11 >= iArr.length) {
                return 0;
            }
            i10 = iArr[i11] >>> (i9 & 31);
        }
        return i10 & 1;
    }

    public static boolean p(int i9, int[] iArr, int[] iArr2) {
        for (int i10 = i9 - 1; i10 >= 0; i10--) {
            int i11 = iArr[i10] ^ Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE ^ iArr2[i10];
            if (i11 < i12) {
                return false;
            }
            if (i11 > i12) {
                return true;
            }
        }
        return true;
    }

    public static int q(int i9, int[] iArr) {
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = iArr[i10] + 1;
            iArr[i10] = i11;
            if (i11 != 0) {
                return 0;
            }
        }
        return 1;
    }

    public static int r(int i9, int[] iArr, int[] iArr2) {
        int i10 = 0;
        while (i10 < i9) {
            int i11 = iArr[i10] + 1;
            iArr2[i10] = i11;
            i10++;
            if (i11 != 0) {
                while (i10 < i9) {
                    iArr2[i10] = iArr[i10];
                    i10++;
                }
                return 0;
            }
        }
        return 1;
    }

    public static int s(int i9, int[] iArr, int i10) {
        while (i10 < i9) {
            int i11 = iArr[i10] + 1;
            iArr[i10] = i11;
            if (i11 != 0) {
                return 0;
            }
            i10++;
        }
        return 1;
    }

    public static int t(int i9, int[] iArr, int i10, int i11) {
        while (i11 < i9) {
            int i12 = i10 + i11;
            int i13 = iArr[i12] + 1;
            iArr[i12] = i13;
            if (i13 != 0) {
                return 0;
            }
            i11++;
        }
        return 1;
    }

    public static boolean u(int i9, int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < i9; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean v(int i9, int[] iArr) {
        for (int i10 = 0; i10 < i9; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int w(int i9, int i10, int[] iArr, int i11, int[] iArr2, int[] iArr3, int i12) {
        long j9 = i10 & 4294967295L;
        long j10 = i11 & 4294967295L;
        long j11 = 0;
        int i13 = 0;
        do {
            long j12 = j11 + ((iArr[i13] & 4294967295L) * j9) + ((iArr2[i13] & 4294967295L) * j10) + (iArr3[r10] & 4294967295L);
            iArr3[i12 + i13] = (int) j12;
            j11 = j12 >>> 32;
            i13++;
        } while (i13 < i9);
        return (int) j11;
    }

    public static int x(int i9, int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        long j9 = i10 & 4294967295L;
        long j10 = 0;
        int i13 = 0;
        do {
            long j11 = j10 + ((iArr[i11 + i13] & 4294967295L) * j9) + (iArr2[r8] & 4294967295L);
            iArr2[i12 + i13] = (int) j11;
            j10 = j11 >>> 32;
            i13++;
        } while (i13 < i9);
        return (int) j10;
    }

    public static int y(int i9, int[] iArr, int i10) {
        while (true) {
            i9--;
            if (i9 < 0) {
                return i10 << 31;
            }
            int i11 = iArr[i9];
            iArr[i9] = (i10 << 31) | (i11 >>> 1);
            i10 = i11;
        }
    }

    public static int z(int i9, int[] iArr, int i10, int i11) {
        while (true) {
            i9--;
            if (i9 < 0) {
                return i11 << (-i10);
            }
            int i12 = iArr[i9];
            iArr[i9] = (i11 << (-i10)) | (i12 >>> i10);
            i11 = i12;
        }
    }
}
