package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class S1 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.S1 zzb;
    private int zzd;
    private int zze;
    private boolean zzg;
    private java.lang.String zzf = "";
    private com.google.android.gms.internal.measurement.InterfaceC1316f5 zzh = com.google.android.gms.internal.measurement.Z4.t();

    static {
        com.google.android.gms.internal.measurement.S1 s12 = new com.google.android.gms.internal.measurement.S1();
        zzb = s12;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.S1.class, s12);
    }

    private S1() {
    }

    public static com.google.android.gms.internal.measurement.S1 H() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.measurement.Q1.f17524a, "zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.S1();
        }
        com.google.android.gms.internal.measurement.T1 t12 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.P1(t12);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzh.size();
    }

    public final java.lang.String I() {
        return this.zzf;
    }

    public final java.util.List J() {
        return this.zzh;
    }

    public final boolean K() {
        return this.zzg;
    }

    public final boolean L() {
        return (this.zzd & 4) != 0;
    }

    public final boolean M() {
        return (this.zzd & 2) != 0;
    }

    public final boolean N() {
        return (this.zzd & 1) != 0;
    }

    public final int O() {
        int a9 = com.google.android.gms.internal.measurement.R1.a(this.zze);
        if (a9 == 0) {
            return 1;
        }
        return a9;
    }
}
