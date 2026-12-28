package w3;

import com.google.android.gms.common.api.Status;
import x3.C2488o;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {
    public static AbstractC2442e a(i iVar, com.google.android.gms.common.api.c cVar) {
        AbstractC2546k.m(iVar, "Result must not be null");
        AbstractC2546k.b(!iVar.getStatus().N2(), "Status code must not be SUCCESS");
        m mVar = new m(cVar, iVar);
        mVar.h(iVar);
        return mVar;
    }

    public static AbstractC2442e b(Status status, com.google.android.gms.common.api.c cVar) {
        AbstractC2546k.m(status, "Result must not be null");
        C2488o c2488o = new C2488o(cVar);
        c2488o.h(status);
        return c2488o;
    }
}
