package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class I2 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final String f15833a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ J2 f15834b;

    I2(J2 j22, String str) {
        this.f15834b = j22;
        this.f15833a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f15834b.f15841a.b().w().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.U g5 = com.google.android.gms.internal.measurement.T.g(iBinder);
            if (g5 == null) {
                this.f15834b.f15841a.b().w().a("Install Referrer Service implementation was not found");
                return;
            }
            X2 x22 = this.f15834b.f15841a;
            x22.b().v().a("Install Referrer Service connected");
            x22.f().A(new H2(this, g5, this));
        } catch (RuntimeException e5) {
            this.f15834b.f15841a.b().w().b("Exception occurred while calling Install Referrer API", e5);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f15834b.f15841a.b().v().a("Install Referrer Service disconnected");
    }
}
