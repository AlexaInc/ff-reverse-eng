package com.beetalk.sdk.registration.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f13796a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f13797b;

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final java.lang.String a() {
        return this.f13797b;
    }

    public final java.lang.String b() {
        return this.f13796a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(@org.jetbrains.annotations.NotNull java.lang.String region) {
        this(region, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
    }

    public c(@org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String ipCountry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ipCountry, "ipCountry");
        this.f13796a = region;
        this.f13797b = ipCountry;
    }

    public /* synthetic */ c(java.lang.String str, java.lang.String str2, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? "" : str2);
    }
}
