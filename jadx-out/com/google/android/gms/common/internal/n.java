package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class n extends com.google.android.gms.common.internal.s {

    /* renamed from: d, reason: collision with root package name */
    public final int f15993d;

    /* renamed from: e, reason: collision with root package name */
    public final android.os.Bundle f15994e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.internal.AbstractC1176b f15995f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected n(com.google.android.gms.common.internal.AbstractC1176b abstractC1176b, int i9, android.os.Bundle bundle) {
        super(abstractC1176b, java.lang.Boolean.TRUE);
        j$.util.Objects.requireNonNull(abstractC1176b);
        this.f15995f = abstractC1176b;
        this.f15993d = i9;
        this.f15994e = bundle;
    }

    @Override // com.google.android.gms.common.internal.s
    protected final /* bridge */ /* synthetic */ void a(java.lang.Object obj) {
        int i9 = this.f15993d;
        if (i9 != 0) {
            this.f15995f.X(1, null);
            android.os.Bundle bundle = this.f15994e;
            f(new com.google.android.gms.common.ConnectionResult(i9, bundle != null ? (android.app.PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (e()) {
                return;
            }
            this.f15995f.X(1, null);
            f(new com.google.android.gms.common.ConnectionResult(8, null));
        }
    }

    protected abstract boolean e();

    protected abstract void f(com.google.android.gms.common.ConnectionResult connectionResult);
}
