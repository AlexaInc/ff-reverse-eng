package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class O1 extends Z4 implements InterfaceC1116y5 {
    private static final O1 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private I1 zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        O1 o12 = new O1();
        zzb = o12;
        Z4.z(O1.class, o12);
    }

    private O1() {
    }

    public static N1 H() {
        return (N1) zzb.k();
    }

    static /* synthetic */ void K(O1 o12, String str) {
        o12.zzd |= 2;
        o12.zzf = str;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i6 == 3) {
            return new O1();
        }
        T1 t12 = null;
        if (i6 == 4) {
            return new N1(t12);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zze;
    }

    public final I1 G() {
        I1 i12 = this.zzg;
        return i12 == null ? I1.G() : i12;
    }

    public final String J() {
        return this.zzf;
    }

    public final boolean L() {
        return this.zzh;
    }

    public final boolean M() {
        return this.zzi;
    }

    public final boolean N() {
        return this.zzj;
    }

    public final boolean O() {
        return (this.zzd & 1) != 0;
    }

    public final boolean P() {
        return (this.zzd & 32) != 0;
    }
}
