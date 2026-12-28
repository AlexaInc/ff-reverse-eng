package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.o3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1035o3 extends Z4 implements InterfaceC1116y5 {
    private static final C1035o3 zzb;
    private int zzd;
    private long zze;
    private String zzf = "";
    private String zzg = "";
    private long zzh;
    private float zzi;
    private double zzj;

    static {
        C1035o3 c1035o3 = new C1035o3();
        zzb = c1035o3;
        Z4.z(C1035o3.class, c1035o3);
    }

    private C1035o3() {
    }

    public static C1026n3 J() {
        return (C1026n3) zzb.k();
    }

    static /* synthetic */ void N(C1035o3 c1035o3) {
        c1035o3.zzd &= -33;
        c1035o3.zzj = 0.0d;
    }

    static /* synthetic */ void O(C1035o3 c1035o3) {
        c1035o3.zzd &= -9;
        c1035o3.zzh = 0L;
    }

    static /* synthetic */ void P(C1035o3 c1035o3) {
        c1035o3.zzd &= -5;
        c1035o3.zzg = zzb.zzg;
    }

    static /* synthetic */ void Q(C1035o3 c1035o3, double d5) {
        c1035o3.zzd |= 32;
        c1035o3.zzj = d5;
    }

    static /* synthetic */ void R(C1035o3 c1035o3, long j5) {
        c1035o3.zzd |= 8;
        c1035o3.zzh = j5;
    }

    static /* synthetic */ void S(C1035o3 c1035o3, String str) {
        str.getClass();
        c1035o3.zzd |= 2;
        c1035o3.zzf = str;
    }

    static /* synthetic */ void T(C1035o3 c1035o3, long j5) {
        c1035o3.zzd |= 1;
        c1035o3.zze = j5;
    }

    static /* synthetic */ void U(C1035o3 c1035o3, String str) {
        str.getClass();
        c1035o3.zzd |= 4;
        c1035o3.zzg = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i6 == 3) {
            return new C1035o3();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new C1026n3(abstractC1043p3);
        }
        if (i6 == 5) {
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

    public final String L() {
        return this.zzf;
    }

    public final String M() {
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
