package com.android.billingclient.api;

/* loaded from: /home/user/ff_apk/classes.dex */
final class D0 {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f12606a;

    /* renamed from: b, reason: collision with root package name */
    private final com.android.billingclient.api.InterfaceC1018s f12607b;

    /* renamed from: c, reason: collision with root package name */
    private final com.android.billingclient.api.k0 f12608c;

    /* renamed from: d, reason: collision with root package name */
    private final com.android.billingclient.api.C0 f12609d = new com.android.billingclient.api.C0(this, true);

    /* renamed from: e, reason: collision with root package name */
    private final com.android.billingclient.api.C0 f12610e = new com.android.billingclient.api.C0(this, false);

    /* renamed from: f, reason: collision with root package name */
    private boolean f12611f;

    D0(android.content.Context context, com.android.billingclient.api.InterfaceC1018s interfaceC1018s, com.android.billingclient.api.r0 r0Var, com.android.billingclient.api.K k9, com.android.billingclient.api.InterfaceC1023x interfaceC1023x, com.android.billingclient.api.k0 k0Var) {
        this.f12606a = context;
        this.f12607b = interfaceC1018s;
        this.f12608c = k0Var;
    }

    static /* bridge */ /* synthetic */ com.android.billingclient.api.K a(com.android.billingclient.api.D0 d02) {
        d02.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ com.android.billingclient.api.InterfaceC1023x e(com.android.billingclient.api.D0 d02) {
        d02.getClass();
        return null;
    }

    final com.android.billingclient.api.InterfaceC1018s d() {
        return this.f12607b;
    }

    final void f(boolean z9) {
        android.content.IntentFilter intentFilter = new android.content.IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        android.content.IntentFilter intentFilter2 = new android.content.IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f12611f = z9;
        com.android.billingclient.api.C0 c02 = this.f12610e;
        android.content.Context context = this.f12606a;
        c02.a(context, intentFilter2);
        if (this.f12611f) {
            this.f12609d.b(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f12609d.a(context, intentFilter);
        }
    }
}
