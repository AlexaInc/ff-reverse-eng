package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V1 extends T1 {
    V1() {
    }

    private static void i(Object obj, U1 u12) {
        ((T0) obj).zzrq = u12;
    }

    @Override // com.google.android.gms.internal.drive.T1
    final /* synthetic */ void a(Object obj, o2 o2Var) {
        ((U1) obj).e(o2Var);
    }

    @Override // com.google.android.gms.internal.drive.T1
    final /* synthetic */ void b(Object obj, o2 o2Var) {
        ((U1) obj).b(o2Var);
    }

    @Override // com.google.android.gms.internal.drive.T1
    final void c(Object obj) {
        ((T0) obj).zzrq.f();
    }

    @Override // com.google.android.gms.internal.drive.T1
    final /* synthetic */ void d(Object obj, Object obj2) {
        i(obj, (U1) obj2);
    }

    @Override // com.google.android.gms.internal.drive.T1
    final /* synthetic */ Object e(Object obj, Object obj2) {
        U1 u12 = (U1) obj;
        U1 u13 = (U1) obj2;
        return u13.equals(U1.h()) ? u12 : U1.a(u12, u13);
    }

    @Override // com.google.android.gms.internal.drive.T1
    final /* synthetic */ int f(Object obj) {
        return ((U1) obj).g();
    }

    @Override // com.google.android.gms.internal.drive.T1
    final /* synthetic */ Object g(Object obj) {
        return ((T0) obj).zzrq;
    }

    @Override // com.google.android.gms.internal.drive.T1
    final /* synthetic */ int h(Object obj) {
        return ((U1) obj).i();
    }
}
