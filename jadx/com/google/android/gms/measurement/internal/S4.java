package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class S4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzr f15936a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15937b;

    S4(C1301h5 c1301h5, zzr zzrVar) {
        this.f15936a = zzrVar;
        this.f15937b = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2331f interfaceC2331f;
        C1301h5 c1301h5 = this.f15937b;
        interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().r().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            zzr zzrVar = this.f15936a;
            AbstractC2546k.l(zzrVar);
            interfaceC2331f.x0(zzrVar);
            c1301h5.T();
        } catch (RemoteException e5) {
            this.f15937b.f16617a.b().r().b("Failed to send measurementEnabled to the service", e5);
        }
    }
}
