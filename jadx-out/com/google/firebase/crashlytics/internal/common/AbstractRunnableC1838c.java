package com.google.firebase.crashlytics.internal.common;

/* renamed from: com.google.firebase.crashlytics.internal.common.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractRunnableC1838c implements java.lang.Runnable {
    protected abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        android.os.Process.setThreadPriority(10);
        a();
    }
}
