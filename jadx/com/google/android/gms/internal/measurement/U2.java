package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class U2 extends Z4 implements InterfaceC1116y5 {
    private static final U2 zzb;
    private int zzd;
    private InterfaceC0956f5 zze = Z4.t();
    private String zzf = "";
    private String zzg = "";
    private int zzh;

    static {
        U2 u22 = new U2();
        zzb = u22;
        Z4.z(U2.class, u22);
    }

    private U2() {
    }

    public static S2 G() {
        return (S2) zzb.k();
    }

    public static S2 H(U2 u22) {
        W4 k5 = zzb.k();
        k5.q(u22);
        return (S2) k5;
    }

    static /* synthetic */ void N(U2 u22, Iterable iterable) {
        u22.V();
        AbstractC1052q4.f(iterable, u22.zze);
    }

    static /* synthetic */ void O(U2 u22, W2 w22) {
        w22.getClass();
        u22.V();
        u22.zze.add(w22);
    }

    static /* synthetic */ void Q(U2 u22, int i5, W2 w22) {
        w22.getClass();
        u22.V();
        u22.zze.set(i5, w22);
    }

    static /* synthetic */ void R(U2 u22, String str) {
        str.getClass();
        u22.zzd |= 1;
        u22.zzf = str;
    }

    static /* synthetic */ void S(U2 u22, String str) {
        str.getClass();
        u22.zzd |= 2;
        u22.zzg = str;
    }

    private final void V() {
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
            return Z4.w(zzb, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zzd", "zze", W2.class, "zzf", "zzg", "zzh", T2.f14454a});
        }
        if (i6 == 3) {
            return new U2();
        }
        AbstractC1043p3 abstractC1043p3 = null;
        if (i6 == 4) {
            return new S2(abstractC1043p3);
        }
        if (i6 == 5) {
            return zzb;
        }
        throw null;
    }

    public final int F() {
        return this.zze.size();
    }

    public final W2 J(int i5) {
        return (W2) this.zze.get(i5);
    }

    public final String K() {
        return this.zzf;
    }

    public final String L() {
        return this.zzg;
    }

    public final List M() {
        return this.zze;
    }

    public final boolean T() {
        return (this.zzd & 1) != 0;
    }

    public final boolean U() {
        return (this.zzd & 2) != 0;
    }
}
