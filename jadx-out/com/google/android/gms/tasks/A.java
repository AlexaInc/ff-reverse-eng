package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class A implements java.util.concurrent.Executor {

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Handler f19873a = new o4.HandlerC3043a(android.os.Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable runnable) {
        this.f19873a.post(runnable);
    }
}
