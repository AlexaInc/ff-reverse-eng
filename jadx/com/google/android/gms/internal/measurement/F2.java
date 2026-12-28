package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F2 extends Z4 implements InterfaceC1116y5 {
    private static final F2 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        F2 f22 = new F2();
        zzb = f22;
        Z4.z(F2.class, f22);
    }

    private F2() {
    }

    public static E2 F() {
        return (E2) zzb.k();
    }

    public static F2 H() {
        return zzb;
    }

    static /* synthetic */ void I(F2 f22, boolean z5) {
        f22.zzd |= 32;
        f22.zzj = z5;
    }

    static /* synthetic */ void J(F2 f22, boolean z5) {
        f22.zzd |= 16;
        f22.zzi = z5;
    }

    static /* synthetic */ void K(F2 f22, boolean z5) {
        f22.zzd |= 1;
        f22.zze = z5;
    }

    static /* synthetic */ void L(F2 f22, boolean z5) {
        f22.zzd |= 64;
        f22.zzk = z5;
    }

    static /* synthetic */ void M(F2 f22, boolean z5) {
        f22.zzd |= 2;
        f22.zzf = z5;
    }

    static /* synthetic */ void N(F2 f22, boolean z5) {
        f22.zzd |= 4;
        f22.zzg = z5;
    }

    static /* synthetic */ void O(F2 f22, boolean z5) {
        f22.zzd |= 8;
        f22.zzh = z5;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i6 == 3) {
            return new F2();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new E2(abstractC1043p3);
        }
        if (i6 == 5) {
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
