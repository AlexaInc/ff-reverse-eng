package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class N4 extends AbstractC1392v {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ C1301h5 f15872e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    N4(C1301h5 c1301h5, InterfaceC1403w3 interfaceC1403w3) {
        super(interfaceC1403w3);
        this.f15872e = c1301h5;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1392v
    public final void c() {
        C1301h5 c1301h5 = this.f15872e;
        c1301h5.h();
        if (c1301h5.N()) {
            c1301h5.f16617a.b().v().a("Inactivity, disconnecting from the service");
            c1301h5.q();
        }
    }
}
