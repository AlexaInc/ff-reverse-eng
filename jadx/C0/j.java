package C0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class j extends x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r rVar) {
        super(rVar);
        Intrinsics.checkNotNullParameter(rVar, "database");
    }

    protected abstract void i(G0.k kVar, Object obj);

    public final void j(Object obj) {
        G0.k b5 = b();
        try {
            i(b5, obj);
            b5.x2();
        } finally {
            h(b5);
        }
    }
}
