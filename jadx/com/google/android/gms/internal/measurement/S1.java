package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class S1 extends Z4 implements InterfaceC1116y5 {
    private static final S1 zzb;
    private int zzd;
    private int zze;
    private boolean zzg;
    private String zzf = "";
    private InterfaceC0956f5 zzh = Z4.t();

    static {
        S1 s12 = new S1();
        zzb = s12;
        Z4.z(S1.class, s12);
    }

    private S1() {
    }

    public static S1 H() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzd", "zze", Q1.f14441a, "zzf", "zzg", "zzh"});
        }
        if (i6 == 3) {
            return new S1();
        }
        T1 t12 = null;
        if (i6 == 4) {
            return new P1(t12);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzh.size();
    }

    public final String I() {
        return this.zzf;
    }

    public final List J() {
        return this.zzh;
    }

    public final boolean K() {
        return this.zzg;
    }

    public final boolean L() {
        return (this.zzd & 4) != 0;
    }

    public final boolean M() {
        return (this.zzd & 2) != 0;
    }

    public final boolean N() {
        return (this.zzd & 1) != 0;
    }

    public final int O() {
        int a5 = R1.a(this.zze);
        if (a5 == 0) {
            return 1;
        }
        return a5;
    }
}
