package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class T4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzr f15948a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15949b;

    T4(C1301h5 c1301h5, zzr zzrVar) {
        this.f15948a = zzrVar;
        this.f15949b = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2331f interfaceC2331f;
        C1301h5 c1301h5 = this.f15949b;
        interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().r().a("Failed to send consent settings to service");
            return;
        }
        try {
            zzr zzrVar = this.f15948a;
            AbstractC2546k.l(zzrVar);
            interfaceC2331f.E1(zzrVar);
            c1301h5.T();
        } catch (RemoteException e5) {
            this.f15949b.f16617a.b().r().b("Failed to send consent settings to the service", e5);
        }
    }
}
