package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.z3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1482z3 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.C1482z3 zzb;
    private int zzd;
    private int zze;
    private com.google.android.gms.internal.measurement.InterfaceC1316f5 zzf = com.google.android.gms.internal.measurement.Z4.t();
    private java.lang.String zzg = "";
    private java.lang.String zzh = "";
    private boolean zzi;
    private double zzj;

    static {
        com.google.android.gms.internal.measurement.C1482z3 c1482z3 = new com.google.android.gms.internal.measurement.C1482z3();
        zzb = c1482z3;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.C1482z3.class, c1482z3);
    }

    private C1482z3() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.measurement.C1466x3.f18017a, "zzf", com.google.android.gms.internal.measurement.C1482z3.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.C1482z3();
        }
        com.google.android.gms.internal.measurement.B3 b32 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.C1458w3(b32);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final double F() {
        return this.zzj;
    }

    public final java.lang.String H() {
        return this.zzg;
    }

    public final java.lang.String I() {
        return this.zzh;
    }

    public final java.util.List J() {
        return this.zzf;
    }

    public final boolean K() {
        return this.zzi;
    }

    public final boolean L() {
        return (this.zzd & 8) != 0;
    }

    public final boolean M() {
        return (this.zzd & 16) != 0;
    }

    public final boolean N() {
        return (this.zzd & 4) != 0;
    }

    public final int O() {
        int a9 = com.google.android.gms.internal.measurement.AbstractC1474y3.a(this.zze);
        if (a9 == 0) {
            return 1;
        }
        return a9;
    }
}
