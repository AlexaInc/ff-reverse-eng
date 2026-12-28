package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.ArrayList;
import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class X4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f16067a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f16068b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzr f16069c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.B0 f16070d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1301h5 f16071e;

    X4(C1301h5 c1301h5, String str, String str2, zzr zzrVar, com.google.android.gms.internal.measurement.B0 b02) {
        this.f16067a = str;
        this.f16068b = str2;
        this.f16069c = zzrVar;
        this.f16070d = b02;
        this.f16071e = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.internal.measurement.B0 b02;
        f6 Q5;
        C1301h5 c1301h5;
        InterfaceC2331f interfaceC2331f;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                c1301h5 = this.f16071e;
                interfaceC2331f = c1301h5.f16331d;
            } catch (RemoteException e5) {
                this.f16071e.f16617a.b().r().d("Failed to get conditional properties; remote exception", this.f16067a, this.f16068b, e5);
            }
            if (interfaceC2331f == null) {
                X2 x22 = c1301h5.f16617a;
                x22.b().r().c("Failed to get conditional properties; not connected to service", this.f16067a, this.f16068b);
                Q5 = x22.Q();
                b02 = this.f16070d;
                Q5.I(b02, arrayList);
            }
            zzr zzrVar = this.f16069c;
            AbstractC2546k.l(zzrVar);
            arrayList = f6.y(interfaceC2331f.F1(this.f16067a, this.f16068b, zzrVar));
            c1301h5.T();
            C1301h5 c1301h52 = this.f16071e;
            b02 = this.f16070d;
            Q5 = c1301h52.f16617a.Q();
            Q5.I(b02, arrayList);
        } catch (Throwable th) {
            C1301h5 c1301h53 = this.f16071e;
            c1301h53.f16617a.Q().I(this.f16070d, arrayList);
            throw th;
        }
    }
}
