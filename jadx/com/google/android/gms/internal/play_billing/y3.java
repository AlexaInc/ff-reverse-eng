package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class y3 extends F1 implements InterfaceC1139c2 {
    private static final y3 zzb;
    private int zzd;
    private P2 zze;
    private long zzf;

    static {
        y3 y3Var = new y3();
        zzb = y3Var;
        F1.z(y3.class, y3Var);
    }

    private y3() {
    }

    static /* synthetic */ void C(y3 y3Var, P2 p22) {
        p22.getClass();
        y3Var.zze = p22;
        y3Var.zzd |= 1;
    }

    static /* synthetic */ void D(y3 y3Var, long j5) {
        y3Var.zzd |= 2;
        y3Var.zzf = j5;
    }

    public static w3 E() {
        return (w3) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new y3();
        }
        x3 x3Var = null;
        if (i6 == 4) {
            return new w3(x3Var);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
