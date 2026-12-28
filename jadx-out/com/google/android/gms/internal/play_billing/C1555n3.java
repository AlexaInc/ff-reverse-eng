package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.n3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1555n3 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.C1555n3 zzb;
    private int zzd;
    private int zze;
    private java.lang.String zzf = "";

    static {
        com.google.android.gms.internal.play_billing.C1555n3 c1555n3 = new com.google.android.gms.internal.play_billing.C1555n3();
        zzb = c1555n3;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.C1555n3.class, c1555n3);
    }

    private C1555n3() {
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.play_billing.C1550m3.f18616a, "zzf"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.C1555n3();
        }
        com.google.android.gms.internal.play_billing.AbstractC1560o3 abstractC1560o3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.C1545l3(abstractC1560o3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
