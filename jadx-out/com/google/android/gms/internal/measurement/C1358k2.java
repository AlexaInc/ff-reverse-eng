package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1358k2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.C1358k2 zzb;
    private int zzd;
    private java.lang.String zze = "";
    private boolean zzf;
    private boolean zzg;
    private int zzh;

    static {
        com.google.android.gms.internal.measurement.C1358k2 c1358k2 = new com.google.android.gms.internal.measurement.C1358k2();
        zzb = c1358k2;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.C1358k2.class, c1358k2);
    }

    private C1358k2() {
    }

    static /* synthetic */ void I(com.google.android.gms.internal.measurement.C1358k2 c1358k2, java.lang.String str) {
        str.getClass();
        c1358k2.zzd |= 1;
        c1358k2.zze = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.C1358k2();
        }
        com.google.android.gms.internal.measurement.AbstractC1465x2 abstractC1465x2 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.C1349j2(abstractC1465x2);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzh;
    }

    public final java.lang.String H() {
        return this.zze;
    }

    public final boolean J() {
        return this.zzf;
    }

    public final boolean K() {
        return this.zzg;
    }

    public final boolean L() {
        return (this.zzd & 2) != 0;
    }

    public final boolean M() {
        return (this.zzd & 4) != 0;
    }

    public final boolean N() {
        return (this.zzd & 8) != 0;
    }
}
