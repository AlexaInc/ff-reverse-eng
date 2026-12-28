package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class M4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzr f15865a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15866b;

    M4(C1301h5 c1301h5, zzr zzrVar) {
        this.f15865a = zzrVar;
        this.f15866b = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2331f interfaceC2331f;
        C1301h5 c1301h5 = this.f15866b;
        interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().w().a("Failed to send app backgrounded");
            return;
        }
        try {
            zzr zzrVar = this.f15865a;
            AbstractC2546k.l(zzrVar);
            interfaceC2331f.p1(zzrVar);
            c1301h5.T();
        } catch (RemoteException e5) {
            this.f15866b.f16617a.b().r().b("Failed to send app backgrounded to the service", e5);
        }
    }
}
