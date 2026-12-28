package com.beetalk.sdk.registration.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y1.C2509b;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f10715a;

    /* renamed from: b, reason: collision with root package name */
    private final int f10716b;

    /* renamed from: c, reason: collision with root package name */
    private final int f10717c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10718d;

    /* renamed from: e, reason: collision with root package name */
    private final List f10719e;

    /* renamed from: f, reason: collision with root package name */
    private final String f10720f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f10721g;

    public d(@NotNull C2509b c2509b) {
        Intrinsics.checkNotNullParameter(c2509b, "gameRequirementResponse");
        this.f10715a = c2509b.f();
        this.f10716b = c2509b.a();
        this.f10717c = c2509b.b();
        this.f10718d = c2509b.g();
        this.f10719e = c2509b.e();
        this.f10720f = c2509b.d();
        this.f10721g = c2509b.c();
    }

    public final int a() {
        return this.f10716b;
    }

    public final int b() {
        return this.f10717c;
    }

    public final boolean c() {
        return this.f10721g;
    }

    public final String d() {
        return this.f10720f;
    }

    public final List e() {
        return this.f10719e;
    }

    public final boolean f() {
        return this.f10715a;
    }

    public final boolean g() {
        return this.f10718d;
    }
}
