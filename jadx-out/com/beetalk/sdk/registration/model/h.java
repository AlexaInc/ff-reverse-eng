package com.beetalk.sdk.registration.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final com.beetalk.sdk.registration.model.j f13814a;

    /* renamed from: b, reason: collision with root package name */
    private final com.beetalk.sdk.registration.model.a f13815b;

    public h(com.beetalk.sdk.registration.model.j jVar, @org.jetbrains.annotations.NotNull com.beetalk.sdk.registration.model.a thirdPartyAgeGroup) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(thirdPartyAgeGroup, "thirdPartyAgeGroup");
        this.f13814a = jVar;
        this.f13815b = thirdPartyAgeGroup;
    }

    public final com.beetalk.sdk.registration.model.a a() {
        return this.f13815b;
    }

    public final com.beetalk.sdk.registration.model.j b() {
        return this.f13814a;
    }

    public /* synthetic */ h(com.beetalk.sdk.registration.model.j jVar, com.beetalk.sdk.registration.model.a aVar, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : jVar, aVar);
    }
}
