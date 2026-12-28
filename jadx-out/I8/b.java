package I8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {
    private static int a(int i9) {
        int i10 = 0;
        while ((i9 & 1) == 0) {
            i9 >>>= 1;
            i10++;
        }
        return i10;
    }

    private static void b(int[] iArr, int i9, int[] iArr2, int[] iArr3) {
        if (i9 < 0) {
            I8.m.a(iArr.length, iArr2, iArr, iArr3);
        } else {
            java.lang.System.arraycopy(iArr2, 0, iArr3, 0, iArr.length);
        }
    }

    private static int c(int[] iArr, int[] iArr2, int i9, int[] iArr3, int i10) {
        int i11;
        int length = iArr.length;
        int i12 = 0;
        while (true) {
            i11 = iArr2[0];
            if (i11 != 0) {
                break;
            }
            I8.m.B(i9, iArr2, 0);
            i12 += 32;
        }
        int a9 = a(i11);
        if (a9 > 0) {
            I8.m.z(i9, iArr2, a9, 0);
            i12 += a9;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if ((iArr3[0] & 1) != 0) {
                i10 += i10 < 0 ? I8.m.e(length, iArr, iArr3) : I8.m.M(length, iArr, iArr3);
            }
            I8.m.y(length, iArr3, i10);
        }
        return i10;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        if (I8.m.v(length, iArr2)) {
            throw new java.lang.IllegalArgumentException("'x' cannot be 0");
        }
        int i9 = 0;
        if (I8.m.u(length, iArr2)) {
            java.lang.System.arraycopy(iArr2, 0, iArr3, 0, length);
            return;
        }
        int[] h9 = I8.m.h(length, iArr2);
        int[] i10 = I8.m.i(length);
        i10[0] = 1;
        int c9 = (1 & h9[0]) == 0 ? c(iArr, h9, length, i10, 0) : 0;
        if (I8.m.u(length, h9)) {
            b(iArr, c9, i10, iArr3);
            return;
        }
        int[] h10 = I8.m.h(length, iArr);
        int[] i11 = I8.m.i(length);
        int i12 = length;
        while (true) {
            int i13 = i12 - 1;
            if (h9[i13] == 0 && h10[i13] == 0) {
                i12--;
            } else if (I8.m.p(i12, h9, h10)) {
                I8.m.M(i12, h10, h9);
                c9 = c(iArr, h9, i12, i10, c9 + (I8.m.M(length, i11, i10) - i9));
                if (I8.m.u(i12, h9)) {
                    b(iArr, c9, i10, iArr3);
                    return;
                }
            } else {
                I8.m.M(i12, h9, h10);
                i9 = c(iArr, h10, i12, i11, i9 + (I8.m.M(length, i10, i11) - c9));
                if (I8.m.u(i12, h10)) {
                    b(iArr, i9, i11, iArr3);
                    return;
                }
            }
        }
    }

    public static int[] e(int[] iArr) {
        int length = iArr.length;
        java.util.Random random = new java.util.Random();
        int[] i9 = I8.m.i(length);
        int i10 = length - 1;
        int i11 = iArr[i10];
        int i12 = i11 | (i11 >>> 1);
        int i13 = i12 | (i12 >>> 2);
        int i14 = i13 | (i13 >>> 4);
        int i15 = i14 | (i14 >>> 8);
        int i16 = i15 | (i15 >>> 16);
        do {
            for (int i17 = 0; i17 != length; i17++) {
                i9[i17] = random.nextInt();
            }
            i9[i10] = i9[i10] & i16;
        } while (I8.m.p(length, i9, iArr));
        return i9;
    }
}
