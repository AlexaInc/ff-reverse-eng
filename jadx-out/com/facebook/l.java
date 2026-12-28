package com.facebook;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Handler f14271a;

    /* renamed from: b, reason: collision with root package name */
    private final com.facebook.GraphRequest f14272b;

    /* renamed from: c, reason: collision with root package name */
    private final long f14273c;

    /* renamed from: d, reason: collision with root package name */
    private long f14274d;

    /* renamed from: e, reason: collision with root package name */
    private long f14275e;

    /* renamed from: f, reason: collision with root package name */
    private long f14276f;

    public l(android.os.Handler handler, com.facebook.GraphRequest request) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        this.f14271a = handler;
        this.f14272b = request;
        this.f14273c = com.facebook.e.A();
    }

    public final void a(long j9) {
        long j10 = this.f14274d + j9;
        this.f14274d = j10;
        if (j10 >= this.f14275e + this.f14273c || j10 >= this.f14276f) {
            c();
        }
    }

    public final void b(long j9) {
        this.f14276f += j9;
    }

    public final void c() {
        if (this.f14274d > this.f14275e) {
            this.f14272b.o();
        }
    }
}
