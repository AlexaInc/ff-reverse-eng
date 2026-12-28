package Z0;

import P0.AbstractC0299u;
import P0.O;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class L {
    public static final void a(V.a aVar, O o5, String str) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(o5, "info");
        Intrinsics.checkNotNullParameter(str, "tag");
        try {
            aVar.accept(o5);
        } catch (Throwable th) {
            AbstractC0299u.e().d(str, "Exception handler threw an exception", th);
        }
    }
}
