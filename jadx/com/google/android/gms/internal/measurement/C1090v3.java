package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.v3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1090v3 extends Z4 implements InterfaceC1116y5 {
    private static final C1090v3 zzb;
    private int zzd;
    private InterfaceC0956f5 zze = Z4.t();
    private C1058r3 zzf;

    static {
        C1090v3 c1090v3 = new C1090v3();
        zzb = c1090v3;
        Z4.z(C1090v3.class, c1090v3);
    }

    private C1090v3() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzd", "zze", C1122z3.class, "zzf"});
        }
        if (i6 == 3) {
            return new C1090v3();
        }
        B3 b32 = null;
        if (i6 == 4) {
            return new C1082u3(b32);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final C1058r3 F() {
        C1058r3 c1058r3 = this.zzf;
        return c1058r3 == null ? C1058r3.H() : c1058r3;
    }

    public final List H() {
        return this.zze;
    }
}
