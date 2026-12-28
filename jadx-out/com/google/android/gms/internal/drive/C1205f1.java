package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.f1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1205f1 extends com.google.android.gms.internal.drive.AbstractC1196c1 {
    private C1205f1() {
        super();
    }

    private static com.google.android.gms.internal.drive.V0 e(java.lang.Object obj, long j9) {
        return (com.google.android.gms.internal.drive.V0) com.google.android.gms.internal.drive.a2.G(obj, j9);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1196c1
    final void a(java.lang.Object obj, long j9) {
        e(obj, j9).A1();
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1196c1
    final void b(java.lang.Object obj, java.lang.Object obj2, long j9) {
        com.google.android.gms.internal.drive.V0 e9 = e(obj, j9);
        com.google.android.gms.internal.drive.V0 e10 = e(obj2, j9);
        int size = e9.size();
        int size2 = e10.size();
        if (size > 0 && size2 > 0) {
            if (!e9.g1()) {
                e9 = e9.w1(size2 + size);
            }
            e9.addAll(e10);
        }
        if (size > 0) {
            e10 = e9;
        }
        com.google.android.gms.internal.drive.a2.g(obj, j9, e10);
    }
}
