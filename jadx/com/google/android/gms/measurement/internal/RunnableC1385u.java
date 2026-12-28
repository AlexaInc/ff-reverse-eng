package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class RunnableC1385u implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC1403w3 f16611a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC1392v f16612b;

    RunnableC1385u(AbstractC1392v abstractC1392v, InterfaceC1403w3 interfaceC1403w3) {
        this.f16611a = interfaceC1403w3;
        this.f16612b = abstractC1392v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1403w3 interfaceC1403w3 = this.f16611a;
        interfaceC1403w3.a();
        if (C1281f.a()) {
            interfaceC1403w3.f().A(this);
            return;
        }
        AbstractC1392v abstractC1392v = this.f16612b;
        boolean e5 = abstractC1392v.e();
        abstractC1392v.f16623c = 0L;
        if (e5) {
            abstractC1392v.c();
        }
    }
}
