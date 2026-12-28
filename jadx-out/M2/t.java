package M2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class t {
    public static /* synthetic */ java.math.BigDecimal a(java.math.BigDecimal bigDecimal) {
        return bigDecimal.signum() == 0 ? new java.math.BigDecimal(java.math.BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros();
    }
}
