package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class N2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.N2 zzb;
    private int zzd;
    private java.lang.String zze = "";
    private long zzf;

    static {
        com.google.android.gms.internal.measurement.N2 n22 = new com.google.android.gms.internal.measurement.N2();
        zzb = n22;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.N2.class, n22);
    }

    private N2() {
    }

    public static com.google.android.gms.internal.measurement.M2 F() {
        return (com.google.android.gms.internal.measurement.M2) zzb.k();
    }

    static /* synthetic */ void H(com.google.android.gms.internal.measurement.N2 n22, long j9) {
        n22.zzd |= 2;
        n22.zzf = j9;
    }

    static /* synthetic */ void I(com.google.android.gms.internal.measurement.N2 n22, java.lang.String str) {
        str.getClass();
        n22.zzd |= 1;
        n22.zze = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new java.lang.Object[]{"zzd", "zze", "zzf"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.N2();
        }
        com.google.android.gms.internal.measurement.AbstractC1403p3 abstractC1403p3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.M2(abstractC1403p3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
