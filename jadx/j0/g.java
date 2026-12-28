package j0;

import j0.f;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class g {
    public static final f a() {
        return new C1606c(null, true, 1, null);
    }

    public static final C1606c b(f.b... bVarArr) {
        Intrinsics.checkNotNullParameter(bVarArr, "pairs");
        C1606c c1606c = new C1606c(null, false, 1, null);
        c1606c.g((f.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
        return c1606c;
    }
}
