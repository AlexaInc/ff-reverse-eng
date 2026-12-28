package com.beetalk.sdk.registration.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final j f10731a;

    /* renamed from: b, reason: collision with root package name */
    private final a f10732b;

    public h(j jVar, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "thirdPartyAgeGroup");
        this.f10731a = jVar;
        this.f10732b = aVar;
    }

    public final a a() {
        return this.f10732b;
    }

    public final j b() {
        return this.f10731a;
    }

    public /* synthetic */ h(j jVar, a aVar, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? null : jVar, aVar);
    }
}
