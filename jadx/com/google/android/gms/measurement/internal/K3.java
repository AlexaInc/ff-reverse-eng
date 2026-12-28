package com.google.android.gms.measurement.internal;

import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class K3 implements Executor {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1342n4 f15852a;

    K3(C1342n4 c1342n4) {
        this.f15852a = c1342n4;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f15852a.f16617a.f().A(runnable);
    }
}
