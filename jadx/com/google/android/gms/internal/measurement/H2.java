package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class H2 extends Z4 implements InterfaceC1116y5 {
    private static final H2 zzb;
    private int zzd;
    private int zze;
    private C0927c3 zzf;
    private C0927c3 zzg;
    private boolean zzh;

    static {
        H2 h22 = new H2();
        zzb = h22;
        Z4.z(H2.class, h22);
    }

    private H2() {
    }

    public static G2 G() {
        return (G2) zzb.k();
    }

    static /* synthetic */ void K(H2 h22, int i5) {
        h22.zzd |= 1;
        h22.zze = i5;
    }

    static /* synthetic */ void L(H2 h22, C0927c3 c0927c3) {
        c0927c3.getClass();
        h22.zzf = c0927c3;
        h22.zzd |= 2;
    }

    static /* synthetic */ void M(H2 h22, boolean z5) {
        h22.zzd |= 8;
        h22.zzh = z5;
    }

    static /* synthetic */ void N(H2 h22, C0927c3 c0927c3) {
        h22.zzg = c0927c3;
        h22.zzd |= 4;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i6 == 3) {
            return new H2();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new G2(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zze;
    }

    public final C0927c3 I() {
        C0927c3 c0927c3 = this.zzf;
        return c0927c3 == null ? C0927c3.L() : c0927c3;
    }

    public final C0927c3 J() {
        C0927c3 c0927c3 = this.zzg;
        return c0927c3 == null ? C0927c3.L() : c0927c3;
    }

    public final boolean O() {
        return this.zzh;
    }

    public final boolean P() {
        return (this.zzd & 1) != 0;
    }

    public final boolean Q() {
        return (this.zzd & 8) != 0;
    }

    public final boolean R() {
        return (this.zzd & 4) != 0;
    }
}
