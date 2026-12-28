package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.h4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1300h4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Boolean f16328a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1342n4 f16329b;

    RunnableC1300h4(C1342n4 c1342n4, Boolean bool) {
        this.f16328a = bool;
        this.f16329b = c1342n4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16329b.g0(this.f16328a, true);
    }
}
