package f0;

import O7.H;
import g0.C1502a;
import g0.C1503b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f18521a = new i();

    private i() {
    }

    public final h a(w wVar, C1503b c1503b, List list, H h5) {
        Intrinsics.checkNotNullParameter(wVar, "storage");
        Intrinsics.checkNotNullParameter(list, "migrations");
        Intrinsics.checkNotNullParameter(h5, "scope");
        InterfaceC1477d interfaceC1477d = c1503b;
        if (c1503b == null) {
            interfaceC1477d = new C1502a();
        }
        return new j(wVar, CollectionsKt.e(AbstractC1480g.f18504a.b(list)), interfaceC1477d, h5);
    }
}
