package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G1 extends Z4 implements InterfaceC1116y5 {
    private static final G1 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private InterfaceC0956f5 zzg = Z4.t();
    private boolean zzh;
    private M1 zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;

    static {
        G1 g12 = new G1();
        zzb = g12;
        Z4.z(G1.class, g12);
    }

    private G1() {
    }

    public static F1 H() {
        return (F1) zzb.k();
    }

    static /* synthetic */ void N(G1 g12, String str) {
        g12.zzd |= 2;
        g12.zzf = str;
    }

    static /* synthetic */ void O(G1 g12, int i5, I1 i12) {
        i12.getClass();
        InterfaceC0956f5 interfaceC0956f5 = g12.zzg;
        if (!interfaceC0956f5.a()) {
            g12.zzg = Z4.u(interfaceC0956f5);
        }
        g12.zzg.set(i5, i12);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", I1.class, "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i6 == 3) {
            return new G1();
        }
        T1 t12 = null;
        if (i6 == 4) {
            return new F1(t12);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzg.size();
    }

    public final int G() {
        return this.zze;
    }

    public final I1 J(int i5) {
        return (I1) this.zzg.get(i5);
    }

    public final M1 K() {
        M1 m12 = this.zzi;
        return m12 == null ? M1.G() : m12;
    }

    public final String L() {
        return this.zzf;
    }

    public final List M() {
        return this.zzg;
    }

    public final boolean P() {
        return this.zzj;
    }

    public final boolean Q() {
        return this.zzk;
    }

    public final boolean R() {
        return this.zzl;
    }

    public final boolean S() {
        return (this.zzd & 8) != 0;
    }

    public final boolean T() {
        return (this.zzd & 1) != 0;
    }

    public final boolean U() {
        return (this.zzd & 64) != 0;
    }
}
