package C0;

import O7.E;
import O7.j0;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {
    public static final E a(r rVar) {
        Map k5 = rVar.k();
        Object obj = k5.get("QueryDispatcher");
        if (obj == null) {
            obj = j0.b(rVar.o());
            k5.put("QueryDispatcher", obj);
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (E) obj;
    }

    public static final E b(r rVar) {
        Map k5 = rVar.k();
        Object obj = k5.get("TransactionDispatcher");
        if (obj == null) {
            obj = j0.b(rVar.r());
            k5.put("TransactionDispatcher", obj);
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (E) obj;
    }
}
