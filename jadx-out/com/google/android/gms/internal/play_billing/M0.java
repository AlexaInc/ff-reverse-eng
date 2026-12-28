package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class M0 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.M0 zzb;
    private int zzd;
    private com.google.android.gms.internal.play_billing.R0 zze;
    private com.google.android.gms.internal.play_billing.R0 zzf;
    private int zzg;

    static {
        com.google.android.gms.internal.play_billing.M0 m02 = new com.google.android.gms.internal.play_billing.M0();
        zzb = m02;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.M0.class, m02);
    }

    private M0() {
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg", com.google.android.gms.internal.play_billing.U0.a()});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.M0();
        }
        com.google.android.gms.internal.play_billing.P0 p02 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.L0(p02);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
