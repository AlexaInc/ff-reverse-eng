package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.i2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1340i2 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.C1340i2 zzb;
    private int zzd;
    private java.lang.String zze = "";
    private com.google.android.gms.internal.measurement.InterfaceC1316f5 zzf = com.google.android.gms.internal.measurement.Z4.t();
    private boolean zzg;

    static {
        com.google.android.gms.internal.measurement.C1340i2 c1340i2 = new com.google.android.gms.internal.measurement.C1340i2();
        zzb = c1340i2;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.C1340i2.class, c1340i2);
    }

    private C1340i2() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new java.lang.Object[]{"zzd", "zze", "zzf", com.google.android.gms.internal.measurement.C1425s2.class, "zzg"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.C1340i2();
        }
        com.google.android.gms.internal.measurement.AbstractC1465x2 abstractC1465x2 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.C1331h2(abstractC1465x2);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final java.lang.String G() {
        return this.zze;
    }
}
