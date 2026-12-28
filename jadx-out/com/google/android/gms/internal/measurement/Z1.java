package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class Z1 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.Z1 zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        com.google.android.gms.internal.measurement.Z1 z12 = new com.google.android.gms.internal.measurement.Z1();
        zzb = z12;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.Z1.class, z12);
    }

    private Z1() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            com.google.android.gms.internal.measurement.InterfaceC1289c5 interfaceC1289c5 = com.google.android.gms.internal.measurement.C1286c2.f17678a;
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new java.lang.Object[]{"zzd", "zze", interfaceC1289c5, "zzf", interfaceC1289c5});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.Z1();
        }
        com.google.android.gms.internal.measurement.AbstractC1465x2 abstractC1465x2 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.Y1(abstractC1465x2);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int G() {
        int a9 = com.google.android.gms.internal.measurement.AbstractC1295d2.a(this.zzf);
        if (a9 == 0) {
            return 1;
        }
        return a9;
    }

    public final int H() {
        int a9 = com.google.android.gms.internal.measurement.AbstractC1295d2.a(this.zze);
        if (a9 == 0) {
            return 1;
        }
        return a9;
    }
}
