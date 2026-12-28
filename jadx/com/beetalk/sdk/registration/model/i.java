package com.beetalk.sdk.registration.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private final String f10733a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10734b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f10735c;

    public i() {
        this(null, null, false, 7, null);
    }

    public final boolean a() {
        return this.f10735c;
    }

    public final String b() {
        return this.f10734b;
    }

    public final String c() {
        return this.f10733a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@NotNull String str) {
        this(str, null, false, 6, null);
        Intrinsics.checkNotNullParameter(str, "region");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(@NotNull String str, @NotNull String str2) {
        this(str, str2, false, 4, null);
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(str2, "ipCountry");
    }

    public i(@NotNull String str, @NotNull String str2, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(str2, "ipCountry");
        this.f10733a = str;
        this.f10734b = str2;
        this.f10735c = z5;
    }

    public /* synthetic */ i(String str, String str2, boolean z5, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? false : z5);
    }
}
