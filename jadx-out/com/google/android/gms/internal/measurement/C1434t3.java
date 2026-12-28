package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.t3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1434t3 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.C1434t3 zzb;
    private int zzd;
    private java.lang.String zze = "";
    private com.google.android.gms.internal.measurement.InterfaceC1316f5 zzf = com.google.android.gms.internal.measurement.Z4.t();

    static {
        com.google.android.gms.internal.measurement.C1434t3 c1434t3 = new com.google.android.gms.internal.measurement.C1434t3();
        zzb = c1434t3;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.C1434t3.class, c1434t3);
    }

    private C1434t3() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new java.lang.Object[]{"zzd", "zze", "zzf", com.google.android.gms.internal.measurement.C1482z3.class});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.C1434t3();
        }
        com.google.android.gms.internal.measurement.B3 b32 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.C1426s3(b32);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final java.lang.String G() {
        return this.zze;
    }

    public final java.util.List H() {
        return this.zzf;
    }
}
