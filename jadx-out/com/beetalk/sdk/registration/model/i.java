package com.beetalk.sdk.registration.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f13816a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f13817b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13818c;

    public i() {
        this(null, null, false, 7, null);
    }

    public final boolean a() {
        return this.f13818c;
    }

    public final java.lang.String b() {
        return this.f13817b;
    }

    public final java.lang.String c() {
        return this.f13816a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@org.jetbrains.annotations.NotNull java.lang.String region) {
        this(region, null, false, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String ipCountry) {
        this(region, ipCountry, false, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ipCountry, "ipCountry");
    }

    public i(@org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String ipCountry, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ipCountry, "ipCountry");
        this.f13816a = region;
        this.f13817b = ipCountry;
        this.f13818c = z9;
    }

    public /* synthetic */ i(java.lang.String str, java.lang.String str2, boolean z9, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? "" : str, (i9 & 2) != 0 ? "" : str2, (i9 & 4) != 0 ? false : z9);
    }
}
