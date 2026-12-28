package com.beetalk.sdk.registration.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f13819a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f13820b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13821c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13822d;

    public j(@org.jetbrains.annotations.NotNull y1.C3471c response) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
        this.f13819a = response.e();
        this.f13820b = response.a();
        this.f13821c = response.f();
        this.f13822d = response.b();
    }

    public final java.lang.String a() {
        return this.f13820b;
    }

    public final boolean b() {
        return this.f13822d;
    }

    public final java.lang.String c() {
        return this.f13819a;
    }

    public final int d() {
        return this.f13821c;
    }
}
