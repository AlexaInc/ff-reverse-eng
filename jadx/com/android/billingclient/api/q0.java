package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.s3;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class q0 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f9787a;

    /* renamed from: b, reason: collision with root package name */
    private Z2.i f9788b;

    q0(Context context) {
        try {
            b3.u.f(context);
            this.f9788b = b3.u.c().g(com.google.android.datatransport.cct.a.f12396g).a("PLAY_BILLING_LIBRARY", s3.class, Z2.c.b("proto"), new Z2.h() { // from class: com.android.billingclient.api.p0
                @Override // Z2.h
                public final Object apply(Object obj) {
                    return ((s3) obj).b();
                }
            });
        } catch (Throwable unused) {
            this.f9787a = true;
        }
    }

    public final void a(s3 s3Var) {
        if (this.f9787a) {
            com.google.android.gms.internal.play_billing.Q.m("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f9788b.a(Z2.d.f(s3Var));
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.Q.m("BillingLogger", "logging failed.");
        }
    }
}
