package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.z3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1122z3 extends Z4 implements InterfaceC1116y5 {
    private static final C1122z3 zzb;
    private int zzd;
    private int zze;
    private InterfaceC0956f5 zzf = Z4.t();
    private String zzg = "";
    private String zzh = "";
    private boolean zzi;
    private double zzj;

    static {
        C1122z3 c1122z3 = new C1122z3();
        zzb = c1122z3;
        Z4.z(C1122z3.class, c1122z3);
    }

    private C1122z3() {
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzd", "zze", C1106x3.f14934a, "zzf", C1122z3.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i6 == 3) {
            return new C1122z3();
        }
        B3 b32 = null;
        if (i6 == 4) {
            return new C1098w3(b32);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final double F() {
        return this.zzj;
    }

    public final String H() {
        return this.zzg;
    }

    public final String I() {
        return this.zzh;
    }

    public final List J() {
        return this.zzf;
    }

    public final boolean K() {
        return this.zzi;
    }

    public final boolean L() {
        return (this.zzd & 8) != 0;
    }

    public final boolean M() {
        return (this.zzd & 16) != 0;
    }

    public final boolean N() {
        return (this.zzd & 4) != 0;
    }

    public final int O() {
        int a5 = AbstractC1114y3.a(this.zze);
        if (a5 == 0) {
            return 1;
        }
        return a5;
    }
}
