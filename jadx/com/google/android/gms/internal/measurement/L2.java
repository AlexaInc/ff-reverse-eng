package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class L2 extends Z4 implements InterfaceC1116y5 {
    private static final L2 zzb;
    private int zzd;
    private InterfaceC0956f5 zze = Z4.t();
    private String zzf = "";
    private long zzg;
    private long zzh;
    private int zzi;

    static {
        L2 l22 = new L2();
        zzb = l22;
        Z4.z(L2.class, l22);
    }

    private L2() {
    }

    public static K2 J() {
        return (K2) zzb.k();
    }

    static /* synthetic */ void O(L2 l22, Iterable iterable) {
        l22.Z();
        AbstractC1052q4.f(iterable, l22.zze);
    }

    static /* synthetic */ void P(L2 l22, P2 p22) {
        p22.getClass();
        l22.Z();
        l22.zze.add(p22);
    }

    static /* synthetic */ void R(L2 l22, int i5) {
        l22.Z();
        l22.zze.remove(i5);
    }

    static /* synthetic */ void S(L2 l22, String str) {
        str.getClass();
        l22.zzd |= 1;
        l22.zzf = str;
    }

    static /* synthetic */ void T(L2 l22, int i5, P2 p22) {
        p22.getClass();
        l22.Z();
        l22.zze.set(i5, p22);
    }

    static /* synthetic */ void U(L2 l22, long j5) {
        l22.zzd |= 4;
        l22.zzh = j5;
    }

    static /* synthetic */ void V(L2 l22, long j5) {
        l22.zzd |= 2;
        l22.zzg = j5;
    }

    private final void Z() {
        InterfaceC0956f5 interfaceC0956f5 = this.zze;
        if (interfaceC0956f5.a()) {
            return;
        }
        this.zze = Z4.u(interfaceC0956f5);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzd", "zze", P2.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i6 == 3) {
            return new L2();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new K2(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zzi;
    }

    public final int G() {
        return this.zze.size();
    }

    public final long H() {
        return this.zzh;
    }

    public final long I() {
        return this.zzg;
    }

    public final P2 L(int i5) {
        return (P2) this.zze.get(i5);
    }

    public final String M() {
        return this.zzf;
    }

    public final List N() {
        return this.zze;
    }

    public final boolean W() {
        return (this.zzd & 8) != 0;
    }

    public final boolean X() {
        return (this.zzd & 4) != 0;
    }

    public final boolean Y() {
        return (this.zzd & 2) != 0;
    }
}
