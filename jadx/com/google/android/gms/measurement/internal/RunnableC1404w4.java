package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* renamed from: com.google.android.gms.measurement.internal.w4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1404w4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f16648a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1397v4 f16649b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C1397v4 f16650c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f16651d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C4 f16652e;

    RunnableC1404w4(C4 c42, Bundle bundle, C1397v4 c1397v4, C1397v4 c1397v42, long j5) {
        this.f16648a = bundle;
        this.f16649b = c1397v4;
        this.f16650c = c1397v42;
        this.f16651d = j5;
        this.f16652e = c42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4.x(this.f16652e, this.f16648a, this.f16649b, this.f16650c, this.f16651d);
    }
}
