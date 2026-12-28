package com.google.android.gms.measurement.internal;

import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class G4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzr f15821a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f15822b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzqb f15823c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15824d;

    G4(C1301h5 c1301h5, zzr zzrVar, boolean z5, zzqb zzqbVar) {
        this.f15821a = zzrVar;
        this.f15822b = z5;
        this.f15823c = zzqbVar;
        this.f15824d = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2331f interfaceC2331f;
        C1301h5 c1301h5 = this.f15824d;
        interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().r().a("Discarding data. Failed to set user property");
            return;
        }
        zzr zzrVar = this.f15821a;
        AbstractC2546k.l(zzrVar);
        c1301h5.C(interfaceC2331f, this.f15822b ? null : this.f15823c, zzrVar);
        c1301h5.T();
    }
}
