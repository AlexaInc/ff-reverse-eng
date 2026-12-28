package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class r extends f4.p {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.internal.AbstractC1176b f15998b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(com.google.android.gms.common.internal.AbstractC1176b abstractC1176b, android.os.Looper looper) {
        super(looper);
        j$.util.Objects.requireNonNull(abstractC1176b);
        this.f15998b = abstractC1176b;
    }

    private static final void a(android.os.Message message) {
        com.google.android.gms.common.internal.s sVar = (com.google.android.gms.common.internal.s) message.obj;
        if (sVar != null) {
            sVar.c();
        }
    }

    private static final boolean b(android.os.Message message) {
        int i9 = message.what;
        return i9 == 2 || i9 == 1 || i9 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(android.os.Message message) {
        com.google.android.gms.common.internal.AbstractC1176b abstractC1176b = this.f15998b;
        if (abstractC1176b.f15945D.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i9 = message.what;
        if ((i9 == 1 || i9 == 7 || ((i9 == 4 && !abstractC1176b.t()) || message.what == 5)) && !abstractC1176b.d()) {
            a(message);
            return;
        }
        int i10 = message.what;
        if (i10 == 4) {
            abstractC1176b.h0(new com.google.android.gms.common.ConnectionResult(message.arg2));
            if (abstractC1176b.a0() && !abstractC1176b.i0()) {
                abstractC1176b.X(3, null);
                return;
            }
            com.google.android.gms.common.ConnectionResult g02 = abstractC1176b.g0() != null ? abstractC1176b.g0() : new com.google.android.gms.common.ConnectionResult(8);
            abstractC1176b.f15961p.a(g02);
            abstractC1176b.L(g02);
            return;
        }
        if (i10 == 5) {
            com.google.android.gms.common.ConnectionResult g03 = abstractC1176b.g0() != null ? abstractC1176b.g0() : new com.google.android.gms.common.ConnectionResult(8);
            abstractC1176b.f15961p.a(g03);
            abstractC1176b.L(g03);
            return;
        }
        if (i10 == 3) {
            java.lang.Object obj = message.obj;
            com.google.android.gms.common.ConnectionResult connectionResult = new com.google.android.gms.common.ConnectionResult(message.arg2, obj instanceof android.app.PendingIntent ? (android.app.PendingIntent) obj : null);
            abstractC1176b.f15961p.a(connectionResult);
            abstractC1176b.L(connectionResult);
            return;
        }
        if (i10 == 6) {
            abstractC1176b.X(5, null);
            if (abstractC1176b.e0() != null) {
                abstractC1176b.e0().f(message.arg2);
            }
            abstractC1176b.M(message.arg2);
            abstractC1176b.Y(5, 1, null);
            return;
        }
        if (i10 == 2 && !abstractC1176b.i()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((com.google.android.gms.common.internal.s) message.obj).b();
            return;
        }
        int i11 = message.what;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(i11).length() + 34);
        sb.append("Don't know how to handle message: ");
        sb.append(i11);
        android.util.Log.wtf("GmsClient", sb.toString(), new java.lang.Exception());
    }
}
