package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.o2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1034o2 extends Z4 implements InterfaceC1116y5 {
    private static final C1034o2 zzb;
    private InterfaceC0956f5 zzd = Z4.t();

    static {
        C1034o2 c1034o2 = new C1034o2();
        zzb = c1034o2;
        Z4.z(C1034o2.class, c1034o2);
    }

    private C1034o2() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzd"});
        }
        if (i6 == 3) {
            return new C1034o2();
        }
        AbstractC1105x2 abstractC1105x2 = null;
        if (i6 == 4) {
            return new C1025n2(abstractC1105x2);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
