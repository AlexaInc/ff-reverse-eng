package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class B2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.B2 zzb;
    private int zzd;
    private long zzh;
    private long zzl;
    private java.lang.String zze = "";
    private java.lang.String zzf = "";
    private java.lang.String zzg = "";
    private java.lang.String zzi = "";
    private java.lang.String zzj = "";
    private java.lang.String zzk = "";

    static {
        com.google.android.gms.internal.measurement.B2 b22 = new com.google.android.gms.internal.measurement.B2();
        zzb = b22;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.B2.class, b22);
    }

    private B2() {
    }

    public static com.google.android.gms.internal.measurement.A2 P() {
        return (com.google.android.gms.internal.measurement.A2) zzb.k();
    }

    public static com.google.android.gms.internal.measurement.B2 R() {
        return zzb;
    }

    static /* synthetic */ void Y(com.google.android.gms.internal.measurement.B2 b22) {
        b22.zzd &= -5;
        b22.zzg = zzb.zzg;
    }

    static /* synthetic */ void Z(com.google.android.gms.internal.measurement.B2 b22) {
        b22.zzd &= -3;
        b22.zzf = zzb.zzf;
    }

    static /* synthetic */ void a0(com.google.android.gms.internal.measurement.B2 b22) {
        b22.zzd &= -2;
        b22.zze = zzb.zze;
    }

    static /* synthetic */ void b0(com.google.android.gms.internal.measurement.B2 b22) {
        b22.zzd &= -65;
        b22.zzk = zzb.zzk;
    }

    static /* synthetic */ void c0(com.google.android.gms.internal.measurement.B2 b22) {
        b22.zzd &= -33;
        b22.zzj = zzb.zzj;
    }

    static /* synthetic */ void d0(com.google.android.gms.internal.measurement.B2 b22) {
        b22.zzd &= -17;
        b22.zzi = zzb.zzi;
    }

    static /* synthetic */ void e0(com.google.android.gms.internal.measurement.B2 b22, java.lang.String str) {
        b22.zzd |= 4;
        b22.zzg = str;
    }

    static /* synthetic */ void f0(com.google.android.gms.internal.measurement.B2 b22, java.lang.String str) {
        b22.zzd |= 2;
        b22.zzf = str;
    }

    static /* synthetic */ void g0(com.google.android.gms.internal.measurement.B2 b22, java.lang.String str) {
        b22.zzd |= 1;
        b22.zze = str;
    }

    static /* synthetic */ void h0(com.google.android.gms.internal.measurement.B2 b22, long j9) {
        b22.zzd |= 8;
        b22.zzh = j9;
    }

    static /* synthetic */ void i0(com.google.android.gms.internal.measurement.B2 b22, long j9) {
        b22.zzd |= 128;
        b22.zzl = j9;
    }

    static /* synthetic */ void j0(com.google.android.gms.internal.measurement.B2 b22, java.lang.String str) {
        b22.zzd |= 64;
        b22.zzk = str;
    }

    static /* synthetic */ void k0(com.google.android.gms.internal.measurement.B2 b22, java.lang.String str) {
        b22.zzd |= 32;
        b22.zzj = str;
    }

    static /* synthetic */ void l0(com.google.android.gms.internal.measurement.B2 b22, java.lang.String str) {
        b22.zzd |= 16;
        b22.zzi = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.B2();
        }
        com.google.android.gms.internal.measurement.AbstractC1403p3 abstractC1403p3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.A2(abstractC1403p3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final boolean F() {
        return (this.zzd & 4) != 0;
    }

    public final boolean G() {
        return (this.zzd & 2) != 0;
    }

    public final boolean H() {
        return (this.zzd & 1) != 0;
    }

    public final boolean I() {
        return (this.zzd & 8) != 0;
    }

    public final boolean J() {
        return (this.zzd & 128) != 0;
    }

    public final boolean K() {
        return (this.zzd & 64) != 0;
    }

    public final boolean L() {
        return (this.zzd & 32) != 0;
    }

    public final boolean M() {
        return (this.zzd & 16) != 0;
    }

    public final long N() {
        return this.zzh;
    }

    public final long O() {
        return this.zzl;
    }

    public final java.lang.String S() {
        return this.zzg;
    }

    public final java.lang.String T() {
        return this.zzf;
    }

    public final java.lang.String U() {
        return this.zze;
    }

    public final java.lang.String V() {
        return this.zzk;
    }

    public final java.lang.String W() {
        return this.zzj;
    }

    public final java.lang.String X() {
        return this.zzi;
    }
}
