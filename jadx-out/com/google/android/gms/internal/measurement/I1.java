package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class I1 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.I1 zzb;
    private int zzd;
    private com.google.android.gms.internal.measurement.S1 zze;
    private com.google.android.gms.internal.measurement.M1 zzf;
    private boolean zzg;
    private java.lang.String zzh = "";

    static {
        com.google.android.gms.internal.measurement.I1 i12 = new com.google.android.gms.internal.measurement.I1();
        zzb = i12;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.I1.class, i12);
    }

    private I1() {
    }

    public static com.google.android.gms.internal.measurement.I1 G() {
        return zzb;
    }

    static /* synthetic */ void K(com.google.android.gms.internal.measurement.I1 i12, java.lang.String str) {
        i12.zzd |= 8;
        i12.zzh = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.I1();
        }
        com.google.android.gms.internal.measurement.T1 t12 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.H1(t12);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final com.google.android.gms.internal.measurement.M1 H() {
        com.google.android.gms.internal.measurement.M1 m12 = this.zzf;
        return m12 == null ? com.google.android.gms.internal.measurement.M1.G() : m12;
    }

    public final com.google.android.gms.internal.measurement.S1 I() {
        com.google.android.gms.internal.measurement.S1 s12 = this.zze;
        return s12 == null ? com.google.android.gms.internal.measurement.S1.H() : s12;
    }

    public final java.lang.String J() {
        return this.zzh;
    }

    public final boolean L() {
        return this.zzg;
    }

    public final boolean M() {
        return (this.zzd & 4) != 0;
    }

    public final boolean N() {
        return (this.zzd & 2) != 0;
    }

    public final boolean O() {
        return (this.zzd & 8) != 0;
    }

    public final boolean P() {
        return (this.zzd & 1) != 0;
    }
}
