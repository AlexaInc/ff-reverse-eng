package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.InterfaceC1227v0;
import com.google.android.gms.internal.play_billing.N2;
import j$.util.Objects;
import java.util.concurrent.TimeoutException;

/* renamed from: com.android.billingclient.api.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0640d0 implements InterfaceC1227v0 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ V.a f9609a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f9610b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C0648h0 f9611c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f9612d;

    C0640d0(C0648h0 c0648h0, int i5, V.a aVar, Runnable runnable) {
        this.f9612d = i5;
        this.f9609a = aVar;
        this.f9610b = runnable;
        Objects.requireNonNull(c0648h0);
        this.f9611c = c0648h0;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1227v0
    public final void a(Throwable th) {
        if (th instanceof TimeoutException) {
            this.f9611c.S0(N2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT, 28, m0.f9701F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.f9611c.S0(N2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION, 28, m0.f9701F);
            com.google.android.gms.internal.play_billing.Q.n("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.f9610b.run();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1227v0
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        boolean P02;
        C0650j Q02;
        Integer num = (Integer) obj;
        int intValue = num.intValue();
        C0648h0 c0648h0 = this.f9611c;
        P02 = C0648h0.P0(intValue);
        if (!P02) {
            this.f9610b.run();
        } else {
            Q02 = c0648h0.Q0(this.f9612d, num.intValue());
            this.f9609a.accept(Q02);
        }
    }
}
