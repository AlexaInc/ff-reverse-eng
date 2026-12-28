package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class M0 extends F1 implements InterfaceC1139c2 {
    private static final M0 zzb;
    private int zzd;
    private R0 zze;
    private R0 zzf;
    private int zzg;

    static {
        M0 m02 = new M0();
        zzb = m02;
        F1.z(M0.class, m02);
    }

    private M0() {
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", U0.a()});
        }
        if (i6 == 3) {
            return new M0();
        }
        P0 p02 = null;
        if (i6 == 4) {
            return new L0(p02);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
