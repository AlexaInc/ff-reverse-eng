package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class M1 extends Z4 implements InterfaceC1116y5 {
    private static final M1 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        M1 m12 = new M1();
        zzb = m12;
        Z4.z(M1.class, m12);
    }

    private M1() {
    }

    public static M1 G() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzd", "zze", K1.f14308a, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i6 == 3) {
            return new M1();
        }
        T1 t12 = null;
        if (i6 == 4) {
            return new J1(t12);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final String H() {
        return this.zzg;
    }

    public final String I() {
        return this.zzi;
    }

    public final String J() {
        return this.zzh;
    }

    public final boolean K() {
        return this.zzf;
    }

    public final boolean L() {
        return (this.zzd & 1) != 0;
    }

    public final boolean M() {
        return (this.zzd & 4) != 0;
    }

    public final boolean N() {
        return (this.zzd & 2) != 0;
    }

    public final boolean O() {
        return (this.zzd & 16) != 0;
    }

    public final boolean P() {
        return (this.zzd & 8) != 0;
    }

    public final int Q() {
        int a5 = L1.a(this.zze);
        if (a5 == 0) {
            return 1;
        }
        return a5;
    }
}
