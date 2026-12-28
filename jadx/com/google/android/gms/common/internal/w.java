package com.google.android.gms.common.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w extends n {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ AbstractC0816b f12925g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(AbstractC0816b abstractC0816b, int i5, Bundle bundle) {
        super(abstractC0816b, i5, bundle);
        Objects.requireNonNull(abstractC0816b);
        this.f12925g = abstractC0816b;
    }

    @Override // com.google.android.gms.common.internal.n
    protected final boolean e() {
        this.f12925g.f12878p.a(ConnectionResult.f12638f);
        return true;
    }

    @Override // com.google.android.gms.common.internal.n
    protected final void f(ConnectionResult connectionResult) {
        AbstractC0816b abstractC0816b = this.f12925g;
        if (abstractC0816b.t() && abstractC0816b.a0()) {
            abstractC0816b.Z(16);
        } else {
            abstractC0816b.f12878p.a(connectionResult);
            abstractC0816b.L(connectionResult);
        }
    }
}
