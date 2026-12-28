package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P2 extends F1 implements InterfaceC1139c2 {
    private static final P2 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private String zzf = "";
    private String zzh = "";

    static {
        P2 p22 = new P2();
        zzb = p22;
        F1.z(P2.class, p22);
    }

    private P2() {
    }

    static /* synthetic */ void C(P2 p22, String str) {
        p22.zzd |= 8;
        p22.zzh = str;
    }

    static /* synthetic */ void D(P2 p22, String str) {
        str.getClass();
        p22.zzd |= 2;
        p22.zzf = str;
    }

    static /* synthetic */ void E(P2 p22, int i5) {
        p22.zzd |= 16;
        p22.zzi = i5;
    }

    static /* synthetic */ void F(P2 p22, N2 n22) {
        p22.zzg = n22.a();
        p22.zzd |= 4;
    }

    static /* synthetic */ void G(P2 p22, int i5) {
        p22.zzd |= 1;
        p22.zze = i5;
    }

    public static L2 H() {
        return (L2) zzb.o();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", M2.f15245a, "zzh", "zzi"});
        }
        if (i6 == 3) {
            return new P2();
        }
        O2 o22 = null;
        if (i6 == 4) {
            return new L2(o22);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
