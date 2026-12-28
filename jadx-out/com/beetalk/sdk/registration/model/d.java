package com.beetalk.sdk.registration.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f13798a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13799b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13800c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13801d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.List f13802e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f13803f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f13804g;

    public d(@org.jetbrains.annotations.NotNull y1.C3470b gameRequirementResponse) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(gameRequirementResponse, "gameRequirementResponse");
        this.f13798a = gameRequirementResponse.f();
        this.f13799b = gameRequirementResponse.a();
        this.f13800c = gameRequirementResponse.b();
        this.f13801d = gameRequirementResponse.g();
        this.f13802e = gameRequirementResponse.e();
        this.f13803f = gameRequirementResponse.d();
        this.f13804g = gameRequirementResponse.c();
    }

    public final int a() {
        return this.f13799b;
    }

    public final int b() {
        return this.f13800c;
    }

    public final boolean c() {
        return this.f13804g;
    }

    public final java.lang.String d() {
        return this.f13803f;
    }

    public final java.util.List e() {
        return this.f13802e;
    }

    public final boolean f() {
        return this.f13798a;
    }

    public final boolean g() {
        return this.f13801d;
    }
}
