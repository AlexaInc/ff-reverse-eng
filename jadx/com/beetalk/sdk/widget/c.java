package com.beetalk.sdk.widget;

import G7.n;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class c extends n implements Function1<String, CharSequence> {

    /* renamed from: b, reason: collision with root package name */
    public static final c f10923b = new c();

    c() {
        super(1);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CharSequence invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "window.location.host.endsWith('" + StringsKt.F(str, "'", "\\'", false, 4, (Object) null) + "')";
    }
}
