package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import r4.InterfaceC2331f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class O4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1397v4 f15878a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15879b;

    O4(C1301h5 c1301h5, C1397v4 c1397v4) {
        this.f15878a = c1397v4;
        this.f15879b = c1301h5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2331f interfaceC2331f;
        C1301h5 c1301h5 = this.f15879b;
        interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().r().a("Failed to send current screen to service");
            return;
        }
        try {
            C1397v4 c1397v4 = this.f15878a;
            if (c1397v4 == null) {
                interfaceC2331f.I1(0L, null, null, c1301h5.f16617a.c().getPackageName());
            } else {
                interfaceC2331f.I1(c1397v4.f16627c, c1397v4.f16625a, c1397v4.f16626b, c1301h5.f16617a.c().getPackageName());
            }
            c1301h5.T();
        } catch (RemoteException e5) {
            this.f15879b.f16617a.b().r().b("Failed to send current screen to the service", e5);
        }
    }
}
