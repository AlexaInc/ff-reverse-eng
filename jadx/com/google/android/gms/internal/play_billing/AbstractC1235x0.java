package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.play_billing.x0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1235x0 extends AbstractC1243z0 {
    public static C0 a(Object obj) {
        return new A0(obj);
    }

    public static C0 b(C0 c02, long j5, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return c02.isDone() ? c02 : I0.z(c02, 28500L, timeUnit, scheduledExecutorService);
    }

    public static void c(C0 c02, InterfaceC1227v0 interfaceC1227v0, Executor executor) {
        c02.b(new RunnableC1231w0(c02, interfaceC1227v0), executor);
    }
}
