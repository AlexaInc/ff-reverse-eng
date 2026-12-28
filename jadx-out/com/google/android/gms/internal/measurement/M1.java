package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class M1 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.M1 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private java.lang.String zzg = "";
    private java.lang.String zzh = "";
    private java.lang.String zzi = "";

    static {
        com.google.android.gms.internal.measurement.M1 m12 = new com.google.android.gms.internal.measurement.M1();
        zzb = m12;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.M1.class, m12);
    }

    private M1() {
    }

    public static com.google.android.gms.internal.measurement.M1 G() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.measurement.K1.f17391a, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.M1();
        }
        com.google.android.gms.internal.measurement.T1 t12 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.J1(t12);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final java.lang.String H() {
        return this.zzg;
    }

    public final java.lang.String I() {
        return this.zzi;
    }

    public final java.lang.String J() {
        return this.zzh;
    }

    public final boolean K() {
        return this.zzf;
    }

    public final boolean L() {
        return (this.zzd & 1) != 0;
    }

    public final boolean M() {
        return (this.zzd & 4) != 0;
    }

    public final boolean N() {
        return (this.zzd & 2) != 0;
    }

    public final boolean O() {
        return (this.zzd & 16) != 0;
    }

    public final boolean P() {
        return (this.zzd & 8) != 0;
    }

    public final int Q() {
        int a9 = com.google.android.gms.internal.measurement.L1.a(this.zze);
        if (a9 == 0) {
            return 1;
        }
        return a9;
    }
}
