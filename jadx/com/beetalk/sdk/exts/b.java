package com.beetalk.sdk.exts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {
    public static final g2.o a(g2.o oVar, g2.f fVar) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        Intrinsics.checkNotNullParameter(fVar, "continuation");
        return oVar.k(fVar, g2.o.f18894m);
    }

    public static final boolean b(c1.i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        return (iVar.z() || iVar.x()) ? false : true;
    }

    public static final boolean c(g2.o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<this>");
        return (oVar.u() || oVar.s()) ? false : true;
    }
}
