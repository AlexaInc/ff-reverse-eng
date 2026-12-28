package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class A2 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final W5 f15713a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f15714b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f15715c;

    A2(W5 w5) {
        AbstractC2546k.l(w5);
        this.f15713a = w5;
    }

    public final void b() {
        W5 w5 = this.f15713a;
        w5.r();
        w5.f().h();
        if (this.f15714b) {
            return;
        }
        w5.c().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f15715c = w5.I0().o();
        w5.b().v().b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f15715c));
        this.f15714b = true;
    }

    public final void c() {
        W5 w5 = this.f15713a;
        w5.r();
        w5.f().h();
        w5.f().h();
        if (this.f15714b) {
            w5.b().v().a("Unregistering connectivity change receiver");
            this.f15714b = false;
            this.f15715c = false;
            try {
                w5.c().unregisterReceiver(this);
            } catch (IllegalArgumentException e5) {
                this.f15713a.b().r().b("Failed to unregister the network broadcast receiver", e5);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        W5 w5 = this.f15713a;
        w5.r();
        String action = intent.getAction();
        w5.b().v().b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            w5.b().w().b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean o5 = w5.I0().o();
        if (this.f15715c != o5) {
            this.f15715c = o5;
            w5.f().A(new RunnableC1423z2(this, o5));
        }
    }
}
