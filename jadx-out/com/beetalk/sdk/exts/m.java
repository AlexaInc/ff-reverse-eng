package com.beetalk.sdk.exts;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class m {
    public static final boolean a(java.lang.String... strs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(strs, "strs");
        for (java.lang.String str : strs) {
            if (kotlin.text.StringsKt.b0(str)) {
                return true;
            }
        }
        return false;
    }
}
