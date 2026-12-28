package com.beetalk.sdk.exts;

import F2.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g {
    public static final a.C0017a a(com.garena.pay.android.l lVar, String str) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        a.C0017a b5 = F2.a.b(lVar, str);
        Intrinsics.checkNotNullExpressionValue(b5, "failure(...)");
        return b5;
    }
}
