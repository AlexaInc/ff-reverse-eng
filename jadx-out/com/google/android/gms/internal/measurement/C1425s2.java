package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.s2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1425s2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.C1425s2 zzb;
    private int zzd;
    private java.lang.String zze = "";
    private java.lang.String zzf = "";

    static {
        com.google.android.gms.internal.measurement.C1425s2 c1425s2 = new com.google.android.gms.internal.measurement.C1425s2();
        zzb = c1425s2;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.C1425s2.class, c1425s2);
    }

    private C1425s2() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new java.lang.Object[]{"zzd", "zze", "zzf"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.C1425s2();
        }
        com.google.android.gms.internal.measurement.AbstractC1465x2 abstractC1465x2 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.C1417r2(abstractC1465x2);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
