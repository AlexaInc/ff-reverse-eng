package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.r3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1058r3 extends Z4 implements InterfaceC1116y5 {
    private static final C1058r3 zzb;
    private InterfaceC0956f5 zzd = Z4.t();

    static {
        C1058r3 c1058r3 = new C1058r3();
        zzb = c1058r3;
        Z4.z(C1058r3.class, c1058r3);
    }

    private C1058r3() {
    }

    public static C1058r3 H() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C1074t3.class});
        }
        if (i6 == 3) {
            return new C1058r3();
        }
        B3 b32 = null;
        if (i6 == 4) {
            return new C1051q3(b32);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzd.size();
    }

    public final List I() {
        return this.zzd;
    }
}
