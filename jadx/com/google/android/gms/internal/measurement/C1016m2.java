package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.m2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1016m2 extends Z4 implements InterfaceC1116y5 {
    private static final C1016m2 zzb;
    private int zzd;
    private long zze;
    private int zzg;
    private boolean zzl;
    private C0962g2 zzq;
    private C1050q2 zzr;
    private C1097w2 zzs;
    private C1065s2 zzt;
    private C1034o2 zzu;
    private String zzf = "";
    private InterfaceC0956f5 zzh = Z4.t();
    private InterfaceC0956f5 zzi = Z4.t();
    private InterfaceC0956f5 zzj = Z4.t();
    private String zzk = "";
    private InterfaceC0956f5 zzm = Z4.t();
    private InterfaceC0956f5 zzn = Z4.t();
    private String zzo = "";
    private String zzp = "";

    static {
        C1016m2 c1016m2 = new C1016m2();
        zzb = c1016m2;
        Z4.z(C1016m2.class, c1016m2);
    }

    private C1016m2() {
    }

    public static C1007l2 K() {
        return (C1007l2) zzb.k();
    }

    public static C1016m2 M() {
        return zzb;
    }

    static /* synthetic */ void W(C1016m2 c1016m2, int i5, C0998k2 c0998k2) {
        c0998k2.getClass();
        InterfaceC0956f5 interfaceC0956f5 = c1016m2.zzi;
        if (!interfaceC0956f5.a()) {
            c1016m2.zzi = Z4.u(interfaceC0956f5);
        }
        c1016m2.zzi.set(i5, c0998k2);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", C1081u2.class, "zzi", C0998k2.class, "zzj", E1.class, "zzk", "zzl", "zzm", C1090v3.class, "zzn", C0980i2.class, "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
        }
        if (i6 == 3) {
            return new C1016m2();
        }
        AbstractC1105x2 abstractC1105x2 = null;
        if (i6 == 4) {
            return new C1007l2(abstractC1105x2);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzm.size();
    }

    public final int G() {
        return this.zzi.size();
    }

    public final long H() {
        return this.zze;
    }

    public final C0962g2 I() {
        C0962g2 c0962g2 = this.zzq;
        return c0962g2 == null ? C0962g2.G() : c0962g2;
    }

    public final C0998k2 J(int i5) {
        return (C0998k2) this.zzi.get(i5);
    }

    public final C1097w2 N() {
        C1097w2 c1097w2 = this.zzs;
        return c1097w2 == null ? C1097w2.H() : c1097w2;
    }

    public final String O() {
        return this.zzf;
    }

    public final String P() {
        return this.zzo;
    }

    public final List Q() {
        return this.zzj;
    }

    public final List R() {
        return this.zzn;
    }

    public final List S() {
        return this.zzm;
    }

    public final List T() {
        return this.zzh;
    }

    public final boolean X() {
        return (this.zzd & 128) != 0;
    }

    public final boolean Y() {
        return (this.zzd & 2) != 0;
    }

    public final boolean Z() {
        return (this.zzd & 512) != 0;
    }

    public final boolean a0() {
        return (this.zzd & 1) != 0;
    }
}
