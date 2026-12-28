package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.w2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1457w2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.C1457w2 zzb;
    private int zzd;
    private int zzh;
    private java.lang.String zze = "";
    private java.lang.String zzf = "";
    private java.lang.String zzg = "";
    private java.lang.String zzi = "";

    static {
        com.google.android.gms.internal.measurement.C1457w2 c1457w2 = new com.google.android.gms.internal.measurement.C1457w2();
        zzb = c1457w2;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.C1457w2.class, c1457w2);
    }

    private C1457w2() {
    }

    public static com.google.android.gms.internal.measurement.C1457w2 H() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.C1457w2();
        }
        com.google.android.gms.internal.measurement.AbstractC1465x2 abstractC1465x2 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.C1449v2(abstractC1465x2);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzh;
    }

    public final java.lang.String I() {
        return this.zzf;
    }

    public final java.lang.String J() {
        return this.zzi;
    }

    public final java.lang.String K() {
        return this.zze;
    }
}
