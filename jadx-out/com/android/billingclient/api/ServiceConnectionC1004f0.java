package com.android.billingclient.api;

/* renamed from: com.android.billingclient.api.f0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class ServiceConnectionC1004f0 implements android.content.ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.android.billingclient.api.C1008h0 f12703a;

    /* synthetic */ ServiceConnectionC1004f0(com.android.billingclient.api.C1008h0 c1008h0, com.android.billingclient.api.AbstractC1006g0 abstractC1006g0) {
        j$.util.Objects.requireNonNull(c1008h0);
        this.f12703a = c1008h0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Billing Override Service connected.");
        com.android.billingclient.api.C1008h0 c1008h0 = this.f12703a;
        c1008h0.f12742M = com.google.android.gms.internal.play_billing.AbstractBinderC1526i.g(iBinder);
        c1008h0.f12741L = 2;
        c1008h0.T0(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName componentName) {
        com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Billing Override Service disconnected.");
        com.android.billingclient.api.C1008h0 c1008h0 = this.f12703a;
        c1008h0.f12742M = null;
        c1008h0.f12741L = 0;
    }
}
