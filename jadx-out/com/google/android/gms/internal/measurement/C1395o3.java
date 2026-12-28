package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.o3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1395o3 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.C1395o3 zzb;
    private int zzd;
    private long zze;
    private java.lang.String zzf = "";
    private java.lang.String zzg = "";
    private long zzh;
    private float zzi;
    private double zzj;

    static {
        com.google.android.gms.internal.measurement.C1395o3 c1395o3 = new com.google.android.gms.internal.measurement.C1395o3();
        zzb = c1395o3;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.C1395o3.class, c1395o3);
    }

    private C1395o3() {
    }

    public static com.google.android.gms.internal.measurement.C1386n3 J() {
        return (com.google.android.gms.internal.measurement.C1386n3) zzb.k();
    }

    static /* synthetic */ void N(com.google.android.gms.internal.measurement.C1395o3 c1395o3) {
        c1395o3.zzd &= -33;
        c1395o3.zzj = 0.0d;
    }

    static /* synthetic */ void O(com.google.android.gms.internal.measurement.C1395o3 c1395o3) {
        c1395o3.zzd &= -9;
        c1395o3.zzh = 0L;
    }

    static /* synthetic */ void P(com.google.android.gms.internal.measurement.C1395o3 c1395o3) {
        c1395o3.zzd &= -5;
        c1395o3.zzg = zzb.zzg;
    }

    static /* synthetic */ void Q(com.google.android.gms.internal.measurement.C1395o3 c1395o3, double d9) {
        c1395o3.zzd |= 32;
        c1395o3.zzj = d9;
    }

    static /* synthetic */ void R(com.google.android.gms.internal.measurement.C1395o3 c1395o3, long j9) {
        c1395o3.zzd |= 8;
        c1395o3.zzh = j9;
    }

    static /* synthetic */ void S(com.google.android.gms.internal.measurement.C1395o3 c1395o3, java.lang.String str) {
        str.getClass();
        c1395o3.zzd |= 2;
        c1395o3.zzf = str;
    }

    static /* synthetic */ void T(com.google.android.gms.internal.measurement.C1395o3 c1395o3, long j9) {
        c1395o3.zzd |= 1;
        c1395o3.zze = j9;
    }

    static /* synthetic */ void U(com.google.android.gms.internal.measurement.C1395o3 c1395o3, java.lang.String str) {
        str.getClass();
        c1395o3.zzd |= 4;
        c1395o3.zzg = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.C1395o3();
        }
        com.google.android.gms.internal.measurement.AbstractC1403p3 abstractC1403p3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.C1386n3(abstractC1403p3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final double F() {
        return this.zzj;
    }

    public final float G() {
        return this.zzi;
    }

    public final long H() {
        return this.zzh;
    }

    public final long I() {
        return this.zze;
    }

    public final java.lang.String L() {
        return this.zzf;
    }

    public final java.lang.String M() {
        return this.zzg;
    }

    public final boolean V() {
        return (this.zzd & 32) != 0;
    }

    public final boolean W() {
        return (this.zzd & 16) != 0;
    }

    public final boolean X() {
        return (this.zzd & 8) != 0;
    }

    public final boolean Y() {
        return (this.zzd & 1) != 0;
    }

    public final boolean Z() {
        return (this.zzd & 4) != 0;
    }
}
