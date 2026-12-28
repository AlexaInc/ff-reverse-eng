package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* renamed from: com.google.android.gms.measurement.internal.a5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1252a5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ ComponentName f16119a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC1294g5 f16120b;

    RunnableC1252a5(ServiceConnectionC1294g5 serviceConnectionC1294g5, ComponentName componentName) {
        this.f16119a = componentName;
        this.f16120b = serviceConnectionC1294g5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1301h5.j0(this.f16120b.f16200c, this.f16119a);
    }
}
