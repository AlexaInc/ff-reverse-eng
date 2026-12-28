package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.j1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class ThreadFactoryC1348j1 implements java.util.concurrent.ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.ThreadFactory f17760a = java.util.concurrent.Executors.defaultThreadFactory();

    ThreadFactoryC1348j1(com.google.android.gms.internal.measurement.zzff zzffVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable runnable) {
        java.lang.Thread newThread = this.f17760a.newThread(runnable);
        newThread.setName("ScionFrontendApi");
        return newThread;
    }
}
