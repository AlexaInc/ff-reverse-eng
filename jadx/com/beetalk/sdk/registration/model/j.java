package com.beetalk.sdk.registration.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import y1.C2510c;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private final String f10736a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10737b;

    /* renamed from: c, reason: collision with root package name */
    private final int f10738c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10739d;

    public j(@NotNull C2510c c2510c) {
        Intrinsics.checkNotNullParameter(c2510c, "response");
        this.f10736a = c2510c.e();
        this.f10737b = c2510c.a();
        this.f10738c = c2510c.f();
        this.f10739d = c2510c.b();
    }

    public final String a() {
        return this.f10737b;
    }

    public final boolean b() {
        return this.f10739d;
    }

    public final String c() {
        return this.f10736a;
    }

    public final int d() {
        return this.f10738c;
    }
}
