package com.android.billingclient.api;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.N2;
import j$.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class J implements Callable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ r f9552a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f9553b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C0645g f9554c;

    J(C0645g c0645g, r rVar, String str, boolean z5) {
        this.f9552a = rVar;
        this.f9553b = str;
        Objects.requireNonNull(c0645g);
        this.f9554c = c0645g;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        boolean L5;
        x0 l02;
        C0645g c0645g = this.f9554c;
        L5 = c0645g.L(30000L);
        if (!L5) {
            N2 n22 = N2.SERVICE_CONNECTION_NOT_READY;
            C0650j c0650j = m0.f9711j;
            c0645g.n0(n22, 9, c0650j);
            this.f9552a.a(c0650j, com.google.android.gms.internal.play_billing.J.l());
            return null;
        }
        String str = this.f9553b;
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.internal.play_billing.Q.m("BillingClient", "Please provide a valid product type.");
            N2 n23 = N2.EMPTY_PRODUCT_TYPE;
            C0650j c0650j2 = m0.f9706e;
            c0645g.n0(n23, 9, c0650j2);
            this.f9552a.a(c0650j2, com.google.android.gms.internal.play_billing.J.l());
            return null;
        }
        l02 = c0645g.l0(str, false, 9);
        if (l02.b() != null) {
            this.f9552a.a(l02.a(), l02.b());
            return null;
        }
        this.f9552a.a(l02.a(), com.google.android.gms.internal.play_billing.J.l());
        return null;
    }
}
