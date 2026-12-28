package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class v3 extends F1 implements InterfaceC1139c2 {
    private static final v3 zzb;
    private int zzd;
    private int zzf;
    private K1 zze = F1.u();
    private String zzg = "";

    static {
        v3 v3Var = new v3();
        zzb = v3Var;
        F1.z(v3.class, v3Var);
    }

    private v3() {
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဈ\u0001", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i6 == 3) {
            return new v3();
        }
        u3 u3Var = null;
        if (i6 == 4) {
            return new t3(u3Var);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
