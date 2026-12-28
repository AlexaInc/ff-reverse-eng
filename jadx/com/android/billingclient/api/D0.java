package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class D0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f9523a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0658s f9524b;

    /* renamed from: c, reason: collision with root package name */
    private final k0 f9525c;

    /* renamed from: d, reason: collision with root package name */
    private final C0 f9526d = new C0(this, true);

    /* renamed from: e, reason: collision with root package name */
    private final C0 f9527e = new C0(this, false);

    /* renamed from: f, reason: collision with root package name */
    private boolean f9528f;

    D0(Context context, InterfaceC0658s interfaceC0658s, r0 r0Var, K k5, InterfaceC0663x interfaceC0663x, k0 k0Var) {
        this.f9523a = context;
        this.f9524b = interfaceC0658s;
        this.f9525c = k0Var;
    }

    static /* bridge */ /* synthetic */ K a(D0 d02) {
        d02.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ InterfaceC0663x e(D0 d02) {
        d02.getClass();
        return null;
    }

    final InterfaceC0658s d() {
        return this.f9524b;
    }

    final void f(boolean z5) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f9528f = z5;
        C0 c02 = this.f9527e;
        Context context = this.f9523a;
        c02.a(context, intentFilter2);
        if (this.f9528f) {
            this.f9526d.b(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f9526d.a(context, intentFilter);
        }
    }
}
