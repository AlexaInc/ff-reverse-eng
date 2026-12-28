package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class I0 extends AbstractC1219t0 {

    /* renamed from: h, reason: collision with root package name */
    private C0 f15219h;

    /* renamed from: i, reason: collision with root package name */
    private ScheduledFuture f15220i;

    private I0(C0 c02) {
        this.f15219h = c02;
    }

    static C0 z(C0 c02, long j5, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        I0 i02 = new I0(c02);
        F0 f02 = new F0(i02);
        i02.f15220i = scheduledExecutorService.schedule(f02, 28500L, timeUnit);
        c02.b(f02, EnumC1215s0.INSTANCE);
        return i02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1157g0
    protected final String n() {
        C0 c02 = this.f15219h;
        ScheduledFuture scheduledFuture = this.f15220i;
        if (c02 == null) {
            return null;
        }
        String str = "inputFuture=[" + c02.toString() + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1157g0
    protected final void p() {
        C0 c02 = this.f15219h;
        if ((this.f15530a instanceof C1132b0) & (c02 != null)) {
            Object obj = this.f15530a;
            c02.cancel((obj instanceof C1132b0) && ((C1132b0) obj).f15448a);
        }
        ScheduledFuture scheduledFuture = this.f15220i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f15219h = null;
        this.f15220i = null;
    }
}
