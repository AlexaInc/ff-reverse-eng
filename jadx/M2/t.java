package M2;

import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class t {
    public static /* synthetic */ BigDecimal a(BigDecimal bigDecimal) {
        return bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros();
    }
}
