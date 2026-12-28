package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.m3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1377m3 extends com.google.android.gms.internal.measurement.Z4 implements com.google.android.gms.internal.measurement.InterfaceC1476y5 {
    private static final com.google.android.gms.internal.measurement.C1377m3 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        com.google.android.gms.internal.measurement.C1377m3 c1377m3 = new com.google.android.gms.internal.measurement.C1377m3();
        zzb = c1377m3;
        com.google.android.gms.internal.measurement.Z4.z(com.google.android.gms.internal.measurement.C1377m3.class, c1377m3);
    }

    private C1377m3() {
    }

    public static com.google.android.gms.internal.measurement.C1314f3 F() {
        return (com.google.android.gms.internal.measurement.C1314f3) zzb.k();
    }

    public static com.google.android.gms.internal.measurement.C1377m3 I() {
        return zzb;
    }

    static /* synthetic */ void J(com.google.android.gms.internal.measurement.C1377m3 c1377m3, com.google.android.gms.internal.measurement.EnumC1332h3 enumC1332h3) {
        c1377m3.zzf = enumC1332h3.a();
        c1377m3.zzd |= 2;
    }

    static /* synthetic */ void M(com.google.android.gms.internal.measurement.C1377m3 c1377m3, int i9) {
        c1377m3.zzg = i9 - 1;
        c1377m3.zzd |= 4;
    }

    static /* synthetic */ void N(com.google.android.gms.internal.measurement.C1377m3 c1377m3, int i9) {
        c1377m3.zze = i9 - 1;
        c1377m3.zzd |= 1;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final java.lang.Object E(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.measurement.Z4.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.measurement.C1359k3.f17780a, "zzf", com.google.android.gms.internal.measurement.C1323g3.f17715a, "zzg", com.google.android.gms.internal.measurement.C1341i3.f17757a});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.measurement.C1377m3();
        }
        com.google.android.gms.internal.measurement.AbstractC1403p3 abstractC1403p3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.measurement.C1314f3(abstractC1403p3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }

    public final com.google.android.gms.internal.measurement.EnumC1332h3 G() {
        com.google.android.gms.internal.measurement.EnumC1332h3 b9 = com.google.android.gms.internal.measurement.EnumC1332h3.b(this.zzf);
        return b9 == null ? com.google.android.gms.internal.measurement.EnumC1332h3.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : b9;
    }

    public final int K() {
        int a9 = com.google.android.gms.internal.measurement.AbstractC1350j3.a(this.zzg);
        if (a9 == 0) {
            return 1;
        }
        return a9;
    }

    public final int L() {
        int a9 = com.google.android.gms.internal.measurement.AbstractC1368l3.a(this.zze);
        if (a9 == 0) {
            return 1;
        }
        return a9;
    }
}
