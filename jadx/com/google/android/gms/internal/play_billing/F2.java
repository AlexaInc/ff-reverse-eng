package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F2 extends F1 implements InterfaceC1139c2 {
    private static final F2 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private P2 zzh;
    private int zzi;

    static {
        F2 f22 = new F2();
        zzb = f22;
        F1.z(F2.class, f22);
    }

    private F2() {
    }

    public static F2 C(byte[] bArr, C1228v1 c1228v1) {
        return (F2) F1.s(zzb, bArr, c1228v1);
    }

    static /* synthetic */ void E(F2 f22, U2 u22) {
        f22.zzi = u22.a();
        f22.zzd |= 4;
    }

    static /* synthetic */ void F(F2 f22, P2 p22) {
        p22.getClass();
        f22.zzh = p22;
        f22.zzd |= 2;
    }

    static /* synthetic */ void G(F2 f22, C1170i3 c1170i3) {
        c1170i3.getClass();
        f22.zzf = c1170i3;
        f22.zze = 4;
    }

    static /* synthetic */ void H(F2 f22, C1205p3 c1205p3) {
        c1205p3.getClass();
        f22.zzf = c1205p3;
        f22.zze = 7;
    }

    static /* synthetic */ void I(F2 f22, F3 f32) {
        f32.getClass();
        f22.zzf = f32;
        f22.zze = 6;
    }

    static /* synthetic */ void J(F2 f22, int i5) {
        f22.zzg = i5 - 1;
        f22.zzd |= 1;
    }

    public static D2 K() {
        return (D2) zzb.o();
    }

    public final C1205p3 D() {
        return this.zze == 7 ? (C1205p3) this.zzf : C1205p3.E();
    }

    @Override // com.google.android.gms.internal.play_billing.F1
    protected final Object i(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return F1.w(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", G2.f15211a, "zzh", C1170i3.class, "zzi", T2.f15411a, F3.class, C1205p3.class});
        }
        if (i6 == 3) {
            return new F2();
        }
        E2 e22 = null;
        if (i6 == 4) {
            return new D2(e22);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }
}
