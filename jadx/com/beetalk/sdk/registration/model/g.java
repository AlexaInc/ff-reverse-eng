package com.beetalk.sdk.registration.model;

import G7.n;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class g extends n implements Function2<String, Class<Object>, F2.a> {

    /* renamed from: b, reason: collision with root package name */
    public static final g f10730b = new g();

    g() {
        super(2);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final F2.a invoke(String str, Class cls) {
        Intrinsics.checkNotNullParameter(str, "json");
        Intrinsics.checkNotNullParameter(cls, "type");
        return com.beetalk.sdk.networking.b.f10347a.a(str, cls);
    }
}
