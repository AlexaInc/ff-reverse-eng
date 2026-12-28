package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.x0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1595x0 extends com.google.android.gms.internal.play_billing.AbstractC1603z0 {
    public static com.google.android.gms.internal.play_billing.C0 a(java.lang.Object obj) {
        return new com.google.android.gms.internal.play_billing.A0(obj);
    }

    public static com.google.android.gms.internal.play_billing.C0 b(com.google.android.gms.internal.play_billing.C0 c02, long j9, java.util.concurrent.TimeUnit timeUnit, java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
        return c02.isDone() ? c02 : com.google.android.gms.internal.play_billing.I0.z(c02, 28500L, timeUnit, scheduledExecutorService);
    }

    public static void c(com.google.android.gms.internal.play_billing.C0 c02, com.google.android.gms.internal.play_billing.InterfaceC1587v0 interfaceC1587v0, java.util.concurrent.Executor executor) {
        c02.b(new com.google.android.gms.internal.play_billing.RunnableC1591w0(c02, interfaceC1587v0), executor);
    }
}
