package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class L2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.L2 zzb;
    private int zzd;
    private com.google.android.gms.internal.measurement.InterfaceC1316f5 zze = com.google.android.gms.internal.measurement.Z4.t();
    private java.lang.String zzf = "";
    private long zzg;
    private long zzh;
    private int zzi;

    static {
        com.google.android.gms.internal.measurement.L2 l22 = new com.google.android.gms.internal.measurement.L2();
        zzb = l22;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.L2.class, l22);
    }

    private L2() {
    }

    public static com.google.android.gms.internal.measurement.K2 J() {
        return (com.google.android.gms.internal.measurement.K2) zzb.k();
    }

    static /* synthetic */ void O(com.google.android.gms.internal.measurement.L2 l22, java.lang.Iterable iterable) {
        l22.Z();
        com.google.android.gms.internal.measurement.AbstractC1412q4.f(iterable, l22.zze);
    }

    static /* synthetic */ void P(com.google.android.gms.internal.measurement.L2 l22, com.google.android.gms.internal.measurement.P2 p22) {
        p22.getClass();
        l22.Z();
        l22.zze.add(p22);
    }

    static /* synthetic */ void R(com.google.android.gms.internal.measurement.L2 l22, int i9) {
        l22.Z();
        l22.zze.remove(i9);
    }

    static /* synthetic */ void S(com.google.android.gms.internal.measurement.L2 l22, java.lang.String str) {
        str.getClass();
        l22.zzd |= 1;
        l22.zzf = str;
    }

    static /* synthetic */ void T(com.google.android.gms.internal.measurement.L2 l22, int i9, com.google.android.gms.internal.measurement.P2 p22) {
        p22.getClass();
        l22.Z();
        l22.zze.set(i9, p22);
    }

    static /* synthetic */ void U(com.google.android.gms.internal.measurement.L2 l22, long j9) {
        l22.zzd |= 4;
        l22.zzh = j9;
    }

    static /* synthetic */ void V(com.google.android.gms.internal.measurement.L2 l22, long j9) {
        l22.zzd |= 2;
        l22.zzg = j9;
    }

    private final void Z() {
        com.google.android.gms.internal.measurement.InterfaceC1316f5 interfaceC1316f5 = this.zze;
        if (interfaceC1316f5.a()) {
            return;
        }
        this.zze = com.google.android.gms.internal.measurement.Z4.u(interfaceC1316f5);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.measurement.P2.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.L2();
        }
        com.google.android.gms.internal.measurement.AbstractC1403p3 abstractC1403p3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.K2(abstractC1403p3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzi;
    }

    public final int G() {
        return this.zze.size();
    }

    public final long H() {
        return this.zzh;
    }

    public final long I() {
        return this.zzg;
    }

    public final com.google.android.gms.internal.measurement.P2 L(int i9) {
        return (com.google.android.gms.internal.measurement.P2) this.zze.get(i9);
    }

    public final java.lang.String M() {
        return this.zzf;
    }

    public final java.util.List N() {
        return this.zze;
    }

    public final boolean W() {
        return (this.zzd & 8) != 0;
    }

    public final boolean X() {
        return (this.zzd & 4) != 0;
    }

    public final boolean Y() {
        return (this.zzd & 2) != 0;
    }
}
