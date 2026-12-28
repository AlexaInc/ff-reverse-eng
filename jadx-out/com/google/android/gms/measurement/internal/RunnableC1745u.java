package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class RunnableC1745u implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.InterfaceC1763w3 f19694a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.measurement.internal.AbstractC1752v f19695b;

    RunnableC1745u(com.google.android.gms.measurement.internal.AbstractC1752v abstractC1752v, com.google.android.gms.measurement.internal.InterfaceC1763w3 interfaceC1763w3) {
        this.f19694a = interfaceC1763w3;
        this.f19695b = abstractC1752v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.measurement.internal.InterfaceC1763w3 interfaceC1763w3 = this.f19694a;
        interfaceC1763w3.a();
        if (com.google.android.gms.measurement.internal.C1641f.a()) {
            interfaceC1763w3.f().A(this);
            return;
        }
        com.google.android.gms.measurement.internal.AbstractC1752v abstractC1752v = this.f19695b;
        boolean e9 = abstractC1752v.e();
        abstractC1752v.f19706c = 0L;
        if (e9) {
            abstractC1752v.c();
        }
    }
}
