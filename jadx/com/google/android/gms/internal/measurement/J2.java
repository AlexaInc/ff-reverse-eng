package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J2 extends Z4 implements InterfaceC1116y5 {
    private static final J2 zzb;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        J2 j22 = new J2();
        zzb = j22;
        Z4.z(J2.class, j22);
    }

    private J2() {
    }

    public static I2 H() {
        return (I2) zzb.k();
    }

    static /* synthetic */ void J(J2 j22, long j5) {
        j22.zzd |= 2;
        j22.zzf = j5;
    }

    static /* synthetic */ void K(J2 j22, int i5) {
        j22.zzd |= 1;
        j22.zze = i5;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i6 == 3) {
            return new J2();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new I2(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zze;
    }

    public final long G() {
        return this.zzf;
    }

    public final boolean L() {
        return (this.zzd & 2) != 0;
    }

    public final boolean M() {
        return (this.zzd & 1) != 0;
    }
}
