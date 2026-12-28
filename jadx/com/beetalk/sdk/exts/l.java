package com.beetalk.sdk.exts;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l {
    public static final k a(k kVar, Function1 function1) {
        Intrinsics.checkNotNullParameter(kVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "condition");
        kVar.e(function1);
        return kVar;
    }

    public static final k b(int i5, Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "taskFactory");
        return new k(i5, function0);
    }
}
