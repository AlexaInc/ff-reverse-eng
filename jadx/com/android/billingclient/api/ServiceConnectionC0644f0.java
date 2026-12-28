package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.play_billing.AbstractBinderC1166i;
import j$.util.Objects;

/* renamed from: com.android.billingclient.api.f0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class ServiceConnectionC0644f0 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0648h0 f9620a;

    /* synthetic */ ServiceConnectionC0644f0(C0648h0 c0648h0, AbstractC0646g0 abstractC0646g0) {
        Objects.requireNonNull(c0648h0);
        this.f9620a = c0648h0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.Q.l("BillingClientTesting", "Billing Override Service connected.");
        C0648h0 c0648h0 = this.f9620a;
        c0648h0.f9659M = AbstractBinderC1166i.g(iBinder);
        c0648h0.f9658L = 2;
        c0648h0.T0(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        com.google.android.gms.internal.play_billing.Q.m("BillingClientTesting", "Billing Override Service disconnected.");
        C0648h0 c0648h0 = this.f9620a;
        c0648h0.f9659M = null;
        c0648h0.f9658L = 0;
    }
}
