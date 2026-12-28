package com.google.android.gms.measurement.internal;

import java.lang.Thread;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class R2 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private final String f15911a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ U2 f15912b;

    public R2(U2 u22, String str) {
        this.f15912b = u22;
        AbstractC2546k.l(str);
        this.f15911a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f15912b.f16617a.b().r().b(this.f15911a, th);
    }
}
