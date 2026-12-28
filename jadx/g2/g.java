package g2;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Exception exc) {
        super("An exception was thrown by an Executor", exc);
        Intrinsics.checkNotNullParameter(exc, "e");
    }
}
