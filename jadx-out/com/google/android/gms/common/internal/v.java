package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class v extends com.google.android.gms.common.internal.n {

    /* renamed from: g, reason: collision with root package name */
    public final android.os.IBinder f16006g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.internal.AbstractC1176b f16007h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(com.google.android.gms.common.internal.AbstractC1176b abstractC1176b, int i9, android.os.IBinder iBinder, android.os.Bundle bundle) {
        super(abstractC1176b, i9, bundle);
        j$.util.Objects.requireNonNull(abstractC1176b);
        this.f16007h = abstractC1176b;
        this.f16006g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.n
    protected final boolean e() {
        try {
            android.os.IBinder iBinder = this.f16006g;
            z3.AbstractC3519k.l(iBinder);
            java.lang.String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            com.google.android.gms.common.internal.AbstractC1176b abstractC1176b = this.f16007h;
            if (!abstractC1176b.E().equals(interfaceDescriptor)) {
                java.lang.String E9 = abstractC1176b.E();
                java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(E9).length() + 34 + java.lang.String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(E9);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                android.util.Log.w("GmsClient", sb.toString());
                return false;
            }
            android.os.IInterface s9 = abstractC1176b.s(this.f16006g);
            if (s9 == null || !(abstractC1176b.Y(2, 4, s9) || abstractC1176b.Y(3, 4, s9))) {
                return false;
            }
            abstractC1176b.h0(null);
            com.google.android.gms.common.internal.AbstractC1176b.a e02 = abstractC1176b.e0();
            android.os.Bundle x9 = abstractC1176b.x();
            if (e02 == null) {
                return true;
            }
            abstractC1176b.e0().k(x9);
            return true;
        } catch (android.os.RemoteException unused) {
            android.util.Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // com.google.android.gms.common.internal.n
    protected final void f(com.google.android.gms.common.ConnectionResult connectionResult) {
        com.google.android.gms.common.internal.AbstractC1176b abstractC1176b = this.f16007h;
        if (abstractC1176b.f0() != null) {
            abstractC1176b.f0().g(connectionResult);
        }
        abstractC1176b.L(connectionResult);
    }
}
