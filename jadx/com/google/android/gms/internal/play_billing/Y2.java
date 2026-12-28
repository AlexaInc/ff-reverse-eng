package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Y2 extends F1 implements InterfaceC1139c2 {
    private static final Y2 zzb;
    private int zzd;
    private int zzf;
    private P2 zzi;
    private boolean zzj;
    private boolean zzk;
    private String zze = "";
    private J1 zzg = F1.t();
    private K1 zzh = F1.u();

    static {
        Y2 y22 = new Y2();
        zzb = y22;
        F1.z(Y2.class, y22);
    }

    private Y2() {
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{"zzd", "zze", "zzf", W2.f15430a, "zzg", T2.f15411a, "zzh", v3.class, "zzi", "zzj", "zzk"});
        }
        if (i6 == 3) {
            return new Y2();
        }
        X2 x22 = null;
        if (i6 == 4) {
            return new V2(x22);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
