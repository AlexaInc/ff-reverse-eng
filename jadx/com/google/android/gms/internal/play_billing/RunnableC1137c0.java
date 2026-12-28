package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.c0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1137c0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final AbstractC1157g0 f15450a;

    /* renamed from: b, reason: collision with root package name */
    final C0 f15451b;

    RunnableC1137c0(AbstractC1157g0 abstractC1157g0, C0 c02) {
        this.f15450a = abstractC1157g0;
        this.f15451b = c02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object t5;
        if (this.f15450a.f15530a != this) {
            return;
        }
        C0 c02 = this.f15451b;
        AbstractC1157g0 abstractC1157g0 = this.f15450a;
        t5 = AbstractC1157g0.t(c02);
        if (AbstractC1187m0.k(abstractC1157g0, this, t5)) {
            AbstractC1157g0.w(this.f15450a, false);
        }
    }
}
