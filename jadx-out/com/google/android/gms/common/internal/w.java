package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class w extends com.google.android.gms.common.internal.n {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.internal.AbstractC1176b f16008g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(com.google.android.gms.common.internal.AbstractC1176b abstractC1176b, int i9, android.os.Bundle bundle) {
        super(abstractC1176b, i9, bundle);
        j$.util.Objects.requireNonNull(abstractC1176b);
        this.f16008g = abstractC1176b;
    }

    @Override // com.google.android.gms.common.internal.n
    protected final boolean e() {
        this.f16008g.f15961p.a(com.google.android.gms.common.ConnectionResult.f15721f);
        return true;
    }

    @Override // com.google.android.gms.common.internal.n
    protected final void f(com.google.android.gms.common.ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.AbstractC1176b abstractC1176b = this.f16008g;
        if (abstractC1176b.t() && abstractC1176b.a0()) {
            abstractC1176b.Z(16);
        } else {
            abstractC1176b.f15961p.a(connectionResult);
            abstractC1176b.L(connectionResult);
        }
    }
}
