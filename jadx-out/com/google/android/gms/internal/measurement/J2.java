package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class J2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.J2 zzb;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        com.google.android.gms.internal.measurement.J2 j22 = new com.google.android.gms.internal.measurement.J2();
        zzb = j22;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.J2.class, j22);
    }

    private J2() {
    }

    public static com.google.android.gms.internal.measurement.I2 H() {
        return (com.google.android.gms.internal.measurement.I2) zzb.k();
    }

    static /* synthetic */ void J(com.google.android.gms.internal.measurement.J2 j22, long j9) {
        j22.zzd |= 2;
        j22.zzf = j9;
    }

    static /* synthetic */ void K(com.google.android.gms.internal.measurement.J2 j22, int i9) {
        j22.zzd |= 1;
        j22.zze = i9;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new java.lang.Object[]{"zzd", "zze", "zzf"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.J2();
        }
        com.google.android.gms.internal.measurement.AbstractC1403p3 abstractC1403p3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.I2(abstractC1403p3);
        }
        if (i10 == 5) {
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
