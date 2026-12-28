package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.f1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0845f1 extends AbstractC0836c1 {
    private C0845f1() {
        super();
    }

    private static V0 e(Object obj, long j5) {
        return (V0) a2.G(obj, j5);
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0836c1
    final void a(Object obj, long j5) {
        e(obj, j5).A1();
    }

    @Override // com.google.android.gms.internal.drive.AbstractC0836c1
    final void b(Object obj, Object obj2, long j5) {
        V0 e5 = e(obj, j5);
        V0 e6 = e(obj2, j5);
        int size = e5.size();
        int size2 = e6.size();
        if (size > 0 && size2 > 0) {
            if (!e5.g1()) {
                e5 = e5.w1(size2 + size);
            }
            e5.addAll(e6);
        }
        if (size > 0) {
            e6 = e5;
        }
        a2.g(obj, j5, e6);
    }
}
