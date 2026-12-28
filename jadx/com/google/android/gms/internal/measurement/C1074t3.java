package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.t3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1074t3 extends Z4 implements InterfaceC1116y5 {
    private static final C1074t3 zzb;
    private int zzd;
    private String zze = "";
    private InterfaceC0956f5 zzf = Z4.t();

    static {
        C1074t3 c1074t3 = new C1074t3();
        zzb = c1074t3;
        Z4.z(C1074t3.class, c1074t3);
    }

    private C1074t3() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", C1122z3.class});
        }
        if (i6 == 3) {
            return new C1074t3();
        }
        B3 b32 = null;
        if (i6 == 4) {
            return new C1066s3(b32);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final String G() {
        return this.zze;
    }

    public final List H() {
        return this.zzf;
    }
}
