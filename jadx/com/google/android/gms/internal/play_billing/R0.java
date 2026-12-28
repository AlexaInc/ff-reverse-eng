package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class R0 extends F1 implements InterfaceC1139c2 {
    private static final R0 zzb;
    private int zzd;
    private String zze = "";

    static {
        R0 r02 = new R0();
        zzb = r02;
        F1.z(R0.class, r02);
    }

    private R0() {
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i6 == 3) {
            return new R0();
        }
        S0 s02 = null;
        if (i6 == 4) {
            return new Q0(s02);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
