package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class K2 extends F1 implements InterfaceC1139c2 {
    private static final K2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        K2 k22 = new K2();
        zzb = k22;
        F1.z(K2.class, k22);
    }

    private K2() {
    }

    static /* synthetic */ void D(K2 k22, U2 u22) {
        k22.zzh = u22.a();
        k22.zzd |= 2;
    }

    static /* synthetic */ void E(K2 k22, C1170i3 c1170i3) {
        c1170i3.getClass();
        k22.zzf = c1170i3;
        k22.zze = 2;
    }

    static /* synthetic */ void F(K2 k22, C1205p3 c1205p3) {
        c1205p3.getClass();
        k22.zzf = c1205p3;
        k22.zze = 4;
    }

    static /* synthetic */ void G(K2 k22, F3 f32) {
        f32.getClass();
        k22.zzf = f32;
        k22.zze = 3;
    }

    static /* synthetic */ void H(K2 k22, int i5) {
        k22.zzg = i5 - 1;
        k22.zzd |= 1;
    }

    public static H2 I() {
        return (H2) zzb.o();
    }

    public final C1205p3 C() {
        return this.zze == 4 ? (C1205p3) this.zzf : C1205p3.E();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", G2.f15211a, C1170i3.class, F3.class, C1205p3.class, "zzh", T2.f15411a});
        }
        if (i6 == 3) {
            return new K2();
        }
        J2 j22 = null;
        if (i6 == 4) {
            return new H2(j22);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
