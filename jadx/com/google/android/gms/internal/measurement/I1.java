package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class I1 extends Z4 implements InterfaceC1116y5 {
    private static final I1 zzb;
    private int zzd;
    private S1 zze;
    private M1 zzf;
    private boolean zzg;
    private String zzh = "";

    static {
        I1 i12 = new I1();
        zzb = i12;
        Z4.z(I1.class, i12);
    }

    private I1() {
    }

    public static I1 G() {
        return zzb;
    }

    static /* synthetic */ void K(I1 i12, String str) {
        i12.zzd |= 8;
        i12.zzh = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i6 == 3) {
            return new I1();
        }
        T1 t12 = null;
        if (i6 == 4) {
            return new H1(t12);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final M1 H() {
        M1 m12 = this.zzf;
        return m12 == null ? M1.G() : m12;
    }

    public final S1 I() {
        S1 s12 = this.zze;
        return s12 == null ? S1.H() : s12;
    }

    public final String J() {
        return this.zzh;
    }

    public final boolean L() {
        return this.zzg;
    }

    public final boolean M() {
        return (this.zzd & 4) != 0;
    }

    public final boolean N() {
        return (this.zzd & 2) != 0;
    }

    public final boolean O() {
        return (this.zzd & 8) != 0;
    }

    public final boolean P() {
        return (this.zzd & 1) != 0;
    }
}
