package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import o4.HandlerC2261a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A implements Executor {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f16790a = new HandlerC2261a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f16790a.post(runnable);
    }
}
