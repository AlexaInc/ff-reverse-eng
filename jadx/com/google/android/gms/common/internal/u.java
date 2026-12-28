package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import j$.util.Objects;
import z3.InterfaceC2542g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class u implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final int f12921a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC0816b f12922b;

    public u(AbstractC0816b abstractC0816b, int i5) {
        Objects.requireNonNull(abstractC0816b);
        this.f12922b = abstractC0816b;
        this.f12921a = i5;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC0816b abstractC0816b = this.f12922b;
        if (iBinder == null) {
            abstractC0816b.Z(16);
            return;
        }
        synchronized (abstractC0816b.b0()) {
            try {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC0816b.c0((queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC2542g)) ? new o(iBinder) : (InterfaceC2542g) queryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12922b.V(0, null, this.f12921a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC0816b abstractC0816b = this.f12922b;
        synchronized (abstractC0816b.b0()) {
            abstractC0816b.c0(null);
        }
        AbstractC0816b abstractC0816b2 = this.f12922b;
        int i5 = this.f12921a;
        Handler handler = abstractC0816b2.f12874l;
        handler.sendMessage(handler.obtainMessage(6, i5, 1));
    }
}
