package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class m extends X3.s {

    /* renamed from: g, reason: collision with root package name */
    protected final com.google.android.gms.tasks.TaskCompletionSource f16682g;

    m(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f16682g = taskCompletionSource;
    }

    public void Y0(android.content.Intent intent) {
        o(new com.google.android.gms.common.api.Status(10));
    }

    @Override // X3.t
    public final void o(com.google.android.gms.common.api.Status status) {
        this.f16682g.d(z3.AbstractC3509a.a(status));
    }

    public void z1(com.google.android.gms.games.internal.v2.appshortcuts.zzh zzhVar) {
        o(new com.google.android.gms.common.api.Status(10));
    }
}
