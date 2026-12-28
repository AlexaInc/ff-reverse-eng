package com.beetalk.sdk.exts;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class l {
    public static final com.beetalk.sdk.exts.k a(com.beetalk.sdk.exts.k kVar, kotlin.jvm.functions.Function1 condition) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(kVar, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(condition, "condition");
        kVar.e(condition);
        return kVar;
    }

    public static final com.beetalk.sdk.exts.k b(int i9, kotlin.jvm.functions.Function0 taskFactory) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(taskFactory, "taskFactory");
        return new com.beetalk.sdk.exts.k(i9, taskFactory);
    }
}
