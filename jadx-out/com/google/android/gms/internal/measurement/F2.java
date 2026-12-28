package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class F2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.F2 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        com.google.android.gms.internal.measurement.F2 f22 = new com.google.android.gms.internal.measurement.F2();
        zzb = f22;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.F2.class, f22);
    }

    private F2() {
    }

    public static com.google.android.gms.internal.measurement.E2 F() {
        return (com.google.android.gms.internal.measurement.E2) zzb.k();
    }

    public static com.google.android.gms.internal.measurement.F2 H() {
        return zzb;
    }

    static /* synthetic */ void I(com.google.android.gms.internal.measurement.F2 f22, boolean z9) {
        f22.zzd |= 32;
        f22.zzj = z9;
    }

    static /* synthetic */ void J(com.google.android.gms.internal.measurement.F2 f22, boolean z9) {
        f22.zzd |= 16;
        f22.zzi = z9;
    }

    static /* synthetic */ void K(com.google.android.gms.internal.measurement.F2 f22, boolean z9) {
        f22.zzd |= 1;
        f22.zze = z9;
    }

    static /* synthetic */ void L(com.google.android.gms.internal.measurement.F2 f22, boolean z9) {
        f22.zzd |= 64;
        f22.zzk = z9;
    }

    static /* synthetic */ void M(com.google.android.gms.internal.measurement.F2 f22, boolean z9) {
        f22.zzd |= 2;
        f22.zzf = z9;
    }

    static /* synthetic */ void N(com.google.android.gms.internal.measurement.F2 f22, boolean z9) {
        f22.zzd |= 4;
        f22.zzg = z9;
    }

    static /* synthetic */ void O(com.google.android.gms.internal.measurement.F2 f22, boolean z9) {
        f22.zzd |= 8;
        f22.zzh = z9;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.F2();
        }
        com.google.android.gms.internal.measurement.AbstractC1403p3 abstractC1403p3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.E2(abstractC1403p3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final boolean P() {
        return this.zzj;
    }

    public final boolean Q() {
        return this.zzi;
    }

    public final boolean R() {
        return this.zze;
    }

    public final boolean S() {
        return this.zzk;
    }

    public final boolean T() {
        return this.zzf;
    }

    public final boolean U() {
        return this.zzg;
    }

    public final boolean V() {
        return this.zzh;
    }
}
