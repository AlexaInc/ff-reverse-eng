package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class z implements java.util.concurrent.Executor {
    z() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable runnable) {
        runnable.run();
    }
}
