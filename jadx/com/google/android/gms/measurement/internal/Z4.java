package com.google.android.gms.measurement.internal;

import r4.InterfaceC2331f;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Z4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC2331f f16099a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC1294g5 f16100b;

    Z4(ServiceConnectionC1294g5 serviceConnectionC1294g5, InterfaceC2331f interfaceC2331f) {
        this.f16099a = interfaceC2331f;
        this.f16100b = serviceConnectionC1294g5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC1294g5 serviceConnectionC1294g5 = this.f16100b;
        synchronized (serviceConnectionC1294g5) {
            try {
                serviceConnectionC1294g5.f16198a = false;
                C1301h5 c1301h5 = serviceConnectionC1294g5.f16200c;
                if (!c1301h5.N()) {
                    c1301h5.f16617a.b().v().a("Connected to service");
                    c1301h5.J(this.f16099a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
