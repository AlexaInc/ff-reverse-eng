package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class I0 extends com.google.android.gms.internal.play_billing.AbstractC1579t0 {

    /* renamed from: h, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.C0 f18302h;

    /* renamed from: i, reason: collision with root package name */
    private java.util.concurrent.ScheduledFuture f18303i;

    private I0(com.google.android.gms.internal.play_billing.C0 c02) {
        this.f18302h = c02;
    }

    static com.google.android.gms.internal.play_billing.C0 z(com.google.android.gms.internal.play_billing.C0 c02, long j9, java.util.concurrent.TimeUnit timeUnit, java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
        com.google.android.gms.internal.play_billing.I0 i02 = new com.google.android.gms.internal.play_billing.I0(c02);
        com.google.android.gms.internal.play_billing.F0 f02 = new com.google.android.gms.internal.play_billing.F0(i02);
        i02.f18303i = scheduledExecutorService.schedule(f02, 28500L, timeUnit);
        c02.b(f02, com.google.android.gms.internal.play_billing.EnumC1575s0.INSTANCE);
        return i02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1517g0
    protected final java.lang.String n() {
        com.google.android.gms.internal.play_billing.C0 c02 = this.f18302h;
        java.util.concurrent.ScheduledFuture scheduledFuture = this.f18303i;
        if (c02 == null) {
            return null;
        }
        java.lang.String str = "inputFuture=[" + c02.toString() + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(java.util.concurrent.TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1517g0
    protected final void p() {
        com.google.android.gms.internal.play_billing.C0 c02 = this.f18302h;
        if ((this.f18613a instanceof com.google.android.gms.internal.play_billing.C1492b0) & (c02 != null)) {
            java.lang.Object obj = this.f18613a;
            c02.cancel((obj instanceof com.google.android.gms.internal.play_billing.C1492b0) && ((com.google.android.gms.internal.play_billing.C1492b0) obj).f18531a);
        }
        java.util.concurrent.ScheduledFuture scheduledFuture = this.f18303i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f18302h = null;
        this.f18303i = null;
    }
}
