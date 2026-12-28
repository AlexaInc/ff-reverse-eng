package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class v3 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.v3 zzb;
    private int zzd;
    private int zzf;
    private com.google.android.gms.internal.play_billing.K1 zze = com.google.android.gms.internal.play_billing.F1.u();
    private java.lang.String zzg = "";

    static {
        com.google.android.gms.internal.play_billing.v3 v3Var = new com.google.android.gms.internal.play_billing.v3();
        zzb = v3Var;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.v3.class, v3Var);
    }

    private v3() {
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.v3();
        }
        com.google.android.gms.internal.play_billing.u3 u3Var = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.t3(u3Var);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
