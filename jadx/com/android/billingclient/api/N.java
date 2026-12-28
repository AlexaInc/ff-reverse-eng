package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.K3;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N implements InterfaceC0647h {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ K3 f9558a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0645g f9559b;

    N(C0645g c0645g, K3 k32) {
        this.f9558a = k32;
        Objects.requireNonNull(c0645g);
        this.f9559b = c0645g;
    }

    @Override // com.android.billingclient.api.InterfaceC0647h
    public final void i(final C0650j c0650j) {
        InterfaceC0647h interfaceC0647h;
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Reconnection finished with result: " + c0650j.c());
        try {
            this.f9558a.b(c0650j);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception setting completer.", th);
        }
        C0645g c0645g = this.f9559b;
        interfaceC0647h = c0645g.f9627G;
        if (interfaceC0647h != null) {
            c0645g.U(new Runnable() { // from class: com.android.billingclient.api.M
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC0647h interfaceC0647h2;
                    N n5 = N.this;
                    C0650j c0650j2 = c0650j;
                    try {
                        interfaceC0647h2 = n5.f9559b.f9627G;
                        interfaceC0647h2.i(c0650j2);
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception calling onBillingSetupFinished.", th2);
                    }
                }
            });
        }
    }

    @Override // com.android.billingclient.api.InterfaceC0647h
    public final void j() {
        InterfaceC0647h interfaceC0647h;
        com.google.android.gms.internal.play_billing.Q.l("BillingClient", "Reconnection attempt failed.");
        try {
            this.f9558a.b(m0.f9711j);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception setting completer.", th);
        }
        C0645g c0645g = this.f9559b;
        interfaceC0647h = c0645g.f9627G;
        if (interfaceC0647h != null) {
            c0645g.U(new Runnable() { // from class: com.android.billingclient.api.L
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC0647h interfaceC0647h2;
                    try {
                        interfaceC0647h2 = N.this.f9559b.f9627G;
                        interfaceC0647h2.j();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.Q.n("BillingClient", "Exception calling onBillingServiceDisconnected.", th2);
                    }
                }
            });
        }
    }
}
