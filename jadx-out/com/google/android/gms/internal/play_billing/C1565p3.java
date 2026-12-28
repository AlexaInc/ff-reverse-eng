package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.p3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1565p3 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.C1565p3 zzb;
    private int zzd;
    private com.google.android.gms.internal.play_billing.K1 zze = com.google.android.gms.internal.play_billing.F1.u();
    private java.lang.String zzf = "";
    private boolean zzg;

    static {
        com.google.android.gms.internal.play_billing.C1565p3 c1565p3 = new com.google.android.gms.internal.play_billing.C1565p3();
        zzb = c1565p3;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.C1565p3.class, c1565p3);
    }

    private C1565p3() {
    }

    static /* synthetic */ void C(com.google.android.gms.internal.play_billing.C1565p3 c1565p3, boolean z9) {
        c1565p3.zzd |= 2;
        c1565p3.zzg = z9;
    }

    public static com.google.android.gms.internal.play_billing.C1565p3 E() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new java.lang.Object[]{"zzd", "zze", com.google.android.gms.internal.play_billing.C1555n3.class, "zzf", "zzg"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.C1565p3();
        }
        com.google.android.gms.internal.play_billing.AbstractC1560o3 abstractC1560o3 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.C1540k3(abstractC1560o3);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
