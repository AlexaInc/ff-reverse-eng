package com.beetalk.sdk.widget;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
final class c extends G7.n implements kotlin.jvm.functions.Function1<java.lang.String, java.lang.CharSequence> {

    /* renamed from: b, reason: collision with root package name */
    public static final com.beetalk.sdk.widget.c f14006b = new com.beetalk.sdk.widget.c();

    c() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final java.lang.CharSequence invoke(java.lang.String it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        return "window.location.host.endsWith('" + kotlin.text.StringsKt.F(it, "'", "\\'", false, 4, null) + "')";
    }
}
