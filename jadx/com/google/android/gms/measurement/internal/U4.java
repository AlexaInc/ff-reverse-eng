package com.google.android.gms.measurement.internal;

import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class U4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzr f15967a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f15968b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzbh f15969c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15970d;

    U4(C1301h5 c1301h5, boolean z5, zzr zzrVar, boolean z6, zzbh zzbhVar, String str) {
        this.f15967a = zzrVar;
        this.f15968b = z6;
        this.f15969c = zzbhVar;
        this.f15970d = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2331f interfaceC2331f;
        C1301h5 c1301h5 = this.f15970d;
        interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().r().a("Discarding data. Failed to send event to service");
            return;
        }
        zzr zzrVar = this.f15967a;
        AbstractC2546k.l(zzrVar);
        c1301h5.C(interfaceC2331f, this.f15968b ? null : this.f15969c, zzrVar);
        c1301h5.T();
    }
}
