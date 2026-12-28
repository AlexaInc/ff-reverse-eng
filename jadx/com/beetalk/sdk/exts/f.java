package com.beetalk.sdk.exts;

import com.beetalk.sdk.X;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f {
    public static final int a(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) ((number.floatValue() * X.M().getResources().getDisplayMetrics().density) + 0.5f);
    }
}
