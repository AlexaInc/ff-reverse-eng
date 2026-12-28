package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.z5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1786z5 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f19784a;

    /* renamed from: b, reason: collision with root package name */
    private long f19785b;

    public C1786z5(com.google.android.gms.common.util.e eVar) {
        z3.AbstractC3519k.l(eVar);
        this.f19784a = eVar;
    }

    public final void a() {
        this.f19785b = 0L;
    }

    public final void b() {
        this.f19785b = this.f19784a.c();
    }

    public final boolean c(long j9) {
        return this.f19785b == 0 || this.f19784a.c() - this.f19785b >= 3600000;
    }
}
