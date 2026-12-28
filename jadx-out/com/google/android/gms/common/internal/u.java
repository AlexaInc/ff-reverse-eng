package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class u implements android.content.ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final int f16004a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.internal.AbstractC1176b f16005b;

    public u(com.google.android.gms.common.internal.AbstractC1176b abstractC1176b, int i9) {
        j$.util.Objects.requireNonNull(abstractC1176b);
        this.f16005b = abstractC1176b;
        this.f16004a = i9;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName componentName, android.os.IBinder iBinder) {
        com.google.android.gms.common.internal.AbstractC1176b abstractC1176b = this.f16005b;
        if (iBinder == null) {
            abstractC1176b.Z(16);
            return;
        }
        synchronized (abstractC1176b.b0()) {
            try {
                android.os.IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC1176b.c0((queryLocalInterface == null || !(queryLocalInterface instanceof z3.InterfaceC3515g)) ? new com.google.android.gms.common.internal.o(iBinder) : (z3.InterfaceC3515g) queryLocalInterface);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        this.f16005b.V(0, null, this.f16004a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName componentName) {
        com.google.android.gms.common.internal.AbstractC1176b abstractC1176b = this.f16005b;
        synchronized (abstractC1176b.b0()) {
            abstractC1176b.c0(null);
        }
        com.google.android.gms.common.internal.AbstractC1176b abstractC1176b2 = this.f16005b;
        int i9 = this.f16004a;
        android.os.Handler handler = abstractC1176b2.f15957l;
        handler.sendMessage(handler.obtainMessage(6, i9, 1));
    }
}
