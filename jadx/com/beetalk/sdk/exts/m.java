package com.beetalk.sdk.exts;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m {
    public static final boolean a(String... strArr) {
        Intrinsics.checkNotNullParameter(strArr, "strs");
        for (String str : strArr) {
            if (StringsKt.b0(str)) {
                return true;
            }
        }
        return false;
    }
}
