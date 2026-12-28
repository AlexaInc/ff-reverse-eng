package com.beetalk.sdk.registration.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
final class g extends G7.n implements kotlin.jvm.functions.Function2<java.lang.String, java.lang.Class<java.lang.Object>, F2.a> {

    /* renamed from: b, reason: collision with root package name */
    public static final com.beetalk.sdk.registration.model.g f13813b = new com.beetalk.sdk.registration.model.g();

    g() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final F2.a invoke(java.lang.String json, java.lang.Class type) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
        return com.beetalk.sdk.networking.b.f13430a.a(json, type);
    }
}
