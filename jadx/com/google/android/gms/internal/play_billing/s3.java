package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class s3 extends F1 implements InterfaceC1139c2 {
    private static final s3 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private C1135b3 zzg;
    private C1150e3 zzh;

    static {
        s3 s3Var = new s3();
        zzb = s3Var;
        F1.z(s3.class, s3Var);
    }

    private s3() {
    }

    static /* synthetic */ void C(s3 s3Var, F2 f22) {
        s3Var.zzf = f22;
        s3Var.zze = 2;
    }

    static /* synthetic */ void D(s3 s3Var, K2 k22) {
        s3Var.zzf = k22;
        s3Var.zze = 3;
    }

    static /* synthetic */ void E(s3 s3Var, S2 s22) {
        s22.getClass();
        s3Var.zzf = s22;
        s3Var.zze = 7;
    }

    static /* synthetic */ void F(s3 s3Var, C1135b3 c1135b3) {
        c1135b3.getClass();
        s3Var.zzg = c1135b3;
        s3Var.zzd |= 1;
    }

    static /* synthetic */ void G(s3 s3Var, y3 y3Var) {
        y3Var.getClass();
        s3Var.zzf = y3Var;
        s3Var.zze = 8;
    }

    static /* synthetic */ void H(s3 s3Var, C3 c32) {
        s3Var.zzf = c32;
        s3Var.zze = 4;
    }

    public static C1210q3 I() {
        return (C1210q3) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", F2.class, K2.class, C3.class, Y2.class, "zzh", S2.class, y3.class});
        }
        if (i6 == 3) {
            return new s3();
        }
        r3 r3Var = null;
        if (i6 == 4) {
            return new C1210q3(r3Var);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
