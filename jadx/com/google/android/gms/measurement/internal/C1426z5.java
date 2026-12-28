package com.google.android.gms.measurement.internal;

import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.z5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1426z5 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f16701a;

    /* renamed from: b, reason: collision with root package name */
    private long f16702b;

    public C1426z5(com.google.android.gms.common.util.e eVar) {
        AbstractC2546k.l(eVar);
        this.f16701a = eVar;
    }

    public final void a() {
        this.f16702b = 0L;
    }

    public final void b() {
        this.f16702b = this.f16701a.c();
    }

    public final boolean c(long j5) {
        return this.f16702b == 0 || this.f16701a.c() - this.f16702b >= 3600000;
    }
}
