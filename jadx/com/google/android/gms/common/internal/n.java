package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class n extends s {

    /* renamed from: d, reason: collision with root package name */
    public final int f12910d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f12911e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC0816b f12912f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected n(AbstractC0816b abstractC0816b, int i5, Bundle bundle) {
        super(abstractC0816b, Boolean.TRUE);
        Objects.requireNonNull(abstractC0816b);
        this.f12912f = abstractC0816b;
        this.f12910d = i5;
        this.f12911e = bundle;
    }

    @Override // com.google.android.gms.common.internal.s
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        int i5 = this.f12910d;
        if (i5 != 0) {
            this.f12912f.X(1, null);
            Bundle bundle = this.f12911e;
            f(new ConnectionResult(i5, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (e()) {
                return;
            }
            this.f12912f.X(1, null);
            f(new ConnectionResult(8, null));
        }
    }

    protected abstract boolean e();

    protected abstract void f(ConnectionResult connectionResult);
}
