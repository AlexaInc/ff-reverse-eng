package H8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    static final H8.a f1543a = new H8.g(java.math.BigInteger.valueOf(2));

    /* renamed from: b, reason: collision with root package name */
    static final H8.a f1544b = new H8.g(java.math.BigInteger.valueOf(3));

    public static H8.f a(int[] iArr) {
        if (iArr[0] != 0) {
            throw new java.lang.IllegalArgumentException("Irreducible polynomials in GF(2) must have constant term");
        }
        for (int i9 = 1; i9 < iArr.length; i9++) {
            if (iArr[i9] <= iArr[i9 - 1]) {
                throw new java.lang.IllegalArgumentException("Polynomial exponents must be montonically increasing");
            }
        }
        return new H8.d(f1543a, new H8.c(iArr));
    }

    public static H8.a b(java.math.BigInteger bigInteger) {
        int bitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || bitLength < 2) {
            throw new java.lang.IllegalArgumentException("'characteristic' must be >= 2");
        }
        if (bitLength < 3) {
            int intValue = bigInteger.intValue();
            if (intValue == 2) {
                return f1543a;
            }
            if (intValue == 3) {
                return f1544b;
            }
        }
        return new H8.g(bigInteger);
    }
}
