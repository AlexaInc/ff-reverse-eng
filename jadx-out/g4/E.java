package g4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class E {
    public static int a(int i9, int i10, java.math.RoundingMode roundingMode) {
        roundingMode.getClass();
        if (i10 == 0) {
            throw new java.lang.ArithmeticException("/ by zero");
        }
        int i11 = i9 / i10;
        int i12 = i9 - (i10 * i11);
        if (i12 == 0) {
            return i11;
        }
        int i13 = ((i9 ^ i10) >> 31) | 1;
        switch (g4.D.f24121a[roundingMode.ordinal()]) {
            case 1:
                g4.F.a(false);
                return i11;
            case 2:
                return i11;
            case 3:
                if (i13 >= 0) {
                    return i11;
                }
                break;
            case 4:
                break;
            case 5:
                if (i13 <= 0) {
                    return i11;
                }
                break;
            case 6:
            case 7:
            case 8:
                int abs = java.lang.Math.abs(i12);
                int abs2 = abs - (java.lang.Math.abs(i10) - abs);
                if (abs2 == 0) {
                    if (roundingMode != java.math.RoundingMode.HALF_UP) {
                        if ((i11 & 1 & (roundingMode != java.math.RoundingMode.HALF_EVEN ? 0 : 1)) == 0) {
                            return i11;
                        }
                    }
                } else if (abs2 <= 0) {
                    return i11;
                }
                break;
            default:
                throw new java.lang.AssertionError();
        }
        return i11 + i13;
    }

    public static int b(int i9, java.math.RoundingMode roundingMode) {
        if (i9 <= 0) {
            throw new java.lang.IllegalArgumentException("x (0) must be > 0");
        }
        switch (g4.D.f24121a[roundingMode.ordinal()]) {
            case 1:
                g4.F.a(((i9 + (-1)) & i9) == 0);
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - java.lang.Integer.numberOfLeadingZeros(i9 - 1);
            case 6:
            case 7:
            case 8:
                int numberOfLeadingZeros = java.lang.Integer.numberOfLeadingZeros(i9);
                return (31 - numberOfLeadingZeros) + ((((-1257966797) >>> numberOfLeadingZeros) - i9) >>> 31);
            default:
                throw new java.lang.AssertionError();
        }
        return 31 - java.lang.Integer.numberOfLeadingZeros(i9);
    }
}
