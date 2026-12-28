package com.google.android.gms.measurement.internal;

import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzr f15977a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f15978b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzai f15979c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15980d;

    V4(C1301h5 c1301h5, boolean z5, zzr zzrVar, boolean z6, zzai zzaiVar, zzai zzaiVar2) {
        this.f15977a = zzrVar;
        this.f15978b = z6;
        this.f15979c = zzaiVar;
        this.f15980d = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2331f interfaceC2331f;
        C1301h5 c1301h5 = this.f15980d;
        interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().r().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        zzr zzrVar = this.f15977a;
        AbstractC2546k.l(zzrVar);
        c1301h5.C(interfaceC2331f, this.f15978b ? null : this.f15979c, zzrVar);
        c1301h5.T();
    }
}
