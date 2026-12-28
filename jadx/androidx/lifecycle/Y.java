package androidx.lifecycle;

import androidx.lifecycle.X;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC2364a;
import u0.C2410g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class Y {
    public static V a(X.c cVar, L7.b bVar, AbstractC2364a abstractC2364a) {
        Intrinsics.checkNotNullParameter(bVar, "modelClass");
        Intrinsics.checkNotNullParameter(abstractC2364a, "extras");
        return cVar.b(E7.a.a(bVar), abstractC2364a);
    }

    public static V b(X.c cVar, Class cls) {
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        return C2410g.f23128a.d();
    }

    public static V c(X.c cVar, Class cls, AbstractC2364a abstractC2364a) {
        Intrinsics.checkNotNullParameter(cls, "modelClass");
        Intrinsics.checkNotNullParameter(abstractC2364a, "extras");
        return cVar.a(cls);
    }
}
