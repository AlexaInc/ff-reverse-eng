package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class B2 extends Z4 implements InterfaceC1116y5 {
    private static final B2 zzb;
    private int zzd;
    private long zzh;
    private long zzl;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";

    static {
        B2 b22 = new B2();
        zzb = b22;
        Z4.z(B2.class, b22);
    }

    private B2() {
    }

    public static A2 P() {
        return (A2) zzb.k();
    }

    public static B2 R() {
        return zzb;
    }

    static /* synthetic */ void Y(B2 b22) {
        b22.zzd &= -5;
        b22.zzg = zzb.zzg;
    }

    static /* synthetic */ void Z(B2 b22) {
        b22.zzd &= -3;
        b22.zzf = zzb.zzf;
    }

    static /* synthetic */ void a0(B2 b22) {
        b22.zzd &= -2;
        b22.zze = zzb.zze;
    }

    static /* synthetic */ void b0(B2 b22) {
        b22.zzd &= -65;
        b22.zzk = zzb.zzk;
    }

    static /* synthetic */ void c0(B2 b22) {
        b22.zzd &= -33;
        b22.zzj = zzb.zzj;
    }

    static /* synthetic */ void d0(B2 b22) {
        b22.zzd &= -17;
        b22.zzi = zzb.zzi;
    }

    static /* synthetic */ void e0(B2 b22, String str) {
        b22.zzd |= 4;
        b22.zzg = str;
    }

    static /* synthetic */ void f0(B2 b22, String str) {
        b22.zzd |= 2;
        b22.zzf = str;
    }

    static /* synthetic */ void g0(B2 b22, String str) {
        b22.zzd |= 1;
        b22.zze = str;
    }

    static /* synthetic */ void h0(B2 b22, long j5) {
        b22.zzd |= 8;
        b22.zzh = j5;
    }

    static /* synthetic */ void i0(B2 b22, long j5) {
        b22.zzd |= 128;
        b22.zzl = j5;
    }

    static /* synthetic */ void j0(B2 b22, String str) {
        b22.zzd |= 64;
        b22.zzk = str;
    }

    static /* synthetic */ void k0(B2 b22, String str) {
        b22.zzd |= 32;
        b22.zzj = str;
    }

    static /* synthetic */ void l0(B2 b22, String str) {
        b22.zzd |= 16;
        b22.zzi = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i6 == 3) {
            return new B2();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new A2(abstractC1043p3);
        }
        if (i6 == 5) {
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

    public final String S() {
        return this.zzg;
    }

    public final String T() {
        return this.zzf;
    }

    public final String U() {
        return this.zze;
    }

    public final String V() {
        return this.zzk;
    }

    public final String W() {
        return this.zzj;
    }

    public final String X() {
        return this.zzi;
    }
}
