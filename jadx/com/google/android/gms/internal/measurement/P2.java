package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P2 extends Z4 implements InterfaceC1116y5 {
    private static final P2 zzb;
    private int zzd;
    private long zzg;
    private float zzh;
    private double zzi;
    private String zze = "";
    private String zzf = "";
    private InterfaceC0956f5 zzj = Z4.t();

    static {
        P2 p22 = new P2();
        zzb = p22;
        Z4.z(P2.class, p22);
    }

    private P2() {
    }

    public static O2 J() {
        return (O2) zzb.k();
    }

    static /* synthetic */ void O(P2 p22, Iterable iterable) {
        p22.d0();
        AbstractC1052q4.f(iterable, p22.zzj);
    }

    static /* synthetic */ void P(P2 p22, P2 p23) {
        p23.getClass();
        p22.d0();
        p22.zzj.add(p23);
    }

    static /* synthetic */ void Q(P2 p22) {
        p22.zzd &= -17;
        p22.zzi = 0.0d;
    }

    static /* synthetic */ void R(P2 p22) {
        p22.zzd &= -5;
        p22.zzg = 0L;
    }

    static /* synthetic */ void T(P2 p22) {
        p22.zzd &= -3;
        p22.zzf = zzb.zzf;
    }

    static /* synthetic */ void U(P2 p22, double d5) {
        p22.zzd |= 16;
        p22.zzi = d5;
    }

    static /* synthetic */ void V(P2 p22, long j5) {
        p22.zzd |= 4;
        p22.zzg = j5;
    }

    static /* synthetic */ void W(P2 p22, String str) {
        str.getClass();
        p22.zzd |= 1;
        p22.zze = str;
    }

    static /* synthetic */ void X(P2 p22, String str) {
        str.getClass();
        p22.zzd |= 2;
        p22.zzf = str;
    }

    private final void d0() {
        InterfaceC0956f5 interfaceC0956f5 = this.zzj;
        if (interfaceC0956f5.a()) {
            return;
        }
        this.zzj = Z4.u(interfaceC0956f5);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    protected final Object E(int i5, Object obj, Object obj2) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return Z4.w(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", P2.class});
        }
        if (i6 == 3) {
            return new P2();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new O2(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final double F() {
        return this.zzi;
    }

    public final float G() {
        return this.zzh;
    }

    public final int H() {
        return this.zzj.size();
    }

    public final long I() {
        return this.zzg;
    }

    public final String L() {
        return this.zze;
    }

    public final String M() {
        return this.zzf;
    }

    public final List N() {
        return this.zzj;
    }

    public final boolean Y() {
        return (this.zzd & 16) != 0;
    }

    public final boolean Z() {
        return (this.zzd & 8) != 0;
    }

    public final boolean a0() {
        return (this.zzd & 4) != 0;
    }

    public final boolean b0() {
        return (this.zzd & 1) != 0;
    }

    public final boolean c0() {
        return (this.zzd & 2) != 0;
    }
}
