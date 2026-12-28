package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.c0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1497c0 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.internal.play_billing.AbstractC1517g0 f18533a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.internal.play_billing.C0 f18534b;

    RunnableC1497c0(com.google.android.gms.internal.play_billing.AbstractC1517g0 abstractC1517g0, com.google.android.gms.internal.play_billing.C0 c02) {
        this.f18533a = abstractC1517g0;
        this.f18534b = c02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        java.lang.Object t9;
        if (this.f18533a.f18613a != this) {
            return;
        }
        com.google.android.gms.internal.play_billing.C0 c02 = this.f18534b;
        com.google.android.gms.internal.play_billing.AbstractC1517g0 abstractC1517g0 = this.f18533a;
        t9 = com.google.android.gms.internal.play_billing.AbstractC1517g0.t(c02);
        if (com.google.android.gms.internal.play_billing.AbstractC1547m0.k(abstractC1517g0, this, t9)) {
            com.google.android.gms.internal.play_billing.AbstractC1517g0.w(this.f18533a, false);
        }
    }
}
