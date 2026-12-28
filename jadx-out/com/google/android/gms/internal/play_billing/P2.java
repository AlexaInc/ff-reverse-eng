package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class P2 extends com.google.android.gms.internal.play_billing.F1 implements com.google.android.gms.internal.play_billing.InterfaceC1499c2 {
    private static final com.google.android.gms.internal.play_billing.P2 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private java.lang.String zzf = "";
    private java.lang.String zzh = "";

    static {
        com.google.android.gms.internal.play_billing.P2 p22 = new com.google.android.gms.internal.play_billing.P2();
        zzb = p22;
        com.google.android.gms.internal.play_billing.F1.z(com.google.android.gms.internal.play_billing.P2.class, p22);
    }

    private P2() {
    }

    static /* synthetic */ void C(com.google.android.gms.internal.play_billing.P2 p22, java.lang.String str) {
        p22.zzd |= 8;
        p22.zzh = str;
    }

    static /* synthetic */ void D(com.google.android.gms.internal.play_billing.P2 p22, java.lang.String str) {
        str.getClass();
        p22.zzd |= 2;
        p22.zzf = str;
    }

    static /* synthetic */ void E(com.google.android.gms.internal.play_billing.P2 p22, int i9) {
        p22.zzd |= 16;
        p22.zzi = i9;
    }

    static /* synthetic */ void F(com.google.android.gms.internal.play_billing.P2 p22, com.google.android.gms.internal.play_billing.N2 n22) {
        p22.zzg = n22.a();
        p22.zzd |= 4;
    }

    static /* synthetic */ void G(com.google.android.gms.internal.play_billing.P2 p22, int i9) {
        p22.zzd |= 1;
        p22.zze = i9;
    }

    public static com.google.android.gms.internal.play_billing.L2 H() {
        return (com.google.android.gms.internal.play_billing.L2) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10 = i9 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return com.google.android.gms.internal.play_billing.F1.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new java.lang.Object[]{"zzd", "zze", "zzf", "zzg", com.google.android.gms.internal.play_billing.M2.f18328a, "zzh", "zzi"});
        }
        if (i10 == 3) {
            return new com.google.android.gms.internal.play_billing.P2();
        }
        com.google.android.gms.internal.play_billing.O2 o22 = null;
        if (i10 == 4) {
            return new com.google.android.gms.internal.play_billing.L2(o22);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
