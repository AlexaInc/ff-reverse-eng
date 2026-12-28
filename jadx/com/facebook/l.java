package com.facebook;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f11188a;

    /* renamed from: b, reason: collision with root package name */
    private final GraphRequest f11189b;

    /* renamed from: c, reason: collision with root package name */
    private final long f11190c;

    /* renamed from: d, reason: collision with root package name */
    private long f11191d;

    /* renamed from: e, reason: collision with root package name */
    private long f11192e;

    /* renamed from: f, reason: collision with root package name */
    private long f11193f;

    public l(Handler handler, GraphRequest graphRequest) {
        Intrinsics.checkNotNullParameter(graphRequest, "request");
        this.f11188a = handler;
        this.f11189b = graphRequest;
        this.f11190c = e.A();
    }

    public final void a(long j5) {
        long j6 = this.f11191d + j5;
        this.f11191d = j6;
        if (j6 >= this.f11192e + this.f11190c || j6 >= this.f11193f) {
            c();
        }
    }

    public final void b(long j5) {
        this.f11193f += j5;
    }

    public final void c() {
        if (this.f11191d > this.f11192e) {
            this.f11189b.o();
        }
    }
}
